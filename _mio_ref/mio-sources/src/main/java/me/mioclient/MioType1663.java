package me.mioclient;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Random;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Direction.Axis;
import net.minecraft.util.math.Direction.AxisDirection;

public final class MioType1663 implements MioContract1416 {
   private static int protectionSeed = 965043088;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   private MioType1663() {
   }

   public static double m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(double var0, int var2) {
      long var3 = 4611686018427387904L;
      double var5 = var0 * 2.0;
      double var10000 = Math.round(var5);
      long var7 = 4611686018427387904L;
      return var10000 / 2.0;
   }

   public static double m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(double var0, int var2) {
      if (var2 < 0) {
         throw new IllegalArgumentException();
      }

      double var4 = var0;
      BigDecimal var3 = BigDecimal.valueOf(var4);
      RoundingMode var8 = RoundingMode.FLOOR;
      int var7 = var2;
      BigDecimal var6 = var3;
      var3 = var6.setScale(var7, var8);
      BigDecimal var9 = var3;
      return var9.doubleValue();
   }

   public static float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(float var0, int var1) {
      if (var1 < 0) {
         throw new IllegalArgumentException();
      }

      double var3 = var0;
      BigDecimal var2 = BigDecimal.valueOf(var3);
      RoundingMode var7 = RoundingMode.FLOOR;
      int var6 = var1;
      BigDecimal var5 = var2;
      var2 = var5.setScale(var6, var7);
      BigDecimal var8 = var2;
      return var8.floatValue();
   }

   public static float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(float var0, float var1) {
      Random var2 = new Random();
      return var0 + var2.nextFloat() * (var1 - var0);
   }

   public static int m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(int var0, int var1, int var2) {
      float var10000 = var0;
      Random var3 = new Random();
      return (int)(var10000 + var3.nextFloat() * (var1 - var0));
   }

