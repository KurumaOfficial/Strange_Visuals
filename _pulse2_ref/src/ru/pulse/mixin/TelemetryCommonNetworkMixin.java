package ru.pulse.mixin;

import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.network.DisconnectionDetails;
import net.minecraft.network.protocol.common.ClientboundResourcePackPushPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.qQ;

@Mixin({ClientCommonPacketListenerImpl.class})
public class TelemetryCommonNetworkMixin {
   @Inject(
      method = {"onDisconnect"},
      at = {@At("HEAD")}
   )
   private void pulse$telemetryDisconnected(DisconnectionDetails var1, CallbackInfo var2) {
      qQ.a(var1 == null ? null : var1.reason());
   }

   @Inject(
      method = {"handleResourcePackPush"},
      at = {@At("RETURN")}
   )
   private void pulse$telemetryResourcePack(ClientboundResourcePackPushPacket var1, CallbackInfo var2) {
      qQ.a(var1.url(), var1.hash());
   }
}
