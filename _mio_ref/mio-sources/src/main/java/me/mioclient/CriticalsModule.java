package me.mioclient;

import java.util.function.Predicate;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractEntityC2SPacket;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.thread.ThreadExecutor;

public class CriticalsModule extends Module {
   private static AuraModule m$$qnIn4RaFNoSxbb8HEJlwezVJ04pW2bsPsanjvxsU9c0wAVOHvwBHyL0lIguZuJHrIsLlZEO4cSmBIcvJzgwok7sajbPC6hJ9T;
   private MioType0042 m$$c9XD4dTzDsbgJLxR03JSy2ylKTLOVPxCOa3k3BCkIjh9wTXesaf8DpaPZwdPj7V7MHPPBfrtI0XLMO1qkKyXhi9avcb2YLpwI;
   private MioType0042 m$$FWyXOl7c56I2Mf1v8oNiW2jvhuXX4QRYs3Hs9ZynVltUmcjr8o1gtTJkHEgNsJTsax54VKYd7ZodsUBJvq6BO9fbgnZE4jywY;
   private MioType0042 m$$sGdSgaUifYjPw2lSJ2hezHs9yVa1ERB9l51maHD9R43KRZhaGiDE5NyH8D6bDgFhbg7icISR6mi139LtARyXm20kMR9yUj0AJ;
   private MioType0042 m$$ujTTGRRdHO9JZv16kL9L0Qka4AoTqD8Xq3bNUL6FaIGTC0pbMPTH9ejcO4p2Ai3BQCH4t7N1K0iMumluEZFuAfatWSNWyoBdJ;
   private boolean m$$EDysRuBpghdCQbKt3Sh8OYnMrDk37hSIUW6pbHMt2t1KfQRd9GU7Xrn8z1qVHoE6SD2BmQA7eoGaOLxT7CdKYUaFWMGDpBiZ8;
   private static int protectionSeed = -427325829;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public CriticalsModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.COMBAT);
      CriticalsModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      MioType0042 var10000 = this.m$$FWyXOl7c56I2Mf1v8oNiW2jvhuXX4QRYs3Hs9ZynVltUmcjr8o1gtTJkHEgNsJTsax54VKYd7ZodsUBJvq6BO9fbgnZE4jywY;
      java.util.function.Predicate<java.lang.Boolean> var10001 = var1x -> {
         MioType0042 var2x = this.m$$c9XD4dTzDsbgJLxR03JSy2ylKTLOVPxCOa3k3BCkIjh9wTXesaf8DpaPZwdPj7V7MHPPBfrtI0XLMO1qkKyXhi9avcb2YLpwI;
         return var2x.getValue() != CriticalsModule.MioEnum0890.GRIMV3;
      };
      int var4 = 462569197;
      Predicate<Boolean> lambdaLocal3 = var10001;
      MioType0042 var2 = var10000;
      var2.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal3, var4);
      var10000 = this.m$$sGdSgaUifYjPw2lSJ2hezHs9yVa1ERB9l51maHD9R43KRZhaGiDE5NyH8D6bDgFhbg7icISR6mi139LtARyXm20kMR9yUj0AJ;
      var10001 = var1x -> {
         MioType0042 var2x = this.m$$c9XD4dTzDsbgJLxR03JSy2ylKTLOVPxCOa3k3BCkIjh9wTXesaf8DpaPZwdPj7V7MHPPBfrtI0XLMO1qkKyXhi9avcb2YLpwI;
         return var2x.getValue() == CriticalsModule.MioEnum0890.GRIMV3;
      };
      int var7 = 462569197;
      Predicate<Boolean> lambdaLocal6 = var10001;
      MioType0042 var5 = var10000;
      var5.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(lambdaLocal6, var7);
   }

   @Override
   public String getInfo() {
      MioType0042 var1 = this.m$$c9XD4dTzDsbgJLxR03JSy2ylKTLOVPxCOa3k3BCkIjh9wTXesaf8DpaPZwdPj7V7MHPPBfrtI0XLMO1qkKyXhi9avcb2YLpwI;
      CriticalsModule.MioEnum0890 var2 = (CriticalsModule.MioEnum0890)var1.getValue();
      return var2.getName();
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1552.MioType1555 var1) {
      MioType1552.MioType1555 var4 = var1;
      if (var4.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD() instanceof PlayerInteractEntityC2SPacket var2
         )
       {
         int var7 = 1275512383;
         PlayerInteractEntityC2SPacket var6 = var2;
         CriticalsModule var5 = this;
         if (var5.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var6, var7)) {
            PlayerInteractEntityC2SPacket var8 = var2;
            Entity var14 = MioType0927.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8);
            if (var14 == null) {
               return;
            }

            MioType1552.MioType1555 var9 = var1;
            if (!var9.m$$BXxXQJ9sGJbt2sPekIUNRmcv1IMQaTijOr5E4MOLFUnrKfh64UYMbk6y0jkAen5LBqOMrcxRaNhzK27oxedehAl3x5kgcca9q()) {
               int var11 = -1237035589;
               CriticalsModule var10 = this;
               var10.m$$hCvLIiZ09NBL6Zo1Qf2u7ektm3rNGVTQ6upZ4uBYg8FjaANwDpKnYvIH5h1V28yuJTwc7HNZ86jNXANBzDLTynYmWa7MkFymb(var11);
            }

            MinecraftClient var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            Runnable var13 = () -> {
               Entity var2x = var14;
               ClientPlayerEntity var1x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               var1x.addCritParticles(var2x);
            };
            MinecraftClient var12 = var10000;
            ((ThreadExecutor)var12).execute(var13);
         }
      }
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1257 var1) {
      float[] var10000 = new float[2];
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      var10000[0] = ((Entity)var3).getYaw();
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      var10000[1] = ((Entity)var4).getPitch();
      float[] var2 = var10000;
      AuraModule var30 = (AuraModule)NativeBridge.module(AuraModule.class);
      int var6 = 569259251;
      AuraModule var5 = var30;
      if (var5.m$$m1jSoaPvcwob5EfZu44v3FKxN8akHYTOgMVHz45fl0HDHoF2EOeEbr2KzZaPJFojNLiZTzmUmTFUG3on3oxnCb2Q9OsE1yevY(var6) != null) {
         AuraModule var7 = (AuraModule)NativeBridge.module(AuraModule.class);
         if (var7.isToggled()) {
            AuraModule var31 = (AuraModule)NativeBridge.module(AuraModule.class);
            int var9 = 569259251;
            AuraModule var8 = var31;
            Entity var32 = var8.m$$m1jSoaPvcwob5EfZu44v3FKxN8akHYTOgMVHz45fl0HDHoF2EOeEbr2KzZaPJFojNLiZTzmUmTFUG3on3oxnCb2Q9OsE1yevY(var9);
            int var11 = -1836670382;
            Entity var10 = var32;
            var2 = MioType0626.m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(var10, var11);
         }
      }

      if (this.m$$EDysRuBpghdCQbKt3Sh8OYnMrDk37hSIUW6pbHMt2t1KfQRd9GU7Xrn8z1qVHoE6SD2BmQA7eoGaOLxT7CdKYUaFWMGDpBiZ8) {
         ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var33 = ((Entity)var12).getX();
         long var13 = 4547007121832542208L;
         double var34 = var33 + 1.0E-4F;
         ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var10001 = ((Entity)var15).getY();
         ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var10002 = ((Entity)var16).getZ();
         float var10003 = var2[0];
         float var10005 = var2[1];
         int var17 = 1073741824;
         var10005 -= AntiCheatModule.m$$SffF3bMyZBrql7ZIrTAI7JEOJCVHGBUfDIW4SfQNQPmsy7uJeU4XOvALnAxv8K2NEedLTbcpuwqzElstg3cYUQuVL7l6CZC6f * 2.0F;
         int var20 = -1044502523;
         float var19 = var10005;
         CriticalsModule var18 = this;
         float var10004 = var18.m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(var19, var20);
         boolean var29 = true;
         float var28 = var10004;
         float var27 = var10003;
         double var25 = var10002;
         double var23 = var10001;
         double var21 = var34;
         MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var21, var23, var25, var27, var28, var29
         );
         this.m$$EDysRuBpghdCQbKt3Sh8OYnMrDk37hSIUW6pbHMt2t1KfQRd9GU7Xrn8z1qVHoE6SD2BmQA7eoGaOLxT7CdKYUaFWMGDpBiZ8 = false;
      }
   }

   protected void m$$hCvLIiZ09NBL6Zo1Qf2u7ektm3rNGVTQ6upZ4uBYg8FjaANwDpKnYvIH5h1V28yuJTwc7HNZ86jNXANBzDLTynYmWa7MkFymb(int var1) {
      float[] var10000 = new float[(511 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 0];
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      var10000[0] = ((Entity)var3).getYaw();
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      var10000[1] = ((Entity)var4).getPitch();
      float[] var2 = var10000;
      AuraModule var83 = (AuraModule)NativeBridge.module(AuraModule.class);
      int var6 = ((-791707401 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-791707401 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -427325812;
      AuraModule var5 = var83;
      if (var5.m$$m1jSoaPvcwob5EfZu44v3FKxN8akHYTOgMVHz45fl0HDHoF2EOeEbr2KzZaPJFojNLiZTzmUmTFUG3on3oxnCb2Q9OsE1yevY(var6) != null) {
         AuraModule var7 = (AuraModule)NativeBridge.module(AuraModule.class);
         if (var7.isToggled()) {
            AuraModule var84 = (AuraModule)NativeBridge.module(AuraModule.class);
            int var9 = (1782661672 + (~var1 & protectionSeed) ^ var1 >>> 3) - -1709303316;
            AuraModule var8 = var84;
            Entity var85 = var8.m$$m1jSoaPvcwob5EfZu44v3FKxN8akHYTOgMVHz45fl0HDHoF2EOeEbr2KzZaPJFojNLiZTzmUmTFUG3on3oxnCb2Q9OsE1yevY(var9);
            int var11 = (-1862219486 ^ var1 >>> 4) - 1709303312 ^ protectionSeed & var1;
            Entity var10 = var85;
            var2 = MioType0626.m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(var10, var11);
         }
      }

      MioType0042 var12 = this.m$$c9XD4dTzDsbgJLxR03JSy2ylKTLOVPxCOa3k3BCkIjh9wTXesaf8DpaPZwdPj7V7MHPPBfrtI0XLMO1qkKyXhi9avcb2YLpwI;
      CriticalsModule.MioEnum0890 var13 = (CriticalsModule.MioEnum0890)var12.getValue();
      switch (var13.ordinal()) {
         case 1:
            int var29 = -1539841015 - (427325828 | var1) ^ var1 >>> 1;
            ClientPlayerEntity var28 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8((PlayerEntity)var28, var29)) {
               double[] var95 = new double[((267644865 + var1 >>> 5 | 267644865 + var1 << 27) ^ var1 >>> 8) - protectionSeed];
               long var30 = 4502903793276420096L;
               var95[0] = 1.1E-7F;
               long var32 = 4487730721254801408L;
               var95[1] = 1.1E-8F;
               var95[(8498962 ^ var1 >>> 4) - 1709303312 ^ protectionSeed & var1] = 0.0;
               double[] var35 = var95;
               CriticalsModule var34 = this;
               var34.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var35);
            } else {
               double[] var96 = new double[(511 + (var1 & 3) ^ 512) - (var1 & 65536) ^ 0];
               long var36 = 4502903793276420096L;
               var96[0] = 1.1E-7F;
               long var38 = 4487730721254801408L;
               var96[1] = 1.1E-8F;
               double[] var41 = var96;
               CriticalsModule var40 = this;
               var40.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var41);
            }
            break;
         case 2:
            ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var88 = ((Entity)var14).getX();
            ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var93 = ((Entity)var15).getY();
            long var16 = 4517329193108106637L;
            var93 -= 1.0E-6;
            ClientPlayerEntity var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var98 = ((Entity)var18).getZ();
            float var100 = var2[0];
            float var102 = var2[1];
            boolean var27 = false;
            float var26 = var102;
            float var25 = var100;
            double var23 = var98;
            double var21 = var93;
            double var19 = var88;
            MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var19, var21, var23, var25, var26, var27
            );
            break;
         case 3:
            ClientPlayerEntity var42 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var86 = ((Entity)var42).getX();
            ClientPlayerEntity var43 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var89 = ((Entity)var43).getY();
            long var44 = 4589175226049939217L;
            var89 += 0.0626;
            ClientPlayerEntity var46 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var10002 = ((Entity)var46).getZ();
            float var10003 = var2[0];
            float var10005 = var2[1] + AntiCheatModule.m$$SffF3bMyZBrql7ZIrTAI7JEOJCVHGBUfDIW4SfQNQPmsy7uJeU4XOvALnAxv8K2NEedLTbcpuwqzElstg3cYUQuVL7l6CZC6f;
            int var49 = (int)(-1056412592L ^ var1 >>> 8);
            float var48 = var10005;
            CriticalsModule var47 = this;
            float var10004 = var47.m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(var48, var49);
            boolean var58 = false;
            float var57 = var10004;
            float var56 = var10003;
            double var54 = var10002;
            double var52 = var89;
            double var50 = var86;
            MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var50, var52, var54, var56, var57, var58
            );
            ClientPlayerEntity var59 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var87 = ((Entity)var59).getX();
            ClientPlayerEntity var60 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            var89 = ((Entity)var60).getY();
            long var61 = 4586718062093245874L;
            var89 += 0.0455;
            ClientPlayerEntity var63 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            var10002 = ((Entity)var63).getZ();
            var10003 = var2[0];
            var10005 = var2[1] - AntiCheatModule.m$$SffF3bMyZBrql7ZIrTAI7JEOJCVHGBUfDIW4SfQNQPmsy7uJeU4XOvALnAxv8K2NEedLTbcpuwqzElstg3cYUQuVL7l6CZC6f;
            int var64 = -18390195;
            int var10006 = (Integer.reverseBytes(var64) ^ var1 - 37) + 43 << 16;
            int var65 = -18390195;
            int var66 = (var10006 | (Integer.reverseBytes(var65) ^ var1 - 37) + 43 >>> 16) ^ -427325788;
            int var69 = Integer.reverse(var66) - 37;
            float var68 = var10005;
            CriticalsModule var67 = this;
            var10004 = var67.m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(var68, var69);
            boolean var78 = false;
            float var77 = var10004;
            float var76 = var10003;
            double var74 = var10002;
            double var72 = var89;
            double var70 = var87;
            MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var70, var72, var74, var76, var77, var78
            );
            this.m$$EDysRuBpghdCQbKt3Sh8OYnMrDk37hSIUW6pbHMt2t1KfQRd9GU7Xrn8z1qVHoE6SD2BmQA7eoGaOLxT7CdKYUaFWMGDpBiZ8 = true;
            break;
         default:
            double[] var10001 = new double[(
                  (-1755751222 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-1755751222 - (protectionSeed ^ var1) ^ var1 + 31) << 19
               )
               ^ -427325812];
            long var79 = 4589168748072235207L;
            var10001[0] = 0.0625101;
            var10001[1] = 0.0;
            double[] var82 = var10001;
            CriticalsModule var81 = this;
            var81.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var82);
      }
   }

   protected boolean m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP(int var1) {
      MioType0042 var2 = this.m$$ujTTGRRdHO9JZv16kL9L0Qka4AoTqD8Xq3bNUL6FaIGTC0pbMPTH9ejcO4p2Ai3BQCH4t7N1K0iMumluEZFuAfatWSNWyoBdJ;
      Boolean var3 = (Boolean)var2.getValue();
      if (var3) {
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ItemStack var10001 = ((LivingEntity)var4).getMainHandStack();
         int var5 = 1288918925;
         int var10002 = (Integer.reverseBytes(var5) ^ var1 - 37) + 43 << 16;
         int var6 = 1288918925;
         int var7 = (var10002 | (Integer.reverseBytes(var6) ^ var1 - 37) + 43 >>> 16) ^ -427325788;
         int var10 = Integer.reverse(var7) - 37;
         ItemStack var9 = var10001;
         CriticalsModule var8 = this;
         if (!var8.m$$at9566VMQjxptDHYYBk1e1hM3W9LzJ3OqTnqvb6PjyhMy6cJCknqHmfHJGLq7Ubn6NoxxWFPl2huKvmesyXkuMyyfGZjsUcDZ(var9, var10)) {
            return false;
         }
      }

      label66: {
         MioType0042 var11 = this.m$$FWyXOl7c56I2Mf1v8oNiW2jvhuXX4QRYs3Hs9ZynVltUmcjr8o1gtTJkHEgNsJTsax54VKYd7ZodsUBJvq6BO9fbgnZE4jywY;
         Boolean var12 = (Boolean)var11.getValue();
         if (!var12) {
            MioType0042 var13 = this.m$$c9XD4dTzDsbgJLxR03JSy2ylKTLOVPxCOa3k3BCkIjh9wTXesaf8DpaPZwdPj7V7MHPPBfrtI0XLMO1qkKyXhi9avcb2YLpwI;
            if (var13.getValue() != CriticalsModule.MioEnum0890.GRIMV3) {
               break label66;
            }
         }

         int var14 = (int)(-1663724447L ^ var1 >>> 8);
         if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var14)) {
            return false;
         }
      }

      MioType0042 var15 = this.m$$c9XD4dTzDsbgJLxR03JSy2ylKTLOVPxCOa3k3BCkIjh9wTXesaf8DpaPZwdPj7V7MHPPBfrtI0XLMO1qkKyXhi9avcb2YLpwI;
      if (var15.getValue() == CriticalsModule.MioEnum0890.GRIMV3) {
         MioType0042 var16 = this.m$$sGdSgaUifYjPw2lSJ2hezHs9yVa1ERB9l51maHD9R43KRZhaGiDE5NyH8D6bDgFhbg7icISR6mi139LtARyXm20kMR9yUj0AJ;
         Boolean var17 = (Boolean)var16.getValue();
         if (var17) {
            ClientPlayerEntity var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var29 = ((Entity)var18).getEyeY();
            int var21 = 433845305 - (427325828 | var1) ^ var1 >>> 1;
            double var19 = var29;
            if (!MioType0340.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var19, var21)) {
               return false;
            }
         }

         ClientPlayerEntity var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((Entity)var22).isOnGround()) {
            int var23 = (-1206077428 ^ var1 >>> 4) - 1709303312 ^ protectionSeed & var1;
            if (MioType0340.m$$aBCyK51FEvgY0kQkc1QfhIf8lO3kStEx0yxyt1GQYvEUhCi9532JEzoKjmKdEtH8PBJhz6ziDXQERoTbUHuNGGtxoXny3BxAi(var23)) {
               return true;
            }
         }

         return false;
      } else {
         MioType0042 var24 = this.m$$c9XD4dTzDsbgJLxR03JSy2ylKTLOVPxCOa3k3BCkIjh9wTXesaf8DpaPZwdPj7V7MHPPBfrtI0XLMO1qkKyXhi9avcb2YLpwI;
         if (var24.getValue() == CriticalsModule.MioEnum0890.GRIM) {
            ClientPlayerEntity var25 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!((Entity)var25).isOnGround()) {
               return true;
            }
         }

         ClientPlayerEntity var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((Entity)var26).isOnGround()
            && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.verticalCollision) {
            ClientPlayerEntity var27 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!((Entity)var27).isInLava()) {
               ClientPlayerEntity var28 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!((Entity)var28).isTouchingWater()) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   public CriticalsModule.MioEnum0890 m$$tn3qOUlrze9I3dIhS9u0kEUKL4AARWSwIgvd7I5nJPj8mHtDkL95ygNaabAKESjADPYQELC3zzqiSAO2deulWxG2GQ63v3NsE(int var1) {
      MioType0042 var2 = this.m$$c9XD4dTzDsbgJLxR03JSy2ylKTLOVPxCOa3k3BCkIjh9wTXesaf8DpaPZwdPj7V7MHPPBfrtI0XLMO1qkKyXhi9avcb2YLpwI;
      return (CriticalsModule.MioEnum0890)var2.getValue();
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(double... var1) {
      for (double var5 : var1) {
         ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var10000 = ((Entity)var7).getX();
         ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var10001 = ((Entity)var8).getY() + var5;
         ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         double var10002 = ((Entity)var9).getZ();
         boolean var16 = false;
         double var14 = var10002;
         double var12 = var10001;
         double var10 = var10000;
         MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10, var12, var14, var16);
      }
   }

   private boolean m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
      PlayerInteractEntityC2SPacket var1, int var2
   ) {
      PlayerInteractEntityC2SPacket var4 = var1;
      if (MioType0927.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var4)
         == MioType0927.MioEnum0928.ATTACK) {
         int var6 = 1609698649 - (427325828 | var2) ^ var2 >>> 1;
         CriticalsModule var5 = this;
         if (var5.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP(var6)) {
            PlayerInteractEntityC2SPacket var7 = var1;
            Entity var3 = MioType0927.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7);
            AuraModule var8 = (AuraModule)NativeBridge.module(AuraModule.class);
            if (var8.isToggled()
               && ((AuraModule)NativeBridge.module(AuraModule.class)).m$$JlvOp4kDpvLBz3AOXfCvyqCV80qapW6iAXcxuAsi8A6umkvMrFs7b2GWF0K1jqUJwUBaU0jSsSYphxyjnjPrpTdJizhLkPias
               )
             {
               MioType0042 var9 = this.m$$c9XD4dTzDsbgJLxR03JSy2ylKTLOVPxCOa3k3BCkIjh9wTXesaf8DpaPZwdPj7V7MHPPBfrtI0XLMO1qkKyXhi9avcb2YLpwI;
               if (var9.getValue() != CriticalsModule.MioEnum0890.GRIM) {
                  return false;
               }
            }

            if (var3 != null) {
               Entity var10 = var3;
               if (var10.isAlive() && !(var3 instanceof EndCrystalEntity)) {
                  return true;
               }
            }

            return false;
         }
      }

      return false;
   }

   private boolean m$$at9566VMQjxptDHYYBk1e1hM3W9LzJ3OqTnqvb6PjyhMy6cJCknqHmfHJGLq7Ubn6NoxxWFPl2huKvmesyXkuMyyfGZjsUcDZ(ItemStack var1, int var2) {
      Item var4 = Items.MACE;
      ItemStack var3 = var1;
      if (var3.isOf(var4)) {
         return true;
      }

      int var6 = (6305499 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2);
      ItemStack var5 = var1;
      if (!MioType0373.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var5, var6)) {
         int var8 = (int)(1496354434L ^ var2 >>> 8);
         ItemStack var7 = var1;
         if (!MioType0373.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var7, var8)) {
            int var10 = (170243217 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2);
            ItemStack var9 = var1;
            if (!MioType0373.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var9, var10)) {
               return false;
            }
         }
      }

      return true;
   }

   private float m$$3STTeRjKLi1SjP0xPr0tYLGIJ0Nzy4Si4QZIJpj3WLnR33Y8mvOYlodsxAmmCH2vZMw5HNemtWTRyq5SAYgkz2AAHpu5ycmkp(float var1, int var2) {
      float var10001 = -MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
      float var5 = MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
      float var4 = var10001;
      float var3 = var1;
      return Math.clamp(var3, var4, var5);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00e5o\u0010XM\u0088\u00cdZ\u009a\u00bb\u00a8#Xu<t\u00f3\u00c4NT\u0013k4\u000b\u00ceL@\u00ack\u00f8\u00e3U\u009bz\u0094",
         "\u008d\u00b2\u00f3\u001eSZO(\u00d7"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -8605410497825727025L,
         4163523200060102321L,
         -5885359760719641617L,
         1253892063285916630L,
         -51992709707867833L,
         5316630991442222156L,
         -443149512682630872L,
         2155368204944525397L,
         373865747910622325L,
         7730524018059215536L,
         1898210869440568611L,
         -6144590026030068741L,
         -4224176457757942659L,
         6786438605907577849L,
         5226769369862281369L,
         5098468289861156720L,
         -661828766750524519L,
         -2734652246641233252L,
         -7189534785614441592L,
         -7145860909127062686L,
         7805081529609352474L,
         2963958147916100096L,
         -1831917520637118830L,
         8422403571937731762L,
         3773074692859248141L,
         -4194217723798621280L,
         3380695131491362005L,
         -4146469506019546676L,
         6215533635597711390L,
         -6025805665306485737L,
         -3854691419905453427L,
         -6879357457413372095L,
         -7846633360104248265L,
         8592441836332085483L,
         -1884904067439535735L,
         -7983496830678421752L,
         -4739298419287684684L,
         8917439782704164614L,
         5421098963059252067L,
         4560267236116801049L,
         -3679405179239853439L,
         8011225625226681568L,
         -8779118314657620350L,
         -5946220930646479897L,
         -2296820341514393318L,
         558174382994560944L,
         -4217687363034551943L,
         -7767822729336221988L,
         -1139642000350012480L,
         2411223683864269432L,
         -977608312592338850L,
         -2187542412639090883L,
         3609279851961749526L,
         4828383557185183159L,
         8883732079848673976L,
         -6291210520713391267L,
         1913697335341506948L,
         2770129210928559955L,
         432541649703219510L,
         -1227625102387230902L,
         5918437613485499249L,
         -4300975507013065153L,
         4904994860401226113L,
         -8790353555282893003L,
         3728385222233250590L,
         -8760535052646686662L,
         1674792825942204082L,
         -8804642248584797790L,
         -5211879322968076484L,
         -5719852454031520548L,
         5928535712768150562L,
         1230173064295910919L,
         8088226726689853373L,
         -4931139356913805330L,
         -6702309953741416758L,
         -3887671985554076002L,
         -8723551810273060638L
      };
      g = var2;
      Integer[] var3 = new Integer[77];
      h = var3;
      long[] var4 = new long[]{
         4768225605789426193L,
         4106808842145533210L,
         9201822161254848577L,
         8052162977269877084L,
         4704218828854909329L,
         6771159280068536877L,
         4031136943814520703L,
         1981001706979458476L,
         8318449372611663909L,
         7969931077067006010L,
         1562861716254620381L,
         3135027672408716227L,
         -5179308754874011898L,
         8721835824529235711L,
         3785146110764086822L
      };
      i = var4;
      Long[] var5 = new Long[15];
      j = var5;
      Object[] var6 = new Object[]{
         "\u000b$J?\u0005k\u000b$]c\td\u0011o]}\tq\u0016\u001e\u000f#Q5",
         boolean.class,
         "1I\u0015\f>C?@R\u00049XrA\u001fE\u0001\u0014\u001a@p\n?Uk\u001c\r\u0013=v\u0019A\u000e#>\u001clYL\f\u0010c8vO\f.d\u0013[U$%z;e~T\u0002F\u0018]\fW.k\u001fMp+=_\u001aBZR/`\u001dkiP\u0011T(No\u0019&K7vl63A\fa|\u0016\u0002i%E\u0003 0]8o\u000e3<",
         int.class,
         "EQVocwKX\u0011gdl\u0006Y\\&KH\u001b\u0005:Dbzz\f6G:{Fc\u0001jd+]\r\fN]{dX\u001aPnt\u001d\\34pVFX\u001cz>Lk[\u001ap?.c[\u0000fds`y6Pdm\u0010\u0001\te@-K\u007fOR?(YgOHIh\u0010u\u0017CXkp@\u0015Ao,\u001fX@TR",
         "4qV64\u0017:x\u0011>3\fwy\\\u007f\n\u0019mF1\u000f\u0017M<r*,l!\u000bBJb\u001378MA\u0002\u001bK\u0000z@\u001530.} n1\u00134m\u001f\f%\u0015iN m\u0014\u0001\u001cx\"\b';(aI\u001d\u000f\u001e\u0012DN\u0011\u001f<?$/\u000b\u0014>nFN\u0016e\u0001\u0012Q-=\u001e( f0**\u001a*--*\f",
         "33N\u0007M033Y[A?)xYEA*.\t\b\u0011\u0012m",
         "\u0003\u0003{t,\b\r\n<|+\u0013@\u000bq=\u0012\u0006Z4\u001cM\u000fR\u000b\u0000\u0007nt><0g \u000b(\u000f?l@\u0003T7\bmW+/\u0019\u000f\r,)\f\u0003\u001f2N=\n^<\r/\f\u001e+\n\u000fJ?$\u001f\u0013d_\u0017\u0001%6cS\u0007#\bV\u0002I\f!Y4cT}\u001e%#\u0000\u007f\u00067\u0017\u0014\u001dh2\u0005\u001d_\u0000h\u0014C\u0003BqM\r>\r<`w\u0011\t\u0007\u000e>x-\u000e\u001b \fH(#\u001c23- \u0012\\\"\u0016H1#\u0000\u00164i2&-\u0001\u0018hv\u000e\u001a\u0013\u000f)0V\u0019\u0005\u000f \u0012\n#%\fSu4\u001aQ p\u0012\u0005\u000b)\u0006`\u0014??48W&\f4\u0015\u0018v\u0014\u0013=\u0000#jrP $<T",
         "\u0012-$G<x\u001c$cO;cQ%.\u000ee@1\u0012~pfv:\"3]f.MzbA\u0019m\u00158^d\u0003xL\rBm\u001dg\r/yd&~\u0006\u0005FI<Z%8a_\u000fyG :Ya\u007f;$8{4B\u000b\u001cL\u001e\u0014|0+nZ\u0013%%\u001bRo\rG6\u00103l\u001c\\0p<M$o\u0012'mc1",
         "\r\u0015\u0006\u001f\bs\u0006\u001a\u0017Pi}\r\u0011\u0013\n",
         "H4{T:!F=<\\=:\u000b<q\u001d\t\u0016m\u0002\u0000J!{i\u001d'\u000f\t\"t\u0003;\u000e\u0006\n\u007f\u0010#\n%&\u007f(\u0014Jc\toe\u0011@\u0014-C&\u0012@7\u001eP\u001dmc\u0002\u0014\u007f\u001fm\u007f`\u0018\u001d\u0018\u0005\n`\f_'lR\u0010\u0016b\u0005\u0004Za\u0014W\u001f\rP0>\\\u000b\u0012]79h!4H9>k\u00179T\n",
         double.class,
         float.class,
         void.class,
         "^\nw*J\u0003P\u00030\"M\u0018\u001d\u0002}c\u0013\u001cW+=ra;\\\u0001\u0000\u000eaT\u007fW\t\u000bP#f\u0005\t!\u0010>\u000474\u0000W_G?3\u007fe\u0016y()\u001el*\\%`,\u0011Ze'8*H\u000f{\u0003.%D\u000fG\\\u0003\u0003R9{\u001a\u000f1\u0012\u001dz\u001b\u0003\u0016Q\u0019P,`p\u0012&v.\u0018tw\u0001~\u0017\u00117m",
         "H`8,\bFH`/p\u0004IR+/n\u0004\\UZ{6S",
         "'0aR\u0003()9&Z\u00043d8k\u001b<\u007f\f9\u0004T\u0002>}eyM\u0000\u001d\u000f8z}\u0003wz 8R-\b.\u000f;R\u0013\u000f\u0005\"!z\u0018\u0011-\u001c\n\n?-\u000e$x\t\u0013\u0000\t4\u0004u\u00004\f;.\f\u0012\u000b\u000b\u0012\u001d\u000e,?>7\u001bG\u001b !\u000f\u0018h\u000e*\u001a\u0018\bH?\u00023<w~\r6.\u0016zm\u0001c'qkk\"\u001e)\u000fzQ>)#=$^\u0002.?\u0013\u0016n\u0007\u00038\u0001)\u000b\u000f2x\u0011\fn\u001e\u0003$%.O\u001d\u0006\t2\u0002NY.> \u0015\u000f\u001fv=6\u0015\u0006=*\u0007\u0016\u0016uZ\u0014>b:V=%/\u001a\u001cF;\u001f\u001b\u0007\"q\t,\u0010&\u0002P;3\u001939L]p\u0004\u0017&r",
         "vQ\f8n{}^\u001dw\tyhU\u001d<2",
         "\r\u000bM\t7\u001d\u0003\u0002\n\u00010\u0006N\u0003G@\u0013G\u001a(+3n 7!\u0014\u0002\u001a>\u000e[Z\r\u00115/Z!=&'#Y\r\u0000\u0011A\u0018[\u0013\u0003:\u0015Y\u0003',\u00136\b\r!\u0015\u000e@(\u0000\u0010\u0015$\u0014\u0005;W\fi8\"\u00194\u00026(S\u000f,V\n1U\r\u0002'\u001b\u001f-\u001b''\u0010K\n\u0000+\b(;1&5\u000f\u001b",
         "r\u001b",
         ":J",
         "+\\evsw St9\u0019t4_\u007fr",
         long.class,
         "-\u001fe\u0004U9#\u0016\"\fR\"n\u0017oM\u007f\u001a\u0014<:]\u0004\u0001\"0#\u001c\u000f5\b*\t9d\u00101<2[N\u0000w\n,\"vg&/3>r:9K&\u0005h\u0003\u00119\f%P\u000f\u001a\u0002\u007f\nOf&\u00032?X\u001d\u0016,?\u001a\u000f\u00119\u000f\r#u!6\u001e 9k%\u000e0/\rO\u001f\f\u001b?Zd:%/3Y\r",
         "1s\u001a=}M1s\raqB+8\r\u007fqW,I_%%\u0013",
         "d5\u0003x\u0012\u0004j<Dp\u0015\u001f'=\t1J&_\"\u001ep11n\bYX-\u0001hhyW+]j8oL\t\u0013Jgl,>\u0011L4{f\u0016\u0007|\u0005xP\u001d\r;dh%\u0015\u001aeaNf\u0017\\xdyYN){\u001d\u001a}\t<@aIl<\u001fE\u0015}g\u0002,^\u001c_G\u0016\u000f?4@P\u0014\u0003MhU\"\u0012",
         "[\t=cV\u0019[\t*?Z\u0016AB*!Z\u0003F3z|\u000b",
         "S]\u0015\u0007\u0007}XR\u0004H{dWR\u0002\u0004Et",
         "\\>/R\u0016hR7hZ\u0011s\u001f6%\u001b\fhf:vZ\u001c?\u00003wh)0_\u000bUK\nFskeF\bK\t)rI\u0013bX\u00130O\u00164}\u0019V]6i\u0000bg\fNMX(Q~(kb\"[L\u000fU_9LX\u0012fhj2\u0007'0\u0007\u0015G\u000e'6h*Ts\u0005uY\u0016tK\nS\u000593YG",
         "\u0001\u0014\u001f@V.\u0001\u0014\b\u001cZ!\u001b_\b\u0002Z4\u001c.Y[\u0002q",
         "\u001eL4\u001eA=\u0015C%Q->\u001bA'\u001e\u0001",
         "\u0018>\u0014UD\u0001\u0018>\u0003\tH\u000e\u0002u\u0003\u0017H\u001b\u0005\u0004QL\u0010Q",
         "d0@hEYj9\u0007`BB'8J!osc8\u001f2fuL>\nSCCM0=v\u001ed_b\b2NtM\u0011\u0000BkUl/60uO}a\bDTNj#\u0018Gu@A\u0000#_K\\~&+HKg1\u001a\\@^\u0003z77Dgln7\u0003\u007fuQyf#={a|`\u0001Ved\u007f=\u0016aZ",
         "V\u0018>phtX\u0011yxoo\u0015\u001049[S\tMwJk\u007fC\br^Nm\u000f4!)PPbOChf^WIrp1(K1(McvQ3Fw@cU\u001cAVEa\r\u001a{|PPi;E%jou7Q.MiU9\u007fzK\\c;iVi_H\u0017^lyYN2\u007fvIX_4)(R",
         "`Lz\bVvkCkG5{~E",
         "L$Edb'B-\u0002le<\u000f,O-N\u000bV\u0004\u000ee@~n,.:g\u000fN%:oEp\u0017\u0006\u000fbr\u0019Sv\u001c}>&C2\u0003_B\ro'\rNI\u0007cv\u001ecI\u0007y\u0005\fcj\u001bR ?NJ\u001fd6\u00021F\u0001p#\u0000HA\u007f\u0013&\u0003_=\u0011U\u0011!el.\u0015\u0014\\DG-ux.DJ",
         "w\"@V\u000b\fy+\u0007^\f\u00174*J\u001f&1n\u0000\u0002s\u0000\ru\b\\}7Vo\u0001;\u000f\u0011!K$X|[QN?-\b\u0007\u0004nv\u0001rZ1H\u0017#]\u0004V`*\"|\u000eV})\tX\u001b\u0017T\n(z;\u0016v\f\u000b_\u0007\u0014\\\u001f$W\u000f9s,\u000b|T5p0\u0018_\n+L\u0016'A0\f($]lT",
         "5\u0018qZXj5\u0018f\u0006Te/Sf\u0018Tp(\"4C\f1",
         ">q`5\u001eo yzzVo:sb=_tz@d1Ts7qb1",
         "_Z+\u001cM$TU:S%$ZZ)",
         "3\u0000K\f238\u000fZCO++\bS\n",
         "9bf6\u0014\u001397+F\u0012\u0001,f1* Q`>kFN\u0007kwg4\u0012\u001c5hV",
         "(\boa\tPsQ(|{Y/N1~\u0017kx\tj#C<}K8$\nP\"\u0002-\"{",
         "!s=\u000eGf;#3^)v&3D\fLtK4n^D#$\"gU\u0012\u0019",
         ":3\u001d}8~g0\u0017c\u0003e/b.*;Lc\u0013>uN~xs\u001c[qFG\u0016#~xK`?\b+3M?4'vhOyq8xF~^\u0004: fY=\u0005\u000e fgF\u0011 uobh,\u0014Q~aA?\u0018ALQ|4Tx]DY\r\u0019GmO\\\b\u0004Rx_c<]]MXb,=\u001b9zi3\u0007\u007f<c2\"e\"h;r\u007f\u0017~semN",
         "bQf\u0010\u0004\u007ft\r:\u000f{o~\u0014L\u0014\u0007uD\u000fH\u0011\u001cgdh<\u000f\u0011sz\f9\u0016Jb\u0018XcM@1v\u0014dM\u001f\u000e",
         "`u\u001bd\f&=8\u001b-g: \u0015\ry\b?6%j/\f`*x\u0018s\u0017>5I",
         "RP%\tn\"NQ>S\u0007-\u001e\f\u0015gw\u0018kbnLH\nX\\eL_%Qa\u0002q]-Y^fvB\u0011[|>U@2\u000fmcr@\f|}9MD&R\u001ecjV\rXCaF?*Qi2Q:\fxY\u0018r}#Bz6qg:q\u001a`Pw%^M?~csB\u001d<Xl#[\u0011&7>#\tQnEb8WN_",
         "4D>z\u0010g.\u00140*~\u007f$\u0014`w\u0017|^B{{\u0003z:Gb \u0012\u0018",
         "5\n;k.:m\t(w\u0011\u0002\u0016\f\u0016Cp;=\u0017zH,i,4\u0018V.\t\u000b\u0013#itho4 ``h\u000b4}rX\u000b#*\u0017/n\t\u001b9.yl4\u0010J-._=\u001c\u0013\bh]*\u000b\u001b\u001aNI+\r$vXU5\u0012K%hc>n7 OA\u0016<M\u0016IQ;\u001837+Q 28\u0007\u0012\u007f c\u0011 wij3HG(k:/\u0016#-ra>t",
         "$?I\u001e\u0010U\u007ff\u000e\u0003b\\#y\u0017\u0001\u000enu;K[^9~`O]]W2gO\u0002b",
         "\u0007sY\re\u0000\\*\u001e\u0010\u0017\t\u00005\u0007\u0012{;PvVD\u0017U\u0006r\u0016De\t\u001d,\tu",
         ")i\u000b4B&z>_n}%f|/)#{#0\u000elD}%7\u000632\u000103#!/$\u0016\u0012\u0000\u001d##\u0012:\u0000\u000fL88!\u0003\u0001'yr. .Mz#\u0014\b\u0013$+rmX>:\u0004\u0013\u0013\u000b\u0015\u0001\u0019#\n(/L\u0018\u0001h\u0003\u0016\u0007\u0007)3\u001e;\u001b\r\u0012:)k\u0005\u000e8585\u001cy8\u0001.Q\u001e*.7\u001e+\u001b-);b",
         "VJ\u0019C\u0005rL\tF\u0019nwQI\u0012\b\u0015`<\r\u0005\u0018\u0013oX\b\u001cC\u0002\r\u0006M\u0015\u000f\fi\u0003TN\u001en",
         "\u00044u\u007f\u0013SPl'#h\tC{)g'! \bys!\u0011!g\b^\u0016\\#o\u0015y\u0007V%\u00177\"*3V19KS\"_&\u0003b\u0012)2\u00157+U+>\u0006\u001a`X\u0017+\u001e:K\b/\u0013j.t3]\u0013>\be4\u0007.\u0015'C13(\u0017\u000fx,\u0002)\u0014'b\u0014)\u0006\u0016\u0000A\u000eS^n\"\u001a\u0001\b_'&e\u0001]\u0012W\u007f`\u0002\u0011\r3zyY\u0000o;'w\u0005\u0016\f6/z\u000bl",
         "NAg6w1\u0013Bm(L*[\u0010$\u000b\u0010\u0013\u001af}\u0013\b.Ng}\bt?/F',\u001d\u000b8}]h\n=\u0006\u0000D1p\u0016%}](.t(xy\nwt&\fz.\u000b\u001e\u0013[s+<\u0006\u0012YT\u0010v1%y`m\f\t\u001aYc\u000f\u0010\u0015\u0006E\"\u000b\u0005\u001e\u0018_mj\u0005\u00067Dbm=$\u0012_gP|*O\u0007 >0-OX\u001fj6%\n^{o/~\u001b</5ttHRc2t+w",
         "(]s\u0019e^\u007f\u000efS\u0014^k\u001ahho\u0000\u001ak`f]I\fI|J$~&I]xnp8h}Lp\\v{Cqn~ \b0\u0017U^\u001aQco/`\u001fk|L+j#KaZ[Cz\u0006E\u0012kr;M{h_t{myWZC)\\dJZy\u0003uMtvuvJY\u0018wI\u0016l1({\\*QfU~\u0001<\u000b\u0001\u0012nQ:Te\u0017w\n+68C/JvDdXqUG",
         "nc\b\f\u000e83`\u0002\u00125#{2\u0010!K\u0002\u0016\u007f\"R\u0004\u0000\u001dZN8R\u007f\u000epJ\u0017\n+4b\u0015QO\u0000\u0018@,3\u000b;/LL\u0017\u007f\u00178.>\b\\\u000f\u0011a<\u0012v \u0006`1*\b&n@JZD;\u0015B\u000f\u0001\n\u0006\u0011L@TW\u0000\u0007W6 G\n\u0013B\u0001\fd#\bwO/V\b&{\u001aj\u000f<=c\u0012\u000e\n%frp[\b}m\"J\b\b8=\u001e",
         "+\u0007ZC\u001d\u0005'R^\\s\naA^h\u0002V\u001f\u0016|\u0019B_(=fZ\u0017=\u0016\u0011\u001eIM\r\u0002\r\u0014H/\u000b \u000b\u001c^/\u0015\u0003(ANC \u00136OX\n%\u0016<Tg\u0001.<#@\u0013#\u001e\u001f\u0015K`\u00114-\u0006N@\u0014/\u0013\u0015@Y2!\b\u0014GL\u001dWu3UY)6=\u000f\u0015\u0018\u001a>\u0000\tc#I\u0015'\u0010GGL\f|\u0001%\u001a\u0018T<\\WF\u0003\n#m",
         "=oR?m i7\u0012j\u000f4n.pik&nR\u0010g?1l0\u00168m<\u0003",
         "\"s\u0000ZK\u0000&n\u0013P3\u0007583ub\tK)\tiU\u0003yw\u0006UR\u001fWE6P\u007f\u0018EzSXNXU_6I\u007f\u0004a}\u0017Jz)vQ\u0016\u000eR\u001edFWH\n\u001drF^jV'RE-\rh\u001e&i\u000ejY\u000f^O\u001elc;Cq)^P0bQ\blO9wj\u0014\n\f$Su*5\u000f\t%s\u001eMP\u0013'ro\\WRiw\u0010\\\u0002\u001f\u0019",
         "D-\u007f;wl\u0012\"b'\u001alF6e9\u001a7Gg;~t{@gdA*b\u001ad?/fe\u001a;\u0000q\u007f?\u0019`n=x?F_0$\"<\u001d1|#\"c\"",
         "\u0005EHcX[\u001f\u0006\u001793^\u0002FC(HI%IR?H$UBD/Q@P[\u001f>3\u001e\u0015RS0W\u001b\f\tBR",
         "#\u001aJ@\r\f?J\fE3\u0003wZ8ri\u00045\u000e\u001fdR\n%2\tfv)<3\u000fR]\u000be\u00199\u0004\u0002\u00057\u001b\u0001dX\u001fb\u0006MKY\u000f M\u001eKl\u0004\u0018$\u001eeB\"`-IC\u007f$5\u0018\u000b\u0004c$\u001dN3pb_\u001f1\u001cfr!a:\niO\u0006b\u0010\u0017Yn!<\u001dO}z\n=\u0015N;W\u001ck\u000fOPZ\u001bjLs\u0001I\f&\u0014\u0017\u0004PW7vJP\b\u0017j\u0004\u0016KV\b[",
         "(m.gMe4=hbsj|-wx4~6m{L!Lm\\E{H2\u00128fg\u0016pi{'l-@`dzBNJ.;IF1E\u0002MW[KK\u0001_\\ \u001d5.8'u*a=>,v!i99Z'<H7yhPJ]\tyJe\u0018B\u001d<Yq\u0002m0ekm3t\u0015F)\u001c\u0017u`x+w\u001ara;\u0017&\te-cs#\u0010><\u0001.wH~asrl\u0016aP",
         "_Cfr{{[At&\tk\\J|t`geD|dd\u0001\u0002F#h8s^]}w\t",
         "sL\u000e\n~:'\u0014N_\u001c$a]\u0002\bE\u0001q5IUz,<@\u000bXE.\u0011\u000b\u0010j[0!34vc\u0002\u0006)0ts\u001c<A*tZ\u0001\u0001\t\u0010\fM\u0005u+Mlm\u001b,\r?gu{\u001c\b7n-\u0003\u0011JBQ$ (\rNKf$wK>Q[+\u0011\u0000CSU\u001d\u0010H\u0010Nq}\u0001>\t5fy)M\u0019\u0005sx1\u001er\u000ff+0\u0013\u0016\n\u007fp!qC\b'{qK\u0010\bb+M",
         "!#\u001c\u0011Jdf8\u001d\t(s2d$4y}Lu\u001e(Nw~+\u0011\u0014IkP\u0019!\u0011dlB&D\u0019U,R\u0003!\bdpf!\u0000\u000ba]q\r\u0001OIjc\u001a@\t\u0011iu\u001aI+MSU\u0019:Lsj!5\u0019+B{Y\u0013\t-xOD->\u001fKDe\r\u001f-TMp6\u0003K\u0017PT)=t\u0017owu\t\u0018H&bsxKQ\u007f#9\u0014\u0014\u0018j%HG\rA+o$\u0018DT-\u001ex\u001dL\u0013)p4\u001aLL\u0016.-@O\u0017xb*@\u0010(/us\tEZsn-\u0016t\u0019+%rDNJ+`\"x",
         ")'\"c5Jr~e~GC.a||+q}% $GB9-e',O>,&\u001b",
         "\u0014<{xn:^vr-W8\tj~}5\u0006B/C:<\"B,&\t9\u000fXz':l\u0013f6]t>>e\u0017G\u00038\u0018{\u0006ixj3A~[\b\u0017:k|V\u0003:\u0010O<!\u0007%\u000fL\u001eY\n0?c\u0002z\u0016\u000b/@\u001b~\u0018\u0019\u0000j}|\"l:U P.m\u0004\u0014\u0001`\tn,H8JDm'O;y h>\u0014*\u001b-3mU%d-f %",
         "\u000e\u001c<B+:S\u001f6\\\u0010!\u001bM-X!y\t_\u001aaI&G\u00198hP\u0015f+'\u001d}}W$\u007f{!\u0000E#\u007fci\u0018Q\u0018:N.\u001cU\u0010$aaz\\#\u000fGv=w\u0004*dR\u000bs\u0018{yz\"\t'#T`\u001by9 \u001ep9t\u001f!Ik5g\u00029aa5Y.\u0016Fk\u0019\\-\u0016$t>\u0007\u0018xOy9\u0006[D\u001ej.J\u0003 \u001bsu[a}O+5\u0006\u0013!Tu*7",
         "{7J\tYM&4@\u0017bVnfBR;s~\u000e\t\u000f\u0004^3{K\u0002;\\\u001e0P0%B.\bt,\u001dp\t\u0012p.\rn3zj.$s\u000e2PV3wz\u0010\r6\u0013i#6\u007f=\u000b\t\u00133w4Sq\u001eq\u0002\u000bZR'6\u000e\u0011\u0018Vxp~\u000b%Y\u001e;\u0003\t+o\u001fsP\u0014\u000f\u000f\u000e\u0005Io^X~-C\u0017\u0001B|,2U\u0018Y?(VP\u0001\u0002.J\u000b\u0004YBs8W\u001f\u0007]B",
         "\u0018]K&\u0007PC\u0004\f;uY\u001f\u001b\u00159\u0019kIYIcH<B\u0002MeJR\u000e\u0005M:u",
         "\u0014\u0015d>Y5\u0012I ; *]]7\u0014k>2Lg\u0010m1\u001e f=y,\u001aH\u00070@\u000e\u001fA:\u0019\u001b,*\r\u0013.\u0018>\u0001\u0000\"go\u0016 \u000f\u0013\u0003@\u0004\u0010@ce\u001a\r<\u00039\u001dB*2\u001d\u0013\"`\u007f);\u001c>Rq\u0003\u0010\u0012\u000ey\u0002+\u0016\u00024}\u000f\f7\u0011\u0011\\?\u0016!8/\u001b\u0005\u00018?^\u001a5\u001b\f<:\u001f,@\u001d^gKt\u0000@,;P*\u001fq",
         "Q5\u0012C*eU(\u0001IRbF~\u0007]5{&\n8^\u0010_\u0010\u000f;rh:3\b\u0002E\fv3>\u0002m\rh\u0000>!n,;\u0006\u0018\u001ce\u0018W\u00112F}*l\u0005\u001c\u0012H.y(2\u0018Uo},.@\u0017/=\u0016\nGs*J\u0012)Gc\u0016|\u0000.\u0018A<M.; \u0016\u0017VWm\u0010W?i\u001b\u001f/,nlV5\fT1vT4}\u0011k<\b7\u0013E,\u007f\u0013R",
         "\u0004\u001e\u007f+\\\u000b_G86.\u0002\u0003X!4B0T\u001fzj\u001egQ](n_\u000b\u000e\u0014=h.",
         "m\u000fC7n\u0007i\bPwPS|\u0005V0,S\f\nQ4/\u0003nU\u0002-;>=U\u0006wl\u0004nUC'P",
         "kmWWCJfjV\u0014\u007fDbk\u0007I\u0013v4.Z\u0011C!v(WS\u0005\u0011>,\u001a\u0013\u007f\u0018d,\u0016\u001f\rD\u007fr\t.",
         ";3k..=`j,3\\4<u510\u0006l6jo\\h:2$g.4!l;V",
         ";NOa\u001b#=\u0012\u000bdb<r\u0006\u0015e%(8F\u0019Q0\u001acw'fYd\u001c\u0013\u0004z\u0007&gPEq<\u0016nO\u0018__\u001c \u0010+[ \u0013\ff5FZ\u001d\u000ft>=\fc \u0013Eh;73\u0015Nk0?7\u00128:-\u001e9R\nM[\u000b\u0007R(x\t\u0014\u0013\u0017;l\u0013;>N\tp\"\"\u001bmK\u0001] 7\u0017\u0004m\u0002i\"\u0011u;\u00183#H\u0011>\u0001h2*LjY(oX\u0010q\u00077^",
         "B\u0016[d!\u0010\u001a\u0015Hx\u001e\u001c^\rz`A<XT\u007fWB#f\u0001@Pp&t\u0015IdB6y4FAl#L/}E]\"\u001c'B,r\u0019h\u0002^C|\u001a\u001a\u000f\u001c\\A%\u001d/\u0018WC\u0019APL[p*~\u0004\u001bE#\u0001o\u0016Yo'Fk\u0003cPz5_\u0015xor\u0010d3iPd\u0000^\fU\u001d \u001d\u0015\u0002H\u007f&BG\u000f',#A\u001fT\u001d\u007f#\u0004Oh",
         "MYhaw\b\u0016\u0000/|\u0005\u0001J\u001f6~i3\u0018Yi&\u0005\rCS&zz\r\u0016\u001eV(8_\u001d_l{8\u001aMc",
         "|LW\u000b\u0016s!O]\u0015-hi\u001dU\u001cJq\tij\u001foU?li3\u00170\u001ckP\u0004s|\u001c]P,rb/]s/S1){N$g]>Q\u0014<Uf*\u007f@\tQs\u0007QJ\u0014\u0010w\u0003M\u0012VP79i\u00152U@=J\u0015\"iv/MJ\u0000CG\u0001XrWh\\x\u000eB\u0016@c4|}m@7=\u000bH\\Tw J/\\\u00106\u007f\r\u0015\u000f\u0010s/1",
         "Pzn\u0000\u0013<\u000b#)\u001da5W<0\u001f\r\u0007\u0000{kA^P\u000599E\u0010<Zp,Ca",
         "1~b\u0001q-\"99\r\u0012+8 k,s3$\u001ac*u25\"if|?n#c\u0003ju>z\u0004Yk&b7h\u0006\"3dF",
         "%Vj\u001c\u0013q9\u0006,\u0019-~q\u0016=Zme,fn\u0018ou=\u0003\"\u0006qR$S*!\u001df\u0018v8\u001ftX\u0013V\u001fZr%\u001fG8\u001a\u0016W\r\u0005m\u001e\u0013@&g1!ky\u0001y\u0019\u0006lCfZ6)\u0017Z\u0007a*[\u0015Pez\b\brz\u0011f7\u0019`%\u001dP\f\u001cOx%D1%splX2gIamCo\fDfl\u0000S]Wq X7XN*1:j\f\u0016jlH6\u0017Hu]",
         "f03\u000eb;=it\u0013\u00102avm\u0011|\u000066=L W5a6\u0007!%izh\u0018\u0010",
         "i\u0002yx|\u00112[>e\u000e\u0018nD'gb*9\u0003|:7}<A.=\u007f\u0011c\b;;\u000e",
         "*7\u001aNl\u000bm,\u001bV\u000e\u001c9p\"k_\u0012Ga\u0018wh\u0018u?\u0017Ko\u0004[\r'NB\u0003I2BFsCY\u0017'WB\u001fm5\u0006TG2z\u0019\u0007\u0010o\u0005h\u000eFV7\u0006~\u000eOtk<^\r<\u0013U\u0005*!\u001ftd\u0014R\u0007\u000fr^ O98@m+n\u0019\u0019rr\"{\"\u0005\u00141?_=;+1\u0000|a\u000fGnIig~\u0014w\u0010(-\u0012K>\u0005.\\ARgDd0\u001e\u001brB\u0015e\u0015\u0010\u007fHg9\u000eN`y$aE\u00112Cwa\u0000A\u000e"
      };
      m = var6;
      String[] var7 = new String[89];
      var7[1] = "java/lang/Boolean";
      var7[3] = "java/lang/Integer";
      var7[11] = "java/lang/Double";
      var7[12] = "java/lang/Float";
      var7[13] = "java/lang/Void";
      var7[22] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Criticals";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Turns your hits into critical ones.";
   }

   public enum MioEnum0890 implements MioContract1193 {
      PACKET("Packet"),
      NCP("NCP"),
      GRIM("Grim"),
      GRIMV3("2b2t");

      private final String m$$QjxQtt2hrl8Eu3DldPJFf5lph3AOvngJWTCdK7wByGvPV8dsseWbyU2pl9DwKBR4u2JA54ZOoLI1j75nYVctw90NZYxYkf20n;

      MioEnum0890(String var3) {
         this.m$$QjxQtt2hrl8Eu3DldPJFf5lph3AOvngJWTCdK7wByGvPV8dsseWbyU2pl9DwKBR4u2JA54ZOoLI1j75nYVctw90NZYxYkf20n = var3;
      }

      @Override
      public String getName() {
         return this.m$$QjxQtt2hrl8Eu3DldPJFf5lph3AOvngJWTCdK7wByGvPV8dsseWbyU2pl9DwKBR4u2JA54ZOoLI1j75nYVctw90NZYxYkf20n;
      }

      // $VF: synthetic method
      private static CriticalsModule.MioEnum0890[] m$$Qkt3F2HW9lHpGyztIkA1JOM7SqwJ6vTDPxoZMjEcwNR8xGdwefJwxXDO8m8tp1wUimgD2JwIQynyJYIhLqrlWHUzOvtu5uRmr() {
         return new CriticalsModule.MioEnum0890[]{PACKET, NCP, GRIM, GRIMV3};
      }
   }
}
