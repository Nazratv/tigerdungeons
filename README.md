# TigerDungeons v0.4.0 — biome groundwork

Minecraft 1.21.1 · Fabric · Java 21

## Added in this source update
- Four custom biome registry definitions: `cursed_forest`, `tiger_forest`, `ancient_ruins`, `dark_caves`.
- Each biome definition enables vanilla cave/canyon carvers and has its own fog/sky/water palette and ambient mood sound.
- Four original synthesized ambient sound loops are included and registered.
- OP-only command branch: `/tigerdungeons git <biome>` with tab suggestions. It searches nearby loaded/generated biome terrain and teleports to a matching biome.
- Existing item group and `/tigerdungeons` item-give command are retained.

## Important limitations — do not mistake these for finished features
- **Natural biome distribution is not implemented yet.** The biome JSON definitions are present, but the Overworld biome source has not been modified to place them naturally. Therefore the `/git` search may report that no matching biome exists until biome placement is implemented. Existing worlds do not magically gain these biomes.
- **Custom mob models/textures are NOT implemented in this version.** The current spawn eggs still summon vanilla Wolf, Cave Spider and Ravager. Their in-world appearances have not been replaced.
- The included audio is biome ambience, not unique wolf/stalker/guardian voice or attack sounds.
- The Tiger Sapling is still a catalog item, not a plantable/growing tree.
- No `/yenile` command is included.

These limitations are stated so the release is not advertised as having features that are not actually implemented.

## Build
Use Java 21 and Gradle 8.10.2. Run `gradle build`.
Output JAR: `build/libs/tigerdungeons-0.4.0.jar`.

## Installation
Install Fabric Loader for Minecraft 1.21.1 and Fabric API 0.115.6+1.21.1, then place the built mod JAR in the `mods` folder.
