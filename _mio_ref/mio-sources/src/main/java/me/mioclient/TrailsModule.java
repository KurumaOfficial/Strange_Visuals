package me.mioclient;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Vec3d;

public class TrailsModule extends Module {
   private final HashMap m$$vEroAt90NjSyMizPnlXBvr4HRj8YrNssFvEEd4BRU6PkMV3puwJ2wqG6Zk8Mp91dWYXSaEjVDi8Ie2UQxCnd5FmuKEDGnuDRF = new HashMap();
   private MioType0042 m$$UrDLIsqhxUaeUMk1R1VmSWu9FI3XL0JVyiuX3UIbdX1jwavzReg3z0KcBDYYa7zFzIjq1qgJgfrVMCMXAeGtRCdfcBRTQQYKB;
   private MioType0042 m$$mYfD4kGKJbjyO4IegQJijUG5XDz8DEpShpafXm3IdMuyR3UnqMxR8GMovtOtQHFdIzlfqV6j1UzFcrdBY4cn9FT5LzhKvY4Fs;
   private MioType0042 m$$eswJpoEy1wJFv61Tt00dQ04ZGuRIqqFAvzOwx6rpU30iqeoXGJXs2rnO55mslZHtsIZs9Sg1fg3KdUFQLMmblDr8H6taNEhub;
   private MioType0042 m$$PFso3wl53VOBGlMMX8lggMpfuKo72Ylq1wIJsOXxF2BpHBhpBbkhYUjmhs5StJGufoShWpIGigf8KRQQONlwfDC7zkm6dEP2S;
   private MioType0042 m$$ef91YRTjJ9ieUGsdkRHH1g5k1sdNjixRSXNuYQyQNiSgkRxeHFTOGeWI4O1kxNWo1HZt35ffDw5fQt7B1RSmv8fCtHquoL8s0;
   private MioType0042 m$$mWBEBy9koAlSpKwlCNPFYTBgl9i2aAnDPtIxXB2HDu785ZTxyMqqWpl3xOJcrvhWBbyhzIB7v2VtS4osDGcpsnbf7UPKk6XeR;
   private MioType0042 m$$SYbFyH1JArCkyyX2nCAg0fi4c8BEHlcWqy6EYnpYkKrJahDqGgBxzhxuoVu4faRQ4bMhF1px4AbN5aD7TpuZ0xzdrMcsN77qg;
   private MioType0042 m$$KXVhEGNhJ37XiyuqsZfng3YNTHc8UdGNhPf7rmZtsnyLtGYGpxLHvmy1wafgob7IuGzgXywsY0OHKIJ1pJomP1sRwCLR7gWFf;
   private MioType0042 m$$xp1mxMnbQwaOMaqhnLEg0KWNuBGlBqYpyrDWl7qmnvYlYXMBIZZuPvgwVa4txt0wQ1RYTYdtVNeYJCjkDniXzkzrqEw6Tk3VS;
   private MioType0042 m$$aqaNzw4eXLQ3RUvgZKYfILhq3lnS4DvUU8iItJdmBoc3CMAJJPUYPUKYMqXyM5guSYvFlzhWnImKWtEF90bQH6MS1wu9Bt6A2;
   private MioType0042 m$$MQFKt0W8Mc1pfXYcZMFnpem7ScZIq7KsQ4fStE4LnbNuB4p3u4M8xPoE2yq70XGTsSMYiR2GSBoMCMa7xPXUZ5KcTJat78olW;
   private MioType0042 m$$KKqahQ1Qvr7NNmIoMqNvPSEBMppfkqmLqOWWtI9HEfRUQEHwCEIgCE7vpS1BsF1Qb5dqJebcs3PZfWsNZbKc018Z0CUlnV4Ey;
   private MioType0042 m$$zDtERRdFVfprfX3cBvhth1QYgKpfVaZpIQAnJajLkMIAPnvsXZflQvhRfQisVue0RTwGFEVHHIKISvrBJs5CmZFW9qd1Aox4K;
   private MioType0042 m$$bKkYWpT90TVAywi0O2FNgm3uzXsDvUAOS2ZzwRTUjMyhVKVfCGwUzyqKdl4rwJEdW7M0Ca6zXpnNIuG1x2eC7mNKJmu7tUmPh;
   private MioType0042 m$$MvbHvZsq4rRLdEcBAyKCsNCRXVLJH9RZRC2YJ2WJ6a41SYzQNDBbCI5CCBCoqpXFNTa8HgoQmgI2NmnZ6tXn6pqY0OOkBx8LO;
   private final MioType0557 m$$KZNQ2mrvCkyDrZki7ctzPmE8a4Jt0hChmYju7bs414uWHOVXsjaJsgAWkAA75o3YmwAHcDJBAhhM9lKDJQ096KX2N7BPmW422;
   private static int protectionSeed = -1584508585;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public TrailsModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.RENDER);
      TrailsModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$KZNQ2mrvCkyDrZki7ctzPmE8a4Jt0hChmYju7bs414uWHOVXsjaJsgAWkAA75o3YmwAHcDJBAhhM9lKDJQ096KX2N7BPmW422 = new MioType0557();
      int var4 = 11325847;
      boolean var3 = false;
      TrailsModule var2 = this;
      var2.setDrawn(var3, var4);
   }

   @Override
   public void onToggle() {
      HashMap var1 = this.m$$vEroAt90NjSyMizPnlXBvr4HRj8YrNssFvEEd4BRU6PkMV3puwJ2wqG6Zk8Mp91dWYXSaEjVDi8Ie2UQxCnd5FmuKEDGnuDRF;
      var1.clear();
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1208.MioType1212 var1) {
      TrailsModule var5 = this;
      if (!var5.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         MioType0042 var6 = this.m$$UrDLIsqhxUaeUMk1R1VmSWu9FI3XL0JVyiuX3UIbdX1jwavzReg3z0KcBDYYa7zFzIjq1qgJgfrVMCMXAeGtRCdfcBRTQQYKB;
         Boolean var7 = (Boolean)var6.getValue();
         if (var7) {
            MinecraftClient var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            Framebuffer var2 = var8.getFramebuffer();
            MioType0042 var9 = this.m$$bKkYWpT90TVAywi0O2FNgm3uzXsDvUAOS2ZzwRTUjMyhVKVfCGwUzyqKdl4rwJEdW7M0Ca6zXpnNIuG1x2eC7mNKJmu7tUmPh;
            MioType0910.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               MioType1010.m$$lzFaxvXx2rYXdHAnPsNH6M9mhmaXub4fwkyTXO4zKxB0mHqW5rBIltAK3VGfn4y9JxeJfKElYejDqoJaEhuV782nBmKEej85r, (Color)var9.getValue()
            );
            MioType0910.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
               MioType1010.m$$lzFaxvXx2rYXdHAnPsNH6M9mhmaXub4fwkyTXO4zKxB0mHqW5rBIltAK3VGfn4y9JxeJfKElYejDqoJaEhuV782nBmKEej85r
            );
            MioType0590.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
               MioType1010.m$$lzFaxvXx2rYXdHAnPsNH6M9mhmaXub4fwkyTXO4zKxB0mHqW5rBIltAK3VGfn4y9JxeJfKElYejDqoJaEhuV782nBmKEej85r
            );
            HashMap var10 = this.m$$vEroAt90NjSyMizPnlXBvr4HRj8YrNssFvEEd4BRU6PkMV3puwJ2wqG6Zk8Mp91dWYXSaEjVDi8Ie2UQxCnd5FmuKEDGnuDRF;
            Set var11 = var10.entrySet();
            Iterator var3 = var11.iterator();

            while (true) {
               Iterator var12 = var3;
               if (!var12.hasNext()) {
                  MioType0590.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var2);
                  MioType0910.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
                     MioType1010.m$$lzFaxvXx2rYXdHAnPsNH6M9mhmaXub4fwkyTXO4zKxB0mHqW5rBIltAK3VGfn4y9JxeJfKElYejDqoJaEhuV782nBmKEej85r
                  );
                  MioType0042 var22 = this.m$$mYfD4kGKJbjyO4IegQJijUG5XDz8DEpShpafXm3IdMuyR3UnqMxR8GMovtOtQHFdIzlfqV6j1UzFcrdBY4cn9FT5LzhKvY4Fs;
                  Boolean var23 = (Boolean)var22.getValue();
                  if (!var23) {
                     return;
                  }

                  int var24 = 1086324736;
                  MioType0042 var25 = this.m$$PFso3wl53VOBGlMMX8lggMpfuKo72Ylq1wIJsOXxF2BpHBhpBbkhYUjmhs5StJGufoShWpIGigf8KRQQONlwfDC7zkm6dEP2S;
                  Float var26 = (Float)var25.getValue();
                  float var10000 = 6.0F + var26;
                  int var27 = 1069547520;
                  int var28 = 1065353216;
                  int var29 = 1073741824;
                  MioType1010.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var10000, 1.5F, 1.0F, 2.0F);
                  MioType1010.m$$kfRAF9Ou0CAfZton5JWmLOyhJeKUK5IDJ2mvYR4SJsbk9b27WyVNTIYiXU0T9KOy75lz8KaF0cRqVuv3ZHyawIM3e5g28AP06(recoveredText$2());
                  return;
               }

               Iterator var13 = var3;
               Entry var4 = (Entry)var13.next();
               MioType1208.MioType1212 var14 = var1;
               MatrixStack var10001 = var14.m$$mSNJfiCIP9q81dSdcATEKlN3IxkZCvF4CxVVfNqrzYJOkBAa63FDqgRBMHOTcGkhf3reJzW5s08tWLhEENsRVLbszm2RiV0v7();
               Entry var15 = var4;
               List var10002 = (List)var15.getValue();
               MioType0042 var16 = this.m$$PFso3wl53VOBGlMMX8lggMpfuKo72Ylq1wIJsOXxF2BpHBhpBbkhYUjmhs5StJGufoShWpIGigf8KRQQONlwfDC7zkm6dEP2S;
               Float var17 = (Float)var16.getValue();
               float var21 = var17;
               List var20 = var10002;
               MatrixStack var19 = var10001;
               TrailsModule var18 = this;
               var18.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19, var20, var21);
            }
         }
      }
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -100)
   private void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(MioType1208.MioType1210 var1) {
      TrailsModule var6 = this;
      if (!var6.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((LivingEntity)var7).isDead()) {
            HashMap var8 = this.m$$vEroAt90NjSyMizPnlXBvr4HRj8YrNssFvEEd4BRU6PkMV3puwJ2wqG6Zk8Mp91dWYXSaEjVDi8Ie2UQxCnd5FmuKEDGnuDRF;
            var8.clear();
         } else {
            MioType0042 var9 = this.m$$eswJpoEy1wJFv61Tt00dQ04ZGuRIqqFAvzOwx6rpU30iqeoXGJXs2rnO55mslZHtsIZs9Sg1fg3KdUFQLMmblDr8H6taNEhub;
            Float var10 = (Float)var9.getValue();
            if (var10 != 0.0F) {
               MioType0557 var10000 = this.m$$KZNQ2mrvCkyDrZki7ctzPmE8a4Jt0hChmYju7bs414uWHOVXsjaJsgAWkAA75o3YmwAHcDJBAhhM9lKDJQ096KX2N7BPmW422;
               MioType0042 var11 = this.m$$eswJpoEy1wJFv61Tt00dQ04ZGuRIqqFAvzOwx6rpU30iqeoXGJXs2rnO55mslZHtsIZs9Sg1fg3KdUFQLMmblDr8H6taNEhub;
               Float var12 = (Float)var11.getValue();
               double var10001 = var12.floatValue();
               TimeUnit var16 = TimeUnit.SECONDS;
               double var14 = var10001;
               MioType0557 var13 = var10000;
               if (!var13.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14, var16)) {
                  return;
               }
            }

            int var18 = -1036018400;
            MioType0557 var17 = this.m$$KZNQ2mrvCkyDrZki7ctzPmE8a4Jt0hChmYju7bs414uWHOVXsjaJsgAWkAA75o3YmwAHcDJBAhhM9lKDJQ096KX2N7BPmW422;
            var17.reset(var18);
            if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age % 4 == 0) {
               int var2 = 0;
               HashMap var19 = this.m$$vEroAt90NjSyMizPnlXBvr4HRj8YrNssFvEEd4BRU6PkMV3puwJ2wqG6Zk8Mp91dWYXSaEjVDi8Ie2UQxCnd5FmuKEDGnuDRF;
               Set var20 = var19.keySet();
               Iterator var3 = var20.iterator();

               while (true) {
                  Iterator var21 = var3;
                  if (!var21.hasNext()) {
                     break;
                  }

                  Iterator var22 = var3;
                  Integer var4 = (Integer)var22.next();
                  Integer var24 = var4;
                  HashMap var23 = this.m$$vEroAt90NjSyMizPnlXBvr4HRj8YrNssFvEEd4BRU6PkMV3puwJ2wqG6Zk8Mp91dWYXSaEjVDi8Ie2UQxCnd5FmuKEDGnuDRF;
                  List var5 = (List)var23.get(var24);
                  Predicate<TrailsModule.MioType0544> lambdaLocal26 = var1x -> {
                     MioType0042 var2x = this.m$$ef91YRTjJ9ieUGsdkRHH1g5k1sdNjixRSXNuYQyQNiSgkRxeHFTOGeWI4O1kxNWo1HZt35ffDw5fQt7B1RSmv8fCtHquoL8s0;
                     Boolean var3x = (Boolean)var2x.getValue();
                     if (var3x) {
                        long var10000x = System.currentTimeMillis()
                           - var1x.m$$lYsN2HPZCRhURRbEznkJb5teR2fH6QeW2gTwG8aGDcD57YiJf2Rpd8gtuoMAcbmKdzIOqWHIXFEp2tHfdJwpSb8RhGvrfF4k5;
                        int var5x = 499237056;
                        TrailsModule var4x = this;
                        long var10001x = var4x.m$$t7RzyM6W9q9UcL3UVXJPm7CPQk2yU58IvvJ61jjf54dTxugFWY4vUdyj42RseamFMrlHoTU5jUro5k1uI4eGNq7eWojBIBKvo(var5x);
                        int var7x = -4131598;
                        TrailsModule var6x = this;
                        if (var10000x
                           > var10001x + var6x.m$$7YDuDXamKv3gsyJPtgos141hKyAcQ2MnyPlUeYgsW88xi82uXI2srHBJySTNRfjYitgZkCzx6yRl9W9W3nUdq9l2XrFq9N3M8(var7x)) {
                           return true;
                        }
                     }

                     return false;
                  };
                  List var25 = var5;
                  var25.removeIf(lambdaLocal26);
                  List var27 = var5;
                  if (var27.isEmpty()) {
                     Integer var28 = var4;
                     var2 = var28;
                     break;
                  }
               }

               if (var2 != 0) {
                  HashMap var52 = this.m$$vEroAt90NjSyMizPnlXBvr4HRj8YrNssFvEEd4BRU6PkMV3puwJ2wqG6Zk8Mp91dWYXSaEjVDi8Ie2UQxCnd5FmuKEDGnuDRF;
                  int var29 = var2;
                  Integer var31 = var29;
                  HashMap var30 = var52;
                  var30.remove(var31);
               }
            }

            ClientWorld var32 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            Iterable var33 = var32.getEntities();
            Iterator var48 = var33.iterator();

            while (true) {
               Iterator var34 = var48;
               if (!var34.hasNext()) {
                  return;
               }

               Iterator var35 = var48;
               Entity var49 = (Entity)var35.next();
               int var38 = -745178792;
               Entity var37 = var49;
               TrailsModule var36 = this;
               if (var36.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var37, var38)) {
                  float var40 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
                  Entity var39 = var49;
                  TrailsModule.MioType0544 var50 = new TrailsModule.MioType0544(var39.getLerpedPos(var40));
                  HashMap var53 = this.m$$vEroAt90NjSyMizPnlXBvr4HRj8YrNssFvEEd4BRU6PkMV3puwJ2wqG6Zk8Mp91dWYXSaEjVDi8Ie2UQxCnd5FmuKEDGnuDRF;
                  Entity var41 = var49;
                  int var42 = var41.getId();
                  Integer var54 = var42;
                  Function<Integer, List> lambdaLocal45 = var0 -> new ArrayList();
                  Integer var44 = var54;
                  HashMap var43 = var53;
                  List var51 = ((java.util.List) (java.lang.Object) (var43.computeIfAbsent(var44, lambdaLocal45)));
                  TrailsModule.MioType0544 var47 = var50;
                  List var46 = var51;
                  var46.add(var47);
               }
            }
         }
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MatrixStack var1, List var2, float var3) {
      List var8 = var2;
      if (var8.size() >= 2) {
         MioType0042 var9 = this.m$$PFso3wl53VOBGlMMX8lggMpfuKo72Ylq1wIJsOXxF2BpHBhpBbkhYUjmhs5StJGufoShWpIGigf8KRQQONlwfDC7zkm6dEP2S;
         Float var10 = (Float)var9.getValue();
         MioType0192.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var1, var10);
         MioType0042 var11 = this.m$$bKkYWpT90TVAywi0O2FNgm3uzXsDvUAOS2ZzwRTUjMyhVKVfCGwUzyqKdl4rwJEdW7M0Ca6zXpnNIuG1x2eC7mNKJmu7tUmPh;
         Color var12 = (Color)var11.getValue();
         int var10000 = var12.getRed();
         MioType0042 var13 = this.m$$bKkYWpT90TVAywi0O2FNgm3uzXsDvUAOS2ZzwRTUjMyhVKVfCGwUzyqKdl4rwJEdW7M0Ca6zXpnNIuG1x2eC7mNKJmu7tUmPh;
         Color var14 = (Color)var13.getValue();
         int var10001 = var14.getGreen();
         MioType0042 var15 = this.m$$bKkYWpT90TVAywi0O2FNgm3uzXsDvUAOS2ZzwRTUjMyhVKVfCGwUzyqKdl4rwJEdW7M0Ca6zXpnNIuG1x2eC7mNKJmu7tUmPh;
         Color var16 = (Color)var15.getValue();
         int var10002 = var16.getBlue();
         Object var20 = null;
         int var19 = var10002;
         int var18 = var10001;
         int var17 = var10000;
         float[] var4 = Color.RGBtoHSB(var17, var18, var19, (float[])var20);
         int var5 = 1;

         while (true) {
            List var21 = var2;
            if (var5 >= var21.size()) {
               MioType0192.m$$pxFxgnAYmefN38FGDiI7JyXOXFHcmZyMTAhrQ62IifAyWMFVnt7xlZUyhpeRLtfplwrFsyfFWv1okdrrXWbFH2jss2GBhM1wN();
               return;
            }

            int var23 = var5 - 1;
            List var22 = var2;
            TrailsModule.MioType0544 var6 = (TrailsModule.MioType0544)var22.get(var23);
            int var25 = var5;
            List var24 = var2;
            TrailsModule.MioType0544 var7 = (TrailsModule.MioType0544)var24.get(var25);
            TrailsModule.MioType0544 var26 = var6;
            double var44 = var26.m$$OyP7RIOzzimPfyvT2o1WVZM6cRtlxGd1JRcQdNabLrmF0vL2XIuWUuXrAupdMlB9A51OINsEY2UQRB5lF5IfQ6Vj77X5v4JLp();
            TrailsModule.MioType0544 var27 = var6;
            double var46 = var27.m$$AdkcqmeWdo90gtl099nmdYwnlntmuV4XmbZnsRrZdArHTCWCiY7WtDFssW5uznkdP9exLWzImC3ckapbGd4T70eUIehBSFVGG();
            TrailsModule.MioType0544 var28 = var6;
            double var48 = var28.m$$MVyHmXtJXsuJvdlhOHWGTHhC2cn1THbCCKvREHx2ZpxxteVaHmiBhsxb0LZ7C0O45OkCJPBCN0HriwLtRaHxnmnUXGqYzLUPx();
            int var30 = var5 - 1;
            List var29 = var2;
            TrailsModule.MioType0544 var33 = (TrailsModule.MioType0544)var29.get(var30);
            float[] var32 = var4;
            TrailsModule var31 = this;
            Color var34 = var31.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var32, var33);
            MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var44, var46, var48, var34.hashCode(), true, false
            );
            TrailsModule.MioType0544 var35 = var7;
            double var45 = var35.m$$OyP7RIOzzimPfyvT2o1WVZM6cRtlxGd1JRcQdNabLrmF0vL2XIuWUuXrAupdMlB9A51OINsEY2UQRB5lF5IfQ6Vj77X5v4JLp();
            TrailsModule.MioType0544 var36 = var7;
            double var47 = var36.m$$AdkcqmeWdo90gtl099nmdYwnlntmuV4XmbZnsRrZdArHTCWCiY7WtDFssW5uznkdP9exLWzImC3ckapbGd4T70eUIehBSFVGG();
            TrailsModule.MioType0544 var37 = var7;
            double var49 = var37.m$$MVyHmXtJXsuJvdlhOHWGTHhC2cn1THbCCKvREHx2ZpxxteVaHmiBhsxb0LZ7C0O45OkCJPBCN0HriwLtRaHxnmnUXGqYzLUPx();
            int var39 = var5;
            List var38 = var2;
            TrailsModule.MioType0544 var42 = (TrailsModule.MioType0544)var38.get(var39);
            float[] var41 = var4;
            TrailsModule var40 = this;
            Color var43 = var40.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var41, var42);
            MioType0192.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var45, var47, var49, var43.hashCode(), true, false
            );
            var5++;
         }
      }
   }

   private Color m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      float[] var1, TrailsModule.MioType0544 var2
   ) {
      short var10000 = 26407;
      TrailsModule.MioType0544 var7 = var2;
      double var10001 = var7.m$$nLAoeU4ZuMEgTgkwaz4N6XfmwzSNttHKZsoUrhTzqCDZrT7kGSPgWoZyzcoP3LiXA2BJPOKdJnjUu5d5bDES7nj2TauraQL6U();
      MioType0042 var8 = this.m$$MvbHvZsq4rRLdEcBAyKCsNCRXVLJH9RZRC2YJ2WJ6a41SYzQNDBbCI5CCBCoqpXFNTa8HgoQmgI2NmnZ6tXn6pqY0OOkBx8LO;
      Double var9 = (Double)var8.getValue();
      double var10002 = var9;
      long var10 = 4626322717216342016L;
      double var12 = var10001 / (var10002 * 20.0);
      float var3 = (float)(
         Math.ceil(var12)
            % MioType1135.m$$s1vcVJMNwXihwj9h9sNwajjIoQUecpT1ljVYxmvoJ2OK4v7VYEJfvwfBTkiGeMHF8nHjNwCt5yi3qr2IUfq5WPWna4A7bnEBu
            / MioType1135.m$$s1vcVJMNwXihwj9h9sNwajjIoQUecpT1ljVYxmvoJ2OK4v7VYEJfvwfBTkiGeMHF8nHjNwCt5yi3qr2IUfq5WPWna4A7bnEBu
      );
      int var14 = 1065353216;
      long var42 = System.currentTimeMillis();
      TrailsModule.MioType0544 var15 = var2;
      long var43 = var42 - var15.m$$nLAoeU4ZuMEgTgkwaz4N6XfmwzSNttHKZsoUrhTzqCDZrT7kGSPgWoZyzcoP3LiXA2BJPOKdJnjUu5d5bDES7nj2TauraQL6U();
      int var17 = 499237056;
      TrailsModule var16 = this;
      float var44 = (float)(var43 - var16.m$$t7RzyM6W9q9UcL3UVXJPm7CPQk2yU58IvvJ61jjf54dTxugFWY4vUdyj42RseamFMrlHoTU5jUro5k1uI4eGNq7eWojBIBKvo(var17));
      int var19 = -4131598;
      TrailsModule var18 = this;
      float var4 = 1.0F - var44 / (float)var18.m$$7YDuDXamKv3gsyJPtgos141hKyAcQ2MnyPlUeYgsW88xi82uXI2srHBJySTNRfjYitgZkCzx6yRl9W9W3nUdq9l2XrFq9N3M8(var19);
      float var20 = var4;
      float var36 = MioType1663.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var20);
      MioType0042 var21 = this.m$$bKkYWpT90TVAywi0O2FNgm3uzXsDvUAOS2ZzwRTUjMyhVKVfCGwUzyqKdl4rwJEdW7M0Ca6zXpnNIuG1x2eC7mNKJmu7tUmPh;
      Color var22 = (Color)var21.getValue();
      float var37 = var36 * var22.getAlpha();
      int var23 = 1132396544;
      float var5 = var37 / 255.0F;
      MioType1595 var38 = (MioType1595)this.m$$bKkYWpT90TVAywi0O2FNgm3uzXsDvUAOS2ZzwRTUjMyhVKVfCGwUzyqKdl4rwJEdW7M0Ca6zXpnNIuG1x2eC7mNKJmu7tUmPh;
      int var25 = -1526660875;
      MioType1595 var24 = var38;
      Color var39;
      if (var24.m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(var25)) {
         float var45 = var1[1];
         float var28 = var1[2];
         float var27 = var45;
         float var26 = var3;
         var39 = Color.getHSBColor(var26, var27, var28);
      } else {
         MioType0042 var29 = this.m$$bKkYWpT90TVAywi0O2FNgm3uzXsDvUAOS2ZzwRTUjMyhVKVfCGwUzyqKdl4rwJEdW7M0Ca6zXpnNIuG1x2eC7mNKJmu7tUmPh;
         var39 = (Color)var29.getValue();
      }

      Color var6 = var39;
      MioType0042 var30 = this.m$$ef91YRTjJ9ieUGsdkRHH1g5k1sdNjixRSXNuYQyQNiSgkRxeHFTOGeWI4O1kxNWo1HZt35ffDw5fQt7B1RSmv8fCtHquoL8s0;
      Boolean var31 = (Boolean)var30.getValue();
      if (var31) {
         long var40 = System.currentTimeMillis();
         TrailsModule.MioType0544 var32 = var2;
         long var41 = var40 - var32.m$$nLAoeU4ZuMEgTgkwaz4N6XfmwzSNttHKZsoUrhTzqCDZrT7kGSPgWoZyzcoP3LiXA2BJPOKdJnjUu5d5bDES7nj2TauraQL6U();
         int var34 = 499237056;
         TrailsModule var33 = this;
         if (var41 >= var33.m$$t7RzyM6W9q9UcL3UVXJPm7CPQk2yU58IvvJ61jjf54dTxugFWY4vUdyj42RseamFMrlHoTU5jUro5k1uI4eGNq7eWojBIBKvo(var34)) {
            return MioType1030.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var6, var5);
         }
      }

      int var35 = 1065353216;
      var5 = 1.0F;
      return MioType1030.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var6, var5);
   }

   private boolean m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(Entity var1, int var2) {
      if (var1 == m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
         MioType0042 var3 = this.m$$xp1mxMnbQwaOMaqhnLEg0KWNuBGlBqYpyrDWl7qmnvYlYXMBIZZuPvgwVa4txt0wQ1RYTYdtVNeYJCjkDniXzkzrqEw6Tk3VS;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4) {
            return true;
         }
      }

      if (var1 instanceof PlayerEntity) {
         MioType0042 var5 = this.m$$aqaNzw4eXLQ3RUvgZKYfILhq3lnS4DvUU8iItJdmBoc3CMAJJPUYPUKYMqXyM5guSYvFlzhWnImKWtEF90bQH6MS1wu9Bt6A2;
         Boolean var6 = (Boolean)var5.getValue();
         if (var6 && var1 != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
            return true;
         }
      }

      if (var1 instanceof EnderPearlEntity) {
         MioType0042 var7 = this.m$$MQFKt0W8Mc1pfXYcZMFnpem7ScZIq7KsQ4fStE4LnbNuB4p3u4M8xPoE2yq70XGTsSMYiR2GSBoMCMa7xPXUZ5KcTJat78olW;
         Boolean var8 = (Boolean)var7.getValue();
         if (var8) {
            return true;
         }
      }

      if (var1 instanceof ExperienceBottleEntity) {
         MioType0042 var9 = this.m$$zDtERRdFVfprfX3cBvhth1QYgKpfVaZpIQAnJajLkMIAPnvsXZflQvhRfQisVue0RTwGFEVHHIKISvrBJs5CmZFW9qd1Aox4K;
         Boolean var10 = (Boolean)var9.getValue();
         if (var10) {
            return true;
         }
      }

      if (var1 instanceof ArrowEntity) {
         MioType0042 var11 = this.m$$KKqahQ1Qvr7NNmIoMqNvPSEBMppfkqmLqOWWtI9HEfRUQEHwCEIgCE7vpS1BsF1Qb5dqJebcs3PZfWsNZbKc018Z0CUlnV4Ey;
         Boolean var12 = (Boolean)var11.getValue();
         if (var12) {
            return true;
         }
      }

      return false;
   }

   private long m$$t7RzyM6W9q9UcL3UVXJPm7CPQk2yU58IvvJ61jjf54dTxugFWY4vUdyj42RseamFMrlHoTU5jUro5k1uI4eGNq7eWojBIBKvo(int var1) {
      MioType0042 var2 = this.m$$mWBEBy9koAlSpKwlCNPFYTBgl9i2aAnDPtIxXB2HDu785ZTxyMqqWpl3xOJcrvhWBbyhzIB7v2VtS4osDGcpsnbf7UPKk6XeR;
      Float var3 = (Float)var2.getValue();
      float var10000 = var3;
      int var4 = (
            (((-1896534642 ^ protectionSeed + var1) >>> 7 | (-1896534642 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((-1896534642 ^ protectionSeed + var1) >>> 7 | (-1896534642 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      return (long)(var10000 * Float.intBitsToFloat(var4));
   }

   private long m$$7YDuDXamKv3gsyJPtgos141hKyAcQ2MnyPlUeYgsW88xi82uXI2srHBJySTNRfjYitgZkCzx6yRl9W9W3nUdq9l2XrFq9N3M8(int var1) {
      MioType0042 var2 = this.m$$SYbFyH1JArCkyyX2nCAg0fi4c8BEHlcWqy6EYnpYkKrJahDqGgBxzhxuoVu4faRQ4bMhF1px4AbN5aD7TpuZ0xzdrMcsN77qg;
      Float var3 = (Float)var2.getValue();
      float var10000 = var3;
      int var4 = (
            (((-1871683423 ^ protectionSeed + var1) >>> 7 | (-1871683423 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((-1871683423 ^ protectionSeed + var1) >>> 7 | (-1871683423 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      return (long)(var10000 * Float.intBitsToFloat(var4));
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00da\u00c6\u00f6\u0093\u00e0\u00cbu/5\u00b0\u0087!1[g-L\u00ae\u00a9V\u00be\u008b\u00aa\u00cc\b\n\"%\u0082\u00ee\u00ed\u00173\u00cf\u00f9\u00ce\u00d8",
         "\u0012\u0002\u0003\u00ce\u008f\u0004\\U8\u008c",
         "\u00ddo\u0004\u00b8\u00a1 "
      };
      e = var0;
      String[] var1 = new String[3];
      f = var1;
      long[] var2 = new long[]{
         -2554399370429450461L,
         8086086191307343784L,
         -6298462328700009490L,
         2169723896138264475L,
         5842344896794612960L,
         -694287512947136183L,
         -4809470779120564403L,
         8216645335699206596L,
         6252179452261176495L,
         6419216996338630793L,
         6119505369794183632L,
         957339310437045408L,
         1696640227429161146L,
         8461882738037793999L,
         8950724757826673319L,
         4251730713462251109L,
         7406130589704465144L,
         -1560838769477277469L,
         6270283871522036992L,
         8120344713446534527L,
         -6069973378652769846L,
         -5817158177245325832L,
         3035219044736431464L,
         4961506312968383608L,
         -6282320772479719190L,
         743286736188598944L,
         -2340014726363762731L,
         7015416579371923533L,
         -1399220454112925429L,
         -1846242793316869327L,
         3474586992986983018L,
         -668985478846690093L,
         -449768717681452852L,
         1851683499824646904L,
         -7300192315913555388L,
         7418429671028333464L,
         5094035492130757561L,
         279256571515867992L,
         3796460541724237709L,
         2434613634453180906L,
         8333738908189220016L,
         8209460784910486111L,
         1163487278537182259L,
         2149745795330362483L,
         3707383190756282385L,
         8992968133104259626L,
         -1147183701784006490L,
         8761794626905294717L,
         -5761350351579259058L,
         -9113865548397580525L,
         6264310484498875115L,
         -2018767066102820591L,
         -6348445297252916102L
      };
      g = var2;
      Integer[] var3 = new Integer[53];
      h = var3;
      long[] var4 = new long[]{
         2181582345309849553L,
         1295901724806135233L,
         4267754801795297293L,
         -4408153384645498974L,
         -2990691262031612176L,
         650302182985259778L,
         5837451990049140767L,
         3195003152822196197L,
         7598901041035932776L,
         697137784038784009L,
         2361494227070269070L,
         4497820374556130072L
      };
      i = var4;
      Long[] var5 = new Long[12];
      j = var5;
      Object[] var6 = new Object[]{
         "EU\u0016o%>NZ\u0007 X+\\@\u0005c",
         long.class,
         "DU\u0002y&GJ\\Eq!\\\u0007]\b0\u0005lf~\u001fn\u000b}k\u007feP#Km\u0003[b~\u001c\u001ede-5L~v\u0015Z5}\u001abeB(\u0019j|e~\u000bDg\u0003jY\tG\u001fx^#>KK~tM @|cIc\u0007]ORf'$o\u001a`\u001c~\u001d\u007fkt^@,{o\b\u0019$8oa\u0002`D=",
         int.class,
         "u;\u0004%e8~4\u0015j\t;p6\u0017%%",
         boolean.class,
         "w\u001c=u_\u000by\u0015z}X\u00104\u00147<\u00063T#gB\u0005\u0005_\u0013*o\u0005](K{sz\u001ep\tGV`\u000b)<[_~\u0014h\u001e`VE\rc4_{_)@\txml\n\"\u0011#k\u0002\f^\u0015!IW1n-U,w\u000fU\u001awhpV@*K]n4S!*^\u007f/UA%\u007fG\u001cw\u0016tQR",
         "\u000e<`w\u0019o\u00053q8xa\u000e8ub",
         "\u0015c\u0011<\u001d\u001b\u001bjV4\u001a\u0000Vk\u001bu5$K7}\u0017\u001c\u0016*>q\u0014D\u0017\u0016QF9\u001aG\r?K\u001d#\u00174j]\u0003\u0010\u0018Mntg\u000e:\u0016j[)@ ;i]#AB3iG5\u001a\u001f0Kq\u0003\u001a\u0001@3N6>A\u001bM\b\u0001AD\tU\b\u001b7\u0004@GP\u0010&\u0007 rR\u0012\u0011@Oj\u0007\u0007,",
         void.class,
         "\u0016hSlNr\u0018a\u0014dIiU`Y%b^\fH\u0018ml+4`82KZ\u0014i,gi%MJ\u0019j^L\t:\nu\u0012s\u0019~\u0015WnX5k\u001bFeR9:\bkeR#I\u001akFN\bl)FfJ>z\u00149jT*o\u0016@m*Ij\u0015W\u0011D\u000f]7m@{OXJLkx/48Lf",
         "a0\n\u0003ff\u007f8\u0010L\u0000rx91\u00038",
         "k|n*0h`s\u007feXhn|l",
         float.class,
         "Jr\n\u0002g!Jr\u001d^k.P9\u001d@k;WHM\u001d:",
         "1?Yc\u0017I1?N?\u001bF+tN!\u001bS,\u0005\u001fzL",
         "'YT4U\u00169QN{2\u0017(JC!\u0014\u0011",
         "<\u0016KX\"T\"\u001eQ\u0017_D\"",
         "\u0017\u0013asU\u0015\u0019\u001a&{R\u000eT\u001bk:T8#C\u0017RZ\u0002\u0002\u0017\u0019}t\u0014\u0003\u0015%/z/\u00135(lW,)F\u001a&KL \u0010\u0015UXO\u0000\u0000*rU.\u001e\u0018>i^6\u000e/,d_N4\u001e\b*\n<=9vVM\u0003/\u0012\u0001UE\u0012\u0000\u0012\bnP,J!wqX\t+%\u0006K~K*3y}U",
         "ur\r_\u000ezur\u001a\u0003\u0002uo9\u001a\u001d\u0002`hHMD[$",
         "\\^\u00155R!RWR=U:\u001fV\u001f|T\n\u0007u\t.k'~\tk?p\u001bKVX\u0017H\u0018UYah~vS}nkj\u001a\tk|9P#KRs\u0001\u007f\u0005\u007fJtm\u007f\u0005\u007fA\f<_y\u0000\ty\r\u0003*}\u007fT9A\u0019wrWaK\u007fKNQ<i\u0001}Ay\u000eO&|\\\u000e\u0002\u007f\u001a\bHh-m",
         "\u001f\u0004\f+Z-\u0001\f\u0016d99\u0005A?$\u0000*\f",
         ")H%W6V7@?\u0018TJ0]",
         "\rw\u000f\u0015p.\u0006x\u001eZ\u0017,\u0013s\u001e\u0011,",
         "a\u0017%OAH\u007f\u001f?\u0000\tHe\u0015'G\u0000S%&!K\u000bTh\u0017'K",
         "6MU\r{\t6MBQw\u0006,\u0006BOw\u0013+w\u0010\u0011/W",
         "s&]\u001d} s&JAq/imJ_q:n\u001c\u001b\u0007#",
         "\u0002\n6K%-\u0002\n!\u0017)\"\u0018A!\t)7\u001f0tVp",
         "3E~x%D8Jo7B\\<Vi{gM",
         "\u0000ry3U\n\u000e{>;R\u0011Czszv= P\u0005\u001ah(\f^3\t\b\u0012\u001bC\"\u0004f\u0016YF2\t\u000449p\u001d)w\u0010\u000fg od\u0013\u000ed \u0007\u000e&\u0005%\u0011\u0018J$\u000bo\u0010\u001fO\u0003,`ah~'4^#,\u000f]\u0019]\u000e7],&B\u0002\u001a~*)N\u00160i\u000f's \u000b\n&)%e.r",
         double.class,
         "3[#\u0013\u001e\u0006-S9\\S\u001c7Y \u0000B\u00167N{&Y\u001e<o;\u001bD",
         "7\\\u0010\u00157U)T\nZ\u007fU3^\u0012\u001dvNs{\u0013\u001azT4R\b",
         "[G\u001fHl\u0002[G\b\u0014`\rA\f\b\n`\u0018F}\\R7",
         "2\u001fm\u001839/\n5:r47\f",
         "z\u0011&gQ)t\u0018aoV29\u0019,.Ow_1fen!q-\\H\t/o\u001dRis\u0016y#1MPtP\u001dAB\u0000'G<C2T\u0010P\u0017A}T*m\u0019^Cw+eLy8[\u007fE\fdP^\u0015o\u0015kD\u000b. MYhh.P%i\\B0^,pCZ\u0016\\>dp{\u0004a<:r_",
         "6\u0005AR\\\u00198\f\u0006Z[\u0002u\rK\u001b@2\u0014:#hm\u0001('Y\b\u0007\u001d9W\u001cj|\u001do1\u0007\rD\f\u0013!>\tW\u001e\u0019\u000b\u0018VG#\u0012\u0001\tnb$\b7\u001f\fz:0!>S|O\u00119*\\z\u0011\u00107?Wr9\u0017\u0018XWc\u0015\u000f!\u001b[sO\u0003R5nD\u0000\u0010#\r\\sO.U5fc",
         "ef=Et\u0005ni,\n\u001e\u0006ze'A",
         "\u0015\u007f\u001f2\u007fA\u001ep\u000e}\u001cL\u000bv",
         "w5\"|@5y<etG.4=(5c\u001eU\u001e?km\u000fX\u001fEUE9^c{g\u0018n-\u0004E(S>M\u00165_S\u000f)\u0002EGNkY\u001cE{m6TcJ\\o5,\u0018~&X9x\u001eTHF2O\u0003ifa/|2F\"B\u001d)\u0000<{{\rX\u0014~EJ\t\\h9!^\u001dRb@A[~wt(Ea\u0003y\n9\u007f}4s8gpA3o\u0016U@D\u001eh\u0004j%L/(\u0014O@]\u001et ma^\u001bY7A`\u001a3n%V!\\km3V(~7W\u0013U[\u0019\tngyx~8\u007f\u001f_hx\u0002K\u0002a_J1@#A~x.I6zb\u001emT\u0012e\\",
         "f\u0016",
         "X\u0004",
         "\u0016y",
         " D\u0012:,\t7\u001a^?\u001d\u000e)\b0-y\u0012\"tT('\u0010~\t\u0015x|\u0015O",
         "\u0010c<$ILOm>[BJU)8=UkN68\u001eHSK2.[\u0010\u0006\u00123%fDKIiU",
         "\u001b\u000fJfoH\t\u001b\u001bo\u0017N\u001c\u0014Z\u0014*\u0012\u0010\b\u0016,sR\u001f\u001f&",
         "EN\u0003\u0001&9D\u0002\u0010M\u0016mGRb\u0002,eG\u000eZ[ljP>YDsuR\u0005\u001bMr8+",
         "gK\u000b11;o\u0016\u001awQ51W3(-/\u000bL7-6=++C%k+fV\u0002u0.W\u001a\u0015\"12)Y\u0003. T",
         "iD/M \u0004cPe\u0014\u001c\u001edU~\u0012p,4\u0017$E\u001cAe\u0013aDa\u00005Hdu",
         "I7jQW\u001a\u0004*$\u00064-2-I<U\u0014\u00196%7\tF\b\u0015G)\u000b&/2|\u0016QGK\u0015\u007f\u001fEG/\u0015\"\r}$\u0007\u000bHPK&?\u0018q\u0006I\u001b4krQz\u001282W\u0017x\u0005/:E1l\u0004)\u0005)'p\u001a6jz\u0017F\u0011J\u0016\u007f0d9\u0018lI6t\u0014<\u0012hTt\u000f\u0016\u0019Xm\rNK5hPY\u0003\u0010o\u0018WXE\tde\u0016\b\u001e\fU",
         "R\\\u0005g\u0013!Q\u0000\u001b1|)\u0006M\u0016\u0017\u001csx[\u001d)Fvp ,\u000f:5O-$*2!t\\\u0002kD\u0005Z/\f\u0019>ww\r\u00057C\u0014U\u001a\u0012\u001b%=W\n\u0000'\u0006\fs$\u0010\u0014A2o\u000b'\u0015-\u0015n!Eh\u0006\u000em=B\r$\u0015l.\u0018;C\u001dH(040pK\u000479G\u0013z\u000e\u0005VF \u0010\u001eM+\u0007pK\u001b|m\u0007)[\u0018G/\u000e(\u0016a",
         "\u0002=B!a&\ryJ-\u001b9\t9}+v;\u0002E\b=!)U8Imz,d",
         ">|So[;7q\u0004w2f!f^i_T/\u007fI`2n,u\u000f|\f4!+N\r",
         "e\tGr\\`dFZn<|{\u0015@`@z}xPbPo\u007f\u0018Bv\u0001f\u0007",
         "\\ftw_)P90o\"(Rz%h\"hS;7%_)\u0003`2\u0014\u001c+Z~&jS5\u0006:H",
         "BdZ\u000b\u0015r[|XXe~Vc^2\u0001\u007fU9K\f[r\u000bx:V\u000f{\u0000s\u0004\f\u0002%A\u0002",
         "\u0000;\u001c\u0003\u0005X\u000f\u007f\u0014\u000f\u007fG\u000b?,(5c\u0001'\u000b\t\u007f\u0019\n(\f\u0015\u0001Z\u001c$\u001dsND\r#\n\r\rR\u00012lB\u0013C\u0006%\u0012\u0001\u0005O\u0017C\n\u000b\u000fX\u001c3\u0005O\u0007Tf",
         "cK]\b1\u0002dY\u0010\u000e@^5\u0007\u000b6\t\\tvQ =~TD1\u001d#DpYQ4~kwN\u0012\u0000\u001b}eW-1\u0012@~v\u0017\u0012\u001cI``! :g&H\")\u0018TFL?\u00032P~sV6!kP\u0011'0\u0018|ZG/\u0014\"fd\u0016\u0001O*wTpR\u0014\"\u0001EB\u0010\b)b]\u00150ry\n$K\u001dO-G\u007f\u0011m",
         "[t\u001emhV^>M*\t\u000eP8\u00147e<\u0007uIh5k\u0006?\u0011!pPD6\u0010l\t",
         "{5oT=(tqgXG7p1U@:5\u001dws\u001e8i`6#E=X",
         "=vt\u0001k'z/q\t\u00000lo\u0012\u0003d\"l\u0013qPa31+(\u0010n$\u0001",
         "\u007f9vGGo1ctD%z$3 G%/9;6S[`'gr=",
         "!\u0012\u0007<g\nj\u001bL?_\u001f4[6^8\u0006hL\u000f`\u0016*|JFg6\u001d\"\u0007?I\u0018\u0016D\r\u0003<;@\\>\u0002{\u00137!9!?85vF8A\u001f8F\u0018\u0010a<\u0004@=?=\u0007\u001aq\fB5\u00134'F\u001cF\u00035v79H\r+D\n4E\u000f;A\b2_f\nF4\u0014=%5E\u0018\u0016\u0005?\u0017)OAz5\u0003c\u0016}?3@gF\u0000~c\u001bbwF~:\u000baL\u0004w;F\u0018",
         "Zy\u00124{_\u0018|\u00005FM\t8/4/I\u0002DX5#G\u001d\u007f\u001a<\"\nd~\u000ft9\u0007\u0019?_/<6Z=\u00061(H\u0015#ZuF",
         "JzH\u0003\u0013TB'YEsU\u001e}S\u0007-R\u001egW{BW\u0011z\\\u0005\u0001A\u001dk:",
         "\u001e|oJ\u007f\u001f\u0019n\"L\u000eCH0\u001an\u007ff\u0001L#r^]\u0019^!\\jF#\\\u0000\u007fRf\u0004We[h\u001f8\\5{Ee\u001aF\u0012p~\u001c6d/@rK:u\u001fUol\u0004g/Z6b6#\u0014\bI\u001aY[<{L~.W\u0019\bN\\\u0005c\u001bLTO$l9Uh{4S&a|b9D/0jL\n'.\u000e0ATf_",
         "\"Lly*^0X=pR^!\\Ff\"BH\u001c{n#Gs^ron>",
         "B54\fB\u000bCy'@rYA9U\b\u001e\fSt(INWVEh\b\u0013Z\u001c}1H\u001cM,",
         "\u001bN/c5\u007fVSa4V|_I\u0000\"\t\\Y\u0010\u0005\u0015\nCgE:\u00128FuQ3&\nVxp<\u0003$CMk\u0007\u0007\u0015B\u001dc8n:yiF$\u00014z\u001bKf\u001e\tE\u001ckb\u0015\u000by@\u00146\u00198J\u007f@a\u0007kanR#-o&jG\u0019\u00122U^Q\u0002-:pew\u0013\u0012,`_H/_k E@mg2`JW]a/\u007f[B#.1#\u001f,",
         "Dz\tKw[H%MS\nE\u000b1ih[Ku StlAG~\\Hk]iLlMFZ{s\tEw\u001akVlTFF_tMWCkHXL\u0013k\\ZO\rU3_LO\u0004woelLw\u0010Q\\\u0018`Tw`M`FDqZy}xsCir\\XRqv{IcN\u00175fm|p(nJI&D\u00164G\u0017g5M1\u0011\\,D\u0012tYG\u001d\u000eSoQ^&LZn\u001c'",
         "\rQB[}.\u0004\\\u0015C\u0014{\u0012PJsuc\u000ejBusb\u001fRH9-.HVU\u0004yc\u0013\f%]~qNG\u001b\u0007s/\u000f6",
         "\u0002i0\u001d\u0011\u0016I`{\u001e)\u0003\u0017 \u0016dx\ri1,xO\u0007[o#DH\u001bu]\u0013Ae\u001cgbvIT\\wG\u0013Xe\u0000Ce2[`-TI3\u001fH\u001aF^rY\u0010\u0019P^{{L#p]\b\u001cr\u001a\u0004q+{C\u000b|W;}y?ai\fOJ4@I-}U=Ur1\u001b\u0016 qm\u000f$E\n\u00006+YK\u0001\\~JJY\u0007\u0005<wK\u0015\u0014I\f{HB\u0006]r8^N\u0017;23AV\bE}-\u001d\u0012f",
         "S+\u0004U72T9ISFn\u0005g}C%`P.Yp*l\u0018s[S\"3\u0018zRJ*ZV-PI:nT\u0015\b\u007f#a{-Ou<YE\u0002No\u001a@v\u0000U~yTU\u0007zT=T\u00146FI%gqzY_\u0002T[\nQd}`J\"LE\tg\u0015\u0017\u000b\u0017+Vh&Te\u001dEw\u0004{/\"aGpE\u0011xl\u001914",
         "{6FX8zlh\n]\tb}bGKNr\u0014<V\u001cv-i}\u0006Gs\u001c{6FX8zlh\n]\t",
         "wY[zw.v\u0015H6GitL]:*Rw)U#;+u\u0019P9((\u0019\u0012A!6j\"PH {\u0013",
         "\u0011zJy&\u0017L}KtBJZ,<S\u0018M\u0018x\u001bE#C\bD\rG\u0007`\u0011E\u000bs,BHo=%sL\u001am\u0005E)VOpIj(F\r;\u001aj\u001dM5R\u001aD3kM[Mb\u000em\u0018n\u000f%\u0012m087Q\u0013\u00162G\u0018G\u0003hLL\u000eH>OOf\u0013x\u001fh\u0011kK\\\u000bC\u0010cJ\u001asC\u001d`\u0011d0U\u0011qw+.D\u0016f\th8H\u0007\u0000",
         "n\u0014p]}1%\u001d;^E${]v[\u001f3&44;t8f,a ~\u001c\t!H< ~\u001c)S\u0007\u007f0\nL:%;?\u0015O3\u0006'/jMf85<8?U5y?\n\u001d{\u0006y{\r\ng\r \u000f\u0012\u000bn$\"\u001d\nLh9?&j\u00123\u0019\u0004}:>L\u001dz,\b\u0016h.\u0004\u000b\u0014\u000fmd\u007f-m\u000e;\u0019>}6\u000b\n]t|7\u00017\t9'mq",
         "4g?\u0012\u001cv5+,^,0;e3,\u0016'`hoQWw;m^",
         "kx \n9\u0011aljS\u0005\u000bfiqUi90- \u000f=n:yzRc\u0010yovC\u0005\u000fj$aBf\u0010ml-2",
         "wLJaTC<E\u0001blVb\u0005\u000f\t N\u0002yY=/MuFK).k2FW#U\u000fwIs)%X\u0017\u0013u>\u001dk*t]\t\u0003H\u0011\u0019\u0000(\r\u0003tT`\u0019VH4iz\u001a\u001dh\u0012oj6\u000eb/U_\n\u000fx<Y\u000e)6W\u007fv\u0001\u0007WU\u0013EIi\b\t\u001eS~!]uul\u0000XV_tV\u0001%\u0017\u000f/S0a]\u000e.Y\r5\u0010Ut)",
         "\u0014*\b:`._#C9X;\u0001c.C\t5\u007fr\u0014_>?M,\u001bc9#c\u001e+f\u0014$q!Nn%da\u0004+\u007f\u00148U&\n|\u0011\u0015B\n\u000b89\"P\u001dJ~a!F\u001dC\\=\u001bf\u001e0;\u0003\"\u00122\u0013\\23j\u0014\u0003Z\b\u0007w*4h;\fV\n\u0015Z$\u0005C1\t<g\u0018g.7\u0003$=I0\u0018sadJ,ry8nW>K~*#QO\u0014{(.W?\u001b? \"-",
         "j\u0002\u001cy`\u007feF\u0014u\u001aoe\u0001\fB}cazVe p=\u0007\u00175{u\f",
         ",\u0012F4s\u0016bHD7\u0011\u0003t\u0010\u00013m\u0005R\u001b0$j\u0005u\tys+\t\u007fEA*k\u0006hu\u001cqj\u0015pE\u0000-)V\u0013HC/}X+\u0011\u0003 jh",
         "e}!D\u0018\u0001j9)Hb+LO-S\"*I\u0005kXX\u000e2x*\b\u0003\u000b\u0003?=\u000e\u001d@~~mU\u0018q9ikKS\fx90Nb\r`a.^\u0012H9b24\u001e\u0012gz;D[KdfQ",
         "<3 \u0005v=ri\"\u0006\u0014.e(e\u000eO.\u007fTu\u0000h2}*~\u0003}8\u0003",
         "F\t\u001a[\u001eFIM\u0012WdYM\r#O\u001cVIqPG^I\u0011\f\u0011\u0017\u0005L ",
         "Zq$!l`\u00024u+\u0010t^7)\"|F\nvs\u007f\u0010xA,y}wjTrrE",
         "\u0010_RZQR^\u0005PY3OBI6MO,EG\u0011QMRND\u0004[3",
         "\u0004X.R8\u0000\u0000\\|]VPYBt\u000e?\\`Lt\u001e;:\u0005^u\u0012/\u0001GWt_V",
         "Pg\u0001oN@[d\u0014e0_Fu\u0007wLY@\u0018\u0017u\\LBx\u0005a\rE:",
         "CP[d[\u000f\u001b\u0010\u0001r#\u0005OW[sO7\u001b\u001b\u0002-\u0019`@ZFoC\u001dA\u0015[s#",
         ">i\r#yw8!\u0014}\tyy<\nIO^;q$SQ-, V~Rp>Y3_Jx\u0013+.bjN\u001en!.Bl\u000bN\u0001Tpf'A-UjV\u001cyQ)GP,\u007f5XL\\\u0012L\u0004]j|;+\u0015\u007fKn\n-\u0014*9`\nT\u000f_DZ.J1Vcg'uUHhBmnP\u0012epn*\u000eok{2bo",
         "y1bN\u0019S7k`M{B+*]\tAL*feP\u0001C=V`\u000e\u001aAvn9N\u0015VF",
         "\u001by&k\u0002HU#$h`LI{~o\r6\u0019$x}P\u000e@dwj`\u000b\u001e\u007fu!XR^pb\u0011",
         "\u0016!:bY~\ts#:(gW<\u0002\u0006XnA^2\"\u0014r\u0006o\u0019\u001ebp\u0000_\u001e>pA\u0019U\u0019\u0010\u0018S\u0010(p\u001bFf= p;c}8j \tDZ<H\u001d\u0011KF@t}&r=\u0001Y\"\u001cSD\u0001)\u001e\u001fXk\u001bU<c\u0018I<Q\u0005caS)-~\u000bSA\u001f-)0bl$(\u0004[\u0013y\u001ea9`Qp\u001f,@",
         "q\u001c'\u0013\typP4_9%d!#UE5\u001fW=HH=$\u00154I\u0005D",
         "1,MB\u0001]6>\u0000Dp\u0001g`:I([\u0011\r:J\u0002\u0005.\u0014\u0013I\u000e8q+Dg.6\u000er\u0016b\f\u0000;\u0003\u0011\u00012> \u0015\u0011~\u0019\u000e\u000f6\u0018vH\u001a\u000fv-y\r;\u00161-B9\u00193 8\\:U\u0002qD\u007f1\"0\u0001,\u0002-=\u0011\u0006@\\>Y\n\"$\u0006.\u0006ts-\u0005\u000eX\t\b\u00058\u0014\u000e%w\f\u0006N\u0003{6}",
         "l\f>@i\\x\tgV\u000fHoO^@kZo3=\u0013nK2\u000bdSa\\\u0002",
         "\\eM\u007fi#S!Es\u0013<Wagb\u007fS\u0000q\u0007p\".A!\\u\u0013"
      };
      m = var6;
      String[] var7 = new String[99];
      var7[1] = "java/lang/Long";
      var7[3] = "java/lang/Integer";
      var7[5] = "java/lang/Boolean";
      var7[9] = "java/lang/Void";
      var7[13] = "java/lang/Float";
      var7[30] = "java/lang/Double";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Trails";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Draws trails behind certain entities.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "bloom_mask";
   }

   private static class MioType0544 {
      private final long m$$lYsN2HPZCRhURRbEznkJb5teR2fH6QeW2gTwG8aGDcD57YiJf2Rpd8gtuoMAcbmKdzIOqWHIXFEp2tHfdJwpSb8RhGvrfF4k5 = System.currentTimeMillis();
      private final Vec3d m$$BmOWioOZaeNpcc3H9KAKXVmHsLYqdJhr8zWncKtNd8VHKnljp72wSsnaykqSawdcqusfwnw8KfpQWO6R9LIC377t3IcKH67vy;

      private MioType0544(Vec3d var1) {
         this.m$$BmOWioOZaeNpcc3H9KAKXVmHsLYqdJhr8zWncKtNd8VHKnljp72wSsnaykqSawdcqusfwnw8KfpQWO6R9LIC377t3IcKH67vy = var1;
      }

      public long m$$nLAoeU4ZuMEgTgkwaz4N6XfmwzSNttHKZsoUrhTzqCDZrT7kGSPgWoZyzcoP3LiXA2BJPOKdJnjUu5d5bDES7nj2TauraQL6U() {
         return this.m$$lYsN2HPZCRhURRbEznkJb5teR2fH6QeW2gTwG8aGDcD57YiJf2Rpd8gtuoMAcbmKdzIOqWHIXFEp2tHfdJwpSb8RhGvrfF4k5;
      }

      public Vec3d m$$oiIGf5jCats15wuBpM4QWSCL35zj5iY5ZqyTmlD91sobrwHB2V5T7BlOVGADj7r5g9SMT2BUnA5lIJnLnwSpwaY8BRwET1pJl() {
         return this.m$$BmOWioOZaeNpcc3H9KAKXVmHsLYqdJhr8zWncKtNd8VHKnljp72wSsnaykqSawdcqusfwnw8KfpQWO6R9LIC377t3IcKH67vy;
      }

      public double m$$OyP7RIOzzimPfyvT2o1WVZM6cRtlxGd1JRcQdNabLrmF0vL2XIuWUuXrAupdMlB9A51OINsEY2UQRB5lF5IfQ6Vj77X5v4JLp() {
         return this.m$$BmOWioOZaeNpcc3H9KAKXVmHsLYqdJhr8zWncKtNd8VHKnljp72wSsnaykqSawdcqusfwnw8KfpQWO6R9LIC377t3IcKH67vy.x;
      }

      public double m$$AdkcqmeWdo90gtl099nmdYwnlntmuV4XmbZnsRrZdArHTCWCiY7WtDFssW5uznkdP9exLWzImC3ckapbGd4T70eUIehBSFVGG() {
         return this.m$$BmOWioOZaeNpcc3H9KAKXVmHsLYqdJhr8zWncKtNd8VHKnljp72wSsnaykqSawdcqusfwnw8KfpQWO6R9LIC377t3IcKH67vy.y;
      }

      public double m$$MVyHmXtJXsuJvdlhOHWGTHhC2cn1THbCCKvREHx2ZpxxteVaHmiBhsxb0LZ7C0O45OkCJPBCN0HriwLtRaHxnmnUXGqYzLUPx() {
         return this.m$$BmOWioOZaeNpcc3H9KAKXVmHsLYqdJhr8zWncKtNd8VHKnljp72wSsnaykqSawdcqusfwnw8KfpQWO6R9LIC377t3IcKH67vy.z;
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private TrailsModule m$$a3QP9BFGpQG8Yie92G5CU6ODtyYg5whYbMYRdG9b4O3QQmQBcznysRSdStItRaVDuRsDUL4fm6K4SngaxXUNpqQN0amJWiyw6;

      public VisibilityRule01(TrailsModule var1) {
         this.m$$a3QP9BFGpQG8Yie92G5CU6ODtyYg5whYbMYRdG9b4O3QQmQBcznysRSdStItRaVDuRsDUL4fm6K4SngaxXUNpqQN0amJWiyw6 = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$a3QP9BFGpQG8Yie92G5CU6ODtyYg5whYbMYRdG9b4O3QQmQBcznysRSdStItRaVDuRsDUL4fm6K4SngaxXUNpqQN0amJWiyw6.m$$ef91YRTjJ9ieUGsdkRHH1g5k1sdNjixRSXNuYQyQNiSgkRxeHFTOGeWI4O1kxNWo1HZt35ffDw5fQt7B1RSmv8fCtHquoL8s0;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private TrailsModule m$$PbLsYgVI82ZoN43a9bXHVTKaq5q8d6nHHZxwfZShsZ0QkfhQeru7DARouYSquGe1mo03uA5Wnn0v73eqB6nq76JkSIUNhwPvg;

      public VisibilityRule02(TrailsModule var1) {
         this.m$$PbLsYgVI82ZoN43a9bXHVTKaq5q8d6nHHZxwfZShsZ0QkfhQeru7DARouYSquGe1mo03uA5Wnn0v73eqB6nq76JkSIUNhwPvg = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$PbLsYgVI82ZoN43a9bXHVTKaq5q8d6nHHZxwfZShsZ0QkfhQeru7DARouYSquGe1mo03uA5Wnn0v73eqB6nq76JkSIUNhwPvg.m$$ef91YRTjJ9ieUGsdkRHH1g5k1sdNjixRSXNuYQyQNiSgkRxeHFTOGeWI4O1kxNWo1HZt35ffDw5fQt7B1RSmv8fCtHquoL8s0;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private TrailsModule m$$v4G2m8hM66fZwnEK3iivYFV6sucdJTNED2JEmkt7hhT8OHSgjoqYJMvC3vt9T8MZAJkVQry234sk9E167jFTvliJt1SRplbsG;

      public VisibilityRule03(TrailsModule var1) {
         this.m$$v4G2m8hM66fZwnEK3iivYFV6sucdJTNED2JEmkt7hhT8OHSgjoqYJMvC3vt9T8MZAJkVQry234sk9E167jFTvliJt1SRplbsG = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$v4G2m8hM66fZwnEK3iivYFV6sucdJTNED2JEmkt7hhT8OHSgjoqYJMvC3vt9T8MZAJkVQry234sk9E167jFTvliJt1SRplbsG.m$$KXVhEGNhJ37XiyuqsZfng3YNTHc8UdGNhPf7rmZtsnyLtGYGpxLHvmy1wafgob7IuGzgXywsY0OHKIJ1pJomP1sRwCLR7gWFf;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule04 implements Predicate {
      private TrailsModule m$$vwbsP0AMSuToRZsnDqeQkzdNkDLKeo4MokhJ5HzXi6IIeTonK2TbSnPx5Pxb7pPvfP7ylLNZP31QJoswXaDLjnQBbJmyJAuEI;

      public VisibilityRule04(TrailsModule var1) {
         this.m$$vwbsP0AMSuToRZsnDqeQkzdNkDLKeo4MokhJ5HzXi6IIeTonK2TbSnPx5Pxb7pPvfP7ylLNZP31QJoswXaDLjnQBbJmyJAuEI = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$vwbsP0AMSuToRZsnDqeQkzdNkDLKeo4MokhJ5HzXi6IIeTonK2TbSnPx5Pxb7pPvfP7ylLNZP31QJoswXaDLjnQBbJmyJAuEI.m$$KXVhEGNhJ37XiyuqsZfng3YNTHc8UdGNhPf7rmZtsnyLtGYGpxLHvmy1wafgob7IuGzgXywsY0OHKIJ1pJomP1sRwCLR7gWFf;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule05 implements Predicate {
      private TrailsModule m$$6aPoXguQqk6nt6l0HaJpCGDSFkC4evshMJrtCux8fWdQmc9RTQ8TCpb7PqD50t2qox1G9FxrfcYBZZbgCAfGDAMIJl8W8ZsIP;

      public VisibilityRule05(TrailsModule var1) {
         this.m$$6aPoXguQqk6nt6l0HaJpCGDSFkC4evshMJrtCux8fWdQmc9RTQ8TCpb7PqD50t2qox1G9FxrfcYBZZbgCAfGDAMIJl8W8ZsIP = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$6aPoXguQqk6nt6l0HaJpCGDSFkC4evshMJrtCux8fWdQmc9RTQ8TCpb7PqD50t2qox1G9FxrfcYBZZbgCAfGDAMIJl8W8ZsIP.m$$KXVhEGNhJ37XiyuqsZfng3YNTHc8UdGNhPf7rmZtsnyLtGYGpxLHvmy1wafgob7IuGzgXywsY0OHKIJ1pJomP1sRwCLR7gWFf;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule06 implements Predicate {
      private TrailsModule m$$q4QvJGod5GRFelB0c0umVQZB4e8pJTYTXdO1IMtVoo1mImwLd4zSrrcIIHQaxG5B0UjL77cxDD3Q0IXYaTT2eZ3esjl5enQUO;

      public VisibilityRule06(TrailsModule var1) {
         this.m$$q4QvJGod5GRFelB0c0umVQZB4e8pJTYTXdO1IMtVoo1mImwLd4zSrrcIIHQaxG5B0UjL77cxDD3Q0IXYaTT2eZ3esjl5enQUO = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$q4QvJGod5GRFelB0c0umVQZB4e8pJTYTXdO1IMtVoo1mImwLd4zSrrcIIHQaxG5B0UjL77cxDD3Q0IXYaTT2eZ3esjl5enQUO.m$$KXVhEGNhJ37XiyuqsZfng3YNTHc8UdGNhPf7rmZtsnyLtGYGpxLHvmy1wafgob7IuGzgXywsY0OHKIJ1pJomP1sRwCLR7gWFf;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule07 implements Predicate {
      private TrailsModule m$$ex8fYX7BXrrySyaNv6WfBQMFY3FND39Vq3jEevfwRL0OATHwGr5pb5nSy1vJyfe5KVolyiPNOZbAnGap7BhiIS04NoQVIbceY;

      public VisibilityRule07(TrailsModule var1) {
         this.m$$ex8fYX7BXrrySyaNv6WfBQMFY3FND39Vq3jEevfwRL0OATHwGr5pb5nSy1vJyfe5KVolyiPNOZbAnGap7BhiIS04NoQVIbceY = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$ex8fYX7BXrrySyaNv6WfBQMFY3FND39Vq3jEevfwRL0OATHwGr5pb5nSy1vJyfe5KVolyiPNOZbAnGap7BhiIS04NoQVIbceY.m$$KXVhEGNhJ37XiyuqsZfng3YNTHc8UdGNhPf7rmZtsnyLtGYGpxLHvmy1wafgob7IuGzgXywsY0OHKIJ1pJomP1sRwCLR7gWFf;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule08 implements Predicate {
      private TrailsModule m$$r5C4tnk9T18hbPhay8FhnNOa1t9QCpvUVlJoD8zk2hPVLviMXJN0CBSfOjIZKbtSafTR40bjkEqiFFJiewy16cGJO54T4Yly8;

      public VisibilityRule08(TrailsModule var1) {
         this.m$$r5C4tnk9T18hbPhay8FhnNOa1t9QCpvUVlJoD8zk2hPVLviMXJN0CBSfOjIZKbtSafTR40bjkEqiFFJiewy16cGJO54T4Yly8 = var1;
      }

      @Override
      public boolean test(Object var1) {
         MioType1595 var10000 = (MioType1595)this.m$$r5C4tnk9T18hbPhay8FhnNOa1t9QCpvUVlJoD8zk2hPVLviMXJN0CBSfOjIZKbtSafTR40bjkEqiFFJiewy16cGJO54T4Yly8.m$$bKkYWpT90TVAywi0O2FNgm3uzXsDvUAOS2ZzwRTUjMyhVKVfCGwUzyqKdl4rwJEdW7M0Ca6zXpnNIuG1x2eC7mNKJmu7tUmPh;
         int var3 = -1526660875;
         MioType1595 var2 = var10000;
         return var2.m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(var3);
      }
   }
}
