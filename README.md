# TigerDungeons v0.5.2 — Biome World Generation Fix

Minecraft Java 1.21.1 / Fabric / Java 21

## What changed
- Fixes invalid placed-feature IDs that prevented registry loading when creating a world.
- Uses the 1.21.1 vanilla placed-feature IDs for flower-forest flowers and normal red/brown mushrooms.
- Keeps the selectable TigerDungeons World preset and the four custom biomes.
- Keeps the `/tigerdungeons git <biome>` command and existing items/sounds.

## Creating a world
1. Install Fabric Loader 1.21.1 and Fabric API.
2. Put the main `tigerdungeons-0.5.2.jar` in `.minecraft/mods` alongside Fabric API.
3. Create a NEW world and choose **TigerDungeons World** as the world preset.
4. Existing chunks in old worlds are not regenerated; create a new world to see the biome distribution.

## Current biome scope
The custom biomes have their own atmosphere colors, weather settings, and ambience sounds. Forest biomes currently use vanilla vegetation features (trees, grass, flowers, mushrooms, sugar cane), not custom block types. Custom blocks, custom trees, custom mobs/models, and bespoke cave structures are not included yet.

## Build
Run `gradle build` with Java 21. The output JAR is in `build/libs/`.

Note: JSON references are corrected against Minecraft 1.21.1 vanilla placed-feature data. A full in-game world-generation test is still required.
