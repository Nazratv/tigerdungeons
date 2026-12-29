package com.nazratv.tigerdungeons.client;

import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.WolfEntity;
import net.minecraft.util.math.MathHelper;

public class MobModel<T extends Entity> extends SinglePartEntityModel<T> {
    private final ModelPart root;

    public MobModel(ModelPart root) {
        this.root = root;
    }

    @Override
    public ModelPart getPart() {
        return root;
    }

    @Override
    public void setAngles(T entity, float limbAngle, float limbDistance, float age, float headYaw, float headPitch) {
        root.traverse().forEach(ModelPart::resetTransform);
        float yaw = headYaw * MathHelper.RADIANS_PER_DEGREE;
        float pitch = headPitch * MathHelper.RADIANS_PER_DEGREE;
        for (String name : new String[] {"head", "snout", "ear0", "ear1", "horn0", "horn1"}) {
            if (root.hasChild(name)) {
                root.getChild(name).yaw = yaw;
                root.getChild(name).pitch = pitch;
            }
        }
        boolean sitting = entity instanceof WolfEntity wolf && wolf.isInSittingPose();
        for (int i = 0; i < 6; i++) {
            if (!root.hasChild("leg" + i)) continue;
            float side = (i % 2 == 0) ^ (i / 2 % 2 == 0) ? 1f : -1f;
            root.getChild("leg" + i).pitch = sitting
                ? -1.4f
                : MathHelper.cos(limbAngle * 0.6662f) * 1.2f * limbDistance * side;
        }
        if (root.hasChild("tail")) {
            root.getChild("tail").yaw = MathHelper.cos(age * 0.15f) * 0.25f;
        }
    }

    public static TexturedModelData dungeon_wolf() {
        ModelData data = new ModelData();
        ModelPartData r = data.getRoot();
        r.addChild("body", ModelPartBuilder.create().uv(0,0).cuboid(-4f,-4f,-6f,8f,7f,12f), ModelTransform.pivot(0f,14f,0f));
        r.addChild("head", ModelPartBuilder.create().uv(40,0).cuboid(-3.5f,-3.5f,-5f,7f,6f,5f), ModelTransform.pivot(0f,12f,-7f));
        r.addChild("snout", ModelPartBuilder.create().uv(64,0).cuboid(-2f,-0.5f,-8f,4f,3f,3f), ModelTransform.pivot(0f,12f,-7f));
        r.addChild("ear0", ModelPartBuilder.create().uv(78,0).cuboid(-3.5f,-6f,-3f,2f,3f,1f), ModelTransform.pivot(0f,12f,-7f));
        r.addChild("ear1", ModelPartBuilder.create().uv(84,0).cuboid(1.5f,-6f,-3f,2f,3f,1f), ModelTransform.pivot(0f,12f,-7f));
        r.addChild("spikes", ModelPartBuilder.create().uv(90,0).cuboid(-1f,-6f,-5f,2f,2f,10f), ModelTransform.pivot(0f,14f,0f));
        r.addChild("tail", ModelPartBuilder.create().uv(0,19).cuboid(-1.5f,-1.5f,0f,3f,3f,8f), ModelTransform.pivot(0f,12f,6f));
        r.addChild("leg0", ModelPartBuilder.create().uv(22,19).cuboid(-1.5f,0f,-1.5f,3f,7f,3f), ModelTransform.pivot(-2.5f,17f,-4f));
        r.addChild("leg1", ModelPartBuilder.create().uv(34,19).cuboid(-1.5f,0f,-1.5f,3f,7f,3f), ModelTransform.pivot(2.5f,17f,-4f));
        r.addChild("leg2", ModelPartBuilder.create().uv(46,19).cuboid(-1.5f,0f,-1.5f,3f,7f,3f), ModelTransform.pivot(-2.5f,17f,4f));
        r.addChild("leg3", ModelPartBuilder.create().uv(58,19).cuboid(-1.5f,0f,-1.5f,3f,7f,3f), ModelTransform.pivot(2.5f,17f,4f));
        return TexturedModelData.of(data, 128, 128);
    }

