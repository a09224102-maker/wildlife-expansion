# Wildlife Expansion

Fabric mod for Minecraft Java Edition **26.3**.

## Wildlife roster

- **100 additional animals**, including mammals, birds, reptiles, amphibians, and marine species.
- **100 additional insects**, including butterflies, moths, dragonflies, mantises, beetles, ants, termites, flies, bees, and wasps.
- The original creatures remain: ant, termite, orchid mantis, giraffe weevil, glasswing butterfly, firefly, ladybug, earthworm, and snail.

Every added species has its own registered entity ID and spawn egg, appears in the Spawn Eggs creative tab, and is included in low-weight Overworld spawning.

## Ecosystem features

- Ant hill and termite mound blocks.
- Slime mold slowly spreads onto nearby dirt, grass, rooted dirt, podzol, and moss.
- Orchid mantises target nearby bees.
- Creatures have basic wandering, panic, floating, and look-around behavior.

## Build and install

GitHub Actions builds this project on pushes to `main`. Download the **Wildlife-Expansion-Minecraft-26.3** artifact from the workflow run and place its JAR in a Minecraft 26.3 Fabric profile's `mods` folder.

Required versions:
- Minecraft Java **26.3**
- Fabric Loader **0.20.1**
- Fabric API **0.166.0+26.3**
- Java **25**

## Current model/behavior status

The new species are registered separately and have separately named spawn eggs, but currently share the mod's simple placeholder insect-like renderer and basic creature AI. Species-specific 3D models, differentiated movement/flight/swimming, food chains, and habitat-specific behavior are not yet implemented.
