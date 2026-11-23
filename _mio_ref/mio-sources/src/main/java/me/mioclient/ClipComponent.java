package me.mioclient;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.VehicleMoveC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket.OnGroundOnly;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public final class ClipComponent extends MioType0758 {
   public ClipComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var2 = "v";
      LiteralArgumentBuilder var10001 = MioType0758.literal(var2);
      String var10002 = recoveredText$1();
      FloatArgumentType var4 = FloatArgumentType.floatArg();
      String var3 = var10002;
      RequiredArgumentBuilder var21 = MioType0758.argument(var3, var4);
      Command var6 = var1x -> {
         String var10001x = recoveredText$1();
         Class<Float> var5x = Float.class;
         String var4x = var10001x;
         CommandContext<?> var3x = var1x;
         Float var6x = var3x.getArgument(var4x, var5x);
         float var10000x = var6x;
         int var7x = -971227136;
         int var8x = 1176256512;
         float var11x = 10000.0F;
         float var10x = -10000.0F;
         float var9x = var10000x;
         float var2x = Math.clamp(var9x, var10x, var11x);
         boolean var14x = false;
         float var13x = var2x;
         ClipComponent var12x = this;
         var12x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13x, var14x);
         String var15x = recoveredText$2();
         MutableText var63 = Text.literal(var15x);
         String var10002x = recoveredText$3();
         Object[] var10003 = new Object[1];
         float var16x = var2x;
         var10003[0] = var16x;
         Object[] var18x = var10003;
         String var17x = var10002x;
         var10002x = var17x.formatted(var18x);
         int var21x = 748611929;
         String var20x = var10002x;
         ClipComponent var19x = this;
         MutableText var23x = var19x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var20x, var21x);
         MutableText var22x = var63;
         MutableText var64 = var22x.append((Text)var23x);
         String var25 = recoveredText$5();
         MutableText var24 = var64;
         MutableText var65 = var24.append(var25);
         MessageSignatureData var27 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var26 = var65;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var26, var27);
         ClientPlayerEntity var28 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((Entity)var28).hasVehicle()) {
            ClientPlayerEntity var29 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Entity var68 = ((Entity)var29).getVehicle();
            ClientPlayerEntity var30 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Entity var31 = ((Entity)var30).getVehicle();
            double var71 = var31.getX();
            ClientPlayerEntity var32 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Entity var33 = ((Entity)var32).getVehicle();
            double var75 = var33.getY() + var2x;
            ClientPlayerEntity var34 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Entity var35 = ((Entity)var34).getVehicle();
            double var41 = var35.getZ();
            double var39 = var75;
            double var37 = var71;
            Entity var36 = var68;
            var36.setPosition(var37, var39, var41);
            return 1;
         } else {
            ClientPlayerEntity var43;
            ClientPlayerEntity var66 = var43 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var69 = ((Entity)var43).getX();
            ClientPlayerEntity var44 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var73 = ((Entity)var44).getY() + var2x;
            ClientPlayerEntity var45 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var51 = ((Entity)var45).getZ();
            double var49 = var73;
            double var47 = var69;
            ClientPlayerEntity var46 = var66;
            ((Entity)var46).setPosition(var47, var49, var51);
            ClientPlayerEntity var53 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var67 = ((Entity)var53).getX();
            ClientPlayerEntity var54 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var70 = ((Entity)var54).getY();
            ClientPlayerEntity var55 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var74 = ((Entity)var55).getZ();
            boolean var62 = true;
            double var60 = var74;
            double var58 = var70;
            double var56 = var67;
            MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var56, var58, var60, var62);
            return 1;
         }
      };
      RequiredArgumentBuilder var5 = var21;
      ArgumentBuilder var8 = var5.executes(var6);
      LiteralArgumentBuilder var7 = var10001;
      ArgumentBuilder var10 = var7.then(var8);
      LiteralArgumentBuilder var9 = var1;
      LiteralArgumentBuilder var10000 = (LiteralArgumentBuilder)var9.then(var10);
      String var11 = "h";
      var10001 = MioType0758.literal(var11);
      var10002 = recoveredText$1();
      FloatArgumentType var13 = FloatArgumentType.floatArg();
      String var12 = var10002;
      RequiredArgumentBuilder var23 = MioType0758.argument(var12, var13);
      Command var15 = var1x -> {
         String var10001x = recoveredText$1();
         Class<Float> var9x = Float.class;
         String var8x = var10001x;
         CommandContext<?> var7x = var1x;
         Float var10x = var7x.getArgument(var8x, var9x);
         float var10000x = var10x;
         int var11x = -874192448;
         int var12x = 1273291200;
         float var15x = 3.0E7F;
         float var14x = -3.0E7F;
         float var13x = var10000x;
         float var2x = Math.clamp(var13x, var14x, var15x);
         ClientPlayerEntity var16x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var17x = ((Entity)var16x).getYaw()
            + MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
         double var19x = Math.toRadians(var17x);
         double var3x = Math.cos(var19x);
         ClientPlayerEntity var21x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var22x = ((Entity)var21x).getYaw()
            + MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
         double var24 = Math.toRadians(var22x);
         double var5x = Math.sin(var24);
         boolean var28 = true;
         float var27 = var2x;
         ClipComponent var26 = this;
         var26.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var27, var28);
         String var29 = recoveredText$2();
         MutableText var77 = Text.literal(var29);
         String var10002x = recoveredText$3();
         Object[] var10003 = new Object[1];
         float var30 = var2x;
         var10003[0] = var30;
         Object[] var32 = var10003;
         String var31 = var10002x;
         var10002x = var31.formatted(var32);
         int var35 = 748611929;
         String var34 = var10002x;
         ClipComponent var33 = this;
         MutableText var37 = var33.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var34, var35);
         MutableText var36 = var77;
         MutableText var78 = var36.append((Text)var37);
         String var39 = recoveredText$4();
         MutableText var38 = var78;
         MutableText var79 = var38.append(var39);
         MessageSignatureData var41 = MioType0941.m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S;
         MutableText var40 = var79;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var40, var41);
         ClientPlayerEntity var42 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((Entity)var42).hasVehicle()) {
            ClientPlayerEntity var43 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Entity var82 = ((Entity)var43).getVehicle();
            ClientPlayerEntity var44 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Entity var45 = ((Entity)var44).getVehicle();
            double var85 = var45.getX() + var2x * var3x;
            ClientPlayerEntity var46 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Entity var47 = ((Entity)var46).getVehicle();
            double var89 = var47.getY();
            ClientPlayerEntity var48 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Entity var49 = ((Entity)var48).getVehicle();
            double var55 = var49.getZ() + var2x * var5x;
            double var53 = var89;
            double var51 = var85;
            Entity var50 = var82;
            var50.setPosition(var51, var53, var55);
            return 1;
         } else {
            ClientPlayerEntity var57;
            ClientPlayerEntity var80 = var57 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var83 = ((Entity)var57).getX() + var2x * var3x;
            ClientPlayerEntity var58 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var87 = ((Entity)var58).getY();
            ClientPlayerEntity var59 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var65 = ((Entity)var59).getZ() + var2x * var5x;
            double var63 = var87;
            double var61 = var83;
            ClientPlayerEntity var60 = var80;
            ((Entity)var60).setPosition(var61, var63, var65);
            ClientPlayerEntity var67 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var81 = ((Entity)var67).getX();
            ClientPlayerEntity var68 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var84 = ((Entity)var68).getY();
            ClientPlayerEntity var69 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var88 = ((Entity)var69).getZ();
            boolean var76 = true;
            double var74 = var88;
            double var72 = var84;
            double var70 = var81;
            MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var70, var72, var74, var76);
            return 1;
         }
      };
      RequiredArgumentBuilder var14 = var23;
      ArgumentBuilder var17 = var14.executes(var15);
      LiteralArgumentBuilder var16 = var10001;
      ArgumentBuilder var19 = var16.then(var17);
      LiteralArgumentBuilder var18 = var10000;
      var18.then(var19);
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(float var1, boolean var2) {
      float var10000;
      if (var2) {
         int var6 = 1091567616;
         var10000 = 9.0F;
      } else {
         int var7 = 1092616192;
         var10000 = 10.0F;
      }

      float var3 = var10000;
      float var8 = var1 / var3;
      double var9 = Math.abs(var8);
      int var4 = (int)Math.ceil(var9);
      if (var4 > 20) {
         var4 = 1;
      }

      for (int var5 = 0; var5 < var4 - 1; var5++) {
         ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((Entity)var11).hasVehicle()) {
            ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Entity var13 = ((Entity)var12).getVehicle();
            VehicleMoveC2SPacket var14 = VehicleMoveC2SPacket.fromVehicle(var13);
            MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var14);
         } else {
            OnGroundOnly var15 = new OnGroundOnly(
               true, m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.horizontalCollision
            );
            MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var15);
         }
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "clip";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "value";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Clipped ";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "%.1f";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return " blocks horizontally.";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return " blocks vertically.";
   }
}
