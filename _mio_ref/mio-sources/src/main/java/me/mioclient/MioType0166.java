package me.mioclient;

import java.util.Iterator;
import java.util.List;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;

public class MioType0166 extends MioType0963 {
   public MioType0166(HoleFillModule var1) {
      super(var1);
   }

   @Override
   public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0045 var1) {
      ClientWorld var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      List var8 = var7.getPlayers();
      Iterator var2 = var8.iterator();

      while (true) {
         AbstractClientPlayerEntity var3;
         AbstractClientPlayerEntity var17;
         int var18;
         do {
            MioType0166 var13;
            MioType0045 var14;
            do {
               Iterator var9 = var2;
               if (!var9.hasNext()) {
                  return false;
               }

               Iterator var10 = var2;
               var3 = (AbstractClientPlayerEntity)var10.next();
               MioType0042 var11 = this.m$$un1qYKyRnWm4xNcu1fiQPTzKVxk4Ko4sT2C1jyyNDRkNFfcyTxufHyRPolBQysFva8TebJMxlWUXWIkHVRbmmhNigonpeAr6f.m$$Tvc1RqOjaFvNsmD0QGeMx3G1EWpI2j18ubyXNsPmGzzd5PiR0P0DB6RZUtG35aeP68iXZZi27RW30AkAz3Tvzod5nKzhwqRXk;
               Boolean var12 = (Boolean)var11.getValue();
               if (!var12) {
                  break;
               }

               var14 = var1;
               var13 = this;
            } while (!var13.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var14));

            MioType0042 var15 = this.m$$un1qYKyRnWm4xNcu1fiQPTzKVxk4Ko4sT2C1jyyNDRkNFfcyTxufHyRPolBQysFva8TebJMxlWUXWIkHVRbmmhNigonpeAr6f.m$$N2kpEGNwRWEwNTVRWxcZQg3arg90eaDSZxvV7Jq5y37XnaBvSWw7eMrDDFjZhowAV0BYnhuXdfEnFAIF51i2ytZBObgDkVsyW;
            Boolean var16 = (Boolean)var15.getValue();
            if (!var16) {
               break;
            }

            var18 = 369094740;
            var17 = var3;
         } while (!MioType0342.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn((LivingEntity)var17, var18));

         AbstractClientPlayerEntity var19 = var3;
         if (!((LivingEntity)var19).isDead()
            && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player != var3) {
            AbstractClientPlayerEntity var21 = var3;
            MioType0973 var20 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
            if (!var20.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA((PlayerEntity)var21)) {
               MioType1494 var10000 = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
               AbstractClientPlayerEntity var22 = var3;
               Vec3d var23 = ((Entity)var22).getEntityPos();
               BlockPos var10001 = BlockPos.ofFloored((Position)var23);
               int var26 = 28274283;
               BlockPos var25 = var10001;
               MioType1494 var24 = var10000;
               if (!var24.m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(var25, var26)
                  && super.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1)) {
                  MioType0042 var27 = this.m$$un1qYKyRnWm4xNcu1fiQPTzKVxk4Ko4sT2C1jyyNDRkNFfcyTxufHyRPolBQysFva8TebJMxlWUXWIkHVRbmmhNigonpeAr6f.m$$gTDCso2Ix8ThJTrItVyQNB69dcHOAuu3RJYo6OCSdblIVK93vPiACgH6mj2klaiMfoDfSopjdRHMGM8KN5qqTgZe9aFrt83ps;
                  Boolean var28 = (Boolean)var27.getValue();
                  if (!var28) {
                     int var39 = 622015488;
                     AbstractClientPlayerEntity var38 = var3;
                     Box var43 = MioType0725.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                        (LivingEntity)var38, var39
                     );
                     AbstractClientPlayerEntity var42 = var3;
                     MioType0045 var41 = var1;
                     MioType0166 var40 = this;
                     if (var40.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                        var41, (PlayerEntity)var42, var43
                     )) {
                        continue;
                     }
                     break;
                  } else {
                     boolean var4 = false;
                     MioType0042 var30 = this.m$$un1qYKyRnWm4xNcu1fiQPTzKVxk4Ko4sT2C1jyyNDRkNFfcyTxufHyRPolBQysFva8TebJMxlWUXWIkHVRbmmhNigonpeAr6f.m$$Q27Ayt9EnssNGqYv1h4uGvhNqmCdM8LRpTwqxtIvduiP5MZU2tB383S2olheqMZbQHPtJjr2LaPhg2dNGACATFc7SLWmuxtFY;
                     AbstractClientPlayerEntity var29 = var3;

                     for (int var5 = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                           (PlayerEntity)var29, var30
                        );
                        var5 > 1;
                        var5--
                     ) {
                        int var33 = var5;
                        AbstractClientPlayerEntity var32 = var3;
                        MioType0332 var31 = MioClient.m$$txOUqO32iGgvXJaVSvVeT5G1g76LYpGYfpvqnP6DsrGNmsklQqAmyeuLnx9MCk5qk0ig23ZHwwQxKNmjri8t5PjPxwCSlgOOR;
                        Box var6 = var31.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                           (PlayerEntity)var32, var33
                        );
                        Box var37 = var6;
                        AbstractClientPlayerEntity var36 = var3;
                        MioType0045 var35 = var1;
                        MioType0166 var34 = this;
                        if (!var34.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                           var35, (PlayerEntity)var36, var37
                        )) {
                           var4 = true;
                           break;
                        }
                     }

                     if (var4) {
                        break;
                     }
                  }
               }
            }
         }
      }

      return true;
   }

   private boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0045 var1) {
      MioType1494 var10000 = MioClient.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ;
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var3 = ((Entity)var2).getEntityPos();
      BlockPos var10001 = BlockPos.ofFloored((Position)var3);
      int var6 = 28274283;
      BlockPos var5 = var10001;
      MioType1494 var4 = var10000;
      if (!var4.m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(var5, var6)) {
         ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var15 = ((Entity)var7).getEntityPos();
         int var9 = 1152675546;
         MioType0045 var8 = var1;
         BlockPos var10 = var8.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var9);
         Vec3d var12 = var10.toCenterPos();
         Vec3d var11 = var15;
         double var16 = var11.distanceTo(var12);
         long var13 = 4611686018427387904L;
         if (!(var16 >= 2.0)) {
            return false;
         }
      }

      return true;
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MioType0045 var1, PlayerEntity var2, Box var3
   ) {
      boolean var10000;
      label29: {
         int var7 = -1833311163;
         PlayerEntity var6 = var2;
         if (MioType0993.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var6, var7)) {
            int var9 = 1152675546;
            MioType0045 var8 = var1;
            BlockPos var10 = var8.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var9);
            Vec3d var12 = var10.toCenterPos();
            PlayerEntity var11 = var2;
            if (!MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11, var12)) {
               var10000 = false;
               break label29;
            }
         }

         var10000 = true;
      }

      boolean var4 = var10000;
      Box var13 = var3;
      Vec3d var5 = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13);
      int var15 = 1152675546;
      MioType0045 var14 = var1;
      BlockPos var16 = var14.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var15);
      Vec3d var32 = var16.toCenterPos();
      Box var17 = var3;
      Vec3d var10001 = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var17);
      int var20 = -701744804;
      Vec3d var19 = var10001;
      Vec3d var18 = var32;
      float var33 = MioType0527.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var18, var19, var20);
      MioType0042 var21 = this.m$$un1qYKyRnWm4xNcu1fiQPTzKVxk4Ko4sT2C1jyyNDRkNFfcyTxufHyRPolBQysFva8TebJMxlWUXWIkHVRbmmhNigonpeAr6f.m$$PHsqpxQb79VVHw96uQpKN1Ugg3DUBtxMDwHIhxckXZa4UVFXSWUM0fk6uRywplTjlJ6EklhtBnxQpynT7FjTligQS1LdSDsel;
      Float var22 = (Float)var21.getValue();
      if (!(var33 > var22)) {
         Vec3d var23 = var5;
         double var34 = var23.getY();
         int var25 = 1152675546;
         MioType0045 var24 = var1;
         BlockPos var26 = var24.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var25);
         if (!(var34 <= ((Vec3i)var26).getY())) {
            double var35 = var3.minY;
            int var28 = 1152675546;
            MioType0045 var27 = var1;
            BlockPos var29 = var27.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var28);
            double var36 = var35 - ((Vec3i)var29).getY();
            long var30 = 4616189618054758400L;
            if (!(var36 > 4.0) && var4) {
               return false;
            }
         }
      }

      return true;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
