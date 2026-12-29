package com.nazratv.tigerdungeons.client;

import com.nazratv.tigerdungeons.TigerDungeons;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

public class TigerDungeonsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderLayer.getCutoutMipped(),
            TigerDungeons.CURSED_LEAVES, TigerDungeons.TIGER_LEAVES, TigerDungeons.ANCIENT_LEAVES);
        EntityModelLayer dungeon_wolfLayer = new EntityModelLayer(Identifier.of(TigerDungeons.MOD_ID, "dungeon_wolf"), "main");
        EntityModelLayerRegistry.registerModelLayer(dungeon_wolfLayer, MobModel::dungeon_wolf);
        EntityRendererRegistry.register(TigerDungeons.DUNGEON_WOLF,
            ctx -> new TigerMobRenderer<>(ctx, new MobModel<>(ctx.getPart(dungeon_wolfLayer)), "dungeon_wolf", 0.5f));
        EntityModelLayer cave_stalkerLayer = new EntityModelLayer(Identifier.of(TigerDungeons.MOD_ID, "cave_stalker"), "main");
        EntityModelLayerRegistry.registerModelLayer(cave_stalkerLayer, MobModel::cave_stalker);
        EntityRendererRegistry.register(TigerDungeons.CAVE_STALKER,
            ctx -> new TigerMobRenderer<>(ctx, new MobModel<>(ctx.getPart(cave_stalkerLayer)), "cave_stalker", 0.6f));
        EntityModelLayer ruin_guardianLayer = new EntityModelLayer(Identifier.of(TigerDungeons.MOD_ID, "ruin_guardian"), "main");
        EntityModelLayerRegistry.registerModelLayer(ruin_guardianLayer, MobModel::ruin_guardian);
        EntityRendererRegistry.register(TigerDungeons.RUIN_GUARDIAN,
            ctx -> new TigerMobRenderer<>(ctx, new MobModel<>(ctx.getPart(ruin_guardianLayer)), "ruin_guardian", 1.1f));
    }
}
