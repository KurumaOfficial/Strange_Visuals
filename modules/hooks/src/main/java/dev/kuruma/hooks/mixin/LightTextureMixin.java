package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.renderer.LightTexture;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

/**
 * Brightens and tints the light texture.
 *
 * <p>Both values are rewritten as {@code updateLightTexture} stores them into the light uniform
 * block: the gamma is raised to at least the overriding minimum, and the sky and block light colours
 * are replaced by the overriding colour. Without overrides every value is vanilla's.
 */
@Mixin(LightTexture.class)
public abstract class LightTextureMixin {

    /** Reused for the replaced colour; the light texture is updated on the render thread only. */
    @Unique
    private final Vector3f kuruma$lightColor = new Vector3f();

    @ModifyArg(
        method = "updateLightTexture",
        at = @At(value = "INVOKE",
            target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putFloat(F)Lcom/mojang/blaze3d/buffers/Std140Builder;",
            ordinal = 6),
        index = 0
    )
    private float kuruma$gamma(float vanilla) {
        Float minimum = RuntimeBridge.override(OverrideSlots.MIN_GAMMA);
        return minimum == null ? vanilla : Math.max(vanilla, minimum);
    }

    @ModifyArg(
        method = "updateLightTexture",
        at = @At(value = "INVOKE",
            target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putVec3(Lorg/joml/Vector3fc;)Lcom/mojang/blaze3d/buffers/Std140Builder;",
            ordinal = 0),
        index = 0
    )
    private Vector3fc kuruma$skyLight(Vector3fc vanilla) {
        return lightColor(vanilla);
    }

    @ModifyArg(
        method = "updateLightTexture",
        at = @At(value = "INVOKE",
            target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putVec3(Lorg/joml/Vector3fc;)Lcom/mojang/blaze3d/buffers/Std140Builder;",
            ordinal = 1),
        index = 0
    )
    private Vector3fc kuruma$blockLight(Vector3fc vanilla) {
        return lightColor(vanilla);
    }

    @Unique
    private Vector3fc lightColor(Vector3fc vanilla) {
        Integer rgb = RuntimeBridge.override(OverrideSlots.LIGHT_COLOR);
        if (rgb == null) {
            return vanilla;
        }
        return kuruma$lightColor.set((rgb >> 16 & 0xFF) / 255.0f, (rgb >> 8 & 0xFF) / 255.0f, (rgb & 0xFF) / 255.0f);
    }
}
