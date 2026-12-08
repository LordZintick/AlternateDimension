import type {ReactNode} from 'react';
import clsx from 'clsx';
import Heading from '@theme/Heading';
import styles from './styles.module.css';
import useBaseUrl from '@docusaurus/useBaseUrl';

type FeatureItem = {
  title: string;
  image: string;
  description: ReactNode;
};

const FeatureList: FeatureItem[] = [
  {
    title: 'Explore the World of Eleroth',
    image: '/img/icon.png',
    description: (
      <>
        Build, Fight, Craft, Collect, and Explore throughout the unique world of Eleroth.
        From structures, to items, to world blocks, trees, bushes, mobs, animals, ores, and more, 
        you'll have a brand new Minecraft experience no matter how you like to play.
      </>
    ),
  },
  {
    title: 'Construct Tools',
    image: '/img/blueprint.png',
    description: (
      <>
        With a modular equipment system inspired by Silent Gear, you can tailor your
        tools, weapons, and armor to whatever you need. Create multitools, craft rings
        to grant powerful effects, or augment your armor with Backpacks and Jetpack Thrusters
        to increase your inventory space and mobility.
      </>
    ),
  },
  {
    title: 'Conquer Subworlds',
    image: '/img/mugrass.png',
    description: (
      <>
        Not everything can be found in Eleroth, though. Using a system inspired by the 25w14craftmine
        April Fools' snapshot, create the Rift Generator and explore millions of worlds built with 
        Rift Fragments to gather unique resources and blocks from generated environments.
      </>
    ),
  },
];

function Feature({title, image, description}: FeatureItem) {
  return (
    <div className={clsx('col col--4')}>
      <div className="text--center">
        <img src={useBaseUrl(image)} style={{width: '50%', height: 'auto'}}/>
      </div>
      <div className="text--center padding-horiz--md">
        <Heading as="h3">{title}</Heading>
        <p>{description}</p>
      </div>
    </div>
  );
}

export default function HomepageFeatures(): ReactNode {
  return (
    <section className={styles.features}>
      <div className="container">
        <div className="row">
          {FeatureList.map((props, idx) => (
            <Feature key={idx} {...props} />
          ))}
        </div>
      </div>
    </section>
  );
}
