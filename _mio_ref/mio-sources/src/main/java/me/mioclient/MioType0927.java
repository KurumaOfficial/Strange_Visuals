package me.mioclient;

import io.netty.buffer.Unpooled;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;

public final class MioType0927 implements MioContract1416 {
   private MioType0927() {
   }

   public static Entity m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(PlayerInteractEntityC2SPacket var0) {
      PacketByteBuf var1 = new PacketByteBuf(Unpooled.buffer());
      var0.write(var1);
      ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      PacketByteBuf var2 = var1;
      int var4 = var2.readVarInt();
      ClientWorld var3 = var10000;
      return var3.getEntityById(var4);
   }

   public static MioType0927.MioEnum0928 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      PlayerInteractEntityC2SPacket var0
   ) {
      PacketByteBuf var1 = new PacketByteBuf(Unpooled.buffer());
      var0.write(var1);
      PacketByteBuf var2 = var1;
      var2.readVarInt();
      Class<MioType0927.MioEnum0928> var4 = MioType0927.MioEnum0928.class;
      PacketByteBuf var3 = var1;
      return (MioType0927.MioEnum0928)var3.readEnumConstant(var4);
   }

   public enum MioEnum0928 {
      INTERACT,
      ATTACK,
      INTERACT_AT;

      // $VF: synthetic method
      private static MioType0927.MioEnum0928[] m$$NltI9hxy6SpD7NCxIJTCY5tAlSARgjQZMWtQiUsNmZY4LUAE6xnl3kafOAwQxXnfTji2ltTxC2u8U8A2Tr7J0XeTqd8dv7SCZ() {
         return new MioType0927.MioEnum0928[]{INTERACT, ATTACK, INTERACT_AT};
      }
   }
}
