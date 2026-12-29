package com.nazratv.tigerdungeons;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.RavagerEntity;
import net.minecraft.world.World;

public class RuinGuardianEntity extends RavagerEntity {
    public RuinGuardianEntity(EntityType<? extends RuinGuardianEntity> type, World world) {
        super(type, world);
    }
}
