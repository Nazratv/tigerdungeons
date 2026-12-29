package com.nazratv.tigerdungeons;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.CaveSpiderEntity;
import net.minecraft.world.World;

public class CaveStalkerEntity extends CaveSpiderEntity {
    public CaveStalkerEntity(EntityType<? extends CaveStalkerEntity> type, World world) {
        super(type, world);
    }
}
