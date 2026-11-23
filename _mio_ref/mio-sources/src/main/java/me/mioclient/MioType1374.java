package me.mioclient;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class MioType1374 extends MioType0207 {
   private static AntiCheatModule m$$MtFolgCGP4oVljnrTbnDaMrFehwA2kdilZ5vArxDEMtJ0FGKBWqWKluUjdhUbE77A1l4NI34jcfBu5QGSYWtPEqmqJLhC1lSN;
   private final MioType0557 m$$1KjRtiImc5zF4u2NsanpJbRVO4YUby0GAWchZMfUBluNETVENc4hUuSWkTZbH7rxXveRIhVh39vZSiHk2wmAa1epBzqWoPfbF = new MioType0557();
   private boolean m$$7paZtag1sLtXtNXTADKKOqgUmWa2GRFydWvQCnlOKz7UK3gjWdaMIYI5FkhpXGgLYomThIfCSAAIXTJjBN47kXkVLiqiJtQc2;
   private float m$$ukp3CO2ZEMtdvKYTN1L14OwWzIydZboHhAa9SQo5j0ks8edGdEhFoX6mANr3o1UI8mVbObH5cdhYLePNLvHnhUQxHGE0wA9Tv;
   private float m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
   private static int protectionSeed = -240377170;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] i;
   private static final String[] j;

   public MioType1374(ElytraFlyModule var1) {
      super(var1);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1362 var1) {
      MioType0042 var7 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$p74H7CP6KoTrTqDC6UTEuz95LrLFEzoHkoWqRWuMt3yAbyzivGbUosZldNwyjYQQ0xo2hScGc1dWDzHfl27znpmWJIZc0F9V6;
      Float var8 = (Float)var7.getValue();
      float var2 = var8;
      int var9 = 1128792064;
      if (var2 > 200.0F) {
         int var11 = 1124225790;
         MioType1374 var10 = this;
         if (var10.m$$yuhQAnA0VgkKLm7viOoOe3eelCxJNN8l8EsAOzGIpBjaRxIjd5TEU05C1aZqtxBwuNTVDIJqrl1oePRnc30VKNf1m6UK10I67(var11)) {
            int var12 = 1128792064;
            var2 = 200.0F;
         }
      }

      int var14 = 806099473;
      MioType0042 var13 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$p74H7CP6KoTrTqDC6UTEuz95LrLFEzoHkoWqRWuMt3yAbyzivGbUosZldNwyjYQQ0xo2hScGc1dWDzHfl27znpmWJIZc0F9V6;
      if (var13.m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(var14)) {
         int var16 = 1124225790;
         MioType1374 var15 = this;
         if (!var15.m$$yuhQAnA0VgkKLm7viOoOe3eelCxJNN8l8EsAOzGIpBjaRxIjd5TEU05C1aZqtxBwuNTVDIJqrl1oePRnc30VKNf1m6UK10I67(var16)) {
            return;
         }
      }

      MioType1362 var17 = var1;
      Vec3d var3 = var17.m$$wBoq2bngAlUTUnmuV5RgEbx4jnENPNno93bGmlavqe4wM8X8eKiOxB5hxUB0aW9D5o4D7JV8aNDJLzEpXFJpvReHi9fb3WhW4();
      Vec3d var18 = var3;
      double var10000 = var18.getX();
      Vec3d var19 = var3;
      double var22 = var19.getZ();
      double var20 = var10000;
      double var4 = Math.hypot(var20, var22);
      long var24 = 4626322717216342016L;
      var10000 = var4 * 20.0;
      long var26 = 4615288898129284301L;
      if (!(var10000 * 3.6 <= var2)) {
         MioType1362 var28 = var1;
         Vec3d var29 = var28.m$$wBoq2bngAlUTUnmuV5RgEbx4jnENPNno93bGmlavqe4wM8X8eKiOxB5hxUB0aW9D5o4D7JV8aNDJLzEpXFJpvReHi9fb3WhW4();
         Vec3d var6 = var29.normalize();
         double var10001 = var2;
         long var30 = 4615288898129284301L;
         var10001 /= 3.6;
         long var32 = 4626322717216342016L;
         double var35 = var10001 / 20.0;
         Vec3d var34 = var6;
         var6 = var34.multiply(var35);
         Vec3d var37 = var6;
         var10001 = var37.getX();
         Vec3d var38 = var6;
         double var42 = var38.getZ();
         double var40 = var10001;
         MioType1362 var39 = var1;
         var39.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var40, var42);
      }
   }

   @Override
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1) {
      MioType1552.MioType1554 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof HealthUpdateS2CPacket var2) {
         HealthUpdateS2CPacket var5 = var2;
         float var10000 = var5.getHealth();
         HealthUpdateS2CPacket var6 = var2;
         var10000 += var6.getSaturation();
         int var7 = 805030793;
         if (var10000 < MioType0869.m$$ug6hwWcS8ke2LXFLZDVoeuK4gLs1TdvHUyIQyJTmvZwqlGhOsjneNngjzzDmnHFLDZFt1FvqhvXIkmlTikMEVBiXR0k9J0GkI(var7)) {
            MioType1374 var8 = this;
            var8.onDisable();
            MioType1374 var9 = this;
            var9.onEnable();
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
   }

   @Override
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0515 var1) {
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0510 var1) {
      MioType0042 var2 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$KJq0hdlyBDBlh1mK4PCexp27V0EFnwe594L6AfQxAGhOb16gE8RitX1rusoE3tRTjhFRciY2ljatUb8JISwGpZllPNIRF1aLy;
      Boolean var3 = (Boolean)var2.getValue();
      if (!var3) {
         MioType1374 var4 = this;
         if (!var4.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
            int var6 = -1689524032;
            ElytraFlyModule var5 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
            if (!var5.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var6)) {
               return;
            }

            MioType0510 var7 = var1;
            if (var7.m$$OrctfjzaJ87VVH831V1sphIeFgQdmZhYRi3LdqKrIgoZcjoIS5Xzv15XHaZsllqMAmXnuBzdvWdl6Kz503LniUlE9V2sVHNNe()) {
               int var9 = -417856487;
               MioType1374 var8 = this;
               var8.m$$tCRCpPhJKfl8CWPUedEY6EqFaIJk79B8XXT8MwLyXSCAzH6eYCw9LVReORwGQbBBeqz1hmh8zk77oRxGI68Tpmzp1fzVo1S5i(var9);
            }

            return;
         }
      }
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      MioType0042 var4 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$gRcVksGh8FNV8cHti9vtwG2LJLxhBQ8vtVbmZWSJgWBPzUjws0ut4DkAkMHur9pvJkRgIbS8iomAtrUB1w8NqGBAMfNNxEoVK;
      Boolean var5 = (Boolean)var4.getValue();
      if (var5) {
         ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((LivingEntity)var6).isGliding()) {
            int var9 = -2001240675;
            boolean var8 = true;
            MioType1739 var7 = MioClient.m$$OATx0xcYlfVLeIWCwJ8rJH1m2Pb13zz46nRPqWzs4OQ3tqWW9M4jOYFGLVnUjWbTfiXg5fkoTKia19ma9wwxo2evM8TUStym5;
            var7.m$$kvnhnDhhXPKHipQ2WIa8FW8terZl7HvBGIwKTTODQbeotMYQfX9sXLEMBNlASpOHUJiJi7rhWP19iTNJazvWQBKNj1F7Yq8Tt(var8, var9);
         }
      }

      int var11 = -373347639;
      MioType1374 var10 = this;
      this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q = var10.m$$eZWHwkmxTcggPhMpqxeq6H5FGvw0XuSK5dFJFTfUO2g3HRRc6cwkU1upRMfPPNLUuZp8luyCkzG9YrnOLUps9S3gwZxDjYqbu(
         var11
      );
      this.m$$7paZtag1sLtXtNXTADKKOqgUmWa2GRFydWvQCnlOKz7UK3gjWdaMIYI5FkhpXGgLYomThIfCSAAIXTJjBN47kXkVLiqiJtQc2 = false;
      int var13 = -1109071891;
      ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!MioType0342.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8((PlayerEntity)var12, var13)) {
         AntiCheatModule var10000 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
         int var15 = -780296236;
         AntiCheatModule var14 = var10000;
         if (var14.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var15)) {
            ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (var16.isUsingItem()) {
               return;
            }
         }

         ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((LivingEntity)var17).isGliding()) {
            int var19 = -1036018400;
            MioType0557 var18 = this.m$$1KjRtiImc5zF4u2NsanpJbRVO4YUby0GAWchZMfUBluNETVENc4hUuSWkTZbH7rxXveRIhVh39vZSiHk2wmAa1epBzqWoPfbF;
            var18.reset(var19);
         }

         int var23 = -1642444778;
         long var21 = 1500L;
         MioType0557 var20 = this.m$$1KjRtiImc5zF4u2NsanpJbRVO4YUby0GAWchZMfUBluNETVENc4hUuSWkTZbH7rxXveRIhVh39vZSiHk2wmAa1epBzqWoPfbF;
         if (!var20.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var21, var23)) {
            ClientPlayerEntity var24 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!((LivingEntity)var24).isGliding()) {
               ClientPlayerEntity var25 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!MioType0869.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((LivingEntity)var25)) {
                  int var27 = 211687713;
                  ElytraFlyModule var26 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
                  if (var26.m$$Ui3fNI1V6iQ1OMD4uNOAj09j20n5Zd7cZmQVyeQu24EdoOd3qjfGNBtbaLexQXMRP40zulaOoVnyjxrWlwdOEPhWwQE9bF3x0(var27)) {
                     int var29 = 1444409011;
                     ElytraFlyModule var28 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
                     var28.m$$w3MJyaktSQLW8lgLCoTqOQBAwgshAp34vrm2SmjYFe9uz9664VqqBW1Mcl1grJXAy9GEFJ1lms6lDgCPpI5p9kBWRa314fhwq(var29);
                  }
               }
            }
         }

         int var31 = -1689524032;
         ElytraFlyModule var30 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
         if (var30.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var31)) {
            double var32 = this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
            float var2 = (float)Math.toRadians(var32);
            MioType0042 var34 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$jjfxVmSOutQPXAXkpoQScRrkAEmMxXb5Kps3p85sXkt4AYgO0rJpOYqQlGg3NSNCP6LfE7WA5tYuzsKEGGLNxO1yeIeIspSlt;
            Float var35 = (Float)var34.getValue();
            float var92 = var35;
            int var36 = 1036831949;
            float var3 = var92 * 0.1F;
            int var38 = 806099473;
            MioType0042 var37 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$jjfxVmSOutQPXAXkpoQScRrkAEmMxXb5Kps3p85sXkt4AYgO0rJpOYqQlGg3NSNCP6LfE7WA5tYuzsKEGGLNxO1yeIeIspSlt;
            if (var37.m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(var38)) {
               var10000 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
               int var40 = -780296236;
               AntiCheatModule var39 = var10000;
               if (var39.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var40)) {
                  int var41 = 1017638814;
                  var3 = 0.0205F;
                  if (this.m$$ukp3CO2ZEMtdvKYTN1L14OwWzIydZboHhAa9SQo5j0ks8edGdEhFoX6mANr3o1UI8mVbObH5cdhYLePNLvHnhUQxHGE0wA9Tv <= 0.0F) {
                     int var43 = -1272949615;
                     MioType0431 var42 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
                     MioType0557 var94 = var42.m$$d88UdpROGTMELIZK4CJI0QWXOTuRWSKDoDEEexxjzXCNQ3awD4YR9JhYuMj1znqXFLSk8Nkn0hLjER7OW6Zw80rYlOK1fpIaQ(var43);
                     long var44 = 4621819117588971520L;
                     TimeUnit var49 = TimeUnit.SECONDS;
                     double var47 = 10.0;
                     MioType0557 var46 = var94;
                     if (!var46.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var47, var49)) {
                        int var50 = 1006834287;
                        var3 = 0.008F;
                     }
                  }
               }
            }

            int var52 = 1124225790;
            MioType1374 var51 = this;
            if (var51.m$$yuhQAnA0VgkKLm7viOoOe3eelCxJNN8l8EsAOzGIpBjaRxIjd5TEU05C1aZqtxBwuNTVDIJqrl1oePRnc30VKNf1m6UK10I67(var52)) {
               int var53 = 1077936128;
               var3 = 3.0F;
            }

            MioType0042 var54 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$KJq0hdlyBDBlh1mK4PCexp27V0EFnwe594L6AfQxAGhOb16gE8RitX1rusoE3tRTjhFRciY2ljatUb8JISwGpZllPNIRF1aLy;
            Boolean var55 = (Boolean)var54.getValue();
            if (var55) {
               int var57 = -417856487;
               MioType1374 var56 = this;
               var56.m$$tCRCpPhJKfl8CWPUedEY6EqFaIJk79B8XXT8MwLyXSCAzH6eYCw9LVReORwGQbBBeqz1hmh8zk77oRxGI68Tpmzp1fzVo1S5i(var57);
            }

            if (!this.m$$7paZtag1sLtXtNXTADKKOqgUmWa2GRFydWvQCnlOKz7UK3gjWdaMIYI5FkhpXGgLYomThIfCSAAIXTJjBN47kXkVLiqiJtQc2) {
               MioType0042 var58 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$Ag3ZUMCbgcNuAO2WCv6OLDgo2lkEwbpnl8AXLRHzaOO8vSRJ8uVWSO8iPxuvkhpmGlq9mEEVbjMoHssBDDnReb9GDFlTbhFZB;
               Boolean var59 = (Boolean)var58.getValue();
               if (var59) {
                  ClientPlayerEntity var60 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  if (((Entity)var60).isInLava()) {
                     int var61 = 1045220557;
                     MioType0042 var62 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$43mHy7YnwvrdxVDTeOCH8fTzMyiFXtLZVb5lTGOJUdsP0uuU7yQlvMz53Gkq9zciYdi4zQ4zRslPi5AdcmdCI8wkQZq8yBbvj;
                     Float var63 = (Float)var62.getValue();
                     var3 = 0.2F * var63;
                  }
               }

               label103: {
                  MioType0042 var64 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$1xzsj3Oj6Ma8oEyxdkcHlvc9T2nPLBzHjtQbCwn0kqtUzXhETJdMH6RIgstgNgiEYQi38IfSva3dJAqRxuk6gmBoVLN6JQ7pO;
                  Boolean var65 = (Boolean)var64.getValue();
                  if (var65) {
                     if (this.m$$ukp3CO2ZEMtdvKYTN1L14OwWzIydZboHhAa9SQo5j0ks8edGdEhFoX6mANr3o1UI8mVbObH5cdhYLePNLvHnhUQxHGE0wA9Tv > 0.0F) {
                        break label103;
                     }
                  } else {
                     KeyBinding var66 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.forwardKey;
                     if (var66.isPressed()) {
                        break label103;
                     }

                     MioType0042 var67 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$BKpwHUbyMqZ7uLi5cK8WPrjQrl0YZmfZX5jR0XjW5GlCNXdMhAeBIW122LcLAxMnWWQoPn3iqW8lUPiuEmjJyLToZeHurXWJK;
                     Boolean var68 = (Boolean)var67.getValue();
                     if (var68) {
                        break label103;
                     }
                  }

                  KeyBinding var80 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options.backKey;
                  if (var80.isPressed()) {
                     ClientPlayerEntity var95 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     double var81 = var2;
                     double var10001 = MathHelper.sin(var81) * var3;
                     double var83 = var2;
                     double var90 = MathHelper.cos(var83) * -var3;
                     double var88 = 0.0;
                     double var86 = var10001;
                     ClientPlayerEntity var85 = var95;
                     ((Entity)var85).addVelocity(var86, var88, var90);
                  }

                  return;
               }

               ClientPlayerEntity var96 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               double var69 = var2;
               double var97 = MathHelper.sin(var69) * -var3;
               double var71 = var2;
               double var78 = MathHelper.cos(var71) * var3;
               double var76 = 0.0;
               double var74 = var97;
               ClientPlayerEntity var73 = var96;
               ((Entity)var73).addVelocity(var74, var76, var78);
            }
         }
      }
   }

   @Override
   public void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1407 var1) {
   }

   private void m$$tCRCpPhJKfl8CWPUedEY6EqFaIJk79B8XXT8MwLyXSCAzH6eYCw9LVReORwGQbBBeqz1hmh8zk77oRxGI68Tpmzp1fzVo1S5i(int var1) {
      ThreadLocalRandom var10000 = ThreadLocalRandom.current();
      int var6 = ((-183380800 + (protectionSeed - var1) >>> 6 | -183380800 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var8 = Integer.reverseBytes(var6) ^ protectionSeed;
      ThreadLocalRandom var7 = var10000;
      int var2 = var7.nextInt(var8);
      int var9 = (-1386708656 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
      float var3 = MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var9)
         ? AntiCheatModule.m$$SffF3bMyZBrql7ZIrTAI7JEOJCVHGBUfDIW4SfQNQPmsy7uJeU4XOvALnAxv8K2NEedLTbcpuwqzElstg3cYUQuVL7l6CZC6f
            * ((177479305 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1) + var2)
         : 0.0F;
      int var10 = (int)(-1676215285L ^ var1 >>> 8);
      if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var10)) {
         ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         float var70 = ((Entity)var11).getYaw();
         float var13 = this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
         float var12 = var70;
         double var71 = MathHelper.angleBetween(var12, var13);
         long var14 = 4576918229304087675L;
         if (var71 > 0.01) {
            MioType0626 var72 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
            float[] var10001 = new float[(177479314 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1)];
            var10001[0] = this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
            ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            var10001[1] = ((Entity)var16).getPitch();
            int var17 = (-1588025924 ^ var1 << 3) + 15838242 ^ var1;
            int var10002 = Integer.reverse(var17) - protectionSeed;
            boolean var21 = true;
            int var20 = var10002;
            float[] var19 = var10001;
            MioType0626 var18 = var72;
            var18.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19, var20, var21);
            int var23 = ((495817852 + var1 >>> 5 | 495817852 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
            MioType0626 var22 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
            var22.m$$11sF1Shyt028a4aRrfxPcvCMKrk1hSmSneTlkdVYRropzstuJ4Ah8icLzK1YRQxFmjSNQ6qLceXcC10mwmD7R8WUAE1x4Ldf3(var23);
         }
      }

      int var24 = ((1859890124 + (protectionSeed ^ var1) ^ 30) >>> 10 | (1859890124 + (protectionSeed ^ var1) ^ 30) << 22) - (var1 << 16) ^ 247472;
      if (!MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var24)) {
         ClientPlayerEntity var25 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         this.m$$ukp3CO2ZEMtdvKYTN1L14OwWzIydZboHhAa9SQo5j0ks8edGdEhFoX6mANr3o1UI8mVbObH5cdhYLePNLvHnhUQxHGE0wA9Tv = ((Entity)var25).getPitch();
      } else {
         ClientPlayerEntity var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         float var27 = this.m$$ukp3CO2ZEMtdvKYTN1L14OwWzIydZboHhAa9SQo5j0ks8edGdEhFoX6mANr3o1UI8mVbObH5cdhYLePNLvHnhUQxHGE0wA9Tv - ((Entity)var26).getPitch();
         float var73 = Math.abs(var27);
         int var28 = (int)(1100421124L ^ var1 >>> 8);
         if (var73 < Float.intBitsToFloat(var28)) {
            ClientPlayerEntity var29 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            this.m$$ukp3CO2ZEMtdvKYTN1L14OwWzIydZboHhAa9SQo5j0ks8edGdEhFoX6mANr3o1UI8mVbObH5cdhYLePNLvHnhUQxHGE0wA9Tv = ((Entity)var29).getPitch();
         } else {
            ClientPlayerEntity var30 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (this.m$$ukp3CO2ZEMtdvKYTN1L14OwWzIydZboHhAa9SQo5j0ks8edGdEhFoX6mANr3o1UI8mVbObH5cdhYLePNLvHnhUQxHGE0wA9Tv > ((Entity)var30).getPitch()) {
               int var31 = (
                     (((1682739446 ^ protectionSeed + var1) >>> 7 | (1682739446 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                        | (((1682739446 ^ protectionSeed + var1) >>> 7 | (1682739446 ^ protectionSeed + var1) << 25) ^ var1) << 29
                  )
                  ^ protectionSeed;
               this.m$$ukp3CO2ZEMtdvKYTN1L14OwWzIydZboHhAa9SQo5j0ks8edGdEhFoX6mANr3o1UI8mVbObH5cdhYLePNLvHnhUQxHGE0wA9Tv = this.m$$ukp3CO2ZEMtdvKYTN1L14OwWzIydZboHhAa9SQo5j0ks8edGdEhFoX6mANr3o1UI8mVbObH5cdhYLePNLvHnhUQxHGE0wA9Tv
                  - Float.intBitsToFloat(var31);
            } else {
               float var76 = this.m$$ukp3CO2ZEMtdvKYTN1L14OwWzIydZboHhAa9SQo5j0ks8edGdEhFoX6mANr3o1UI8mVbObH5cdhYLePNLvHnhUQxHGE0wA9Tv;
               int var32 = 1968590273;
               int var80 = (Integer.reverseBytes(var32) ^ var1 - 37) + 43 << 16;
               int var33 = 1968590273;
               int var34 = (var80 | (Integer.reverseBytes(var33) ^ var1 - 37) + 43 >>> 16) ^ -240377129;
               int var35 = Integer.reverse(var34) - 37;
               this.m$$ukp3CO2ZEMtdvKYTN1L14OwWzIydZboHhAa9SQo5j0ks8edGdEhFoX6mANr3o1UI8mVbObH5cdhYLePNLvHnhUQxHGE0wA9Tv = var76 + Float.intBitsToFloat(var35);
            }
         }
      }

      MioType0042 var36 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$ugwYy0oV6gTaZahUgmM2dHUQv8YLzvFLPE1TVVDTJqICzoLASjkPGxHnybKcPojM2vWAzOQiBtD6nzA45RFNGcoto4xrx5WFs;
      Boolean var37 = (Boolean)var36.getValue();
      if (var37) {
         float var4 = this.m$$ukp3CO2ZEMtdvKYTN1L14OwWzIydZboHhAa9SQo5j0ks8edGdEhFoX6mANr3o1UI8mVbObH5cdhYLePNLvHnhUQxHGE0wA9Tv + var3;
         PlayerInput var38 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
         if (var38.jump()) {
            int var39 = ((1281313901 + (protectionSeed - var1) >>> 6 | 1281313901 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
            int var40 = Integer.reverseBytes(var39) ^ protectionSeed;
            float var74;
            if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var40)) {
               var74 = -MioType1173.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g;
            } else {
               int var41 = (1387721997 ^ var1 >>> 4) - 961508676 ^ protectionSeed & var1;
               var74 = Float.intBitsToFloat(var41);
            }

            float var5 = var74;
            var4 = var5 + var3;
         } else {
            PlayerInput var42 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input.playerInput;
            if (var42.sneak()) {
               int var43 = 559406949 - (240377169 | var1) ^ var1 >>> 1;
               var4 = Float.intBitsToFloat(var43) + var3;
            }
         }

         int var46 = ((-1913949972 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-1913949972 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -240377153;
         float var45 = var4;
         MioType1374 var44 = this;
         var4 = var44.m$$6D2cpufuyZd8bq3MdYyEeEUPfz5UkdGF1EEKNltk96gQaoz9FoZ8oKHdn0HKp2dPssoEtxkhJf9qDbBfrB3TJpYw0aJaRlY3f(var45, var46);
         ClientPlayerEntity var47 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((Entity)var47).getPitch() != var4) {
            float[] var77 = new float[(338097423 ^ var1 >>> 4) - 961508676 ^ protectionSeed & var1];
            var77[0] = this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
            var77[1] = var4;
            int var81 = ((-1958773812 + var1 >>> 15 | -1958773812 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
            boolean var51 = true;
            int var50 = var81;
            float[] var49 = var77;
            MioType0626 var48 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
            var48.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var49, var50, var51);
            int var53 = (((-676773236 ^ var1 + 13) + 16 >>> 16 | (-676773236 ^ var1 + 13) + 16 << 16) ^ protectionSeed) - 13;
            MioType0626 var52 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
            var52.m$$11sF1Shyt028a4aRrfxPcvCMKrk1hSmSneTlkdVYRropzstuJ4Ah8icLzK1YRQxFmjSNQ6qLceXcC10mwmD7R8WUAE1x4Ldf3(var53);
            this.m$$ukp3CO2ZEMtdvKYTN1L14OwWzIydZboHhAa9SQo5j0ks8edGdEhFoX6mANr3o1UI8mVbObH5cdhYLePNLvHnhUQxHGE0wA9Tv = var4;
         }
      }

      if (this.m$$ukp3CO2ZEMtdvKYTN1L14OwWzIydZboHhAa9SQo5j0ks8edGdEhFoX6mANr3o1UI8mVbObH5cdhYLePNLvHnhUQxHGE0wA9Tv < 0.0F) {
         MioType0042 var54 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$KJq0hdlyBDBlh1mK4PCexp27V0EFnwe594L6AfQxAGhOb16gE8RitX1rusoE3tRTjhFRciY2ljatUb8JISwGpZllPNIRF1aLy;
         Boolean var55 = (Boolean)var54.getValue();
         if (var55) {
            ClientPlayerEntity var56 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            int var69 = ((LivingEntity)var56).getGlidingTicks();
            int var58 = ((-1304700529 + (protectionSeed ^ var1) ^ 31) >>> 10 | (-1304700529 + (protectionSeed ^ var1) ^ 31) << 22) - (var1 << 16) ^ 123736;
            ElytraFlyModule var57 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz;
            if (var57.m$$hHX0Lbs5aeFf0jkp0HwOYp6510jBugTK7d0itqJmJGY4G51oyGLrsLTqcwHqfWdnldYrJNbi5WCo56znyOFTAstBrGup1YQkx(var58)) {
               var69 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.age;
            }

            int var75 = var69 % (((-362611755 + var1 >>> 15 | -362611755 + var1 << 17) ^ var1 >>> 4) - protectionSeed);
            int var59 = 1964429253;
            int var78 = (Integer.reverseBytes(var59) ^ var1 - 37) + 43 << 16;
            int var60 = 1964429253;
            int var61 = (var78 | (Integer.reverseBytes(var60) ^ var1 - 37) + 43 >>> 16) ^ -240377129;
            if (var75 > Integer.reverse(var61) - 37 || var69 >= 1 && var69 < (-911251557 + (~var1 & protectionSeed) ^ var1 >>> 3) - -961508680) {
               this.m$$7paZtag1sLtXtNXTADKKOqgUmWa2GRFydWvQCnlOKz7UK3gjWdaMIYI5FkhpXGgLYomThIfCSAAIXTJjBN47kXkVLiqiJtQc2 = true;
               return;
            }

            float[] var79 = new float[(16777729 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 16777216];
            var79[0] = this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
            var79[1] = 0.0F;
            int var82 = ((1111369349 + var1 >>> 5 | 1111369349 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
            boolean var65 = true;
            int var64 = var82;
            float[] var63 = var79;
            MioType0626 var62 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
            var62.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var63, var64, var65);
            int var67 = (int)(-1208940010L ^ var1 >>> 8);
            MioType0626 var66 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
            var66.m$$11sF1Shyt028a4aRrfxPcvCMKrk1hSmSneTlkdVYRropzstuJ4Ah8icLzK1YRQxFmjSNQ6qLceXcC10mwmD7R8WUAE1x4Ldf3(var67);
         }
      }
   }

   private float m$$6D2cpufuyZd8bq3MdYyEeEUPfz5UkdGF1EEKNltk96gQaoz9FoZ8oKHdn0HKp2dPssoEtxkhJf9qDbBfrB3TJpYw0aJaRlY3f(float var1, int var2) {
      float var10001 = -MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
      float var5 = MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
      float var4 = var10001;
      float var3 = var1;
      return MathHelper.clamp(var3, var4, var5);
   }

   private float m$$eZWHwkmxTcggPhMpqxeq6H5FGvw0XuSK5dFJFTfUO2g3HRRc6cwkU1upRMfPPNLUuZp8luyCkzG9YrnOLUps9S3gwZxDjYqbu(int var1) {
      int var3 = (
            (((1944366134 ^ protectionSeed + var1) >>> 7 | (1944366134 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((1944366134 ^ protectionSeed + var1) >>> 7 | (1944366134 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var3)) {
         MioType0042 var4 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$ugwYy0oV6gTaZahUgmM2dHUQv8YLzvFLPE1TVVDTJqICzoLASjkPGxHnybKcPojM2vWAzOQiBtD6nzA45RFNGcoto4xrx5WFs;
         Boolean var5 = (Boolean)var4.getValue();
         if (var5) {
            ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            float var10000 = ((Entity)var7).getYaw();
            long var8 = 4607182418800017408L;
            double var12 = 1.0;
            Input var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input;
            float var10 = var10000;
            double[] var2 = MioType0993.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var10, var11, var12
            );
            double var20 = var2[1];
            double var16 = var2[0];
            double var14 = var20;
            double var18 = Math.atan2(var14, var16);
            return (float)(
               Math.toDegrees(var18) - MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl
            );
         }
      }

      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      return ((Entity)var6).getYaw();
   }

   private boolean m$$yuhQAnA0VgkKLm7viOoOe3eelCxJNN8l8EsAOzGIpBjaRxIjd5TEU05C1aZqtxBwuNTVDIJqrl1oePRnc30VKNf1m6UK10I67(int var1) {
      MioType0042 var2 = this.m$$KZ7NKv6jQiavuicxR3LIrAEkarFnU2da8ejHNKy0b0Isd3RTj0zU8TML7TCiuldZAXKjiE92lTjDnVmhnxpCjqMMfnc4QpDZz.m$$KJq0hdlyBDBlh1mK4PCexp27V0EFnwe594L6AfQxAGhOb16gE8RitX1rusoE3tRTjhFRciY2ljatUb8JISwGpZllPNIRF1aLy;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((LivingEntity)var4).getGlidingTicks()
            <= (((-143373564 + (protectionSeed ^ var1) ^ 16) >>> 10 | (-143373564 + (protectionSeed ^ var1) ^ 16) << 22) - (var1 << 14) ^ 1013647531)) {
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
         4352676237881525925L,
         -8572497761014011533L,
         -5054688881703168711L,
         -6920625758809699485L,
         -164066695028201670L,
         -8313108575465662550L,
         -3286126384946819348L,
         -969173111311847590L,
         -447723019513360411L,
         -2355656976451304772L,
         -736828073511090759L,
         -46721517633242932L,
         -3166454715074402358L,
         -4382101491803791919L,
         -498767532343318806L,
         -834310125578552035L,
         3714601368621095395L,
         7101466462660700409L,
         2735207888137836806L,
         1767058613750724613L,
         -311867662540183246L,
         2099783850956341578L,
         -14149445041181014L,
         4737510985652468197L,
         8993020175429558999L,
         778141551430120819L,
         -5692392802629996462L,
         -2856459226887812801L,
         7742303840658993457L,
         -7056732082954024242L,
         8116241037549546917L,
         -3322034350574767239L,
         -1524217897902791795L,
         6195999820594046802L,
         1409935726027071786L,
         4602177481935998388L,
         579384157899449606L,
         5025767688392299827L,
         -11013222241649967L,
         -7838687569601589234L,
         -8835220378084813002L,
         359669812732446359L,
         8971842240782953961L,
         8290182093861417846L,
         -5695935628819425315L,
         4367492374976716595L,
         7511566180365649676L,
         -7129327952434159270L,
         2797399224505944664L,
         -4912691633229071611L,
         8717531670326307434L,
         1482244031300416520L,
         4181538047983138513L,
         -1161655017039100233L,
         -7519878670099993951L,
         -1571522367900468864L,
         2185506545293393214L,
         -3209585905498567022L,
         -4571106795381668617L,
         4586771551557228246L,
         -7473143035802512257L,
         2123739036392512243L,
         -6037843508437283711L,
         4224393198503359365L,
         -7015983861996180701L,
         4809300605793378443L,
         -4714734087779467985L,
         6544016588148122264L,
         7501687160594068289L,
         -5952698719587726491L,
         -4202966021529450675L,
         -5621047086176370467L,
         -6855957279961366941L,
         1515004669456613665L,
         5648087281278284355L,
         5914987536700654243L,
         -7166221033352384879L,
         -2578830495261081981L,
         700268122386013352L,
         7561166886804359610L,
         -2003884293713349325L,
         3509301791673633748L,
         326603217448107999L,
         9039043040516497833L,
         -3717107442649926812L,
         -6845888047762858993L,
         -6616230025218058695L,
         -3671376766122217200L,
         -1668360387235457763L,
         7496325028573208821L,
         -8280325253621163411L,
         -8979374403826783590L,
         -8190992846499828956L,
         2668027794213321602L,
         1631722947278506784L,
         8423531318109203650L,
         7371375840413515840L,
         -1499797711337876803L,
         -8122523491451505269L,
         3878561114490767979L,
         3755716706632242516L,
         -702491663603637880L,
         6828464816276695133L,
         -239039267130396902L,
         -8502252733984017398L,
         -8653453887090679739L,
         7506953423310869548L,
         7636622915714850390L,
         -1759475917143988129L,
         8880484181554986076L,
         -5883674272739132872L,
         -1579788565295707925L,
         6475650242587951328L,
         8407285201695592604L,
         -1844123684613852194L,
         705204868293114632L,
         -6930818846614688900L,
         -2471182567379144210L,
         -1368678015611741130L,
         8376647423628258159L,
         472554219893702893L,
         -2453280162609212085L,
         7362676023302145599L,
         5190243135953373361L,
         -4560201832641111843L,
         -4992022168577549673L,
         8634497039664533093L,
         -6407436523076165696L,
         7014459253584208024L,
         -4588605898508006030L
      };
      c = var0;
      Integer[] var1 = new Integer[130];
      d = var1;
      long[] var2 = new long[]{
         3585999604651131639L,
         5289449770155043971L,
         4459334587058260868L,
         6987771967899741253L,
         4214528921107433875L,
         4877611455369999649L,
         3629414609893069405L,
         8415210599853977892L,
         8867429084400182988L,
         2398332596478075002L,
         7548611235169141059L,
         3353287920103435131L,
         3642839121187627574L,
         2435765506753481609L,
         -4298637784066563933L,
         2389579053011031750L,
         9133518319723831847L,
         241916203357651249L,
         8590885392713083163L,
         3615030376987764241L,
         6289300711412884526L,
         6272660778271807953L,
         4517236804693035439L,
         5264079267224300302L
      };
      e = var2;
      Long[] var3 = new Long[24];
      f = var3;
      Object[] var4 = new Object[]{
         "|@Qob\"|@F3n-f\u000bF-n8az\u0017u<",
         double.class,
         "5\rx6xQ;\u0004?>\u007fJv\u0005r\u007f|y\u0016-4\rKzj-?nW\u007f< \u000elSJ\u0014\t\u0001\u001d'M\u0010\u0012\u0003+p\fi\u0010`\u0019d\n\u0014\u0011<\u0018)r\u001f\"c\b[\u0006\u001a\u000b\u001a9WF9Xakpo+.\u001b6wq ]g=~\n\u001cZ%-zZ5Y\u0013!WNhY%\u001d_I7/\u001doV",
         "\\Z]Un\u000bWUL\u001a\u0006\u000bYZ_",
         int.class,
         float.class,
         "\u0016ioup\u000e\u0018`(}w\u0015Uae<)65V5B*\u0000>fxo*XI>)sU\u001b\u0011|\u0015VO\u000eHI\t_Q\u0011\tk2Vj\b\u0002A\r{p,!|*mC\u000fCdqk-\t?`sIx4\u000fX\u0007,X\n4o%h_S!_\u0019]A12Tx^P*44w\u007fh\u0019\u0016c&Q}",
         boolean.class,
         void.class,
         "J\u001dO%BJA\u0012^j(IU\u001eU!",
         long.class,
         "\"%gIAI)*v\u0006 G\"!r\\",
         "(\u0011a}e0#\u001ep2\u0006=6\u0018",
         "M.\u0016\u0005/\fC'Q\r(\u0017\u000e&\u001cL+\u0004R\u0019\fX/ZZ(A,\u000f)Y%s''\u000eJ\u001e_1\u001c\u0010\u0018}_%\u001f\u0010J3\t+03k/T%\u007f\u0012y\u0013l;\u0015\u0014K\u000eY\"*;L$Y]%Wg\u0003t\u0000\b1h\u0018Y:'\u0005l;|\\\u0011\u0010c?`_*(I8B!\u000f:K;Q#<",
         " ca\u0010`\u001a cvLl\u0015:(vRl\u0000=Y&\u000b>A",
         "LD=\u0019tlLD*ExcV\u000f*[xvQ~~\u0003/",
         "@_wtN,NV0|I7\u0003W}=t0\\c<\\n)BW\u0012)}\u0017~w5!\u0016v\u0018wkm\u001e\u0019NBm`v\u0010_}:+AsI\u007f\u000e^t\u0019NK8SU*bW /k0w\t\u001fSJ1]_\u0003-\u001f5A^ha~4\u0014bao\u0012\u0006b_\u000e/\u0013\u0006\u001an\u000f`jsd\nlQ\u007f",
         "ty9/ZEzp~']^7q3fg\u0012m[F\r_D(U%!iXN]`$IMkw/+|a/K.6{~@m^7`en[Y\u0011ixr].\bkF^f[\u0016`H kxpWSaNt;\u0000\\J]\u007f1v\u0012wzo\u0004v[{wA _\u001aJP$$cDHm|\u001bg",
         "c!U\tk-m(\u0012\u0001l6 )_@W\u001b>%\u001e2j.K\u001c1\u0014I%`(?,M C\b?*R'Wv2\u0011C\bJ\u0015='s t*M\u001cF 7q!\\k7])\r]p%g,>ST\b_p0V1\fk*\r T\u001aH3\u000b&iw7\u000e\u0001!:\u0001l-M\u00012!d\u000bI\bH",
         "q\u00024p\r\u0017q\u0002#,\u0001\u0018kI#2\u0001\rl8qmPG",
         "8K$K\tl6BcC\u000ew{C.\u0002*[\u0018iXb4N4gnqTt#z\u007f|:pa\u007foqXR\u0001I@Q+v7^}\u00178u6]}\u007fR@=\u001cL`\u0016B3VMg\u0013e\u0014Y<\u0010\"A\fg~TS;!dSO\u0001J\u001e{_b\"L\u0011wKH5i\u001fJ}sV@\u0011\u001c8V.",
         ";\u000f\u0011*e\u00105\u0006V\"b\u000bx\u0007\u001bcu;2RQ!jH\u000e\\\n\u0010b7\u0012!r\u0001b6.\u001ckw9*n<\\ve\u0013\u0003+\u000f%J\u001c&\u000bu\u0003h\u0006\u0017&v\u0006O\u000bb J ~\u001d4_L\u000bM%d\u0010^/C\u0017\u0002\u001cx\u0015]\u00077\u0002m/:\u0017<\t\u0006\u0005ZJ4&l\f|\u00117Ri)H",
         "<\u000e(Qdd2\u0007oYc\u007f\u007f\u0006\"\u0018Kc\u0014\u001cJZDF<\bc\u000e`>9]TL[D'S7ulG9 dVID0\u00124\f4I4\\W~ZH>Yr\u0004[\u007f?8ej@`$8Lq~S?=mH}E\u0000\u0005^qusa.TM>Ii\u0011mzX:\u0014<2DG;b\u0012qKz",
         "nd\u001c\u0007 \u0017ek\rHL\u0014ki\u000f\u0007`",
         "W\u0019Xx@\u0006W\u0019O$L\tMRO:L\u001cJ#\u001ff\u0019",
         "GygFq@Yq}\t<ZC{dU-PCl?s6XHM\u007fN+",
         "GPb:?\u000bIY%28\u0010\u0004Xhs\u0015(~s=cn3H\u007f$\"e\u0007be\u000e\u0007\u000e\"[s5e$2\u001dE+\u001c\u001cUL`4\u0000\u0018\bS\u0004!;\u00021{v\u000b\u001b:=pMx4%TLL5\u00012/|c8$e#S@\n\u001d\u001f\u0013\\Q'\u0007\u0001\u0017d\u007f(3%-fT8d\u000e\bO`4gg",
         "o\u0007`'P/o\u0007w{\\ uLwe\\5r=%?\bq",
         "6\"A-\u0006\u00078+\u0006%\u0001\u001cu*Kd5 iw\b\u0017\u0005\f#2\r\u0003 \u001eo\u000e^t>#\u0002u<5\b-7s\r-_[+\u000bW\u0010\r\u00051\t9*.\u00105&>\u000b+\u0012m \u0004!>#\t\u0001:x\u0004\u001c\u0015\r.s#\u001a5\u0003\u0000'%/\u0003\u0001\u0016\u000b\u0007,(-!1\u0017*.\b\u0000+'+?\u000eVu<",
         "}I4p)#}I#,%,g\u0002#2%9`swjp",
         "\u0006C",
         "=\"ePO\u000f3+\"XH\u0014~*o\u0019c#'\u0002.QmV\u001f*\u000e\u000eJ'?#\u001a[hXf\u0000/V_1\"p<I\u0013\u000e24#ko%\u001e!-zd/\u0012p>Wd/\b\u0003,WG3#&\u001fzg7\u00150\"\u0005k)\u0001% |lWb #k\u00109$\u0017\u0001QA\u0006d\u0012|pj\u0005\u0004~\u000epg",
         "9c\u000e\u001cx*7jI\u0014\u007f1zk\u0004U\\p.@h&!\u0017\u0003IW\u0017U\t:3\u0019\u0018^\u0002\u001b2b(i\u0010\u00171N\u0015^v,3P\u0016u\"mkd9\\\u0001<eb\u0000Aw\u001chS\u0000k#1S\u0014\u0019&\u000f\u0016qw\u0017y\u001fggoCE\u0006aeA2T(\u0019sd2_|>hh\u001dg\f\u0005Nv\u001aT",
         "/e*ZiE1m0\u0015$_+g)I5U+pro/B e8w(S$h\u000eZ)T*i",
         "pz\u0016b!Cpz\u0001>-Lj1\u0001 -Ym@S|}\u0012+",
         "x7ClJ\u001fs8R#-\u001df3Rh\u0016",
         "&\u0006",
         "N\u0000hN\t&@\t/F\u000e=\r\bb\u0007(&L\u0013\u001fD7\u0019S\u0007!g\f+\u001b+.k)\u001eJ+\u001e\u001a\u0006&E\u000b1[R+Z&\nD\b\u0004y\u000f\u0012[\u0018-H1\u0014\u00114#h\u001c\u0013\u0011\u00078IQ/\u0017\u0001\u0002d\u0015\u0004r\u0011&e \u0013aQ,\u0015*sKW0J!!\u0011:\u0002vW\u0014h\n\u001c\u0017\r\u0005R7",
         "P\u001b>-D\u0018^\u0012y%C\u0003\u0013\u00134dB3\u000b0\"6}\u001erL@'f\"G\u0013s\u000f^!Y\u001cJphO_8Es|#\u0005.W!F\u001aG\u0017X\u0019i<s\u000f_ui<s\u0004'$I@\fLR\u0015\u0015\u0013q:\u007f!W {7|y]FG\u000bz$\u007f8q\u0004R\u0016Y\u001fp\u0019%\u001ai#\u0004\rC5{",
         "\b\u0019WX3^\u0006\u0010\u0010P4EK\u0011]\u0011l_,:,z\u0017\u007f\u0013(\u000f\u0007\u0011B\u0015=AO*Y]M7s=\u0006\"=\u0001b4g(\u0004\u0012\u0004\u0011\u0005P\u000e\nR;x\u0017H?b9\u0001/\u00171Z6\t\u001f/LD({\tI3R,\u0004\u0016E;r\u0000SR.7[\u001ck\u000e+I\f\u0015H336ClS!\u0017\u0015\u007f0",
         "R\u001bkv\u0010\u0015\\\u0012,~\u0017\u000e\u0011\u0013a?\n\u0015h\u001f2~\u001aB\u000e\u00163L/MQ.\u0011o\f;}N!b\u000e6\u0007\f6m\u0015\u001fV6tk\u0010Is<\u0012y0\u0014\u000eG#(H0V\r\u0015Z.\u0016l\u0007\u001fh\t(Q\u001c\b|\u0014\u001bfOv#!M\t0\u0003*!Kf\u000f\u0010W\u0003\bW30o\f.\u000b\u001cw}A",
         "z?\u0006Ia\u0014z?\u0011\u0015m\u001b`t\u0011\u000bm\u000eg\u0005@R5K",
         "\u0010790bh\u00107.lng\n|.rnr\r\r\u007f);8",
         "+u\"\ns\u0000<ps\tNX/m-W\"j\u007f.s\nN\u0004y~+W5P}~w0w\u0006-w*K#\u0002-+M\tuR$v6]qRx\u0011s\u000btF8-)\u000f#WB",
         "\t]x\u001dbI\r_rflO\u0013Z%\n^\u001bW\u0000{X\t\u001bTU$\u0001rOPUxf",
         "Cl=an\u0004N~nm^^\u0005+?{.q\u0012ea{\u0017f\u0016Czk2z\u0010irx'qT:P}9V\u0012Jia\u001cZHncf8QHdB:\u0018adgN0$x\u0015nxn\u0010qI}GD\u0000]xG`{%\n[lDf\"\u0001sUiY\u0005YV@m]\u0017cx\u007fKE5\u0007HaA\u0001e\nYm{|:V\u0011y\u0002<gEImbgeV\u0013\u0007",
         "s\u0004H__37]WV-;/EfUQ!\u0015^bPJ359\u0017\u0005]00DHY\u0015$I\u0002LI\\1,\u0000\u0014U\u0014Z",
         "\u001bOL`2\u0019\u0013IP(Q\u001d\u0000\u000fPu7\n}\u0013\u0010~)\u0015\u0012\u001b\u0016bav",
         "_H?5mm\u000eG2.\u000foB\n0\u00125a\u0016[`#~X\u0002\u0016d'4O\u0002w\u007f\u0013bG3~`,2W\rJA\u00106G#eH:si_\u0018a\u0007fm\u001c\u0017@9]:\teN2i2.evdcR\u0015]i\u0013sz\rFL0>s\"LD0u@UzL&^uVOL7Un?\u001d`^4j\u0013We;62\u000f\u001f\u000ee>z\u0004_s:b2\u0010&5>r{\u0005C7fn3n",
         "pp\u0002\u00069OsaW^WdPsj66]{h\u0006=j\u000fjKd#hoMl_\u001c2\u000e)K\\\u0015&\u000eMK\u0001\u0007\u001emeUkZ(o]FR\f*RV5Q[\u0019[Zlt\u001d\u001bLMdf;\u000fMK[\n-\u0013ST4Y\u001d%X(H\\:\u0007pz2j<\u0017]^LK^\u0017FtG{gh\n$e\u0006\u00170Kur;\\fF~rF\u0003:\u000ej\u000b",
         "]}\u001a\u0001\u0003lPoI\r36\u001b:ZZv\u0011F\u007fF\u001dh\nsI\u0015\u0005\\\u0017|qy\u0018t\n}_Z\u000eH3~n\u001e]M)R,~\u0004Q\u0002y{\u0014\u001cAb\t(\u0019?J*}I\u001c$X7\u000ey_#c\u001aF'j,}\u0011\u000er@\u001a\r7{yn9K\u0012\nn\u0014\u0002y\fm\u007f\u001eX\u000f=Wi\\a\bbG|\\\u001cW>\u000fh%_\biLl\u0019\u0005\f>]\u0016",
         "u\u001c\u001e\u0006\bjb\u0019O\u000552q\u0004\u0011[Y\u0000'FM\u0001\tW'\u0018\fM^2%@\u0010\u00055",
         "qi\u0000A#\u000bzdP\u0007\u0018\u00168,:>%!Dd\u0010#$-rP\u0003*(\t%e0\u0012$.}R\r\u001eT)Np\r\u0002T\u0015VZ%\u0007v\b+m\r>a\u001dpQ_\u0000~(*P\u0001&B\t{<?\u0007J=z`,E@Nx>+\u001a%-DJ\u0018\u0017x8Rm\u00187b7Og\"6qC~P\u0000x#Bdj\u0019\u0005|\u001e,~`E!\rtj\u0000\u001e#\u001e.\u0000",
         "\u001aMbAXI\u000f\u0014;C;MM[\u0014\u0007e\u0013\b\u00175B\u0002\u0015\u000e\u0010=\u001dti\u001b\u0014\u0018\u000fiL=5;3eK9\u001d;!\nP\u0013\u00068/a\u0011Y\t\u001b\u0000\u000b\u0012\b33=bCYJc\u0010|l840;Gq\b-\u0013\u0001\np*O88Ao\u0002\u0014%\u0015]e9\u001d\u0012ECf\u0013\u0012\u0003\u001bZ\u0011\u0013&\u0015\u007f@F\n\u0018)DUJ\u000b\u0006Y",
         "AH$,EA\u001bFtrzR@]gCA\u0000\u0019\u0004\u001f)CGGR\u007frAT\u001d8",
         "\u0013,p\u00042A\u0007.=\u0003RZ\u00138,\u001aR\u001bO3+\u001f/D\u0013{?fl\u001bD8;Z6\u001f\u0013)A",
         "\b\r1Y\u0017c\u000e^lL/h\u0019\u001eaNCZM[1\u0012\u0013\rO\u0002|XDhMZ`\u0010/",
         "UnYa`\rSu\by\u0010X\u0014%Zcv]^EY}@e{IXeI\u0007gHP-^b\buTgBY\u0007IGW_|GJeAWqacTzlxiPWM!FhMtXZ{\\@beW}eKX_q\u0002BifE)\fYU\u007f_yOFV`WS{Z0w\"AD\bUE\u001d-\u0004FiS}v\u0006U39&!MRpDy}\u0005F\t\u0007&*FB5]\"}W8",
         "\u0007\u0003=!cmV\f0:\u0001o\u001aAa\u0018^JI\u000ei:]aY\u0002T*DrO\u001da3?J\u000b#C4~2f\u0010W\t<fx/B\u0016oWqWcqAPl\u00062!~ikTq2[OX5T\fEWK?tzewG&o8N;g\u0017j\rEWN\u0016=\u0011:eI?|\u0006c[O\u0007qJ:;F\u0007u7eg\u000e\u0013\fqawG\u0006is9k\u000fm",
         "%8xX<\u00021:5_\\\u0006d{ z'X\u0015\n(t\u0015\u0011\u0003(4Xl&)(\u0015j&(7\t5^8\u0004y\u001a\u000bc&&/ix\u0005\u001d\u0006\u00150+}g8\u0010\n4^c2,*)H\u0013\u001bug\r\u0000#*4,3z\u0017,t\f1E\u0012\u001b&=,X\u0012!\f\u0014\u0005f>-y+\u0011\n?\u0011\u0019\ry:c_x9tJ;\u001e).I\u0001m\u0013\".4^1[6Wt\u0003\"\u0003\"7/\u00011YH",
         "d\u001b[\u001c!\u0016<N]\u001e]\u00045\u000ec\f9\u00165r\rZ9\u00129O\u0006_`\rX",
         "Q~@h;>\u0019,A0J{\u0006\\@=0j\fk-kqh\u0007wV?uh[\u0010\u0014i%a\u0006k@m%=a",
         "\u001d\u001a\\\u0003A\u001d\u0010\b\u000f\u000fqG[]\u0003#!\u001a3\u001b\u0018^\u0018O9\u001f[\u0001\u0012ZO1\u001c$ ZILZ[\u0013h\n\u001e? NNO\u0010\u001f\u001a3G5>2_>\u001fN\u0016\u0012,5X\f5?\u001a\u001a]7\b\r<\u001dD\u0013\u001d2\u00193d\u001d\u0010^<:EJO\u0011\u0005\u0000e9-*\u0018\rh\r>\u001e\u001bHs.\u0012\u0013cJ\u0013\u0007\u001b\u001a\u001e\u0015OO\u000fc^H\\\u0017\u001b\u0003\u0005JOMq",
         "\u0016\u001cb)JL\u0012\u0019{u \u0019\u0003UcZG\u0005\u0015\u0013z\u007fi\u0018r%AvE\u0001qDF\u007fm\u0016_E~vm:w?zw\u0011GE6ytI\u0002V\u0014 oeL\u007fIqSA;_3!pP!eAuO\u00110\u0012\u001e \\\u001f>qIuVl>k\u000bQhp2m\u0001bJM<NHrz\u001b#O& \u0010F\u001b\u0015\u0002w{B\u0019\u001fy",
         "\u00174m\nSi\u0017b8V>3B)EJU*\u0000gpY|fQ[\\p\u000emW[;KF6/hL_g:\u000bWbad7UAnI},/jebU4\tDY\rn$\u0010<?`~?<~fTG\u0013'`RVC\u001c\u001ci|oR2PFp\r\u0006m*ccmZ\u001b_[8K`\u0016(Co0\u0003o\u0010ehPXm\u0003?\u0002",
         ";\u0005of_k0\b? dvr@6f\u001f]g7o.\u0018+d\\fc\rI$\u0002\u007f\u0007\u000fm\u0015)L%\u0007*>7j\u0004\u0002~\u0002\bl3:B\u0004\u0016h'\u0016h\"\u0011Mc-sn\rd\u001b\u0016Pg=U\u0006\u0014];\u000eT\u0019=-'(d24x\u0015U7:\u001bv\u0012SUo;N\u0017!6/XW2\u00024__\".\u0006v\"\u0000~f\u0012\u000fa_)%\u00163;[~4l",
         "nSp\u00137\"*\no\u001aE%0\t}\u0004\u001b\"0\u0013yx~+)\u001f\u007f\u001d|s5W\u0014",
         "=lK-g:u>Ju\u0016\u007fjXO{wjky&.-lke]z)l7\u0002\u001f,yejyK(y9\r",
         "YJ?\u007fl\u0006NOn|Q^]R0\"=l\u000b\u0010lxl;\u000bN-4:^\t\u00161|Q",
         "\u0011\u0000h\u000e-%\u0016Ej\u0019S'VV.\nm\"\u0005%8>c!\u0017@\u00175\u001d\u0006(6\r\u0002>?9F<!({&\u0016-%\u000e3;#\"'\u000f'\u0004(,\u001c7\r\u001a=(\u00075/<\u001c<\u0007!06\u001f5%\u001d\u00066(\u001d\u0019j\f\u0004\u00033\u001b\u0003\u0003\u0019\u001f792!?7\r/2\u0012 B0T\u0011z5\u0019\u0012ehs\n\u0010*\u00187/B\u0004S^3?\u000b\u00116\\k#Cz",
         "2\u0001N.$\u00036\u0003DU*\u0005(\u0006\u00139\u0018Ql\\MUvS;\u0000\u0013.\"W;\\t3(R/\r\u001f7*XT",
         "o{Y\\n#$x\u0019\u0000\u001f<3~\u0006Xs\u000eg?]\u0001$Yeb\u001bNt<g:\u0007\u0006\u001fb>\u007f\u0017Tz`fc_?$9#s\rZ&a?;f\u0004\u007f$/i\u0003\u0006'8g\u0002",
         "\u001d?&;\u0016\b\n:w8+P\u0019')fGbIdv8+\bM%)kKSO6s\u0001",
         "\u001e\b ~X9\n\nmy8=_KM\\i3!Zw@^9\u0013\u0004x|Y%=6Hyt\"/\t-qEb?,H`t>\u000b\u000eicq\u0013\u001c\"h'Y$\u000e5)a\u0001'\u00185 C]\u001d86S$c$L\u001apCR54<`Eh\u0001)\u0002Ww[\n\b\"vED\u0003\u001d\u0019j#\u0007\u001e9\u0006T\u001c\u0001c\u001c\u0001vgUg\u001c]\u0011|Y$\u0013\u0002,`C4Ng,%F8\u0019\u0007w'Ubs",
         "DCVAg`\u000f@\u0016\u001d\u0016\u007f\u0018F\tEzML\u0007R\u001f(\u001aNZ\u0014S}\u007fL\u0002\b\u001b\u0016!\u0015G\u0018Is#M[P\"-z\bK\u0002G/\"\u0014\u0003i",
         ">v2~\u0017Iz}>:tSg{8\u000f\u0015K{A0\t\u0013Jjy:EK\u000b0sj5\u0013JadW|OXfz,(KX:\u001d",
         "mndsq=e\u007f qI8#0G\n\u00186]!}\u0016/<o\u007fr*( AMB/\u0005'Sr''4gCWB6\u0005;wuc5\u0000\u0016`Ybq(!rN#7p\"dN*\u0015,\u0018DMYr\u0012!0az\u0015#0HGj\u0013\u0019\u0004Uy]!*\u000ftY|\u00135\u0006ab`uv\u001bE}^Jr=rmp/pen%\u001b) 46~~$/dv\u001c\"q&;hgvu&g\u000fxu3&c?g+,6]",
         "E.pArd\u001bl0\u0005\fj\b<\u0012^GmaM\u0001alRGM\"@wH\u001aL{zojEJ;]K}\u001dN\u0012r<Adn\u0016Zoee@\u0010\\3fiT'uC2i*pRjF@a-EiAkWs\u000egQ@w:\u00070_Mk\u000f\u0006]NhO\u0019yS\u007f{-\u0012z6Hyq{>mrIz \u00061iXsK\u0005=\u007fNi6Za7Z\u0010v\u0007roNp-\u0005a5$",
         "V8\u0002u\u007f?A=SvBgR \r(.U\u0001eW\u007fB?\u0006\"\r%\"d\u00041WO",
         "AdDnTf\u0010kIu6d\\&\u0004xVX9l<=hn\u0013I1`\t\u007f\u0011M\u0012B[:\u001dg\u0011NFC6LEa\u0006L\u000bC2wy@\b@\u0017llq1h\u00198jL-2HN\u000fh\"s\tu|~\rL)[z@2s\u000fa\u000ff\u001dR/c]:HT6CX8\u00154(F\u000f914J\u0005\r0\u0000`\fxRlHtu8\u000f\u007f\u0010`\u0015c\rlJ\n",
         "o_U\fn'$\\\u0015P\u001f83Z\n\bs\ng\u001bQP#]g\u001d\u0005\tx&3\u0019\u0005U\u001ff>[\u001b\u0004zdfGSo",
         "*i R\nt'{s^:.l.BS\u0001%\u0006C&l\u0004*\u0019;Xwvw=DX{Xsq`%\n\\v\u0012n Yh.\u0019\\n_c6z>R^]\f,9fPT\u0004\u0006HcXS\u000f-rFb\u007f\u0011\u0018>'@G/)Exl\\:\"rem^4,ERjZ\u0014?[R\u0003P\u0005{r'2\u0001z0hfO^&x|\u001f\u000f\u00035 h\u007fT\u0001&z\u0002",
         "\u001f$\f5 hO2\u0018*\u001adXc>1`g\u0016\u00138#\\NEsLlWe\u0018\u0013?3D8\u001e%\u0011\u0015ZJ\u001e\u007f\u000f5!j\u000ev?ij\u007f:/)1{n7s\u0014\u001eCd4\fE\rt>\u0019\u0016/\u0003V`\u001a\u0015\u000f\u0013fG9>\u0004\u000e!cD\u0013.\u0016{`\t\u000f\u0014\u0001FxK\b:\u001cBg\u0018\u00119Q!0\u0004%\f,~lL1ul#\u007f\u0014%\u00157!lNO",
         ".dWD}.)!US\u0003,i2\u0016^d5\tF)]A\u0011?C*q9t\u001cD\u0013F]8\u001cr\u0013n\\&/r0m}u)T\rfI\u0019>~W~{\"*P\u0003K\u007f7\u0007~\tV>3\u0003bQ\u0014~s9FVp{\u0004=eV`G2/b\tBm\u0003\u0001w1\u0015F\u0018x!\u0001Tn'4S>/o$tt\u0006\u0012as9{l\u0012:7%t\fI8$\u007f\u001e",
         "EA@5Uw\u000eB\u0000i$h\u0019D\u001f1HZM\u0005Dh\u001e\rM\u0003\u00100Cv\u0019\u0007\u0010l$6\u0014E\u000e=A4LYFV",
         "9-$[[\u0011q\u007f%\u0003*Au*/[*\u00112,/\u0006QE6,sa\u0013\u0013f%.\u001aG\u0017fyIX\u0011Go$2\f\u0015G3C",
         "\u001eU%h?\u001e\u0012Bpk@\u0006\u0014Sw-;\u0011y\u0016+'*\u0005\u0004Iwo>|B\u001cj=9\u0001\u001d@\")@",
         "&Ja:}?\"HkAs9<M<-Amx\u0017b|\u0016m{B=&m9\u007fBaA",
         "\t\n'B\u001aF\u0001\u001bc@\"CGT#0S\u001f9\u0003\u0001A\u0013\u0016\u000e(\u001b\u0002Ft0\u0004c\u0011\u001cD$\u0018i\u0010~B\u0006\u001ea\u0006~\\%=<\u0016\u0012i5#2\u0000[l0))?Pg\u001a6=KrW9\u000068@}\u000b\u00133\u0018Ef5\u0000=\u0001ch.\u0001:\u0014L\u001eS&(\u0001x\u007f\u001b\u001ah@Kw&\u001c\u001e{\u0019\u0017\u001b\u0012!\u0006FKS\u0006XF\u001bX\u000b\u00128\u001d\u0019KQx",
         "X\tO]U_\\\u000bE&[YB\u000e\u0012Ji\r\u0006TD&XS\u0004\u0015\u001eM\\Q\u000en",
         "\u000fo1w<hG=0/M1Ny;1Mh\u0004n:*6<\u0000nfMtjPg;6 nP;\\tv>Yf' r>\u0005\u0001",
         "f{\nq'_mvZ7\u001cB/>6\bMLQ/\f\u0014zFcq\u0003(}ZMC3-P]_|V%a\u001dOY34PA{{\u00127UllW\u0013s}[~@R5%Xh@[\u0017ybHC(pG[<o\u000b\u0017vJDI\u001b\u0011L~Yw,#\u007fuxW\r\u0011`|ml\u0011w#aIs/HdCobS+&Dg,js-Wik\u0017,q\u001f}\u0012WqbGir\fsq\u001d\u0003,Qrg]?vU%v'",
         "Y=-\u0002\u001eMF*/P`Y\u001bj!\u000fPa[>\u0017x/`r\u000b\t~2\u007f\u000b\r\u000f~Xeh\u0016\nc\u001dfh\u001d\u000es\u0007pz\u000b O\u0010^E\u0016\u0006y9\u0007^9\u0001\u00031f\u0006\u0004-n\u001dyU\u007f?Y\u0019ly\u0002\u0016\\PzT u_$^z\u001crx?\u0002e9}\u0007\u001amS\u0001\u000e\u0006\u000eDv/\u0014?[\rG,4B\u0004Q\u000f8MR\u000f\rU&,F\r@RF",
         "\u0000\u0005r}v\u0001\f\u0012'~\t\u0019\n\u0003 8r\u000e-\f1/rc\\L=(p\u001e\u0003\u0010u<\tXV\r';t\u0007\nE3B",
         "?e\u0015_C\u0003=aH\t3T7;\u001d\nZX\u000e5\u001d\u001a^>me\u0007\u0007Y^6g\u0014]3",
         "pcld\u0017Z81m<f\n*v\u0001e\u0006\u001e1fdg^\u0002y\r:>\u001b\u0012+h8f\u0007Z@",
         "\u001e`b/.\u001aT\u007f;<VC\u0002K`$?N\u0000j\u0001am\u001e\u001f}=;iI\u000e\u0007",
         "w~/S[:w{<\u0015)bu}?IEP!=d\u0012):!\u007f?DIa#le.",
         "/`D\u0002\u0013Y~oI\u0019q[2\"\t\"+ufV\u0015+2Pz>>6)csb88Osg@\u001c(3]!??Y!nB>0\u00165ONU> \u0003~ c$\"\u000e\u000fZP/\u00046daA,\u0003;tsw\u0007P\u0011[~>\u0007\nN\u0001yT\u0005&0\u0000.R\r\f\u0003F'`\u00077\u0016\u0007E3\u0014iJ\u000fnd\f\u0014\u0015S&puWJ\u0004etI\rNSt\u000e",
         "\u0013~?\u0004\u001b\"\u0011}`\u0003+>F7\u001fd[7PU/@\u0017+\u0017d\u0004|a)\u0011T\u0003\\s\u0018\b^\u0004r\u001b\n\u0001#myE?,+mY`$)a=kG\u0003-C\u0000sH\u001fQ\u007f`Dqd\u0010R?~P\u001d\u0010\"\u0003}[2\n^!\u0001\u001b\u0010-Z\u0018\u0001b\n8&ciP\u0018\u000e&4Ra55#\u00199\u0016b\u0014{7YM`\u0007!]",
         "\u00199GHf)AlAJ\u001a1\t|\u001ajF\bH\nCr^5\u001c\u000bCi\"$}*\u0019MK\u0010j\u0011c\t\\&TlzP&\rw\u0011cIxoz\u0014Gk!ot`DO]\u0005A7MJj\u001d@5jq *w\u0015^\fZ\u0012H5]nF\u000eT)\u001cjS\u0005J3S\u000bS\u001de(\\\fk?@3Y1!eU:XL~9\u001d.!\f#*E:AW!9\u001fP",
         "\u0012G\u001d \u0006KXXD3~\u0012\u000em\u00189\u0014\u0011\u0005 @kD\u000e\u0012\u001c\u001ao\u0013\u001fh",
         "gS?T\u0004\u0010=]o\n;\u0003fF|;\u0000Q?\u0018\u0004Q\u0002\u0016aId\n\u0000\u0005;#",
         "\u000bB\u0012\u001a.r\r\u0011O\u000f\u0016y\u001aQB\rzKN\u0014\u0012Q-\u001cLM_\u001b}yN\u0015CS\u0016",
         "?/3\u007f\u0000\\;**#j\t*f={3,:\u000ev&\f\u0001w{4+3\u0003Z0/\u0019-\u001dj\b\u000b\u0005\u0015/M\u0012\u000f\u0007\u00051wz\u0015\u0007,,J2/\u007f;(>\u0010r\u001f\u001b6g6\u0000\u0014\u0003VW3\b\u001d[.Zq}\"R\rc6q8\u0010\t<p\u0001\"-\u0006Z;| #0[s/=\u0007PJ\u00056FSWi,*=\u0007SipM\u007fQ\u0003`-6+U\u0003<Js}P\u0017|v)y\u0007\u0006\u0006",
         ",i\u0006o?(;lWl\u0002p(q\t2nB{5Qn\u0002.t}\u0003,\u007fq(5\u0017U",
         "`lJF`\u007fhjV\u000e\u0003vk&P\u007fel\u0006m\u001dNii{2A\u0006}\u0010=g\\Tzmb;\u0014@\u0003",
         "`}\u0012+\u001d-wxC( ude\u001dvLG7 D, -0g\u001d{@v2tG\u0011"
      };
      i = var4;
      String[] var5 = new String[108];
      var5[1] = "java/lang/Double";
      var5[4] = "java/lang/Integer";
      var5[5] = "java/lang/Float";
      var5[7] = "java/lang/Boolean";
      var5[8] = "java/lang/Void";
      var5[10] = "java/lang/Long";
      j = var5;
   }
}
