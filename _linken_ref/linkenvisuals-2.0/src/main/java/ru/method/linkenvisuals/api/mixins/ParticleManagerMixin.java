package ru.method.linkenvisuals.api.mixins;

import ru.method.linkenvisuals.LinkenVisuals;
import ru.method.linkenvisuals.modules.impl.render.NoRender;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.client.particle.ParticleTextureSheet;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumerProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Queue;

@Mixin(ParticleManager.class)
public abstract class ParticleManagerMixin {

    private static boolean shouldSkipParticles() {
        NoRender noRender = LinkenVisuals.getInstance().getModuleManager().getModule(NoRender.class);
        return noRender != null && noRender.isToggled() && noRender.particles.getValue();
    }

    @Inject(method = "renderParticles(Lnet/minecraft/client/render/Camera;FLnet/minecraft/client/render/VertexConsumerProvider$Immediate;)V", at = @At("HEAD"), cancellable = true)
    public void renderParticles(CallbackInfo ci) {
        if (shouldSkipParticles()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderCustomParticles", at = @At("HEAD"), cancellable = true)
    private static void renderCustomParticles(Camera camera, float tickDelta, VertexConsumerProvider.Immediate vertexConsumers, Queue<Particle> particles, CallbackInfo ci) {
        if (shouldSkipParticles()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderParticles(Lnet/minecraft/client/render/Camera;FLnet/minecraft/client/render/VertexConsumerProvider$Immediate;Lnet/minecraft/client/particle/ParticleTextureSheet;Ljava/util/Queue;)V", at = @At("HEAD"), cancellable = true)
    private static void renderParticles(Camera camera, float tickDelta, VertexConsumerProvider.Immediate vertexConsumers, ParticleTextureSheet sheet, Queue<Particle> particles, CallbackInfo ci) {
        if (shouldSkipParticles()) {
            ci.cancel();
        }
    }
}
