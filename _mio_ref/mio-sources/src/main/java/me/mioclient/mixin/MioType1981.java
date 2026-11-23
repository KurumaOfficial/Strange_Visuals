package me.mioclient.mixin;

import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.PacketApplyBatcher;
import net.minecraft.network.listener.PacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.server.integrated.IntegratedServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PacketApplyBatcher.class)
public abstract class MioType1981 {
   @Unique
   private final AtomicBoolean m$$juJ54cEBOjIgwNsR5K2LTVPIibRX8YYc4Hps83P6NmWtMHfmBHG4mjhePnXQOgBLs0qMTsFLN13TjJG13oR2WW0aaM41RT0yT = new AtomicBoolean();
   private static int protectionSeed;

   @Inject(method = "add(Lnet/minecraft/network/listener/PacketListener;Lnet/minecraft/network/packet/Packet;)V", at = @At("TAIL"))
   private void m$$ZKRMZcYmnU76FFu7fIp3KqqrxJq9gDrUgCAhrUAYmAdgZbVGZ5XPTGnTN264tTtUCnZ243xVNXmuzEewbs48tTjwSYxRaKuXr(
      PacketListener var1, Packet var2, CallbackInfo var3
   ) {
      IntegratedServer var4 = MinecraftClient.getInstance().getServer();
      PacketApplyBatcher var5 = (PacketApplyBatcher)(java.lang.Object)(this);
      if (var4 != null && var4.getPacketApplyBatcher() == var5) {
         if (this.m$$juJ54cEBOjIgwNsR5K2LTVPIibRX8YYc4Hps83P6NmWtMHfmBHG4mjhePnXQOgBLs0qMTsFLN13TjJG13oR2WW0aaM41RT0yT.compareAndSet(false, true)) {
            var4.execute(() -> {
               this.m$$juJ54cEBOjIgwNsR5K2LTVPIibRX8YYc4Hps83P6NmWtMHfmBHG4mjhePnXQOgBLs0qMTsFLN13TjJG13oR2WW0aaM41RT0yT.set(false);
               var5.apply();
            });
         }
      }
   }
}
