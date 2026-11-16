package dev.kuruma.hooks.mixin;

import dev.kuruma.hooks.RuntimeBridge;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Times the server's time updates for the TPS reading. The tail is reached only on the client
 * thread: on the network thread vanilla hands the packet over and leaves early by throwing.
 */
@Mixin(ClientPacketListener.class)
abstract class ClientPacketListenerMixin {

    @Inject(method = "handleSetTime", at = @At("TAIL"))
    private void kuruma$setTime(ClientboundSetTimePacket packet, CallbackInfo callbackInfo) {
        RuntimeBridge.serverTime();
    }
}
