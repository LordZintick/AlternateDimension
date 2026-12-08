import path from 'path';
import { visit, SKIP } from 'unist-util-visit';
import type { Plugin } from 'unified';
import type { Root, Text, Parent } from 'mdast';

function escapeRegExp(str: string): string {
  return str.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');
}

const remarkPageName: Plugin<[], Root> = () => {
  return (tree: Root, file: any) => {
    const currentFilePath: string | undefined = file.path || file.history?.[0];
    if (!currentFilePath) return;

    const pageName = path.basename(currentFilePath, path.extname(currentFilePath)).trim();

    if (!pageName || pageName.toLowerCase() === 'index' || pageName.length < 2) {
      return;
    }

    const escapedName = escapeRegExp(pageName);
    const selfRegex = new RegExp(`(?<![\\w-])${escapedName}(?![\\w-])`, 'gi');

    visit(tree, (node, index, parent: Parent | undefined) => {
      if (
        node.type === 'heading' ||
        node.type === 'link' ||
        node.type === 'mdxJsxTextElement' ||
        node.type === 'mdxJsxFlowElement'
      ) {
        return SKIP;
      }

      if (node.type !== 'text' || !parent || index === undefined) return;

      const textNode = node as Text;
      if (!selfRegex.test(textNode.value)) return;
      selfRegex.lastIndex = 0;

      const children: any[] = [];
      let lastIndex = 0;
      let match: RegExpExecArray | null;

      while ((match = selfRegex.exec(textNode.value)) !== null) {
        const [matchedText] = match;

        if (match.index > lastIndex) {
          children.push({
            type: 'text',
            value: textNode.value.slice(lastIndex, match.index),
          });
        }

        children.push({
          type: 'mdxJsxTextElement',
          name: 'span',
          attributes: [
            {
              type: 'mdxJsxAttribute',
              name: 'className',
              value: 'page-title',
            },
          ],
          children: [{ type: 'text', value: matchedText }],
        });

        lastIndex = match.index + matchedText.length;
      }

      if (lastIndex < textNode.value.length) {
        children.push({
          type: 'text',
          value: textNode.value.slice(lastIndex),
        });
      }

      parent.children.splice(index, 1, ...children);

      return index + children.length;
    });
  };
};

export default remarkPageName;