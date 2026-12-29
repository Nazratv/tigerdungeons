# TigerDungeons v0.3.0 — Dark Realms (asset update)

Minecraft 1.21.1 · Fabric · Java 21

## Included in this package
- Reworked pixel-art textures for Dungeon Key, Tiger Crystal and Ancient Fragment.
- Existing v0.2.0 creative tab, item prototypes and `/tigerdungeons` give command are retained.

## Important status
This package does NOT yet contain fully custom rendered mob models, registered naturally-generating biomes, a plantable/growing custom tree, `/yenile`, or OP biome teleport commands. Those require entity renderer/model registration, configured/placed world-generation features and safe server-side chunk handling. They must not be advertised as implemented until those systems are added and tested. The current spawn-egg prototypes still summon vanilla entity types, and the Tiger Sapling remains a catalog prototype.

## Build
Use Java 21 and run `gradle build`. Output JAR is in `build/libs/`.
