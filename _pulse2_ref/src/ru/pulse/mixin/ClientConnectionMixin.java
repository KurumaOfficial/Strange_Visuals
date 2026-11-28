package ru.pulse.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.Connection;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.bO;
import pulse.cf;

@Environment(EnvType.CLIENT)
@Mixin({Connection.class})
public class ClientConnectionMixin {
   @Inject(
      method = {"genericsFtw"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static <T extends PacketListener> void onHandlePacket(Packet<T> var0, PacketListener var1, CallbackInfo var2) {
      if (bO.a.isListening(cf.class)) {
         cf var3 = new cf(var0, cf.a.b);
         bO.a.post(var3);
         if (var3.c()) {
            var2.cancel();
         }
      }
   }

   @Inject(
      method = {"send(Lnet/minecraft/network/protocol/Packet;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onSendPacket(Packet<?> var1, CallbackInfo var2) {
      if (bO.a.isListening(cf.class)) {
         cf var3 = new cf(var1, cf.a.a);
         bO.a.post(var3);
         if (var3.c()) {
            var2.cancel();
         }
      }
   }
}
