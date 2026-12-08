import React from 'react';
import Layout from '@theme/Layout';
import Link from '@docusaurus/Link';
import useBaseUrl from '@docusaurus/useBaseUrl';
import HomepageFeatures from '../components/HomepageFeatures';

export default function Home(): React.JSX.Element {
  return (
    <Layout title="Home" description="Personal Obsidian + Docusaurus Wiki">
      <main style={{ padding: '4rem 2rem', maxWidth: '1600px', margin: '0 auto', textAlign: 'center' }}>
        <h1>Alternate Dimension Docs</h1>
        <p>Developer documentation and player wiki for Alternate Dimension, powered by Docusaurus.</p>
        <div style={{ marginTop: '2rem', display: 'flex', gap: '1rem', justifyContent: 'center' }}>
          <Link className="button button--primary button--lg" to="/docs/Player Wiki/Home">
            Open Player Home
          </Link>
          <Link className="button button--primary button--lg" to="/docs/Developer Documentation/Home">
            Open Dev Home
          </Link>
        </div>
        <HomepageFeatures/>
      </main>
    </Layout>
  );
}
