package me.mioclient;

import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class MioType0963 implements MioContract1515 {
   private static SpeedMineModule m$$s3PcjzojemLST8aldhhvNbZ6xM90IhK3zZ6B3gsWqoFeUpQLy1KdKJFSY8VonjdsJw1LNd1uUaFq2wFaxwL4E0FZomkhGrdeK;
   protected final HoleFillModule m$$un1qYKyRnWm4xNcu1fiQPTzKVxk4Ko4sT2C1jyyNDRkNFfcyTxufHyRPolBQysFva8TebJMxlWUXWIkHVRbmmhNigonpeAr6f;

   public MioType0963(HoleFillModule var1) {
      this.m$$un1qYKyRnWm4xNcu1fiQPTzKVxk4Ko4sT2C1jyyNDRkNFfcyTxufHyRPolBQysFva8TebJMxlWUXWIkHVRbmmhNigonpeAr6f = var1;
   }

   @Override
   public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0045 var1) {
      SpeedMineModule var3 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      if (var3.isToggled()) {
         MioType0042 var4 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$hVrmgElQK0sbEd9Dp79SNqMzaaqEhZ1gu7IDxT3jqHV3OrORTJNUwErnv9YdnhC8CtoGrAzO9TQNuZ6baBj88zSkI96UwCefE;
         if (var4.getValue() == MioEnum1507.INSTANT) {
            SpeedMineModule var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
            int var6 = -755079400;
            SpeedMineModule var5 = var10000;
            if (var5.m$$1R9WejmiNHGK0HLtf02SlH4LO5B6waqy9FKT3XP6dzQ6RF2qZKNIFyBiC8vFtNhDOyrhRexP2Qi7lRGIgvzTxmM7qmBwQRfHJ(var6) != null) {
               var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
               int var8 = -755079400;
               SpeedMineModule var7 = var10000;
               BlockPos var9 = var7.m$$1R9WejmiNHGK0HLtf02SlH4LO5B6waqy9FKT3XP6dzQ6RF2qZKNIFyBiC8vFtNhDOyrhRexP2Qi7lRGIgvzTxmM7qmBwQRfHJ(var8);
               Vec3d var2 = var9.toCenterPos();
               int var11 = 456285739;
               MioType0045 var10 = var1;
               Box var43 = var10.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var11);
               Vec3d var13 = var2;
               Box var12 = var43;
               if (var12.contains(var13)) {
                  return false;
               }
            }
         }
      }

      label35: {
         int var15 = 456285739;
         MioType0045 var14 = var1;
         Box var16 = var14.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var15);
         double var44 = var16.getLengthX();
         long var17 = 4607182418800017408L;
         if (var44 == 1.0) {
            int var20 = 456285739;
            MioType0045 var19 = var1;
            Box var21 = var19.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var20);
            var44 = var21.getLengthZ();
            long var22 = 4607182418800017408L;
            if (var44 == 1.0) {
               break label35;
            }
         }

         MioType0042 var24 = this.m$$un1qYKyRnWm4xNcu1fiQPTzKVxk4Ko4sT2C1jyyNDRkNFfcyTxufHyRPolBQysFva8TebJMxlWUXWIkHVRbmmhNigonpeAr6f.m$$Te4uhXEkgoEiK0lOzdxHPjDjk5RmPnkeOte8eoIW38IJBjjXRhtoNaVkwnDeFuU1NMnlYrOCQ6U75p3mOqePcJ5GUrVqavwkA;
         Boolean var25 = (Boolean)var24.getValue();
         if (!var25) {
            return false;
         }
      }

      ClientPlayerEntity var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var46 = ((Entity)var26).getEyePos();
      int var28 = 1152675546;
      MioType0045 var27 = var1;
      BlockPos var29 = var27.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var28);
      Vec3d var31 = var29.toCenterPos();
      Vec3d var30 = var46;
      double var47 = var30.distanceTo(var31);
      MioType0042 var32 = this.m$$un1qYKyRnWm4xNcu1fiQPTzKVxk4Ko4sT2C1jyyNDRkNFfcyTxufHyRPolBQysFva8TebJMxlWUXWIkHVRbmmhNigonpeAr6f.m$$8xJHdBcgBvyxV7FzXXP8nffcH3ZBvvAzvSYESdi1Rv9zeL7CMT219c96ALLSFWRLhFgqNfjEGymcs94jHVA5RrGdMxEQILo9G;
      Float var33 = (Float)var32.getValue();
      if (var47 <= var33.floatValue()) {
         ClientPlayerEntity var34 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var48 = ((Entity)var34).getEyePos().y;
         int var36 = 1152675546;
         MioType0045 var35 = var1;
         BlockPos var37 = var35.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var36);
         double var38 = var48 - var37.toCenterPos().y;
         double var49 = Math.abs(var38);
         MioType0042 var40 = this.m$$un1qYKyRnWm4xNcu1fiQPTzKVxk4Ko4sT2C1jyyNDRkNFfcyTxufHyRPolBQysFva8TebJMxlWUXWIkHVRbmmhNigonpeAr6f.m$$vREdh2EO2rLEkdiXSLomAZ9blWtq7OeSnjUpfw2MeuBXxKSsGWXAmYGUtIEADQhE1V2JPhsqHkQSugEUHBNY44URqXT9jM0Ue;
         Float var41 = (Float)var40.getValue();
         if (var49 <= var41.floatValue()) {
            return true;
         }
      }

      return false;
   }

   private static CrashException b(CrashException var0) {
      return var0;
   }
}
