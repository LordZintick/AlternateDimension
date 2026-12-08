import {themes as prismThemes} from 'prism-react-renderer';
import type {Config} from '@docusaurus/types';
import type * as Preset from '@docusaurus/preset-classic';
import remarkObsidianWikilinks from './remark-obsidian-wikilinks';
import remarkObsidianTags from './remark-obsidian-tags';
import remarkPageName from './remark-page-name';

const config: Config = {
  title: 'Alternate Dimension Docs',
  tagline: 'Documentation/Wiki for Alternate Dimension',
  favicon: 'img/icon.png',

  future: {
    v4: true,
  },

  plugins: [
  [
    'docusaurus-plugin-obsidian-vault',
    {
      vaultSource: {
        type: 'local',
        path: './vault',
      },
      docsPath: 'docs',
      assetsPath: 'static/img/vault',
      exclude: ['**/.obsidian/**', '**/.git/**', '**/Templates/**'],
      transformations: {
        convertWikilinks: false,
        convertCallouts: true,
        preserveFrontmatter: true,
      },
      generateCategories: true,
    },
  ]
  ],

  url: 'https://lordzintick.github.io',
  baseUrl: '/AlternateDimensionDocs/',

  organizationName: 'LordZintick',
  projectName: 'AlternateDimensionDocs',
  deploymentBranch: 'gh-pages',
  trailingSlash: false,

  onBrokenLinks: 'throw',

  i18n: {
    defaultLocale: 'en',
    locales: ['en'],
  },

  presets: [
    [
      'classic',
      {
        docs: {
          sidebarPath: './sidebars.ts',
          beforeDefaultRemarkPlugins: [
            [remarkObsidianWikilinks, { docsDir: 'docs' }],
            [remarkObsidianTags, {}],
            [remarkPageName, {}]
          ],
        },
        blog: {
          showReadingTime: true,
          feedOptions: {
            type: ['rss', 'atom'],
            xslt: true,
          },
          onInlineTags: 'warn',
          onInlineAuthors: 'warn',
          onUntruncatedBlogPosts: 'warn',
        },
        theme: {
          customCss: './src/css/custom.css',
        },
      } satisfies Preset.Options,
    ],
  ],

  themeConfig: {
    image: 'img/icon.png',
    colorMode: {
      respectPrefersColorScheme: true,
    },
    navbar: {
      title: 'Alternate Dimension Docs',
      logo: {
        alt: 'Altdim Logo',
        src: 'img/icon.png',
      },
      items: [
        {
          type: 'docSidebar',
          sidebarId: 'mainSidebar',
          position: 'left',
          label: 'Docs',
        },
        {
          href: 'https://github.com/LordZintick/AlternateDimension',
          label: 'GitHub',
          position: 'right',
        },
      ],
    },
    footer: {
      style: 'dark',
      links: [
        {
          title: 'Download',
          items: [
            {
              label: 'Modrinth',
              href: 'https://modrinth.com/project/TQX8rzCr',
            },
            {
              label: 'MCreator',
              href: 'https://mcreator.net/modification/125537/alternate-dimension',
            },
            {
              label: 'GitHub',
              href: 'https://github.com/LordZintick/AlternateDimension'
            }
          ],
        },
        {
          title: 'Profile',
          items: [
            {
              label: 'Modrinth',
              href: 'https://modrinth.com/user/LordZintick',
            },
            {
              label: 'MCreator',
              href: 'https://mcreator.net/user/758303/lordzintick'
            },
            {
              label: 'GitHub',
              href: 'https://github.com/LordZintick',
            },
            {
              label: 'OpenGameArt',
              href: 'https://opengameart.org/users/lordzintick'
            }
          ],
        },
      ]
    },
    prism: {
      theme: prismThemes.github,
      darkTheme: prismThemes.dracula,
    },
  } satisfies Preset.ThemeConfig,
};

export default config;
