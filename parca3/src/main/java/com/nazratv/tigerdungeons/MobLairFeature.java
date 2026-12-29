package com.nazratv.tigerdungeons;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.entity.EntityType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.StructureWorldAccess;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.util.FeatureContext;

/** A domed lair with a dark stone shell, crystal pillars and a spawner for one mod mob. */
public class MobLairFeature extends Feature<DefaultFeatureConfig> {
    public MobLairFeature() {
        super(DefaultFeatureConfig.CODEC);
    }

    @Override
    public boolean generate(FeatureContext<DefaultFeatureConfig> context) {
        StructureWorldAccess world = context.getWorld();
        Random random = context.getRandom();
        BlockPos center = context.getOrigin();
        int radius = 7;
        for (BlockPos pos : BlockPos.iterate(center.add(-radius, -1, -radius), center.add(radius, radius, radius))) {
            int dx = pos.getX() - center.getX();
            int dy = pos.getY() - center.getY();
            int dz = pos.getZ() - center.getZ();
            double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
            if (distance > radius || world.getBlockState(pos).isOf(Blocks.BEDROCK)) continue;
            boolean shell = dy < 0 || distance > radius - 1.5;
            // Leave gaps in the shell so the lair connects to nearby caves.
            if (shell && dy >= 0 && world.getBlockState(pos).isAir()) continue;
            world.setBlockState(pos, shell ? TigerDungeons.DARK_STONE.getDefaultState()
                : Blocks.CAVE_AIR.getDefaultState(), Block.NOTIFY_LISTENERS);
        }
        for (int[] offset : new int[][] {{4, 0}, {-4, 0}, {0, 4}, {0, -4}}) {
            int height = 1 + random.nextInt(3);
            for (int y = 0; y < height; y++) {
                world.setBlockState(center.add(offset[0], y, offset[1]),
                    TigerDungeons.DARK_CRYSTAL_BLOCK.getDefaultState(), Block.NOTIFY_LISTENERS);
            }
        }
        EntityType<?> mob = switch (random.nextInt(3)) {
            case 0 -> TigerDungeons.DUNGEON_WOLF;
            case 1 -> TigerDungeons.CAVE_STALKER;
            default -> TigerDungeons.RUIN_GUARDIAN;
        };
        world.setBlockState(center, Blocks.SPAWNER.getDefaultState(), Block.NOTIFY_LISTENERS);
        if (world.getBlockEntity(center) instanceof MobSpawnerBlockEntity spawner) {
            spawner.setEntityType(mob, random);
        }
        return true;
    }
}
