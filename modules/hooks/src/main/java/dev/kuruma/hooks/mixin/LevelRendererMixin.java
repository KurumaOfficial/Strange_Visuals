package dev.kuruma.hooks.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.state.LevelRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Lets features draw into the world after entities, with the main pass's buffers and camera-
 * relative pose, and hides vanilla's block outline when a feature draws its own.
 */
@Mixin(LevelRenderer.class)
abstract class LevelRendererMixin {

    @Inject(method = "renderBlockOutline", at = @At("HEAD"), cancellable = true)
    private void kuruma$world(MultiBufferSource.BufferSource buffers, PoseStack pose, boolean translucent,
                              LevelRenderState state, CallbackInfo callbackInfo) {
        RuntimeBridge.renderWorld(pose, buffers);
        if (RuntimeBridge.blockOutlineHidden()) {
            callbackInfo.cancel();
        }
    }
}
