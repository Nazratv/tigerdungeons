package com.nazratv.tigerdungeons.client;

import com.nazratv.tigerdungeons.TigerDungeons;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.Identifier;

public class TigerMobRenderer<T extends MobEntity> extends MobEntityRenderer<T, MobModel<T>> {
    private final Identifier texture;

    public TigerMobRenderer(EntityRendererFactory.Context context, MobModel<T> model, String name, float shadow) {
        super(context, model, shadow);
        this.texture = Identifier.of(TigerDungeons.MOD_ID, "textures/entity/" + name + ".png");
    }

    @Override
    public Identifier getTexture(T entity) {
        return texture;
    }
}
