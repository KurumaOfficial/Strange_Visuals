package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.OverrideSlots;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.renderer.GameRenderer;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Projects the world with the overriding aspect ratio, and marks the hand pass (ADR-0020).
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

    /** Just before the depth buffer is cleared for the hand: the screen holds the world alone. */
    @Inject(method = "renderLevel", at = @At(value = "INVOKE",
        target = "Lcom/mojang/blaze3d/systems/CommandEncoder;clearDepthTexture(Lcom/mojang/blaze3d/textures/GpuTexture;D)V"))
    private void kuruma$beforeHand(net.minecraft.client.DeltaTracker deltaTracker, CallbackInfo callbackInfo) {
        RuntimeBridge.beforeHand();
    }

    /** Once the hand and the screen effects with it are drawn: the depth buffer holds the hand alone. */
    @Inject(method = "renderLevel", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;endBatch()V", ordinal = 0, shift = At.Shift.AFTER))
    private void kuruma$afterHand(net.minecraft.client.DeltaTracker deltaTracker, CallbackInfo callbackInfo) {
        RuntimeBridge.afterHand();
    }
}
