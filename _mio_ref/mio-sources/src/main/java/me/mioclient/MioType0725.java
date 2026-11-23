package me.mioclient;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.PositionInterpolator;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public final class MioType0725 implements MioContract1416 {
   public static double m$$xKPTRfnvQ8e4cz8ltPsNjeMSRqX6qYDZAym2ckjvL1SuMNERu9ZP8Q9kJlUWkVk0WDxEd58tlgc3NilDUuOsy2cFNjylvGtAb = 0.0625;
   private static int protectionSeed = -447417344;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   private MioType0725() {
   }

   public static Vec3d m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Box var0) {
      double var5 = var0.maxX;
      double var3 = var0.minX;
      double var1 = MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      double var10002 = MathHelper.lerp(var1, var3, var5);
      double var11 = var0.maxZ;
      double var9 = var0.minZ;
      double var7 = MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      return new Vec3d(var10002, var0.minY, MathHelper.lerp(var7, var9, var11));
   }

   public static Vec3d m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Box var0) {
      Box var1 = var0;
      Vec3d var10000 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1);
      Box var2 = var0;
      double var10002 = var2.getLengthY();
      long var3 = 4598175219545276416L;
      var10002 *= 0.25;
      double var10 = 0.0;
      double var8 = var10002;
      double var6 = 0.0;
      Vec3d var5 = var10000;
      return var5.add(var6, var8, var10);
   }

   public static Vec3d m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Box var0, int var1) {
      double var6 = var0.maxX;
      double var4 = var0.minX;
      double var2 = MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      double var10002 = MathHelper.lerp(var2, var4, var6);
      double var12 = var0.maxZ;
      double var10 = var0.minZ;
      double var8 = MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      return new Vec3d(var10002, var0.maxY, MathHelper.lerp(var8, var10, var12));
   }

   public static Box m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Box var0, Vec3d var1) {
      Box var8 = var0;
      double var2 = var8.getLengthX() * MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      Box var9 = var0;
      double var4 = var9.getLengthY() * MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      Box var10 = var0;
      double var6 = var10.getLengthZ() * MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      return new Box(var1.x - var2, var1.y - var4, var1.z - var6, var1.x + var2, var1.y + var4, var1.z + var6);
   }

   public static Box m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Box var0, BlockPos var1) {
      BlockPos var2 = var1;
      double var10003 = ((Vec3i)var2).getX() + MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      BlockPos var3 = var1;
      double var10004 = ((Vec3i)var3).getY();
      Box var4 = var0;
      var10004 += var4.getLengthY() * MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      BlockPos var5 = var1;
      Vec3d var7 = new Vec3d(
         var10003,
         var10004,
         ((Vec3i)var5).getZ() + MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2
      );
      Box var6 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7);
   }

   public static Box m$$duGEGW4aAuF8ELv8D0Xkg2BHz0JW1ntY3F8yNprMUJz95OYYWr8sLAwYhKt5cfS9taEwTcIJjQQWOHBjLfNKjptMaIMSn791o(BlockPos var0, int var1) {
      BlockPos var5 = var0;
      ClientWorld var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var2 = ((World)var4).getBlockState(var5);
      BlockState var6 = var2;
      if (!((AbstractBlockState)var6).isAir()) {
         Block var8 = Blocks.AIR;
         BlockState var7 = var2;
         if (!((AbstractBlockState)var7).isOf(var8)) {
            BlockPos var11 = var0;
            ClientWorld var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            BlockState var9 = var2;
            VoxelShape var3 = ((AbstractBlockState)var9).getOutlineShape((BlockView)var10, var11);
            VoxelShape var12 = var3;
            if (var12.isEmpty()) {
               long var13 = 4607182418800017408L;
               long var15 = 4607182418800017408L;
               long var17 = 4607182418800017408L;
               double var29 = 1.0;
               double var27 = 1.0;
               double var25 = 1.0;
               double var23 = 0.0;
               double var21 = 0.0;
               double var19 = 0.0;
               var3 = VoxelShapes.cuboid(var19, var21, var23, var25, var27, var29);
            }

            VoxelShape var31 = var3;
            Box var10000 = var31.getBoundingBox();
            BlockPos var33 = var0;
            Box var32 = var10000;
            return var32.offset(var33);
         }
      }

      return new Box(var0);
   }

   public static Box m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BlockPos var0, Block var1) {
      Block var3 = var1;
      BlockState var10000 = var3.getDefaultState();
      BlockPos var6 = var0;
      ClientWorld var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var4 = var10000;
      VoxelShape var2 = ((AbstractBlockState)var4).getCollisionShape((BlockView)var5, var6);
      VoxelShape var7 = var2;
      if (var7.isEmpty()) {
         long var8 = 4607182418800017408L;
         long var10 = 4607182418800017408L;
         long var12 = 4607182418800017408L;
         double var24 = 1.0;
         double var22 = 1.0;
         double var20 = 1.0;
         double var18 = 0.0;
         double var16 = 0.0;
         double var14 = 0.0;
         var2 = VoxelShapes.cuboid(var14, var16, var18, var20, var22, var24);
      }

      VoxelShape var26 = var2;
      Box var29 = var26.getBoundingBox();
      BlockPos var28 = var0;
      Box var27 = var29;
      return var27.offset(var28);
   }

   public static List m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Box var0, double var1) {
      Vec3d var10002 = new Vec3d(var0.minX, var1, var0.minZ);
      Vec3d var10003 = new Vec3d(var0.maxX, var1, var0.minZ);
      Vec3d var10004 = new Vec3d(var0.minX, var1, var0.maxZ);
      Vec3d var7 = new Vec3d(var0.maxX, var1, var0.maxZ);
      Vec3d var6 = var10004;
      Vec3d var5 = var10003;
      Vec3d var4 = var10002;
      ArrayList var3 = new ArrayList<>(List.of(var4, var5, var6, var7));
      Function<Vec3d, Double> lambdaLocal8 = var0x -> {
         ClientPlayerEntity var1x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Vec3d var10000 = ((Entity)var1x).getEyePos();
         Vec3d var3x = var0x;
         Vec3d var2 = var10000;
         double var4x = var2.squaredDistanceTo(var3x);
         return var4x;
      };
      Comparator var10 = Comparator.comparing(lambdaLocal8);
      ArrayList var9 = var3;
      var9.sort(var10);
      return var3;
   }

   public static boolean m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Box var0, int var1) {
      Box var2 = var0;
      double var10000 = var2.getLengthZ();
      long var3 = 4607182418800017408L;
      if (var10000 == 1.0) {
         Box var5 = var0;
         var10000 = var5.getLengthY();
         long var6 = 4607182418800017408L;
         if (var10000 == 1.0) {
            Box var8 = var0;
            var10000 = var8.getLengthX();
            long var9 = 4607182418800017408L;
            if (var10000 == 1.0) {
               return true;
            }
         }
      }

      return false;
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(VoxelShape var0) {
      VoxelShape var1 = var0;
      if (var1.isEmpty()) {
         return false;
      }

      VoxelShape var2 = var0;
      Box var10000 = var2.getBoundingBox();
      int var4 = 1315083003;
      Box var3 = var10000;
      return m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var3, var4);
   }

   public static int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(PlayerEntity var0, MioType0042 var1) {
      MioType0042 var2 = var1;
      Integer var3 = (Integer)var2.getValue();
      return var3;
   }

   public static Vec3d m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Vec3d var0, Box var1) {
      Vec3d var2 = var0;
      double var10002 = var2.getX();
      double var7 = var1.maxX;
      double var5 = var1.minX;
      double var3 = var10002;
      var10002 = MathHelper.clamp(var3, var5, var7);
      Vec3d var9 = var0;
      double var10003 = var9.getY();
      double var14 = var1.maxY;
      double var12 = var1.minY;
      double var10 = var10003;
      var10003 = MathHelper.clamp(var10, var12, var14);
      Vec3d var16 = var0;
      double var10004 = var16.getZ();
      double var21 = var1.maxZ;
      double var19 = var1.minZ;
      double var17 = var10004;
      return new Vec3d(var10002, var10003, MathHelper.clamp(var17, var19, var21));
   }

   public static Box m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Entity var0, float var1) {
      double var10000 = var1;
      double var10001 = var0.lastRenderX;
      Entity var9 = var0;
      double var14 = var9.getX();
      double var12 = var10001;
      double var10 = var10000;
      var10000 = MathHelper.lerp(var10, var12, var14);
      Entity var16 = var0;
      double var2 = var10000 - var16.getX();
      var10000 = var1;
      var10001 = var0.lastRenderY;
      Entity var17 = var0;
      double var22 = var17.getY();
      double var20 = var10001;
      double var18 = var10000;
      var10000 = MathHelper.lerp(var18, var20, var22);
      Entity var24 = var0;
      double var4 = var10000 - var24.getY();
      var10000 = var1;
      var10001 = var0.lastRenderZ;
      Entity var25 = var0;
      double var30 = var25.getZ();
      double var28 = var10001;
      double var26 = var10000;
      var10000 = MathHelper.lerp(var26, var28, var30);
      Entity var32 = var0;
      double var6 = var10000 - var32.getZ();
      Entity var33 = var0;
      Box var8 = var33.getBoundingBox();
      double var39 = var6;
      double var37 = var4;
      double var35 = var2;
      Box var34 = var8;
      return var34.offset(var35, var37, var39);
   }

   public static Box m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(LivingEntity var0, int var1) {
      if (var0 instanceof FakeplayerComponent.MioType0483) {
         LivingEntity var9 = var0;
         return ((Entity)var9).getBoundingBox();
      } else {
         LivingEntity var10 = var0;
         Box var2 = ((Entity)var10).getBoundingBox();
         LivingEntity var11 = var0;
         PositionInterpolator var3 = var11.getInterpolator();
         Vec3d var4 = var3.data.pos;
         Vec3d var12 = var4;
         if (var12.lengthSquared() == 0.0) {
            LivingEntity var13 = var0;
            return ((Entity)var13).getBoundingBox();
         } else {
            Box var14 = var2;
            double var10000 = var14.getLengthX();
            long var15 = 4611686018427387904L;
            double var5 = var10000 / 2.0;
            Box var17 = var2;
            var10000 = var17.getLengthZ();
            long var18 = 4611686018427387904L;
            double var7 = var10000 / 2.0;
            double var10002 = -var5;
            double var10004 = -var7;
            Box var20 = var2;
            var2 = new Box(var10002, 0.0, var10004, var5, var20.getLengthY(), var7);
            Vec3d var22 = var4;
            Box var21 = var2;
            return var21.offset(var22);
         }
      }
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Box var0, Box var1) {
      Box var5 = var1;
      Box var4 = var0;
      if (!var4.intersects(var5)) {
         return false;
      }

      Box var7 = var1;
      Box var6 = var0;
      Box var2 = var6.intersection(var7);
      Box var8 = var2;
      double var10000 = var8.getLengthX();
      Box var9 = var2;
      double var10001 = var9.getLengthY();
      Box var10 = var2;
      double var13 = var10.getLengthZ();
      double var11 = var10001;
      double var17 = Math.min(var11, var13);
      double var15 = var10000;
      float var3 = (float)Math.min(var15, var17);
      var10000 = var3;
      long var19 = 4502148214488346440L;
      return var10000 > 1.0E-7;
   }

   public static boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Box var0, BlockPos var1) {
      BlockPos var2 = var1;
      double var10001 = ((Vec3i)var2).getX();
      BlockPos var3 = var1;
      double var10002 = ((Vec3i)var3).getY();
      BlockPos var4 = var1;
      double var10003 = ((Vec3i)var4).getZ();
      BlockPos var5 = var1;
      double var10004 = ((Vec3i)var5).getX() + 1;
      BlockPos var6 = var1;
      double var10005 = ((Vec3i)var6).getY() + 1;
      BlockPos var7 = var1;
      double var19 = ((Vec3i)var7).getZ() + 1;
      double var17 = var10005;
      double var15 = var10004;
      double var13 = var10003;
      double var11 = var10002;
      double var9 = var10001;
      Box var8 = var0;
      return var8.intersects(var9, var11, var13, var15, var17, var19);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{2230784854439127795L, -4876968094618779786L, -4966595844832910808L, -5021173908402827618L, 3750531744755727597L};
      c = var0;
      Integer[] var1 = new Integer[5];
      d = var1;
      long[] var2 = new long[]{
         5717939868669230094L,
         2602670526496971885L,
         1045682136815326235L,
         817492199478837869L,
         301133245687368042L,
         4073066788078781543L,
         7630321876969449365L,
         1173980361964143457L,
         8953842587796161437L,
         4346802990586125713L
      };
      e = var2;
      Long[] var3 = new Long[10];
      f = var3;
      Object[] var4 = new Object[]{
         "S2\u000b{\u0005hS2\u001c'\tgIy\u001c9\trN\bNgQ6",
         double.class,
         "yjFP\u0012myjQ\f\u001ebc!Q\u0012\u001ewdP\u0001KL6",
         "\u0013\u0012=@gb\u0013\u0012*\u001ckm\tY*\u0002kx\u000e({]2",
         "N-%\bU\u0007E\"4G2\u0005P)4\f\t",
         int.class,
         ",X\u001e\u001c\f\u0018\"QY\u0014\u000b\u0003oP\u0014UU \u000fgD+V\u0016\u0004W\t\u0006VNs\u000fX\u001a)\r+Md?3\u0018rxx6-\u00073ZC?\u0016\u001e8p|\u0012\f:\u001bM[\u0004?\u0019yU\u0000\u0002Q\u001f\u0005Q\u0002 \u0004\"5ivE$\u001c\u000e^T\u0001#E\u001bnh4='\be\t7,<\u000e\u0005\u0006\u0016\u0014\u000f,RW8\u0001",
         "$o,\u001fM\u0004/`=P,\n$k9\n",
         "\u0001`cJU\u0007\nor\u00056\n\u001fi",
         boolean.class,
         ">bG\u0011Xu5mV^2v!a]\u0015",
         long.class,
         "C*}\u0007\u0001\rC*j[\r\u0002YajE\r\u0017^\u0010;\u001a_\\",
         ",=*5\\f\"4m=[}o5 |eMv\u001aU\u000ez{\u000e055@`\u0007 niSX)\u00155,@p)hf\u0016fq\u0010o}+M]8\u0014W4y;\u001b07\tyz5\u0011O\u0012Xp\u00079A\u0016m{1!7\u0000TM\u0006;T\u001e\u007fO9:1\u0000_^\u0018iQ9^m\"\u000fV\u000bwG2ob\u0015[",
         "\f4qQ\u0012\u0011\f4f\r\u001e\u001e\u0016\u007ff\u0013\u001e\u000b\u0011\u000e7KL",
         "Qj\u000fi|oQj\u00185p`K!\u0018+puLPJt!?",
         "^lYWTe^lN\u000bXjD'N\u0015X\u007fCV\u001cI\f4\u0004",
         "\u000e,upq3\u0010$o?\u001c)\t=bc>2\u000b?",
         "I/U+\u001a}W'OdR}M-W#[f\r\bV$W|J!M",
         "IZ\u000b~Y;WR\u00111;'PO",
         void.class,
         "\u000e\u000b%\u0000Z}\u000e\u000b2\\Vr\u0014@2BVg\u00131c\u001c\u0003,",
         "K\u0013\u0004c?#K\u0013\u0013?3,QX\u0013!39V)B{jz",
         "Rb+r~1Rb<.r>H)<0r+OXne!j",
         "d;9hewd;.4ix~p.*imy\u0001\u007fp=",
         "\u0017\b\u0006va\u0017\u0017\b\u0011*m\u0018\rC\u00114m\r\n2@m5",
         "\u001b`}U\u001f]\u0015i:]\u0018FXhw\u001c3q\u0001@6T=\u00049h\u0016\u000b\u001au\u0019a\u0002^8\n@B7S\u000fc\u00042$LC\\\u0014v;n?w8c5\u007f4}42&R4}.A4R\u0017a\u0005d\u0007\u007f7e3r:\u0000;{'g8y<\u0005Db;n@k\u0002U\u0019T\u0011TBPdu:W\"<\u0016u7",
         "hD\u0006Mj)hD\u0011\u0011f&r\u000f\u0011\u000ff3u~DP?",
         "B\u0019%j\u0010\u0014B\u001926\u001c\u001bXR2(\u001c\u000e_#fpK",
         "\"=)c<&{~~Saqgb#?S& 9~j\u0004%#d'0mqe`!S",
         "#P\b>\f\u0001zYTla^t\u001dU`\rl Y\r<a\u0002!\u0007Vd\bVg\u0003P\u0007X\u0003\u007f\u0002Vn\fE{\u00045>Y]z\u0002\\j\u001fY|a\f?\u0007Xz\bXy\u0003^\u0019X\ra\u0002Xp\fKe\u0004; YSd\u0002Rt\u001fWba\u0005`PEf\u0002A'\u0004I\u0007",
         "m\u001d$j(l,K5jR`0X\u0000j6|;$b?ja/\u001488-pV",
         "L\u001bI|\rd\u0002\u0006\ri49\u0011\u0007\u0016dX\u000bECL=\f\\@GNcMl\u001a@\tr4",
         "\rk\u001a;e=\u0014}\u0015:\u000fc\tq\u00150cQZ3Ol4\u0006\u000e0\t&2c\u001dt\n,\u000f",
         "1+7z\u0012z;u,k.t26)vBFeuy,\u0014\u001128  \u0013/8s#|./&{9pMka/5\u0011",
         "D:h\u0017\u0016\u001f\u001c2=\u0012rG@~2\u0015\u001eu\u0014:hKL\"\u0014:4\u0011\u0011K@|0\u0017r",
         "\u0016en;Z\tA)a.b\u000f\u000bxl\u0012\u0019Qz\td\u001c+\u0018l+x0R/F+Y\u0002\u0018!X\ny6\u0006\r\u0016\u0019G\u000b\u0018/@j4m#\u000fz3g\u0015Y1\u007f\tx6];C)e -\u0012\u001adAh\u001d#[/\u007f\u0012)%\u001b\u000f}-,\u0012I>`0,(c\u0017I\u000e\u0000$\u0016(]b\u0001\u0018v\u000e5RX[\u001amhh\u0001RF?\u0005n^RG-54Y\u0015VT;+S\u001aF7\u007fl\u0007\u0016'",
         "-q!^%\u0001'/:O\u0019\u000f.l?Ru=y.e\f$j}inEx\t9.:I\u0019",
         "\\23*n@\u0019j+u\u0012\u001d\b.\"s~/\\oy)*x\\j$wq\u0011\b, q\u0012A]4!w{\u0015\u001b0'\u0014+@\u00031!}\u007f\u0006\u00077B-*\u001e\u00061+yl\u001a\u0000R",
         "*{IJj<s8\u001ez7ko$C\u0016\u0005<(\u007f\u001dER?+\"G\u0019;km&Az",
         " g\u001bV\u001b\tynG\u0004vVw*F\b\u001ad+g\u0017oL\u0002'oKU\u0015\u000b{=&UG\u000e#;\u001c\fNRqV",
         "\u001d\u0011hJx\u000b\u001c\u001e9J\u0007\u001f\u0012\u00049Bk-OCc\u001d\u0007J\u001fG&\u001c?\u0004\u0002\u00033%i\u001b\u0001\u0013eNcE\u001a\u0002Y",
         "}K{\u000f&Wd]t\u000eL\tyQt\u0004 ;)\u001d.RLV%\u0010-\u000ev\u000f,L\u007fc",
         "v\u00155)\u0018Do\u0002h8buS\u0000\u0003\u0004\u0003Lx\u001bo\u000f_\u001ei8\r\u0011]~N\u001f6.\u0007\u001f*85'\u0013\u001fN8h5+|f&\u0002h\u001d~^5;>\u001fCUF8i,JY\u001f\u001d/.]N\u0017\u000f\t:\\H(c\u001f&BWG0/\u0010I+;5\b2ayA\u0003\u000e\"L]?\"l\"Ww4\u0012UR\u001cz\u000715_Y(\u001aRi^\u001fw\u0001b3YXfx",
         "=#!\u0006W\u001fe+t\u00033G9g{\u0004_um# Z3\u001bl}x\u0000ZO*y~c\n\u001a2xx\n^\\6~\u001bZ\u000bD7xr\u000eM@1\u001br[\tG0&*S\\BT",
         "i\u001dr\u001cZ\u00100^%,\u0007G,Bx@5\u0010k\u0019&\u001cb\u0013hD|O\u000bG.@z,",
         "\t[U\u0004D\u000f\u000e\u000bUA{\t\u0004F\u000e[\u0017;P\u0002^\u0005{UQ\\\r_\u0012\u0001\u0017X\u000b<BT\u000fY\rU\u0016\u0012\u000b_n\u0005C\n\nY\u0007Q\u0005\u000e\f:W\u0004\u001d\u000f\nS\u0003B\u0019\ti\u0003VZ\u0018\u000f\u0000W\u0010^\u001elP\u0002\b_\u0018\u0005\u0004D\fY{\u0003\u0010P\u0007V\u0003\u0013\n]\u001e<",
         "\u0012\u007fu\b$5\u000bj6\u0007Ik\u001d\u007f,\u0004%YK8q\\p\u000e\u0019;v\u0006-3A3#\u0003I",
         "=hV\\9\u001976MM\u0005\u0017>uHPi%i7\u0012\u000e5r<cEM`I44Q\u0006\u0005B36W\u000e=\f.rB7j\u000b9`BOz\u00114y(",
         "r_\rSO)+VQ\u0001\"v%\u0012P\rNDqQ\u0001Q\u0013\u0013qVV\tAz%\u0010R\u000f\"",
         "R4Dhjl\u001c)\u0000}S1\u000f(\u001bp?\u0003[lA)oT^hCw*d\u0004o\u0004fS",
         "\u000bPF@\u0012 SX\u0013Evx\u000f\u0014\u001cB\u001aJ[PF\u001cK\u001d[P\u001aF\u0015t\u000f\u0016\u001e@v",
         "7?\u0012=\u007f\u007fn6No\u0012 `rOc~\u001241\u001e8*E46Igq,`pMa\u0012",
         " ;Q4y%~5\u0002\"\u00061qwb6b#q\u000b\u00012d9`iYee0\u001c",
         "\u001ej\u0013\u0001e\u001cJ-IB\u000b[\u0015.\f;`\u001bC?ND4\\\b*pVgC\u0014,\u0015Da\u0019\u001fT",
         "\fT\n\u0016 ?T\\_\u0013Dg\b\u0010P\u0014(U\\T\nJx\u0002\\TV\u0010'k\b\u0012R\u0016D",
         "\u001bn\u000f\tb\u0012BgS[\u000fML#RWc\u007f\u0010n\f0?H\u001e \u000b\bqUZ52\n>\u0015\u00182\bS7IJ_",
         "\u001aM\fH\bx\u0010\u0006\u000f\u00145#\u001aC\u0005\u001eY\u0011F\u0002[E5(\u0016A\u000eE^\"HZ\u001fy",
         "V\u001eUKh\n\u0019\u0011\u0015N\u001aU\n\u0005%\u0012\"V\b\u0000LFdR\u000ec\u001c\u0013|S\b\nHUxUkZ\u001dMyS\u0002\u000e[I\u007f0",
         "kg7\u0005v\u0014.?/Z\nI?{&\\f{k9z\u00004,k? XiE?y$^\n\u0015ja%XcA,e#;3\u00144d%RgR0bF\u00022J1d/VtN7\u0007",
         "0P|qD*:\u000eg`x$3Mb}\u0014\u0016d\u000f8 @A1[o`\u001dz9\f{+xq>\u000e}#@?#Jh\u001a\u001784Xhb\u0007\"9A\u0002",
         "OZ^\fR6\u001b\u001d\u0015\u0019l\"C\u0004\u0017\u000e\u0016(B\u000eo\f\u001c1E\u0002\u001f\n\u0002*\u001ea\u0004\\]\"\u001a\u001eP\u001b\u00167$",
         "\f\u0010Oar\nQJNq\u001fHZLUnXX3\u0011\u0010e|UZEVaz6\f\u0010Oar\nQJNq\u001f",
         "\r\u0017Mo\nnT\u001e\u0011=g1ZZ\u00101\u000b\u0003\u0006\u0016AV^lQE\u0013?\n*UCpo_2TE\u0019;\u00196R&In\u00017TO\u001d(\u000517\u001cAk^9\rEH7\fT",
         "@B\u0007?t^\u0019K[m\u0019\u0001\u0017\u000fZau3KB\u0006\u0006#UGJW<z\\\u001b\u0018:8`U\n\u0012Y|'\u0001\u0006s",
         ">\f\u0014\u0019*@g\u0005HKG\u001fiAIG+-5\f\u0016 .B>XM\u001dvJk])\u001avG=P\u0013C\u007f\u001bo=",
         "o\u0014eX)17\u001c0]MikP?Z![?\u0014e\u0002M5>J<^$axN:=",
         "WnmDPCGt`]:^UkgJVl\u0001.>\u0015:\u0005A&wLYA\u0006r{-",
         "`y\\\fK\u00184>\u0006O%CbG\u0002[GCp%Z\fFJ\fzRTBXn\"\u0005UK$1*]QYFi}\\X%\u0019a%XJGA6$Q6I\u001ao}Q\n\u001d]5>?",
         "m\u0006EKSm4E\u0012{\u000e:(YO\u0017<jd\u0003\u0019{Qfi\u0000EA\bo5R(",
         "\u001f.M\u007fPvQ3\tji+B2\u0012g\u0005\u0019\u0016vH>RN\u0013rJ`\u0010~Iu\rqi",
         ",Q\u000fS\u0003Zq\u000b\u000eCn\u0002t\u000f\u0007{\u000f\u001ah5\u000f}\t\u001by\r\u00051^]~\u0016\u000bQS\u0018,\u000bh\bV\u0000p\n\u0001\\\u0010\u0004vi",
         "e\u0005\f6'F=\rY3C\u001eaAV4/,5\u0005\fnC\u00124\u0007S7~J<RVSzCj^U:.\u0005nX6",
         "0Er5\u007fziL.g\u0012%g\b/k~\u00173K~0+@3L)oq)g\n-i\u0012",
         "E\u0005AxgaU\u001fLa\r|G\u0000KvaN\u0013E\u0013.\r#\u001bA\u0012|7z\u0012\u001d@\u0011",
         "}[Qg5$*\u0017^r\r\"`FfN\\,\u001eW\\Rk&,\tSnl:\u0002;ckA=\u0010\u0004\u0006cp}\u0000!crA!4\u0003BqD\f#/C5l;18\u0002s48'8\u000bQh\u0002\u0007;x6V;s\u0017[Qg*\u000b1KW]\u001e\u0016\u000f|en\u00157/]Wq\u001c\"\u0014A12\u0001\u0006\u000b\u007f\u000e7vqSW4n\u007f-\u0001:g5})\u000e\u0007?=(,j\u0000?0~!PY6l,L",
         "8|Z{r\u0005o0UnJ\u0003%amR\u001b\r[pWN,\u0007i.Xr+\u001bG\u001chw\u0006\u001cU#\r\u007f7\\E\u0006hn\u0006\u0000q$Im\u0003-f\bH)+\u001at\u001f\tos\u0019b\u001f\u0000M/#B\u001cs*\u0011\u001a60PM \u000bN\u0016@K\u001a?S(wy)4r\bVK6=g3J-u C,t\u0012pW4t\\()^h&1{r\\l)\f#z\tiM"
      };
      g = var4;
      String[] var5 = new String[77];
      var5[1] = "java/lang/Double";
      var5[5] = "java/lang/Integer";
      var5[9] = "java/lang/Boolean";
      var5[11] = "java/lang/Long";
      var5[20] = "java/lang/Void";
      h = var5;
   }
}
