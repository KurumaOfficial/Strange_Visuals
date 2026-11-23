package dev.kuruma.hooks.mixin;

import dev.kuruma.api.client.OverrideSlots.OverlayEffect;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.Camera;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.state.ParticlesRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Leaves the world's particles out of the frame while they are hidden; they keep ticking. */
@Mixin(ParticleEngine.class)
abstract class ParticleEngineMixin {

    @Inject(method = "extract", at = @At("HEAD"), cancellable = true)
    private void kuruma$hide(ParticlesRenderState state, Frustum frustum, Camera camera, float partialTick,
                             CallbackInfo callback) {
        if (RuntimeBridge.hideVanillaOverlay(OverlayEffect.PARTICLES)) {
            state.reset();
            callback.cancel();
        }
    }
}
