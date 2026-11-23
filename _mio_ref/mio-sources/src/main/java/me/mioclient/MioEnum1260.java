package me.mioclient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public enum MioEnum1260 implements MioContract1193 {
   SPHERE("Sphere") {
      @Override
      public List m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(NukerModule var1) {
         ClientPlayerEntity var2 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var10002 = ((Entity)var2).getEntityPos();
         MioType0042 var3 = var1.m$$sJyc0HTNmWYHvmci4nBBGM3wv6QJO3hqsCQQ5uhLfgV1TDlMUiInjeQvnpuXqZgeisXr3IdwPRWiMj2sYh3mirCjd5sb8fy7N;
         Float var4 = (Float)var3.getValue();
         float var10003 = var4;
         boolean var7 = true;
         float var6 = var10003;
         Vec3d var5 = var10002;
         return new ArrayList(
            MioType1312.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6, var7)
         );
      }
   },
   TUNNEL("Tunnel") {
      private static final long a = 839444295121035869L;

      @Override
      public List m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(NukerModule var1) {
         ArrayList var2 = new ArrayList();
         int var9 = (int)a;
         MioType0042 var8 = var1.m$$tbjqkkSpqYTdYqilbX5FUL1jEPsq8PnTubBVW9JkLgmIg2A9T0bprThATfjJdqmuO22ldtD35rqWXaLyaNO7pZlqNcn1YZeUd;
         double var10000;
         if (var8.m$$CRmrd9yVBcYcYGwgLJvyjfcYbvaz3hKDOBBymOwAfcybntzn0iCfVh2GcfPYbW91Mw42zkCK9fN2BalysVjyYTDsWJL0Op5SK(var9)) {
            ClientPlayerEntity var10 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var11 = ((Entity)var10).getHeight();
            var10000 = Math.ceil(var11);
         } else {
            MioType0042 var13 = var1.m$$tbjqkkSpqYTdYqilbX5FUL1jEPsq8PnTubBVW9JkLgmIg2A9T0bprThATfjJdqmuO22ldtD35rqWXaLyaNO7pZlqNcn1YZeUd;
            Integer var14 = (Integer)var13.getValue();
            var10000 = var14.intValue();
         }

         double var3 = var10000;
         int var5 = 0;

         while (true) {
            var10000 = var5;
            MioType0042 var15 = var1.m$$sJyc0HTNmWYHvmci4nBBGM3wv6QJO3hqsCQQ5uhLfgV1TDlMUiInjeQvnpuXqZgeisXr3IdwPRWiMj2sYh3mirCjd5sb8fy7N;
            Float var16 = (Float)var15.getValue();
            double var17 = var16.floatValue();
            if (!(var10000 <= Math.ceil(var17))) {
               return var2;
            }

            for (int var6 = 0; var6 < var3; var6++) {
               ClientPlayerEntity var19 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               BlockPos var7 = ((Entity)var19).getBlockPos();
               int var21 = var6;
               BlockPos var20 = var7;
               var7 = var20.up(var21);
               ClientPlayerEntity var22 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               Direction var10001 = ((Entity)var22).getHorizontalFacing();
               int var25 = var5;
               Direction var24 = var10001;
               BlockPos var23 = var7;
               var7 = var23.offset(var24, var25);
               BlockPos var27 = var7;
               ArrayList var26 = var2;
               var26.add(var27);
            }

            var5++;
         }
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   },
   QUEUE("Queue") {
      @Override
      public List m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(NukerModule var1) {
         int var3 = 1450584257;
         NukerModule var2 = var1;
         MioType0414 var10000 = var2.m$$GIkV5MX3pGsZUukQ8njTTlqUkgh3aG5zxMJ3sSR9sfdy8xfdB4ZJ3A6WK3QeqQz01I8fTeiLv2WRP4fcd7uEdeDaJAE45bsg6(var3);
         MioType0042 var4 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$mJw4MMIjo48eRllrUFq4OY1BuZz4acB4W5qCbqzktO8IVmu0pH5C1PnlXRRHVmCvUU0yNo7lb9c4mJIGKCztwu4oqXFyfhDRf;
         Boolean var5 = (Boolean)var4.getValue();
         boolean var10001 = var5;
         int var8 = -1466244786;
         boolean var7 = var10001;
         MioType0414 var6 = var10000;
         return var6.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq(var7, var8);
      }
   },
   CROSSHAIR("Crosshair") {
      @Override
      public List m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(NukerModule var1) {
         if (MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget instanceof BlockHitResult var2
            )
          {
            BlockHitResult var4 = var2;
            BlockPos var5 = var4.getBlockPos();
            return new ArrayList<>(Collections.singletonList(var5));
         } else {
            return Collections.emptyList();
         }
      }
   };

   private static SpeedMineModule speedmine;
   private final String m$$UEUuWu1K2koN0V0KW0L7B5CQOjfkGFiLY9UvyDJ2U3u5ib5XGb52qv5cQ50ju1k5LQjTUsx6aOvch79828Mz1cC4HtNfwa0S3;

   MioEnum1260(String var3) {
      this.m$$UEUuWu1K2koN0V0KW0L7B5CQOjfkGFiLY9UvyDJ2U3u5ib5XGb52qv5cQ50ju1k5LQjTUsx6aOvch79828Mz1cC4HtNfwa0S3 = var3;
   }

   @Override
   public String getName() {
      return this.m$$UEUuWu1K2koN0V0KW0L7B5CQOjfkGFiLY9UvyDJ2U3u5ib5XGb52qv5cQ50ju1k5LQjTUsx6aOvch79828Mz1cC4HtNfwa0S3;
   }

   public abstract List m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(NukerModule var1);

   // $VF: synthetic method
   private static MioEnum1260[] m$$9zetsjU8HvnMTeKe67xc5E1nlr8oHzJAnbLLtH8rF1l0WSFKT6XOvFSrQppDyM5JsPny6itlLLHZY7HT3cKzcFgcXXuivsUd6() {
      return new MioEnum1260[]{SPHERE, TUNNEL, QUEUE, CROSSHAIR};
   }
}
