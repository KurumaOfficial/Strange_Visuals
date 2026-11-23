package me.mioclient;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;

public enum MioEnum0791 implements MioContract1193, MioContract1416 {
   FAST(
      "Fast",
      new Vec3d(
         MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2,
         MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2,
         MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2
      )
   ),
   X2(
      "X2",
      new Vec3d(
         MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2,
         0.05,
         MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2
      ),
      new Vec3d(
         MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2,
         1.0,
         MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2
      )
   ),
   X4("X4", new Vec3d(0.05, 0.05, 0.05), new Vec3d(0.05, 0.05, 0.95), new Vec3d(0.95, 0.05, 0.05), new Vec3d(0.95, 0.05, 0.95)),
   X8(
      "X8",
      new Vec3d(0.05, 0.05, 0.05),
      new Vec3d(0.05, 0.05, 0.95),
      new Vec3d(0.05, 0.95, 0.05),
      new Vec3d(0.05, 0.95, 0.95),
      new Vec3d(0.95, 0.05, 0.05),
      new Vec3d(0.95, 0.05, 0.95),
      new Vec3d(0.95, 0.95, 0.05),
      new Vec3d(0.95, 0.95, 0.95)
   );

   private final List m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt = new ArrayList();
   private final String m$$CqwTbyDXhwoZjdygg8tk8fxVjuFjBHBFuMAPWsHR3mw6210wj6slup3cydxytkbeipcJbhu7bEhJ8Yk3MhiL09ukEqHQa0UiG;

   MioEnum0791(String var3, Vec3d... var4) {
      this.m$$CqwTbyDXhwoZjdygg8tk8fxVjuFjBHBFuMAPWsHR3mw6210wj6slup3cydxytkbeipcJbhu7bEhJ8Yk3MhiL09ukEqHQa0UiG = var3;
      List var10000 = this.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt;
      Vec3d[] var5 = var4;
      List var7 = Arrays.asList(var5);
      List var6 = var10000;
      var6.addAll(var7);
   }

   public List m$$e7Qs5d79XSoKfloe5TKVERiFm5QXhmKk8VRQOfyIDq6cA7bvR6etzY3GA1KluVBK5XkTwa9aXthYvdRQGby9mjJE5PJG7mFlc() {
      return this.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt;
   }

   public List m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(BlockPos var1) {
      MioEnum0791 var2 = this;
      List var3 = var2.m$$e7Qs5d79XSoKfloe5TKVERiFm5QXhmKk8VRQOfyIDq6cA7bvR6etzY3GA1KluVBK5XkTwa9aXthYvdRQGby9mjJE5PJG7mFlc();
      Stream var10000 = var3.stream();
      Function<Vec3d, Vec3d> var5 = var2x -> {
         BlockPos var3x = var1;
         Vec3d var5x = Vec3d.of((Vec3i)var3x);
         Vec3d var4x = var2x;
         var2x = var4x.add(var5x);
         if (this == X4) {
            ClientPlayerEntity var6x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            double var10000x = ((Entity)var6x).getEyeY();
            BlockPos var7x = var1;
            if (var10000x > ((Vec3i)var7x).getY() + 1) {
               double var13 = 0.0;
               double var11 = 0.9;
               double var9 = 0.0;
               Vec3d var8x = var2x;
               return var8x.add(var9, var11, var13);
            }
         }

         return var2x;
      };
      Stream var4 = var10000;
      var10000 = var4.map(var5);
      Collector var7 = Collectors.toList();
      Stream var6 = var10000;
      return ((java.util.List) (java.lang.Object) (var6.collect(var7)));
   }

   public List m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BlockPos var1, Direction var2) {
      ArrayList var3 = new ArrayList();
      List var6 = this.m$$xJLKZiyfq2Hr7M8TPXKjxGePn0FiyCAMDuKpfKdqZ4sqWHMZqOtbzkVtwvXRL0N5DvGibBjaNzobJHyDuCtiGvKIcUScjWyBt;
      Iterator var4 = var6.iterator();

      while (true) {
         Iterator var7 = var4;
         if (!var7.hasNext()) {
            return var3;
         }

         Iterator var8 = var4;
         Vec3d var5 = (Vec3d)var8.next();
         Direction var9 = var2;
         int var10001 = var9.getOffsetX();
         double var10 = var5.x;
         int var14 = (int)Math.round(var10);
         int var13 = var10001;
         MioEnum0791 var12 = this;
         if (!var12.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13, var14)) {
            Direction var15 = var2;
            var10001 = var15.getOffsetY();
            double var16 = var5.y;
            int var20 = (int)Math.round(var16);
            int var19 = var10001;
            MioEnum0791 var18 = this;
            if (!var18.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19, var20)) {
               Direction var21 = var2;
               var10001 = var21.getOffsetZ();
               double var22 = var5.z;
               int var26 = (int)Math.round(var22);
               int var25 = var10001;
               MioEnum0791 var24 = this;
               if (!var24.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var25, var26)) {
                  BlockPos var27 = var1;
                  Vec3d var29 = Vec3d.of((Vec3i)var27);
                  Vec3d var28 = var5;
                  Vec3d var31 = var28.add(var29);
                  ArrayList var30 = var3;
                  var30.add(var31);
               }
            }
         }
      }
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(int var1, int var2) {
      return var1 == 1 && var2 == 0 || var1 == -1 && var2 == 1;
   }

   @Override
   public String getName() {
      return this.m$$CqwTbyDXhwoZjdygg8tk8fxVjuFjBHBFuMAPWsHR3mw6210wj6slup3cydxytkbeipcJbhu7bEhJ8Yk3MhiL09ukEqHQa0UiG;
   }

   // $VF: synthetic method
   private static MioEnum0791[] m$$oD6N2vPiO2PgKUzmcOsVdbZ0E8bFU3QT8PGakmziHYDKNqO5DKNz7dd712BU8dLDoazWFIl9p1zujdROLzBVthMg5ZDT9sSuV() {
      return new MioEnum0791[]{FAST, X2, X4, X8};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