    public static TexturedModelData cave_stalker() {
        ModelData data = new ModelData();
        ModelPartData r = data.getRoot();
        r.addChild("body", ModelPartBuilder.create().uv(0,0).cuboid(-5f,-4f,-3f,10f,7f,10f), ModelTransform.pivot(0f,17f,3f));
        r.addChild("head", ModelPartBuilder.create().uv(40,0).cuboid(-3.5f,-3f,-6f,7f,6f,6f), ModelTransform.pivot(0f,17f,-2f));
        r.addChild("spikes", ModelPartBuilder.create().uv(66,0).cuboid(-1f,-8f,0f,2f,4f,2f), ModelTransform.pivot(0f,17f,3f));
        r.addChild("spikes2", ModelPartBuilder.create().uv(74,0).cuboid(-1f,-7f,4f,2f,3f,2f), ModelTransform.pivot(0f,17f,3f));
        r.addChild("leg0", ModelPartBuilder.create().uv(82,0).cuboid(-1.0f,0f,-1.0f,2f,7f,2f), ModelTransform.pivot(-6f,17f,-3f));
        r.addChild("leg1", ModelPartBuilder.create().uv(90,0).cuboid(-1.0f,0f,-1.0f,2f,7f,2f), ModelTransform.pivot(6f,17f,-3f));
        r.addChild("leg2", ModelPartBuilder.create().uv(98,0).cuboid(-1.0f,0f,-1.0f,2f,7f,2f), ModelTransform.pivot(-6f,17f,2f));
        r.addChild("leg3", ModelPartBuilder.create().uv(106,0).cuboid(-1.0f,0f,-1.0f,2f,7f,2f), ModelTransform.pivot(6f,17f,2f));
        r.addChild("leg4", ModelPartBuilder.create().uv(114,0).cuboid(-1.0f,0f,-1.0f,2f,7f,2f), ModelTransform.pivot(-6f,17f,7f));
        r.addChild("leg5", ModelPartBuilder.create().uv(0,17).cuboid(-1.0f,0f,-1.0f,2f,7f,2f), ModelTransform.pivot(6f,17f,7f));
        return TexturedModelData.of(data, 128, 128);
    }

    public static TexturedModelData ruin_guardian() {
        ModelData data = new ModelData();
        ModelPartData r = data.getRoot();
        r.addChild("body", ModelPartBuilder.create().uv(0,0).cuboid(-9f,-8f,-10f,18f,15f,20f), ModelTransform.pivot(0f,2f,2f));
        r.addChild("head", ModelPartBuilder.create().uv(76,0).cuboid(-6f,-6f,-10f,12f,12f,10f), ModelTransform.pivot(0f,-2f,-9f));
        r.addChild("horn0", ModelPartBuilder.create().uv(0,35).cuboid(-9f,-9f,-7f,3f,8f,3f), ModelTransform.pivot(0f,-2f,-9f));
        r.addChild("horn1", ModelPartBuilder.create().uv(12,35).cuboid(6f,-9f,-7f,3f,8f,3f), ModelTransform.pivot(0f,-2f,-9f));
        r.addChild("spikes", ModelPartBuilder.create().uv(24,35).cuboid(-3f,-13f,-6f,6f,5f,12f), ModelTransform.pivot(0f,2f,2f));
        r.addChild("leg0", ModelPartBuilder.create().uv(60,35).cuboid(-3.0f,0f,-3.0f,6f,16f,6f), ModelTransform.pivot(-6f,8f,-5f));
        r.addChild("leg1", ModelPartBuilder.create().uv(84,35).cuboid(-3.0f,0f,-3.0f,6f,16f,6f), ModelTransform.pivot(6f,8f,-5f));
        r.addChild("leg2", ModelPartBuilder.create().uv(0,57).cuboid(-3.0f,0f,-3.0f,6f,16f,6f), ModelTransform.pivot(-6f,8f,9f));
        r.addChild("leg3", ModelPartBuilder.create().uv(24,57).cuboid(-3.0f,0f,-3.0f,6f,16f,6f), ModelTransform.pivot(6f,8f,9f));
        return TexturedModelData.of(data, 128, 128);
    }
}
