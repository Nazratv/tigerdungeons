package com.nazratv.tigerdungeons;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.passive.WolfEntity;
import net.minecraft.world.World;

public class DungeonWolfEntity extends WolfEntity {
    public DungeonWolfEntity(EntityType<? extends DungeonWolfEntity> type, World world) {
        super(type, world);
    }
}
