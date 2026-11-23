package me.mioclient;

import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public record MioType1205(Direction a, Vec3d b, VoxelShape c) implements MioContract1416 {
   public static MioType1205 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      MioType1551 var0, boolean var1
   ) {
      int var6 = -252028213;
      MioType1551 var5 = var0;
      if (var5.m$$4Mx6hDZLXZwaUJPu1IVHu1IRKplgTcYhNpH201ejyRzkOugpYrBDCqtBvrKhz3xblpRmUClfqXxdqm8gyPCrMWXY69j6Ej76o(var6)) {
         int var8 = 40922728;
         MioType1551 var7 = var0;
         Box var35 = new Box(var7.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var8));
         int var10 = 40922728;
         MioType1551 var9 = var0;
         BlockPos var11 = var9.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var10);
         Vec3d var10003 = var11.toCenterPos();
         Box var12 = var35;
         return new MioType1205(null, var10003, VoxelShapes.cuboid(var12));
      }

      int var14 = -825408448;
      MioType1551 var13 = var0;
      Direction var2 = var13.m$$N7KnZY2fWg238w03wd7WNbXaa4s9OO9qPTnU6cfPi23QMLdWjrLArWvxlQRvVTihfRpdh8UZPWnioWN70af4zkQ29YsG8vw2I(var14);
      Vec3d var37;
      if (var1) {
         int var16 = 40922728;
         MioType1551 var15 = var0;
         BlockPos var10000 = var15.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var16);
         Direction var18 = var2;
         BlockPos var17 = var10000;
         BlockPos var36 = var17.offset(var18);
         int var20 = 54140954;
         BlockPos var19 = var36;
         var37 = m$$br9kyv3vT1sxwYXzlfLmRyBuWiFHTby3qK5dlzSNhFC0A1y79p4oW5kuWepBbyAZCMHMCSWigZO0liCRIzcFpRvCubYD0BWhA(var19, var20);
      } else {
         int var22 = 40922728;
         MioType1551 var21 = var0;
         BlockPos var38 = var21.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var22);
         Direction var24 = var2;
         BlockPos var23 = var38;
         BlockPos var25 = var23.offset(var24);
         var37 = var25.toCenterPos();
      }

      Vec3d var3 = var37;
      ClientWorld var39 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      int var27 = 40922728;
      MioType1551 var26 = var0;
      BlockPos var10001 = var26.m$$Wtgcd8UMKPut6eOC1L8X0f20rWdYbV1hn8iUT6SwgojROcAvsmGRl1GorL7Jiki94C0qf7vkp9LFqY7TZ74ALYkdEX3eO1TLO(var27);
      Direction var29 = var2;
      BlockPos var28 = var10001;
      BlockPos var31 = var28.offset(var29);
      ClientWorld var30 = var39;
      BlockState var40 = ((World)var30).getBlockState(var31);
      BlockPos var34 = BlockPos.ORIGIN;
      ClientWorld var33 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var32 = var40;
      VoxelShape var4 = ((AbstractBlockState)var32).getCollisionShape((BlockView)var33, var34);
      return new MioType1205(var2, var3, var4);
   }

   private static Vec3d m$$br9kyv3vT1sxwYXzlfLmRyBuWiFHTby3qK5dlzSNhFC0A1y79p4oW5kuWepBbyAZCMHMCSWigZO0liCRIzcFpRvCubYD0BWhA(BlockPos var0, int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var10002 = ((Entity)var2).getX();
      BlockPos var3 = var0;
      double var10003 = ((Vec3i)var3).getX();
      BlockPos var4 = var0;
      double var9 = ((Vec3i)var4).getX() + 1;
      double var7 = var10003;
      double var5 = var10002;
      var10002 = MathHelper.clamp(var5, var7, var9);
      BlockPos var11 = var0;
      var10003 = ((Vec3i)var11).getY();
      ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var10004 = ((Entity)var12).getZ();
      BlockPos var13 = var0;
      double var10005 = ((Vec3i)var13).getZ();
      BlockPos var14 = var0;
      double var19 = ((Vec3i)var14).getZ() + 1;
      double var17 = var10005;
      double var15 = var10004;
      return new Vec3d(var10002, var10003, MathHelper.clamp(var15, var17, var19));
   }

   public Direction m$$N7KnZY2fWg238w03wd7WNbXaa4s9OO9qPTnU6cfPi23QMLdWjrLArWvxlQRvVTihfRpdh8UZPWnioWN70af4zkQ29YsG8vw2I(int var1) {
      return this.a;
   }

   public Vec3d m$$GWAxwEZ2QqqXoYYlOpMGuZjEutpuWbJ4LMZpYrI8jZjpqtLdXBKZFgZ2xlTsyTNcxrVDO2TatSQofPVkcXX0sOwS5Zbsu9gFk(int var1) {
      return this.b;
   }

   public VoxelShape m$$fytpjVqjROU1C6GueDsOHLpEzujw88joDZ4Pdv97EFUCEUVcyM9Fl5UZnpzgVEPpIvYRzdoC6qBiss7GuCU1lPrKbemSAEhGW(int var1) {
      return this.c;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
