package dev.kuruma.hooks.mixin;

import dev.kuruma.core.KurumaCore;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.game.ClientboundSetTimePacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Records the server time-packet cadence for the TPS estimate.
 *
 * <p>The hook is read-only and does not alter packet handling.</p>
 */
@Mixin(ClientPacketListener.class)
public abstract class ClientPacketListenerMixin {
    @Inject(method = "handleSetTime", at = @At("HEAD"))
    private void kuruma$recordServerTime(ClientboundSetTimePacket packet, CallbackInfo callbackInfo) {
        KurumaCore.recordServerTimePacket();
    }
}
