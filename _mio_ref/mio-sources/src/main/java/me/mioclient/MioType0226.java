package me.mioclient;

import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.MathHelper;

public class MioType0226 extends MioType0207 {
   private static AntiCheatModule m$$3ypux5qcTyeF9l99dITKLKzN8pLGkmnzbvoyBUCrEZwrhsBevB29vipL41pP27ym6gbDsQG4WFiJ4oB7SNEQ2m0EYQl2pA6tt;
   private static FireworksModule m$$cXj6tMAtbrvehuKOzlz4rSQRtqaxpxX5KTzHjHCJi4oHm9JkqEyHucUJ9pB0AEmL1zxjWrrw42nzTwvfsIXAS4ZHvxQzRkiI9;
   private static final float m$$mSG8eSYS2CTXhvm3JdqH9FaE4RDlL0PN6S3q1ziBqzMjdwYyVk8tTyCr0ErLF3yyAigM5SBLNJwYvtwX0K3l3QexBeqRQiQ7u = 40.0F;
   private final MioType0226.MioType0227 m$$B4x96pBCKyMksxgufit9XI8xmoHRXiOgrsbBDHng87FSmWfIIQRjaj7zQFxjwWvUkDz6whPjcfhhZ0IWKcHvIE9A3QkWKFZfA = new MioType0226.MioType0227();
   private boolean m$$RgToBmKJ2TkHfQIuFnDCz6SRnuFAh3BzEHPcnb4XxgDJ7pjLwjxD0VW50Rt3mvvwCldF1o7ZoHSU3A8ugoQkJXEavVaryOED0;
   private boolean m$$xLkDmqCuEP1nFdfkAWC7O1rVLsijE8vHNepQOYZLSNKiXElYEzeTwkUEW0zatOfrazXOsCPMuYSHrC5IwjrnPCFvtx5kg48jU;
   private float m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB;
   private static int protectionSeed = 292970791;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] i;
   private static final String[] j;

   public MioType0226(ElytraFlyModule var1) {
      super(var1);
   }

   @Override
   public void onEnable() {
      this.m$$RgToBmKJ2TkHfQIuFnDCz6SRnuFAh3BzEHPcnb4XxgDJ7pjLwjxD0VW50Rt3mvvwCldF1o7ZoHSU3A8ugoQkJXEavVaryOED0 = true;
      int var2 = -548844127;
      MioType0226 var1 = this;
      this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB = var1.m$$78b1c7QhT78HLkAZDFGkTcanq809sbuXgRXpHosOM53S2UpFlOveD6qsywSRat3YFwtCapYGZYuK6Oj2szko27E0qlpHgXs91(
         var2
      );
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1362 var1) {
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
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0510 var1) {
      MioType0226 var2 = this;
      if (!var2.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         int var4 = -1838703660;
         MioType0226 var3 = this;
         if (var3.m$$iZou0G61q9RgxYndTwyocawGz4P07jfF7yhblI6uOQuFIq6guduNl1sVa3Rpp0Czi4hhLG8IhKow3ithFBJodJoPdMmGLrxh8(var4)) {
            MioType0510 var5 = var1;
            if (var5.m$$OrctfjzaJ87VVH831V1sphIeFgQdmZhYRi3LdqKrIgoZcjoIS5Xzv15XHaZsllqMAmXnuBzdvWdl6Kz503LniUlE9V2sVHNNe()) {
               int var7 = -123996643;
               ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (MioType0869.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5((Entity)var6, var7)) {
                  int var9 = -878760544;
                  MioType0226 var8 = this;
                  if (var8.m$$C46XRbNWDIcycyEn0eSsHnsh302ogfD3T26DuRThxHliTXtBCq70TMuwwSjjrvebZXv05XZlY45OmLaRBirBIZkXm9G99N6OM(var9)) {
                     float var11 = this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB;
                     ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     ((Entity)var10).setPitch(var11);
                  } else {
                     int var12 = -1030356992;
                     this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB = -75.0F;
                  }
               }

               MioType0626 var10000 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
               float var13 = this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB;
               Float var10002 = var13;
               boolean var18 = true;
               short var17 = 999;
               Float var16 = var10002;
               Object var15 = null;
               MioType0626 var14 = var10000;
               var14.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Float)var15, var16, var17, var18);
               int var20 = -1223290350;
               MioType0626 var19 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
               var19.m$$11sF1Shyt028a4aRrfxPcvCMKrk1hSmSneTlkdVYRropzstuJ4Ah8icLzK1YRQxFmjSNQ6qLceXcC10mwmD7R8WUAE1x4Ldf3(var20);
            }
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      int var4 = -878760544;
      MioType0226 var3 = this;
      boolean var2 = var3.m$$C46XRbNWDIcycyEn0eSsHnsh302ogfD3T26DuRThxHliTXtBCq70TMuwwSjjrvebZXv05XZlY45OmLaRBirBIZkXm9G99N6OM(var4);
      int var6 = -1838703660;
      MioType0226 var5 = this;
      if (!var5.m$$iZou0G61q9RgxYndTwyocawGz4P07jfF7yhblI6uOQuFIq6guduNl1sVa3Rpp0Czi4hhLG8IhKow3ithFBJodJoPdMmGLrxh8(var6)) {
         int var8 = -548844127;
         MioType0226 var7 = this;
         this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB = var7.m$$78b1c7QhT78HLkAZDFGkTcanq809sbuXgRXpHosOM53S2UpFlOveD6qsywSRat3YFwtCapYGZYuK6Oj2szko27E0qlpHgXs91(
            var8
         );
      } else {
         AntiCheatModule var10000 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
         int var10 = -780296236;
         AntiCheatModule var9 = var10000;
         if (var9.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var10)) {
            ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (var11.isUsingItem()) {
               return;
            }
         }

         int var13 = -123996643;
         ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!MioType0869.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5((Entity)var12, var13) || var2) {
            MioType0226.MioType0227 var14 = this.m$$B4x96pBCKyMksxgufit9XI8xmoHRXiOgrsbBDHng87FSmWfIIQRjaj7zQFxjwWvUkDz6whPjcfhhZ0IWKcHvIE9A3QkWKFZfA;
            if (var14.m$$p27EK1tPvKsXMC4Lf6knSp35EMRb20amzwkBgG0wed83b88w2OppPTURRV3osZ0Na1GMjiTPnftcfUBc0TOL3byM8uIg6tBO0()) {
               MioType0226.MioType0227 var15 = this.m$$B4x96pBCKyMksxgufit9XI8xmoHRXiOgrsbBDHng87FSmWfIIQRjaj7zQFxjwWvUkDz6whPjcfhhZ0IWKcHvIE9A3QkWKFZfA;
               var15.run();
            } else {
               if (!this.m$$RgToBmKJ2TkHfQIuFnDCz6SRnuFAh3BzEHPcnb4XxgDJ7pjLwjxD0VW50Rt3mvvwCldF1o7ZoHSU3A8ugoQkJXEavVaryOED0) {
                  ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  double var42 = ((Entity)var16).getY();
                  MioType0042 var17 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$tXxnbElKMpci9Ze6Gq6gYfBpMOlWRXXYd7n79lHgpYy6YPbxc7YVH9Vv67Mlxwcc4AUKQTwVAfpft4Vrexp9YIS3euxVMfCXk;
                  Integer var18 = (Integer)var17.getValue();
                  if (var42 <= var18 - 10) {
                     MioType0042 var19 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$1yeC4VNuG6GuWbqL1IkOv7UKKvCUvmABwrT4BUeb36ySzbCx5VZmwqylnVO6ZZIMJyjsGs1eOGRgLYhinjU5ppPI1YmFsJC05;
                     Boolean var20 = (Boolean)var19.getValue();
                     if (var20) {
                        ClientPlayerEntity var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                        if (((Entity)var21).getVelocity().y < 0.0) {
                           this.m$$xLkDmqCuEP1nFdfkAWC7O1rVLsijE8vHNepQOYZLSNKiXElYEzeTwkUEW0zatOfrazXOsCPMuYSHrC5IwjrnPCFvtx5kg48jU = true;
                        }
                     }
                  }
               }

               ClientPlayerEntity var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               double var43 = ((Entity)var22).getY();
               int var24 = -1949612503;
               MioType0226 var23 = this;
               if (var43 >= var23.m$$F49ynaHbVenyF0ReXEoWQVR6Cf3anWcn6vGKRDMqd67YFfbrAl0xsguilPUPnBbZiLduqTQoyTXgi681euYhWPR3cVwRURQZR(var24)) {
                  this.m$$xLkDmqCuEP1nFdfkAWC7O1rVLsijE8vHNepQOYZLSNKiXElYEzeTwkUEW0zatOfrazXOsCPMuYSHrC5IwjrnPCFvtx5kg48jU = false;
               }

               if (this.m$$xLkDmqCuEP1nFdfkAWC7O1rVLsijE8vHNepQOYZLSNKiXElYEzeTwkUEW0zatOfrazXOsCPMuYSHrC5IwjrnPCFvtx5kg48jU) {
                  MioType0042 var25 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$1yeC4VNuG6GuWbqL1IkOv7UKKvCUvmABwrT4BUeb36ySzbCx5VZmwqylnVO6ZZIMJyjsGs1eOGRgLYhinjU5ppPI1YmFsJC05;
                  Boolean var26 = (Boolean)var25.getValue();
                  if (var26 && !var2) {
                     MioType0226.MioType0227 var27 = this.m$$B4x96pBCKyMksxgufit9XI8xmoHRXiOgrsbBDHng87FSmWfIIQRjaj7zQFxjwWvUkDz6whPjcfhhZ0IWKcHvIE9A3QkWKFZfA;
                     var27.m$$nrFAh2vtIJ46VMdzZ2dniensEi7zJMEMle2vkD0D8rftk3zWqrpZ0PthIefwTgiHS2qEQDBBGnvAdGmYK0HfWFcHVQEd7qYKH();
                     return;
                  }
               }

               ClientPlayerEntity var28 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               double var44 = ((Entity)var28).getY();
               int var30 = -1949612503;
               MioType0226 var29 = this;
               if (var44 >= var29.m$$F49ynaHbVenyF0ReXEoWQVR6Cf3anWcn6vGKRDMqd67YFfbrAl0xsguilPUPnBbZiLduqTQoyTXgi681euYhWPR3cVwRURQZR(var30)) {
                  this.m$$RgToBmKJ2TkHfQIuFnDCz6SRnuFAh3BzEHPcnb4XxgDJ7pjLwjxD0VW50Rt3mvvwCldF1o7ZoHSU3A8ugoQkJXEavVaryOED0 = true;
               } else {
                  ClientPlayerEntity var31 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  double var45 = ((Entity)var31).getY();
                  MioType0042 var32 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$tXxnbElKMpci9Ze6Gq6gYfBpMOlWRXXYd7n79lHgpYy6YPbxc7YVH9Vv67Mlxwcc4AUKQTwVAfpft4Vrexp9YIS3euxVMfCXk;
                  Integer var33 = (Integer)var32.getValue();
                  if (var45 <= var33.intValue() && this.m$$RgToBmKJ2TkHfQIuFnDCz6SRnuFAh3BzEHPcnb4XxgDJ7pjLwjxD0VW50Rt3mvvwCldF1o7ZoHSU3A8ugoQkJXEavVaryOED0) {
                     this.m$$RgToBmKJ2TkHfQIuFnDCz6SRnuFAh3BzEHPcnb4XxgDJ7pjLwjxD0VW50Rt3mvvwCldF1o7ZoHSU3A8ugoQkJXEavVaryOED0 = false;
                  }
               }

               if (this.m$$RgToBmKJ2TkHfQIuFnDCz6SRnuFAh3BzEHPcnb4XxgDJ7pjLwjxD0VW50Rt3mvvwCldF1o7ZoHSU3A8ugoQkJXEavVaryOED0) {
                  float var10002;
                  if (var2) {
                     int var34 = 1090519040;
                     var10002 = 8.0F;
                  } else {
                     int var35 = 1073741824;
                     var10002 = 2.0F;
                  }

                  this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB += var10002;
               } else {
                  int var36 = 1085171302;
                  this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB -= 5.45F;
               }

               int var37 = -1038090240;
               int var38 = 1109393408;
               float var41 = 40.0F;
               float var40 = -40.0F;
               float var39 = this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB;
               this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB = MathHelper.clamp(var39, var40, var41);
            }
         }
      }
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1407 var1) {
   }

   private boolean m$$iZou0G61q9RgxYndTwyocawGz4P07jfF7yhblI6uOQuFIq6guduNl1sVa3Rpp0Czi4hhLG8IhKow3ithFBJodJoPdMmGLrxh8(int var1) {
      MioType0042 var2 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$JDFx6MRLU7mlvoSB2q4e6O0nOjoXwweSc3QSILUhWEKW3qgh6jwnZhgjEMzEaWN8e7s3g1aWufQaeFanQN5g9tBRwitJFlZnd;
      ElytraFlyModule.MioEnum0822 var3 = (ElytraFlyModule.MioEnum0822)var2.getValue();
      if (var3.m$$xFYXHRdVWPqx9hyab44XaGpzzldNzBVhg9jaCF7vOCCPoPCGFYD3hpppPjEIJZyyjaFwsCAAxA69aBJK4KNT2Tf45x9YOMvQb()) {
         int var4 = (((-930961331 ^ var1 + 12) + 17 >>> 17 | (-930961331 ^ var1 + 12) + 17 << 15) ^ protectionSeed) - 12;
         return MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var4);
      }

      int var6 = 1515893390 - (-292970792 | var1) ^ var1 >>> 1;
      ElytraFlyModule var5 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
      if (var5.m$$hHX0Lbs5aeFf0jkp0HwOYp6510jBugTK7d0itqJmJGY4G51oyGLrsLTqcwHqfWdnldYrJNbi5WCo56znyOFTAstBrGup1YQkx(var6)) {
         ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (!MioType0869.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((LivingEntity)var7)) {
            return true;
         }
      }

      return false;
   }

   private boolean m$$C46XRbNWDIcycyEn0eSsHnsh302ogfD3T26DuRThxHliTXtBCq70TMuwwSjjrvebZXv05XZlY45OmLaRBirBIZkXm9G99N6OM(int var1) {
      FireworksModule var2 = (FireworksModule)NativeBridge.module(FireworksModule.class);
      if (var2.isToggled()) {
         MioType0042 var3 = ((FireworksModule)NativeBridge.module(FireworksModule.class)).m$$hOWBA5uAdwI9dMZxuiGSNzOm1QKo0YaoPIdQA5rKrujfsw9rP0FaDiu47qgjOttD6ICnqoeOQtylrdbIIWldh9mUr82Rxwdlx;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            MioType0042 var5 = ((FireworksModule)NativeBridge.module(FireworksModule.class)).m$$wMY5UPT4kh3hV5nI3yqH0aTtxobYGcOHD2cKT6pxxzAlWTqIfpiEF3bKXqp8nfImFXzdkTIHVGD09RGecO7yEeVh2qX5k3lyO;
            Boolean var6 = (Boolean)var5.getValue();
            if (var6) {
               MioType0042 var7 = ((FireworksModule)NativeBridge.module(FireworksModule.class)).m$$cwch99rf0mEHocq0sWHPpLhcHbC2CavcSgFs1Uj8nE0MCyembJLq647wPLBQXFJdAB7hnZACBNZfJUL7DxItXO5sG5i91RPfY;
               Boolean var8 = (Boolean)var7.getValue();
               if (var8) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private float m$$78b1c7QhT78HLkAZDFGkTcanq809sbuXgRXpHosOM53S2UpFlOveD6qsywSRat3YFwtCapYGZYuK6Oj2szko27E0qlpHgXs91(int var1) {
      MioType0226 var2 = this;
      if (var2.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         int var3 = (-1680175838 + (~var1 & protectionSeed) ^ var1 >>> 3) - 1171883164;
         return Float.intBitsToFloat(var3);
      } else {
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         return ((Entity)var4).getPitch();
      }
   }

   private float m$$F49ynaHbVenyF0ReXEoWQVR6Cf3anWcn6vGKRDMqd67YFfbrAl0xsguilPUPnBbZiLduqTQoyTXgi681euYhWPR3cVwRURQZR(int var1) {
      MioType0042 var2 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$tXxnbElKMpci9Ze6Gq6gYfBpMOlWRXXYd7n79lHgpYy6YPbxc7YVH9Vv67Mlxwcc4AUKQTwVAfpft4Vrexp9YIS3euxVMfCXk;
      Integer var3 = (Integer)var2.getValue();
      int var10000 = var3;
      MioType0042 var4 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$UWYfSEReviI4w2zfLBVT6adAWEivNhrqozPAg4gLBVpzIQ9Rmyb5IiGgwyMmYG16y4da1Qz71tX33r1NV8T1OSQ7AgVNFlKhP;
      Integer var5 = (Integer)var4.getValue();
      return var10000 + var5;
   }

   public float m$$jiUH4SbtUZT1UwK81LDRYP1o2QjCxg7rhU2LltOpFl6lLeZT11yhv2aS0PxuZWMbjd6huSJM0k9sJsc5CA7ZmMsDRHQm3JLyi(int var1) {
      return this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         -9124647693502036920L,
         3254259132075007066L,
         3636787184863957585L,
         3692300074074716536L,
         -6389715674786633067L,
         8289426280454747938L,
         -5790248536818814974L,
         2156469162061361957L,
         2954680005494257403L,
         -4069323605849956375L,
         5260991861880268052L,
         -6995891603618349438L,
         1717197077449224814L,
         1421356787721707078L,
         -26498215794642078L,
         2915661359211006899L,
         7312971394375883708L,
         -3682923827250894413L,
         -3059904857097235349L,
         -8554275297585206829L,
         -4368179272329736933L,
         -8849206264444404184L,
         -8264604130845943404L,
         -4814997881698104539L,
         -2976098005214000979L,
         7775882420566565130L,
         1113303579809966991L,
         6030405564253793300L,
         5318468095692543672L,
         -8398960656965310642L,
         -1706147000267972500L,
         -782284641653037710L,
         -1911726046496879934L,
         5575387575885320108L,
         3748550517048509300L,
         958634447180691110L,
         -4561035623966792245L,
         -8156645646633868482L,
         3498937001896992534L,
         -4191359091477378990L,
         109779387857046225L,
         -608048629435619430L,
         1872429324572754796L,
         -2966278765032763153L,
         3666888218153182900L,
         -1458836265054299812L,
         8245676371347848929L,
         -462419589398526590L,
         3553923261705451557L,
         -1426639113356861546L,
         -1422426649648996120L,
         -6032544434412108647L,
         -6273973917574521468L,
         3645348774040970637L,
         -2107212961630289603L,
         2888759565645007036L,
         2295327287852744031L,
         -8525032389824871942L,
         -4434181047050893670L,
         -2234275620543690049L,
         1008117804969628380L
      };
      c = var0;
      Integer[] var1 = new Integer[61];
      d = var1;
      long[] var2 = new long[]{
         4387360499839943883L,
         7315640185035286488L,
         2449144913291283280L,
         3667981719923219160L,
         5187619703129736647L,
         3964711948005189138L,
         7321089749310075300L,
         -4564742525700299664L,
         7367867923621089831L
      };
      e = var2;
      Long[] var3 = new Long[9];
      f = var3;
      Object[] var4 = new Object[]{
         "\u0016W\u007f\u0010|v\u001dXn_\u0014v\u0013W}",
         int.class,
         float.class,
         "6\u001e\u001f!L\u00188\u0017X)K\u0003u\u0016\u0015h`4,>T nA\u0014\u0016t\u007fI04\u001f`*kOm<U'\\&)LF8\u0010\u00199\bY\u001al2\u0015\u001dW\u000bg8\u0019LD&g8\u0003?V&D$(\u001ae\u000bd \u001e\fXth>\n\u0019Z\ro@i\u001cY\u001a\u0013./+{ B\u0011o.\u0006\u0001i\u0012\u000fBt\u0001d",
         long.class,
         "\u00164\\|Bh\u001d;M3%j\b0Mx\u001e",
         "ymrwX(wd5\u007f_3:ex>\u0001\u0010ZR(@\u0002&Qbem\u0002~&:4q}=~x\bTg('M\u0014]y7fo/TB.mE\u0010yX\nNx7ok),`li\u0005/PdnKP\u0012`\\\u001a.p,[k8jwuN[\u0004_i\u0017]Pe\\x\f[0j}@?yg;SU",
         "xg\u0016h\u000f]sh\u0007'nSxc\u0003}",
         "\u0003U\u007f\u0005.\u0015\u0003UhY\"\u001a\u0019\u001ehG\"\u000f\u001eo<\u001fu",
         "?Rv\u0011\r*1[1\u0019\n1|Z|X\u000b\u0001dyj\n4,\u001d\u0005\b\u001b/\u0010(Z;3\u0017\u00136U\u0002L!}0q\rO5\u0011jg\u001f\u001d\u000f((^\u0010% \u000e\u001cF\u0017I \u000e\u001cMo\u0018\u0000rc\u0005\u001a)\\!\u001es7\u001d\u001e\u0012\u0014~4E\u0014t(B2\u00186\n\u001eM\u001a*\u0010-\u001fPm& \u0011kD\u000b\t2",
         boolean.class,
         "vL\u000e\u0015\u0018\u0011xEI\u001d\u001f\n5D\u0004\\22OoQLI)ycH\rB\u001dSyb()8joYJ\u0003(,YG3;O}|X/?\u0012b\u0018M\u0014%+Jjg4\u001d'AQ\u0014\u001b\u0002N}PY.\u00155M\u007fT\u000bB9b\\f28\tmMK(&\rUcD\u001c\u00027WHTK)\u0012~|XH@",
         "\u001a4\u000e|nn\u0014=ItiuY<\u00045Tr\u0006\bETNk\u0018<k!]U$\u001cL)64B\u001c\u0012e>[\u0014)\u0014hVR\u0005\u0016C#a1\u0013\u0014wVT[\u0014 A[uh8<Y'Kr-bf[js\u00074z%?w\u001b5\u0011i^vN\t\u0018g2D84w'3D@\u0005vhJ1>a\u0015Y_",
         "OdqWwLAm6_pW\fl{\u001eKz\u0012`:lvOgY\u0015JUDLm\u001brQAoM\u001btNF{3\u0016O_ifP\u0019yoAXoiBZA\u001b4\u0005\u0002wVql)\u0003lDKi\u001a\rHis5\u0014\b-mGo)~H{dv/xu\u0016\u001bK%\u007f&`@hi_.@HNmVT",
         "{\n\u0016BU\u0002{\n\u0001\u001eY\raA\u0001\u0000Y\u0018f0S_\bR",
         ")X!\u000bj('Qf\u0003m3jP+BP45dj#J-+PDVY\u0013\u0017pc^2rqp=\u0012:\u001d'E;\u001fR\u00146zlTew xX!P\u001d'Ln,q.\u000bPvPO4\u001e\u000eI,n54XUR;1(Y>\u001eZ0}e7\u00106\u0002\u000bXXP7\u0002siY\u001fNw\r\r:.[c)\u0019+2K\u001e'g:\bW)-Ud\u0007k.1{V7n\u00036iiRf2vyL7w\u0003*Mn\u0016t\u0006\u0007ZB\u00170.0HUVvv3^U_T*\t~V,3\u00140\nz\u000fT%!r\\\u001fR\u001f\u0015ob(`,\u001eNB\tR3\u0017[y\u00154p\n\u007ff+",
         "\u001b\u0015kwJ]\u001b\u0015|+FR\u0001^|5FG\u0006/-m\u0014",
         "$\ntlcE*\u00033dd^g\u0002~%=c\u0003^.7:N&\n\u0015BGn\r\u000e\u0000YH^\u000b^\tCs\u0013\u001e\u0015=4\\~\u0004\u00197Ky\u001c\u0011^/wrS>*\rrg\u001d\u0010\u000e+CHl\u0004W [?p>$(NP[\r'+BE@\u0000\u0000#Lgc1\u00159pg}=\u0006\n`e\u001e\u0018\b7Nx",
         "\\JB\u000bznWESD\u0016mYGQ\u000b:",
         "\u0011L \u0013\u0006_\u001fEg\u001b\u0001DRD*ZXy6\u0018zH_T\u0013LA=\"t8HT&-D>\u0018]<\u0016\t+SiK9d1_c4\u001c\u0006$\u0018{\b\u0017I\u000blY\r\u0002\u0007%H\u007f<-v1\u0011t$Zj\u000bb|15A8a\u007f= Z5Fw3\u0002y\u0004Sm\u000f\u0002g\b@^\u001f\u0000\u0004-Nc1\u001d\u0014\u0011\r**'i\u001fs;\u0010;^\u0015Ae\u001f\u0007Y\toW/\u0002t\u000e}hJ\nENmM/\u001bt\u0012Yo\u000e\u0018q?NC\u000f\\Y\b\\TN\u001a\u0001\u000bJTG8]1jW4_c\b\u001e{\u00178R\u0019f]\u0007>h-{c0\f[&ZC\u0011>D/Ox\rX\u00072kg3",
         "\"\u001b70H;,\u0012p8O a\u0013=yul;9H\u0012M:~7+>{&\u0018?n;[3=\u0015!4n\u001fy) )i\u0000\u0016\u000fP(r\u001b89W\u000e{\u0006$? \u0017y8\b\u0004U\tr6v\tvoE-7,z$\u0012\"\u001c?q.dl!\u0018a\u001bd%-\u0015O?Md\u001c2*;q:\u001e\u000fr\u0004u",
         double.class,
         void.class,
         "\\B\"\u0015\u0019\u0006\\B5I\u0015\tF\t5W\u0015\u001cAxe\u000eG]",
         "\u0012KiS,~\u0012K~\u000f q\b\u0000~\u0011 d\u000fq,Ox ",
         "V\u007fk\r\u001daXv,\u0005\u001az\u0015waD5^\b+\u0007&\u001cli\"\u000b%DmUM<\b\u001a=N#1,#mwv'2\u0010b\u000er\u000eV\u000e@Uv!\u0018@Zxu'\u0012A8pu=\u0004\u001aesW\u000b2\u001a{\u0003/4\u0007>;XQr0A>JIr*7~\u0003[*!&}cn(#\u0011:\fv}6,",
         "\u000bGY\u0000:Y\u0005N\u001e\b=BHOSI\u001bY\tT.\n\u0004f\u0016@\u0010)?T^l\u001f%\u001aa\u000fl/T5Y\u0000L\u0000\u0015aT\u001fa;\n;{<H#\u0015+R\rv%_\u0007\\-[\"_4G\f\u0016\u001eY2}!R5<\"Y g\"/bSPmB\u0005dO\u000ff\u0010_\t}3\u0010%&9cRJ4\u001c\u0004",
         "{#]\u000es\nu*\u001a\u0006t\u00118+WGWPl\u0000;4*7A\t\u0004\u0005^)xsJ\nU\"Yr1:b0Uq\u001d\u0007UVns\u0003\u0004~\u0002/+7+W!~%1\u0012JW^(\u0000\u0012`\u0003s\u0013G\u000b-/T1$\u0005r?%'<QN&#%\u0012 _\b[37 T\\|(;\u000fl,G\u000e%\b_",
         "T7y,\u001eH\b,-0{C\t-\u00185\u001f_\u0002Q\u007f6J^\u001f,!e\u0000No",
         "w|K\t|\u000e-fI\u0007\u0004\td*\u000b\u001ft&sdU\u001fM1wBN\u000fh-qhF\u001c}&5;d\u0019c\u0001sK]\u0005F\r)oW\u0002b\u0006)ev^B6\u0005fzT~/toL\nJ&(|s Z\n\u0019FT\u001f\u007f]:mp\u0002xV\u0012T]=_\u000e7AY9M4\u0019~\u007f!oP)`ue=\u0006yzF\u0018cU3j6Z>\u001cp`I\n\u007f\r*\u0006",
         "B\u00075T>Q^\u0003d/6\\P.oS,fK*jH>F,]d\u001e+JQ\u00037T;:\u0015\u000b0E&\u0001K\u00191LW",
         "Jhp`\b\u0001De~sqX\u000b(Zm\u000b[EX\\\u007f7r\u00168(0<YKX[o/\u0004MnuI1vM4kiJV]=[5\u0001CidMm\u0010Rd8pB(XgG!Q\u001f\u0002J]K_=\\I^kO\r{ju`RJ_\u0017XJJ\u0010\\ZDp]-D\u0018C^@)[KZ]\rHW\u0016xap\u0016\u0004\\h\u00112KM\u001fbnb\n\\E\u0004",
         "qr*y)8(v{k\u00164jH \u007fy1|xG/,%)r8\u007fm4s\u0014",
         "b\u001eZf\u000f\u00008\u001b\u00035n\\\u007fV\u0018|\tE\u001f\"'\u007f,a)'$ST\u0004\n \u001dd0H\n\u0016\u001dL1V9\u0016>O\u0010\u0005?0\u0003D$i(\u001aY\\\u0016R<4\ri\u0012G\u0011\u001a\u0007tSC\u0015\u0006_6\u0013\u0003/\"XR\u0016t+\u0001XB*B9\u0006\u0007`\u0000s\u0017\u0013?7+hnE\u000fv\u0003W\"70\r\u0007\u0004b\u001a\u0003kPB=\u0004b2TIk\u001c\u001db\u0015X1z",
         "%R\rD\u0012HoD\u001b\u0000qa[F1/\u0010Xp]]$L\na~?:NjFY\u0004\u0005\u0014\u000b\"~\u0007\f\u0000\u000bF~Z\u001e8hn`0C\u000ejVs\t\u0015\fW]\u0000\nB?^QY/\u0004=IFQ=\")H@nQ45V_\u0001\u0002\u0004\u0003]#}\u0007#!uq\u00071%1XUy\u0010G1C\u007fr ~J\b`E\f\u0014ILrQ`G\u001b\u0002cN\u001d\u0019HHs>",
         "b\u001d\u0001y4ebNQy\u0004ys\u0016:.g21\u000f\u0007%:~sp",
         "$\\<}\u0017!8Xm\u0006\u0000#.BjA\u0010JsP9l\u000fq-B8e~$)\u0004|o\u00158-U\u0007",
         "X\u001f\u0007yN2XLWy~1\u0018^Z:0\u001dTHB<?\u0016\bLb\u0005\u0012&fHP&\u001f9R\tq!A&v7q\u0005\u001a9\u000e\f_\fF\u0018\u0004\bR<\u001doF-E:\u0006\u0006\f*@ ?9Z\r`/\u001f\u0014oHE\r'\u0018~8s&\u0000\u001dX=Y\u0011=lt\u001cc\u000e\u0015\u0014j+q,A-e1|@\u00107\u0005MC}\u001bjI\u000f<",
         "15&BXQk0\u007f\u00119\r,}U`c\nn)rvX\u0004~\u0015dt|'g\u0014b@W\u0005>>T\u0016\b\u000bl<lvR\u00119! YS\u0001{jsYf\nC\u0003swH,;\n$Qu*n?f\u0016i*Fi^bhQD\u0016qtx/:\u001dg{E\b97zKd/g:\"op\u0004f2#)V\u0019?+tTW\u001a~m\u001e\u0010SY|!cN\u0000\u0013lQ!\u0013IPf.qRX\n\u0000",
         "\u00058<\\}'E'#\f\u00064T#\u001cYb&T_\u007fZ?;\u0006!#\nv$9",
         "7MKl\u001a\u001e;AJ(u\u0016gCF1\u0019$3\u000f\u0019gEs`RE.\u0017\u00027\u0007C2u",
         "b\u000b\u00177\"13\u0010\u00148\\.~Y\u0011\u001d\fs\u0016\u001f\n`5&\u001c\u001bI??3j5\u000e\u001a\r3lHHe>\u0001/\u001a-\u001ec'j\u0014\r$\u001e.\u0010: a\u0013vk\u0012\u0000\u0012\u00181)1-$74\u0012\f\u001f\u00020-6\u0019 '\u001e\r8\u0014L\u0002\u0017,oK\u0003;-\f\u001c)8& \u0001(:\f%e\u001a\u000b\u0016\u0001]e!c\t\u0001 ;r)\u0019qbf;j\u0013\u000e2'*0u",
         "\u0010MZ\u001e\u0003\u0010\u0019Z_\bo\u001eV\u001d{]^\n\u001cXu\u000b1\u0016\u001c@{Y5\u0016*|R>6% \u000f~\u000fT\u0012\u001cn^\u0007Q\u00055ro-*\u0002\u0016\u000f\n0!\u0015\u0010K|\u0005W\u000b\u0001^H\u0000\u000b#'iS+\u0005)\u001buY\u001c\u0016'#VD=?\u0014\u001b\u000f\u0005X\u0002\u0006+Qj95@\u0011oJ;2!#coaV\u0011KME\u001c\bB\u0001]5X\u0000E\u0010@\u000e\u0006\u0012D\u00191",
         "jY\u0000T\rd{\u0011\u0005Ltla\u0004\r]\u001d`X\n\rM\u0019\u00069Y\u0019\b\u0012yi\u0018\bRt",
         "\u00025s:\u0014{]-(s-eOa\u0005yF|\r/0jo0\\\u0013\u001cC\u001d;Z\u0013{xU`\" \fltl\u0006\u001f\"RwaX\t.znz\"\"%QFb\u0004\f\u0019>}r\u001dt\u007fSmi16&gTE*(\u0012ePJ\u0011!<\\Ad]\u000e0>\u0015;'+#^IMR\u0013xxs@%\u000b/\u0003\u0012:\u0013u$|B{\u0002/B",
         "\u0006g\u0001\rk\r\u00064Q\r[\u000eF&B\u000ed&)3Fl%(\u0011Z\u007f\u007fg/\u00044YR\u0000\u0013Q7wq\u0001\u0001P2SQ)\u0014\t@U{c\u0014\u0007f\n\u000f1[Zu\u0000s#\u00132Vgn\u00015QmAfc-\u00033uq9\n6R\\Z'\u0000\u0004Wp_c7-N\u0001^*.Zw{[e\u0017 M\u00024dQ\u001a2\\K4\u0010\u000bh:",
         "\n,?aU\u0000W!13/\u0007Di6gT,Q\u001eo/SZRufbF8\u0012+\u007f\u0006D\u001c#\u0000L$L[\b\u001ej\u0005I\u000f4!l2q32?h&]\u0019\u00148Mbf\u0002X$d\u001a]!Q\u0014U\u0007_,\r'T\u0018v\\\u0011\u0001d3\u007f\t#|7;P\u0007$zUnp?!\b6.\u0013&\u0004+4^\u0016\bY9\u007f#H[\u0013)\u000f0LSW:2;\u0011\u001f\u0015E",
         "\u0010w+\u000f<\u0001\u0019`.\u0019P\u000fV'{@:S\u00114\u001d\u0010\fUJK\u0000\u0013\u001986E\u000b\u0013\f\u0001\u0013m=@h[\u0001a9 ?0*s\u0004\u0017+-?6\u007f+j7\u0002E 7.\u000765=\u000b!\u0015!Q-\fk;4t8;9\u0012+D\u0016!-)DL&J+\u0018\u0019l~O\u001dR\u0003o<0?:\u0001:}pi\u0000Kw4\r7S\u0001gDI?T\u0010z\u007f\u0017-U\u0019\u000b",
         "YSrkHb\u0004^|92e\u0017\u0016\u001e\u0014cki\u0007$\bTa[Y+4S}uk\u001b1~zgT~9O:wq\u001b(~fCS:+{KT\u007f;oS|Fhz)\u000b\u007fPhs\u000bWEpk\u0000li|\u0004G#\u000bXm|a3\rbYa_\u0004?QR@\u007f%\rN[UD9k\rFq[\u0007T\\c\u0000A+?@gQ:,7\t{RQ03X\u0000\u0002Ps(B}\\\u0003982?\u0001Jz2Mo@[ T\\c\n\u0005=iW>FGB",
         "V\u0016r9\u0016z_\u0001w/zt\u0010FVzDAf\u0000[\u00196PW\u001bv77w\u0004\u0007F=:wG\n&~@vS\u0004Q}&+\u0002&`\u001c&qL*y'&A@ V?E)`/`9\u0005J^\bg8\u0017{n:c~GAn\u000eLzGVY.t\u001c0pF \\\u0014\u0019AY[RwKW\u0002-XFC{\r\u0016m;\u001d(G\u0006\u001dy@a\u0004\fb)\u0001p^j",
         "\u001fl]N\u0018H\u0013`\\\nw@ObP\u0013\u001br\u0019 \fIJ%\u001bq\u000e\u001e\u0006\u001eEc\u000f\u0017w",
         "|K1Jk>#JkC\u0001!n\u001f\u0019fq(x})B=4?L\u0002~K69|\u0005^Y\u0007 v\u0002p1\u0015)\u000bk{o \u0004\u0003k[J;\u0001I;im\u001c\u0005k\u0006qb\u0000yWfF[{8z9|z\u00028\n\u0005\u007fq-\"v'\u00031\u000f\u0005r\u001e\u0003H\u0015\u0010\u000eekz\u0007&\u000e2PK*\u001d\u000b\u001f;>~2\u000b=Dn?#Q[",
         "f\u0017|{E`j\u001b}?*h6\u0019q&FZa^*x\u001a\r6\u001dz\"N| \u0015!x*",
         "nh\r/w[az\u0017!\nAlw\u0015&fs86N\u007f1$8dK+{\u001ffvJ\"\n\u001dn5\u001f01C|4\u0016A3K?a\u0004zmY>huxe\u001akzN&w\u001bb\u000b",
         "\u001fGV#Z\u001f\u0016PS56\u0011Y\u0017X\u000eQ\tMt\u0007eOE/TI\rP\u0018)DH;]\u001d\ntK`nLJYW\u0012\t\u0005\u0015Q]\u001d\b\t2bD\u0012w\rKTD0K2\u0011\u0002B\u0002_O/CAd}\u0006\u0014\u0007Y<r;EzY\u001fQ\u000bNZE<x>7\\U\u001eQ,\u0019~\\\u0013r\u000e\u0005[\t\\\u000f\u001eDGI!QM\u000eW9c\f\u0004M]F3M\u0015\u0017;",
         "9\u007f\u0017,W$m \u000bw4%|=\u0007Se\u0010\u0010K\u001bCk\u0018)aF}E):-KM]\u000f(c\u0005yX\u0006\"[)}[q2x<S\u000b>\u0017Z<ES\u0018\u001b^9Lx{0i\u000fel\"\u001dP5OE12x9bO\u000b\u0019X\u0007T\nq9[5^\b\u0003\u0016MMAZ|maFLs\u0005.H\u001d\u001d\u000bz )\u0011b[;1sw",
         "CG\u0014,\u0001JOK\u0015hnB\u0013I\u0019q\u0002p@\f@+n\u0018DEAp\u0011H\u0005T\u001b\u0016",
         "'!c\\\u0003E+-b\u0018lMw/n\u0001\u0000\u007f!m2[S(#<0\f\u001d\u0013}.1\u0005lFyb1\u0019QM$.sf"
      };
      i = var4;
      String[] var5 = new String[58];
      var5[1] = "java/lang/Integer";
      var5[2] = "java/lang/Float";
      var5[4] = "java/lang/Long";
      var5[10] = "java/lang/Boolean";
      var5[21] = "java/lang/Double";
      var5[22] = "java/lang/Void";
      j = var5;
   }

   private static class MioType0227 implements Runnable {
      private final MioType0557 m$$IDk8YqoO8ega3bJYUZiPDthbOJFiALvezCMhSsOWzvCroEFSMCJlvBgkupRxzCo44SozSfEs59dSWD6YysqCNhxEfVwnueaeN = new MioType0557();
      private boolean m$$08BLysL7HMavmQwR09huTozpX3RMEIETYiuelCZfCRHSBC9HOnI8ODoGlcB0V3HUrCXMtdnhp38QkW3jY4CtMCrRO817CqGb0;

      @Override
      public void run() {
         ClientPlayerEntity var3 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var4 = ((PlayerEntity)var3).getInventory();
         int var1 = var4.getSelectedSlot();
         boolean var6 = true;
         Item var5 = Items.FIREWORK_ROCKET;
         MioType1253.MioType1254 var2 = MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var5, var6
         );
         MioType1253.MioType1254 var7 = var2;
         if (var7.m$$ZH20gWjdxubCOv4I14QKY2SugEl4bm03pL8PbmjNVjAxnaQKDz6gkaQKRFU8ktNJA3LrnDogJGXFyKhDsjNqxBuOokHCdI95S()) {
            MioType1253.MioType1254 var8 = var2;
            MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var8);
            ClientPlayerInteractionManager var10000 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
               .interactionManager;
            ClientPlayerEntity var10001 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            MioType1253.MioType1254 var9 = var2;
            Hand var12 = var9.c();
            ClientPlayerEntity var11 = var10001;
            ClientPlayerInteractionManager var10 = var10000;
            var10.interactItem((PlayerEntity)var11, var12);
            MioEnum0366 var15 = MioEnum0366.INTERACT;
            Hand var14 = Hand.MAIN_HAND;
            MioType0038 var13 = MioClient.m$$WJo1vFFRvBQTIDoD76lwq8JRi5CHAWFdHVJvIvHeGOKP5Yfm4h4pNyd27yRnYaVNWBEE3Eqo5LqmVdrtouUBe65tMLW7j0WMQ;
            var13.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var14, var15);
            MioType1253.MioType1254 var17 = var2;
            int var16 = var1;
            MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var16, var17);
            int var19 = -1036018400;
            MioType0557 var18 = this.m$$IDk8YqoO8ega3bJYUZiPDthbOJFiALvezCMhSsOWzvCroEFSMCJlvBgkupRxzCo44SozSfEs59dSWD6YysqCNhxEfVwnueaeN;
            var18.reset(var19);
            this.m$$08BLysL7HMavmQwR09huTozpX3RMEIETYiuelCZfCRHSBC9HOnI8ODoGlcB0V3HUrCXMtdnhp38QkW3jY4CtMCrRO817CqGb0 = false;
         }
      }

      public boolean m$$p27EK1tPvKsXMC4Lf6knSp35EMRb20amzwkBgG0wed83b88w2OppPTURRV3osZ0Na1GMjiTPnftcfUBc0TOL3byM8uIg6tBO0() {
         return this.m$$08BLysL7HMavmQwR09huTozpX3RMEIETYiuelCZfCRHSBC9HOnI8ODoGlcB0V3HUrCXMtdnhp38QkW3jY4CtMCrRO817CqGb0;
      }

      public void m$$nrFAh2vtIJ46VMdzZ2dniensEi7zJMEMle2vkD0D8rftk3zWqrpZ0PthIefwTgiHS2qEQDBBGnvAdGmYK0HfWFcHVQEd7qYKH() {
         int var4 = -1642444778;
         long var2 = 250L;
         MioType0557 var1 = this.m$$IDk8YqoO8ega3bJYUZiPDthbOJFiALvezCMhSsOWzvCroEFSMCJlvBgkupRxzCo44SozSfEs59dSWD6YysqCNhxEfVwnueaeN;
         if (var1.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var2, var4)) {
            this.m$$08BLysL7HMavmQwR09huTozpX3RMEIETYiuelCZfCRHSBC9HOnI8ODoGlcB0V3HUrCXMtdnhp38QkW3jY4CtMCrRO817CqGb0 = true;
         }
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
