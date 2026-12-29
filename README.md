# TigerDungeons v0.6.0

Minecraft 1.21.1 / Fabric / Java 21.

## Commands
- `/tigerdungeons` gives the development catalog items.
- `/tigerdungeons git <cursed_forest|tiger_forest|ancient_ruins|dark_caves>` locates and teleports to a custom biome (operator permission required).
- `/tigerdungeons magara` locates and teleports to Dark Caves (operator permission required).
- `/tigerdungeons biyom` shows the biome at the player's current position.
- `/yenile` reloads enabled datapacks (operator permission required). This does not retroactively regenerate already-created chunks.

## World generation
Use the TigerDungeons world preset for custom biome distribution. Newly generated chunks are needed to see world-generation changes. Dark Caves has vanilla cave carvers and more frequent/larger dark crystal ore deposits.

## Build
Java 21 and Gradle 8.10.2; run `gradle build`. GitHub Actions builds the JAR on pushes to `main` or manual dispatch.

This release keeps the proven root project and removes the unused nested `parca3` experiment. Experimental mob classes were not merged into the production mod.
