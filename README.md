# TigerDungeons v0.5.0 — Biome World Generation

Minecraft Java 1.21.1 / Fabric / Java 21

## What changed
- Adds a selectable `TigerDungeons World` world preset in the Create New World screen.
- Its Overworld multi-noise biome source includes Cursed Forest, Tiger Forest, Ancient Ruins and Dark Caves, plus a set of vanilla biomes.
- Nether and End use vanilla generators.
- `/tigerdungeons git <biome>` remains available to locate registered biomes in generated terrain.
- Fixes the 1.21.1 player teleport overload used by that command.
- Adds basic vanilla vegetation features to the forest biomes.

## Creating a world
1. Install Fabric Loader 1.21.1 and Fabric API 0.115.6+1.21.1.
2. Put the main `tigerdungeons-0.5.0.jar` in `.minecraft/mods`.
3. In Minecraft, choose Create New World.
4. Open the world type / game rules world preset selector and choose **TigerDungeons World**.
5. Create a NEW world. Existing chunks in old worlds are not regenerated.

Note: this release focuses on biome selection and climate-based distribution. It does not yet add custom cave structures, custom mob models, or custom vegetation blocks. The Dark Caves biome is currently assigned an underground depth climate point; specialized cave carving/structures are planned for a later release.
