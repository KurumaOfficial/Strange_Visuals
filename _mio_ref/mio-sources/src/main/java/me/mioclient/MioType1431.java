package me.mioclient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;
import me.mioclient.mixin.MioContract1964;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.AbstractChestBlock;
import net.minecraft.block.AbstractFurnaceBlock;
import net.minecraft.block.AbstractPressurePlateBlock;
import net.minecraft.block.AnvilBlock;
import net.minecraft.block.BedBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.Blocks;
import net.minecraft.block.ButtonBlock;
import net.minecraft.block.CakeBlock;
import net.minecraft.block.ComposterBlock;
import net.minecraft.block.CraftingTableBlock;
import net.minecraft.block.DoorBlock;
import net.minecraft.block.EnchantingTableBlock;
import net.minecraft.block.FenceGateBlock;
import net.minecraft.block.NoteBlock;
import net.minecraft.block.SignBlock;
import net.minecraft.block.StainedGlassBlock;
import net.minecraft.block.StainedGlassPaneBlock;
import net.minecraft.block.TrapdoorBlock;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.entity.projectile.thrown.ExperienceBottleEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.EggItem;
import net.minecraft.item.EnderPearlItem;
import net.minecraft.item.ExperienceBottleItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SnowballItem;
import net.minecraft.item.ThrowablePotionItem;
import net.minecraft.item.TridentItem;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult.Success;
import net.minecraft.util.ActionResult.SwingSource;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.EntityView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.border.WorldBorder;

public final class MioType1431 implements MioContract1416 {
   private static final Direction[] m$$s6r7q04v2ZIwNM25Wn9lm5zYlgMdcfl5FW3lpxXmzxCwuFBRyLmwhJfOQFUs2znX0N8budNKL78OXWiojpbnfmN1akL7oH2zQ = new Direction[]{
      Direction.DOWN, Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST, Direction.UP
   };
   private static final MioType0557 m$$5U3tzBO6j1i3C5C1ipGNLuSSpNSOdShFodciANImdP5beGeJo4RgpDj3YdAHRUdz6TG1MNMioeJEEGyXTNDoWjfrDQgurW5R2 = new MioType0557();
   public static boolean m$$yRUypPeKV00Dnh4Q6gXFGAQr1P2DL190kRwNL2BgmSWk3oCZBZwxDYbomd5ZmFu0l2vYaZ9T4vQg8bXJK63llXggLYTEvFK9z = false;
   private static AntiCheatModule m$$ZaZccgCA21KGOaD41lFWCaT8L0S80EWIqcBgYi7KocFID0y57fwfpa7lLPFOy8EHhCOM9fSV7pyn61qmuPOqvfjZ9fnSgsKTn;
   private static KillEffectsModule m$$c7DKi4ssN9GLlTDlP9NpyF3LZAmuWYnEEtoYKKz30zGbqvGxnYvBRLnitgTIoLbVai7dDSfADsHSwHHV3od3gp7r79sPD08zl;
   private static int protectionSeed = 287134800;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   private MioType1431() {
   }

