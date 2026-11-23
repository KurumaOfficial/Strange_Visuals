package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.math.MathHelper;

public final class PitchComponent extends MioType0758 {
   public PitchComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var10001 = recoveredText$0();
      int var2 = -1423680257;
      MioType1117 var4 = MioType1117.relativeFloatArg(var2);
      String var3 = var10001;
      RequiredArgumentBuilder var9 = MioType0758.argument(var3, var4);
      Command var6 = var0 -> {
         String var10001x = recoveredText$0();
         Class<MioType1117.MioType1118> var5x = MioType1117.MioType1118.class;
         String var4x = var10001x;
         CommandContext<?> var3x = var0;
         MioType1117.MioType1118 var1x = var3x.getArgument(var4x, var5x);
         MioType1117.MioType1118 var6x = var1x;
         float var2x = var6x.a();
         MioType1117.MioType1118 var7x = var1x;
         if (var7x.b()) {
            ClientPlayerEntity var8x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            var2x += ((Entity)var8x).getPitch();
         }

         float var18 = -MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
         float var11 = MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
         float var10 = var18;
         float var9x = var2x;
         var2x = MathHelper.clamp(var9x, var10, var11);
         float var13 = var2x;
         ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ((Entity)var12).setPitch(var13);
         String var14 = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2x)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$1());
         MutableText var10000 = Text.literal(var14);
         MessageSignatureData var16 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var15 = var10000;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var15, var16);
         return 1;
      };
      RequiredArgumentBuilder var5 = var9;
      ArgumentBuilder var8 = var5.executes(var6);
      LiteralArgumentBuilder var7 = var1;
      var7.then(var8);
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "pitch";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Player's pitch has been set to \u0001.";
   }
}
