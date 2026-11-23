package me.mioclient.mixin;

import me.mioclient.NoPacketKickModule;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.ClientCommonNetworkHandler;
import net.minecraft.network.DisconnectionInfo;
import net.minecraft.network.NetworkPhase;
import net.minecraft.network.listener.PacketListener;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientCommonNetworkHandler.class)
public abstract class MioType1939 implements PacketListener {
   private static NoPacketKickModule m$$gvNGkrTyRNsBBT2OwcVRoq1T8WaA04FFoFqzU5GPCkBprVrfSjNkTatWfQAd0vG948el08BxouchHQONSRK0kGlfmQijAsLST;

   @Inject(method = "onDisconnected", at = @At("HEAD"), cancellable = true)
   public void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(DisconnectionInfo var1, CallbackInfo var2) {
      if (((NoPacketKickModule)NativeBridge.module(NoPacketKickModule.class)).isToggled()
         && this.getPhase() == NetworkPhase.PLAY
         && var1.reason().getString().contains("io.netty.handler.codec.DecoderException")) {
         var2.cancel();
      }
   }
}
