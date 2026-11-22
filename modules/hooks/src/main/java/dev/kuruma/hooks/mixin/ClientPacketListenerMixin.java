package dev.kuruma.hooks.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Times the server's time updates for the TPS reading, and reports totem pops. The tail of
 * {@code handleSetTime} is reached only on the client thread: on the network thread vanilla hands
 * the packet over and leaves early by throwing. The entity event's only particle emitter is the
 * totem's; it is skipped when a feature draws its own particles, the sound and the pop-up totem stay.
 */
@Mixin(ClientPacketListener.class)
abstract class ClientPacketListenerMixin {

    @Inject(method = "handleSetTime", at = @At("TAIL"))
    private void kuruma$setTime(ClientboundSetTimePacket packet, CallbackInfo callbackInfo) {
        RuntimeBridge.serverTime();
    }

    @Inject(method = "sendChat", at = @At("HEAD"), cancellable = true)
    private void kuruma$clientChatCommand(String message, CallbackInfo callbackInfo) {
        if (message.startsWith(".") && RuntimeBridge.clientCommand(message)) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = "sendCommand", at = @At("HEAD"), cancellable = true)
    private void kuruma$clientCommand(String command, CallbackInfo callbackInfo) {
        if (RuntimeBridge.clientCommand(command)) {
            callbackInfo.cancel();
        }
    }

    @WrapWithCondition(method = "handleEntityEvent", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/client/particle/ParticleEngine;createTrackingEmitter(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/core/particles/ParticleOptions;I)V"))
    private boolean kuruma$totemPop(ParticleEngine engine, Entity entity, ParticleOptions particle, int lifetime) {
        return !RuntimeBridge.totemPopped(entity);
    }
}
