# TigerDungeons v0.5.3 — Biome generation and custom vegetation

Minecraft Java 1.21.1 / Fabric / Java 21

## What changed
- Broadened the four custom biome climate ranges and placed them before overlapping vanilla climate entries in the TigerDungeons world preset.
- Kept the normal-world preset tag so **TigerDungeons World** remains selectable.
- Added three custom tree species: Cursed Forest, Tiger Forest, and Ancient Ruins trees, each with its own log and leaves blocks and textures.
- Added glowing Dark Crystal ore generation to Dark Caves.
- Kept biome-specific fog colors and ambience sounds from the previous version.
- Reworked `/tigerdungeons git <biome>` to search several vertical starting levels and a wider area; Dark Caves searches underground and looks for a safe air pocket.
- Added `/tigerdungeons biyom` to show the biome ID at the player's current position.
- Added custom block models, textures, loot tables, language names, and vanilla block tags for tree leaves/logs.

## Creating a world
1. Use Fabric Loader 1.21.1 and Fabric API for Minecraft 1.21.1.
2. Put the main `tigerdungeons-0.5.3.jar` in `.minecraft/mods` alongside Fabric API.
3. Create a NEW world and select **TigerDungeons World** as the world preset.
4. Existing chunks in old worlds are not regenerated. A new world is required to test the updated biome distribution and tree placement.

## Commands
- `/tigerdungeons` — gives the existing catalog items.
- `/tigerdungeons git cursed_forest`
- `/tigerdungeons git tiger_forest`
- `/tigerdungeons git ancient_ruins`
- `/tigerdungeons git dark_caves`
- `/tigerdungeons biyom` — displays the current biome registry ID.

The `git` subcommand requires operator permission level 2.

## Build
Run `gradle build` with Java 21. The output JAR is in `build/libs/`.

## Test status
All JSON files are parsed and structurally checked in the generated source archive. The Gradle build and in-game generation test could not be run in this environment, so the project still needs a GitHub Actions build and a fresh-world test before it should be treated as confirmed working.
