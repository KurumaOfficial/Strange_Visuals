package me.mioclient;

import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class MioType0744 implements MioContract1416 {
   private static int protectionSeed = 1086089941;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   private MioType0744() {
   }

   public static BlockHitResult m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0462 var0) {
      int var2 = -1472234079;
      MioType0462 var1 = var0;
      Vec3d var10000 = var1.m$$sxZRtywKqPOYMm648Sri2KVz6mXphvQeQLTEtBwjIAv6cfap0qxOAQxEDcDluJftFtMNiVxzAKA10ZALmGxBKElfmmdhr5L7D(var2);
      int var4 = 1299681741;
      MioType0462 var3 = var0;
      Vec3d var10001 = var3.m$$eZcuGnTtFM3ZXfZPnisSEGw1l5M9NrNA7paYr2ysL2f240VpcRpUkZF1J4hXl3f7vFacQTzw71c2BZp006lrCSF7pZr42wXFc(var4);
      BiFunction<MioType0462, BlockPos, BlockHitResult> var10003 = (var0x, var1x) -> {
         BlockPos var6x = var1x;
         ClientWorld var5x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var2x = ((World)var5x).getBlockState(var6x);
         int var8x = 1297264527;
         MioType0462 var7x = var0x;
         MioContract1705 var10000x = var7x.m$$qCZyJPX3UP1pJOnf3NOxGN9yvT104Zy4FS45le8dGHJRSd19q348PSj5wb474HopPVFYU72oxREIhTETbcCBUPWWfiobCwNBd(var8x);
         BlockState var11 = var2x;
         BlockPos var10 = var1x;
         MioContract1705 var9x = var10000x;
         MioEnum0359 var3x = var9x.test(var10, var11);
         if (var3x == MioEnum0359.IGNORE) {
            Block var12 = Blocks.AIR;
            var2x = var12.getDefaultState();
         } else if (var3x == MioEnum0359.SOLID) {
            Block var13 = Blocks.BEDROCK;
            var2x = var13.getDefaultState();
         }

         BlockPos var17 = var1x;
         ClientWorld var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var15 = var2x;
         MioType0462 var14 = var0x;
         VoxelShape var4x = var14.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var15, (BlockView)var16, var17
         );
         ClientWorld var28 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         int var19 = -1472234079;
         MioType0462 var18 = var0x;
         Vec3d var10001x = var18.m$$sxZRtywKqPOYMm648Sri2KVz6mXphvQeQLTEtBwjIAv6cfap0qxOAQxEDcDluJftFtMNiVxzAKA10ZALmGxBKElfmmdhr5L7D(var19);
         int var21 = 1299681741;
         MioType0462 var20 = var0x;
         Vec3d var10002 = var20.m$$eZcuGnTtFM3ZXfZPnisSEGw1l5M9NrNA7paYr2ysL2f240VpcRpUkZF1J4hXl3f7vFacQTzw71c2BZp006lrCSF7pZr42wXFc(var21);
         BlockState var27 = var2x;
         VoxelShape var26 = var4x;
         BlockPos var25 = var1x;
         Vec3d var24 = var10002;
         Vec3d var23 = var10001x;
         ClientWorld var22 = var28;
         return ((BlockView)var22).raycastBlock(var23, var24, var25, var26, var27);
      };
      Function<MioType0462, BlockHitResult> lambdaLocal9 = var0x -> {
         int var3x = -1472234079;
         MioType0462 var2x = var0x;
         Vec3d var10000x = var2x.m$$sxZRtywKqPOYMm648Sri2KVz6mXphvQeQLTEtBwjIAv6cfap0qxOAQxEDcDluJftFtMNiVxzAKA10ZALmGxBKElfmmdhr5L7D(var3x);
         int var5x = 1299681741;
         MioType0462 var4x = var0x;
         Vec3d var7x = var4x.m$$eZcuGnTtFM3ZXfZPnisSEGw1l5M9NrNA7paYr2ysL2f240VpcRpUkZF1J4hXl3f7vFacQTzw71c2BZp006lrCSF7pZr42wXFc(var5x);
         Vec3d var6x = var10000x;
         Vec3d var1x = var6x.subtract(var7x);
         int var9x = -1472234079;
         MioType0462 var8x = var0x;
         var10000x = var8x.m$$sxZRtywKqPOYMm648Sri2KVz6mXphvQeQLTEtBwjIAv6cfap0qxOAQxEDcDluJftFtMNiVxzAKA10ZALmGxBKElfmmdhr5L7D(var9x);
         double var14 = var1x.z;
         double var12 = var1x.y;
         double var10 = var1x.x;
         Direction var10001x = Direction.getFacing(var10, var12, var14);
         int var17 = 1299681741;
         MioType0462 var16 = var0x;
         Vec3d var18 = var16.m$$eZcuGnTtFM3ZXfZPnisSEGw1l5M9NrNA7paYr2ysL2f240VpcRpUkZF1J4hXl3f7vFacQTzw71c2BZp006lrCSF7pZr42wXFc(var17);
         BlockPos var21 = BlockPos.ofFloored((Position)var18);
         Direction var20 = var10001x;
         Vec3d var19 = var10000x;
         return BlockHitResult.createMissed(var19, var20, var21);
      };
      BiFunction<MioType0462, BlockPos, BlockHitResult> lambdaLocal8 = var10003;
      MioType0462 var7 = var0;
      Vec3d var6 = var10001;
      Vec3d var5 = var10000;
      return (BlockHitResult)BlockView.raycast(var5, var6, var7, lambdaLocal8, lambdaLocal9);
   }

   public static HitResult m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Vec3d var0, float var1, float var2, float var3
   ) {
      float var4 = var2 * MioType0239.m$$z0scFQClLtZ79qZC8oGE3g1m3Ej1b1NxJFbCoV6dUF0Lh392gEJdsOh86IceN82H8XrYtTBHzsxJBKFgB6ByJ9GvNsl0bsjSW;
      float var5 = -var1 * MioType0239.m$$z0scFQClLtZ79qZC8oGE3g1m3Ej1b1NxJFbCoV6dUF0Lh392gEJdsOh86IceN82H8XrYtTBHzsxJBKFgB6ByJ9GvNsl0bsjSW;
      double var12 = var5;
      float var6 = MathHelper.cos(var12);
      double var14 = var5;
      float var7 = MathHelper.sin(var14);
      double var16 = var4;
      float var8 = MathHelper.cos(var16);
      double var18 = var4;
      float var9 = MathHelper.sin(var18);
      Vec3d var10 = new Vec3d(var7 * var8, -var9, var6 * var8);
      double var10001 = var10.x * var3;
      double var10002 = var10.y * var3;
      double var25 = var10.z * var3;
      double var23 = var10002;
      double var21 = var10001;
      Vec3d var20 = var0;
      Vec3d var11 = var20.add(var21, var23, var25);
      ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      RaycastContext var28 = new RaycastContext(
         var0,
         var11,
         ShapeType.OUTLINE,
         FluidHandling.NONE,
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
      );
      ClientWorld var27 = var10000;
      return ((BlockView)var27).raycast(var28);
   }

   public static HitResult m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ClientPlayerEntity var0) {
      int var3 = 1841659768;
      boolean var2 = true;
      ReachModule.m$$AMN71RvqEGcWfZeS3juoiW5zF7SjsgFrx6yxM8mwYvtvXRjmBk88C2FtcVXSbctJuUpmtqVuZtRsfyUe6Ih9I6gaMeaaBEMx1(var2, var3);
      float var10001 = MioType0910.m$$prPi2tHC0EYQljFJ16N5j4EvTMzL3nDvWq94gazwdu0ffDOpwf2BPeezgzxDqvE0kBW9GT9342CR2fn3elCKD4wV2FnvCf5J3();
      MinecraftClient var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
      Entity var7 = var4.getCameraEntity();
      float var6 = var10001;
      ClientPlayerEntity var5 = var0;
      HitResult var1 = var5.getCrosshairTarget(var6, var7);
      int var9 = 1841659768;
      boolean var8 = false;
      ReachModule.m$$AMN71RvqEGcWfZeS3juoiW5zF7SjsgFrx6yxM8mwYvtvXRjmBk88C2FtcVXSbctJuUpmtqVuZtRsfyUe6Ih9I6gaMeaaBEMx1(var8, var9);
      return var1;
   }

   public static int m$$2lbJh2rtoTas6dPD01DrOUB73A6nmGMZEvj3XkidlhgLlYpEyhRHuKEfXnCw2pAtK6YetpxiynFJhhYvRY1Uf54clDYscUSTS(int var0) {
      ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10003 = ((Entity)var2).getEntityPos();
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var10006 = ((Entity)var3).getX();
      ClientWorld var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      double var10007 = ((WorldView)var4).getBottomY();
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      RaycastContext var7 = new RaycastContext(
         var10003,
         new Vec3d(var10006, var10007, ((Entity)var5).getZ()),
         ShapeType.COLLIDER,
         FluidHandling.NONE,
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
      );
      ClientWorld var6 = var10000;
      BlockHitResult var1 = ((BlockView)var6).raycast(var7);
      ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var12 = ((Entity)var8).getY();
      BlockHitResult var9 = var1;
      double var10 = var12 - ((HitResult)var9).getPos().y;
      return (int)Math.round(var10);
   }

   public static int m$$SKrzzlcdgguEe8fuTN0lSXbBPhOvanzHgWhHtU8pdkrkvjlHYtn1tGrL4sQyOrub7wWDr4rI3jUjhROBeSozMBzpFACrmffvc(int var0) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var4 = ((Entity)var3).getY();
      int var1 = (int)Math.round(var4) + 1;
      ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10003 = ((Entity)var6).getEntityPos();
      ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var10006 = ((Entity)var7).getX();
      int var8 = (-560810688 - (protectionSeed & ~var0) ^ ~var0) - (protectionSeed & var0);
      double var10007 = MioType1312.m$$Q0ZlnU9ET4BYXwCuPYJSeSphQ9jbXisulgRcCg0kvy7WAcn1F6bFHFleMNyGgxUcjAsRJvZAchcPjRhmayhqIWQWzvNs9IXSO(var8);
      ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      RaycastContext var11 = new RaycastContext(
         var10003,
         new Vec3d(var10006, var10007, ((Entity)var9).getZ()),
         ShapeType.COLLIDER,
         FluidHandling.NONE,
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
      );
      ClientWorld var10 = var10000;
      BlockHitResult var2 = ((BlockView)var10).raycast(var11);
      BlockHitResult var12 = var2;
      BlockPos var13 = var12.getBlockPos();
      return ((Vec3i)var13).getY() - var1 - 1;
   }

   public static boolean m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(Entity var0, int var1) {
      Entity var6 = var0;
      Box var2 = var6.getBoundingBox();
      float var3 = 0.0F;

      while (true) {
         int var7 = (1544674215 + (~var1 & protectionSeed) ^ var1 >>> 3) - 49392468;
         if (!(var3 <= Float.intBitsToFloat(var7))) {
            return false;
         }

         double var9 = var2.minY + (var2.maxY - var2.minY) * var3;
         Box var8 = var2;
         List var4 = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8, var9);
         int var5 = 0;

         while (true) {
            List var11 = var4;
            if (var5 >= var11.size() - 1) {
               int var18 = (
                     (((-1290830987 ^ protectionSeed + var1) >>> 7 | (-1290830987 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                        | (((-1290830987 ^ protectionSeed + var1) >>> 7 | (-1290830987 ^ protectionSeed + var1) << 25) ^ var1) << 29
                  )
                  ^ protectionSeed;
               var3 += Float.intBitsToFloat(var18);
               break;
            }

            ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var10000 = ((Entity)var12).getEyePos();
            int var14 = var5;
            List var13 = var4;
            Vec3d var10001 = (Vec3d)var13.get(var14);
            int var17 = (727688324 + (~var1 & protectionSeed) ^ var1 >>> 3) - 49392468;
            Vec3d var16 = var10001;
            Vec3d var15 = var10000;
            if (m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var15, var16, var17)) {
               return true;
            }

            var5++;
         }
      }
   }

   public static boolean m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Vec3d var0, Vec3d var1, int var2) {
      ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      RaycastContext var4 = new RaycastContext(
         var0,
         var1,
         ShapeType.COLLIDER,
         FluidHandling.NONE,
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
      );
      ClientWorld var3 = var10000;
      BlockHitResult var5 = ((BlockView)var3).raycast(var4);
      return var5.getType() == Type.MISS;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         -4839126617752256119L,
         -8032229454046439407L,
         5880580761158446672L,
         3467669834841616112L,
         1573522288908012128L,
         8080688352013154315L,
         5273359245112461859L,
         -432168349764493968L,
         -3548234830428874625L,
         6207600883417092457L,
         -2021255000251750920L,
         -6775580178610542404L,
         3565759406229240173L,
         -6360931254498331003L,
         -2853751131790661327L,
         -7679688985476086767L,
         356329684284972736L,
         -5029620676964475670L,
         5719265207401094535L,
         -1830073119158396474L,
         4955117675657175552L,
         2718213907596856369L,
         -4687623540551525549L,
         -7416065005803863906L,
         -405960443675577471L,
         4865481435462340195L,
         -5258633751643309264L,
         7097700350282897556L,
         2028888469697527987L,
         2181197937480329266L,
         -3542652311863089817L,
         -1977679104374932518L,
         -9108111653050517779L,
         6655748257705829967L,
         815575442388341995L,
         8183361226707415698L,
         431690225712399701L,
         -6524027980974574690L,
         5009359321185741608L,
         1527027275855177520L,
         3525591761711585582L,
         840841543175991331L,
         -5958818435485520944L,
         1876184789156323726L,
         5533280112986369740L,
         -2236044064220186575L
      };
      c = var0;
      Integer[] var1 = new Integer[46];
      d = var1;
      long[] var2 = new long[]{6045085232981620248L, -5860955482368909600L, 4004777496846679447L, 8662300610681373281L, 1543695263435074848L};
      e = var2;
      Long[] var3 = new Long[5];
      f = var3;
      Object[] var4 = new Object[]{
         "\u001dCFInJ\u001dCQ\u0015bE\u0007\bQ\u000bbP\u0000y\u0004T;",
         "Ld\u0014IedLd\u0003\u0015ikV/\u0003\u000bi~Q^S^=4",
         "\u000bW~G\u00162\u000bWi\u001b\u001a=\u0011\u001ci\u0005\u001a(\u0016m9PMn",
         "\u001e)27$l\u001e)%k(c\u0004b%u(v\u0003\u0013t*p!\u0013 'j:ZBxv",
         "(\u0012h'q\u0005&\u001b//v\u001ek\u001abn])22#&S\\\n\u001a\u0003yt-*\u0013\u0017,VRs0\"!a;7@1>-\u0004'\u0004.\u001cQ/\u000b\u0011 \rZ%\u0007@3 Z%\u001d3! y96\u0016\u0012\rY=\u0000\u0000/rU#\u0014\u0015-\u000bR]w\u0010.\u001c.31'\f&\u007f\fq\"q\u0007T\u000f\u0011N\u0003\u0007Y",
         long.class,
         int.class,
         "3#\u0004-fy3#\u0013qjv)h\u0013ojc.\u0019C68\"",
         double.class,
         float.class,
         "ma\u001d5\u0006Ima\ni\nFw*\nw\nSp[[/X",
         "cX3\u001f\u0015\u0015mQt\u0017\u0012\u000e P9V;8{\ri0\u0018+a~\\\u001a\u001a\u0017Gzk9\u0016\u0017VO,\u0004\u000e\n;\u000ee6\t19{Y\u001e.\"iJq%\u0004\u001b@GL;\u000b\u0017aNY\u0010\n\u0010K|Q\u0003&\u0017@il5\f\u0011|\fj1\bOfLu4D\u001dF{H4\u001e\u0017Cy[\u000b7\u001eaqR!\u0013",
         "x.@QChx.W\rOgbeW\u0013Ore\u0014\u0006I\u00161",
         "+}\u0003Z\u0003\u0012+}\u0014\u0006\u000f\u001d16\u0014\u0018\u000f\b6GFM\\I",
         "9|?e1[9|(9=T#7('=A$Fyxo\n",
         ">Cwp\u001dg>C`,\u0011h$\b`2\u0011}#y1hE",
         "\\Z\u0013*2u\\Z\u0004v>zF\u0011\u0004h>oA`U6k$",
         "~s\u001cF{\rpz[N|\u0016={\u0016\u000fj(_]hBk\u0004b$zY%/+BbsY\bkQW{|RU\u007fKhS/Wcy[t)wgh\u001fa\u0013D^\u007fqc-gtH@D\u0016d`jy^R]#v]U\u000bqTXJ\\\u0018|txck&fUFBU\u0014X_Q~A\u0001yAKif",
         "=\u0019)Reu3\u0010nZbn~\u0011#\u001bOk'(eFHB8\u000bhef~)\u001b`\u0007xqh\u001a\u007fifo\u0016\u0016EwN\\%1Fo[i\u0018.4R{,bM7Hf,#\u0010rO?y)\u0018\u007fFxq2\u0019nOoP2\u0014r\bn_86?fg)\u001d\u0014ns<#%\u0017BNDK1LRVK",
         "\u0012/Uf]_\u0012/B:QP\bdB$QE\u000f\u0015\u0016|\u0006",
         "Ae\u0016o)7Jj\u0007 J:_l",
         "\u0000\u0010Jf*e\u000e\u0019\rn-~C\u0018@/(a*FU~\te_\u001aVx\nf\t<\ng-l \u001a)^\u000b^U\u0019/C{L\u001a\u00145@/IU\u0005,=\bf\u0017<.H\u0001a 3\u00172\u0017{\u0018\u0006*m\u0005c\u000bC\ra\u0014P[\u0003\t}4d\u0015\u001c%f2d7\u0004\nC\u0010D\u000fA\u0015r0]?\u001d\u0005X\u0004",
         "&\u0006k\u0017l5&\u0006|K`:<M|U`/;<.\u000b8k",
         "\u0004R\u001b\u0017\u0012\r\u0004R\fK\u001e\u0002\u001e\u0019\fU\u001e\u0017\u0019h]\nF",
         "V\u00137D!:V\u0013 \u0018-5LX \u0006- K)p[|",
         "\u0017\u001d\u0004r\t\u0018\u0019\u0014Cz\u000e\u0003T\u0015\u000e;(\u0013\u0010 g*$\u0003\u0015=G[39\f\u001aaj61\u000eIpH\u00018\r;^|\u001a\u0019+3Sr&>\u001bOR[.@77y[\u0012\u0012?\u0001\u001c|\u001a \u001bN@\\\u0012:,3Nl\u0013\u001b\u001e=LR\u0013E >\u001dX9O2\u000e_(\u0006-\u0011/ll\u000b\u001e\u0013\u0013a^V",
         boolean.class,
         void.class,
         "bDx\u00166,|LbYT0{Q",
         "!|kT<v/u,\\;mbta\u001d\u0005]{[\u0014o\u001ak\u0003qtT p\na/\b3H$TtM `$)'w\u0006a\u001d.<J-M5U\u0016U\u0019+\u0016qvh\u0019j8P\u000es8`\nx\u0000w\rk<`va4]\u000bz\u0015\u007f\u001f_4{pa?N\u0015(\u0010X>}/N\u0017j\u0017W?.#t;",
         "\u0001`s(\na\u0001`dt\u0006n\u001b+dj\u0006{\u001cZ55_",
         "w\u0013\u0004\u000f\"\u0002|\u001c\u0015@J\u0002r\u0013\u0006",
         "{j2C\u000eyucuK\tb8b8\n6&Lcr{^SB;^w?aUzLw-Es\\lF6/|mDG\u0014czhNM$q&djWPAWlr\u001f! tITh\u000bs[Aei\u0000nClvo\u0014D\\yFo\u0004~u_v|\u000f{wvt_.AGXfX)e/FD}(",
         "^P\u001b4]mU_\n{<c^T\u000e!",
         "--)qZ03%3>\u00120)/+y\u001b+i\u000e6V\u0001+$86\u007f\u001a",
         "x(GR|{f ]\u001d4{|*EZ=`<\u000fD]1z{&_",
         "1\u0003IS'$1\u0003^\u000f+++H^\u0011+>,9\u000fN\u007f}",
         "?5Q\u0006\u007f{?5FZst%~FDsa\"\u000f\u0017\u001b%&",
         "\t\u0004\u001dZ>(\u000f\u0014\u001e\bDqY\u0016F\f(C\rW\u001dTx\u0014\nS\\\u0002>oTQJ\u0005D*NV\u0019R=%Y\nXk",
         "p+LZ<i{7\u0019SXhq:\u0012Z4Z#}K\ri\r#)\r\u000027~wI@X",
         "5&\n_j\u0014g8\u0010PSR?:\u0013PS\u0016a=\u001cF(Hc+\u001b<hJ&8\tB+Ce6u",
         "e\u0001_r\u0010\u001b<J\u0006 )\u00192DX*E+f\u0007\u0007r\u0019|`WGpCF=\t\u00030)\u0004>\u0001Y'\u0017E&Q\\M@LcD\u00050H\u0001`W8w\u0010\u001b`\u0001_.[B28",
         "{\u0011\u000b=D^g\t\u0018w8Kx\u0003\u0018\u0005\u0004Vb\u0014\u001aiAZb\u0003u",
         "Hg \u0012~l\u0013e!\u000b\u000evE z\u001ebD\u0011a$A\u000e}Gbv\u0010oz\u0017c*y",
         "iCF\u0000\u00154}W\u0017\u0004/dk@<\u0003S~Q[8\u0006Hlq<J\u0004T`bP\u000f\bTw\r\u0002\f^\u0010<t\r\u001b\u0002Q\u0005",
         "xPI%n\u0013!Q\u0019W4C;N@;\u0006\u001e|\u0014\u001fW8\u001e{R\u001a*0SxA'g7\u0017)\u0013\u00170a@(.",
         ";\u0003#\nVs:\u0005$\u0004oDDGK)\u000e}o\\'\"R/~\u007fE<POYX~\u0003\n.=\u007f}\n\u001e.Y\u007f \u0018&MqaJE\u0010OIrs\u0013\u0012rB\u0001pD!{NXU\u0002#lYPG$7m_o+2+s@\u0000x\u0002\u001dx<|}%?Pn\u0006K#/}JxjA/f`sZxTt~@f\u0006\u0017}=N\u001aD\tmePv\u0001\u0005mr?",
         "{{E\u0018P\u000f&%\u0001X:P)hZBVb},\u0001\u001c:\u000b}nS_AU\u007fxT%\u0004\f>}@^Z\u000e(z:\u001b\u0003O-nAE\u0001Y*\u0014\u0005JE\b..X\u0014\u0001HD",
         "X{e-3eT'c|C)^<e\u0016*e\u000f;$k\"(\f(\u0019&%l]z)qs;\\Gri-i\f}hi%l3",
         "b\t\u001fZ:\u0018d\u0019\u001c\b@A2\u001bD\f,sfZ\u001fUz$a^^\u0002:_?\\H\u0005@\u001a%[\u001bR9\u00152\u0007Zk",
         "x\\G\u001a0<s@\u0012\u0013T=yM\u0019\u001a8\u000f/\nDBmX+^\u0006@>bv\u0000B\u0000T",
         "p>_\u000f\u0014\u0005)?\u000f}NU3 V\u0011|\u0001p\u007f\r@+\u0007 ?\f\u0017\u0011Z~{L}\u0014W0}[GI\tt=1\u0014\u001b\u00043}L\u001cV\u0007 @X\u0003KU/,@\u000f\u0017SOpWDE\u0005\u007f'\u0001\u0013D8uyVB\u0012_,2\u000f\u0010+",
         "\u001a\f\u001a-\u0001XCGC\u007f8ZMI\u001duTh\u0019\nB\"\u0004?\u001fZ\u0002/R\u0005B\u0004Fo8",
         "D%)UyJLh*FDR@iuN(`\u0014-/\u0017x7\u0011snL+[T\u007fn[D",
         "q`m$$:`it4I;04Hm\u001b:zE \u0018\u0015bVIA*\u0002#DIS\u000e$\u0005dxHd+4Lyj(-1FsZ:q=bi.\n\u00005z!_k#\u0010\\Vu8\f\u0018mW~%\u00145~Qj\u000f\u000b NQz5\"\u0006~Bq0 /|aP\n\u0010\u0001nfW.x\u001fLCVUu8g}~904gj\u0011k3b#!hd$>b\u0018",
         "Ud(d\u0016>^x}mr?Tuvd\u001e\r\u00067)=HZ\u0007s*<K#\bdv}r4V7zj\u00133\u00066&\u0003\u001d5Y`)q\u00144[{\u0016",
         "\u007f\u0013D/\u0004\u001d&\u0012\u0014]^M<\rM1l\u0019\u007fR\u0016g;Y0\u0012\u0011:\u0002M:\u001f*g\u0002G\u007fTM>I\u001e-m",
         "\u000eh>\u001c8\u0000QpcHIY\u001d!\u00013\u0018Wc0;//]Qn4\u0013(A\u007f\\\u0004\u0016\u0005Fmca\u001e4\u0006}F\u0004\u000f\u0005ZId%\f\u0000w^H$H(@L_e\u000epCZ_l,,yz\\\u001fK\u0012@\u000ep<,#QvV,*\u0019ekh\u001b\u0018*nJH:*5g_s&Lvz{l\u0018syZ\bc`C.\f_b]B*_\\0-\u0014-\u0006N\r4Cu@\fp<\u000evS1d#\u0013$\\]|/O\"<",
         "\b\u0015&3\u0004\b\u0012\b|1a\u0006\u000f\u0005zj\r4SD$1aS\u0004@t0Q\u0004R\u0017u\r",
         "\by'#G:QxwQ\u001djKg.=/<\u000e9qnx;Q|,>\u0014~]|;Q",
         "@A.i\u001aR@\u000b#nf\f\u000f\u0017\u000f\u00147\u0002q\u00065\b\u0000\bCX:4\u0007\u0014mj\n1*\u0013\u007fUo9\u001bSop\n(*\u000f[R++/\"L~*o\u0007\u0015^ik)_\u0016Hib\u000b\u0003,hj\u0011l=\u0015\u001cF2\u000b\f\u0004d`\"\r60y^\u0015?\u0005;X~4\r\u001a2ME(kY/iZ\u0016T\u0002X[V8e^\u0007\u0013GSj_\u0013JA(4]\u0005M;14\u0018Q_U-,\u000b\u001b#",
         "t\u0011\u0001\u0002EY-ZXP|[#T\u0006Z\u0010iw\u0017Y\rG>tI\u001bM\u0013Wu\u0010\u000fR|",
         "Buw@\u0016[\u001dm*\u0014g\u0002Q<md5\u0016?HD\u0014:?DhVh\u0001\tFVS_(!Lajs^_ABe\u0013)<A-pBW\u000b2PVu<\u000bD!m\u0014[W%Kv\u0012\u0018\rA/(o\u0000\u001f%NZ~:XGwdu*&\u001dLYs\r\f6ZIw88\u0013qsE,\u0018;Zx/[\u0001\u0006u{C\u001e\r\u0006b\u0014D[\u001bF`$H\u0007\u001d\u0017\u0010",
         "oH~G|d.P.B\u0016?zU'Az\r.\u0011~\u001a,Z)\u0010=Ol!w\u0012+H\u0016d.S.\\m:,E)&(cm@=]va{GG^wcvCy\u001fo3s)",
         "F\u0005\u0001\rPZM\u0019T\u00044[G\u0014_\rXi\u0010S\u0004S\u0004>\u0014QE\u0003NEJSS\u00044",
         "_e>6.1\u0002m}`Uo\u0016-ve\fJ\u0006E=83gK0\u007f5\fef{d\u0007\u0012{VC@\u001b*IqYD\u0019:WK1^\u0019\u0013Jvyda\u0004N\u0002[9\u0001$P[}K\n<0kxC\u0003dHf:6<mk_}:&/o\u0000;J<\u0012`fp7>\u001cVg8d#86vN}XjeE<lb7;\u0001|\u0006g:u\u0007k<:d1G\u0001:>.oUm\u007f2.x:`=$ltPnf(.\n",
         "Gy\u0002\u001d3Y\u0018a_IB\u0000T0\u001a\u0002\u0010?\u0004m\u001e1;=?M$\u0017|YHG\u001b\u0013x&&n_\u0017\u0012\u001d\u0018b8\u001f\u001b!$Q\u001d8=\u00079U\u001fL)\u000b\u0011dY\u000b2\"1E\u0011?\u000e\u000e4x\u001c0,\u00196`$4#;\bn(1\u000b\\@N(6'*\bV\"?&\u000b\u001dy\r\u00128X<#-r~\u0003\u0003y\u000e\u001e;\u000f\u0003naM-\u001aEv[\u0010s^\u0005\u001c",
         "D\u001d\n].,X\u0005\u0019\u0017R-K\u0001tY49C\u0012\u0018\u001c89T}\u0012\t0-EM\u001dX1 &",
         "\u001fFBm\u000e5\u0017\u000bA~3-\u001b\n\u001ev_\u001fJG@*\u0003H\u000e\r\u001a*\bw\u0015O\u0005p3!FJ\u0002,N)\u000bI\u0011\u0011",
         ",\tHi\u0006\u0001s\u0011\u0015=wX?@FT\u001c@\\\nwz9x(>{h%eu\rP]:rlUO;2\fU\u0016mOHEz=Q<\u0006FWVE<K\u0005M\u0014@\\\u000f`p>e?5\u0001s<O=\u0019\u0002m\"Bm.aa\u0013\u0014?\u001c\u0007Y>S>O\u0003w\u0016`]9\u0002k>Q:MBC\"@\u0006K[h\tDj\u000eWh\u001e+9\u0018B.\u0006\u0011dF\u0006nl",
         "\nIjG\u000fn\r\u0019k\u001bfj\tZ4L\nXY\u0016n\u001afkU^9@W7\n\u0016(+",
         "ik}SDTbw(Z Uhz#SLg?=x\r\u001f0;?9]ZKe=/Z ",
         "D\u0002L\n&*]\u0006\u001aPA5\bCbq\u0007o\u001d5UM\f\u001fO0Ef,\u000b\u001f\rVS \u000f\u0019\u001de\u000b\u001a2_\u0000eN1nU\u001fn\u0004$/u\u0011WJ\u0011\nF\naWq`oUeH*\u000et4A_=\u0012Y2SQ=)z\u0012yH\u001b+J\u001evY\u007f\u0011D^j\n.9a\u0002B]\u000b\u001da\u001f\u00124 kXVU^.0T\u0014+\b'+A\u0000GM++VoI\fx9\u0019\u0011\u001a\f?k$",
         "|lIF9J!2\r\u0006S\u0015.\u007fV\u001c?'z;\fCSO,|\u000b\u0011i\u0012r8K{l\u001f<>\\A1Ax~6",
         "nSfl\u0017B7\u0018?>.@9\u0016a4BrmU>l\u0011%=Z=/\u0013X5\u0017><.",
         "+L>JD\u001b PkC \u001a*]`JL(}\u001a;\u0017\u0019\u007fy\u0018zDZ\u0004'\u001alC ",
         "4\u0014\u0000[Hbb\u0013YIuwh\u000b\u0003Q\u0019E<H\\\nI\u0012:\u0018\u001c\u000b\u001f(gFXKu-j\b^\\Op4L\u001e6\u0013~g\u0018\u0000\u0006\u001c/f\u0015cP\t*|\u000bZXMsgw\u0004I\f(eMS_\u0019b\u0005\u0011\u000fT\u001aq5\u001e^U\u0017\u0012"
      };
      g = var4;
      String[] var5 = new String[77];
      var5[5] = "java/lang/Long";
      var5[6] = "java/lang/Integer";
      var5[8] = "java/lang/Double";
      var5[9] = "java/lang/Float";
      var5[26] = "java/lang/Boolean";
      var5[27] = "java/lang/Void";
      h = var5;
   }
}
