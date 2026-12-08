import fs from 'fs';
import path from 'path';
import { visit } from 'unist-util-visit';
import type { Plugin } from 'unified';
import type { Root, Text, Parent } from 'mdast';

function buildFileIndex(dir: string, index = new Map<string, string>()): Map<string, string> {
  if (!fs.existsSync(dir)) return index;
  for (const entry of fs.readdirSync(dir, { withFileTypes: true })) {
    const fullPath = path.join(dir, entry.name);
    if (entry.isDirectory()) {
      buildFileIndex(fullPath, index);
    } else if (entry.isFile() && entry.name.endsWith('.md')) {
      const baseName = entry.name.slice(0, -3).toLowerCase();
      if (!index.has(baseName)) {
        index.set(baseName, fullPath);
      }
    }
  }
  return index;
}

const remarkObsidianWikilinks: Plugin<[{ docsDir: string }], Root> = (options) => {
  const docsRoot = path.resolve(options.docsDir);
  let fileIndex: Map<string, string> | null = null;

  return (tree: Root, file: any) => {
    if (!fileIndex) {
      fileIndex = buildFileIndex(docsRoot);
    }

    const currentFilePath: string | undefined = file.path || file.history?.[0];
    if (!currentFilePath) return;

    visit(tree, 'text', (node: Text, idx: number | undefined, parent: Parent | undefined) => {
      if (!parent || idx === undefined) return;

      const wikilinkRegex = /\[\[([^\]|#]+)(?:#([^\]|]+))?(?:\|([^\]]+))?\]\]/g;
      if (!wikilinkRegex.test(node.value)) return;
      wikilinkRegex.lastIndex = 0;

      const children: any[] = [];
      let lastIndex = 0;
      let match: RegExpExecArray | null;

      while ((match = wikilinkRegex.exec(node.value)) !== null) {
        const [fullMatch, rawTarget, heading, alias] = match;

        if (match.index > lastIndex) {
          children.push({ type: 'text', value: node.value.slice(lastIndex, match.index) });
        }

        const cleanTarget = rawTarget.trim();
        const displayLabel = (alias || cleanTarget.split('/').pop() || cleanTarget).trim();

        let targetAbsPath = path.join(docsRoot, `${cleanTarget}.md`);

        if (!fs.existsSync(targetAbsPath)) {
          const noteName = path.basename(cleanTarget).toLowerCase();
          const indexedPath = fileIndex!.get(noteName);
          if (indexedPath) {
            targetAbsPath = indexedPath;
          }
        }

        if (fs.existsSync(targetAbsPath)) {
          let relPath = path.relative(path.dirname(currentFilePath), targetAbsPath).replace(/\\/g, '/');
          if (!relPath.startsWith('.')) {
            relPath = `./${relPath}`;
          }

          const encodedPath = relPath
            .replace(/ /g, '%20')
            .replace(/\(/g, '%28')
            .replace(/\)/g, '%29');

          const hash = heading ? `#${heading.trim().toLowerCase().replace(/\s+/g, '-')}` : '';

          children.push({
            type: 'link',
            url: `${encodedPath}${hash}`,
            children: [{ type: 'text', value: displayLabel }],
          });
        } else {
          children.push({ type: 'mdxJsxTextElement', name: 'span',
            attributes: [
              {
                type: 'mdxJsxAttribute',
                name: 'className',
                value: 'unresolved-wikilink',
              },
              {
                type: 'mdxJsxAttribute',
                name: 'title',
                value: `Page not created yet: ${cleanTarget}`,
              },
            ],
            children: [{ type: 'text', value: displayLabel }]
           });
        }

        lastIndex = match.index + fullMatch.length;
      }

      if (lastIndex < node.value.length) {
        children.push({ type: 'text', value: node.value.slice(lastIndex) });
      }

      parent.children.splice(idx, 1, ...children);
    });
  };
};

export default remarkObsidianWikilinks;