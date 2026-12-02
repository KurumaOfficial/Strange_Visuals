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

/**
 * Leaves the world's particles out of the frame while they are hidden (they keep ticking), and tunes the
 * look of chosen kinds as they are created (ADR-0311).
 */
@Mixin(ParticleEngine.class)
abstract class ParticleEngineMixin {

    @Inject(method = "createParticle", at = @At("HEAD"), cancellable = true)
    private void kuruma$noUnderwaterParticles(net.minecraft.core.particles.ParticleOptions options, double x, double y,
                                              double z, double vx, double vy, double vz,
                                              org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable<
                                                  net.minecraft.client.particle.Particle> callback) {
        if (dev.kuruma.hooks.ParticleFilter.underwater(options.getType())
            && RuntimeBridge.hideVanillaOverlay(OverlayEffect.UNDERWATER_PARTICLES)) {
            callback.setReturnValue(null);
        }
    }

    @Inject(method = "createParticle", at = @At("HEAD"), cancellable = true)
    private void kuruma$thin(net.minecraft.core.particles.ParticleOptions options, double x, double y, double z,
                             double vx, double vy, double vz,
                             org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable<
                                 net.minecraft.client.particle.Particle> callback) {
        if (dev.kuruma.hooks.ParticleTweaks.thin((ParticleEngine) (Object) this, options, x, y, z, vx, vy, vz)) {
            callback.setReturnValue(null);
        }
    }

    @Inject(method = "createParticle", at = @At("RETURN"))
    private void kuruma$tune(net.minecraft.core.particles.ParticleOptions options, double x, double y, double z,
                             double vx, double vy, double vz,
                             org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable<
                                 net.minecraft.client.particle.Particle> callback) {
        dev.kuruma.hooks.ParticleTweaks.tune(options, callback.getReturnValue());
    }

    @Inject(method = "extract", at = @At("HEAD"), cancellable = true)
    private void kuruma$hide(ParticlesRenderState state, Frustum frustum, Camera camera, float partialTick,
                             CallbackInfo callback) {
        if (RuntimeBridge.hideVanillaOverlay(OverlayEffect.PARTICLES)) {
            state.reset();
            callback.cancel();
        }
    }
}
