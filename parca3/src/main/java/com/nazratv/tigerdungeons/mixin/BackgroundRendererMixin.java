package com.nazratv.tigerdungeons.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.render.BackgroundRenderer;
import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BackgroundRenderer.class)
public class BackgroundRendererMixin {
    @Unique
    private static float tigerdungeons$density = 0f;

    @Inject(method = "applyFog", at = @At("TAIL"))
    private static void tigerdungeons$fog(Camera camera, BackgroundRenderer.FogType fogType,
            float viewDistance, boolean thickFog, float tickDelta, CallbackInfo ci) {
        if (fogType != BackgroundRenderer.FogType.FOG_TERRAIN || thickFog
                || !camera.getSubmersionType().name().equals("NONE") || camera.getFocusedEntity() == null) {
            return;
        }
        String id = camera.getFocusedEntity().getWorld().getBiome(camera.getBlockPos())
            .getKey().map(key -> key.getValue().toString()).orElse("");
        float target = switch (id) {
            case "tigerdungeons:cursed_forest" -> 1.0f;
            case "tigerdungeons:dark_caves" -> 0.8f;
            case "tigerdungeons:ancient_ruins" -> 0.55f;
            case "tigerdungeons:tiger_forest" -> 0.3f;
            default -> 0f;
        };
        tigerdungeons$density += (target - tigerdungeons$density) * 0.02f;
        if (tigerdungeons$density < 0.01f) return;
        float start = RenderSystem.getShaderFogStart();
        float end = RenderSystem.getShaderFogEnd();
        float newEnd = Math.min(end, 48f);
        RenderSystem.setShaderFogStart(start + (4f - start) * tigerdungeons$density);
        RenderSystem.setShaderFogEnd(end + (newEnd - end) * tigerdungeons$density);
    }
}