   public static Direction m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(BlockPos var0, int var1) {
      boolean var3 = false;
      BlockPos var2 = var0;
      return m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2, var3);
   }

   public static Direction m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(BlockPos var0, boolean var1) {
      boolean var4 = false;
      boolean var3 = var1;
      BlockPos var2 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, var3, var4);
   }

   public static Direction m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      BlockPos var0, boolean var1, boolean var2
   ) {
      for (Direction var6 : m$$s6r7q04v2ZIwNM25Wn9lm5zYlgMdcfl5FW3lpxXmzxCwuFBRyLmwhJfOQFUs2znX0N8budNKL78OXWiojpbnfmN1akL7oH2zQ) {
         Direction var9 = var6;
         BlockPos var8 = var0;
         BlockPos var7 = var8.offset(var9);
         boolean var13 = var2;
         boolean var12 = var1;
         Direction var11 = var6;
         BlockPos var10 = var7;
         if (m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10, var11, var12, var13)) {
            return var6;
         }
      }

      return null;
   }

   public static Direction m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      BlockPos var0, boolean var1, boolean var2
   ) {
      long var13 = 9218868437227405311L;
      double var3 = Double.MAX_VALUE;
      Direction var5 = null;

      for (Direction var9 : m$$s6r7q04v2ZIwNM25Wn9lm5zYlgMdcfl5FW3lpxXmzxCwuFBRyLmwhJfOQFUs2znX0N8budNKL78OXWiojpbnfmN1akL7oH2zQ) {
         Direction var16 = var9;
         BlockPos var15 = var0;
         BlockPos var10 = var15.offset(var16);
         boolean var20 = var2;
         boolean var19 = var1;
         Direction var18 = var9;
         BlockPos var17 = var10;
         if (m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var17, var18, var19, var20)) {
            BlockPos var21 = var10;
            Vec3d var10000 = var21.toCenterPos();
            ClientPlayerEntity var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var24 = ((Entity)var22).getEyePos();
            Vec3d var23 = var10000;
            double var11 = var23.squaredDistanceTo(var24);
            if (var11 < var3) {
               var5 = var9;
               var3 = var11;
            }
         }
      }

      return var5;
   }

   private static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      BlockPos var0, Direction var1, boolean var2, boolean var3
   ) {
      BlockPos var4 = var0;
      float var10000 = ((Vec3i)var4).getY();
      int var5 = 242166037;
      if (var10000 >= MioType1312.m$$Q0ZlnU9ET4BYXwCuPYJSeSphQ9jbXisulgRcCg0kvy7WAcn1F6bFHFleMNyGgxUcjAsRJvZAchcPjRhmayhqIWQWzvNs9IXSO(var5)) {
         return false;
      }

      ClientWorld var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      WorldBorder var26 = var6.getWorldBorder();
      BlockPos var7 = var0;
      double var10001 = ((Vec3i)var7).getX();
      BlockPos var8 = var0;
      double var12 = ((Vec3i)var8).getZ();
      double var10 = var10001;
      WorldBorder var9 = var26;
      if (!var9.contains(var10, var12)) {
         return false;
      }

      if (var3) {
         MioEnum0791 var27 = MioEnum0791.X8;
         Direction var14 = var1;
         Direction var17 = var14.getOpposite();
         BlockPos var16 = var0;
         MioEnum0791 var15 = var27;
         List var18 = var15.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var16, var17);
         if (!MioType1312.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var18)) {
            return false;
         }
      }

      int var21 = -2043793822;
      BlockPos var20 = var0;
      MioType0406 var19 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
      if (!var19.m$$pXk6HK8TPbqhXVrYPRmhSDzdf72CNa4ToXwhbDsSPIGpwZhUMHrPMaaOowwAhFyr3LSEQGy3GGITcemrs8J6OS4NeXmZ9cRgQ(var20, var21)) {
         return false;
      }

      if (var2) {
         BlockPos var22 = var0;
         List var28 = m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var22);
         Direction var23 = var1;
         Direction var25 = var23.getOpposite();
         List var24 = var28;
         if (!var24.contains(var25)) {
            return false;
         }
      }

      return true;
   }

   public static List m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(BlockPos var0, Direction var1) {
      BlockPos var3 = var0;
      List var2 = m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var3);
      List var4 = var2;
      if (var4.isEmpty()) {
         Direction var5 = var1;
         return Collections.singletonList(var5);
      } else {
         return var2;
      }
   }

   public static List m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(BlockPos var0) {
      Direction[] var9 = m$$s6r7q04v2ZIwNM25Wn9lm5zYlgMdcfl5FW3lpxXmzxCwuFBRyLmwhJfOQFUs2znX0N8budNKL78OXWiojpbnfmN1akL7oH2zQ;
      ArrayList var1 = new ArrayList<>(List.of(var9));
      MioType0042 var10 = ((AntiCheatModule)NativeBridge.module(AntiCheatModule.class)).m$$WHudDYaraxgtmzkvWE9MNbndvOkx2zrqGyOG65YOpVmv2p0JamPARSYIr7FGsizV1C78ZBg5fCu087PQlUJZup5dW9hQcZKE9;
      if (var10.getValue() == MioEnum1138.NCP) {
         for (Direction var5 : m$$s6r7q04v2ZIwNM25Wn9lm5zYlgMdcfl5FW3lpxXmzxCwuFBRyLmwhJfOQFUs2znX0N8budNKL78OXWiojpbnfmN1akL7oH2zQ) {
            boolean var10000;
            label60: {
               Direction var12 = var5;
               BlockPos var11 = var0;
               BlockPos var6 = var11.offset(var12);
               BlockPos var14 = var6;
               ClientWorld var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               BlockState var7 = ((World)var13).getBlockState(var14);
               BlockPos var15 = var6;
               if (MioType1312.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var15)) {
                  BlockState var16 = var7;
                  if (((AbstractBlockState)var16).isOpaqueFullCube()) {
                     var10000 = true;
                     break label60;
                  }
               }

               var10000 = false;
            }

            boolean var8 = var10000;
            if (var8) {
               Direction var18 = var5;
               ArrayList var17 = var1;
               var17.remove(var18);
            }
         }
      }

      BlockPos var19 = var0;
      float var66 = ((Vec3i)var19).getY() + 1;
      int var20 = 242166037;
      if (var66 > MioType1312.m$$Q0ZlnU9ET4BYXwCuPYJSeSphQ9jbXisulgRcCg0kvy7WAcn1F6bFHFleMNyGgxUcjAsRJvZAchcPjRhmayhqIWQWzvNs9IXSO(var20)) {
         Direction var22 = Direction.UP;
         ArrayList var21 = var1;
         var21.remove(var22);
      }

      ClientPlayerEntity var23 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      BlockPos var24 = var0;
      double var62 = ((Entity)var23).getEyePos().x - var24.toCenterPos().x;
      ClientPlayerEntity var25 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      BlockPos var26 = var0;
      double var63 = ((Entity)var25).getEyePos().z - var26.toCenterPos().z;
      if (var62 > MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2) {
         Direction var28 = Direction.WEST;
         ArrayList var27 = var1;
         var27.remove(var28);
      } else if (var62 < -MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2) {
         Direction var30 = Direction.EAST;
         ArrayList var29 = var1;
         var29.remove(var30);
      } else {
         Direction var32 = Direction.WEST;
         ArrayList var31 = var1;
         var31.remove(var32);
         Direction var34 = Direction.EAST;
         ArrayList var33 = var1;
         var33.remove(var34);
      }

      if (var63 > MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2) {
         Direction var36 = Direction.NORTH;
         ArrayList var35 = var1;
         var35.remove(var36);
      } else if (var63 < -MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2) {
         Direction var38 = Direction.SOUTH;
         ArrayList var37 = var1;
         var37.remove(var38);
      } else {
         Direction var40 = Direction.NORTH;
         ArrayList var39 = var1;
         var39.remove(var40);
         Direction var42 = Direction.SOUTH;
         ArrayList var41 = var1;
         var41.remove(var42);
      }

      MioType0042 var43 = ((AntiCheatModule)NativeBridge.module(AntiCheatModule.class)).m$$WHudDYaraxgtmzkvWE9MNbndvOkx2zrqGyOG65YOpVmv2p0JamPARSYIr7FGsizV1C78ZBg5fCu087PQlUJZup5dW9hQcZKE9;
      if (var43.getValue() == MioEnum1138.GRIM) {
         int var44 = -2133110621;
         Stream var67 = MioType0342.m$$eDgIC6VzLD3pbtwmWhrlSzVVSIVt5X0Yk24qUYHRfi6XKqPWOITgX1bzmVIhMsNB6UaTPCQDoVO4c8ydVMNiKxjDjg0wrcCqh(var44);
         Predicate<Vec3d> lambdaLocal46 = var1x -> {
            BlockPos var2 = var0;
            return var1x.y > ((Vec3i)var2).getY() + 1;
         };
         Stream var45 = var67;
         boolean var64 = var45.noneMatch(lambdaLocal46);
         int var47 = -2133110621;
         Stream var68 = MioType0342.m$$eDgIC6VzLD3pbtwmWhrlSzVVSIVt5X0Yk24qUYHRfi6XKqPWOITgX1bzmVIhMsNB6UaTPCQDoVO4c8ydVMNiKxjDjg0wrcCqh(var47);
         Predicate<Vec3d> lambdaLocal49 = var1x -> {
            BlockPos var2 = var0;
            return var1x.y < ((Vec3i)var2).getY();
         };
         Stream var48 = var68;
         boolean var65 = var48.noneMatch(lambdaLocal49);
         if (var64) {
            Direction var51 = Direction.UP;
            ArrayList var50 = var1;
            var50.remove(var51);
         }

         if (var65) {
            Direction var53 = Direction.DOWN;
            ArrayList var52 = var1;
            var52.remove(var53);
         }
      } else {
         ClientPlayerEntity var54 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         BlockPos var55 = var0;
         if (((Entity)var54).getEyePos().y < ((Vec3i)var55).getY()) {
            Direction var57 = Direction.UP;
            ArrayList var56 = var1;
            var56.remove(var57);
         }

         ClientPlayerEntity var58 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         BlockPos var59 = var0;
         if (((Entity)var58).getEyePos().y > ((Vec3i)var59).getY()) {
            Direction var61 = Direction.DOWN;
            ArrayList var60 = var1;
            var60.remove(var61);
         }
      }

      return var1;
   }

   public static BlockPos m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      BlockPos var0, int var1, boolean var2, boolean var3
   ) {
      Predicate<BlockPos> lambdaLocal8 = var0x -> true;
      boolean var7 = var3;
      boolean var6 = var2;
      int var5 = var1;
      BlockPos var4 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, var5, var6, var7, lambdaLocal8);
   }

   public static BlockPos m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      BlockPos var0, int var1, boolean var2, boolean var3, Predicate var4
   ) {
      for (int var5 = 1; var5 <= var1; var5++) {
         for (Direction var9 : m$$s6r7q04v2ZIwNM25Wn9lm5zYlgMdcfl5FW3lpxXmzxCwuFBRyLmwhJfOQFUs2znX0N8budNKL78OXWiojpbnfmN1akL7oH2zQ) {
            int var13 = var5;
            Direction var12 = var9;
            BlockPos var11 = var0;
            BlockPos var10 = var11.offset(var12, var13);
            BlockPos var15 = var10;
            Predicate var14 = var4;
            if (var14.test(var15)) {
               boolean var17 = var3;
               BlockPos var16 = var10;
               if (m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var16, var17) != null) {
                  ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                  Box var10002 = new Box(var10);
                  Predicate<PlayerEntity> lambdaLocal21 = var1x -> var2;
                  Box var20 = var10002;
                  Class<PlayerEntity> var19 = PlayerEntity.class;
                  ClientWorld var18 = var10000;
                  List var22 = ((EntityView)var18).getEntitiesByClass(var19, var20, lambdaLocal21);
                  if (var22.isEmpty()) {
                     return var10;
                  }
               }
            }
         }
      }

      return null;
   }

   public static List m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      BlockPos var0, int var1, boolean var2, boolean var3
   ) {
      Predicate<BlockPos> lambdaLocal8 = var0x -> true;
      boolean var7 = var3;
      boolean var6 = var2;
      int var5 = var1;
      BlockPos var4 = var0;
      return m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var4, var5, var6, var7, lambdaLocal8);
   }

   public static List m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      BlockPos var0, int var1, boolean var2, boolean var3, Predicate var4
   ) {
      ArrayList var5 = new ArrayList();

      for (Direction var9 : m$$s6r7q04v2ZIwNM25Wn9lm5zYlgMdcfl5FW3lpxXmzxCwuFBRyLmwhJfOQFUs2znX0N8budNKL78OXWiojpbnfmN1akL7oH2zQ) {
         boolean var10 = false;
         ArrayList var13 = var5;
         var13.clear();

         for (int var11 = 1; var11 <= var1; var11++) {
            int var16 = var11;
            Direction var15 = var9;
            BlockPos var14 = var0;
            BlockPos var12 = var14.offset(var15, var16);
            BlockPos var18 = var12;
            ArrayList var17 = var5;
            var17.addFirst(var18);
            BlockPos var20 = var12;
            Predicate var19 = var4;
            if (!var19.test(var20)) {
               break;
            }

            ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            Box var10002 = new Box(var12);
            Predicate<PlayerEntity> lambdaLocal24 = var1x -> var2;
            Box var23 = var10002;
            Class<PlayerEntity> var22 = PlayerEntity.class;
            ClientWorld var21 = var10000;
            List var25 = ((EntityView)var21).getEntitiesByClass(var22, var23, lambdaLocal24);
            if (!var25.isEmpty()) {
               break;
            }

            boolean var27 = var3;
            BlockPos var26 = var12;
            if (m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var26, var27) != null) {
               var10 = true;
               break;
            }
         }

         if (var10) {
            ArrayList var28 = var5;
            return List.copyOf(var28);
         }
      }

      return Collections.emptyList();
   }

   public static boolean m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
      BlockPos var0, boolean var1, int var2
   ) {
      Hand var5 = Hand.MAIN_HAND;
      boolean var4 = var1;
      BlockPos var3 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4, var5);
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      BlockPos var0, boolean var1, Hand var2
   ) {
      int var4 = -377772978;
      BlockPos var3 = var0;
      Direction var10002 = m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var3, var4);
      Hand var9 = var2;
      boolean var8 = var1;
      Direction var7 = var10002;
      Object var6 = null;
      BlockPos var5 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, (Vec3d)var6, var7, var8, var9);
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(net.minecraft.util.math.BlockPos blockPos, net.minecraft.util.math.Vec3d vec3d, net.minecraft.util.math.Direction direction, boolean bl, net.minecraft.util.Hand hand) {
        block16: {
            net.minecraft.util.ActionResult.Success success;
            net.minecraft.util.ActionResult.Success success2;
            net.minecraft.util.math.Direction direction2;
            net.minecraft.util.math.BlockPos blockPos2;
            Object object;
            boolean bl2;
            net.minecraft.block.Block block;
            if (MioType1431.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world == null || MioType1431.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player == null || MioType1431.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager == null) {
                return false;
            }
            net.minecraft.client.network.ClientPlayerEntity clientPlayerEntity = MioType1431.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            net.minecraft.util.Hand hand2 = hand;
            net.minecraft.item.ItemStack itemStack = ((net.minecraft.entity.LivingEntity)clientPlayerEntity).getStackInHand(hand2);
            net.minecraft.item.Item item = itemStack.getItem();
            if (item instanceof net.minecraft.item.BlockItem) {
                net.minecraft.item.BlockItem blockItem;
                net.minecraft.item.BlockItem blockItem2 = blockItem = (net.minecraft.item.BlockItem)item;
                block = blockItem2.getBlock();
            } else {
                block = null;
            }
            net.minecraft.block.Block block2 = block;
            boolean bl3 = false;
            net.minecraft.block.Block block3 = block2;
            net.minecraft.util.math.BlockPos blockPos3 = blockPos;
            if (!MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(blockPos3, block3, bl3)) {
                return false;
            }
            boolean bl4 = bl2 = bl && direction == null;
            if (direction == null) {
                if (bl) {
                    net.minecraft.util.math.Direction direction3;
                    net.minecraft.util.hit.HitResult hitResult = MioType1431.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget;
                    if (hitResult instanceof net.minecraft.util.hit.BlockHitResult) {
                        Object object2 = object = (net.minecraft.util.hit.BlockHitResult)hitResult;
                        direction3 = ((net.minecraft.util.hit.BlockHitResult)object2).getSide();
                    } else {
                        direction3 = net.minecraft.util.math.Direction.DOWN;
                    }
                    direction = direction3;
                } else {
                    return false;
                }
            }
            if (bl2) {
                blockPos2 = blockPos;
            } else {
                net.minecraft.util.math.Direction direction4 = direction;
                net.minecraft.util.math.BlockPos blockPos4 = blockPos;
                blockPos2 = blockPos4.offset(direction4);
            }
            object = blockPos2;
            int n = -1442189149;
            net.minecraft.util.math.BlockPos blockPos5 = (net.minecraft.util.math.BlockPos)object;
            boolean bl5 = MioType1431.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(blockPos5, n);
            if (vec3d == null) {
                net.minecraft.util.math.BlockPos blockPos6 = blockPos;
                net.minecraft.util.math.Direction direction5 = direction;
                net.minecraft.util.math.Vec3i vec3i = direction5.getVector();
                double d = me.mioclient.MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
                net.minecraft.util.math.Vec3d vec3d2 = net.minecraft.util.math.Vec3d.of(vec3i);
                net.minecraft.util.math.Vec3d vec3d3 = vec3d2.multiply(d);
                net.minecraft.util.math.Vec3d vec3d4 = blockPos6.toCenterPos();
                vec3d = vec3d4.add(vec3d3);
            }
            if (bl5) {
                int n2 = 1283725381;
                boolean bl6 = true;
                me.mioclient.MioType1463 mioType1463 = me.mioclient.MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
                mioType1463.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(bl6, n2);
            }
            m$$yRUypPeKV00Dnh4Q6gXFGAQr1P2DL190kRwNL2BgmSWk3oCZBZwxDYbomd5ZmFu0l2vYaZ9T4vQg8bXJK63llXggLYTEvFK9z = true;
            net.minecraft.client.network.ClientPlayerInteractionManager clientPlayerInteractionManager = MioType1431.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
            net.minecraft.client.network.ClientPlayerEntity clientPlayerEntity2 = MioType1431.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (bl2) {
                direction2 = direction;
            } else {
                net.minecraft.util.math.Direction direction6 = direction;
                direction2 = direction6.getOpposite();
            }
            net.minecraft.util.hit.BlockHitResult blockHitResult = new net.minecraft.util.hit.BlockHitResult(vec3d, direction2, (net.minecraft.util.math.BlockPos)object, false);
            net.minecraft.util.Hand hand3 = hand;
            net.minecraft.client.network.ClientPlayerEntity clientPlayerEntity3 = clientPlayerEntity2;
            net.minecraft.client.network.ClientPlayerInteractionManager clientPlayerInteractionManager2 = clientPlayerInteractionManager;
            net.minecraft.util.ActionResult actionResult = clientPlayerInteractionManager2.interactBlock(clientPlayerEntity3, hand3, blockHitResult);
            m$$yRUypPeKV00Dnh4Q6gXFGAQr1P2DL190kRwNL2BgmSWk3oCZBZwxDYbomd5ZmFu0l2vYaZ9T4vQg8bXJK63llXggLYTEvFK9z = false;
            if (actionResult instanceof net.minecraft.util.ActionResult.Success && (success2 = (success = (net.minecraft.util.ActionResult.Success)actionResult)).swingSource() == net.minecraft.util.ActionResult.SwingSource.CLIENT) {
                net.minecraft.util.Hand hand4 = hand;
                net.minecraft.client.network.ClientPlayerEntity clientPlayerEntity4 = MioType1431.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                clientPlayerEntity4.swingHand(hand4);
            }
            if (!bl5) break block16;
            int n3 = 1283725381;
            boolean bl7 = false;
            me.mioclient.MioType1463 mioType1463 = me.mioclient.MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
            mioType1463.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(bl7, n3);
        }
        return true;
    }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      BlockPos var0, Direction var1, boolean var2, Hand var3
   ) {
      Hand var8 = var3;
      boolean var7 = var2;
      Direction var6 = var1;
      Object var5 = null;
      BlockPos var4 = var0;
      return m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var4, (Vec3d)var5, var6, var7, var8);
   }

   public static boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      BlockPos var0, Vec3d var1, Direction var2, boolean var3, Hand var4
   ) {
      Hand var6 = var4;
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var12 = ((LivingEntity)var5).getStackInHand(var6);
      Hand var11 = var4;
      boolean var10 = var3;
      Direction var9 = var2;
      Vec3d var8 = var1;
      BlockPos var7 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var8, var9, var10, var11, var12);
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      BlockPos var0, Vec3d var1, Direction var2, boolean var3, Hand var4, ItemStack var5
   ) {
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world != null
         && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player != null
         && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager != null) {
         ItemStack var8 = var5;
         Block var10001;
         if (var8.getItem() instanceof BlockItem var6) {
            BlockItem var9 = var6;
            var10001 = var9.getBlock();
         } else {
            var10001 = null;
         }

         boolean var13 = true;
         boolean var12 = false;
         Block var11 = var10001;
         BlockPos var10 = var0;
         if (!m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10, var11, var12, var13)) {
            return false;
         }

         int var19 = 520718947;
         Hand var18 = var4;
         boolean var17 = var3;
         Direction var16 = var2;
         Vec3d var15 = var1;
         BlockPos var14 = var0;
         return m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var14, var15, var16, var17, var18, var19);
      } else {
         return false;
      }
   }

   public static boolean m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(net.minecraft.util.math.BlockPos blockPos, net.minecraft.util.math.Vec3d vec3d, net.minecraft.util.math.Direction direction, boolean bl, net.minecraft.util.Hand hand, int n) {
        block11: {
            net.minecraft.util.hit.BlockHitResult blockHitResult;
            net.minecraft.util.math.Direction direction2;
            boolean bl2;
            net.minecraft.util.math.BlockPos blockPos2;
            Object object;
            boolean bl3;
            boolean bl4 = bl3 = bl && direction == null;
            if (direction == null) {
                net.minecraft.util.math.BlockPos blockPos3 = blockPos;
                object = MioType1431.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(blockPos3);
                if (bl) {
                    net.minecraft.util.math.Direction direction3;
                    Object object2 = object;
                    if (((java.util.List)object2).isEmpty()) {
                        direction3 = net.minecraft.util.math.Direction.DOWN;
                    } else {
                        Object object3 = object;
                        direction3 = (net.minecraft.util.math.Direction)((java.util.List)object3).getFirst();
                    }
                    direction = direction3;
                } else {
                    return false;
                }
            }
            if (bl3) {
                blockPos2 = blockPos;
            } else {
                net.minecraft.util.math.Direction direction4 = direction;
                net.minecraft.util.math.BlockPos blockPos4 = blockPos;
                blockPos2 = blockPos4.offset(direction4);
            }
            object = blockPos2;
            int n2 = (((0x4D79570A ^ n + 14) + 15 >>> 15 | (0x4D79570A ^ n + 14) + 15 << 17) ^ protectionSeed) - 14;
            Object object4 = object;
            boolean bl5 = bl2 = MioType1431.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6((net.minecraft.util.math.BlockPos)object4, n2) && !bl3;
            if (bl2) {
                int n3 = (int)(0x4C9B11CFL ^ (long)(n >>> 8));
                boolean bl6 = true;
                me.mioclient.MioType1463 mioType1463 = me.mioclient.MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
                mioType1463.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(bl6, n3);
            }
            if (vec3d == null) {
                net.minecraft.util.math.BlockPos blockPos5 = blockPos;
                net.minecraft.util.math.Direction direction5 = direction;
                net.minecraft.util.math.Vec3i vec3i = direction5.getVector();
                double d = me.mioclient.MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
                net.minecraft.util.math.Vec3d vec3d2 = net.minecraft.util.math.Vec3d.of(vec3i);
                net.minecraft.util.math.Vec3d vec3d3 = vec3d2.multiply(d);
                net.minecraft.util.math.Vec3d vec3d4 = blockPos5.toCenterPos();
                vec3d = vec3d4.add(vec3d3);
            }
            if (bl3) {
                direction2 = direction;
            } else {
                net.minecraft.util.math.Direction direction6 = direction;
                direction2 = direction6.getOpposite();
            }
            net.minecraft.util.hit.BlockHitResult blockHitResult2 = blockHitResult = new net.minecraft.util.hit.BlockHitResult(vec3d, direction2, (net.minecraft.util.math.BlockPos)object, false);
            net.minecraft.util.Hand hand2 = hand;
            me.mioclient.MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(hand2, blockHitResult2);
            me.mioclient.MioEnum0366 mioEnum0366 = me.mioclient.MioEnum0366.INTERACT;
            net.minecraft.util.Hand hand3 = hand;
            me.mioclient.MioType0038 mioType0038 = me.mioclient.MioClient.m$$WJo1vFFRvBQTIDoD76lwq8JRi5CHAWFdHVJvIvHeGOKP5Yfm4h4pNyd27yRnYaVNWBEE3Eqo5LqmVdrtouUBe65tMLW7j0WMQ;
            mioType0038.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(hand3, mioEnum0366);
            if (!bl2) break block11;
            int n4 = ((((0xD1D3BA4A ^ protectionSeed + n) >>> 7 | (0xD1D3BA4A ^ protectionSeed + n) << 25) ^ n) >>> 3 | (((0xD1D3BA4A ^ protectionSeed + n) >>> 7 | (0xD1D3BA4A ^ protectionSeed + n) << 25) ^ n) << 29) ^ protectionSeed;
            boolean bl7 = false;
            me.mioclient.MioType1463 mioType1463 = me.mioclient.MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
            mioType1463.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(bl7, n4);
        }
        return true;
    }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      BlockPos var0, Block var1, boolean var2
   ) {
      boolean var6 = false;
      boolean var5 = var2;
      Block var4 = var1;
      BlockPos var3 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4, var5, var6);
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Box var0, boolean var1, boolean var2
   ) {
      ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Predicate<Entity> lambdaLocal8 = var0x -> !(var0x instanceof ExperienceBottleEntity)
         && !(var0x instanceof ItemEntity)
         && !(var0x instanceof ItemFrameEntity)
         && !(var0x instanceof FireworkRocketEntity)
         && !(var0x instanceof ExperienceOrbEntity);
      Box var7 = var0;
      Class<Entity> var6 = Entity.class;
      ClientWorld var5 = var10000;
      List var9 = ((EntityView)var5).getEntitiesByClass(var6, var7, lambdaLocal8);
      Iterator var3 = var9.iterator();

      while (true) {
         Iterator var10 = var3;
         if (!var10.hasNext()) {
            return false;
         }

         Iterator var11 = var3;
         Entity var4 = (Entity)var11.next();
         Entity var12 = var4;
         Box var14 = var12.getBoundingBox();
         Box var13 = var0;
         if ((
               MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13, var14)
                  || var4 == m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
            )
            && (!(var4 instanceof EndCrystalEntity) || !var2)
            && !(var4 instanceof ArrowEntity)) {
            if (var4 instanceof PlayerEntity) {
               Entity var15 = var4;
               Box var18 = var15.getBoundingBox();
               Box var17 = var0;
               Box var16 = var18;
               if (var16.intersects(var17)) {
                  return true;
               }
            } else if (!var1) {
               return true;
            }
         }
      }
   }

   public static boolean m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(BlockPos var0, int var1) {
      ClientWorld var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      WorldBorder var10000 = var2.getWorldBorder();
      BlockPos var4 = var0;
      WorldBorder var3 = var10000;
      if (var3.contains(var4)) {
         BlockPos var5 = var0;
         if (World.isValid(var5)) {
            BlockPos var6 = var0;
            float var10 = ((Vec3i)var6).getY();
            int var7 = ((-1689080162 + var1 >>> 5 | -1689080162 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
            if (!(var10 >= MioType1312.m$$Q0ZlnU9ET4BYXwCuPYJSeSphQ9jbXisulgRcCg0kvy7WAcn1F6bFHFleMNyGgxUcjAsRJvZAchcPjRhmayhqIWQWzvNs9IXSO(var7))) {
               BlockPos var8 = var0;
               int var11 = ((Vec3i)var8).getY();
               ClientWorld var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
               if (var11 >= ((WorldView)var9).getBottomY()) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      BlockPos var0, Block var1, boolean var2, boolean var3
   ) {
      int var7 = 1595531749;
      BlockPos var6 = var0;
      if (m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var6, var7)) {
         return false;
      }

      BlockPos var8 = var0;
      if (MioType1312.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var8)) {
         return false;
      }

      VoxelShape var10000;
      if (var1 == null) {
         var10000 = VoxelShapes.empty();
      } else {
         Block var9 = var1;
         BlockState var20 = var9.getDefaultState();
         BlockPos var12 = BlockPos.ORIGIN;
         ClientWorld var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var10 = var20;
         var10000 = ((AbstractBlockState)var10).getCollisionShape((BlockView)var11, var12);
      }

      VoxelShape var4 = var10000;
      VoxelShape var13 = var4;
      Box var21;
      if (var13.isEmpty()) {
         var21 = new Box(var0);
      } else {
         VoxelShape var14 = var4;
         Box var22 = var14.getBoundingBox();
         BlockPos var16 = var0;
         Box var15 = var22;
         var21 = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var15, var16);
      }

      Box var5 = var21;
      if (var1 != null && !((MioContract1964)var1).isCollidable()) {
         return true;
      }

      boolean var19 = var3;
      boolean var18 = var2;
      Box var17 = var5;
      return !m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var17, var18, var19);
   }

   public static boolean m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
      BlockPos var0, boolean var1, int var2
   ) {
      int var6 = (
            (((418088149 ^ protectionSeed + var2) >>> 7 | (418088149 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
               | (((418088149 ^ protectionSeed + var2) >>> 7 | (418088149 ^ protectionSeed + var2) << 25) ^ var2) << 29
         )
         ^ protectionSeed;
      boolean var5 = false;
      boolean var4 = var1;
      BlockPos var3 = var0;
      return m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var3, var4, var5, var6);
   }

   public static boolean m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
      BlockPos var0, boolean var1, boolean var2, int var3
   ) {
      int var5 = ((1369379341 + var3 >>> 15 | 1369379341 + var3 << 17) ^ var3 >>> 4) - protectionSeed;
      BlockPos var4 = var0;
      if (m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var4, var5)) {
         return false;
      }

      BlockPos var6 = var0;
      if (MioType1312.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var6)) {
         return false;
      }

      Box var10000 = new Box(var0);
      boolean var9 = var2;
      boolean var8 = var1;
      Box var7 = var10000;
      return !m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var8, var9);
   }

   public static boolean m$$6nzajOCqGH5wOdNjVV06fhcELsJnULNjwu6IUzH9Q5qCLD0psJwPKSCF76Aww8NOSDFYq0bzgGE0iV3AVhiUQdLZTzMiG5Qad(int var0) {
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((PlayerEntity)var1).isSpectator()) {
         ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((LivingEntity)var2).isAlive()) {
            ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!var3.isRiding()) {
               ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!((LivingEntity)var4).isSleeping()) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(net.minecraft.util.math.BlockPos blockPos, boolean bl, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6) {
        java.util.Iterator<net.minecraft.entity.Entity> iterator;
        double d;
        int n;
        int n2;
        int n3;
        net.minecraft.util.math.BlockPos blockPos2;
        net.minecraft.util.math.BlockPos blockPos3;
        net.minecraft.client.world.ClientWorld clientWorld;
        net.minecraft.block.BlockState blockState;
        net.minecraft.util.math.BlockPos blockPos4;
        net.minecraft.util.math.BlockPos blockPos5 = blockPos;
        int n4 = 1558846575;
        if (!me.mioclient.MioType1312.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(blockPos5, n4)) {
            return false;
        }
        int n5 = 0;
        int n6 = 1;
        int n7 = 0;
        net.minecraft.util.math.BlockPos blockPos6 = blockPos;
        net.minecraft.util.math.BlockPos blockPos7 = blockPos4 = blockPos6.add(n7, n6, n5);
        net.minecraft.client.world.ClientWorld clientWorld2 = MioType1431.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
        net.minecraft.block.BlockState blockState2 = ((net.minecraft.world.World)clientWorld2).getBlockState(blockPos7);
        net.minecraft.block.Block block = ((net.minecraft.block.AbstractBlock.AbstractBlockState)blockState2).getBlock();
        if (bl4 ? block != net.minecraft.block.Blocks.AIR && block != net.minecraft.block.Blocks.FIRE : block != net.minecraft.block.Blocks.AIR) {
            return false;
        }
        if (bl && ((net.minecraft.block.AbstractBlock.AbstractBlockState)(blockState = ((net.minecraft.world.World)(clientWorld = MioType1431.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world)).getBlockState(blockPos3 = (blockPos2 = blockPos).add(n3 = 0, n2 = 2, n = 0)))).getBlock() != net.minecraft.block.Blocks.AIR) {
            return false;
        }
        net.minecraft.util.math.BlockPos blockPos8 = blockPos4;
        double d2 = ((net.minecraft.util.math.Vec3i)blockPos8).getX();
        net.minecraft.util.math.BlockPos blockPos9 = blockPos4;
        double d3 = ((net.minecraft.util.math.Vec3i)blockPos9).getY();
        net.minecraft.util.math.BlockPos blockPos10 = blockPos4;
        double d4 = ((net.minecraft.util.math.Vec3i)blockPos10).getZ();
        net.minecraft.util.math.BlockPos blockPos11 = blockPos4;
        double d5 = ((net.minecraft.util.math.Vec3i)blockPos11).getX() + 1;
        net.minecraft.util.math.BlockPos blockPos12 = blockPos4;
        double d6 = ((net.minecraft.util.math.Vec3i)blockPos12).getY();
        if (bl5) {
            long l = 4606281698874543309L;
            d = 0.9;
        } else {
            long l = 0x4000000000000000L;
            d = 2.0;
        }
        net.minecraft.util.math.BlockPos blockPos13 = blockPos4;
        net.minecraft.util.math.Box box = new net.minecraft.util.math.Box(d2, d3, d4, d5, d6 + d, ((net.minecraft.util.math.Vec3i)blockPos13).getZ() + 1);
        int n8 = 0;
        net.minecraft.client.world.ClientWorld clientWorld3 = MioType1431.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
        Iterable<net.minecraft.entity.Entity> iterable = clientWorld3.getEntities();
        java.util.Iterator<net.minecraft.entity.Entity> iterator2 = iterable.iterator();
        while ((iterator = iterator2).hasNext()) {
            net.minecraft.util.math.Box box2;
            net.minecraft.util.math.Box box3;
            net.minecraft.entity.Entity entity;
            java.util.Iterator<net.minecraft.entity.Entity> iterator3 = iterator2;
            net.minecraft.entity.Entity entity2 = iterator3.next();
            net.minecraft.entity.Entity entity3 = entity2;
            if (entity3.isRemoved() || !(entity = entity2).isAlive()) continue;
            net.minecraft.entity.Entity entity4 = entity2;
            net.minecraft.util.math.Box box4 = entity4.getBoundingBox();
            if (entity2 instanceof net.minecraft.entity.player.PlayerEntity && entity2 != MioType1431.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player && bl6) {
                long l = 4576918229304087675L;
                double d7 = 0.01;
                net.minecraft.util.math.Box box5 = box4;
                box4 = box5.expand(d7);
            } else if (entity2 instanceof net.minecraft.entity.decoration.EndCrystalEntity && !bl3) continue;
            if (!(box3 = box4).intersects(box2 = box)) continue;
            ++n8;
            break;
        }
        return !bl2 || n8 == 0;
    }

   public static Block m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(BlockPos var0, int var1) {
      if (var0 == null) {
         return null;
      }

      BlockPos var3 = var0;
      ClientWorld var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var4 = ((World)var2).getBlockState(var3);
      return ((AbstractBlockState)var4).getBlock();
   }

   public static boolean m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(BlockPos var0, int var1) {
      int var3 = (
            (((-1992015670 ^ protectionSeed + var1) >>> 7 | (-1992015670 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
               | (((-1992015670 ^ protectionSeed + var1) >>> 7 | (-1992015670 ^ protectionSeed + var1) << 25) ^ var1) << 29
         )
         ^ protectionSeed;
      BlockPos var2 = var0;
      return ((MioContract1964)m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var2, var3)).isCollidable();
   }

   public static Entity m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BlockPos var0, int var1) {
      ClientWorld var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Iterable var5 = var4.getEntities();
      Iterator var2 = var5.iterator();

      while (true) {
         Iterator var6 = var2;
         if (!var6.hasNext()) {
            return null;
         }

         Iterator var7 = var2;
         Entity var3 = (Entity)var7.next();
         if (var3 instanceof EndCrystalEntity) {
            Entity var8 = var3;
            Box var10000 = var8.getBoundingBox();
            Box var10 = new Box(var0);
            Box var9 = var10000;
            if (var9.intersects(var10) && var3.age >= var1) {
               int var12 = 438126229;
               Entity var11 = var3;
               m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var11, var12);
               return var3;
            }
         }
      }
   }

   public static void m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(Entity var0, int var1) {
      boolean var3 = false;
      Entity var2 = var0;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, var3);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Entity var0, boolean var1) {
      MioType0034 var10000 = MioClient.m$$bE0Ydkbh2ZAKIAJYbs1bU8jIILcTOJgFSDjZNPlPptjmv8vvpn5hoUMbVlbHEDv2W1xlHA4AY3KxZd1JsID8pqXo0ZHvUezA6;
      Entity var2 = var0;
      int var10001 = var2.getId();
      int var5 = 989565868;
      int var4 = var10001;
      MioType0034 var3 = var10000;
      if (var3.m$$0WNZtZ3aEj9w3922hkLzjpTNVo3EHGHprgsNsiyMLciMZpkuZn8h0s4hDl2QaUtTF4AkOcdpF2ZSXEXPIX9FIKO86gqxmogId(var4, var5)) {
         KillEffectsModule var6 = (KillEffectsModule)NativeBridge.module(KillEffectsModule.class);
         if (var6.isToggled() && var0 instanceof PlayerEntity) {
            KillEffectsModule var11 = (KillEffectsModule)NativeBridge.module(KillEffectsModule.class);
            PlayerEntity var12 = (PlayerEntity)var0;
            int var9 = 1428388166;
            PlayerEntity var8 = var12;
            KillEffectsModule var7 = var11;
            var7.m$$kfYj5FBIfUVFFXxgXUbhZ1VPa6csIpvDkUwPatfjROAOlUn2lBX1C9CZT7kh3kFbQCkrGBtyVUUTMQleFiZlDWxNnYydeHgVG(var8, var9);
         }

         ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ((PlayerEntity)var10).resetTicksSinceLastAttack();
      }
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Entity var0, Hand var1) {
      ClientPlayerInteractionManager var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
      ClientPlayerEntity var10001 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      EntityHitResult var10003 = new EntityHitResult(var0);
      Hand var6 = var1;
      EntityHitResult var5 = var10003;
      Entity var4 = var0;
      ClientPlayerEntity var3 = var10001;
      ClientPlayerInteractionManager var2 = var10000;
      var2.interactEntityAtLocation((PlayerEntity)var3, var4, var5, var6);
      Hand var10 = var1;
      Entity var9 = var0;
      ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ClientPlayerInteractionManager var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
      var7.interactEntity((PlayerEntity)var8, var9, var10);
      Hand var12 = var1;
      ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      var11.swingHand(var12);
   }

   public static boolean m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(int var0) {
      MioType0042 var1 = ((AntiCheatModule)NativeBridge.module(AntiCheatModule.class)).m$$WHudDYaraxgtmzkvWE9MNbndvOkx2zrqGyOG65YOpVmv2p0JamPARSYIr7FGsizV1C78ZBg5fCu087PQlUJZup5dW9hQcZKE9;
      return var1.getValue() != MioEnum1138.OFF;
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Block var0) {
      return var0 instanceof CraftingTableBlock
         || var0 instanceof AnvilBlock
         || var0 instanceof ButtonBlock
         || var0 instanceof AbstractPressurePlateBlock
         || var0 instanceof BlockWithEntity
         || var0 instanceof BedBlock
         || var0 instanceof FenceGateBlock
         || var0 instanceof DoorBlock
         || var0 instanceof NoteBlock
         || var0 instanceof TrapdoorBlock;
   }

   public static boolean m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(BlockPos var0, int var1) {
      BlockPos var5 = var0;
      ClientWorld var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var2 = ((World)var4).getBlockState(var5);
      BlockState var6 = var2;
      Block var3 = ((AbstractBlockState)var6).getBlock();
      if (var3 == Blocks.RESPAWN_ANCHOR) {
         return true;
      }

      BlockState var7 = var2;
      return ((AbstractBlockState)var7).hasBlockEntity()
         ? true
         : var3 instanceof BedBlock
            || var3 instanceof AbstractChestBlock
            || var3 instanceof DoorBlock
            || var3 instanceof TrapdoorBlock
            || var3 instanceof ButtonBlock
            || var3 instanceof ComposterBlock
            || var3 instanceof NoteBlock
            || var3 instanceof SignBlock
            || var3 instanceof AnvilBlock
            || var3 instanceof AbstractFurnaceBlock
            || var3 instanceof CraftingTableBlock
            || var3 instanceof EnchantingTableBlock
            || var3 instanceof CakeBlock;
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BlockState var0) {
      Block var2 = Blocks.GLASS_PANE;
      BlockState var1 = var0;
      if (!((AbstractBlockState)var1).isOf(var2)) {
         Block var4 = Blocks.GLASS;
         BlockState var3 = var0;
         if (!((AbstractBlockState)var3).isOf(var4)) {
            BlockState var5 = var0;
            if (!(((AbstractBlockState)var5).getBlock() instanceof StainedGlassBlock)) {
               BlockState var6 = var0;
               if (!(((AbstractBlockState)var6).getBlock() instanceof StainedGlassPaneBlock)) {
                  return false;
               }
            }

            return true;
         }
      }

      return true;
   }

   public Direction m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Direction var1, int var2) {
      Direction[] var10000 = Direction.values();
      Direction var3 = var1;
      return var10000[2 + (var3.getIndex() + var2) % 6];
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Item var0) {
      return var0 instanceof EggItem
         || var0 instanceof SnowballItem
         || var0 instanceof EnderPearlItem
         || var0 instanceof ExperienceBottleItem
         || var0 instanceof ThrowablePotionItem
         || var0 instanceof TridentItem;
   }

   public static void m$$5JtxpqSmGVeRLjtXAbMMLWBr0493VIFnbMnXD4Hklu5gaj9n4iCFUb6IvaqADYNbXwyyCNM8erpnLR1Ag6Xb06Fy5sHgnn55l(int var0) {
      int var2 = -1036018400;
      MioType0557 var1 = m$$5U3tzBO6j1i3C5C1ipGNLuSSpNSOdShFodciANImdP5beGeJo4RgpDj3YdAHRUdz6TG1MNMioeJEEGyXTNDoWjfrDQgurW5R2;
      var1.reset(var2);
   }

   public static boolean m$$owxw802ZkHsnEpxlvx4rt8cCNOzAEItEclfyybBbX7i1coojcnq0mEB12mAlDn1kF4KaPnusrwOHBBkJaU0t2H19rezWxzkLs(int var0) {
      int var4 = -332587967 - (-287134801 | var0) ^ var0 >>> 1;
      long var2 = 50L;
      MioType0557 var1 = m$$5U3tzBO6j1i3C5C1ipGNLuSSpNSOdShFodciANImdP5beGeJo4RgpDj3YdAHRUdz6TG1MNMioeJEEGyXTNDoWjfrDQgurW5R2;
      return !var1.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var2, var4);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      g[0] = "\u0004]OU='\u001aUU\u001a_;\u001dH";
      g[1] = "\r 3CA1\u0006/\"\f ?\r$&V";
      g[2] = boolean.class;
      h[2] = "java/lang/Boolean";
      g[3] = "k\u0016Q&0\u0002u\u001eKim\u0003s\u0012F*0$u\u0005B&s";
      g[4] = "vzVz*GhrL5bGrxTrk\\2KR~`[\u007fzT~";
      g[5] = "4r\u0015V^3:{R^Y(wz\u001f\u001ft\u0010\rQJ\u000f\u000f\u000b;]SN\u0004?\u0011Gyko\u001a(QB\tE\nng\\p}m?BCly0 &VWc\t\bT|w[\u0005\u0003o\u000fXDl?nBmS\u0017\u000fAOH\u0004\u001b b}q~+/sPk`/\u0017]__D\u0015\u0015vO\bo0<BC\u000b\u0006";
      g[6] = int.class;
      h[6] = "java/lang/Integer";
      g[7] = "b%{]\u0002`l,<U\u0005{!-q\u0014\u0000dHsdE!`=/gC\"ck\t;\\\u0005iB/\u0018e#[7,\u001exSIx!\u0004{\u0007L70\u001d\u0006 cu\t\u001fs)dB\u0006&\t?~z3\u001bV-fiv<Z<U968F\u001caw)\u0014]\u001aaU1;x8Amt$I\u0018X](4c,";
      g[8] = "4J,qsK4J;-\u007fD.\u0001;3\u007fQ)pjl-\u001a";
      g[9] = "\u000e!UDV}\u000e!B\u0018Zr\u0014jB\u0006Zg\u0013\u001b\u0013Y\u000e$";
      g[10] = "'\fv!y\u000e'\fa}u\u0001=Gacu\u0014:64<,";
      g[11] = "j5wt_;j5`(S4p~`6S!w\u000f1l\nb";
      g[12] = "%\\\u0010K\u0019>%\\\u0007\u0017\u00151?\u0017\u0007\t\u0015$8fVQG";
      g[13] = "N\u00124+?\u0018N\u0012#w3\u0017TY#i3\u0002S(w1d";
      g[14] = float.class;
      h[14] = "java/lang/Float";
      g[15] = "\u0019m']L\u000f\u0017d`UK\u0014Ze-\u0014\u00157:R}j\u0016\u00011b0G\u0016YF:a[i\u001a\u001ex]~s\u000fGMAwm\u0010\u0006oz~V\t\rEESL-.xbE\u007f\u000eL`9C\u0011\b0d;aD5\u0000\\O\u0004d\u000b;km@cR.[Qu}0=P0vl+;0?WT\u0018\u0019gnyA";
      g[16] = " \u000eW\u0016%zU.\\\u0019454 W\u00120o@";
      g[17] = "I\u0014Wa\u0004\u001eG\u001d\u0010i\u0003\u0005\n\u001c](')i6+H9<E8\u001d[Y\u0006R%\fV7\u0002\u0010 \u001c[U p\u00163{&\u0004F\u0001\u000e=5\u0007G\u0002\u000eU_2LC?J\u001b0B\t>M\u001e\u0017e\u0006O:/3}8\r~^IP; e\f8o$,H/>`(8b8\u001bn\u0015\u000eY[2`CK|#";
      g[18] = long.class;
      h[18] = "java/lang/Long";
      g[19] = "\u001b\r520Q\u0015\u0004r:7JX\u0005?{6I\u000e\u001f#okd\u001d h1\u001cN\u000e\u0004m'mL\u0002Px\u001c\u0017q\f)^\u0016-{\u0015\u0004}& \\4\nCh0\u000f\u0015\u0007t5:P\u0007Xv\u001a\u001b\u000fD\u0005Z3\u001dPG\u0003]k\u0012_&\u0006n,+I9 Y\u001d2t\u0017=++kvGQi:#i\u000e\u0012p\u0013*";
      g[20] = "g2_m:jg2H16e}yH/6pz\b\u0019qc;";
      g[21] = "i*$[s@i*3\u0007\u007fOsa3\u0019\u007fZt\u0010bF&";
      g[22] = "\n\u0016\nvd\u0004\n\u0016\u001d*h\u000b\u0010]\u001d4h\u001e\u0017,Oa;_";
      g[23] = "P\f=B.PP\f*\u001e\"_JG*\u0000\"JM6{Zv";
      g[24] = "\u000f8eXH\u0012\u000f8r\u0004D\u001d\u0015sr\u001aD\b\u0012\u0002#C\u001c";
      g[25] = "\u0003&9~']\r/~v F@.37\u001evY\u0001FE\u0001@!+&~;[(;}\"(c\u0006\u000e&g;K\u0006su]\u001dJ?tn`6f\u0017\u000fD\u007f\u0002\u00004+$B\u0002A\u001a\n\\Y#K(\"R]\u0016@\u001e:$K/v) GU\u0004t\u0016!\"K$e7rBr%V\r\u0014E@\f|\u001dtq^ ";
      g[26] = "}Q\\zC+}QK&O$g\u001aK8O1`k\u0019f\u0017u";
      g[27] = void.class;
      h[27] = "java/lang/Void";
      g[28] = "?\u0016\u0000k\u000bY!\u001e\u001a$lX0\u0005\u0017~J^";
      g[29] = "-\"c\u001aD &-rU#8\"1t\u0019\u0006)";
      g[30] = "A\u0004KP|)A\u0004\\\fp&[O\\\u0012p3\\>\u000eL'x";
      g[31] = "9],K\u0015\u00079];\u0017\u0019\b#\u0016;\t\u0019\u001d$gnVN";
      g[32] = "7\n/3\u0002\u00047\n8o\u000e\u000b-A8q\u000e\u001e*0j+ZZ";
      g[33] = "Pgg^\u001f`Pgp\u0002\u0013oJ,p\u001c\u0013zM]\"BD0";
      g[34] = "0`\u0019\n\u001df0`\u000eV\u0011i*+\u000eH\u0011|-Z^\u001dF9";
      g[35] = double.class;
      h[35] = "java/lang/Double";
      g[36] = "w\u001a\u007fz\u0012\u001e|\u0015n5x\u001dh\u0019e~";
      g[37] = "]MgB'\u001c]Mp\u001e+\u0013G\u0006p\u0000+\u0006@w\"[~B";
      g[38] = "iA!Y`yiA6\u0005lvs\n6\u001blct{gD5\"";
      g[39] = "Boeh\r\u0016Bor4\u0001\u0019X$r*\u0001\f_U\"\u007fVJ";
      g[40] = "-W\".B(#^e&E3n_(gZw5uA\u001aC7\fkV'\u001e\u0012\u0011~\\\u0007i6\u0007~u1h\n\u0002bbwF7\u0010Hb\r}!q]D\u0004M\u0015q\u0004i q4\u0013\nct\u0018\u0012\tzo-\u007f\u0005\u0006p|qI,2\u0000~'q/tjt\u0019c,vun\u0014X,\u0019J|qC\"wGx\u000bz";
      g[41] = "o \u001ajgZo \r6kUuk\r(k@r\u001a_s3\n";
      g[42] = ":|N\"=Q:|Y~1^ 7Y`1K'F\u000b>f\u0001pzVm#K\u000b \u0002:`";
      g[43] = "\u0006_]x&\u0019\u0006_J$*\u0016\u001c\u0014J:*\u0003\u001be\u0018d}ILYE78\u00037\u0003\u0011`z";
      g[44] = "v\u007f}z\u0018Kv\u007fj&\u0014Dl4j8\u0014QkE8cL\u0010";
      g[45] = "N\u0018\u001f8P_P\u0010\u0005w=EH\u0015\f:\nCK\u0017\u001a";
      g[46] = "eD\u0000DUmnK\u0011\u000b8mnV\u0005";
      g[47] = "!\u0006p\f\u001dx?\u000ejCpb'\u000bc\u000eGd$\t";
      g[48] = ")cV:DS'j\u00112CHjk\\swd\fU-$_\t\bJ\nawP\u0015T\u0016`xx\u001eG\u000ed[T\u001e\u007f9$\u001d{\u000e2<.j_\"q?.Il1J@\r|f\u001eH@\u0011\u001ej|O(d\u001e~>pA<nd\u0003R)4\u001ff6H >NL=\\?3IK\tv\u0019&GL\n@\u0014:t";
      g[49] = "O\u000bN;#NA\u0002\t3$U\f\u0003Drzoe!\u0007>:qh!3\u0003\rjl\u001b7?\rql'\u0019g\u0006@m\u001d\u0010!\u000buc>\u0007\u001d\fgG\u0004\u0018\" Rm\u0002'\u0013&yM_\u001a8~[F\f71&cw\\7=\u0002w@4+\u000f0Rt\n)\u001f&Dl)9\u001f!d\u0011)Rf\u0001\u0014\u0012/\u000b\u0010x";
      g[50] = "2L/wa%<Eh\u007ff>qD%>Ly\u0012^V-e0\u0007Cq#>\u001bf\u0019SJa)\u001e\u001cH-I=1\u001em,\\\r&gmSb=o@6Ja$\fxl+>yjf0(=\u000foP`[D\r1hd\\F\u0018\u000f@6s]\u00062ZF[\\}h]P}C\u0013l]D\\\u007f$=QXu9";
      g[51] = "pMDw+NpMS+'Aj\u0006S5'Tmw\u0002n~\u0013";
      g[52] = "t0?r\u00178z9xz\u0010#785;;#T\u001aw[=\u0000Z\u0005Cl6\u0014z\u0001K+0'N0(T=\u0015}fug*8O&{V8\"\\\r`j\u0004:K8cI7\u0006\u007ff{iNoX\u0004@Q2\u0014]\u0007FX\u0007aOdyF3\u0003w&\"x\r<T#A(\u0014nUf(t\u001c\u0006]9py\n";
      g[53] = "`\u0014acjgn\u001d&km|#\u001ck*Qcl\u0012!k2n=\u0005y9prF?\u000eY`D]<.w:cd &ZNB\\C\u001eVDPd\u001a\"cAeu\u0016:bLzT\u0016\rINeW\bzClGI#\u0002h3z}\u001b*<3mK>|m`RGB>tlK@A\u0006lApA\u0017,AV";
      g[54] = "I\u0018C\u0019NOG\u0011\u0004\u0011IT\n\u0010IPbcS8\b\u0018l\u0016k\u0010(GKgK\u0019<\u0012i\u0018\u0012:\t\u001f^qVJ\u001a\u0000\u0012NF\u000e\u0005\"nej\u001b\u000b3eofJ\u0018\u001eeo|9\n\u001eFsW\u001c93fwa\n\u0004Ljiu\u001f\u00065m\u0017\u0016\u001a\u0005\"\u0011yP-'\u0018@F\u0010(Z9kEpD(9f";
      g[55] = "a280\u0001\u0017W\u001780\u0016K[\u0018\"{\u0016U[\r%\nG\n\u000fNm";
      g[56] = "'i^\u0016#')`\u0019\u001e$<daT_\u000b\u0018y=2=\"*\u00184>>z+$[\t\u0013${?5\u00047\u001d+\u0006`\u0012).$\u007fd;M0\u0006$`\u0014\u0003~\u001c\tc\u0012\t\u007f~\u0001c\b\u001f$#\u0002A>)$=r9\u0001\u001c\u0000})GG+\u007fx;_G1\t8rM\u001f:\u0018;\u0012x\u001d8/|}`H-\u0012";
      g[57] = "\u0010TSO.\u0004\u001e]\u0014G)\u001fS\\Y\u0006~;0[>\u0014\u0011\u001e\u0010XMh5\r2XLS$\u0001\u000et.\u0011s\u0004*r+a+3\u0014]\u000eA\u0003\u0011;^1W\u0011\u001c2V,o~\u0004(V<g7\bJROG\u000e20p0\u0010?^6x\u000eC7\u0000\u0018I7E\f-2R\u001e\u0011*\u0002\tz%j5%O\u0007\bz\u0001";
      g[58] = "\u0010\b\r\u0010~'\u001e\u0001J\u0018y<S\u0000\u0007Y'\u0004\u0013UHNc\u0018\u0010+r/V\u001a\n8D\u0017 =4\u0000h\u001bS\u001fE.u\u0014V \u001b#@\u0005Z|M\u0017{0%!\b5q7{\u0001. O5F|\u0011\u0002L\u001e&-O$M\u0014P\u001f7\u0015WO$=K=n2z0\u000e[A)O\u0000M#Q4F2'\\E%E";
      g[59] = "E\u0005:@_5E\u0005-\u001cS:_N-\u0002S/X?\u007fW\u0001k";
      g[60] = "\u000et'jPM\u001fuuZO\u001f\u0006(d75KRt\"!R\b\b&!Z\f\b\u00063+'RN\fp\u001a";
      g[61] = "9,G\u0018\u001aU<=\u0019\u0007#@51\u0019\u0012Ore}AH#\u001c\"(\u0005D^Bd\"Fu";
      g[62] = ">$\u000bIYK/%YyU\u0018?QW\u0003G\bS&\u0007B\u0004\u000f4e]\u0010\u0007t1 X\u0005Z\u001a<\"[\u0004<";
      g[63] = "&{t:\u001d*~jx!-&)fiG\u0014q\u007f.n W+--\u0015";
      g[64] = "%jA_/@6u\u000f\u001a\u0011\\e)O_HyuA\u0004\u0002wT84F\u000fHV\u0015\u007f]=VH%Gy!nz\u0002]}#~d85g#Wy\u0005}][@}q_\u0000;`c(yr0x\u0003\u0018|z9 {\u0015>\u000f\u0006)X,y\u0003\u001ck\\s?s\u0006VS\u0015t\u000e\u0004Xe\u0014<]\u0019|\u0005\u0005JDb,]wx\u0007RkU+d?Rn]'j\u0006\u000fx[(\u0005\u0001\u0005,H2i\u000fZzPI<E\u0007m\b4b\u0003\r.9-jX\u0013*R'9\u0005\u0018\u0011\u0005-4\u000f\u001c!@rn\u0002b(C,y\u000e\u001fv\u0005&:?";
      g[65] = " g;B\u0013Lgog^+\u0019p\u007feXG+$;=\u000e\u0010|#d8NP\u0010-;nV+Ay=x\u0007\u001b\u0006qad?";
      g[66] = "y>\u000b\u0015jmh?Y%d6ylL%mmzyPK`oyx6";
      g[67] = "\u001eGesCN\u001c\\|m{\u0010\u0001N|k\u0007\u0016\u0007#do\u001a\fMI<~\u0016\u0017}";
      g[68] = "\u000ey^C+'[g\u001f\u0002@\"RbEZ,\u0010\u0004%\u0018\u0002yG\u000faAS/~RwG\\@";
      g[69] = "\fSlW.\u001d\u0005I7\\H\u0000\u000bU>IHF\u0002\u001fcKx\u0003]En5*E\bR5['G\u000bSS";
      g[70] = "eU\u0010Q<0a\u001f\u0014PL%3\u0003MQ\u000b1yCAe\u001e\u0003\"r\u007fRw}]\u0016\\N)?&U\u001dE\u0012\u000f/J@kq\u0005a\u0015so\u000e\nMcmrt\u0004Nqf\t\"za\u0016\u001d\\\u0015.r\u0010\u0016_\u001e&v\u0017`\u000e\u0003\u0007xWRyu\u0012FWpL'\rR\u0012cX=\"\u007fKQD\f;Zh\u00135u:zS\u001cH+|p\u0010-\t(q/Q\u001dLw+\"/O\n\"<yAB\b!=\u001f";
      g[71] = "\u001ff\u0013T:{JxR\u0015Q~C}\bM=L\u00108Q\u0011Q\"Td\u0014\u001b,|\u0012nW*";
      g[72] = "\u0012Xmb\u000f\u001d\u0012\u0002-m\u0003gN\b+p\u0015\u000b|_j!O\\+X3.\u000f_\u001b\u001f;r\u0013g\u0012\u001f2lC\u001aLY8/r";
      g[73] = "\u001d-)$\u0018qH3hestA62=\u001fF\u0013whbH\u0011Nu<&\u0015\u007fCw?'s";
      g[74] = "BI\tZ \u0002\u0017WH\u001bK\u0007\u001eR\u0012C'5N\u001fC\u0014K\u0006\u001cI\u0003\u001f \fO\u0014\b$0\u0018\u001ePL\u0019s\u0000\u0019Gr";
      g[75] = "6siE\u0016M}3v\u0011\u0014qjg9u9 d\u0019(O%\u0017n+v@\u0019\u0010r\u0005Dp\u001c=u\u0017{\u0015\u0014\f5\u0007^p\u0005=i3|Q\u00068D$PPB\u0010s6G\u0011\u0004Hp G\u0018&\u0014J\u0000DkA*sthH&\u001bb\fNX !V\u0011po\u0012\u0012]0PN \rT%kRFNI\u0001tlyLkuh\u0011I\u000bc)t)G\u00162:nEIId\"\u0015DBL?.*UC\u001e\u000f";
      g[76] = ".F\u0010l~><\u0018\u001c'\u00104*_s\u007ft&*#\u0014'+c<DW}y`G";
      g[77] = "C.Z\u001etZJ,H\u001erb\u001f:\u001f\u0016\u0018\u0001DVp^\u0014:\u0010oS>\u0016\u0018+Ni\u000b(96d_\u0000wX1PZR\u0014\u0005*iS\u0004\u0004\u0019!Nr!0\u001d(vn+\b\u0018\"SZ\u0007\u000f\u0005\u0005iz\u000e\u0006\u0013\u0000-w5\u0005;5g\b!\u0007#&}^\u000b2\u0019JT\r)\u0013^<{c\u000b\u001aS\u0011L\\7H_\u001e(NVx\u0018\u0016tRnt\u0006K&M^1Y\u0011+3W2\u0007\u0006'N\tt\rE\u0016";
      g[78] = "Q?y#$X\u0002ay#\u0015\u0007\u0003 b?y5Ue<`*bR83hkR\u0017gie\u0015";
      g[79] = "f\u0001\u001aG'/lC\u001a\u001eI6o\u0004\u0007C%\u00048HV\u001aIbe\u0003\u0019O)7{BX$-<e\t\\O'o8\u0002g^'2f\u0004\u0018_%cxx\u0001Hy5{\u0005X\u001fpn\u0002";
      g[80] = "s,>#-\u000e:+5 H\u0017%=&@qZs~!'2\u0000!}Zy2\u000e4w''t\u0004wF";
      g[81] = " k\u0011if\u0001uuP(\r\u0004|p\npa6/5R+\r\u0005~k\u001b,f\u000f-6\u0010\u0017o^\u007fp\fyb\\|qj";
      g[82] = "*\u000flH}k>\u0013.\u001e\u001ea5\u0007q>\u007fy)=y8yx8\u0005stu}#\u0013g\u0015|h=\\\u001e\u0013}o1Q.\u0014!gka";
      g[83] = "\u0013`9=_6\u001510|\u0004DOpw;k\u0002x \t8]\tHm$8\u0005~\u0010<8GF&R\u0000\u001d]S\u007fg\u001c\u0014CL>E'\u001dxU5o\u00180bq\u0016R?&QRtJd ?T\bNf\u0002ji8v\u0012gJW\u0003A0#M\u000e\u0016q\f\u0016Sl\u0005zm\u0015Bw\u0003\u001ab4zD!M3\u001ao4xNmk}\u0004=\u00117f\u0003\b \u001bl%3M\u007fAa[:N!Vm&d\b+\u0015\\";
      g[84] = "qv>P\u0012rbip\u0015,n15:\u001cKwQA\u0005\u001fnSgD\u00063\u00166DC?\u0004rzDu?,sdwu\u001c/R7qS!$f[fy{<T`rW/\tPu_y%\u0014\u0011q[e}VQ1aAz2TFebz\"hpwe%\u0000BAYp\u001dWiZ &-\u0016AelT\u0012m\u0011o#dx]Vg\u007fx@TVna(=\n\u0010d\"\u0019~\n\u0011zfupUGb\u001d";
      g[85] = "35\bB\n)f+I\u0003a,o.\u0013[\r\u001e?bK\u0001apx7\u000f\r\u001c.>=L<";
      g[86] = "|Q\u001cIuK\u007fV\u0001\u0003MEiS\u001a\\!w;\u0010C\u0002MMoJ\u0002\u00052\u0019h\u0017\u0001;";
      g[87] = "W)m\u000bs\u0016\u001c:mA\u0002\f@xqwm('jBIF%W,vG}\f34f_Y\u001b2\nGz\\\u0015Q\u0004$jaSP-AjB3\u00025\"kA\u00104\u000b[z^\u0006<mvIg7-4Y@D#R\tugZ\"5\u0018{eEU\u0007dmW\\,*5_K`%\u000e;$Dx\u0002'-|;>\r]db\u000b{R\u0007i\u001c\u0001`T\t6`\u0001k\u0016\rT";
      g[88] = "\u0001~i^^@Joz\u0013/N\u001e}wEC|H<,\u001b\u0010+\u0014b}A\u001f\u001b\u0013>u\u001b/L\u0010kt\u0012\u001fKLc.\"\u0016Q\u0016}&_H\u0017\u001c>\u0017";
      g[89] = "L\u0019\b\u0007\u0001\u0018\u0014F\u0015Sn\u0003]\b)-?\r#\u0019\u00131\b\u0007\u0011G\u001c\r\u000f\u001b?u,\b\"\u001c-JI\u0000\u0013\\=o,\u0011\"\u0000\tM\r\u0012'-\u001ea\fV\u000f\u001a\fvM\u0010W\u0019\u001avD2\u000b#:u7U5\u001aNY\u00142\u0004\u000b6\u007f\u00044>?+A3\u0006\r4\na\u00124\u0012=\u001fZ\u000eRQ ;E0m\r\u0002\u0012UMR\u000f\u0019\u000bKuT\u0014\u0003\r\u0015\b\nR\tN$";
      g[90] = "C\u001a5\u001ai\u0004B\u0018d\u0004\u0015\u001eT\b4\u0019y,\u0000KkN-{\u0007\u0013i\u000fn\u0017\tL?\u0017\u0015";
      g[91] = "j>CqCHy!\r4}T*}Mq$q:\u0015\u0006,\u001b\\w`D!$^Z+_\u0013:@j\u0013{\u000f\u0002rM\t\u007f\r\u0012lwae\r;qJ)_u,u>\u000b\u0002\u0015\fkg-p\u001e\u0014\u000bW(x\u0017LsZj\r(EPc-\u00012\u0007T<kq(:[Z \f*4m[h_7\u0010\rJ\u001eFL@U8,\u0005|\u0007]d0=u\u0007Tz`@+A^9Q\u00046\u0018M7,Zp\u0012\u000e\u0006mY}MO6(\u0006'@1?+X0LLamRs}";
      g[92] = "JK>b\b4YTp'6(\n\b\"\"\u000e\blm$\u0007O\u001dk`\u001f0qrb^?!\u000e\u0012|[q0Uu\u001fj\u001bfx7OV\u001d`m=mz\u000b\u0015h\u0011\u001d]/6\u000f\u0017m{2\"V,Y{x\u0006Ytx`&0psO[<2\u0007\u0012\u007fX1=Q\u001cH_>\u0016fqv_.\u0013Qsz]&_\u000b)\u0018YxoL!DE@cR|\u0016Zp&\r&\u001b$~8\u000b<]Hpg]$&";
      g[93] = "\u0012l\r\r@)\u0003m_=Nq\u0007&wS%i\u000e<Q^Gs\u001ch\u000b=H-BgU\u0002Y,\u0010W";
      g[94] = "N\u000f\u0017vpr\u001e\rTiz\u0012\u0012\u001f\u0001q}C\u0015\u000ecXR|*mc\\Cb\u0018cpxs@Nmu{-y\frUl_q*Lu{o|\u0015ij[Tv*U\u0017vYBNx\u001cYANHPM)p\\\u001djfqi]=O\\LNO+vtv~\\\u0016aI^Lb1U|c\u007f\u007f7\\s]\u0013w\u0018OP\u007fw.J\n\u001d\u0012/vF\u0003S\"j)\u001c\u000e-p,|\u000bUC}.\u007f\n3";
      g[95] = "|<\\t[6o#\u00121e*<\u007f~\t4$BnD\u0015\u0003.p0K)\u00042^\u0002{,)5L=\u001e$\u0018u\\\u0018{5))h:Z6,\u0004\u007f\u0016[r\u00043m\u0001\u001a4\\0{\u0001\u0013\u0016\u0000\n[\u0002`q>3/.C\u0016\u000f\"W\bS\u00105\u0016J6d\"\u0006\u001dk\u0016E\u0010\u0019\u0014~-YvZ\tZ2gIX+..\u001ay\u001f#r2\"$\u000e*hm]p\twkS\u001b3\u00003!.Eu\np\u0010jX,\u0019~m4\u001e&ZO))G5T2woMve";
      g[96] = ">[( qG`E~!K\u001el[x%',:\u001e'zz{8]}>z\u0006f\u001bw}K";
      g[97] = "\u00046z\u001b&f\u0004%}\u0003\\8\u0006:v\u001d0\nR~)A\\2R>-\u001d1c\u0013:kz";
      g[98] = "x\"7K9?k=y\u000e\u0007#8a\u00156V-Fp/*a't. \u0016f;Z\u001c\u0010\u0013K<H#u\u001bz|X\u0006\u0010\nK l$1\tN\r{\b0Mf:i\u001fq\u000b>9\u007f\u001fx)b\u0003_\u001c\u000bN\\:+0()m+S\u00168/W\u001fN(\u000f\u001dd\u0014o\b./{\u001dz32I8\u0000^,\fv:\"*0qF}*v,IH`{e6%F?-}Mp\fb:%0.Jhy\u0014t3\u0013{wi*u\u00198F-7,\n6;sq&I\u0007";
      g[99] = "afKH\u0002Ury\u0005\r<I!%i5mG_4S)ZMmj\\\u0015]QCXl\u0010pVQg\t\u0018A\u0016ABl\tpJu`M\nugbLLN]Pp[\r\b\u0005Sf[\u0004*YiFXwMgP2tT*VAJRD,luWls\u001e_~vLR,@wcwNJ\u0003jGhpu\u0001H3t\rEF@oh5ECHcf\f\u0018UNl\t\u000b\u0012\u0001]ve\u0005MWE\r0O\u0010@\u001dpn\t\u001a\u0003,ifR\u0004\u0007Gc5\u000f\u000f<WwdKK\u0001\u0014oc\\u\u0005Vhu\u0004\b[\u0010b65";
      g[100] = "\u0005k/4~\u0017Nz<y\u000f\u0019\u001ah1/c+N-`u5|Jpo57L\rx3)\u000fE\rq-yr\u001bK{nH";
      g[101] = "xF\r\u0012J1v\u0019[\n18+]P\u0004]\n\u007f\u0019\t^\n]xF\r\u0012J1v\u0019[\n1";
      g[102] = "\u0002\u0006n6y\u0018\u0014\u000eaf\u001e\u0019^NRIO\u0017 _hUx\u001d\u0012\u0001gi\u007f\u0001<3WlR\u0006.\f2dcF>)WuR\u001a\n\u000bvvW7\u001d'w2\u007f\u0000\u000f06t'\u0003\u00190?V{993L1E\u0000M\u001foVt\u001159\u007fPN%(\u0007Hb}.\t'iPb'\u001c\u001cu6!:8\u0003K\tz\u0013\u0015\u00135bp@H\u0018\u000esp\u001d\u0016\u001eqrrL\bbl6p\u0000\u0014\fa4s\u0001r";
      g[103] = "\u0018\u001c5O\u0014C@C(\u001b{X\t\rsI\u0004XTs\f\u007f\u0014EgP\u0012\u001b'fbBy\u0014:\u0002\u001fo\u0006t\u0017g\u001co.{9RwX\u0002\u001b\tbc\\\u0006Z6a]m%E6sFCy^BBYKw]\u0005bXnpK'\u007faP\u0018`\u0004pT\u001b7y\u0001MCs\"DCmtA\u0017T:\u0000hnu%FY\u001b\\p\u0015\u0001QG@H\u001c\u0001XY\u00105BGR\u001a!";
      g[104] = "u.!\u001aR-f1o_l15m\u0003g=?K|9{\n5y\"6G\r)W\u0010\u0006B .E/cJ\u0011nU\n\u0006[ 2a('X%\u001fv\u0004&\u001c\r(d\u0013gZU+r\u0013nx\t\u0011R\u0010\u001d\u001f7(&<>x\u00069^\u001a.~<\rC$\u0019L\u000f\u0006b\u00048~\u0010\u000fw?$\u0018S\u0012S \u001a'\u0001+|}dW\u0012)wy_\u001e\u00161ep\"@P;&Af]\t((<8\u001b\u0003k\u0019x%B\u0010ed&cHST";
      g[105] = "C42v:\u0018\u001e\"4yUD\u001e76\u007f9vJso)U\u0011\f/8wlL\u001a)7\u0018e^\u0017%9!8H\u0011*V";
      g[106] = ":\u0002\u0018b^\u001eg\u0014\u001em1Bg\u0001\u001ck]p0AM1\r's\u0018\u0001}Z\u0017c\u0013\u0000g1\u0017u\u0019\u0012c\bJc\u001f\u001d\f";
      g[107] = "\u00020,tsSQn,tB\fP/7h.>\u0004cn6xi^74~zV\\,-`B";
      g[108] = "\nS\u000fH\u0002\u0011\u001bR]x\bC\u001b&S\u0002\u001cRgQ\u0003C_U\u0000\u0012Y\u0011\\.";
      g[109] = "0\u001d9-<Jw\u0015e1\u0004\u001f`\u0005g7h-4A?o5z3\u001e:!\u007f\u0016=Al9\u0004FiH7.4\u00036\u0012:P9\u001e3\u0004?`~\u0016o\u0018\u0007";
      g[110] = ".{.\u0002Z#$9.[4:'~3\u0006X\bp3j^4:%~.\fPcw;caU>toj\u0011P/*pS\u0007F%5}7\u0018H<2\u00027\u000eS.qi=]\u000e%Jd?QR&7=hX\t_";
      g[111] = "\u0018N\nk\u000fsMPK*dvDU\u0011r\bD\u0016\u0012K(d*SL\r$\u0019t\u0015FN\u0015";
      g[112] = "M\nxF\u001f\u0006^\u00156\u0003!\u001a\rIh>m\u0007\u001f[b\u000bP&}\tA%G\u000fo5|\u0018X;\u001a\u0014V\u0019`&x\fE\u001cE@d\u0006J\u0012\u001d2\u001e9;BN#y8<0}6g\u0000K\u0002@BB9=5j\u000e\u001f!I\u0016`9C\u00159CC2d\u001e|\u0010\u007f#h+:Bf\r\u0019]{Dh9m\u0002Z{\u001c\u001b\u001f\u0018>K[\u0013C\u0004\u0006\u0016\u001aB\u0011\u00009\u0007\u001b\u0010!";
      g[113] = "cl79*kpsy|\u0014w#/\u0015DEy]>/Xrso` duoAR\u0010aXhSmuii(CH\u0010xXtwj1{]Y`F0?unrQqy-mdQx[qWDR\u000b<On0~([~\u007fHX8]DKUf\u000fow@tF.]hIa}2;+TEb\f\u0004)v1~q4n~mbIi\u007fww=6=x*t\u0003p~qn>~.8{-\u000f:3ah#rduk+\u0012";
      g[114] = "\u001d\\,C\"2\u000eCb\u0006\u001c.]\u001f(\u000f{7=k\u0017\f^\u0013\u000bn\u0014 &v(i-\u0017B:(_-?C$\u001b_\u000e<bw\u001dy37V\u001b\nSi/d \u001e}=\u001a`53S7\u0007!17OoEaq\rkh!d\u0006\tHh1X0\u001bO7\u0013r\u00015Z\u000fDY\u001aL\f?\u0005q%\u0000~\u0000~!/ONjNf'\u0013RRBxzAMb\u0007' L3k\u0004y7@N5Bstq\n(\u001b`z\fTn\u0011#KJY6\u001dy.\u0003^=\u001e\u001c&J\u000eb\u001b#7K\\R";
      g[115] = "08\u0015U~*m.\u0013Z\u0011vm;\u0011\\}D9\u007fK\u0006\u0011#\u007f#\u001fT(~i%\u0010;vpj$A\u000bq,b~q";
      g[116] = "6\ri\u001a0rgLm\\Wz4HqF;H`\r)\u001eWr&Q-\u001a'a$Z)!";
      g[117] = "}<@Yv3l=\u0012itb\u0010mC\u0015tm+yD\r\u007f\f}<@Yv3l=\u0012i";
      g[118] = "h]\u0011}\u0002I/UMa:\u001c8EOgV.l\u0001\u0015>\u0002yi]\u001e0DI,\u0002D=:";
      g[119] = ".2G[R^.9\u0005_0Ds6\u0017{Y^\u007f0z\u0005ZFw5\u001fL]MtPCDU^%-\u001d\u0002_\u001d\u0014";
      g[120] = "\u0007,&<Gn\u00143hyyrGo8e>f\r/4Q+TV\u001e\nfB*)z)z\u001chR9hq'X[&5_DR\u0015y\u0006[;]9\u000f\u0018FAS:\u001d\u0013=\u0017-\u0015zhh y\u0006|ck+q\u0002{\u0015:6P\f;'M@E2;\u0005x\u0012Z&~\u0016l\bu\u000b'$p9l.\u0004f\u0001\u0018vU.aq\u001dg\u000b1X=\u001d&[=hxB|VC:>\u0017k\r-7<\u0014jk";
      g[121] = "S\u0010!\r\u001br]Ow\u0015`{\u0000\u000b|\u001b\fISM\"C]\u001e\u0014\u0012a\r\u000b.\u0004\u0019`\u0017`";
      g[122] = "h)M\u0007\u000f=m8\u0013\u00186(d4\u0013\rZ\u001a4vIZ6qmyC\u0014\u000642#Nj";
      g[123] = "\u0015\u0018\u0007AD,\u0016E\u0007\u0005OA~e\u001c,n GN\u0007@e|\u0015_$\"{~ux\u0003\u0019D$\u0014\u001c$\u001aM0\u0014x$G_\bwP:-\u0002>uh)\u0014T<HcZ\u0017\u0003\u000fAo\u00032E\rVx\u000b c\u0019W~4Lu\u0005Ia[\u001fE3B\u001d'\u001ab\u0011jO],d\u0001Gk#\r\u0006\u0001\\A(=?*TP\u0016\u0004^#ANY}\u0003%\u001d\u0011\u001aMFzG\u001cd";
      g[124] = "o6^o!\u00121(\bn\u001bK=6\u000ejwyjtT4%.i0\u000bq*S7v\u00012\u001b";
      g[125] = "iNj\u001bP_.F6\u0007h\n9V4\u0001\u00048m\u0012lXYohNeV\u0016_-\u0011?[hS0\u001bd\u0018X\u0016oAifT\u000be\u001a*V\u0011T?\u0017T[\fQ)\u0012d\u001c\u0004\r5*";
      g[126] = "m\u00037\u0006\u001cS*\u000bk\u001a$\u0006=\u001bi\u001cH4i_3E\u0018cl\u00038KZS)\\bF$";
      g[127] = "!\nl\u0013-\u00070\u000b>#)D!K8_/BLS<B5\b&\u000b-N.8";
      g[128] = "s.{27Vz4 9QT5\u007f-\u0010*\nD\u000e%\u001e\u0018CR,92atx,\u0018\u0000+zf\r845V(\u001e\u0006\t+t~muo\u0010TD4&\u0017jjA\u000e94n`}.$\"\u001eI$c\u0000j.xe(>\u0010\u001a~%\b</\u001fIw9!2\u001fs]\u0010\b\f3\u007f(/\u001c`2CH\ttP:Ih!=13\\vnDl5\u0000)-t)jZ$S}*4M(.#l>\u000e\u0019";
      g[129] = "KlKWpq\u00133V\u0003\u001fjZ}o\u0005Mk\u0010\f\u0007pC3<\u0000fBTr.\u0000tfrT\u000e1o\f}e&0M@{`,:}R'l\b \tbVd\u0010hx\u0003uA6\u001fRPZI\u0007\u001eYMBd\u0014\u0018Mg]q$\u0018]]tW\u0014\u000bVXv~\u0016(wbFP\u0004/pF.N&\nq=#kGaH\rf4\u001dl6T$l\u001c=]BvsKQ";
      g[130] = "!=gU\t\u0011`8a\u0003w\u001e:dg:MDe0\u001f\u0010\u0019\u00043|t\u0003\f\u001c#\u0001";
      g[131] = "\u0001\u000bg$\\\u001eU\f:'b\u0004\u0001\u001cb;\u000e6]]<`b^\u0010P`f^\u0000\u000e\u0006a\\";
      g[132] = "!s2\bA\u00062l|M\u007f\u001aa0\u001cE'\u0016\u0000R\ft@\u001b#x\u0016N=\u0012!e}K:9\u000b@<S=\u0011\b\u007f/t\u001aB(_*\f@@\tZ\u0000\n%N\u0002-\tl%9\u0010!<X&F\u000eA3Z3C\u0017`\u000ej3\u000e-D2uF\u0015\u0017Cu~<\u0004\u0006zrJ\u0016\u000f-\u007f'G\u00186\u000b~65B\u001bsat\u0005\u0005\u0013/}L\t\u001bN}b|LD\u0014p\u001cuO\u001a\u0003|a+\t\u0010@M";
      g[133] = "R2@LIN\u0012u\u0001H$\u001eI2G\u0001`\u0012W6;\u001d\u001fN\u001c/\u0004\f\u001e\u001c,";
      g[134] = "<ZEIg//E\u000b\fY3|\u0019g4\b=\u0002\b](?70VR\u00148+\u001edb\u0011\u0015,\f[\u0007\u0019$l\u001c~b\b\u00150(\\C\u000b\u0010\u001d?pBO8*-g\u0003\t`);g\n+<\u0013\u001bdyL\u0002*oHZ+3;\u0017nJ-\t\u000f\nP}\u001f:\u0004+p\\-%\r>K@Kf\u0010\u001aT~td2nH\u0003D#:2T;M#3,\u0004F\u0013e9o5\u0002\u000e<*aH\\H6iP\u000b\\I(-<\u0005\u0003\u001f0V";
      g[135] = "S_.CR|]\u0000x[)u\u0000DsUEGT\u0000*\u000e\u0017\u0010Q\\\"\u0002W \u0014\u0003x\u000f)";
      g[136] = "W\u0018\f/z \u0010\u0010P3Bu\u0007\u0000R5.GVB\u000for\u0010Z\u0003V<-)\u0007\u0015P3B";
      g[137] = "0R}?,I#M3z\u0012Up\u0011ysuL\u0010eFpPh&`E\\(\r\u0005g|kLA\u0005Q|CM_6Q_@l\f0wbKX`']8Sj[3slfnN\u001e]f{/J\u001aA>9o\n e9]j}$F9MVK6Afo|z\u0018T^8Waa\u0002ny\u007f^-pQ\u0002/Tb@;2h\\>\\\u00032mT2R:o{R===e/A'Q3:yY\\\u0004ygn\u0001!Z?m-08Rds)[2\u00019x\u0012\t&X\u007f3oW`R<\u0002";
      g[138] = "_M\u0013\u0002\u0007'\u0001SE\u0003=~\rMC\u0007QLZ\u000f\u0019X\u0001\u001b\rZF\u0018\u0003dY]\u001b\u001b=";
      g[139] = "pYt\\!YcF:\u0019\u001fE0\u001aj\u0005XQzZf1Mc!kX\u0006$\u001d^\u000f{\u001az_%L:\u0011Ao,Sg?\"eb\fT;]jNzJ&'dMhA]q\u001ab\u000f:\bFNq\t1\u000bMFu\u000eGZPg{Nu-&rENW\u0018tmQ\u000bD\fnB|Rv\u0010_[Yq4a\"D\"K2QeL~W\n]{\u0011,H:\u0018$K!63\u001bz\\-Km]p\u001f\u001c";
      g[140] = "\u0012T\u0015\u00046A\u001c\u000bC\u001cMSEWU\u00186-\u0015\tC\u000f|@\u0010O\u0014\u000f$-";
      g[141] = "\n\u001caM\u0014\u0019\u0019\u001ejI/\f\n\u001fd\u0016C>VR8qB\u0016\u0002_?\u0001Q\u0014\t[\u0004HU\f\u001bRy\u0016\u0013\u0006Xc";
      g[142] = "P\u00075$[\"\r\u00113+4~\r\u00041-XLY@ks4|\u0003\u00122z\u0004{_\u001ahJ\u0004d\u0004\u0016>sYr\u0002\u0019Q";
      g[143] = "*?j%L\t{~nc+\u0001(zryG3|?+&+]?cn/V\u0003yi-\u001e";
      g[144] = "\u0003`15:\u001d[q=.\n\u0017\bv\u0016%z\u000ba4*-vF\u001cjl'5w";
      g[145] = "6jw\u001f-\u0003qb+\u0003\u0015Vfr)\u0005yd26s\\.37jxRk\u0003r5\"_\u0015";
      g[146] = "\u0016H@\u007f'=N\u0017]+H&\u0007YA~22\u0017;]\u007f\u0016sKEOy\u0006\u001eM\u001b`_x;k+SVs9A\u0012\u0002Y\u0004|y>rQ98v.Cl5>H8\rt*\u0013T\u000eyj\u000esR\u001cL,u$@._Wu\u0002\u001b\u001e\\hx}r\u001bo$&!I,_yr\t{\bd):\tA\u0004\u0000\u0015u'\u0015\b\u0005%2/I\u0014=),r\u001b\u000b\rls(\u0016u\u0004o-?\u001a\bZ)'|+";
      g[147] = "@7Wl;oD!\b5K2\faeI\u001a<rp_U-6@.Pi**n\u001c`l\u0007-|#\u0005d6ml\u0006`u\u00071X$Av\u0002\u001cO\b@2*+]\u001f\u0001tr(K\u001f\bV.\u0012k\u001c{1\u0010+\u001f0XV!:g\u0016HP\u001b\u000ez(\u007fb(\u0005[\b^P7\fN3B6t\u0011j,|\t&(Eq\u0002y5*Nu94/i]u\ts'5AMTv.k\u001b=Gt%o ";
      g[148] = "\u0010\u0004P=\u000b\u0012S\u001cW*5J\u0006\u0002]$YxTO\u0005r5R\u0012FO\u007fKFZC\u0005C";
      g[149] = "\u0006R9=q\u007f\u0015MwxOcF\u0011\fI\u0015d\u0004E+_.j\u0014y=]\nI\rx;i!kTR\r?~e\u0006P5_$\u007fSMyp%o\u0011\u0006*p\u0010d)o*^>BQf}x\u0003D\u0004S??\u001fD,\u0005\u0007K\u001e?.z(]\u000eAPq>R3fS[#b\u0012A\rV{F\u0006j\f^z\u0000rbT@\u007f05j\b\\G<+7ZCwytmW=*k*~TB~lw}j";
      g[150] = " 0rQBn~.$Px7r0\"T\u0014\u0005%sr\u000eBRr''KF-& zHxke)>\u0002\u00055##}3";
      g[151] = "&-l\u001a`\u0000,olC\u000e\u0019/(q\u001eb+xe)D\u000e\u0019-(l\u0014j@\u007fm!yo\u001d|9(\tj\f\"&\u0011\u001da\u001b3oz\u00172F8Tw\u0015>\u001a;).B7AB";
      g[152] = "G9?+?bB(a4\u0006wK$a!jE\u001da=v?\u0012\u001f\"d:7oAdny\u0006";
      g[153] = "8U_\u000b4,)T\r;:t3\u0012\u000bZ7hUWS\u0000ih2\u0014\tRj\u0013l\u0014\u0007G`n2R\r\u0004Q";
      g[154] = "F=\u001ex|~Kh\u001cz@&\u001b})E\u0011(el\u0013Y&\"W2\u001ce!>y\u0000,`\f9k?Ih=y{\u001a,y\f%O8\rz\t\bX\u0014\f>!?J\u0003Mxy<\\\u0003DZ%\u0006|\u00007=\u001b?\b,\u0014Z*.p\n\u0004\\\u0010\u001am43n#\u0011L\u0014\u0012\\<\u0018Y/\u000e:\u007f\u0005}00\u0005$,P Nn.\u007f\r+uw\u007fyO=\u0018g.\u007f\\Q\u0017:.?Q?\u001a8->7";
      g[155] = "3hO9z^7~\u0010`\n\u0003\u007f>}\u001c[\r\u0001/G\u0000l\u00073qH<k\u001b\u001dCx9F\u001c\u000f|\u001d1w\\\u001fYx F\u0000+{Y#C-<WXgk\u001a.@\u0019!3\u00198@\u0010\u0003o#\u0018CcdQ\u001alo@\u0003`\u000b\u0014IP\u0005Z?\twg7i4(WF\u0005v==lZc5 \u0019sd\\g\u00196.\u001a,t\u001b=*!1u\u0003o)Q\"w\bk\u0012\u0018&o\u001aboF`eYS";
      g[156] = "\u001a\b6\u000elMIV6\u000e]\u0012H\u0017-\u00121 \u0015PwM]JAU0Mm\rI\t,ub\u000b\u0015\twI<\u0015C\bM";
      g[157] = "V1X-:C\u0006uK$b|\u000epu8i\u0013\u000bfE_?\u0006\nw\u0018\"a@\u00004)";
      g[158] = "7jW\u00075j$h\\\u0003\u000e\u007f7iR\\bMc-\u000b\u0007\u000e}9\u007fQ\u000b>zew\u000b;ce?)\tKpg4-2";
      g[159] = "4o\u0016\f]Et(W\b0\u0003+q\u0002T]\u0004-q)QK\u0004J.\\\u000b\b\u0003-m\u0006Y\u000bx',P\u0000UG6-\u00020";
      g[160] = "]\u000e`Z\u0003lN\u0011.\u001f=p\u001dMB'l~c\\x;[tQ\u0002w\u0007\\h\u007f0G\u0002qom\u000f\"\n@/}*G\u001bqsI\bf\u0018t^^$g\\\\iL3&\u001a\u0004jZ3/8XPz0\\_fi\u000e\u001c\u007f8Wxv:o>mLk\u0004X\f^GJ$y>AN_\u001feX\u0002S{\u0000[g\u0000q\u000f\u001c&WGyS\u0000\u001eWBq_\u000e'\nTwPa \u0000\u0000dJ\r._V|1Xd\u0002A$L\u0006\"\b\u0002\u0015U\u000ey\u0016\u0006~_]$\u001d=,K\u0004bV@r\r\u000e!g";
      g[161] = "\u001e~-+{)@`{*ApL~}.-B\u001b<'sy\u0015Ocr(1n\u0011y#%A(E<`qqoM`|I.,Y9z$\u007fm]\u007f\u001d";
      g[162] = "F\u0014?UT5\u0015J?Uej\u0014\u000b$I\tXILu\u0016epD\u00129T_w\u0007\u0016}.\bp\u001cK\u007f^\u001br\u0017OD\u0015\u000fk\u001a\u0012!\\\b`\u0019w)\u0015X?\u001cH8\u0014\n\u000f";
      g[163] = "\n=:2\u0005\u001cYc:24CX\"!.Xq\u0005`{p4TJ =8_\u001f[3pI";
      g[164] = "\u0005vSS#\u000b\u0016i\u001d\u0016\u001d\u0017E5q.L\u0019;$K2{\u0013\tzD\u000e|\u000f'Ht\u000bQ\b5w\u0011\u0003`H%Rt\u0012Q\u0014\u0011pU\u0011T9\u0006\\TU|\u000e\u0014K\u0015\u0013$\r\u0002K\u001c1x7\"HoVF\u000eVdL1w\u001f.B\\7M+3|k\u0005~ \u0012\\J7a)\u0007gVQ\"4#xhn \u0016Wd\u0015^g\u001e\u000bx-Wg\u0017\u0015(P\t!\u001dV\u0019I\u0001z\u0003RrCR'\bi W\u000baC\u0014~\u0011\u0001\"r";
      g[165] = "yc~\u001fahhb,/e,Y=;SuW-\"&S5*sd,\u0010\u0004";
      g[166] = "\u000f\\0 R\u0005ZBqa9\u0000SG+9U2\u0005\u0002wb9\\D^7oD\u0002\u0002Tt^";
      g[167] = "\u0004X\u000b\r\u000b&\u0001IU\u001223\bEU\u0007^\u0001X\t\u000fQ2;\u001a\\\t[B(\u0018W\r`";
      g[168] = "(\u000f\n\u0013\u0017m;\u0010DV)qhL(nx\u007f\u0016]\u0012rOu$\u0003\u001dNHi\n1-Ken\u0018\u000eHCT.\b+-Rer<\t\fQ`_+%\r\u0015Hh92LS\u0010k/2EqLQ\u000f16\u0016rh{\u001d\u0015qCy\u0003;\u0005wyM\u001e\u00052EJF?%\u0013wUO*\u001e\u000f\u0011\u0016R\u000e\u00011.Huz\rM^Md$\u0012t\u0017Sq8Q\tI\u0015{{`\u0016\u0011Gh\"\u000e\u001b\u0013DiD";
      g[169] = "'\u0007\u001fAh\u000f4\u0018Q\u0004V\u0013gD=<\u0007\u001d\u0019U\u0007 0\u0017+\u000b\b\u001c7\u000b\u000598\u0019\u001a\f\u0017\u0006]\u0011+L\u0007#8\u0000\u001a\u00103\u0001\u0019\u0003\u001f=$-\u0018G7\n6:Y\u0001o\t :P#33\u00009#D\r\nt\u0015\u0000#<\u001b\f3\u0010%\u0006/\u0011\r'\u00175$0-\u0006%*-%\u0016\u001aCi0\u0001\t$|k\u0012u\u0015YL,\u001a)\ta@2G{\u0016Q\u0005m\u001dvhX\u00063\nz\u0015\u0006@9IKQ\u001b\u0019*G6\u000f]\u0013ivp\u0002\u0005\u001f3\u00139\u0005\u000e\u001cVK/V\u001cDf\f'\n\u0000|";
   }

   static {
      long[] var18 = new long[]{
         8225525383725001998L,
         1593395690305176141L,
         -358265138223183987L,
         -1924615724625768865L,
         -8604033948697785244L,
         -7055846870023235177L,
         3210533800131892491L,
         7100739591494567052L,
         -8088808735643859853L,
         -5015971361116806461L,
         -676507681229562142L,
         -2562234043510438109L,
         -2921090914233367864L,
         142627487826022790L,
         -3378833451675532296L,
         -5727770751423171950L,
         3030963662790813024L,
         -1893080316228066500L,
         -6873156907545119295L,
         -2415361963293125697L,
         -803350525509396985L,
         2938431315242932170L,
         362879113012519127L,
         -7623311678174697426L,
         -6015032279545137914L,
         -1365698552444414741L,
         7686813544731472681L,
         7838584237519625811L,
         4700131403971298341L,
         3691466773094612826L,
         5961740132187782765L,
         1294598434472988640L,
         -8276708731637088894L,
         -2666305870732314315L,
         7025465235456206043L,
         -909956437455533962L,
         8592109066648797647L,
         -2111188132899723884L,
         6130876588724637425L,
         5442032262970221035L,
         -2084934219246702790L,
         4692450166291080950L,
         3822902365274542760L,
         6403652273925103624L,
         -6807304208130722960L,
         2744845227392586236L,
         2326320913610050363L,
         5249600186225264957L,
         -3746470211006377417L,
         8243064138025692877L,
         -3843583620704852420L,
         -3413712314981683763L,
         -5475477547975347632L,
         -6852179861613969530L,
         6026708327585887575L,
         -3298906932335843857L,
         3840144181710074482L,
         965759895433862498L,
         7419189854857641251L,
         9161141675208247796L,
         -3127603932327088465L,
         -5358666893248269115L,
         2444502498925375876L,
         -8709721033047578773L,
         737376517138793238L,
         2938360925958035918L,
         -7367177855447185587L,
         -257732643090191499L,
         829096884589419573L,
         -1320303642252755409L,
         -7903340133294127306L,
         -2017257562244655386L,
         -2353269923893456739L,
         8525453146086323749L,
         995905902958557188L,
         9060089570506074263L,
         6272226658412587379L,
         -2252215259528820887L,
         -3488170266306213671L,
         -7337860404861420210L,
         500208851897134944L,
         3345979521945249365L,
         7269044340651455799L,
         -2332567978788802128L,
         -3238545999282370766L
      };
      c = var18;
      Integer[] var19 = new Integer[85];
      d = var19;
      long[] var20 = new long[]{
         2274451698461006912L,
         -7314837331541822823L,
         -2364243732386521579L,
         60162290808411494L,
         2473066022370538414L,
         4031454481010223610L,
         5960272629401808189L,
         4702287121292705506L,
         6792844204606174365L,
         1954169677330026548L,
         8950320182034606309L,
         5771881982136730799L,
         9119039983308860996L,
         8983849515349247750L,
         -7143642406449156972L
      };
      e = var20;
      Long[] var21 = new Long[15];
      f = var21;
      Object[] var22 = new Object[]{
         "\u0004]OU='\u001aUU\u001a_;\u001dH",
         "\r 3CA1\u0006/\"\f ?\r$&V",
         boolean.class,
         "k\u0016Q&0\u0002u\u001eKim\u0003s\u0012F*0$u\u0005B&s",
         "vzVz*GhrL5bGrxTrk\\2KR~`[\u007fzT~",
         "4r\u0015V^3:{R^Y(wz\u001f\u001ft\u0010\rQJ\u000f\u000f\u000b;]SN\u0004?\u0011Gyko\u001a(QB\tE\nng\\p}m?BCly0 &VWc\t\bT|w[\u0005\u0003o\u000fXDl?nBmS\u0017\u000fAOH\u0004\u001b b}q~+/sPk`/\u0017]__D\u0015\u0015vO\bo0<BC\u000b\u0006",
         int.class,
         "b%{]\u0002`l,<U\u0005{!-q\u0014\u0000dHsdE!`=/gC\"ck\t;\\\u0005iB/\u0018e#[7,\u001exSIx!\u0004{\u0007L70\u001d\u0006 cu\t\u001fs)dB\u0006&\t?~z3\u001bV-fiv<Z<U968F\u001caw)\u0014]\u001aaU1;x8Amt$I\u0018X](4c,",
         "4J,qsK4J;-\u007fD.\u0001;3\u007fQ)pjl-\u001a",
         "\u000e!UDV}\u000e!B\u0018Zr\u0014jB\u0006Zg\u0013\u001b\u0013Y\u000e$",
         "'\fv!y\u000e'\fa}u\u0001=Gacu\u0014:64<,",
         "j5wt_;j5`(S4p~`6S!w\u000f1l\nb",
         "%\\\u0010K\u0019>%\\\u0007\u0017\u00151?\u0017\u0007\t\u0015$8fVQG",
         "N\u00124+?\u0018N\u0012#w3\u0017TY#i3\u0002S(w1d",
         float.class,
         "\u0019m']L\u000f\u0017d`UK\u0014Ze-\u0014\u00157:R}j\u0016\u00011b0G\u0016YF:a[i\u001a\u001ex]~s\u000fGMAwm\u0010\u0006oz~V\t\rEESL-.xbE\u007f\u000eL`9C\u0011\b0d;aD5\u0000\\O\u0004d\u000b;km@cR.[Qu}0=P0vl+;0?WT\u0018\u0019gnyA",
         " \u000eW\u0016%zU.\\\u0019454 W\u00120o@",
         "I\u0014Wa\u0004\u001eG\u001d\u0010i\u0003\u0005\n\u001c](')i6+H9<E8\u001d[Y\u0006R%\fV7\u0002\u0010 \u001c[U p\u00163{&\u0004F\u0001\u000e=5\u0007G\u0002\u000eU_2LC?J\u001b0B\t>M\u001e\u0017e\u0006O:/3}8\r~^IP; e\f8o$,H/>`(8b8\u001bn\u0015\u000eY[2`CK|#",
         long.class,
         "\u001b\r520Q\u0015\u0004r:7JX\u0005?{6I\u000e\u001f#okd\u001d h1\u001cN\u000e\u0004m'mL\u0002Px\u001c\u0017q\f)^\u0016-{\u0015\u0004}& \\4\nCh0\u000f\u0015\u0007t5:P\u0007Xv\u001a\u001b\u000fD\u0005Z3\u001dPG\u0003]k\u0012_&\u0006n,+I9 Y\u001d2t\u0017=++kvGQi:#i\u000e\u0012p\u0013*",
         "g2_m:jg2H16e}yH/6pz\b\u0019qc;",
         "i*$[s@i*3\u0007\u007fOsa3\u0019\u007fZt\u0010bF&",
         "\n\u0016\nvd\u0004\n\u0016\u001d*h\u000b\u0010]\u001d4h\u001e\u0017,Oa;_",
         "P\f=B.PP\f*\u001e\"_JG*\u0000\"JM6{Zv",
         "\u000f8eXH\u0012\u000f8r\u0004D\u001d\u0015sr\u001aD\b\u0012\u0002#C\u001c",
         "\u0003&9~']\r/~v F@.37\u001evY\u0001FE\u0001@!+&~;[(;}\"(c\u0006\u000e&g;K\u0006su]\u001dJ?tn`6f\u0017\u000fD\u007f\u0002\u00004+$B\u0002A\u001a\n\\Y#K(\"R]\u0016@\u001e:$K/v) GU\u0004t\u0016!\"K$e7rBr%V\r\u0014E@\f|\u001dtq^ ",
         "}Q\\zC+}QK&O$g\u001aK8O1`k\u0019f\u0017u",
         void.class,
         "?\u0016\u0000k\u000bY!\u001e\u001a$lX0\u0005\u0017~J^",
         "-\"c\u001aD &-rU#8\"1t\u0019\u0006)",
         "A\u0004KP|)A\u0004\\\fp&[O\\\u0012p3\\>\u000eL'x",
         "9],K\u0015\u00079];\u0017\u0019\b#\u0016;\t\u0019\u001d$gnVN",
         "7\n/3\u0002\u00047\n8o\u000e\u000b-A8q\u000e\u001e*0j+ZZ",
         "Pgg^\u001f`Pgp\u0002\u0013oJ,p\u001c\u0013zM]\"BD0",
         "0`\u0019\n\u001df0`\u000eV\u0011i*+\u000eH\u0011|-Z^\u001dF9",
         double.class,
         "w\u001a\u007fz\u0012\u001e|\u0015n5x\u001dh\u0019e~",
         "]MgB'\u001c]Mp\u001e+\u0013G\u0006p\u0000+\u0006@w\"[~B",
         "iA!Y`yiA6\u0005lvs\n6\u001blct{gD5\"",
         "Boeh\r\u0016Bor4\u0001\u0019X$r*\u0001\f_U\"\u007fVJ",
         "-W\".B(#^e&E3n_(gZw5uA\u001aC7\fkV'\u001e\u0012\u0011~\\\u0007i6\u0007~u1h\n\u0002bbwF7\u0010Hb\r}!q]D\u0004M\u0015q\u0004i q4\u0013\nct\u0018\u0012\tzo-\u007f\u0005\u0006p|qI,2\u0000~'q/tjt\u0019c,vun\u0014X,\u0019J|qC\"wGx\u000bz",
         "o \u001ajgZo \r6kUuk\r(k@r\u001a_s3\n",
         ":|N\"=Q:|Y~1^ 7Y`1K'F\u000b>f\u0001pzVm#K\u000b \u0002:`",
         "\u0006_]x&\u0019\u0006_J$*\u0016\u001c\u0014J:*\u0003\u001be\u0018d}ILYE78\u00037\u0003\u0011`z",
         "v\u007f}z\u0018Kv\u007fj&\u0014Dl4j8\u0014QkE8cL\u0010",
         "N\u0018\u001f8P_P\u0010\u0005w=EH\u0015\f:\nCK\u0017\u001a",
         "eD\u0000DUmnK\u0011\u000b8mnV\u0005",
         "!\u0006p\f\u001dx?\u000ejCpb'\u000bc\u000eGd$\t",
         ")cV:DS'j\u00112CHjk\\swd\fU-$_\t\bJ\nawP\u0015T\u0016`xx\u001eG\u000ed[T\u001e\u007f9$\u001d{\u000e2<.j_\"q?.Il1J@\r|f\u001eH@\u0011\u001ej|O(d\u001e~>pA<nd\u0003R)4\u001ff6H >NL=\\?3IK\tv\u0019&GL\n@\u0014:t",
         "O\u000bN;#NA\u0002\t3$U\f\u0003Drzoe!\u0007>:qh!3\u0003\rjl\u001b7?\rql'\u0019g\u0006@m\u001d\u0010!\u000buc>\u0007\u001d\fgG\u0004\u0018\" Rm\u0002'\u0013&yM_\u001a8~[F\f71&cw\\7=\u0002w@4+\u000f0Rt\n)\u001f&Dl)9\u001f!d\u0011)Rf\u0001\u0014\u0012/\u000b\u0010x",
         "2L/wa%<Eh\u007ff>qD%>Ly\u0012^V-e0\u0007Cq#>\u001bf\u0019SJa)\u001e\u001cH-I=1\u001em,\\\r&gmSb=o@6Ja$\fxl+>yjf0(=\u000foP`[D\r1hd\\F\u0018\u000f@6s]\u00062ZF[\\}h]P}C\u0013l]D\\\u007f$=QXu9",
         "pMDw+NpMS+'Aj\u0006S5'Tmw\u0002n~\u0013",
         "t0?r\u00178z9xz\u0010#785;;#T\u001aw[=\u0000Z\u0005Cl6\u0014z\u0001K+0'N0(T=\u0015}fug*8O&{V8\"\\\r`j\u0004:K8cI7\u0006\u007ff{iNoX\u0004@Q2\u0014]\u0007FX\u0007aOdyF3\u0003w&\"x\r<T#A(\u0014nUf(t\u001c\u0006]9py\n",
         "`\u0014acjgn\u001d&km|#\u001ck*Qcl\u0012!k2n=\u0005y9prF?\u000eY`D]<.w:cd &ZNB\\C\u001eVDPd\u001a\"cAeu\u0016:bLzT\u0016\rINeW\bzClGI#\u0002h3z}\u001b*<3mK>|m`RGB>tlK@A\u0006lApA\u0017,AV",
         "I\u0018C\u0019NOG\u0011\u0004\u0011IT\n\u0010IPbcS8\b\u0018l\u0016k\u0010(GKgK\u0019<\u0012i\u0018\u0012:\t\u001f^qVJ\u001a\u0000\u0012NF\u000e\u0005\"nej\u001b\u000b3eofJ\u0018\u001eeo|9\n\u001eFsW\u001c93fwa\n\u0004Ljiu\u001f\u00065m\u0017\u0016\u001a\u0005\"\u0011yP-'\u0018@F\u0010(Z9kEpD(9f",
         "a280\u0001\u0017W\u001780\u0016K[\u0018\"{\u0016U[\r%\nG\n\u000fNm",
         "'i^\u0016#')`\u0019\u001e$<daT_\u000b\u0018y=2=\"*\u00184>>z+$[\t\u0013${?5\u00047\u001d+\u0006`\u0012).$\u007fd;M0\u0006$`\u0014\u0003~\u001c\tc\u0012\t\u007f~\u0001c\b\u001f$#\u0002A>)$=r9\u0001\u001c\u0000})GG+\u007fx;_G1\t8rM\u001f:\u0018;\u0012x\u001d8/|}`H-\u0012",
         "\u0010TSO.\u0004\u001e]\u0014G)\u001fS\\Y\u0006~;0[>\u0014\u0011\u001e\u0010XMh5\r2XLS$\u0001\u000et.\u0011s\u0004*r+a+3\u0014]\u000eA\u0003\u0011;^1W\u0011\u001c2V,o~\u0004(V<g7\bJROG\u000e20p0\u0010?^6x\u000eC7\u0000\u0018I7E\f-2R\u001e\u0011*\u0002\tz%j5%O\u0007\bz\u0001",
         "\u0010\b\r\u0010~'\u001e\u0001J\u0018y<S\u0000\u0007Y'\u0004\u0013UHNc\u0018\u0010+r/V\u001a\n8D\u0017 =4\u0000h\u001bS\u001fE.u\u0014V \u001b#@\u0005Z|M\u0017{0%!\b5q7{\u0001. O5F|\u0011\u0002L\u001e&-O$M\u0014P\u001f7\u0015WO$=K=n2z0\u000e[A)O\u0000M#Q4F2'\\E%E",
         "E\u0005:@_5E\u0005-\u001cS:_N-\u0002S/X?\u007fW\u0001k",
         "\u000et'jPM\u001fuuZO\u001f\u0006(d75KRt\"!R\b\b&!Z\f\b\u00063+'RN\fp\u001a",
         "9,G\u0018\u001aU<=\u0019\u0007#@51\u0019\u0012Ore}AH#\u001c\"(\u0005D^Bd\"Fu",
         ">$\u000bIYK/%YyU\u0018?QW\u0003G\bS&\u0007B\u0004\u000f4e]\u0010\u0007t1 X\u0005Z\u001a<\"[\u0004<",
         "&{t:\u001d*~jx!-&)fiG\u0014q\u007f.n W+--\u0015",
         "%jA_/@6u\u000f\u001a\u0011\\e)O_HyuA\u0004\u0002wT84F\u000fHV\u0015\u007f]=VH%Gy!nz\u0002]}#~d85g#Wy\u0005}][@}q_\u0000;`c(yr0x\u0003\u0018|z9 {\u0015>\u000f\u0006)X,y\u0003\u001ck\\s?s\u0006VS\u0015t\u000e\u0004Xe\u0014<]\u0019|\u0005\u0005JDb,]wx\u0007RkU+d?Rn]'j\u0006\u000fx[(\u0005\u0001\u0005,H2i\u000fZzPI<E\u0007m\b4b\u0003\r.9-jX\u0013*R'9\u0005\u0018\u0011\u0005-4\u000f\u001c!@rn\u0002b(C,y\u000e\u001fv\u0005&:?",
         " g;B\u0013Lgog^+\u0019p\u007feXG+$;=\u000e\u0010|#d8NP\u0010-;nV+Ay=x\u0007\u001b\u0006qad?",
         "y>\u000b\u0015jmh?Y%d6ylL%mmzyPK`oyx6",
         "\u001eGesCN\u001c\\|m{\u0010\u0001N|k\u0007\u0016\u0007#do\u001a\fMI<~\u0016\u0017}",
         "\u000ey^C+'[g\u001f\u0002@\"RbEZ,\u0010\u0004%\u0018\u0002yG\u000faAS/~RwG\\@",
         "\fSlW.\u001d\u0005I7\\H\u0000\u000bU>IHF\u0002\u001fcKx\u0003]En5*E\bR5['G\u000bSS",
         "eU\u0010Q<0a\u001f\u0014PL%3\u0003MQ\u000b1yCAe\u001e\u0003\"r\u007fRw}]\u0016\\N)?&U\u001dE\u0012\u000f/J@kq\u0005a\u0015so\u000e\nMcmrt\u0004Nqf\t\"za\u0016\u001d\\\u0015.r\u0010\u0016_\u001e&v\u0017`\u000e\u0003\u0007xWRyu\u0012FWpL'\rR\u0012cX=\"\u007fKQD\f;Zh\u00135u:zS\u001cH+|p\u0010-\t(q/Q\u001dLw+\"/O\n\"<yAB\b!=\u001f",
         "\u001ff\u0013T:{JxR\u0015Q~C}\bM=L\u00108Q\u0011Q\"Td\u0014\u001b,|\u0012nW*",
         "\u0012Xmb\u000f\u001d\u0012\u0002-m\u0003gN\b+p\u0015\u000b|_j!O\\+X3.\u000f_\u001b\u001f;r\u0013g\u0012\u001f2lC\u001aLY8/r",
         "\u001d-)$\u0018qH3hestA62=\u001fF\u0013whbH\u0011Nu<&\u0015\u007fCw?'s",
         "BI\tZ \u0002\u0017WH\u001bK\u0007\u001eR\u0012C'5N\u001fC\u0014K\u0006\u001cI\u0003\u001f \fO\u0014\b$0\u0018\u001ePL\u0019s\u0000\u0019Gr",
         "6siE\u0016M}3v\u0011\u0014qjg9u9 d\u0019(O%\u0017n+v@\u0019\u0010r\u0005Dp\u001c=u\u0017{\u0015\u0014\f5\u0007^p\u0005=i3|Q\u00068D$PPB\u0010s6G\u0011\u0004Hp G\u0018&\u0014J\u0000DkA*sthH&\u001bb\fNX !V\u0011po\u0012\u0012]0PN \rT%kRFNI\u0001tlyLkuh\u0011I\u000bc)t)G\u00162:nEIId\"\u0015DBL?.*UC\u001e\u000f",
         ".F\u0010l~><\u0018\u001c'\u00104*_s\u007ft&*#\u0014'+c<DW}y`G",
         "C.Z\u001etZJ,H\u001erb\u001f:\u001f\u0016\u0018\u0001DVp^\u0014:\u0010oS>\u0016\u0018+Ni\u000b(96d_\u0000wX1PZR\u0014\u0005*iS\u0004\u0004\u0019!Nr!0\u001d(vn+\b\u0018\"SZ\u0007\u000f\u0005\u0005iz\u000e\u0006\u0013\u0000-w5\u0005;5g\b!\u0007#&}^\u000b2\u0019JT\r)\u0013^<{c\u000b\u001aS\u0011L\\7H_\u001e(NVx\u0018\u0016tRnt\u0006K&M^1Y\u0011+3W2\u0007\u0006'N\tt\rE\u0016",
         "Q?y#$X\u0002ay#\u0015\u0007\u0003 b?y5Ue<`*bR83hkR\u0017gie\u0015",
         "f\u0001\u001aG'/lC\u001a\u001eI6o\u0004\u0007C%\u00048HV\u001aIbe\u0003\u0019O)7{BX$-<e\t\\O'o8\u0002g^'2f\u0004\u0018_%cxx\u0001Hy5{\u0005X\u001fpn\u0002",
         "s,>#-\u000e:+5 H\u0017%=&@qZs~!'2\u0000!}Zy2\u000e4w''t\u0004wF",
         " k\u0011if\u0001uuP(\r\u0004|p\npa6/5R+\r\u0005~k\u001b,f\u000f-6\u0010\u0017o^\u007fp\fyb\\|qj",
         "*\u000flH}k>\u0013.\u001e\u001ea5\u0007q>\u007fy)=y8yx8\u0005stu}#\u0013g\u0015|h=\\\u001e\u0013}o1Q.\u0014!gka",
         "\u0013`9=_6\u001510|\u0004DOpw;k\u0002x \t8]\tHm$8\u0005~\u0010<8GF&R\u0000\u001d]S\u007fg\u001c\u0014CL>E'\u001dxU5o\u00180bq\u0016R?&QRtJd ?T\bNf\u0002ji8v\u0012gJW\u0003A0#M\u000e\u0016q\f\u0016Sl\u0005zm\u0015Bw\u0003\u001ab4zD!M3\u001ao4xNmk}\u0004=\u00117f\u0003\b \u001bl%3M\u007fAa[:N!Vm&d\b+\u0015\\",
         "qv>P\u0012rbip\u0015,n15:\u001cKwQA\u0005\u001fnSgD\u00063\u00166DC?\u0004rzDu?,sdwu\u001c/R7qS!$f[fy{<T`rW/\tPu_y%\u0014\u0011q[e}VQ1aAz2TFebz\"hpwe%\u0000BAYp\u001dWiZ &-\u0016AelT\u0012m\u0011o#dx]Vg\u007fx@TVna(=\n\u0010d\"\u0019~\n\u0011zfupUGb\u001d",
         "35\bB\n)f+I\u0003a,o.\u0013[\r\u001e?bK\u0001apx7\u000f\r\u001c.>=L<",
         "|Q\u001cIuK\u007fV\u0001\u0003MEiS\u001a\\!w;\u0010C\u0002MMoJ\u0002\u00052\u0019h\u0017\u0001;",
         "W)m\u000bs\u0016\u001c:mA\u0002\f@xqwm('jBIF%W,vG}\f34f_Y\u001b2\nGz\\\u0015Q\u0004$jaSP-AjB3\u00025\"kA\u00104\u000b[z^\u0006<mvIg7-4Y@D#R\tugZ\"5\u0018{eEU\u0007dmW\\,*5_K`%\u000e;$Dx\u0002'-|;>\r]db\u000b{R\u0007i\u001c\u0001`T\t6`\u0001k\u0016\rT",
         "\u0001~i^^@Joz\u0013/N\u001e}wEC|H<,\u001b\u0010+\u0014b}A\u001f\u001b\u0013>u\u001b/L\u0010kt\u0012\u001fKLc.\"\u0016Q\u0016}&_H\u0017\u001c>\u0017",
         "L\u0019\b\u0007\u0001\u0018\u0014F\u0015Sn\u0003]\b)-?\r#\u0019\u00131\b\u0007\u0011G\u001c\r\u000f\u001b?u,\b\"\u001c-JI\u0000\u0013\\=o,\u0011\"\u0000\tM\r\u0012'-\u001ea\fV\u000f\u001a\fvM\u0010W\u0019\u001avD2\u000b#:u7U5\u001aNY\u00142\u0004\u000b6\u007f\u00044>?+A3\u0006\r4\na\u00124\u0012=\u001fZ\u000eRQ ;E0m\r\u0002\u0012UMR\u000f\u0019\u000bKuT\u0014\u0003\r\u0015\b\nR\tN$",
         "C\u001a5\u001ai\u0004B\u0018d\u0004\u0015\u001eT\b4\u0019y,\u0000KkN-{\u0007\u0013i\u000fn\u0017\tL?\u0017\u0015",
         "j>CqCHy!\r4}T*}Mq$q:\u0015\u0006,\u001b\\w`D!$^Z+_\u0013:@j\u0013{\u000f\u0002rM\t\u007f\r\u0012lwae\r;qJ)_u,u>\u000b\u0002\u0015\fkg-p\u001e\u0014\u000bW(x\u0017LsZj\r(EPc-\u00012\u0007T<kq(:[Z \f*4m[h_7\u0010\rJ\u001eFL@U8,\u0005|\u0007]d0=u\u0007Tz`@+A^9Q\u00046\u0018M7,Zp\u0012\u000e\u0006mY}MO6(\u0006'@1?+X0LLamRs}",
         "JK>b\b4YTp'6(\n\b\"\"\u000e\blm$\u0007O\u001dk`\u001f0qrb^?!\u000e\u0012|[q0Uu\u001fj\u001bfx7OV\u001d`m=mz\u000b\u0015h\u0011\u001d]/6\u000f\u0017m{2\"V,Y{x\u0006Ytx`&0psO[<2\u0007\u0012\u007fX1=Q\u001cH_>\u0016fqv_.\u0013Qsz]&_\u000b)\u0018YxoL!DE@cR|\u0016Zp&\r&\u001b$~8\u000b<]Hpg]$&",
         "\u0012l\r\r@)\u0003m_=Nq\u0007&wS%i\u000e<Q^Gs\u001ch\u000b=H-BgU\u0002Y,\u0010W",
         "N\u000f\u0017vpr\u001e\rTiz\u0012\u0012\u001f\u0001q}C\u0015\u000ecXR|*mc\\Cb\u0018cpxs@Nmu{-y\frUl_q*Lu{o|\u0015ij[Tv*U\u0017vYBNx\u001cYANHPM)p\\\u001djfqi]=O\\LNO+vtv~\\\u0016aI^Lb1U|c\u007f\u007f7\\s]\u0013w\u0018OP\u007fw.J\n\u001d\u0012/vF\u0003S\"j)\u001c\u000e-p,|\u000bUC}.\u007f\n3",
         "|<\\t[6o#\u00121e*<\u007f~\t4$BnD\u0015\u0003.p0K)\u00042^\u0002{,)5L=\u001e$\u0018u\\\u0018{5))h:Z6,\u0004\u007f\u0016[r\u00043m\u0001\u001a4\\0{\u0001\u0013\u0016\u0000\n[\u0002`q>3/.C\u0016\u000f\"W\bS\u00105\u0016J6d\"\u0006\u001dk\u0016E\u0010\u0019\u0014~-YvZ\tZ2gIX+..\u001ay\u001f#r2\"$\u000e*hm]p\twkS\u001b3\u00003!.Eu\np\u0010jX,\u0019~m4\u001e&ZO))G5T2woMve",
         ">[( qG`E~!K\u001el[x%',:\u001e'zz{8]}>z\u0006f\u001bw}K",
         "\u00046z\u001b&f\u0004%}\u0003\\8\u0006:v\u001d0\nR~)A\\2R>-\u001d1c\u0013:kz",
         "x\"7K9?k=y\u000e\u0007#8a\u00156V-Fp/*a't. \u0016f;Z\u001c\u0010\u0013K<H#u\u001bz|X\u0006\u0010\nK l$1\tN\r{\b0Mf:i\u001fq\u000b>9\u007f\u001fx)b\u0003_\u001c\u000bN\\:+0()m+S\u00168/W\u001fN(\u000f\u001dd\u0014o\b./{\u001dz32I8\u0000^,\fv:\"*0qF}*v,IH`{e6%F?-}Mp\fb:%0.Jhy\u0014t3\u0013{wi*u\u00198F-7,\n6;sq&I\u0007",
         "afKH\u0002Ury\u0005\r<I!%i5mG_4S)ZMmj\\\u0015]QCXl\u0010pVQg\t\u0018A\u0016ABl\tpJu`M\nugbLLN]Pp[\r\b\u0005Sf[\u0004*YiFXwMgP2tT*VAJRD,luWls\u001e_~vLR,@wcwNJ\u0003jGhpu\u0001H3t\rEF@oh5ECHcf\f\u0018UNl\t\u000b\u0012\u0001]ve\u0005MWE\r0O\u0010@\u001dpn\t\u001a\u0003,ifR\u0004\u0007Gc5\u000f\u000f<WwdKK\u0001\u0014oc\\u\u0005Vhu\u0004\b[\u0010b65",
         "\u0005k/4~\u0017Nz<y\u000f\u0019\u001ah1/c+N-`u5|Jpo57L\rx3)\u000fE\rq-yr\u001bK{nH",
         "xF\r\u0012J1v\u0019[\n18+]P\u0004]\n\u007f\u0019\t^\n]xF\r\u0012J1v\u0019[\n1",
         "\u0002\u0006n6y\u0018\u0014\u000eaf\u001e\u0019^NRIO\u0017 _hUx\u001d\u0012\u0001gi\u007f\u0001<3WlR\u0006.\f2dcF>)WuR\u001a\n\u000bvvW7\u001d'w2\u007f\u0000\u000f06t'\u0003\u00190?V{993L1E\u0000M\u001foVt\u001159\u007fPN%(\u0007Hb}.\t'iPb'\u001c\u001cu6!:8\u0003K\tz\u0013\u0015\u00135bp@H\u0018\u000esp\u001d\u0016\u001eqrrL\bbl6p\u0000\u0014\fa4s\u0001r",
         "\u0018\u001c5O\u0014C@C(\u001b{X\t\rsI\u0004XTs\f\u007f\u0014EgP\u0012\u001b'fbBy\u0014:\u0002\u001fo\u0006t\u0017g\u001co.{9RwX\u0002\u001b\tbc\\\u0006Z6a]m%E6sFCy^BBYKw]\u0005bXnpK'\u007faP\u0018`\u0004pT\u001b7y\u0001MCs\"DCmtA\u0017T:\u0000hnu%FY\u001b\\p\u0015\u0001QG@H\u001c\u0001XY\u00105BGR\u001a!",
         "u.!\u001aR-f1o_l15m\u0003g=?K|9{\n5y\"6G\r)W\u0010\u0006B .E/cJ\u0011nU\n\u0006[ 2a('X%\u001fv\u0004&\u001c\r(d\u0013gZU+r\u0013nx\t\u0011R\u0010\u001d\u001f7(&<>x\u00069^\u001a.~<\rC$\u0019L\u000f\u0006b\u00048~\u0010\u000fw?$\u0018S\u0012S \u001a'\u0001+|}dW\u0012)wy_\u001e\u00161ep\"@P;&Af]\t((<8\u001b\u0003k\u0019x%B\u0010ed&cHST",
         "C42v:\u0018\u001e\"4yUD\u001e76\u007f9vJso)U\u0011\f/8wlL\u001a)7\u0018e^\u0017%9!8H\u0011*V",
         ":\u0002\u0018b^\u001eg\u0014\u001em1Bg\u0001\u001ck]p0AM1\r's\u0018\u0001}Z\u0017c\u0013\u0000g1\u0017u\u0019\u0012c\bJc\u001f\u001d\f",
         "\u00020,tsSQn,tB\fP/7h.>\u0004cn6xi^74~zV\\,-`B",
         "\nS\u000fH\u0002\u0011\u001bR]x\bC\u001b&S\u0002\u001cRgQ\u0003C_U\u0000\u0012Y\u0011\\.",
         "0\u001d9-<Jw\u0015e1\u0004\u001f`\u0005g7h-4A?o5z3\u001e:!\u007f\u0016=Al9\u0004FiH7.4\u00036\u0012:P9\u001e3\u0004?`~\u0016o\u0018\u0007",
         ".{.\u0002Z#$9.[4:'~3\u0006X\bp3j^4:%~.\fPcw;caU>toj\u0011P/*pS\u0007F%5}7\u0018H<2\u00027\u000eS.qi=]\u000e%Jd?QR&7=hX\t_",
         "\u0018N\nk\u000fsMPK*dvDU\u0011r\bD\u0016\u0012K(d*SL\r$\u0019t\u0015FN\u0015",
         "M\nxF\u001f\u0006^\u00156\u0003!\u001a\rIh>m\u0007\u001f[b\u000bP&}\tA%G\u000fo5|\u0018X;\u001a\u0014V\u0019`&x\fE\u001cE@d\u0006J\u0012\u001d2\u001e9;BN#y8<0}6g\u0000K\u0002@BB9=5j\u000e\u001f!I\u0016`9C\u00159CC2d\u001e|\u0010\u007f#h+:Bf\r\u0019]{Dh9m\u0002Z{\u001c\u001b\u001f\u0018>K[\u0013C\u0004\u0006\u0016\u001aB\u0011\u00009\u0007\u001b\u0010!",
         "cl79*kpsy|\u0014w#/\u0015DEy]>/Xrso` duoAR\u0010aXhSmuii(CH\u0010xXtwj1{]Y`F0?unrQqy-mdQx[qWDR\u000b<On0~([~\u007fHX8]DKUf\u000fow@tF.]hIa}2;+TEb\f\u0004)v1~q4n~mbIi\u007fww=6=x*t\u0003p~qn>~.8{-\u000f:3ah#rduk+\u0012",
         "\u001d\\,C\"2\u000eCb\u0006\u001c.]\u001f(\u000f{7=k\u0017\f^\u0013\u000bn\u0014 &v(i-\u0017B:(_-?C$\u001b_\u000e<bw\u001dy37V\u001b\nSi/d \u001e}=\u001a`53S7\u0007!17OoEaq\rkh!d\u0006\tHh1X0\u001bO7\u0013r\u00015Z\u000fDY\u001aL\f?\u0005q%\u0000~\u0000~!/ONjNf'\u0013RRBxzAMb\u0007' L3k\u0004y7@N5Bstq\n(\u001b`z\fTn\u0011#KJY6\u001dy.\u0003^=\u001e\u001c&J\u000eb\u001b#7K\\R",
         "08\u0015U~*m.\u0013Z\u0011vm;\u0011\\}D9\u007fK\u0006\u0011#\u007f#\u001fT(~i%\u0010;vpj$A\u000bq,b~q",
         "6\ri\u001a0rgLm\\Wz4HqF;H`\r)\u001eWr&Q-\u001a'a$Z)!",
         "}<@Yv3l=\u0012itb\u0010mC\u0015tm+yD\r\u007f\f}<@Yv3l=\u0012i",
         "h]\u0011}\u0002I/UMa:\u001c8EOgV.l\u0001\u0015>\u0002yi]\u001e0DI,\u0002D=:",
         ".2G[R^.9\u0005_0Ds6\u0017{Y^\u007f0z\u0005ZFw5\u001fL]MtPCDU^%-\u001d\u0002_\u001d\u0014",
         "\u0007,&<Gn\u00143hyyrGo8e>f\r/4Q+TV\u001e\nfB*)z)z\u001chR9hq'X[&5_DR\u0015y\u0006[;]9\u000f\u0018FAS:\u001d\u0013=\u0017-\u0015zhh y\u0006|ck+q\u0002{\u0015:6P\f;'M@E2;\u0005x\u0012Z&~\u0016l\bu\u000b'$p9l.\u0004f\u0001\u0018vU.aq\u001dg\u000b1X=\u001d&[=hxB|VC:>\u0017k\r-7<\u0014jk",
         "S\u0010!\r\u001br]Ow\u0015`{\u0000\u000b|\u001b\fISM\"C]\u001e\u0014\u0012a\r\u000b.\u0004\u0019`\u0017`",
         "h)M\u0007\u000f=m8\u0013\u00186(d4\u0013\rZ\u001a4vIZ6qmyC\u0014\u000642#Nj",
         "\u0015\u0018\u0007AD,\u0016E\u0007\u0005OA~e\u001c,n GN\u0007@e|\u0015_$\"{~ux\u0003\u0019D$\u0014\u001c$\u001aM0\u0014x$G_\bwP:-\u0002>uh)\u0014T<HcZ\u0017\u0003\u000fAo\u00032E\rVx\u000b c\u0019W~4Lu\u0005Ia[\u001fE3B\u001d'\u001ab\u0011jO],d\u0001Gk#\r\u0006\u0001\\A(=?*TP\u0016\u0004^#ANY}\u0003%\u001d\u0011\u001aMFzG\u001cd",
         "o6^o!\u00121(\bn\u001bK=6\u000ejwyjtT4%.i0\u000bq*S7v\u00012\u001b",
         "iNj\u001bP_.F6\u0007h\n9V4\u0001\u00048m\u0012lXYohNeV\u0016_-\u0011?[hS0\u001bd\u0018X\u0016oAifT\u000be\u001a*V\u0011T?\u0017T[\fQ)\u0012d\u001c\u0004\r5*",
         "m\u00037\u0006\u001cS*\u000bk\u001a$\u0006=\u001bi\u001cH4i_3E\u0018cl\u00038KZS)\\bF$",
         "!\nl\u0013-\u00070\u000b>#)D!K8_/BLS<B5\b&\u000b-N.8",
         "s.{27Vz4 9QT5\u007f-\u0010*\nD\u000e%\u001e\u0018CR,92atx,\u0018\u0000+zf\r845V(\u001e\u0006\t+t~muo\u0010TD4&\u0017jjA\u000e94n`}.$\"\u001eI$c\u0000j.xe(>\u0010\u001a~%\b</\u001fIw9!2\u001fs]\u0010\b\f3\u007f(/\u001c`2CH\ttP:Ih!=13\\vnDl5\u0000)-t)jZ$S}*4M(.#l>\u000e\u0019",
         "KlKWpq\u00133V\u0003\u001fjZ}o\u0005Mk\u0010\f\u0007pC3<\u0000fBTr.\u0000tfrT\u000e1o\f}e&0M@{`,:}R'l\b \tbVd\u0010hx\u0003uA6\u001fRPZI\u0007\u001eYMBd\u0014\u0018Mg]q$\u0018]]tW\u0014\u000bVXv~\u0016(wbFP\u0004/pF.N&\nq=#kGaH\rf4\u001dl6T$l\u001c=]BvsKQ",
         "!=gU\t\u0011`8a\u0003w\u001e:dg:MDe0\u001f\u0010\u0019\u00043|t\u0003\f\u001c#\u0001",
         "\u0001\u000bg$\\\u001eU\f:'b\u0004\u0001\u001cb;\u000e6]]<`b^\u0010P`f^\u0000\u000e\u0006a\\",
         "!s2\bA\u00062l|M\u007f\u001aa0\u001cE'\u0016\u0000R\ft@\u001b#x\u0016N=\u0012!e}K:9\u000b@<S=\u0011\b\u007f/t\u001aB(_*\f@@\tZ\u0000\n%N\u0002-\tl%9\u0010!<X&F\u000eA3Z3C\u0017`\u000ej3\u000e-D2uF\u0015\u0017Cu~<\u0004\u0006zrJ\u0016\u000f-\u007f'G\u00186\u000b~65B\u001bsat\u0005\u0005\u0013/}L\t\u001bN}b|LD\u0014p\u001cuO\u001a\u0003|a+\t\u0010@M",
         "R2@LIN\u0012u\u0001H$\u001eI2G\u0001`\u0012W6;\u001d\u001fN\u001c/\u0004\f\u001e\u001c,",
         "<ZEIg//E\u000b\fY3|\u0019g4\b=\u0002\b](?70VR\u00148+\u001edb\u0011\u0015,\f[\u0007\u0019$l\u001c~b\b\u00150(\\C\u000b\u0010\u001d?pBO8*-g\u0003\t`);g\n+<\u0013\u001bdyL\u0002*oHZ+3;\u0017nJ-\t\u000f\nP}\u001f:\u0004+p\\-%\r>K@Kf\u0010\u001aT~td2nH\u0003D#:2T;M#3,\u0004F\u0013e9o5\u0002\u000e<*aH\\H6iP\u000b\\I(-<\u0005\u0003\u001f0V",
         "S_.CR|]\u0000x[)u\u0000DsUEGT\u0000*\u000e\u0017\u0010Q\\\"\u0002W \u0014\u0003x\u000f)",
         "W\u0018\f/z \u0010\u0010P3Bu\u0007\u0000R5.GVB\u000for\u0010Z\u0003V<-)\u0007\u0015P3B",
         "0R}?,I#M3z\u0012Up\u0011ysuL\u0010eFpPh&`E\\(\r\u0005g|kLA\u0005Q|CM_6Q_@l\f0wbKX`']8Sj[3slfnN\u001e]f{/J\u001aA>9o\n e9]j}$F9MVK6Afo|z\u0018T^8Waa\u0002ny\u007f^-pQ\u0002/Tb@;2h\\>\\\u00032mT2R:o{R===e/A'Q3:yY\\\u0004ygn\u0001!Z?m-08Rds)[2\u00019x\u0012\t&X\u007f3oW`R<\u0002",
         "_M\u0013\u0002\u0007'\u0001SE\u0003=~\rMC\u0007QLZ\u000f\u0019X\u0001\u001b\rZF\u0018\u0003dY]\u001b\u001b=",
         "pYt\\!YcF:\u0019\u001fE0\u001aj\u0005XQzZf1Mc!kX\u0006$\u001d^\u000f{\u001az_%L:\u0011Ao,Sg?\"eb\fT;]jNzJ&'dMhA]q\u001ab\u000f:\bFNq\t1\u000bMFu\u000eGZPg{Nu-&rENW\u0018tmQ\u000bD\fnB|Rv\u0010_[Yq4a\"D\"K2QeL~W\n]{\u0011,H:\u0018$K!63\u001bz\\-Km]p\u001f\u001c",
         "\u0012T\u0015\u00046A\u001c\u000bC\u001cMSEWU\u00186-\u0015\tC\u000f|@\u0010O\u0014\u000f$-",
         "\n\u001caM\u0014\u0019\u0019\u001ejI/\f\n\u001fd\u0016C>VR8qB\u0016\u0002_?\u0001Q\u0014\t[\u0004HU\f\u001bRy\u0016\u0013\u0006Xc",
         "P\u00075$[\"\r\u00113+4~\r\u00041-XLY@ks4|\u0003\u00122z\u0004{_\u001ahJ\u0004d\u0004\u0016>sYr\u0002\u0019Q",
         "*?j%L\t{~nc+\u0001(zryG3|?+&+]?cn/V\u0003yi-\u001e",
         "\u0003`15:\u001d[q=.\n\u0017\bv\u0016%z\u000ba4*-vF\u001cjl'5w",
         "6jw\u001f-\u0003qb+\u0003\u0015Vfr)\u0005yd26s\\.37jxRk\u0003r5\"_\u0015",
         "\u0016H@\u007f'=N\u0017]+H&\u0007YA~22\u0017;]\u007f\u0016sKEOy\u0006\u001eM\u001b`_x;k+SVs9A\u0012\u0002Y\u0004|y>rQ98v.Cl5>H8\rt*\u0013T\u000eyj\u000esR\u001cL,u$@._Wu\u0002\u001b\u001e\\hx}r\u001bo$&!I,_yr\t{\bd):\tA\u0004\u0000\u0015u'\u0015\b\u0005%2/I\u0014=),r\u001b\u000b\rls(\u0016u\u0004o-?\u001a\bZ)'|+",
         "@7Wl;oD!\b5K2\faeI\u001a<rp_U-6@.Pi**n\u001c`l\u0007-|#\u0005d6ml\u0006`u\u00071X$Av\u0002\u001cO\b@2*+]\u001f\u0001tr(K\u001f\bV.\u0012k\u001c{1\u0010+\u001f0XV!:g\u0016HP\u001b\u000ez(\u007fb(\u0005[\b^P7\fN3B6t\u0011j,|\t&(Eq\u0002y5*Nu94/i]u\ts'5AMTv.k\u001b=Gt%o ",
         "\u0010\u0004P=\u000b\u0012S\u001cW*5J\u0006\u0002]$YxTO\u0005r5R\u0012FO\u007fKFZC\u0005C",
         "\u0006R9=q\u007f\u0015MwxOcF\u0011\fI\u0015d\u0004E+_.j\u0014y=]\nI\rx;i!kTR\r?~e\u0006P5_$\u007fSMyp%o\u0011\u0006*p\u0010d)o*^>BQf}x\u0003D\u0004S??\u001fD,\u0005\u0007K\u001e?.z(]\u000eAPq>R3fS[#b\u0012A\rV{F\u0006j\f^z\u0000rbT@\u007f05j\b\\G<+7ZCwytmW=*k*~TB~lw}j",
         " 0rQBn~.$Px7r0\"T\u0014\u0005%sr\u000eBRr''KF-& zHxke)>\u0002\u00055##}3",
         "&-l\u001a`\u0000,olC\u000e\u0019/(q\u001eb+xe)D\u000e\u0019-(l\u0014j@\u007fm!yo\u001d|9(\tj\f\"&\u0011\u001da\u001b3oz\u00172F8Tw\u0015>\u001a;).B7AB",
         "G9?+?bB(a4\u0006wK$a!jE\u001da=v?\u0012\u001f\"d:7oAdny\u0006",
         "8U_\u000b4,)T\r;:t3\u0012\u000bZ7hUWS\u0000ih2\u0014\tRj\u0013l\u0014\u0007G`n2R\r\u0004Q",
         "F=\u001ex|~Kh\u001cz@&\u001b})E\u0011(el\u0013Y&\"W2\u001ce!>y\u0000,`\f9k?Ih=y{\u001a,y\f%O8\rz\t\bX\u0014\f>!?J\u0003Mxy<\\\u0003DZ%\u0006|\u00007=\u001b?\b,\u0014Z*.p\n\u0004\\\u0010\u001am43n#\u0011L\u0014\u0012\\<\u0018Y/\u000e:\u007f\u0005}00\u0005$,P Nn.\u007f\r+uw\u007fyO=\u0018g.\u007f\\Q\u0017:.?Q?\u001a8->7",
         "3hO9z^7~\u0010`\n\u0003\u007f>}\u001c[\r\u0001/G\u0000l\u00073qH<k\u001b\u001dCx9F\u001c\u000f|\u001d1w\\\u001fYx F\u0000+{Y#C-<WXgk\u001a.@\u0019!3\u00198@\u0010\u0003o#\u0018CcdQ\u001alo@\u0003`\u000b\u0014IP\u0005Z?\twg7i4(WF\u0005v==lZc5 \u0019sd\\g\u00196.\u001a,t\u001b=*!1u\u0003o)Q\"w\bk\u0012\u0018&o\u001aboF`eYS",
         "\u001a\b6\u000elMIV6\u000e]\u0012H\u0017-\u00121 \u0015PwM]JAU0Mm\rI\t,ub\u000b\u0015\twI<\u0015C\bM",
         "V1X-:C\u0006uK$b|\u000epu8i\u0013\u000bfE_?\u0006\nw\u0018\"a@\u00004)",
         "7jW\u00075j$h\\\u0003\u000e\u007f7iR\\bMc-\u000b\u0007\u000e}9\u007fQ\u000b>zew\u000b;ce?)\tKpg4-2",
         "4o\u0016\f]Et(W\b0\u0003+q\u0002T]\u0004-q)QK\u0004J.\\\u000b\b\u0003-m\u0006Y\u000bx',P\u0000UG6-\u00020",
         "]\u000e`Z\u0003lN\u0011.\u001f=p\u001dMB'l~c\\x;[tQ\u0002w\u0007\\h\u007f0G\u0002qom\u000f\"\n@/}*G\u001bqsI\bf\u0018t^^$g\\\\iL3&\u001a\u0004jZ3/8XPz0\\_fi\u000e\u001c\u007f8Wxv:o>mLk\u0004X\f^GJ$y>AN_\u001feX\u0002S{\u0000[g\u0000q\u000f\u001c&WGyS\u0000\u001eWBq_\u000e'\nTwPa \u0000\u0000dJ\r._V|1Xd\u0002A$L\u0006\"\b\u0002\u0015U\u000ey\u0016\u0006~_]$\u001d=,K\u0004bV@r\r\u000e!g",
         "\u001e~-+{)@`{*ApL~}.-B\u001b<'sy\u0015Ocr(1n\u0011y#%A(E<`qqoM`|I.,Y9z$\u007fm]\u007f\u001d",
         "F\u0014?UT5\u0015J?Uej\u0014\u000b$I\tXILu\u0016epD\u00129T_w\u0007\u0016}.\bp\u001cK\u007f^\u001br\u0017OD\u0015\u000fk\u001a\u0012!\\\b`\u0019w)\u0015X?\u001cH8\u0014\n\u000f",
         "\n=:2\u0005\u001cYc:24CX\"!.Xq\u0005`{p4TJ =8_\u001f[3pI",
         "\u0005vSS#\u000b\u0016i\u001d\u0016\u001d\u0017E5q.L\u0019;$K2{\u0013\tzD\u000e|\u000f'Ht\u000bQ\b5w\u0011\u0003`H%Rt\u0012Q\u0014\u0011pU\u0011T9\u0006\\TU|\u000e\u0014K\u0015\u0013$\r\u0002K\u001c1x7\"HoVF\u000eVdL1w\u001f.B\\7M+3|k\u0005~ \u0012\\J7a)\u0007gVQ\"4#xhn \u0016Wd\u0015^g\u001e\u000bx-Wg\u0017\u0015(P\t!\u001dV\u0019I\u0001z\u0003RrCR'\bi W\u000baC\u0014~\u0011\u0001\"r",
         "yc~\u001fahhb,/e,Y=;SuW-\"&S5*sd,\u0010\u0004",
         "\u000f\\0 R\u0005ZBqa9\u0000SG+9U2\u0005\u0002wb9\\D^7oD\u0002\u0002Tt^",
         "\u0004X\u000b\r\u000b&\u0001IU\u001223\bEU\u0007^\u0001X\t\u000fQ2;\u001a\\\t[B(\u0018W\r`",
         "(\u000f\n\u0013\u0017m;\u0010DV)qhL(nx\u007f\u0016]\u0012rOu$\u0003\u001dNHi\n1-Ken\u0018\u000eHCT.\b+-Rer<\t\fQ`_+%\r\u0015Hh92LS\u0010k/2EqLQ\u000f16\u0016rh{\u001d\u0015qCy\u0003;\u0005wyM\u001e\u00052EJF?%\u0013wUO*\u001e\u000f\u0011\u0016R\u000e\u00011.Huz\rM^Md$\u0012t\u0017Sq8Q\tI\u0015{{`\u0016\u0011Gh\"\u000e\u001b\u0013DiD",
         "'\u0007\u001fAh\u000f4\u0018Q\u0004V\u0013gD=<\u0007\u001d\u0019U\u0007 0\u0017+\u000b\b\u001c7\u000b\u000598\u0019\u001a\f\u0017\u0006]\u0011+L\u0007#8\u0000\u001a\u00103\u0001\u0019\u0003\u001f=$-\u0018G7\n6:Y\u0001o\t :P#33\u00009#D\r\nt\u0015\u0000#<\u001b\f3\u0010%\u0006/\u0011\r'\u00175$0-\u0006%*-%\u0016\u001aCi0\u0001\t$|k\u0012u\u0015YL,\u001a)\ta@2G{\u0016Q\u0005m\u001dvhX\u00063\nz\u0015\u0006@9IKQ\u001b\u0019*G6\u000f]\u0013ivp\u0002\u0005\u001f3\u00139\u0005\u000e\u001cVK/V\u001cDf\f'\n\u0000|"
      };
      g = var22;
      String[] var23 = new String[170];
      var23[2] = "java/lang/Boolean";
      var23[6] = "java/lang/Integer";
      var23[14] = "java/lang/Float";
      var23[18] = "java/lang/Long";
      var23[27] = "java/lang/Void";
      var23[35] = "java/lang/Double";
      h = var23;
   }
}
