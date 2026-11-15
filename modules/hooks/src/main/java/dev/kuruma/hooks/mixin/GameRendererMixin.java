package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.renderer.GameRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Projects the world with the overriding aspect ratio.
 *
 * <p>In a perspective matrix the horizontal scale is the vertical one divided by the aspect ratio,
 * so replacing that one element is the whole change; field of view, clip planes and the vertical
 * axis stay vanilla's.
 */
@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {

    @Inject(method = "getProjectionMatrix", at = @At("RETURN"))
    private void kuruma$aspectRatio(float partialTick, CallbackInfoReturnable<Matrix4f> callbackInfo) {
        Float ratio = RuntimeBridge.override(OverrideSlots.ASPECT_RATIO);
        if (ratio == null || ratio <= 0.0f) {
            return;
        }
        Matrix4f matrix = callbackInfo.getReturnValue();
        matrix.m00(matrix.m11() / ratio);
    }
}
