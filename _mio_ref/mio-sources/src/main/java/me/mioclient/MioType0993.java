package me.mioclient;

import java.util.Iterator;
import java.util.List;
import net.minecraft.client.input.Input;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.CollisionView;

public class MioType0993 implements MioContract1416 {
   public static float m$$9Fbby8BNsLN7MALv0hdaV06CoNcJQGhuZg3UulIXM4lxioNeSxfWimStyvVwZRtePJqC8tWODkBzrlKsAF7pefZ1z6clW84zE = 0.2873F;
   public static float m$$xtDotTnV8ijXOHCuUFuiwvQ7RBl9BunXBMVO4brONi06VAG6tuspPNVDIwj8NYXWVA2LdLdcGveyLNmt9xNrnnE91mCoYVo22 = 0.05746F;
   private static int protectionSeed = 451786751;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public static double[] m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType1362 var0, double var1) {
      int var4 = -1661869041;
      if (m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var4)) {
         ClientPlayerEntity var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         float var6 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
         ClientPlayerEntity var5 = var10000;
         float var21 = var5.getYaw(var6);
         double var9 = var1;
         Input var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input;
         float var7 = var21;
         double[] var3 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var8, var9);
         double var10001 = var3[0];
         double var14 = var3[1];
         double var12 = var10001;
         MioType1362 var11 = var0;
         var11.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var12, var14);
         return var3;
      } else {
         double var19 = 0.0;
         double var17 = 0.0;
         MioType1362 var16 = var0;
         var16.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var17, var19);
         return new double[]{0.0, 0.0};
      }
   }

   public static double[] m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      float var0, Input var1, double var2
   ) {
      float var4 = var1.movementVector.y;
      float var5 = var1.movementVector.x;
      float var6 = var0;
      if (var4 != 0.0F) {
         if (var5 > 0.0F) {
            var6 += var4 > 0.0F
               ? -MioType1173.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g
               : MioType1173.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g;
         } else if (var5 < 0.0F) {
            var6 += var4 > 0.0F
               ? MioType1173.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g
               : -MioType1173.m$$K1ZKT9u1NACzxRYc0h3EcACKkzPKTw7iuhzF3xrGxx43FoEjSSyaW6ZekEILGmxdPSPAjTqskdFfSl4fLg3e90zsTF3kfrR8g;
         }

         var5 = 0.0F;
         if (var4 > 0.0F) {
            int var11 = 1065353216;
            var4 = 1.0F;
         } else if (var4 < 0.0F) {
            int var12 = -1082130432;
            var4 = -1.0F;
         }
      }

      double var10000 = var4 * var2;
      double var13 = var6;
      double var15 = Math.toRadians(var13);
      var10000 *= -Math.sin(var15);
      double var10001 = var5 * var2;
      double var17 = var6;
      double var19 = Math.toRadians(var17);
      double var7 = var10000 + var10001 * Math.cos(var19);
      short var30 = 27441;
      var10001 = var4 * var2;
      double var21 = var6;
      double var23 = Math.toRadians(var21);
      var10001 *= Math.cos(var23);
      double var10002 = var5 * var2;
      double var25 = var6;
      double var27 = Math.toRadians(var25);
      double var9 = var10001 - var10002 * -Math.sin(var27);
      return new double[]{var7, var9};
   }

   public static double m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      double var0, double var2, double var4, long var6
   ) {
      if (var2 >= var0) {
         return var0;
      }

      double var10000 = System.currentTimeMillis() - var6;
      long var12 = 4652007308841189376L;
      var10000 /= var4 * 1000.0;
      long var14 = 4607182418800017408L;
      double var20 = 1.0;
      double var18 = 0.0;
      double var16 = var10000;
      double var8 = MathHelper.clamp(var16, var18, var20);
      double var10 = var2 + (var0 - var2) * var8;
      double var24 = var0;
      double var22 = var10;
      return Math.min(var22, var24);
   }

   public static boolean m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(PlayerEntity var0, int var1) {
      if (var0 == null) {
         return false;
      } else if (var0 instanceof ClientPlayerEntity var2) {
         Input var4 = var2.input;
         Vec2f var3 = var4.getMovementInput();
         return var3.y != 0.0F || var3.x != 0.0F;
      } else {
         return var0.forwardSpeed != 0.0F || var0.sidewaysSpeed != 0.0F;
      }
   }

   public static boolean m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(int var0) {
      int var2 = ((-1651005164 - (protectionSeed ^ var0) ^ var0 + 31) >>> 13 | (-1651005164 - (protectionSeed ^ var0) ^ var0 + 31) << 19) ^ 451786768;
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      return m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs((PlayerEntity)var1, var2);
   }

   public static double m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(boolean var0, int var1) {
      double var3 = m$$9Fbby8BNsLN7MALv0hdaV06CoNcJQGhuZg3UulIXM4lxioNeSxfWimStyvVwZRtePJqC8tWODkBzrlKsAF7pefZ1z6clW84zE;
      boolean var2 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, var3);
   }

   public static double m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(boolean var0, double var1) {
      double var3 = var1;
      RegistryEntry var7 = StatusEffects.SPEED;
      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (((LivingEntity)var6).hasStatusEffect(var7)) {
         RegistryEntry var9 = StatusEffects.SPEED;
         ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         StatusEffectInstance var10 = ((LivingEntity)var8).getStatusEffect(var9);
         int var5 = var10.getAmplifier();
         long var11 = 4607182418800017408L;
         long var13 = 4596373779694328218L;
         var3 *= 1.0 + 0.2 * (var5 + 1);
      }

      if (var0) {
         RegistryEntry var16 = StatusEffects.SLOWNESS;
         ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((LivingEntity)var15).hasStatusEffect(var16)) {
            RegistryEntry var18 = StatusEffects.SLOWNESS;
            ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            StatusEffectInstance var19 = ((LivingEntity)var17).getStatusEffect(var18);
            int var24 = var19.getAmplifier();
            long var20 = 4607182418800017408L;
            long var22 = 4596373779694328218L;
            var3 /= 1.0 + 0.2 * (var24 + 1);
         }
      }

      return var3;
   }

   public static double m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(Entity var0, int var1) {
      Entity var2 = var0;
      double var10000 = var2.getX() - var0.lastX;
      Entity var3 = var0;
      double var6 = var3.getZ() - var0.lastZ;
      double var4 = var10000;
      var10000 = Math.hypot(var4, var6);
      long var8 = 4626322717216342016L;
      var10000 *= 20.0;
      long var10 = 4615288898129284301L;
      return var10000 * 3.6;
   }

   public static double m$$zJJdFPBpmI4VpZGxITQrWecyhZsAB41H4Z8Cq3lBhNdM4rYQirXx4zPaTuDwgQqlninbMiT7W00eULg17FvnENIvBomg8g6TB(int var0) {
      double var1 = 0.0;
      RegistryEntry var5 = StatusEffects.JUMP_BOOST;
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (((LivingEntity)var4).hasStatusEffect(var5)) {
         RegistryEntry var7 = StatusEffects.JUMP_BOOST;
         ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         StatusEffectInstance var8 = ((LivingEntity)var6).getStatusEffect(var7);
         int var3 = var8.getAmplifier();
         double var10001 = var3 + 1;
         long var9 = 4591870180066957722L;
         var1 += var10001 * 0.1;
      }

      return var1;
   }

   public static double m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(double var0) {
      ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      boolean var2 = ((Entity)var10).isOnGround()
         && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.horizontalCollision;
      if (!var2) {
         return 0.0;
      }

      long var11 = -4616189618054758400L;
      double var3 = -1.0;
      ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var10000 = ((Entity)var13).getBoundingBox();
      long var14 = 4587366580439587226L;
      double var21 = 0.0;
      double var19 = 0.05;
      double var17 = 0.0;
      Box var16 = var10000;
      var10000 = var16.offset(var17, var19, var21);
      long var23 = 4587366580439587226L;
      double var26 = 0.05;
      Box var25 = var10000;
      Box var5 = var25.expand(var26);
      double var29 = var5.maxY + var0;
      Box var28 = var5;
      var5 = var28.withMaxY(var29);
      Box var33 = var5;
      ClientPlayerEntity var32 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ClientWorld var31 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Iterable var34 = ((CollisionView)var31).getCollisions((Entity)var32, var33);
      Iterator var6 = var34.iterator();

      while (true) {
         Iterator var35 = var6;
         if (!var35.hasNext()) {
            ClientPlayerEntity var41 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            var3 -= ((Entity)var41).getY();
            return var3 > 0.0 && var3 <= var0 ? var3 : 0.0;
         }

         Iterator var36 = var6;
         VoxelShape var7 = (VoxelShape)var36.next();
         VoxelShape var37 = var7;
         List var38 = var37.getBoundingBoxes();
         Iterator var8 = var38.iterator();

         while (true) {
            Iterator var39 = var8;
            if (!var39.hasNext()) {
               break;
            }

            Iterator var40 = var8;
            Box var9 = (Box)var40.next();
            if (var9.maxY > var3) {
               var3 = var9.maxY;
            }
         }
      }
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(PlayerEntity var0, Vec3d var1) {
      PlayerEntity var5 = var0;
      Vec3d var2 = ((Entity)var5).getVelocity();
      int var7 = -1833311163;
      PlayerEntity var6 = var0;
      if (m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var6, var7)) {
         PlayerEntity var8 = var0;
         Vec3d var10000 = ((Entity)var8).getEntityPos();
         Vec3d var9 = var2;
         double var10001 = var9.getX();
         long var10 = 4666723172467343360L;
         var10001 *= 10000.0;
         Vec3d var12 = var2;
         double var10003 = var12.getZ();
         long var13 = 4666723172467343360L;
         double var20 = var10003 * 10000.0;
         double var18 = 0.0;
         double var16 = var10001;
         Vec3d var15 = var10000;
         Vec3d var3 = var15.add(var16, var18, var20);
         PlayerEntity var22 = var0;
         var10000 = ((Entity)var22).getEntityPos();
         Vec3d var23 = var2;
         var10001 = var23.getX();
         long var24 = -4556648864387432448L;
         var10001 *= -10000.0;
         Vec3d var26 = var2;
         var10003 = var26.getZ();
         long var27 = -4556648864387432448L;
         double var34 = var10003 * -10000.0;
         double var32 = 0.0;
         double var30 = var10001;
         Vec3d var29 = var10000;
         Vec3d var4 = var29.add(var30, var32, var34);
         Vec3d var37 = var1;
         Vec3d var36 = var3;
         double var41 = var36.squaredDistanceTo(var37);
         Vec3d var39 = var1;
         Vec3d var38 = var4;
         return var41 < var38.squaredDistanceTo(var39);
      } else {
         return false;
      }
   }

   public static boolean m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Vec3d var0, int var1) {
      Vec3d var3 = var0;
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((PlayerEntity)var2, var3);
   }

   public static float m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(float var0, int var1) {
      long var3 = 4607182418800017408L;
      double var7 = 1.0;
      Input var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.input;
      float var5 = var0;
      double[] var2 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6, var7);
      double var10000 = var2[1];
      double var11 = var2[0];
      double var9 = var10000;
      double var13 = Math.atan2(var9, var11);
      return (float)(Math.toDegrees(var13) - MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl);
   }

   public static float m$$GkrXQAJUNOh4WbrpColdAXYN22EqU4vSNzmVUeLXYYfg0KL7BejLlxWTN3bfOKlokpHk3EzQJKySC1CijaKh1oTL8LvA80WLF(int var0) {
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      float var10000 = ((Entity)var1).getYaw();
      int var3 = ((-364351973 + var0 >>> 5 | -364351973 + var0 << 27) ^ var0 >>> 8) - protectionSeed;
      float var2 = var10000;
      return m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var2, var3);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         3772467466294663787L,
         -8924396509366170670L,
         -6658923279231942070L,
         2481328960548683327L,
         329225593484139138L,
         -7696545047649490541L,
         -2087687117502020045L,
         879453104667016221L,
         -3864587430688203932L,
         7557124221410840981L,
         -427154098783538456L,
         5068441919700340476L,
         8973169431075416592L,
         -8707991009161944004L,
         -4422230414713022524L,
         -424991126946034979L,
         -7208804778652261212L,
         -6807062899582830764L,
         -7911237851659470428L,
         8383710502959123185L,
         -5951097849324956409L,
         6103919011478451431L,
         5825802808738344863L,
         -150329806414111512L,
         1527396153100679762L,
         6335739162925043448L,
         4150030911720162517L,
         -1339950649615993713L,
         -1401293458762757204L,
         8338689071934065919L,
         780854716721557446L,
         5630613159034992264L,
         -8174091517133607906L,
         4771596742462412605L,
         5020081771961437410L,
         7415076584523775690L,
         417697076136805225L,
         3246146049172594573L,
         3561980273829324970L,
         4119039439302608862L,
         2418219974043471087L,
         -4385067642664961928L,
         2178009023583162886L,
         -8692574931382100053L,
         -3724143816740102612L,
         8486204869706411621L
      };
      c = var0;
      Integer[] var1 = new Integer[46];
      d = var1;
      long[] var2 = new long[]{
         3343439181888004554L,
         805823922543729663L,
         7082585727250235346L,
         5254911896489401279L,
         -4189314670784023595L,
         -4296695903288925561L,
         6197473873322859937L,
         4006489230793481824L,
         8638042753273411855L,
         3561993057974601451L,
         -7671342108482589648L,
         3919556069280986562L,
         2274335055170329814L,
         2151486540862148874L,
         1369811375749774478L,
         -5656084042252494201L,
         595762294693687936L,
         6576197832158037105L
      };
      e = var2;
      Long[] var3 = new Long[18];
      f = var3;
      Object[] var4 = new Object[]{
         "\u0005TUpp&\u0005TB,|)\u001f\u001fB2|<\u0018n\u0016j)",
         "\u000fuFr\u0014P\u000fuQ.\u0018_\u0015>Q0\u0018J\u0012O\u0000hH",
         "\u000ek$@YO\u000ek3\u001cU@\u0014 3\u0002UU\u0013QgZ\u0002",
         "\u0000Q\rfU;\u0000Q\u001a:Y4\u001a\u001a\u001a$Y!\u001dkOp\u0000b",
         "e+\n#\nke+\u001d\u007f\u0006d\u007f`\u001da\u0006qx\u0011O?^1",
         boolean.class,
         int.class,
         "V|kjH\u007f]sz%\"|I\u007fqn",
         long.class,
         double.class,
         "Rw)\u000bNT\\~n\u0003IO\u0011\u007f#B}s\r\"`1M_Gge%hM\u000b[6Rvpf T\u0013@~S&e\u000b\u0017\bO^?6EVU\\Q\ffCQsV-cA\tul\u0007vpmTR^LOqXFUkIQVh\u0001m|gT~-O\u007fLxI\u0017_yJ]h\rox[[>St",
         ",pbB.7,pu\u001e\"86;u\u0000\"-1J'Zvi",
         "&WA\fiz-XPC\nw8^",
         " (j\u001b<h+'{TTh%(h",
         float.class,
         "yRdtz6r]u;\u0007#`Gwx",
         "vSnv\u0015avSy*\u0019nl\u0018y4\u0019{ki)mK:",
         ">\u0013<\u0001A\u00160\u001a{\tF\r}\u001b6Hm:$3w\u0000cO\u001c\u001bW_D><\u0012C\nfAe1v\u0007Q(!Ae\u0018\u001d\u00171\u0005z:a<\u001d\u0010t+j6\u0011Ag\u0006j6\u000b2u\u0006I* \u0017F+i.\u0016\u0001{Te0\u0002\u0014y-bNa\u0011z:\u001e '&X\u0000O\u001fg#%!d\u001c\u0007OW!i",
         "/!\u001d? \u0001/!\nc,\u000e5j\n},\u001b2\u001b[%~",
         "R1(?iSL92p\u000eR]\"?*(T",
         "S$\u001f\u0010h/X+\u000e_\t!S \n\u0005",
         "T\u0003[#O0T\u0003L\u007fC?NHLaC*I9\u001d>\u001a",
         "Vb\u0013u<QVb\u0004)0^L)\u000470KKXUmd",
         "oiN:[RqaTu9Nv|",
         "54D \r\u0012>;Uoj\n:'S#O\u001b",
         "\u001a`\u0016u\u001f\f\u001a`\u0001)\u0013\u0003\u0000+\u00017\u0013\u0016\u0007ZThJ",
         "%\u000b$A8\u0006%\u000b3\u001d4\t?@3\u00034\u001c81a]lX",
         "\u0015\b",
         "u!l|~e{(+ty~6)f5zMV\u0001 GMN*\u0001+$QK|\f\u001a&U~T%\u0015W!yP>\u0017av8)<tSb>T=(R/F_\u000ewB]2Z'\u000esQrytu!v[k\u0002\u000f|qE`qswx>\\v1g|nuu\u0007kQz(u1WY}w\u0003\t%P",
         void.class,
         "[ffj ]\u00037$g\u0011YW*=0}k\u0000mfm(<\u0004246~PBja&\u0011",
         "[\u0000\u0005ST\u007f\u0018\u0004P_5e\u000f\u0002\u000b\tYW\\GRT5:\u000f\u0017S\u000bIo\t\u000fTn\u000e8]\u0006\n^De\u001f\u001ck",
         "p\u001c-\f9h\"\u00141\u001c]}d\b%\u0010;jE\u0013:\u0010\u0018w}\u0016>\u0006]+h\u001b%\u00187w!O1}",
         "g^qxT'v\u0007luj}aFt}\u0006O5\u0002.#T\u00182^}{\u0005tt\u0006(kj",
         "qJ$VI-,\u0012gG7-bW\u0000yf#\u001cF:eQ).\u00185YV5\u0000*\u0005\\{2\u0012\u0015`TJr\u00020\u0005E{.6\u0012$F~\u0003!>%\u0002V43)dD\u000e7%)mfR\r\u0005*\u001e\u0001l4q\u0006=f]%\t -`g\u0011\u0014\u001e\u001aRT\u001a5>;`K\u0013 \u0005'\u0006\b\u000e\u0004\u001a\u00199\u000bq6\u0010?KEq6\u0005\\\u0007S!/\u00140A\u000bt?{b]^)!\u0017$\u0005\u000b9N",
         "zu.\u0017\u0007jd/:C|5{b;r\u0011<|r*\u0017\r1k(G",
         "\u0014z\tUub\u0010g]SHj\u0013~\u0003S$XG?X\tp\u000f@f\nU'c\u0006>_EH1\u001ak\u0002[$wB>\u00124vk\u0017c\fX03Bsc\n,f\u001fm\u000fLt3\u000f\u0002",
         "\u0006>1#Jw[(0(!xQ.\u0002/]bk5\u0006*FpKRt\u007f\u001apQ5*0Mr7c8v\u0011p],**E\u0019",
         "\u001f$Mv\u0018,\\ \u0018zy6K&C,\u0015\u0004\u001bj\u0019zy=\u0016aE Gm\u0016+\\K",
         "`\u00041?h)8Us2Y-lHje5\u001f;\u000f1;fH?Pcc6$y\b6sY",
         "|!2_>\u001f?%gS_\u0005(#<\u000537x`d__Q5gl\u000b5\u001e';8bn\u0010}o5\b!\u0002!;\\",
         "%<\r\u0013=\u0011%<\u0003\bQ\u007f\u000b;,#0F  @(l\u00141\u0003\"6nt\u0016$\u0019\t4\u0015r\u0003\u001a\u0000 \u0015\u0016\u0003G\u0012\u0018v>\u001d-O.t\u0006\u000e\u0014\u0019,I\r}\u0017N\u001f@\u0001$2\b\u001dW\u0016, .\tV\u0010\u0013L8\u0015H\u000f|\u001f\b#Cs\u0000\u001a/\u0001k!z,)\u0011F\u0005\u0004\rK\u0011]/\u000f=rl\\&9\u0018\u00180\u0015r-}N`\u0016&%\u001a\u0010/A$C",
         "Xp\bg/yI)\u0015j\u0011#^h\rb}\u0011\n,V<\u0011xW}\fj}>\u000f(\u001c\u0005/\"Zu\u0002iiz\u000fem;u/R{\u0001}-zB\u0014\u0006at$\r+\u00178i)3",
         "20e1B\u0013q40=#\tf2kkO;0p71\u001fl:>3<J\u0006u,oh#",
         "\u001b]A6~\\F\u0005\u0002'\u0000\\\b@P\u0019{\u0002y1X\u0017IKo\u0013D;0|E\u0013e\tzr[2E=d^\u0015!{\u0000z|CR\bfA\\y\u000b[\u001e;b|1D=?h@\u0011Y+OA\u0019\\}c\u007fpX\u0017C\u0019Kv\u00187A&NAJ\u0006\\;N{`/u\u0005bw\u0015\u0010aicKu6\tY1I\u001c\\P3~[@\b9e1\u0002M\n^;~UOl\b)8\tM\u0006G;d]$",
         "3~\u0014b\u0019In&WsgI c\u001c0>l0\u000bWm\u0001A}~\u0015`>CP5\u000eR ]`\r*N\u0018oG\u0017.L\bq}\u007f4L!l@7\u000e46h4\u0015ST\u0016vm3!_\u000e\u0016]6)VVnPt\\i_Mi3Ps\u001dI6u i FP>]k.pQv\u000ev\n\u0010@\u0000\u0017\rW\u00176tQm\t\\t?l1V\u0017e)\u000bo\u0019@gOP4\u001fGo=\u001e4\u001fR\f",
         "\u001cz{l7_\f4(j\fR\u000fhk?pT\t\u0005}1eV\b<ckq\u0002s",
         "&\u0014(av,v\u0014bx\u001dw%Xs`qEq\u001c*;\u001d,,Mrhqjt\u0018b\u0007s\"sBx9#\"9[\u0013",
         "{\u0011;\u0004u1-\u001a}U\u001c\"7\u0017f^\u001cu/\u0017a\u000bp3wBqd\"/\"\u001fo\bdww\u000f\u0000Zx\"*\u0011l\u001c w:~",
         "gTG\u001cR\u0019:\f\u0004\r,\u0019tIc3}\u0017\nXY/J\u001d8\u0006V\u0013M\u0001\u00164f\u0016`\u0006\u0004\u000b\u0003\u001eQF\u0014.f\u000f`\u001a \fG\fe77 FHM\u0000%7\u0007\u000e\u0015\u000337\u000e,I9\u00134}Kw\u0000g\u0018^,F\u0011\u001f>N*|%\u0002\u0000y\u0018O.# X*P'6\u001bDL\u0013:\u0012\u0004zs\u001cGb^\u0002\u0013B\f \u0015?\u0018H\u0019:[\u0000\t\u0011\u00047e\u0003JT\u0017;\u0017MJT\u0002X",
         ")m[\u001eMi84F\u0013s3/u^\u001b\u001f\u0001{1\u0004ENV|mW\u001d\u001c::5\u0002\rs",
         "Wv{}&lXx#a_}Dzfw#{B\u0017py6yC.n#\"-8",
         "ZO\u001c\u001bG\u0013\u0007\u0017_\n9\u0013IR\u001f?HO7\u0005=N\bF\u0000.'\r]$>\u0002_\u001e\u0007\u0014*\u001eU\u001fe\u0012\b\u0018]\te\f+;\u0000\u0019\t9;%\u000e\u000f@<>/\u00150K7\u00140\u0001Di\u00077\u0006\n7[-\u0005\u0015\u000f\u0017^6;\u0006\u0001\u000ex8 \u0007\u0006\u001bWN] \u0014\u000ec/\u0015\u001cTOP'(\u001a\"t\u0005G^\u0017\u0002\u0013[\b\t\u0015dH\u0000\u000e\u000e\u001d\u0016\u0006\u0000\u000e\u001b~",
         "Q_Z\u001at\u000e\u0001_\u0010\u0003\u001fUR\u0013\u0001\u001bsg\u0004R\\C/0\u0001\u000b\b\u001dp\\GS]\r\u001f^\u000fT\u0007\u0017!\u000e\u000f\u001e\u001e|",
         "^p}#Gc\b{;r.y\u001fg!?.'\nv',BaR#7C\u0010}\u0007~)/V%RnF}Jp\u000fp*;\u0012%\u001f\u001f",
         "67O(L3h|\rcq6kp\u0015t\u001d\u000497L#@Smh\u0010qOl|1\r|q",
         "n\b\n*6N8\u0003L{_H9+\\%%Y3\u001c1t;]?\b]2c\b/g\u000f.6U1\u000bIvcE^",
         "\u001bH\u001b\u0005.lMC]TGsJA [#\u007fJHL\u001d{*Z'\u001e\u0001.wDKXY{g+\u0019D\f&yG_\u001cY6\u0016",
         "*askQ\u0001|j5:8\u0000{hH5\\\u0012{a$s\u0004Gk\u000evoQ\u001aub07\u0004\n\u001a",
         "4G\u007f\u0014AsbL9E(ucr-\u0018I`bSDJL`eG(\f\u00145u(z\u0010AhkD<H\u0014x\u0004",
         "}B\u0001\u0005L\\+IGT%M*V:[AO,BV\u001d\u0019\u001a<-\u0004\u0001LG\"ABY\u0019WM",
         "|'|b\u001e\u0007?#)n\u007f\u001d(%r8\u0013/{a/n\u007fB(0*:\u0003\u0017.(-_CA=2q-\rA='\u0012",
         "ti\u007f*\u00150dbv%o'w$m!\u0003\u0015#`<~o-{?n?\u001f\"ugrF",
         "SXNKc%\u0010\\\u001bG\u0002?\u0007Z@\u0011n\rP\u001d\u001bO2ZTBI\u0017m6\u0012\u001a\u001c\u0007\u0002",
         "jI>C\u00041:ItZoji\u0005eB\u0003X5I4%Qkm\u0018jI\u001738\b\u0005\u001b\u000bfe\u0016i]S3uy;A\u0006nk\u0015}\u0019S~\u0004\u00175\u001e\td:G5T\u0010\u000f",
         "YM}\u007f\u001bSG\u0017i+`\n\\QRw\u0010\u00165\u0016-b\u000b\tGX-b\u001ej",
         "E\b;#\u000b\u0007\u000fUy9jR\u0013Ld<\u0006`C\r;kj\u000bO\u000bm=\rU\u0000\\o[",
         "\\>\u0019\u0001D\u000e\u0000uJ\u001axW\u0012`\u0006G!r\u0002\bM\u001a\u001e_O}\u000f\u0017!]b6\u0014%?CR\u000e09\u0007qu\u00144;\u0017oO|.;>rr4\u0014C)v\u0006\u0016I#\th_0;(\u0011\bo53!IpbwF\u001e@S[0J\u0004\u0002W\u0004v:\u001e?Xb=G\u001c1ncu\u0014\u0001\u0015\u000er\u0003\rzFVW-\u0019\u0016\u0000\u000e\u0002=vD\u001c[_#\u001a\u0002D\u000eOL\u0015\u001e\u001e\\R/\r\u0014\nK>",
         "0}8\u000e5*0q6~o7}a5\u0012]a8;b~x!joh\u0004o?x\u0001",
         "a{8c\u001f]>hl !X:c2U@@&Y:SFA7a0\u001f\u001cM4\u007f8u@\u0004`k]!EU<j1g\u001d\u0000,\u0005",
         "v>\u0014bk\"+fWs\u0015\"e#0MD,\u001b2\nQs&)l\u0005mt:\u0007^5hY=\u0015aP`h}\u0005D5qY!1f\u0014r\\\f&J\u00156t;4]Tp,8\"]]Rp\u0002\u0002^.5N;vr\rR\u007f*\u000eT\u001dTE\u001e\u0013j*fv\u00152J\u000bTi\u001c'q\u00172*\u0001\u0003n)\r$7q?\u0005gk%-kl<i-90\u001c<e#I1\bdt(%wP1dG+7\u00003ox8l\u00151\u0015",
         "\u000eW8pcT\u001f\u000e%}]\u000e\bO=u1<\\\u000bg/]\u0000\u0001V?,b\u0011XK2\u0012c\u000f\fR2~%WYB]",
         "I][\u000fR7KMU^2>DQD\u0001^\f\u0019\u0013\u001c^2:\u0019\u0016\u0019WSbHT\u0014f\\k\u0012KOX\fkXR$\tM1\u0013\u0016H\u0019\u0003b\u0015-",
         "0f*o6\u001asb\u007fcW\u0000dd$5;23$thge5!<94\u0017{!<,W",
         "\u007f?ftNA!t$?sD\"x<(\u001fvv4c~C!$`9-M\u001e59$ s"
      };
      g = var4;
      String[] var5 = new String[75];
      var5[5] = "java/lang/Boolean";
      var5[6] = "java/lang/Integer";
      var5[8] = "java/lang/Long";
      var5[9] = "java/lang/Double";
      var5[14] = "java/lang/Float";
      var5[29] = "java/lang/Void";
      h = var5;
   }
}
