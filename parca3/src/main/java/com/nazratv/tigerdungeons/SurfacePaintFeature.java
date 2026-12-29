package com.nazratv.tigerdungeons;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

/** Replaces vanilla grass blocks with the biome's own grass block, one chunk at a time. */
public class SurfacePaintFeature extends Feature<DefaultFeatureConfig> {
    public SurfacePaintFeature() {
        super(DefaultFeatureConfig.CODEC);
    }

    @Override
    public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
        StructureWorldAccess world = context.getWorld();
        BlockPos origin = context.getOrigin();
        for (int dx = 0; dx < 16; dx++) {
            for (int dz = 0; dz < 16; dz++) {
                int x = (origin.getX() & ~15) + dx;
                int z = (origin.getZ() & ~15) + dz;
                BlockPos pos = new BlockPos(x, world.getTopY(Heightmap.Type.OCEAN_FLOOR_WG, x, z) - 1, z);
                if (!world.getBlockState(pos).isOf(Blocks.GRASS_BLOCK)) continue;
                String id = world.getBiome(pos).getKey().map(k -> k.getValue().getPath()).orElse("");
                Block grass = switch (id) {
                    case "cursed_forest" -> TigerDungeons.CURSED_GRASS;
                    case "tiger_forest" -> TigerDungeons.TIGER_GRASS;
                    case "ancient_ruins" -> TigerDungeons.ANCIENT_GRASS;
                    default -> null;
                };
                if (grass != null) world.setBlockState(pos, grass.getDefaultState(), Block.NOTIFY_LISTENERS);
            }
        }
        return true;
    }
}
