import fs from 'fs';
import path from 'path';
import { visit } from 'unist-util-visit';
import type { Plugin } from 'unified';
import type { Root, Text, Parent } from 'mdast';

const remarkObsidianTags: Plugin<[], Root> = () => {
    return (tree: Root) => {
        visit(tree, 'text', (node: Text, index: number | undefined, parent: Parent | undefined) => {
            if (!parent || index == undefined) return;

      const pattern = /#([^ ^\n]+)/g;
      if (!pattern.test(node.value)) return;
      pattern.lastIndex = 0;

      const children: any[] = [];
      let lastIndex = 0;
      let match: RegExpExecArray | null;

      while ((match = pattern.exec(node.value)) !== null) {
        const [fullMatch, capturedText] = match;

        if (match.index > lastIndex) {
          children.push({
            type: 'text',
            value: node.value.slice(lastIndex, match.index),
          });
        }

        children.push({
          type: 'mdxJsxTextElement',
          name: 'span',
          attributes: [
            {
              type: 'mdxJsxAttribute',
              name: 'className',
              value: 'obsidian-tag',
            },
          ],
          children: [{ type: 'text', value: capturedText }],
        });

        lastIndex = match.index + fullMatch.length;
      }

      if (lastIndex < node.value.length) {
        children.push({
          type: 'text',
          value: node.value.slice(lastIndex),
        });
      }

      parent.children.splice(index, 1, ...children);
        })
    }
}

export default remarkObsidianTags;