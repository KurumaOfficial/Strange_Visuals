package me.mioclient;

import java.util.Iterator;
import java.util.List;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class MioType1758 extends MioType0207 {
   private static AutoMaceModule m$$lEK5k8oAk7DIndNdWQ5qFqRo1iBZ2yODdeDtXLhwz7L4eeLDLFmIVqozGaJgDmUz2ZF3vndmASN1gEypP9h5Lmnk5q9UsRNno;
   private boolean m$$UHTbumYF2YeGVQEylMRuAS1zS2D4lLEjLkRpKda11woBRSd3olNE7Xqh8YDiP4GM37vfLIvwaJAXxuE9mt6vea4LkJOJY33Fc;
   private boolean m$$pgQOeCmlCqBDKqeXG7OoyOgoPZC2XBCGskFHcEVEnG4TIdC9ydGLr9b3HvjqHs9528zaDTWDycids1qXmrNsumKDE89WGRojx;
   private boolean m$$xUwmIGOri0lwzOyVhyMj3odYzkSKmFGACT7N48JXStkMNo9B4Bdk4Q7B7eFx0YuxBOyx0PNohlPrUQNrVSLy1rukoo0wtaexm;
   private float m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
   private float m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB;
   private static int protectionSeed = -1518918832;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] i;
   private static final String[] j;

   public MioType1758(ElytraFlyModule var1) {
      super(var1);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1362 var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (MioType0869.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((LivingEntity)var2)) {
         this.m$$UHTbumYF2YeGVQEylMRuAS1zS2D4lLEjLkRpKda11woBRSd3olNE7Xqh8YDiP4GM37vfLIvwaJAXxuE9mt6vea4LkJOJY33Fc = false;
      }

      int var4 = -2077687839;
      MioType1758 var3 = this;
      if (var3.m$$AZwfCB4iNtYvfxrVhjtWJBw9cfnutArLvacFdpSNbjSLmIoh4sNPs8IzysGud4mUCa2yO0W0izseJ9BiM27LPIwNjRvJgvwvc(var4)) {
         int var6 = 1153642027;
         MioType1758 var5 = this;
         if (var5.m$$iZou0G61q9RgxYndTwyocawGz4P07jfF7yhblI6uOQuFIq6guduNl1sVa3Rpp0Czi4hhLG8IhKow3ithFBJodJoPdMmGLrxh8(var6)) {
            MioType0042 var7 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$1B9Pnbw2Wc4vFzHz5KOXaFsPTpNtBFmqIZER4WN0CJweXRMrv8XrHqmGork7Qwcr2qm5g1BMLuHv3fSRCdE7oK9pGCsrumgk7;
            if (var7.getValue() == ElytraFlyModule.MioEnum0825.STATIC) {
               AutoMaceModule var8 = (AutoMaceModule)NativeBridge.module(AutoMaceModule.class);
               if (var8.isToggled()) {
                  AutoMaceModule var10000 = (AutoMaceModule)NativeBridge.module(AutoMaceModule.class);
                  int var10 = -630469948;
                  AutoMaceModule var9 = var10000;
                  if (var9.m$$PiRI9hlbMvM38bRATdXHZiCtRGDei21hoB7cxAMKEb7yiG83hU5x84fqm7tbrffLMmTcG3VPgTgeTTeuAdP89DwDp2PuwyGqQ(var10)) {
                     return;
                  }
               }

               Vec3d var12 = Vec3d.ZERO;
               MioType1362 var11 = var1;
               var11.setVelocity(var12);
            }
         }
      }
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0510 var1) {
      ElytraFlyModule var3 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
      MioType1530 var2 = MioClient.m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B;
      var2.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var3);
      AutoMaceModule var4 = (AutoMaceModule)NativeBridge.module(AutoMaceModule.class);
      if (var4.isToggled()) {
         AutoMaceModule var10000 = (AutoMaceModule)NativeBridge.module(AutoMaceModule.class);
         int var6 = -630469948;
         AutoMaceModule var5 = var10000;
         if (var5.m$$PiRI9hlbMvM38bRATdXHZiCtRGDei21hoB7cxAMKEb7yiG83hU5x84fqm7tbrffLMmTcG3VPgTgeTTeuAdP89DwDp2PuwyGqQ(var6)) {
            return;
         }
      }

      MioType1758 var7 = this;
      if (!var7.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         MioType0042 var8 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$1B9Pnbw2Wc4vFzHz5KOXaFsPTpNtBFmqIZER4WN0CJweXRMrv8XrHqmGork7Qwcr2qm5g1BMLuHv3fSRCdE7oK9pGCsrumgk7;
         if (var8.getValue() == ElytraFlyModule.MioEnum0825.TIMER) {
            int var10 = 1153642027;
            MioType1758 var9 = this;
            if (var9.m$$iZou0G61q9RgxYndTwyocawGz4P07jfF7yhblI6uOQuFIq6guduNl1sVa3Rpp0Czi4hhLG8IhKow3ithFBJodJoPdMmGLrxh8(var10)) {
               this.m$$UHTbumYF2YeGVQEylMRuAS1zS2D4lLEjLkRpKda11woBRSd3olNE7Xqh8YDiP4GM37vfLIvwaJAXxuE9mt6vea4LkJOJY33Fc = true;
               int var12 = -2077687839;
               MioType1758 var11 = this;
               if (var11.m$$AZwfCB4iNtYvfxrVhjtWJBw9cfnutArLvacFdpSNbjSLmIoh4sNPs8IzysGud4mUCa2yO0W0izseJ9BiM27LPIwNjRvJgvwvc(var12)) {
                  int var13 = 1017370378;
                  float var16 = 0.02F;
                  ElytraFlyModule var15 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
                  MioType1530 var14 = MioClient.m$$WRejyGPm5pILDgkzcz68gtQ1miLBoRpezvEgBiJY1NXvANrotcLwz4M81MbM6eTyiIoehQErk4fobR7Xa9jdV9hbT3iIHLT1B;
                  var14.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var15, var16);
               }

               return;
            }
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1144 var1) {
      AutoMaceModule var2 = (AutoMaceModule)NativeBridge.module(AutoMaceModule.class);
      if (var2.isToggled()) {
         AutoMaceModule var10000 = (AutoMaceModule)NativeBridge.module(AutoMaceModule.class);
         int var4 = -630469948;
         AutoMaceModule var3 = var10000;
         if (var3.m$$PiRI9hlbMvM38bRATdXHZiCtRGDei21hoB7cxAMKEb7yiG83hU5x84fqm7tbrffLMmTcG3VPgTgeTTeuAdP89DwDp2PuwyGqQ(var4)) {
            return;
         }
      }

      float var6 = this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
      MioType1144 var5 = var1;
      var5.setYaw(var6);
      float var8 = this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB;
      MioType1144 var7 = var1;
      var7.setPitch(var8);
   }

   @Override
   public void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(MioType0516 var1) {
      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!MioType0869.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((LivingEntity)var6)) {
         AutoMaceModule var7 = (AutoMaceModule)NativeBridge.module(AutoMaceModule.class);
         if (var7.isToggled()) {
            AutoMaceModule var10000 = (AutoMaceModule)NativeBridge.module(AutoMaceModule.class);
            int var9 = -630469948;
            AutoMaceModule var8 = var10000;
            if (var8.m$$PiRI9hlbMvM38bRATdXHZiCtRGDei21hoB7cxAMKEb7yiG83hU5x84fqm7tbrffLMmTcG3VPgTgeTTeuAdP89DwDp2PuwyGqQ(var9)) {
               return;
            }
         }

         int var11 = 1153642027;
         MioType1758 var10 = this;
         if (var10.m$$iZou0G61q9RgxYndTwyocawGz4P07jfF7yhblI6uOQuFIq6guduNl1sVa3Rpp0Czi4hhLG8IhKow3ithFBJodJoPdMmGLrxh8(var11)) {
            ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            float var2 = ((Entity)var12).getYaw();
            short var50 = 30823;
            long var13 = 4607182418800017408L;
            double var17 = 1.0;
            Input var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input;
            float var15 = var2;
            double[] var3 = MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var15, var16, var17
            );
            long var10001 = 6202838400156310978L;
            double var10002 = var3[1];
            double var21 = var3[0];
            double var19 = var10002;
            double var23 = Math.atan2(var19, var21);
            float var4 = (float)(
               Math.toDegrees(var23) - MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl
            );
            int var25 = -1661869041;
            if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var25)) {
               var4 = var2;
            }

            var4 += (this.m$$pgQOeCmlCqBDKqeXG7OoyOgoPZC2XBCGskFHcEVEnG4TIdC9ydGLr9b3HvjqHs9528zaDTWDycids1qXmrNsumKDE89WGRojx ? -1 : 1)
               * AntiCheatModule.m$$SffF3bMyZBrql7ZIrTAI7JEOJCVHGBUfDIW4SfQNQPmsy7uJeU4XOvALnAxv8K2NEedLTbcpuwqzElstg3cYUQuVL7l6CZC6f;
            this.m$$pgQOeCmlCqBDKqeXG7OoyOgoPZC2XBCGskFHcEVEnG4TIdC9ydGLr9b3HvjqHs9528zaDTWDycids1qXmrNsumKDE89WGRojx = !this.m$$pgQOeCmlCqBDKqeXG7OoyOgoPZC2XBCGskFHcEVEnG4TIdC9ydGLr9b3HvjqHs9528zaDTWDycids1qXmrNsumKDE89WGRojx;
            int var26 = -1082130432;
            float var5 = -1.0F;
            PlayerInput var27 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
            if (var27.jump()) {
               int var28 = -1661869041;
               var5 = MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var28)
                  ? -MioType1173.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g
                  : -MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
               int var29 = -1661869041;
               if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var29)) {
                  int var30 = 1127481344;
                  float var31 = var4 + 180.0F;
                  var4 = MathHelper.wrapDegrees(var31);
               }
            }

            PlayerInput var32 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
            if (var32.sneak()) {
               MioType0042 var33 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$44M5hbLlidMHPjJVqBeJNcdW5MbwnhcwOUc3tU2lLkOhbVTKg9GS7MjZOtMXMarnXtE82xeuAvSI7uMkJq36rghsC7w0XQR9c;
               Boolean var34 = (Boolean)var33.getValue();
               if (var34) {
                  int var35 = -1661869041;
                  float var51;
                  if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var35)) {
                     ClientPlayerEntity var36 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     var51 = ((Entity)var36).getPitch();
                  } else {
                     var51 = MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
                  }

                  var5 = var51;
               } else {
                  int var37 = -1661869041;
                  var5 = MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var37)
                     ? MioType1173.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g
                     : MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
               }
            }

            MioType0042 var38 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$1B9Pnbw2Wc4vFzHz5KOXaFsPTpNtBFmqIZER4WN0CJweXRMrv8XrHqmGork7Qwcr2qm5g1BMLuHv3fSRCdE7oK9pGCsrumgk7;
            if (var38.getValue() == ElytraFlyModule.MioEnum0825.MOTION) {
               int var40 = -2077687839;
               MioType1758 var39 = this;
               if (var39.m$$AZwfCB4iNtYvfxrVhjtWJBw9cfnutArLvacFdpSNbjSLmIoh4sNPs8IzysGud4mUCa2yO0W0izseJ9BiM27LPIwNjRvJgvwvc(var40)) {
                  if (this.m$$xUwmIGOri0lwzOyVhyMj3odYzkSKmFGACT7N48JXStkMNo9B4Bdk4Q7B7eFx0YuxBOyx0PNohlPrUQNrVSLy1rukoo0wtaexm) {
                     int var41 = 1127481344;
                     float var42 = var4 + 180.0F;
                     var4 = MathHelper.wrapDegrees(var42);
                  }

                  this.m$$xUwmIGOri0lwzOyVhyMj3odYzkSKmFGACT7N48JXStkMNo9B4Bdk4Q7B7eFx0YuxBOyx0PNohlPrUQNrVSLy1rukoo0wtaexm = !this.m$$xUwmIGOri0lwzOyVhyMj3odYzkSKmFGACT7N48JXStkMNo9B4Bdk4Q7B7eFx0YuxBOyx0PNohlPrUQNrVSLy1rukoo0wtaexm;
               }
            }

            this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q = var4;
            this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB = var5;
            float[] var52 = new float[]{var4, var5};
            boolean var46 = true;
            int var45 = 999999;
            float[] var44 = var52;
            MioType0626 var43 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
            var43.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var44, var45, var46);
            int var48 = -1223290350;
            MioType0626 var47 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
            var47.m$$11sF1Shyt028a4aRrfxPcvCMKrk1hSmSneTlkdVYRropzstuJ4Ah8icLzK1YRQxFmjSNQ6qLceXcC10mwmD7R8WUAE1x4Ldf3(var48);
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
   }

   @Override
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
   }

   @Override
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0515 var1) {
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1407 var1) {
   }

   private boolean m$$iZou0G61q9RgxYndTwyocawGz4P07jfF7yhblI6uOQuFIq6guduNl1sVa3Rpp0Czi4hhLG8IhKow3ithFBJodJoPdMmGLrxh8(int var1) {
      MioType0042 var2 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$JDFx6MRLU7mlvoSB2q4e6O0nOjoXwweSc3QSILUhWEKW3qgh6jwnZhgjEMzEaWN8e7s3g1aWufQaeFanQN5g9tBRwitJFlZnd;
      ElytraFlyModule.MioEnum0822 var3 = (ElytraFlyModule.MioEnum0822)var2.getValue();
      if (var3.m$$xFYXHRdVWPqx9hyab44XaGpzzldNzBVhg9jaCF7vOCCPoPCGFYD3hpppPjEIJZyyjaFwsCAAxA69aBJK4KNT2Tf45x9YOMvQb()) {
         int var4 = ((45670931 + (protectionSeed ^ var1) ^ 29) >>> 10 | (45670931 + (protectionSeed ^ var1) ^ 29) << 22) - (var1 << 17) ^ 677746;
         return MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var4);
      } else {
         ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         return !MioType0869.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((LivingEntity)var5);
      }
   }

   public boolean m$$dP21hgxD25aHXaeygZzwD82BLpHKmvqptC3IEMfBKQkvkoEMeRCuVoOyY7fBn1PuaYlSoOYBgACGYDrIaCXlIslSutX8UBCuc(int var1) {
      ElytraFlyModule var6 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
      if (var6.isToggled() && this.m$$UHTbumYF2YeGVQEylMRuAS1zS2D4lLEjLkRpKda11woBRSd3olNE7Xqh8YDiP4GM37vfLIvwaJAXxuE9mt6vea4LkJOJY33Fc) {
         PlayerInput var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
         if (!var7.sneak()) {
            return false;
         }

         MioType0042 var8 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$nZW2aqpJF5sMaRgG8qS3TvETLzPxNWh6Ogs1A6HGtvyplyXtWxKVvniwJT2tvhgwKqPx2XOPvVBL1vLeM6ygyM3Ptq4mM5vkT;
         Boolean var9 = (Boolean)var8.getValue();
         if (!var9) {
            return false;
         }

         int var10 = ((2802502 + var1 >>> 5 | 2802502 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
         float var2 = Float.intBitsToFloat(var10);
         ClientWorld var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         List var12 = var11.getPlayers();
         Iterator var3 = var12.iterator();

         while (true) {
            Iterator var13 = var3;
            if (!var13.hasNext()) {
               int var32 = ((-1934441659 + var1 >>> 5 | -1934441659 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
               return var2 < Float.intBitsToFloat(var32);
            }

            Iterator var14 = var3;
            AbstractClientPlayerEntity var4 = (AbstractClientPlayerEntity)var14.next();
            if (var4 != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
               AbstractClientPlayerEntity var16 = var4;
               MioType0973 var15 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
               if (!var15.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA((PlayerEntity)var16)) {
                  AbstractClientPlayerEntity var17 = var4;
                  double var10000 = ((Entity)var17).getY();
                  ClientPlayerEntity var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  if (!(var10000 > ((Entity)var18).getY())) {
                     AbstractClientPlayerEntity var19 = var4;
                     var10000 = ((Entity)var19).getY();
                     ClientPlayerEntity var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     double var21 = var10000 - ((Entity)var20).getY();
                     var10000 = Math.abs(var21);
                     long var23 = 4624633867356078080L;
                     if (!(var10000 > 15.0)) {
                        AbstractClientPlayerEntity var25 = var4;
                        Vec3d var35 = ((Entity)var25).getEntityPos();
                        ClientPlayerEntity var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        Vec3d var10001 = ((Entity)var26).getEntityPos();
                        int var29 = (
                              (((955602422 ^ protectionSeed + var1) >>> 7 | (955602422 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                                 | (((955602422 ^ protectionSeed + var1) >>> 7 | (955602422 ^ protectionSeed + var1) << 25) ^ var1) << 29
                           )
                           ^ protectionSeed;
                        Vec3d var28 = var10001;
                        Vec3d var27 = var35;
                        float var5 = MioType0527.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                           var27, var28, var29
                        );
                        float var31 = var5;
                        float var30 = var2;
                        var2 = Math.min(var30, var31);
                     }
                  }
               }
            }
         }
      } else {
         return false;
      }
   }

   private boolean m$$AZwfCB4iNtYvfxrVhjtWJBw9cfnutArLvacFdpSNbjSLmIoh4sNPs8IzysGud4mUCa2yO0W0izseJ9BiM27LPIwNjRvJgvwvc(int var1) {
      int var13;
      boolean var13BooleanResult;
label29: {
         PlayerInput var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
         int var4 = -1720293336;
         var13 = (Integer.reverseBytes(var4) ^ var1 - 37) + 43 << 16;
         int var5 = -1720293336;
         int var6 = (var13 | (Integer.reverseBytes(var5) ^ var1 - 37) + 43 >>> 16) ^ -1518918791;
         int var7 = Integer.reverse(var6) - 37;
         if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var7)) {
            PlayerInput var8 = var2;
            if (!var8.jump()) {
               PlayerInput var9 = var2;
               if (!var9.sneak()) {
                  int var11 = (int)(1033411275L ^ var1 >>> 8);
                  MioType1758 var10 = this;
                  if (!var10.m$$XazyC52cxQuLeailsu15ywkUm1YWgD37a64jGhNGdWp1ryxW43xconGjOTz4MCIc23egvmAHs4H1N0sSu1sn5RTXEhM5uNYJS(var11)) {
                     var13BooleanResult = false;
                     break label29;
                  }
               }
            }
         }

         var13BooleanResult = true;
      }

      boolean var3 = var13BooleanResult;
      ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      return !MioType0869.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((LivingEntity)var12) && !var3;
   }

   private boolean m$$XazyC52cxQuLeailsu15ywkUm1YWgD37a64jGhNGdWp1ryxW43xconGjOTz4MCIc23egvmAHs4H1N0sSu1sn5RTXEhM5uNYJS(int var1) {
      int var7 = ((212117056 + (protectionSeed - var1) >>> 6 | 212117056 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      KeyBinding[] var10000 = new KeyBinding[Integer.reverseBytes(var7) ^ protectionSeed];
      var10000[0] = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.forwardKey;
      var10000[1] = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.backKey;
      var10000[(-1931059219 ^ var1 >>> 4) - 1780708028 ^ protectionSeed & var1] = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options
         .rightKey;
      var10000[(16777731 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 16777216] = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options
         .leftKey;
      var10000[(-1931059213 ^ var1 >>> 4) - 1780708028 ^ protectionSeed & var1] = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options
         .sneakKey;
      var10000[-1641326626 - (1518918831 | var1) ^ var1 >>> 1] = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options
         .jumpKey;
      KeyBinding[] var2 = var10000;

      for (KeyBinding var6 : var2) {
         KeyBinding var8 = var6;
         if (var8.isPressed()) {
            return true;
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         -7873377045035991083L,
         3287755614749487600L,
         570782626940346467L,
         -2597688105174378007L,
         1665286533744750644L,
         -2438716920130587912L,
         8703572008358926285L,
         7949948571493023868L,
         -3622122772984074179L,
         7316154922094045566L,
         -8044477287337326558L,
         -6890555099406549145L,
         4070442246970315387L,
         8707108696304843349L,
         4327824213244808068L,
         8724693675363902721L,
         -5564626696480035008L,
         3281423377370901219L,
         873957919720318562L,
         -7627182287646322216L,
         -6019290013290934027L,
         142772139449517856L,
         -728576553809430037L,
         7931148676951988643L,
         -6981153354883943211L,
         7458302356580716543L,
         6092930999740741640L,
         6747930701076356583L,
         5303135593495549513L,
         -4762573455441672191L,
         8685544897044626047L,
         -2554275694551243078L,
         -4551673615212931153L,
         -5950372189726957203L,
         944076901990653263L,
         1483604504731842918L,
         -7735999114893255136L,
         7560657510038548433L,
         4022196701313730298L,
         -1234396867116570493L,
         -3485262311186738162L,
         -8143773710912511782L,
         7274025264274333808L,
         -2605477776414346204L,
         7635915613942399463L,
         1898491452038936709L,
         3691720740514538322L,
         7639772351052472570L,
         -7057881422129872315L,
         -7803962058267987156L,
         1700456148829301509L,
         4285164722193528923L,
         9010775402329407644L,
         7131562342702198563L,
         1360948007048516587L,
         1545309062941049293L,
         -7050126878070116788L,
         -2695191158520976064L,
         9121212950952354257L,
         -5700468980922296474L,
         -4260457151236953724L,
         7894306567618579807L,
         -7766529787846887399L,
         -1126310962061001045L,
         1669117231324846169L,
         -1624550396613940360L,
         8357022312265342112L,
         -5545610439106984083L,
         -4320208453969178051L,
         -4404200425289921148L,
         3243157731735803127L,
         1158727184053089890L,
         81764958267746836L,
         -2451265533382597669L,
         2887488701540532535L,
         -1175450244782600025L,
         1665113726134340994L,
         -5367581219382892294L,
         -979574004197354669L,
         -5910008983686010906L
      };
      c = var0;
      Integer[] var1 = new Integer[80];
      d = var1;
      long[] var2 = new long[]{
         4849657312497052014L,
         1459423040860166188L,
         7171939142258497643L,
         5194655949850331575L,
         3620567915028399931L,
         -340638175405112500L,
         2963996702311006180L,
         4006237356284223222L,
         8825216285464468514L,
         2957167510001749176L,
         -1482790495632634986L,
         7344885521544505901L
      };
      e = var2;
      Long[] var3 = new Long[12];
      f = var3;
      Object[] var4 = new Object[]{
         "r,9\u0019h\u007fr,.Edphg.[deo\u0016z\u00033",
         "\u00178\u0003\u001d\u0010]\u00178\u0014A\u001cR\rs\u0014_\u001cG\n\u0002E\u0007N",
         "T\u0003\u0000X=mJ\u000b\u001a\u0017Zl[\u0010\u0017M|j",
         "0v\u001e, q;y\u000fcA\u007f0r\u000b9",
         "Y\roO\u001bqR\u0002~\u0000x|G\u0004",
         float.class,
         "\u0010uXUqb\u001bzI\u001a\u001da\u0015xKU1",
         boolean.class,
         "MN8\u000b\ffFA)DdfHN:",
         int.class,
         "9N6_nP7GqWiKzF<\u0016NfmaS@f\t&l+FT^\u0007\u0012zjjl7i~h`jlzNEKw\u0017\u001dlyU|#|TBa\u000e\u0005zW\u0007Ir\u0000\u001dWxSG1{a\u000bAq!\u0019I^1jai+xv~,X[tmY\u0002Mj{i^\u0010auj2s\u0004xl\u007f\u007f",
         "\u0015\u0017@rY!\u001b\u001e\u0007z^:V\u001fJ;ix!K-X\u0006x\u001a&_]\u0006}\u001e\u001f$z]#0!\u001esz\u00043\u0013\u0001w\t\u0016\u0014\u0015\u000f+z\u0003H\u0003$PR\"\b\u0000\u0005Ib\u0005\u0015(\u001ek_\u001f1&\u001aWR/\u000e8?MJ-\t\u0005+LY\u001e\u001b&&Mf~\u0012F-J\u0005}\r1]eH\fMF+eq",
         "5N\u001cD\u0010a5N\u000b\u0018\u001cn/\u0005\u000b\u0006\u001c{(tY\\H?",
         "\f WW<Z\u0002)\u0010_;AO(]\u001e\u0014eRt;|=W3}7\u007feV\u000f\u0012\u0000R;\u0006\u0014|\rv\u0002V-)\u001bh1YT-2\f/{\u000f)\u001dBaa\"*\u001bH`\u0003**\u0001^;^)\b7h;@Yp\b]\u001f\u0000\u0002\u000eNj`\u0005\u0010\u0016Np\u0016EY\u0004\u0016{\u0007F91\u0014y0\u0001V)Al\r",
         double.class,
         "\u001c>j\u0007n?\u001c>}[b0\u0006u}Eb%\u0001\u0004(\u001a;",
         "7{in a)ss!B}.n",
         "^:]/AX^:JsMWDqJmMBC\u0000\u00181\u001d\t\u0005",
         "~C TE\u001e~C7\bI\u0011d\b7\u0016I\u0004cycN\u001a",
         "X_4\u0013udSP%\\\u001fgG\\.\u0017",
         long.class,
         "\u007f2d\u007f\u001e\u0018q;#w\u0019\u0003<:n6G \\\r>HD\u0016W=seDN e\"y;\rx'\u001e\\!\u0018!\u0012\u0002U?\u0007`09\\\u0004\u001ek\u001a\u0006q\u001e:H'!g-\u0019*?zaC\u001fV;xC\u0016\"f\u0003\f&6\u001c]4.b1EH\u0004\u0012W/'[\u000fsT><]o|u\u0006\u000f\u007f8-[\u0013",
         "8\u001f_Bl58\u001fH\u001e`:\"TH\u0000`/%%\u0018Y2n",
         "wjeZjEyc\"Rm^4bo\u0013N\u001f`I\u0003`3xM@<QGft:r^LmU;\tn{\u007fY8%SL\u0019b:;PgM#b\u000f\u007fNnrl\tFS\u0018Ra8FyL\u007fZ\u007f_4`Xx\u001cQkp)n\u0004\u0005Wi/l*tFGWz\u000ftM\u0013pa\u0003[ucKG\u001d\\F",
         void.class,
         "\u001bW\u0001jZH\u0015^Fb]SX_\u000b#f~FSJQ[K3jewx@\u0018^kO|E;~kIcB/\u0000frrm2ciDBE\f\\\u0019\u007fwEO\u0007u?ZR%_Y>A@\u001fZj0em'\u0006d5\u0000i\u0013\\YCe\u007f0E_EX\u0012OxUB\u000bd\u0014[\u0019b\u0003D\u001c}\u001dky",
         "p!\u0014;\u001dnp!\u0003g\u0011ajj\u0003y\u0011tm\u001bQ&@>",
         "\u0011\u001e8<d|\u001f\u0017\u007f4cgR\u00162utv\u0016!sgW@,(Z\by@.7a\u00004]\u001e\u0003Q\u0004ze+4u){@\u001a\n^d=_\u0012.W'9A\u000f:p<}Y\u000f.W\u0006Ky$1}2O`%)]9bX3<~%X{N\f[+F'\f\u0015u)fx\u0012:.iO*?BD#i",
         "~kQ\t\u0016Gpb\u0016\u0001\u0011\\=c[@N\u001bW_>)\bpa~\u0012\bN\u001arx\u001e >\u001cKX54O{gK&\u0000\u001cKD>=6\rCJoK\u00055YqM'\u0005\u0006iam\n\n\u0018cP>>3:GuG,\n\u0007}|I\u001d-\u0010P^X\n\\-`UO5\n'\u0011IG\u0012.\fjFlK#\u0012",
         "Gg\"\u001fCEIne\u0017D^\u0004o(Vpb\u00182k%@NRwn1e\\\u001eK=F{as0_\u0007MoF6n\u001f\u001a\u0019ZN4\"HG@LZ\u0018kRDc]9nP\u001ceg\u0013{axDYJA^dHMAfXDFc\u0015`mrDu9BnYhB\u0003Rh_Mc\u0019biNK5Gy",
         "`\u0007r\n6@`\u0007eV:OzLeH:Z}=1\u0010o",
         "T\u001e",
         "v\u0018",
         "L\rE\b}qB\u0004\u0002\u0000zj\u000f\u0005OAqu\u0015\u0007S7zir\u0004\u001e\nBU\u0014=\u000f*`UE\u0006\u0011\u0012ykl9\u0012\nen\u0013$\u001f\u0004UM[\u000bZ\tYsk:#\u000e\\-n_\"WVm\u00128()Dl\u0019\u001a\u0002\u0007w/jY;\u001fzk\u00130(\u000fwPF\u001f\u0019\u0011GzP\u0001\u001b0,xD9\u0001\u0003p",
         "+L\u0011RZ\u000e C\u0000\u001d=\f5H\u0000V\u0006",
         "&\u0018\u000eAK$(\u0011IIL?e\u0010\u0004\bg\b<8E@i}\u0004\u0010e\u001fN\f$\u0019qJls}:DG[\u001a9JWX\u0017%)\u000eHzk\u000e\u0005\u001bFk`\u0004\tJUF`\u0004\u00139GFC\u00188\u001ctkc\u001c\u000e\nI\u0014o\u0002\u001a\u001fKmh|y\u001aHz\u0014\u0012?-j@E-\u007f(\u0017an.\u001fDeac",
         "\u00168\u0015F<[\u00181RN;@U0\u001f\u000f&z\u0001,B}\u0013S);ID\u0002yN\u0012Y\u001b\u001bf\"\u0019Wr\u0017b\u0016\u000fWn\u0006C/'b]\u001cr\u0018(Jn6\u0001\u0019eaa\u0014^\u001c\u0018Nq\fm9\u0014qMm\\1.^J\u0007N)7bN\u001d`\u001a\u0015MZ0RH3O_\u0018[*d\u0003\u007f9\u0003\u000b\u001cC\u0013`",
         "ZGaIndTN&Ai\u007f\u0019Ok\u0000hO\u0001l}RWbx\u0010\u001fCL^MO,kt]S@\u0015\u0014B3Ud\u001a\u0017V_\u000fr\bElfMK\u0007}C@yS\u0000\u0011C@yXx@c<\u0006\u0010\rq?o{f E}\\qk#\u001dw:MW%@UD{X\rrsczEz~C_\u000eQ\u001cQQ",
         "d`FCdUd`Q\u001fhZ~+Q\u0001hOyZ\u0001]=",
         "SGLy\u0014:]N\u000bq\u0013!\u0010OF0>\u0019jd\u0013 E\u0002\\h\naN6vr D%\u0013Od\u001b&\u000f\u0003\tR\u0005_7dXw\u001aC39G\u0013\u000fx)\u0000oa%X\u0011\fdZVw\u000eeX[\u001bB\u0019\u001eht\u0016gN\u0012GW$^4\"HF\tD*&ph\u0006p\u000e\u001crC\u0016'%9[w\u001a$L",
         "\u0010E\ft@u\u001eLK|GnSM\u0006=zi\fyG\\`p\u0012Mi)sN.mN!\u0018/Hm\u0010m\u0010@\u001eX\u0016`xI\u000fgA+O*\u0019eu^z@\u001eQCS[s2M[/ei'\u0013dSDh\rEx-\u0011l\u0011D\u0013apmDx\u001ao\u001c_2Eu/\u001d_Jtt`d*4\u0010\u0017Qq>\u0010\u0004\u0006MaC\u001ez\u0017w}t\u0014HIxAs\bf{HD^\u000ftD-LoOdaH]^\u0013PCi^[>Goh\u001as\tUx)\\+\nCx ~w0c{S\u0019I\t\u0017Wp~x\u0018oq`xB,rOWJq'Sovxn.FTj\u001e-3bKT",
         "MO{|c0CF<td+\u000eGq5g\u0018no7GP\u001b\u0012o<$L\u001eDb\r&H+lK\u0002W<,hP\u0000akm\u0011RcS\u007fklS?R2\u0013g``B@gbI\u0019sL'A\u001ab!k\u000eSl\u0018|l\u0010X\u001fdwekd\u0018&ga;M\u001b\u0010kL/\u0010\u001b&WD(Om\u001e%M",
         "!gP\u0000 _!f\u0000>t\r7|ZRF_p%\r\u000f\u0011\u001c/gB\u0001{\f2%=",
         "mO\u001fd6\u0002r\u001e\u001cj\fIf\t$qs20\u0012\u0004wn\u000fb\u0018\u001a$\f]p\u0005\n|2@2H\u000e\u0018",
         "OB@VxoW\u0018Y[I6\u0019P\rE9\u0019\u000e\u001eSE\u0000\u000e\n8HU%\u0012\f\u0012@F0\u0019HAbC.>\u000e1[_\u000b2T\u0015QX/9T\u001fp\u0004\u000f\tx\u001c|\u000e3\u0010\t\u0015JP\u0007\u0019U\u0006uz\u00175d<RE2bG\u0017vX5io.[g\u00121J;_c\u0000\u000bd\u0004y{\"oT\u001as?w)\u0005\u001e\\Ep9TD0\u0002(5D\u0012\fS3:L|",
         "=_\u00148TPtMD,3MiLQG\t\u0011u\u0007N7UL{W-",
         ";2\u0012DLc0.K^'h83MRKZlr\u0016\u0004\u001c\rn(\\ZE0<\"B\t'62>BW\u001ad8 \u00115",
         "[|n&h!\u0019}=.\u0003 \u000fl?\bO=\u001d~5=r\u001c\u007f,\u0016\u0013e5m\u0010+.z\u0001\u00181\u0001/B\u001cz)\u0012*gzf#\u001d$?\b\u001c\u001cltl\u0019{\u001dk\u0006_\fe%\u001c4bx@\u001cj\u0003H4\u001d\u0004\u001e B\u0003A0nua\bf;+&]\u0019j\u000emtD7\u001bx,rJ\u0003o'\rM2+X22,{x\u001a:Q\"x5\\$o?:xX@",
         "IQb97s\r\tm1\\(\u0011\u0013M< 2+\bI9; \u000bo9'l+\u001b\u0015>7=qwT`,3+J\u0006j2`I",
         "\u0002Mj\u0004E ZO:\u0011*|\u0011\u001e43dEQ^\u0012REFtR\u0012X\u001a[xk\u00065hPZW;\u0011NhR{k UA\u0005B\u00056MZZhg\u0018\u0013cG\f\u0011\u0003pf~Y \u0014L#Ym%\u0017\u0013{occ\b\u0013hwJ\u0010\"h\"]I\u0014\u0012jR`J\u00165uZ\r\t\u0003RAd\u0007\u007f\u0012i\u001atQC=\u0013Ri@M[TK\u007fL\\g\u0005PpD2",
         "p\u000e9$\u0012y9]{,qy:<%9\u001e|,\fBk\u0010~0\u000e~:\u000bq8`",
         "kF$V(<mM%EC9:\r\u001cFr??\fdU,\"<vu\u001e,?*\u000ef@1<P",
         "},/DJ^f$0C0I1j2\tWPQ\u001e\r\nrtg\u001b\u000e&\n\u0011D\u001c7\u0011n]D*79oCw*\u0014:N\u0010q\f)1z|f&s)HGr\b'\u001cLR_&-\u0001\rV[:uCM\u0016a\u001er'Hae=r7tWw:-\u0015^fY/\u0015Bu} y%\u0003]Bl\u000b\u001axQMv\"&\u0002NAc4HEQJl(t\u0014JEdF",
         "L\u001dW:D%\u0010\u001fV:\"\u001do\fg\u000eC$D\u0017\u000b\u0005\u001fvU4i\u001b\u001d\u0016r\u0013R$Gw\u00164Q-Swr4\f?k\u0014Z*fb]\u0016b9_4_+iJ\\cl\"e\u0013y%n5r\u001bk\u0003z4t$\u0007\u0015f*kKT%P!\u00177Q\u0002r\tEMg\u0004b$a3Ffb?K8v_O.D\u0014[gO7[\f6aX\u007fI\u0018LfH.\u0013t",
         "L\u0016T6c:W\u0005\u0004j\u001e6\u0001@\"\u0005a=f&W6X/|\u0012\u0005'd\rM\u000e\u0017\b\\\u0019R]\u00009x.Q%\u0011\u0013`:F\"\u0007/E\u0015G\u000e0\u0013{\u0012J\fW,X\u000bV\\*%o(b\u0011\u0007k{\u000ef\u0005Q&YkrT\n%e>o]!6[i\u0012(3\u0016a\u0015O6\u0015\u0015q-R\u0012\u0000W )\u001d\u000e\u0007-'9LTkj\u007f5\\\u0002W;d:Tl",
         "rW\u000bBc\frV[|7^dL\u0001\u0010\u0005\b&\u0010[@R\b\u007f]\t\u001eoZuCZ|",
         "\u001f]C\u0004)\u0018\u0019^A]F\u001fQ\nk\u0004\u001c;LFW\u000f\u0003\u00048\u001d\u0003\u000f\u001c3!Jc%\u0014\u001b6Zi*\n\u0017\u001c\u001c\n\u0005!0BMC,\u000390L\f\u0014'5M\u001dS8{\nM\u001a]\u001c#E\u0001LI\u000b(>8Co\u000e\tA#~\\9)\u0017!z^\u0018\u000f\u0016%\u0016\u0002)96\u0005\u001ck\u00189\u000b2_jex\u0000MD_\u001f\u007f\u0010\u001c\u001e3X'\u001c\fH\u000f\t<\u0013\u0004&",
         "y\u001e\u0017\f\u0003,*\u0014\b\u001d=7t\u0000\u0013*\u0006e-Yk@\\:b\u000bW\u0011G5je",
         "\u0016\u0005\u001cz\nV\u0010\u000e\u001diaSQ\\B9aS\u001cZKy\u0019@BGH\u0003\b\u000bBZ^{\u001bU_Y$jPUBO\\y\u000eHA5",
         "?\u0011'F`yePbKY\u007f5_3V\"hX\u001f$\u001c;i\"\u00184Ma\u0005f[nN5\u007faK?\u0014Y",
         "\u0016&\u001cY89\u0006qQ\u0002\u00064\u0000&Z\rz2\u0006K\u0019\u0007?*\u001b0P\u0015o>|",
         "<}|R&G8=jD\u001bOs+ncj\u0013\r|L\u0012*\u001a:WVQ\u007fx\u0004{.B%H\u0010g$CGN2a,UGP\u0011BqE+e\u0001\\\u007fSb`\u0004Vdlik.Ip\u0018K[\r\u007f{kyq?l~K|j\u0001\u007fpRZd\u001a~wGu\u0012gYeRAs/e%\u0013r{\u0012cS(%PoeyR\"@>?\u0015\u0015zL.i)DaC&\u0007",
         "\u001b\u0004^_<Z\u0010GSY\u0002^\u001d\u0003\\EnlOD\u0005\u00123;\f\u001bG]=Q\u001c\u0006\u0005\"",
         "U\u0000@\u0006~_\u000b_T\u0004\u0013\tVEr\fw\u001bV9\u0016_b]XIJ\u0002l\r;",
         "^(bZl7_*gJ\u001d(\u001d=]zL&c,gf{,QrhZ|0\u007f@X_Q7m\u007f=W`w}ZXFQ+IxyET\u0006^Tx\u0001|1LC9G$2ZC0ex\bz@C\u0002F1\u000el`ew vJpcM\u0014ktGQ~\u001fJTfca\u0016_oz\u0005\"\u000b{pD:x,\u000fs{Htq\u000fz\u0001\u0004g}S}{\u0003w,\t\u0011<[{<_-m@t41~zJb)\u000fc8\u0007fM",
         "N)j[>\u0011\u0014h/V\u0007\u0017Dg~K|\u0000cho\\|m\u0017c#Sk\u0017\u0010sr\t\u0007SS)q]}TCx+1",
         "`\u000by0,uf\u0000x#Ge<w,&=t6@A vv4A93(k7;(x(v!C;&5u[",
         "pl\u007f xnu'/%Ftfa\u00105\"h`|2)Fsof1g,cr$N7=\u007ftyp*\u007f2p\u001d",
         "\\2!aPHZ9 r;A\u0006d\u0019#\\U\b`$qVK[\u0002\"\u007fJK\u0005?puT\u0018g9~iTFZktw\u0007$",
         "b\\\u000e>2V%NS\u007fQ[9T\u000bo8W\u0000Z\u000b\u007f<1cR\ts?\r2I\u0006{Q",
         "{4d\u001dR\u0000z6a\r#\u001f8!>DX4-Vg\f_B.=nAJ ncw%H\u0004_HD\u0007@CtVb&E\u0017Hid\u0011}+Nw`\u0005Q\u0001hpEAj\u001a$ll9Q9-\\]$S4qo\\;zDmIl\u0010s\u0011_4?\u0018\\\u001fX2]M|']@>\r\u001f>xc<}\u001d\u0000$ok\u0007\u001a\u0010u5\u0007\u0012X\nki9\u000f\u001aGo\r",
         "P\u0019ax.\u007f\u001cP8d\\'BEm]'y34eS\u00150%\u0016y\u007fl\u0007\u000f\u0016XM&\t\u00117xy8%_$FD&\u0007\tW5\"\u001d'3\u000efZg\u001964yyc\u0013\n\u0014do\u0013:SY@'#\u000b\u0012\u0012~]\u0017\rR2|b\u0012:\u0000\u0003a\u007f\u0012\u0000**HA>\f_\u0015\\-?0?34\u001d &\u0015\u0016;w0;Wixy'=Q\u0003hdeBP\u00134\u007f08W\u0003e%\\y\t\u0018k\u007fa+\u0003\u00068\u001d",
         "\u00116\u0014`/\u0018\u00117D^{J\u0007-\u001e2I\u001cEqDc\u001e\u001c\u001c<\u0016<#N\u0016\"E^",
         "\u0007Yg[}%\u001fV!T\u0014%S\u0013^6d,Eqn\u0012(0\u0002@E.^2\u0004pB\u000eL\u0003\u001dzE $\u0011\u0014\u0007,+z$9\u000f,\u000b_?<E|9x\u00188gA!w\u0004D[!\u0016N\u007f\u0005v~,o\u0006\u0005\u0006B/d)\u001fz`S$\u000b8~YS]\u0011-\u0002\";o\u0003\u001b\u0002u\u0000^. \u0007Xk)!\u0019NrWx:\u0016F\u001c",
         "i\u0006h\\X6\u007f\u001d-Q%+}\btKI\u0019)H/\u0010%sq\u0012eB\u0019\"j\u001dm,",
         "\u001eoA2\u0019n\u001en\u0011\fM<\btK`\u007fkO/\u0015<(8E{CvP+\u001bf@\f",
         "<`L9-V~a\u001f1FWhp/\u0012\u0017Y\u0016a\u0015\u000e S$?\u001a2'O\n\r*7\nH\u00182O?;\b\b\u0017*.\nT<5\u000b-\u000fy+\u0019\ni'N9\u000eK/\u007fM/\u000eB\r#w\u000f\r1j\u001dN{!\u0012\r,_\u0003\u0007\u0002\u000b\u0016k\u001e959%`?\u0019\u0014\u000b:i*\"\bmyt\u000e=6Rw\\?.\u00103>\u000f}&si!C+>N;+]x\\\u001c)6M b\u0001k{ID",
         "vPc{N\f$Qfl)\u0017r]laE%&\u00110;\u0017ruL0;\u0017\u001ee\u001b}`)",
         "0\u0002PK\u000f$c\bOZ1?=\u001cTm\nmdB,\u0007P2+\u0017\u0010VK=#y",
         "6\u0018\u000fOI\u0001\u007f\n_[.\u001af\u0000p]^\u0006\u000fFWV_\u00143\u0017LYWz",
         "$-4(\u000b[?>dtvWi{j\u001b\u0011O}\u00185p\u000f\u0003\u001f8{\u0018\u0010^\u0019(z.\u001d[:\u0018yu.\nz5e\u0007IC%=o\bHO\u0002\u000ev\u00077K{8v%\u000bt!np\u0017\u001f\t\u001f/sq=@$kk)2}u\u0016k\n\u0011M~6w)8x\u00070g\u000b\u0011j)\u0012n\u00062H57;IHHu5g3OX$o\u000bt\u0017T497%\f[<W",
         "\"wrx\u001e\t)4\u007f~ \r$ppbL?s7+<\u0010h =\u007fjZ\u00103cbi ",
         "@|\u0002_0\u0019_-\u0001Q\nRK:0BvBFFSD{FD{\u0001Ne\u0015&)\u0013SuM\u00184Q\u001eq)",
         "cIU}xYrRMs\u001eOhOA[\u007fWtuI]yVeMC\u0011sJ`IC)sS\u007fQ.x/D`SVkqYc)",
         "Im 1\u001f:M-6'\"2\u0006;\u0015\u000bs<x*/\u0017D6Jt +C*dF\u0010.n-vyu&_mf\\\u00107n1R~14k\u001cER0pC+WEq6\u001b(AEx\u0014G\u0012aF\u000bsy+\u0015j(\u0014H:mL8\u0012r\u000epr\u000f A\u0005QR.\u0012^\fDi2t\u001d\u0011`v\fK\u00190[x+vK:E+I(R(\u0013m9w\u001e=R\u0017 zM8Po3$P;*s*9ZiN~8%NW",
         "\u001d:jKr=\u0006):\u0017\u000f1Pl\u0005C}%7}oA\u007f\r\u0001\u00048Cn0\u0007=l\u0017~+\u001f\u001d0\u0013^\u000b\u0013\fn\u0015fj@\"\u001aJI\u001b\u0010\u001f-\u0013u%\f\u001fi\u0011\u007f?\u001b&\u001aHH\b\u000e|\u0010aN?F{8Eq15\u0000.\u0016Om:x.qrm\u0007&hpS\u00041 \u0010\u0017r\u0012-\u0002\u000e*1.L\"9P6>\u001dxU\u0017n2\r.iFu=\u0005@",
         "M/<g@\u0001\th?i:\u0003\u001a;)Yk6vM5Ie>OghwK\u000f\\+eGS)Ne+sV D]\u0007wUWT~\u0012Y\u0005\u0018q\\\u0012O]>}X\u0017Fv]Vo!ob\u0004{V\u001bEK\u0017T~\u0017hA-\u007f^)^\u0004W_]\u001bT\u0006%pKcKTZ\u000bghF}#HN3\u0017\u0007\u0007Pf7+V\u001c_nY"
      };
      i = var4;
      String[] var5 = new String[87];
      var5[5] = "java/lang/Float";
      var5[7] = "java/lang/Boolean";
      var5[9] = "java/lang/Integer";
      var5[14] = "java/lang/Double";
      var5[20] = "java/lang/Long";
      var5[24] = "java/lang/Void";
      j = var5;
   }
}
