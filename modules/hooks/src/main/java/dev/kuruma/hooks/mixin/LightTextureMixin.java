package dev.kuruma.hooks.mixin;

import dev.kuruma.api.render.BrightService;
import dev.kuruma.api.render.LightService;
import dev.kuruma.core.KurumaCore;
import net.minecraft.client.renderer.LightTexture;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/**
 * Applies the Bright gamma and Light colors while rebuilding the vanilla lightmap.
 *
 * <p>Every hook is a no-op while its feature is disabled. The Light hooks replace the two
 * {@code Std140Builder.putVec3} arguments (sky light and ambient/block light) with the resolved
 * color.</p>
 */
@Mixin(LightTexture.class)
public abstract class LightTextureMixin {
    @ModifyVariable(method = "updateLightTexture", at = @At("STORE"), index = 16)
    private float kuruma$brightness(float gamma) {
        BrightService bright = KurumaCore.brightService();
        if (bright == null || !bright.active()) {
            return gamma;
        }
        return Math.max(gamma, bright.brightness() * 10.0f);
    }

    @ModifyArg(
        method = "updateLightTexture",
        at = @At(
            value = "INVOKE",
            target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putVec3(Lorg/joml/Vector3fc;)Lcom/mojang/blaze3d/buffers/Std140Builder;",
            ordinal = 0
        ),
        index = 0
    )
    private Vector3fc kuruma$skyLightColor(Vector3fc original) {
        return kuruma$lightColor(original);
    }

    @ModifyArg(
        method = "updateLightTexture",
        at = @At(
            value = "INVOKE",
            target = "Lcom/mojang/blaze3d/buffers/Std140Builder;putVec3(Lorg/joml/Vector3fc;)Lcom/mojang/blaze3d/buffers/Std140Builder;",
            ordinal = 1
        ),
        index = 0
    )
    private Vector3fc kuruma$ambientLightColor(Vector3fc original) {
        return kuruma$lightColor(original);
    }

    private static Vector3fc kuruma$lightColor(Vector3fc original) {
        LightService light = KurumaCore.lightService();
        if (light == null || !light.active()) {
            return original;
        }
        return new Vector3f(light.red(), light.green(), light.blue());
    }
}