   public static double m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      double var0, double var2, double var4
   ) {
      return var0 + (var2 - var0) * var4;
   }

   public static float m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(float var0, int var1) {
      return var0 * MioType0239.m$$z0scFQClLtZ79qZC8oGE3g1m3Ej1b1NxJFbCoV6dUF0Lh392gEJdsOh86IceN82H8XrYtTBHzsxJBKFgB6ByJ9GvNsl0bsjSW;
   }

   public static float m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(float var0) {
      return var0 * MioType0570.m$$ntd1j0pJgku4DNqV6rtZC07It5Rwq2Xca3QKwaUhn1iiuFrMyEXHjB86irX8HHVYX6TtAK0Phj69B57ormsgmFw3uD9OANKza;
   }

   public static Vec3d m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(float var0, float var1) {
      int var9 = 516767730;
      float var8 = var0;
      float var2 = m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var8, var9);
      float var10000 = -var1;
      int var11 = 516767730;
      float var10 = var10000;
      float var3 = m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var10, var11);
      double var12 = var3;
      float var4 = MathHelper.cos(var12);
      double var14 = var3;
      float var5 = MathHelper.sin(var14);
      double var16 = var2;
      float var6 = MathHelper.cos(var16);
      double var18 = var2;
      float var7 = MathHelper.sin(var18);
      return new Vec3d(var5 * var6, -var7, var4 * var6);
   }

   public static double m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Vec3d var0, double var1) {
      GameRenderer var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      Camera var4 = var3.getCamera();
      Vec3d var10000 = var4.getCameraPos();
      double var7 = var1;
      Vec3d var6 = var0;
      Vec3d var5 = var10000;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6, var7);
   }

   public static double m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Vec3d var0, Vec3d var1, double var2
   ) {
      Vec3d var11 = var1;
      Vec3d var10 = var0;
      double var4 = var10.distanceTo(var11);
      GameOptions var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
      SimpleOption var13 = var12.getFov();
      Integer var14 = (Integer)var13.getValue();
      double var10000 = var14.intValue();
      long var15 = 4637440978796412928L;
      double var6 = var10000 / 110.0;
      long var17 = 4607182418800017408L;
      double var21 = var2;
      double var19 = 1.0;
      double var8 = Math.min(var19, var21);
      long var23 = 4607182418800017408L;
      if (var6 < 1.0) {
         long var25 = 4607182418800017408L;
         var6 = 1.0;
      }

      long var27 = 4621819117588971520L;
      int var31 = 232099245;
      double var29 = var2;
      if (var4 <= 10.0 * m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var29, var31)) {
         return var8 * var6;
      }

      var10000 = var4 * var2 * var6;
      long var32 = 4591870180066957722L;
      return var10000 * 0.1 / var8;
   }

   private static double m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(double var0, int var2) {
      long var3 = 4607182418800017408L;
      if (var0 > 1.0) {
         long var5 = 4607182418800017408L;
         return 1.0 / var0;
      } else {
         return var0;
      }
   }

   public static float m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(PlayerEntity var0, int var1) {
      PlayerEntity var3 = var0;
      Vec3d var10000 = ((Entity)var3).getEntityPos();
      int var5 = 628622988;
      Vec3d var4 = var10000;
      float[] var2 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var4, var5);
      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      float var9 = ((Entity)var6).getYaw();
      float var8 = var2[0];
      float var7 = var9;
      return MathHelper.angleBetween(var7, var8);
   }

   public static double m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      double var0, double var2, double var4
   ) {
      double var6 = var0 - var2;
      double var8 = var4 - var0;
      return var8 > var6 ? var2 : var4;
   }

   public static boolean m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(int var0, int var1) {
      if (var0 == 0) {
         return false;
      }

      Random var10000 = new Random();
      int var3 = (-6232214 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
      Random var2 = var10000;
      return var2.nextInt(var3) <= var0;
   }

   public static float m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(float var0, int var1) {
      return (var0 < 0.0F ? var0 + MioType1135.m$$s1vcVJMNwXihwj9h9sNwajjIoQUecpT1ljVYxmvoJ2OK4v7VYEJfvwfBTkiGeMHF8nHjNwCt5yi3qr2IUfq5WPWna4A7bnEBu : var0)
         % MioType1135.m$$s1vcVJMNwXihwj9h9sNwajjIoQUecpT1ljVYxmvoJ2OK4v7VYEJfvwfBTkiGeMHF8nHjNwCt5yi3qr2IUfq5WPWna4A7bnEBu;
   }

   public static float m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(float var0, float var1, int var2) {
      float var10000 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
      float var5 = var1;
      float var4 = var0;
      float var3 = var10000;
      return MathHelper.lerp(var3, var4, var5);
   }

   public static double m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(double var0, double var2) {
      double var10000 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
      double var8 = var2;
      double var6 = var0;
      double var4 = var10000;
      return MathHelper.lerp(var4, var6, var8);
   }

   public static float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(float var0, float var1, float var2) {
      if (var1 > var2) {
         float var3 = var2;
         var2 = var1;
         var1 = var3;
      }

      if (var0 < var1) {
         return 0.0F;
      } else if (var0 > var2) {
         int var4 = 1065353216;
         return 1.0F;
      } else {
         return (var0 - var1) / (var2 - var1);
      }
   }

   public static float m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(float var0) {
      int var1 = 1065353216;
      float var4 = 1.0F;
      float var3 = 0.0F;
      float var2 = var0;
      var0 = MathHelper.clamp(var2, var3, var4);
      float var10000 = var0 * var0;
      int var5 = 1077936128;
      int var6 = 1073741824;
      return var10000 * (3.0F - 2.0F * var0);
   }

   public static float m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(float var0, int var1) {
      int var2 = (1852307456 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
      float var5 = Float.intBitsToFloat(var2);
      float var4 = 0.0F;
      float var3 = var0;
      var0 = MathHelper.clamp(var3, var4, var5);
      int var6 = (1480983428 ^ var1 >>> 4) - 434794940 ^ protectionSeed & var1;
      float var10000 = Float.intBitsToFloat(var6);
      int var7 = ((-805909177 + var1 >>> 15 | -805909177 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
      double var10001 = Float.intBitsToFloat(var7) - var0;
      long var8 = 4616189618054758400L;
      double var12 = 4.0;
      double var10 = var10001;
      return var10000 - (float)Math.pow(var10, var12);
   }

   public static double m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(BlockPos var0, int var1) {
      BlockPos var2 = var0;
      Vec3d var3 = var2.toCenterPos();
      return m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var3);
   }

   public static double m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(Vec3d var0) {
      GameRenderer var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      Camera var2 = var1.getCamera();
      Vec3d var10000 = var2.getCameraPos();
      Vec3d var4 = var0;
      Vec3d var3 = var10000;
      return var3.distanceTo(var4);
   }

   public static Vec3d m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(Entity var0, int var1) {
      Entity var8 = var0;
      double var2 = var8.getX() - var0.lastX;
      Entity var9 = var0;
      double var4 = var9.getY() - var0.lastY;
      Entity var10 = var0;
      double var6 = var10.getZ() - var0.lastZ;
      return new Vec3d(var2, var4, var6);
   }

   public static List m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
      BlockPos var0, Direction var1, int var2
   ) {
      Direction var14 = var1;
      Axis var3 = var14.getAxis();
      BlockPos var15 = var0;
      double var4 = ((Vec3i)var15).getX();
      BlockPos var16 = var0;
      double var6 = ((Vec3i)var16).getY();
      BlockPos var17 = var0;
      double var8 = ((Vec3i)var17).getZ();
      Direction var18 = var1;
      double var10000;
      if (var18.getDirection() == AxisDirection.POSITIVE) {
         long var19 = 4607182418800017408L;
         var10000 = 1.0;
      } else {
         var10000 = 0.0;
      }

      double var10 = var10000;
      if (var3 == Axis.X) {
         var4 += var10;
      }

      if (var3 == Axis.Y) {
         var6 += var10;
      }

      if (var3 == Axis.Z) {
         var8 += var10;
      }

      Axis var12 = var3 == Axis.X ? Axis.Y : Axis.X;
      Axis var13 = var3 == Axis.Z ? Axis.Y : Axis.Z;
      byte var30 = 0;
      byte var29 = 0;
      Axis var28 = var13;
      Axis var27 = var12;
      double var25 = var8;
      double var23 = var6;
      double var21 = var4;
      Vec3d var65 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var21, var23, var25, var27, var28, var29, var30
      );
      byte var40 = 0;
      byte var39 = 1;
      Axis var38 = var13;
      Axis var37 = var12;
      double var35 = var8;
      double var33 = var6;
      double var31 = var4;
      Vec3d var10001 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var31, var33, var35, var37, var38, var39, var40
      );
      byte var50 = 1;
      byte var49 = 1;
      Axis var48 = var13;
      Axis var47 = var12;
      double var45 = var8;
      double var43 = var6;
      double var41 = var4;
      Vec3d var10002 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var41, var43, var45, var47, var48, var49, var50
      );
      byte var60 = 1;
      byte var59 = 0;
      Axis var58 = var13;
      Axis var57 = var12;
      double var55 = var8;
      double var53 = var6;
      double var51 = var4;
      Vec3d var64 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         var51, var53, var55, var57, var58, var59, var60
      );
      Vec3d var63 = var10002;
      Vec3d var62 = var10001;
      Vec3d var61 = var65;
      return List.of(var61, var62, var63, var64);
   }

   private static Vec3d m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      double var0, double var2, double var4, Axis var6, Axis var7, int var8, int var9
   ) {
      return new Vec3d(
         var0 + (var6 == Axis.X ? var8 : 0) + (var7 == Axis.X ? var9 : 0),
         var2 + (var6 == Axis.Y ? var8 : 0) + (var7 == Axis.Y ? var9 : 0),
         var4 + (var6 == Axis.Z ? var8 : 0) + (var7 == Axis.Z ? var9 : 0)
      );
   }

   public static float m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(Vec3d var0, int var1) {
      GameRenderer var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.gameRenderer;
      Camera var2 = var6.getCamera();
      int var8 = ((-2071246008 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var1) & 0xFF);
      Vec3d var7 = var0;
      float[] var3 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var7, var8);
      Camera var9 = var2;
      float var10000 = var9.getCameraYaw();
      float var11 = var3[0];
      float var10 = var10000;
      float var4 = MathHelper.angleBetween(var10, var11);
      Camera var12 = var2;
      var10000 = var12.getPitch();
      float var14 = var3[1];
      float var13 = var10000;
      float var5 = MathHelper.angleBetween(var13, var14);
      double var20 = var4;
      double var17 = var5;
      double var15 = var20;
      return (float)Math.hypot(var15, var17);
   }

   public static Direction m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
      float var0, float var1, int var2
   ) {
      float var3 = var0 * MioType0239.m$$z0scFQClLtZ79qZC8oGE3g1m3Ej1b1NxJFbCoV6dUF0Lh392gEJdsOh86IceN82H8XrYtTBHzsxJBKFgB6ByJ9GvNsl0bsjSW;
      float var4 = -var1 * MioType0239.m$$z0scFQClLtZ79qZC8oGE3g1m3Ej1b1NxJFbCoV6dUF0Lh392gEJdsOh86IceN82H8XrYtTBHzsxJBKFgB6ByJ9GvNsl0bsjSW;
      double var20 = var3;
      float var5 = MathHelper.sin(var20);
      double var22 = var3;
      float var6 = MathHelper.cos(var22);
      double var24 = var4;
      float var7 = MathHelper.sin(var24);
      double var26 = var4;
      float var8 = MathHelper.cos(var26);
      boolean var9 = var7 > 0.0F;
      boolean var10 = var5 < 0.0F;
      boolean var11 = var8 > 0.0F;
      float var12 = var9 ? var7 : -var7;
      float var13 = var10 ? -var5 : var5;
      float var14 = var11 ? var8 : -var8;
      float var15 = var12 * var6;
      float var16 = var14 * var6;
      Direction var17 = var9 ? Direction.EAST : Direction.WEST;
      Direction var18 = var10 ? Direction.UP : Direction.DOWN;
      Direction var19 = var11 ? Direction.SOUTH : Direction.NORTH;
      if (var12 > var14) {
         return var13 > var15 ? var18 : var17;
      } else {
         return var13 > var16 ? var18 : var19;
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         5631162325273604085L,
         -5116463441584005455L,
         4908568965599930566L,
         8793461326421775564L,
         -522403754904822725L,
         -5776315207791856209L,
         9048621755100408947L,
         5357498857077123261L,
         8361158446391997213L,
         -3160212140279614911L,
         -3225515130628985165L,
         -5716117464959463900L,
         -4742483638536100993L,
         7207224743180020553L,
         5097023901613007125L,
         3091027308806341076L,
         1575533490169569656L,
         7590290363413565291L,
         -4164008900093128787L,
         2950759298332851563L,
         -1217356427128541935L,
         3796773779761140260L,
         1699189645447294619L,
         2650922738191729650L,
         1635484002811582998L,
         3301489242304140304L,
         -4728976655764688947L,
         -9128154754559513473L,
         2680269667130091096L,
         -1944837078874253106L,
         -2011157003957278376L,
         -5094068447323267169L,
         4066089829911220661L,
         -4356224692501616715L,
         -3653251620526682061L,
         -8421992556255600083L,
         -4977864123728097072L,
         4445404437809835590L,
         7362835242383101985L,
         -788585930982909510L,
         788481700212246494L,
         -5130659686306687106L,
         -6089365507373181890L,
         -4287035290935687065L
      };
      c = var0;
      Integer[] var1 = new Integer[44];
      d = var1;
      long[] var2 = new long[]{
         6255069519179898288L,
         5631797034268511842L,
         2405017571336422179L,
         1752175480469196271L,
         8871720553117197024L,
         1685594147767570992L,
         2535345507905691361L,
         6944732682504128667L,
         5669096448540945487L,
         955887781888008786L,
         8100314244415839945L
      };
      e = var2;
      Long[] var3 = new Long[11];
      f = var3;
      Object[] var4 = new Object[]{
         "C\u001bU?:_C\u001bBc6PYPB}6E^!\u0012$d\u0004",
         float.class,
         "\u0000\nKg9\r\u0000\n\\;5\u0002\u001aA\\%5\u0017\u001d0\r}g",
         double.class,
         "\u0018.\n-^\u0013\u0018.\u001dqR\u001c\u0002e\u001doR\t\u0005\u0014J2\u000bN",
         "0OZ3;K0OMo7D*\u0004Mq7Q-u\u0019(a",
         "aX5\u0011.eoQr\u0019)~\"P?X\u0002I{x~\u0010\f<CP^O+McYJ\u001a\t2:z\u007f\u0017>[~\nl\brdnNs*\u000eOB[};\u0005EN\nn\u0016\u0005ETy|\u0016&Y\u007f\\O;\u0006]IJrD\nC]_p=\r=>Zs*qSxmQ\u0010 l8h,1\u000boX\u0004^1\u0006",
         long.class,
         int.class,
         "\tgd\u000f\u001a7\u0017o~@f#\rb}\u0003",
         "\u001dL\u001e&a\r\u0016C\u000fi\t\r\u0018L\u001c",
         "\u001cpO5\rM\u0017\u007f^zn@\u0002y",
         "\u001cDIRVt\u0017KX\u001d<w\u0003GSV",
         "\u001f.T=\f7\u0014;Jr`3\u0012\u000bG?K7\u0014#",
         "Nmhz%\u0004Exv5Y\u0006Qbzre\u000eicz~",
         "7\u0001vVCL7\u0001a\nOC-Ja\u0014OV*;5L\u0018",
         "$2nnw\u0010$2y2{\u001f>yy,{\n9\b+v/N",
         "-uBdh\u0015#|\u0005lo\u000en}H-LO:V$^1(\u0017_\u001boE6.%U`N=\u000f$.Py/\u0003'\u0002mNI8%\u001cne\u001dy}(AL>(s.xQH\b~\u001fx{\u001c%EXa60\u0002g;oi sq#;U9us\rJD\u0017\re(JOC*~$ew3\u0011X:bD",
         "6\u001e",
         "\u0012l3\u0017R\u0018\u001cet\u001fU\u0003Qd9^LF7Ls\u0015m\u0010\u0019PI8\n\u001e\u0007`G\u0019p'\u0011^$=SE8`T2\u0003\u0016/AVBW!8jT\rW\u001b\u0005dK3t\u001a\r1lHXN-qq ]$\u0007h~4\b\u001fH0L\u0018k\u001f8X|,A\u00016Qe3Y'4Cq\u0000x5\tA/\u0002\\",
         "\u0016$9f\u0002Z\u0016$.:\u000eU\fo.$\u000e@\u000b\u001e|zV\u0004",
         "e\u000e\u001c\u001bE\u0013n\u0001\rT\"\u0011{\n\r\u001f\u0019",
         "kF\u000b3\u0007\u0018kF\u001co\u000b\u0017q\r\u001cq\u000b\u0002v|L,_",
         "CJ3+h7CJ$wd8Y\u0001$id-^pp42l",
         "\u0010CrYM=\u001bLc\u0016,3\u0010GgL",
         "\nNie\u0013m\nN~9\u001fb\u0010\u0005~'\u001fw\u0017t/xM<",
         "x3^\u001f=\u001cx3IC1\u0013bxI]1\u0006e\t\u0018\u0002eE",
         "I \u0010L;QI \u0007\u00107^Sk\u0007\u000e7KT\u001aVQc\b\u0003&\b\u0003%KxwWWd",
         "\u001cG\u001d\u001fdl\u001cG\nChc\u0006\f\n]hv\u0001}[\u0002<5VA\u0005Pzv-\u0010Z\u00048",
         "p\u001a\u0011\u000b~,n\u0012\u000bD\u001c0i\u000f",
         "W+_\u0007?O]+\t?!OG'\u0003S\u0013\u001b\u0006|[\u0003D\u0018T7\nP6H\\~\u0002?=^]<X\u0005:KGG",
         "K\u0007=?w|^\u0001io\u001apK\u0011e3vB\u001cV>n#\u0015\u001c\u0002u:ugL\n<2\u001a",
         "G\f{\u0001y;\u0002L(\n\u0014q\u001f\u0001-\u0003\u00141\u0017\f%\u0000fa\u001fE-o({\u0000\u0012*\u000e.e\u0013\u0010K",
         "Xhe'\u0003ePadda;SfGu\u0005'X\u001a$y[a\rx r^'5",
         "\u001f5TZz@\u00065\u000e\u0000\u0001J\u00127V\u0003mxFs\fZ9/B.\f_9MF%\t\u0019\u0001",
         "onT\u0010L`mw\u0007\u0011p~cy\u000b\u000e\u001cL7=RVI\u001boyV\u0016Oeg9TRp",
         "fjp\u0001aw3`*\n[-&'M.\n#X6w2=)jhx\u000e:5DZH\u000b\u00172Ve-\u0003&rF@H\u0012\u0017.rbi\u0011\u0012\u0003eNhU:4wY)\u0013b7aY 1>\rAZSV\u000045vp11%MP`7\u000b\u0011PnW\u00058\u001aqNv7'\u0013dujQd\u000e@jTnb4v0c\u001c;1s:\u0011W'41yc\u000e\"1;\u000b+\u0001+&ey{\tb.\n1~\u001e5'xavW=H",
         "\u0001n9>b@\u000bno\u0006|@\u0011bejN\u0014S>97\u0019T\u0011dy:#S\u0004~\u0002\u007feK\u0016>8xpQm{~`b\u0011W|kz\u0019T\u0011dy:#S\u0004~\u0002",
         "?\u0015e\u0006\u0002m=\f6\u0007>s3\u0002:\u0018RAgFcA\u0000\u0016<\u0000#\u0010\u000eo\"\u001b=\u0000>",
         "@/S#U;G6E&<f\u0018#a|@|\"8ey[n\u0002_\u0016x\u0006<F=\u0012s\u0003z~&W{G;D!Ba<",
         "\u000b\u000b9\u000b\u0000n\u001e\rm[mb\u000b\u001da\u0007\u0001P\\Z:YR\u0007\\\u000eq\u000e\u0002u\f\u00068\u0006m",
         "Vdy]C.\u0003n#Vyt\u0016)qr\u0002*gXy|0cqzePIT[zDb\u0003ZE[dV\u001dv\u000bHZk\u0003T];)\r8tgbzuBJbXeVF@^xx@6i\u00075\\\b\u0006XF~br2^\u0006^`M7iTo}P7S~FTn\u001b_\u000by@\u0002\u001ack_(2C~Jkw@\u0013v\u0003c\u0018\u000f\u001c+\u0001=z\u000b\u0017.G\u0005\"]\t\u007fUwrU@w:",
         "# i#\f`|&2t0\u0003[$X\u0018Q:p?4\u0013\rha\u001cV\r\u000f\bF;m2Ui\"\u001cn;AiF\u001c3)y\nn\u0002YtO\bV\u0011`\"M5]bcu~<Q;F3|+F3T\u0015h*@\f8\u0003t4_ck3B?#\u001fn\u0014`\u0017qeX\u0012p:U\u001bypp!\u007f\u0010II\f!g2h(\n?t0\ttUk$dkp^nb\\",
         "7\u0013C9pO;D\u0011~JU3\u0002\u0013&&ge@O|v0'\u0002\u0015:v\n \u0017\u000fA",
         "V\u000fpm~F\u0017\u00038qN\u001e\u0005\u001au\\(\u0004hWl'u@\nSg\"3xU\u000f3&v\u001aQ\u00046`N",
         "\u00161};+p\u001c1+\u00035p\u0006=!o\u0007$Gfx9P'\u0015-(l\"w\u001dd \u0003)a\u001c&z9.t\u0006]",
         "\u001844]|\u001e\u00189zI\u000e\u0005O5$Sb7\u001bx\u007f\u000e?`[5\"O2Z\\ 84",
         "s@Mq\u0007\u001efF\u0019!j\u0012sV\u0015}\u0006 $\u0011N#Zw$E\u0005t\u0005\u0005tML|j",
         "X)sI\u00079\r#)B=c\u0018dWm]D[*XI\u0007fexK\u001c^TP\u000fp]\u0001`\u000etyaqAn\u0017^{AJ\u0004\u0005.\u001a^?\u0004/]fZEHpOMBiKpHBz|p\u0003/\\wg\n-~\u001aCBl6tDG]xu\u007f\u007fQC\u0005,@\u007f}Zn\u0013V}zBr#V&\u0004zHs`T]\u007fMy\u0012\u001cRvZ'`LZ?RH",
         "B!'8;s\u0003-o$\u000b+\u00114\"\u0006o*\u00158^1w+\u0007xd6b1|",
         "\u0006\u001d\u0016\u00065IC]E\rX\u0001^\u0012&R7\tW\u0002T\u0002?@_m\u001c\u0007(\u0017V\u001fL\u000fa\u001f9WI\u00186\u0016K\u0007AQ>y",
         "bPB\u0004W1b]\f\u0010%*5QR\nI\u0018g\u0014\u000bP\u0018O!QT\u0016\u0019u&DNm",
         "!\"\u0005mq\u001e8\"_7\n\u0014, \u00074f&xd]m6q|9]h2\u0013x2X.\n",
         "\u0004n@&\u0016\u0007\u0010<O {\u0001\u0006yF|\u00173W<\u0019&@d\u0004zD~\u0014\u0005\u001azKq{",
         "K\rQtw\u0014\u000eM\u0002\u007f\u001aD\u0005\u0005\u0006f\u001a\u001e\u001b\r\u000fuhN\u0013D\u0007\u001a K\u0004\u0013\u000ehpCM\u001ba uT\u001a\u0012\u0013p}\u001d\u0012}",
         "\u001a\"_\u0007)LA\u007f\u0000\u001dUT\u001d`\u0005\u00119fO'\\Fd1I`\u0019M'C\u0010e\u001cGU",
         "\u0014[kXHS\u0010KgAwQR\tzF0E\u0018Ivr%wCxHEL\t<\u001ckY\u0012KG_*R){N@w|Jq\u0000\u001fDx5~,iZeOp/{Q\u001e\u0019\u000e\u0000\u001c*K.Z\u0013\u001a!H%R\u0017\u001dW\u00198s\u0019]enNf']G[\u001cy3\u0018TO\u0006V\u001eAfS7O;b$\"NH\u0002\u001ehP\u0017M\u0007\u0014\u001a\u001f\u0012\u000eE\u001dx\u001b\u0019\u000b\u0003%v\u001e\u0019[\u001dXxA\u000eO~",
         "\u001bC0\bg5BF5\u0002\u0015\"OC,Ty\u0010\u001b\u0007v\t\u0015~^CwAg'[F}3/(RQ#A\u007f \u001bYL",
         ")4p5\"|lt#>O)w\"@a <x+21(upDz4?\"y6*<v*\u0016~/+!#d.'b)L",
         "lYG=X\\fY\u0011\u0005F\\|U\u001bit\b>\tG;#\u000boE\u0012jQ[g\f\u001a\u0005\u0019^p[\u0013wIV9S|?LAnZ\u000eoD\bf5FjS_oG\u0016b\u001aW\u0000",
         "Z#H9.\u0002\u000f)\u00122\u0014X\u001anu\u0016EVd\u007fO\nr\\V!@6u@x\u0013p3XGj,\u0015;i\u0007z\tp*X[N+Q)]vY\u0007PmuAK\u0010\u0011+-B]\u0010\u0018\tqx}\u0013knOA\t?H\t~Pq\u0019X\u000fDdl'o=woM\u0007N\u000fhfX<Ri+{|#lV.RF,F$~Z\u000f$)l{MX-[<s\u0004PB\u00139dSY0C1-[6 W/{\rO>L1k=T<P9$DJ'N)\u0014\u0000Sx\u0012nv\u0004X}TV)X\fy\u00114-S\t?)ohA\r0[6mD\u0007B",
         "wI\u001dz\u0011'wDSnc< H\rt\u000f\u000er\rT.]YtH\u0011(\u0011+-M\u0014\"c",
         "\u0004 )3QYV|ne6LX`\u000f2_SX\u001ci<\f\f\r~m7\tJ5-$!\\[H&,>[7\u0004 )3QYV|ne6",
         "AnX~Q>Q5]d)$BvVxE\u0016\u00133\u0006'\u0019A@aP\"D\"T3_$)",
         "\n\u0019n8IhXE)n.j\\Xy6CXRAn?.<TU}=\\l\\\u001cuR",
         " IeeoS9I??\u0014Y-Kg<xk|\t:f$<yK{`fN N~j\u0014",
         "G:<7#cM:j\u000f=cW6`c\u000f7\u0016m94XwW0|3bpB*\u0007v$hPj=q1r+/{i#2\u0011(nsXwW0|3bpB*\u0007",
         "bw\u0010R*loe\u001d\u0004Mmo\u0018\u0014\u0010/ony\n\u0010 `\u0001w\u0004\r(e`i\u0004\u0002'\nng\u0019\n\"kpg\u0016\u0005Me~z\u001e\u0000,{~u\u0011o.ej%\u001c\t#wgs{",
         "%\u001aM.3\b/\u001a\u001b\u0016-\b5\u0016\u0011z\u001f\\tMK(H\u001c5\u0010\r*r\u001b \nvo4\u00032JLh!\u0019I\u000f\np3Ys\b\u001fjH",
         "r\u0006KX\u00113k\u0006\u0011\u0002j9\u007f\u0004I\u0001\u0006\u000b+@\u0013XQ\\/\u001d\u0013]R>+\u0016\u0016\u001bj",
         "* \u00193_\u0003x|^e8\u0003\u007f{\r%f\u0004\u007fa\tYA\u0011}gXcF\u0004g\u001c",
         "Y\u0002/K\bH\u0012\nyYgH\u000f\u000e(A\u000bz[Ct\u001fW-X\u000f8O\u0015SX\u0002v[g",
         "?m\u000b\u0001b^m1LW\u0005Ng5\u000b\u0006B^\u000ek\u0019\u001bk_|;\u0011Rc0?m\u000b\u0001b^m1LW\u0005",
         "-fY5|\u0001\u007f~\u00165\u0010\u0019zr\b\u0010q\u0001fH\u0000\u0016w\u0000wp\nZ,\rez\u0006;*\u0013vxg`\u007f\rs{\u00150wD{\u0014",
         "enyJ9(0d#A\u0003r%#zX;RCF|}zGDKGJD(Mug[;HSp)J`/0AC\u001cMm`}E\u001aXgBQSo]K2vwL:MBPjXcvvP |l.WK~JE)`pdH2HPsiGdFgtflS+Ytvid)Uv~%zkot$\u001f}~u\u000f%@9,1m!K<j\tvdCx+3qqY\u0003"
      };
      g = var4;
      String[] var5 = new String[75];
      var5[1] = "java/lang/Float";
      var5[3] = "java/lang/Double";
      var5[7] = "java/lang/Long";
      var5[8] = "java/lang/Integer";
      h = var5;
   }
}
