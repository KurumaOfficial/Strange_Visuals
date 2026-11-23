package me.mioclient;

import com.google.common.collect.AbstractIterator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Predicate;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.AirBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.world.ClientChunkManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import net.minecraft.entity.boss.dragon.EnderDragonPart;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffectUtil;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.vehicle.VehicleEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.state.State;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Property;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.chunk.ChunkManager;
import net.minecraft.world.chunk.WorldChunk;

public final class MioType1312 implements MioContract1416 {
   private static AutoCrystalModule m$$ZjKXIAzzSO2YFsEbHep8hngfRqEXE4ReL77YfWlqJyLUb1IT98GcgOb7cU76m2LspQs4dJm5wkSwDV1jVSYAgosR8oPWHj79d;
   private static boolean m$$5ScADOzAQcLEN4WjS2NbbXVoGd2Kckrm4dcRXiqUB5eahqMdlYbnoBgYfSdk85TeKZjrs6la4PH9B5nTrdbckrRYAfYyT3IJL;
   public static final List m$$3nZ8Hd4ET2MT2Cto2wyXLj1M830dvZYpP3PfFpucuEkTOzUtrpnBB9paqRBu3ivufcCk2I4inee1dv9v4Z7DNH9soNl2GZ7n3;
   public static final List m$$YYbuJ2DlpwFCxX10bW6nFUbRSG8KdtwiCijMKjmAoqalAjoSEBN4t4jODowchlWaTWyX9yIpYXOXLeJ4xspwGKEb12Yyze089;
   public static final List m$$Shk3UEz87iLbt3pV5yIwY5iIH5VfhV6GfsSJRSpWalxwxvOECsUxVznCH68u4TJWYRMJr0biVZmwy9DXUF8SYxMZskd3Pl5df;
   private static int protectionSeed = -1901942139;
   private static final String[] c;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;
   private static final long[] g;
   private static final Long[] h;
   private static final Object[] i;
   private static final String[] j;

   private MioType1312() {
   }

   public static List m$$HGkk6kG5ondwUBP6U6mzlW8HZB3qgkSVr2hfAEZzBfebsXqkYBrZ3P9jE1hFfO0sKdzAq81uoHDgD2t3jFyjcbLtbsJfYyiio(int var0) {
      ArrayList var1 = new ArrayList();
      GameOptions var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.options;
      SimpleOption var7 = var6.getViewDistance();
      Integer var8 = (Integer)var7.getValue();
      int var2 = var8;

      for (int var3 = -var2; var3 <= var2; var3++) {
         for (int var4 = -var2; var4 <= var2; var4++) {
            ClientWorld var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            ClientChunkManager var10000 = var9.getChunkManager();
            ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            int var10001 = (int)((Entity)var10).getX() / ((-1617936082 ^ protectionSeed & var0) - (protectionSeed ^ var0) ^ (protectionSeed | var0)) + var3;
            ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            int var10002 = (int)((Entity)var11).getZ();
            int var12 = (1130724517 ^ var0 << 3) + 9347754 ^ var0;
            int var15 = var10002 / (Integer.reverse(var12) - protectionSeed) + var4;
            int var14 = var10001;
            ClientChunkManager var13 = var10000;
            WorldChunk var5 = ((ChunkManager)var13).getWorldChunk(var14, var15);
            if (var5 != null) {
               WorldChunk var17 = var5;
               ArrayList var16 = var1;
               var16.add(var17);
            }
         }
      }

      return var1;
   }

   public static List m$$w1HEnoVgfYTB1ixiZcKPnW9Gh2GiIH8aPHK8lVGcIwllzmVIOmr8q2c9RxlZfSxacN3h79QbPhGQaVzvIXxIbPKJlzCBvH2xg(int var0) {
      short var10000 = 31809;
      ArrayList var1 = new ArrayList();
      int var5 = (136916047 + (~var0 & protectionSeed) ^ var0 >>> 3) - 982166036;
      List var6 = m$$HGkk6kG5ondwUBP6U6mzlW8HZB3qgkSVr2hfAEZzBfebsXqkYBrZ3P9jE1hFfO0sKdzAq81uoHDgD2t3jFyjcbLtbsJfYyiio(var5);
      Iterator var2 = var6.iterator();

      while (true) {
         Iterator var7 = var2;
         if (!var7.hasNext()) {
            break;
         }

         Iterator var8 = var2;
         WorldChunk var3 = (WorldChunk)var8.next();
         WorldChunk var9 = var3;
         Map var10 = var9.getBlockEntities();
         if (!var10.isEmpty()) {
            try {
               WorldChunk var11 = var3;
               Map var12 = var11.getBlockEntities();
               ArrayList var14 = new ArrayList(var12.values());
               ArrayList var13 = var1;
               var13.addAll(var14);
            } catch (Throwable var17) {
               AutoCrystalModule var18 = (AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class);
               int var16 = 13273592 - (1901942138 | var0) ^ var0 >>> 1;
               AutoCrystalModule var15 = var18;
               var15.m$$M24rVtAQ7Z3CqfpnRS0PWKVE2VOTE1RMmveuDPoBtZGaxIX25X3NBccfbT7TjF2R6qN9NFRutVRRufDIu2n8Mxi5vyL4xVZvO(var16);
               break;
            }
         }
      }

      return var1;
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Chunk var0, BlockPos var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6
   ) {
      BlockPos var15 = var1;
      Chunk var14 = var0;
      BlockState var7 = ((BlockView)var14).getBlockState(var15);
      Block var17 = Blocks.CHEST;
      BlockState var16 = var7;
      if (((AbstractBlockState)var16).isOf(var17)) {
         BlockPos var18 = var1;
         BlockPos var20 = var18.down();
         Chunk var19 = var0;
         BlockState var8 = ((BlockView)var19).getBlockState(var20);
         EnumProperty var22 = ChestBlock.CHEST_TYPE;
         BlockState var21 = var7;
         boolean var9 = ((State)var21).get((Property)var22) == ChestType.SINGLE;
         int var23 = 839718121;
         if (m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(var23) == MioEnum1200.THE_NETHER) {
            if (var2 && var9) {
               Block var25 = Blocks.NETHER_BRICKS;
               BlockState var24 = var8;
               if (((AbstractBlockState)var24).isOf(var25)) {
                  return true;
               }
            }

            if (var3) {
               List var57 = m$$3nZ8Hd4ET2MT2Cto2wyXLj1M830dvZYpP3PfFpucuEkTOzUtrpnBB9paqRBu3ivufcCk2I4inee1dv9v4Z7DNH9soNl2GZ7n3;
               BlockState var26 = var8;
               Block var28 = ((AbstractBlockState)var26).getBlock();
               List var27 = var57;
               if (var27.contains(var28)) {
                  return true;
               }
            }

            return false;
         }

         int var29 = 839718121;
         if (m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(var29) == MioEnum1200.OVERWORLD) {
            if (!var9) {
               return false;
            }

            if (var6) {
               BlockPos var30 = var1;
               if (((Vec3i)var30).getY() <= 34) {
                  List var10000 = m$$Shk3UEz87iLbt3pV5yIwY5iIH5VfhV6GfsSJRSpWalxwxvOECsUxVznCH68u4TJWYRMJr0biVZmwy9DXUF8SYxMZskd3Pl5df;
                  BlockState var31 = var8;
                  Block var33 = ((AbstractBlockState)var31).getBlock();
                  List var32 = var10000;
                  if (var32.contains(var33)) {
                     byte var35 = 3;
                     BlockPos var34 = var1;
                     BlockPos var37 = var34.up(var35);
                     Chunk var36 = var0;
                     BlockState var54 = ((BlockView)var36).getBlockState(var37);
                     Block var39 = Blocks.POLISHED_TUFF;
                     BlockState var38 = var54;
                     boolean var10 = ((AbstractBlockState)var38).isOf(var39);
                     boolean var11 = true;

                     for (int var12 = 1; var12 <= 2; var12++) {
                        int var41 = var12;
                        BlockPos var40 = var1;
                        BlockPos var13 = var40.up(var41);
                        BlockPos var43 = var13;
                        Chunk var42 = var0;
                        BlockState var44 = ((BlockView)var42).getBlockState(var43);
                        if (!(((AbstractBlockState)var44).getBlock() instanceof AirBlock)) {
                           var11 = false;
                        }
                     }

                     if (var11 && var10) {
                        return true;
                     }
                  }
               }
            }

            if (var4) {
               BlockPos var45 = var1;
               if (((Vec3i)var45).getY() <= -32) {
                  BlockPos var46 = var1;
                  if (((Vec3i)var46).getY() >= -51) {
                     List var55 = m$$YYbuJ2DlpwFCxX10bW6nFUbRSG8KdtwiCijMKjmAoqalAjoSEBN4t4jODowchlWaTWyX9yIpYXOXLeJ4xspwGKEb12Yyze089;
                     BlockState var47 = var8;
                     Block var49 = ((AbstractBlockState)var47).getBlock();
                     List var48 = var55;
                     if (var48.contains(var49)) {
                        return true;
                     }
                  }
               }
            }

            if (var5) {
               Block var51 = Blocks.MOSSY_COBBLESTONE;
               BlockState var50 = var8;
               if (((AbstractBlockState)var50).isOf(var51)) {
                  return true;
               }

               Block var53 = Blocks.COBBLESTONE;
               BlockState var52 = var8;
               if (((AbstractBlockState)var52).isOf(var53)) {
                  return true;
               }
            }

            return false;
         }
      }

      return false;
   }

   public static List m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Vec3d var0, float var1, boolean var2) {
      float var4 = var1;
      Vec3d var3 = var0;
      Stream var10000 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
      Predicate<BlockPos> lambdaLocal6 = var1x -> {
         if (var2) {
            BlockPos var2x = var1x;
            if (m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var2x)) {
               return false;
            }
         }

         return true;
      };
      Stream var5 = var10000;
      Stream var7 = var5.filter(lambdaLocal6);
      return var7.toList();
   }

   public static Stream m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Vec3d var0, float var1) {
      MioType1312.MioType1314 var10000 = new MioType1312.MioType1314(var0, var1);
      byte var3 = 0;
      MioType1312.MioType1314 var2 = var10000;
      Spliterator var6 = Spliterators.spliteratorUnknownSize(var2, var3);
      boolean var5 = false;
      Spliterator var4 = var6;
      return StreamSupport.stream(var4, var5);
   }

   public static Vec3d m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BlockPos var0, MioEnum0791 var1) {
      BlockPos var5 = var0;
      MioEnum0791 var4 = var1;
      List var6 = var4.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var5);
      Iterator var2 = var6.iterator();

      Vec3d var3;
      Vec3d var9;
      int var10;
      do {
         Iterator var7 = var2;
         if (!var7.hasNext()) {
            return null;
         }

         Iterator var8 = var2;
         var3 = (Vec3d)var8.next();
         var10 = 100281933;
         var9 = var3;
      } while (!m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var9, var10));

      return var3;
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Vec3i var0) {
      Vec3i var1 = var0;
      Vec3d var10000 = Vec3d.ofCenter(var1);
      int var3 = 100281933;
      Vec3d var2 = var10000;
      return m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var2, var3);
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Iterable var0) {
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10000 = ((Entity)var1).getEyePos();
      Iterable var3 = var0;
      Vec3d var2 = var10000;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, var3);
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Vec3d var0, Iterable var1) {
      Iterable var4 = var1;
      Iterator var2 = var4.iterator();

      Vec3d var7;
      Vec3d var8;
      do {
         Iterator var5 = var2;
         if (!var5.hasNext()) {
            return false;
         }

         Iterator var6 = var2;
         Vec3d var3 = (Vec3d)var6.next();
         var8 = var3;
         var7 = var0;
      } while (!m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7, var8));

      return true;
   }

   public static boolean m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Vec3d var0, int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var10000 = ((Entity)var2).getEyePos();
      Vec3d var4 = var0;
      Vec3d var3 = var10000;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Vec3d var0, Vec3d var1) {
      Vec3d var2 = var1;
      BlockPos var10002 = BlockPos.ofFloored((Position)var2);
      Object var6 = null;
      BlockPos var5 = var10002;
      Vec3d var4 = var1;
      Vec3d var3 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4, var5, (Direction)var6);
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Vec3d var0, Vec3d var1, BlockPos var2, Direction var3
   ) {
      Vec3d var8 = var0;
      Vec3d var7 = var1;
      double var10000 = var7.distanceTo(var8);
      long var9 = 4638707616191610880L;
      if (var10000 > 128.0) {
         return false;
      }

      MioType0462.MioType0463 var11 = new MioType0462.MioType0463(var0, var1);
      MioType0462 var4 = var11.m$$HzPHittAqkGHyhWkhhll3f3CB4RPH0DI2liihHGRAh9gk14mUdhpaf5UzZ1FpwmGlNF0xnbIJivNM6epg7xRqRrij8SJWEayR();
      MioType0462 var12 = var4;
      BlockHitResult var5 = MioType0744.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12);
      BlockHitResult var13 = var5;
      if (((HitResult)var13).getType() != Type.MISS) {
         BlockHitResult var14 = var5;
         if (!((HitResult)var14).getPos().equals(var1)) {
            if (var5 instanceof BlockHitResult var6) {
               BlockHitResult var15 = var6;
               if (var15.getBlockPos().equals(var2)) {
                  BlockHitResult var16 = var6;
                  if (var16.getSide() == var3 || var3 == null) {
                     return true;
                  }
               }
            }

            return false;
         }
      }

      return true;
   }

   public static boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Vec3d var0, Vec3d var1) {
      RaycastContext var2 = new RaycastContext(
         var0,
         var1,
         ShapeType.COLLIDER,
         FluidHandling.NONE,
         m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
      );
      RaycastContext var5 = var2;
      ClientWorld var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockHitResult var3 = ((BlockView)var4).raycast(var5);
      BlockHitResult var6 = var3;
      if (var6.getType() != Type.MISS) {
         BlockHitResult var7 = var3;
         if (var7.getType() != Type.ENTITY) {
            return false;
         }
      }

      return true;
   }

   public static boolean m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(BlockPos var0) {
      if (var0 == null) {
         return false;
      }

      BlockPos var3 = var0;
      ClientWorld var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var1 = ((World)var2).getBlockState(var3);
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((PlayerEntity)var4).isCreative()) {
         BlockPos var7 = var0;
         ClientWorld var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var5 = var1;
         if (((AbstractBlockState)var5).getHardness((BlockView)var6, var7) < 0.0F) {
            return false;
         }
      }

      BlockState var8 = var1;
      if (((AbstractBlockState)var8).isAir()) {
         return false;
      }

      Block var10 = Blocks.WATER;
      BlockState var9 = var1;
      if (!((AbstractBlockState)var9).isOf(var10)) {
         Block var12 = Blocks.LAVA;
         BlockState var11 = var1;
         if (!((AbstractBlockState)var11).isOf(var12)) {
            BlockPos var15 = var0;
            ClientWorld var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            BlockState var13 = var1;
            return ((AbstractBlockState)var13).getOutlineShape((BlockView)var14, var15) != VoxelShapes.empty();
         }
      }

      return false;
   }

   public static double m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      ItemStack var0, BlockState var1, boolean var2
   ) {
      Object var6 = null;
      Object var5 = null;
      BlockState var4 = var1;
      float var3 = ((AbstractBlockState)var4).getHardness((BlockView)var5, (BlockPos)var6);
      if (var3 == MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD) {
         return 0.0;
      }

      boolean var9 = var2;
      BlockState var8 = var1;
      ItemStack var7 = var0;
      double var10000 = m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var7, var8, var9) / var3;
      BlockState var10 = var1;
      if (((AbstractBlockState)var10).isToolRequired()) {
         BlockState var12 = var1;
         ItemStack var11 = var0;
         if (!var11.isSuitableFor(var12)) {
            return var10000 / 100;
         }
      }

      return var10000 / 30;
   }

   public static float m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(BlockPos var0, int var1) {
      BlockPos var3 = var0;
      ClientWorld var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var10000 = ((World)var2).getBlockState(var3);
      BlockPos var6 = var0;
      ClientWorld var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var4 = var10000;
      return ((AbstractBlockState)var4).getHardness((BlockView)var5, var6);
   }

   private static double m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      ItemStack var0, BlockState var1, boolean var2
   ) {
      BlockState var7 = var1;
      ItemStack var6 = var0;
      double var3 = var6.getMiningSpeedMultiplier(var7);
      long var8 = 4607182418800017408L;
      if (var3 > 1.0) {
         ItemStack var11 = var0;
         RegistryKey var10 = Enchantments.EFFICIENCY;
         int var5 = MioType1060.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10, var11);
         if (var5 > 0) {
            ItemStack var12 = var0;
            if (!var12.isEmpty()) {
               var3 += var5 * var5 + 1;
            }
         }
      }

      ClientPlayerEntity var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (StatusEffectUtil.hasHaste((LivingEntity)var13)) {
         int var14 = 1065353216;
         ClientPlayerEntity var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         float var10002 = StatusEffectUtil.getHasteAmplifier((LivingEntity)var15) + 1;
         int var16 = 1045220557;
         var3 *= 1.0F + var10002 * 0.2F;
      }

      RegistryEntry var18 = StatusEffects.MINING_FATIGUE;
      ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (((LivingEntity)var17).hasStatusEffect(var18)) {
         RegistryEntry var20 = StatusEffects.MINING_FATIGUE;
         ClientPlayerEntity var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         StatusEffectInstance var21 = ((LivingEntity)var19).getStatusEffect(var20);

         float var34 = switch (var21.getAmplifier()) {
            case 0 -> {
               int var22 = 1050253722;
               yield 0.3F;
            }
            case 1 -> {
               int var23 = 1035489772;
               yield 0.09F;
            }
            case 2 -> {
               int var24 = 993063548;
               yield 0.0027F;
            }
            default -> {
               int var25 = 978605614;
               yield 8.1E-4F;
            }
         };
         var3 *= var34;
      }

      TagKey var27 = FluidTags.WATER;
      ClientPlayerEntity var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (((Entity)var26).isSubmergedIn(var27)) {
         EquipmentSlot var29 = EquipmentSlot.HEAD;
         RegistryKey var28 = Enchantments.AQUA_AFFINITY;
         if (!MioType1060.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var28, var29)) {
            long var30 = 4617315517961601024L;
            var3 /= 5.0;
         }
      }

      if (!var2) {
         long var32 = 4617315517961601024L;
         var3 /= 5.0;
      }

      return var3;
   }

   public static me.mioclient.MioEnum1200 m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(int n) {
        if (MioType1312.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world == null) {
            return me.mioclient.MioEnum1200.OVERWORLD;
        }
        net.minecraft.client.world.ClientWorld clientWorld = MioType1312.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
        net.minecraft.registry.RegistryKey<net.minecraft.world.World> registryKey = ((net.minecraft.world.World)clientWorld).getRegistryKey();
        net.minecraft.util.Identifier identifier = registryKey.getValue();
        String string = identifier.getPath();
        int n2 = -1;
        String string2 = string;
        switch (string2.hashCode()) {
            case 1272296422: {
                if (!string.equals(MioType1312.recoveredText$0())) break;
                n2 = 0;
                break;
            }
            case -1350117363: {
                if (!string.equals(MioType1312.recoveredText$1())) break;
                n2 = 1;
            }
        }
        return switch (n2) {
            case 0 -> me.mioclient.MioEnum1200.THE_NETHER;
            case 1 -> me.mioclient.MioEnum1200.THE_END;
            default -> me.mioclient.MioEnum1200.OVERWORLD;
        };
    }

   public static boolean m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(Entity var0) {
      if (var0 == m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
         return false;
      }

      if (var0 instanceof PlayerEntity var1) {
         PlayerEntity var3 = var1;
         MioType0973 var2 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
         if (var2.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var3)) {
            return false;
         }
      }

      Entity var4 = var0;
      return var4.isAlive();
   }

   public static double m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Entity var0, boolean var1) {
      int var4 = 693089268;
      boolean var3 = var1;
      Entity var2 = var0;
      MioType1312.MioType1313 var5 = m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var2, var3, var4);
      return var5.a();
   }

   public static MioType1312.MioType1313 m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
      Entity var0, boolean var1, int var2
   ) {
      float[] var10000;
      if (var1) {
         int var22 = (-706377114 ^ var2 >>> 4) - -982166040 ^ protectionSeed & var2;
         var10000 = MioType0342.m$$5FS3sZeuZj06XUyLAkQl4IDXl3QmIgpNrTBwsa7ryjgUuGMY0v2edK8MKZeD0JJwB1vLuSAWmLPZglJ2HC09LWFAkAzQVB2S2(var22);
      } else {
         var10000 = new float[1];
         ClientPlayerEntity var23 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         var10000[0] = ((Entity)var23).getStandingEyeHeight();
      }

      float[] var3 = var10000;
      float var58;
      if (var1) {
         RegistryEntry var25 = EntityAttributes.SCALE;
         ClientPlayerEntity var24 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         var58 = (float)((LivingEntity)var24).getAttributeValue(var25);
      } else {
         int var26 = -1197924990;
         int var59 = (Integer.reverseBytes(var26) ^ var2 - 37) + 43 << 16;
         int var27 = -1197924990;
         int var28 = (var59 | (Integer.reverseBytes(var27) ^ var2 - 37) + 43 >>> 16) ^ -1901942098;
         int var29 = Integer.reverse(var28) - 37;
         var58 = Float.intBitsToFloat(var29);
      }

      float var4 = var58;
      short var60 = 15445;
      int var31 = (-2109365616 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2);
      ClientPlayerEntity var30 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Box var32 = MioType0725.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr((LivingEntity)var30, var31);
      Vec3d var5 = var32.getHorizontalCenter();
      long var10001 = 3024991249674612225L;
      Entity var33 = var0;
      Box var6 = var33.getBoundingBox();
      long var34 = 9218868437227405311L;
      double var7 = Double.MAX_VALUE;
      Vec3d var9 = null;

      for (float var13 : var3) {
         double var10002 = var13 * var4;
         double var41 = 0.0;
         double var39 = var10002;
         double var37 = 0.0;
         Vec3d var36 = var5;
         Vec3d var14 = var36.add(var37, var39, var41);
         if (var0 instanceof EnderDragonEntity var15) {
            EnderDragonEntity var43 = var15;

            for (EnderDragonPart var19 : var43.getBodyParts()) {
               EnderDragonPart var44 = var19;
               Box var46 = ((Entity)var44).getBoundingBox();
               Vec3d var45 = var14;
               double var20 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var45, var46);
               if (var20 < var7) {
                  double var49 = var20;
                  double var47 = var7;
                  var7 = Math.min(var47, var49);
                  var9 = var14;
               }
            }
         } else {
            Box var52 = var6;
            Vec3d var51 = var14;
            double var16 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var51, var52);
            if (var16 < var7) {
               double var55 = var16;
               double var53 = var7;
               var7 = Math.min(var53, var55);
               var9 = var14;
            }
         }
      }

      return new MioType1312.MioType1313(var7, var9);
   }

   public static double m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Vec3d var0, Box var1) {
      Box var3 = var1;
      Vec3d var2 = var0;
      Vec3d var5 = MioType0725.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2, var3);
      Vec3d var4 = var0;
      return var4.distanceTo(var5);
   }

   public static boolean m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(BlockPos var0, int var1) {
      BlockPos var3 = var0;
      ClientWorld var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var4 = ((World)var2).getBlockState(var3);
      if (((AbstractBlockState)var4).getBlock() != Blocks.BEDROCK) {
         BlockPos var6 = var0;
         ClientWorld var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var7 = ((World)var5).getBlockState(var6);
         if (((AbstractBlockState)var7).getBlock() != Blocks.OBSIDIAN) {
            return false;
         }
      }

      return true;
   }

   public static boolean m$$8SFx6eTlsEukZTDsiKLSylWQyXq8Fr6cZKEMr6hL17zh8cMvK2Mj3Sfr0cx8zcEiD2jR8DZ9ov8gryqaPkqWD8LpW9Awm3Y4e(BlockPos var0, int var1) {
      BlockPos var4 = var0;
      ClientWorld var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var2 = ((World)var3).getBlockState(var4);
      BlockState var5 = var2;
      if (!((AbstractBlockState)var5).isAir()) {
         BlockState var8 = var2;
         BlockPos var7 = var0;
         MioContract1705 var6 = MioContract1705.m$$sUygfxU6heD0hWtTqy4RcvAegrQUK8jrSydYpb8ZMxhfYYV4Ng9VHnSc6awhojk8nAd9DZS56NK47pe7rsbUoSwa1BAqt4Hgl;
         if (var6.test(var7, var8) != MioEnum0359.IGNORE) {
            return false;
         }
      }

      return true;
   }

   public static boolean m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(BlockPos var0) {
      BlockPos var2 = var0;
      ClientWorld var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var3 = ((World)var1).getBlockState(var2);
      return ((AbstractBlockState)var3).isAir();
   }

   public static boolean m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(BlockPos var0, int var1) {
      BlockPos var3 = var0;
      ClientWorld var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      FluidState var4 = ((World)var2).getFluidState(var3);
      return !var4.isEmpty();
   }

   public static boolean m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(BlockPos var0) {
      int var3 = -2043793822;
      BlockPos var2 = var0;
      MioType0406 var1 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
      return var1.m$$pXk6HK8TPbqhXVrYPRmhSDzdf72CNa4ToXwhbDsSPIGpwZhUMHrPMaaOowwAhFyr3LSEQGy3GGITcemrs8J6OS4NeXmZ9cRgQ(var2, var3);
   }

   public static boolean m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(BlockPos var0, int var1) {
      BlockPos var3 = var0;
      ClientWorld var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var4 = ((World)var2).getBlockState(var3);
      return ((AbstractBlockState)var4).isReplaceable();
   }

   public static Block m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(BlockPos var0, int var1) {
      BlockPos var3 = var0;
      ClientWorld var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var4 = ((World)var2).getBlockState(var3);
      return ((AbstractBlockState)var4).getBlock();
   }

   public static boolean m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(BlockPos var0, int var1) {
      BlockPos var3 = var0;
      ClientWorld var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var10000 = ((World)var2).getBlockState(var3);
      BlockPos var6 = var0;
      ClientWorld var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var4 = var10000;
      VoxelShape var7 = ((AbstractBlockState)var4).getCollisionShape((BlockView)var5, var6);
      return !var7.isEmpty();
   }

   public static float m$$Q0ZlnU9ET4BYXwCuPYJSeSphQ9jbXisulgRcCg0kvy7WAcn1F6bFHFleMNyGgxUcjAsRJvZAchcPjRhmayhqIWQWzvNs9IXSO(int var0) {
      ClientWorld var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      int var10000 = ((WorldView)var1).getBottomY();
      ClientWorld var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      return var10000 + ((WorldView)var2).getHeight();
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(HitResult var0) {
      if (var0 == null) {
         return false;
      }

      if (var0 instanceof BlockHitResult var1) {
         BlockHitResult var4 = var1;
         BlockPos var2 = var4.getBlockPos();
         BlockPos var6 = var2;
         ClientWorld var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockState var3 = ((World)var5).getBlockState(var6);
         BlockState var7 = var3;
         if (((AbstractBlockState)var7).hasBlockEntity()) {
            return true;
         }

         BlockState var8 = var3;
         Block var9 = ((AbstractBlockState)var8).getBlock();
         if (MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9)) {
            return true;
         }
      }

      if (!(var0 instanceof EntityHitResult var11)) {
         return false;
      } else {
         EntityHitResult var10 = var11;
         Entity var12 = var10.getEntity();
         return var12 instanceof VehicleEntity || var12 instanceof VillagerEntity;
      }
   }

   public static void m$$DY5po8t7kDHWz3ed5WkzfZIIWIE46e70p5qgOYmigVAM5uikpHGjIcVN0n4lSyIWJ8PmZMvhSV1sGymIawnslE56MRK2OaZWO() {
      m$$5ScADOzAQcLEN4WjS2NbbXVoGd2Kckrm4dcRXiqUB5eahqMdlYbnoBgYfSdk85TeKZjrs6la4PH9B5nTrdbckrRYAfYyT3IJL = true;
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world != null) {
         WorldRenderer var0 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.worldRenderer;
         var0.reload();
      }

      m$$5ScADOzAQcLEN4WjS2NbbXVoGd2Kckrm4dcRXiqUB5eahqMdlYbnoBgYfSdk85TeKZjrs6la4PH9B5nTrdbckrRYAfYyT3IJL = false;
   }

   public static boolean m$$IY9JKra6rG3tSaS9bXmScBfZgU8QVwLHC6tKRCwWLpf1QQO5NMT6OJTxePy9FNu2Ql6U5B3JqAxsCFjfVfrInaDJmX5LPStMx(int var0) {
      return m$$5ScADOzAQcLEN4WjS2NbbXVoGd2Kckrm4dcRXiqUB5eahqMdlYbnoBgYfSdk85TeKZjrs6la4PH9B5nTrdbckrRYAfYyT3IJL;
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static void a() {
      i[0] = "CRZi+f]Z@&LgLAM|ja";
      i[1] = "`\u0015S2 |k\u001aB}Ar`\u0011F'";
      i[2] = "2ZY0SU9UH\u007f4M=IN3\u0011\\";
      i[3] = boolean.class;
      j[3] = "java/lang/Boolean";
      i[4] = "\u00039K.S\u0018\r0\f&T\u0003@1AgQ\u001c)oT6p\u0018\\3W0s\u001b\n\u0015\u000b/T\u0011#3(\u0016r#V0.\u000b\u00021\u0019=4\bV4V,-uq\u001b\u0014\u0015/\u0000x\u001c#\u001a\u0016zn\u0006\u001b/+%|\u001e\bj\f)m-X*\b5M\u0019\u00165$.K\u00194-\u000b\u000bi9\fh\u0014:I <4\u0004\u0010}";
      i[5] = "d:lWr7d:{\u000b~8~q{\u0015~-y\u0000*M,";
      i[6] = "L8X/dkL8OshdVsOmhqQ\u0002\u001e2::";
      i[7] = int.class;
      j[7] = "java/lang/Integer";
      i[8] = "\u0007\\g!O&\u0007\\p}C)\u001d\u0017pcC<\u001af!9\u001a\u007f";
      i[9] = "\f~\u0013\u000b\u0013\u0018\f~\u0004W\u001f\u0017\u00165\u0004I\u001f\u0002\u0011DU\u0017JI";
      i[10] = "\u001dO\u0011\u0004sL\u001dO\u0006X\u007fC\u0007\u0004\u0006F\u007fV\u0000uW\u001d(\u001c";
      i[11] = "20FW4\"9?W\u0018Y!5!QD{,44";
      i[12] = "t6SYO9j>I\u0016-%m#";
      i[13] = "M9sx\u0005jM9d$\teWrd:\tpP\u00035aQ2";
      i[14] = "\u0014#W1A}\u001a*\u00109FfW+]xOc\u001f$2j^%\u000e\u000f6=[e-<I8jq?\u0001H5O~<%\u0011\u0004nfJr4\u001fP{36\t\u0019^CN\u0003\u00102GJ\u0016\t\u001d8oa\u001fw7\u0016LXM#\u001d\u000e^_7\u0014K\u0019jW,(=.DQ\u001f\u001c1drs\f?M1C&\u0011\u0017+lO";
      i[15] = double.class;
      j[15] = "java/lang/Double";
      i[16] = "QN6\u001f\"K_Gq\u0017%P\u0012F<V\u001b`\u000biI$\u0004VsC)\u001f>MzSrC-uTf)\u0006>]T\u001bz<\u0018\\m\u001ca\u00013pEgK\u001e\u0007\u0016fC+#\u0007WHbS8&]zJ]<\u0013VLR+**`{HH4\u0001bDI-*!se\u001aM\u0013 @_|J!\tjO\u001c~?%";
      i[17] = "L]$\u0006\r\u0004L]3Z\u0001\u000bV\u00163D\u0001\u001eQgb\u001bX";
      i[18] = "zjI~j)tc\u000evm29bC7Q-vl\tv2 '{Q$p<\\A&D`\nGB\u0006j:-~^\u000eGN\fF=6KD\u001e~d\n~A+oh\u0012\u007fL4Nh%TN+MvR^l\tS]*u34ge\u0002!3#Q@Tp`\u001c]<\u0016il\u0005Z?.qA>[i\u0004\\V";
      i[19] = "\u0018\u0015A\\\u000f\u0012\u0018\u0015V\u0000\u0003\u001d\u0002^V\u001e\u0003\b\u0005/\u0003AZ";
      i[20] = "\u0019:cQ\u000e)\u0019:t\r\u0002&\u0003qt\u0013\u00023\u0004\u0000\"LQq";
      i[21] = "ec\u001cn48ec\u000b287\u007f(\u000b,8\"xYZyoa";
      i[22] = "-X%VQI&W4\u0019,Q5P=P";
      i[23] = "5Hgp\u0007X5Hp,\u000bW/\u0003p2\u000bB(r$j\\";
      i[24] = "@\u0016\n9Wt@\u0016\u001de[{Z]\u001d{[n],H/\u0002-";
      i[25] = "/Em%dX$J|j\u0007U1L";
      i[26] = "_p.k\u0015$_p97\u0019+E;9)\u0019>BJkpI}";
      i[27] = ";jz>\u0012b\rOz>\u0005>\u0001@`u\u0005 \u0001Ug\u0004WyP\u001e/";
      i[28] = "Bp=`\nKI\u007f,/bKGp?";
      i[29] = float.class;
      j[29] = "java/lang/Float";
      i[30] = "\u0015\u000b;\u0001[A\u0015\u000b,]WN\u000f@,CW[\b1~\u001c\u0006\u0011";
      i[31] = "*iRKk8$`\u0015Cl#iaX\u0002A\u001b\u0013J\r\u0012:\u0000%F\u0014S14\u000f\\>vZ\u00116J\u0005\u0014p\u0001p|\u001bmHf!Y\u0004qL;>=\u0011JV\u0002\u0016O;jn\u000e\u001dtHEqg!u\u0005pf\u001c\u0011Z\bU1\u0010>y:lK 1h\u0017vU$\tF\u0018Bq\u001e\u000bm\b\u0015Z;\"Y\u0004\u00163";
      i[32] = "!_";
      i[33] = "o@C;Lto@Tg@{u\u000bTy@nrz\u0006 \u0011%";
      i[34] = "!L9I\u0002\f*C(\u0006e\u000e?H(M^";
      i[35] = "taHO!\u0019ta_\u0013-\u0016n*_\r-\u0003i[\rSuG";
      i[36] = "\u0012!\bX\u0003k\u0019.\u0019\u0017ih\r\"\u0012\\";
      i[37] = long.class;
      j[37] = "java/lang/Long";
      i[38] = "\u0017k\u0014m{w\tc\u000e\"\u0006r\u0011c\u0016i'c\te\u0010\u007f";
      i[39] = "f?K*M4x7Qe01`7I.\u0011 x1O";
      i[40] = "\\lM~>yBdW1cxDhZr>_B\u007f^~}_C}Kpbx";
      i[41] = "?rW\u0011HW!zM^\u0015V'v@\u001dHq!aD\u0011\u000b";
      i[42] = "WC\u0011$\u001azWC\u0006x\u0016uM\b\u0006f\u0016`JyT3E!";
      i[43] = "rTyi\u000b\u001frTn5\u0007\u0010h\u001fn+\u0007\u0005on?qS";
      i[44] = "2\bx9)f2\boe%i(Co{%|/2>\"}";
      i[45] = "d?P\u001d$yj6\u0017\u0015#b'7ZT&}NiO\u0005\u0007y;5L\u0003\u0004zm\u0013\u0010\u001c#pD53%\u0005B1658uP~;/;!U1*6F\u0006zs\u001343\u000f}D\u001c\rI\u0019g|)0\u0016\u000b\u007fol\u0017\u001a\u001aL?,\u0013\u0006:xq3?\u001d<xS+\u00108\u001eXkn\u000f\t>A[2\u001f#\n2d~Z$\u0005Oj\u0000K\u001e\u0019x`2\u0015\u0011%\u007f|\u001c'! R{\u000e\u0018D(c;\u001e=!9Rg*\u001f\u0000:WJ=3\u0001~\u007f}/$@8'~9$I\u001a{D\u0019':}E}m\u000b\u0019\u001atl\u0015-\t\u001cNX\b\u0013>.}S)3\u001f\u001cbZ<\b\u0003z!G\u0018\u0017=";
      i[46] = "\u001cD{8e\u000b\u001cDldi\u0004\u0006\u000flzi\u0011\u0001~>$1Q";
      i[47] = "\u001e:5{\u0006\u007f\u00103rs\u0001d]2?2\r{):HT=q*\u001aMr-r$\u000eMX$I\u0007+('\u0006$C\u0007}s\u0002$!\u001c]\"5I\"1m/\u0006b!=iB;b\u0019\u0010BT\u0018G'(nb\u0018$\u0018gQu+ 7\u001d]t[V\u001e\u0011.N\u0002F lQu-@G\u0006oN-@F\u0011pY\u001d";
      i[48] = "\nW\u0016\u0002W\u001c\nW\u0001^[\u0013\u0010\u001c\u0001@[\u0006\u0017mS\u001f\nA";
      i[49] = "l\u000exEg\u0012l\u000eo\u0019k\u001dvEo\u0007k\bq4=\\3B";
      i[50] = "JN:d\u0012>JN-8\u001e1P\u0005-&\u001e$Wt\u007fxFe";
      i[51] = "\u0000?_q51\u0000?H-9>\u001atH39+\u001d\u0005\u001dgnj";
      i[52] = "qDI\u0007I)\u007fM\u000e\u000fN22LCNe2Qn\u0001.c\u0011_q5\u0019h\u0005\u007fu=^n6KD^!c\u0004x\u0012\u0003\u0012t)JR\r#f3Yy\u0016\u001fZ+NL\u0015<i\u0017z\u0012\r\u001c\u0010~]p6$l\u0005Xs0-YpJ\u0010\u000f3m\u0012rRT\rS-QW7]J\u007fP\u0012^\u0001B\u0017XM\u0006\fT";
      i[53] = "v\u001d>Ft^v\u001d)\u001axQlV)\u0004xDk'}^(";
      i[54] = void.class;
      j[54] = "java/lang/Void";
      i[55] = "\u007fbPn(?\u007fbG2$0e)G,$%bX\u0017ypo";
      i[56] = " w,*%\u0018 w;v)\u0017:<;h)\u0002=Mk=~D";
      i[57] = "1~Yh\u0004\u000f1~N4\b\u0000+5N*\b\u0015,D\u001fuPB<wL5\u001a9m/\u001d";
      i[58] = "\tTTN( \tTC\u0012$/\u0013\u001fC\f$:\u0014n\u0012Spy";
      i[59] = "r[\u0002>\u001a\u0014r[\u0015b\u0016\u001bh\u0010\u0015|\u0016\u000eoaD#@I";
      i[60] = "KbW\u0001_gKb@]ShQ)@CS}VX\u0011\u001c\n<";
      i[61] = "otG;W\u001ba}\u00003P\u0000,|MrQ\u0003zfQf\f.iY\u001a8{\u0004z}\u001f.\n\u0006v)\n\u0015p;xP,\u001fJ1a}\u000f/G\u0016@s1aWEa~\u0006<]\u001as!\u0004\u0013|E0|(:z\u001a3z/bu\u0015R\u007f\u001c%L\u0003MY+\u0014U>cDY\"\f<3(\u001b3D#zk\u0002\u001aM";
      i[62] = "{Q\u001fyGL{Q\b%KCa\u001a\b;KVfkXn\u001c\u0013";
      i[63] = "P\u00068*p<N\u000e\"e8<T\u0004:\"1'\u00147<.: Y\u0006:.";
      i[64] = ",j\u001fuq<\"cX}v'ob\u0015<]\u00106JTtSe\u000ebt+t\u0014.k`~VkwHUsa\u000238Fl-=#|YNQ\u0016\u000fiW_Z\u001c\u00038DrZ\u001c\u0019KVry\u00002ne_Y\u0004\u0004xX U\u001a\u0010mZYRdshYN.\n5_{t\u007f5uZ\u0006UT6\u00156tUY";
      i[65] = "\u0016\u001b`A\"^\u0016\u001bw\u001d.Q\fPw\u0003.D\u000b!\"\\~";
      i[66] = "\u001c\u0016q%w!\u001c\u0016fy{.\u0006]fg{;\u0001,73+p";
      i[67] = "ma%\u0017=\u0016ma2K1\u0019w*2U1\fp[f\bgM";
      i[68] = "RL\u000eU\u001c;RL\u0019\t\u00104H\u0007\u0019\u0017\u0010!OvIJD";
      i[69] = "#LY' I-E\u001e/'R`DSn\u0010\u0010\u0017\u00104\r\u007f\u0010,}F\b\u007f\u0015(D=/$K\u0006z\u0007&\u0003l\u0005H\u0018\"p~\"N\u0016~\u0003k~X=\u0005+J>[\u001c\u001c\u001bm#s\u0007>&w\u0007}\u0003\u0002+G8c&\u00183E?^2\u0019 v-}?\u0018\u001f\u0016$\u001d4\u001f|\u0015;jD01d{\u001d20\b";
      i[70] = "9#>=\u000f\"9#)a\u0003-#h)\u007f\u00038$\u0019{%W|";
      i[71] = "rBd{b\u0017|K#se\f1Jn2L:j\u0017>To)pd\u000b~m\u0015V`<]a\u0015GU{`y\b*\u00142R~3(a\u000ezY xP&As\u0019Q]\u001b_|\u0015pT\u000et}\u0012Zf\u0006gQ\u0015Qs;Q{\u0013m\u0016=U\u007fMwV\"P3\u001fWa\u001fPi\u0015Rc\fo@\u001cpk\u0005Ed\\r\u0003nBC!|}\u007fx_\u0016vO!wc\u0011ja\u0013Gf<ms,\"n\r-c\tG\u007f<qW+f|9\\@\u0007g8\u0011kR\u0010&~IhD\u0010/\\\u0015Rd\u0013\\;+k\u0010?\u007f\\\u001azh\u0019oZ Nu'Xh\u0013ET\u0007yZ\fLA<e<OQe#[";
      i[72] = "T\f\u00103G#Z\u0005W;@8\u0017\u0004\u001azi\u000eLYJ\u001cJ\u001dV*\u007f6H!p.H\u0015D!a\u001b\u000f(\\<\fZF\u001a[\u0007\u000e/z2|\u0014^\u001eR\tV-w\u0013o\u0017Y!V\u001az<X&|(r/t!w=O\u0019^'KXI\u001dZyQ\u0018V\u0018\u0016+q/k\u0018L!t-x'e(V%q\rA";
      i[73] = "%\u0006:fMl+\u000f}nJwf\u000e0/u3\u0012\u000fz^\u001dF\u001cWVR|t\u000b\u0016DRnP-0dcu:\"\u0001LbWv$\u0004Fhgdx\bbr\u0013T\t\u0000z:b5*%\\MHf\u0005-mLC{\u001d\u0000~JWQ\u0002\u0015NJGk+3~YLn)\u001a|zmT\u00194n}jpq*LXk";
      i[74] = "*\u0000h`1\f*\u0000\u007f<=\u00030K\u007f\"=\u00167:.}e";
      i[75] = ">=w\r\u007fD040\u0005x_}5}Dna\u001f\u0013\u0003\toM\"j\u0011\u0012!fk\f\t8]A+\u001f<0x\u001b\u00151 #Wf\u0017-\u0012\u0010p`7)\u0003TeZ\u0004\u0010\u0014:gd':#\u000b@_$.\u00012Z\u001b\u001dm\u001d\u0016QB1\u001a3\u0001XQ<:\u0013(oo&\u001b-\tQ]\u0018\u0011:5EH9\u000f \"b";
      i[76] = "\u0006kT;4B\bb\u001333YEc^r\u001e\\\u001cZ\u0018/\u0019u\u0003y\u0015\f7I\u0012i\u001dn)FSh\u0002\u00007X-d8\u001e\u001fk\u001eC;\u0006\n^#\\I;*\u001bY?J!7\u001b\u0018b\u000f&nN\u0012j\u0002/)F\tk\u0013&>g\tf\u000fa?h\u0003DB\u000f6\u001e&f\u0013\u001am\u0014\u001ee?'\u0015|\n>/?\u001a";
      i[77] = "y\u001cH`Lry\u001c_<@}cW_\"@hd&\u000fx\u0010+";
      i[78] = "S\u0015\\x\b\u001fM\u001dF7k\u000bI";
      i[79] = "\u0010Uo[g;\u000e]u\u0014\n!\u0016X|Y='\u0015Z";
      i[80] = "*\t\u0005HsQ$\u0000B@tJi\u0001\u000f\u0001Q_0XeToF\u001fTz\u0012s\t\n\u0014M\u0010_M\"\u001c]T-{\u0012\u001a}IB\n\u0012:rKhF\u001e \u001cm^o\u0011\u001cZ\\R\\,/X\u0013Rt\u0017+zO\"t.\u0007qj-z=^sD[Z\u000e\\xAwG>\u001drn\\N5\"MSp\f1\u0002jNS";
      i[81] = "'9t-;p56srGhut\"\u0007<7\u0018\t\u000f\b9d\u001a >\u0002\nF\u000b\u0004s)6\\b(29:6(\u0007\u0011\u0010\u000bk0\u001c#\u0004x3>)1\u0013\u001fJ\u00014=<)c3(\u001dy\u0005]\u0016`\u007f871:e\u0010?\u0001C\u0010g)\u001d\u0018G\u001f5r~|78:0.\u0001}g8-{!f\u001b5\u000fB-5><=2$s5dO";
      i[82] = "-)q|\u001d\u0011w+/u \u0014-*AuD\b&V\"%J\u0016z*.|\u0019\tK";
      i[83] = "9!X\t\\\n*6R\u0017\"\u001583@\u000bN'et\u0019R\"L-sO\u000bK\u000b3?\u0011l\u001b\u00109p\u001b\u0011A\u0019ms_l";
      i[84] = "L`i\u000f9n\u0015piI[0Fv3\u00107\u0002\u0016:kJ[oLz6\u00157-\u0014nbw";
      i[85] = "\u0000[</I(\u0010\b6ky-\u0002N=s\u0015\u001fQ\u000bd.y(^R<(\u0013(\u0005Qg\u0014\u0006(\bM2pG7PJ]";
      i[86] = "l\u001c\u001e@e\u0014jFY\"~\u0004}Xd\u001bs\t}I\\C}U\u007f$";
      i[87] = "?7V\u00180%, \\\u0006N:>%N\u001a\"\bif\u001fMu_>9\u0017\u001366.iNDN";
      i[88] = "~[Z\u0016uSp\u0016\tP\t\u0005\"KeWb\f>J]\u000flP<'_\ty\t,K\u001dQm]N";
      i[89] = "C_I|NQ\u0018\u000f\u0017*\u007f]F\u0019b \u0003G|\u0002f%\u0018U\\e\u0015x\u0015_\u0011\u0019\u0019!F@ \u0006\u0015;\rY\u0019\nAy\u0013<";
      i[90] = "\u0002\u0018\u0000,7}IK^ j\u001e^J\u0019/hrl\u001eZp?$;@\u000fuw|\u0000\u0019\u001fu1\u001e";
      i[91] = "w\u0012k\u0005\u0014&#\tvGq~!\u0011dR\u001dLuU?\fqqt\n`G\u0001x2\u000185\u001b#+\tvE\u0012e Q\u0004_I|(\u001ftV\u000fwpm?J\u001e+)PkQ\u0003iL";
      i[92] = "a\u0007H\u0017X%)\u0013\u0011PZU$\u0005\u000bS'i T\u001fHN.>\u0018A/\u001a0?\u0001\u001dPK*2\u0011p\u0016Gi\"\u0001\u0010P\u001f;)Qp";
      i[93] = "mj'\u0011oD+?:\u0005\u0001Nzz\u0014+P@\u0004k.7gJ65!\u000b`V\u0018\u0007\u0011\u000eMQ\n8t\u0006|\u0011\u001a\u001d\u0011\u0017MM.?0\u0014H`9\u00131P`W+\u0004p\u00168T=\u0004y4dn\u001d\u0007\nSZWi+)4kF\u0011\r92Qr\f3\u000e\u0000by-\u0013/2}p8(3T>m\u001c7\rk:T9f-VnO$$HP~Df3u\u0004eY$Vt\u0013=D1?3\rq\u001aVot\u0001lK':v\t}WVl/\u001bdI:.w\u000f0+";
      i[94] = "%S{pYw!K|y5o`ZhsIif7s\"OlaJux\b\u000e";
      i[95] = "t\u0002k-P\u0002zO8k,T(\u0012\u001d1H=}\u001cl9RZ}\u000f(0N=~\u0019$0NQ<A0d,";
      i[96] = "#\\nUK\t$ZbU{\u0017 \u001b>B\u0017%t]n\u001eAr#\u001f=\\\u0019I6\u0002`L{";
      i[97] = "b\u00149X/%rG3\u001c\u001f `\u00018\u0004s\u00126Fe\\&E6\u00027Szxb\u0019*\u0011\u001f";
      i[98] = "d\u0013ID4\u00185\tDTY\u00024\nNJ50cH\u0014\u0014ig%IWW0\u00045K\u0011SY[!JAJ0\u001c?\u0006\u001f-$\n#\r\\B&\u0016$\t.";
      i[99] = "\u0016j<E[\u001dP?!Q5\u0017\u0001z\u000f\u007fd\u0019\u007fk5cS\u0013M5:_T\u000fc\u0007\nZy\bq8oRHHa\u001d\nCy\u0014U?+@|9B\u0013*\u0004T\u000eP\u0004kB\f\rF\u0004b`P7f\u0007\u0011\u0007n\u000e\u0012+2`_\u001fj\r\"fe+w3\u0015TV V\u00134fI)C((\u0000\n4g7\u0016?\u000e\rBf6\u0002Z\u0016_$S\\\b\b_3jP\\JAV(NGHC<>OL\u0017-";
      i[100] = ")\u0019\u0000PtBq\u001b\u0016St'u\u001d\u0000_#KGLE\u0000y\u001c\u0010I\u0017_4J(\u0011\u0019\u00036'";
      i[101] = ";\u0006B\u000b\u0004O+UHO4J9\u0013CWXxhR\u0018\n\t/4^CQ\bE4\u0005@\n4El\bGBDL*\u0003\u001f0";
      i[102] = "Q0X*8#\u0017eE>V)F w\u001f5/Toxm1*\u0006sj\u001a\u000er72R\"2\u0013ZLe\u001am5\u0005ol\u000e,v\nb~\u001d\u0004> bZ:-\u001c\u0013of\u001a,\u001eQT\u00062\u001bu\nBY\u0017n7)`E\u0019/|SqP\u0010\u001a#&6Kk4\u0002\u001bn\\:\u00120\u0000wu>\u0007=\u000bmPPku\u0000o\u0006,g,Sp7`*s\u0012p\bng T\f";
      i[103] = "Qs(\u0006eeBd\"\u0018\u001bzPa0\u0004wH\u0006$n[&\u001f\u0000$:\u0000*c\f}i\u001f\u001b";
      i[104] = "[<}\u00014>\u001f9xYvO\u0007(h\u001f\u001c,\\D\u0007W\u0010\u0017\b}$7\u001253\\\u001e\u0002,\u0014.v(\tsu)B-[\u0010(2{$\r\u000049\\\u0005(400d\u0019\"\f5:A-\u000e\u000b(\u001d{\r\u0007\u0002>\u0018?\u0000<\u0001\u0016-u\u007f(\u0003\u000e>o)\u000264RFz \u0017s$i\u0014\u0002\u001e~\t^+>Ls\u001a8+\u0000%4\u0004tugqv\bgu\u001b}/[xD]+?\u0007f(\u001fs+S\u0004";
      i[105] = "\u0012\\9]Qq\u0001K3C/n\u0013N!_C\\E\u000b\u007f\u0000\u0010\u000bC\u000b+[\u001ewORxD/";
      i[106] = "\u000e\u0017^zV\u001bP\u0011\u0003x_*RW\u0010\u0003Trw\u001a@?oST4|2FuT\u001b\\'B\u0011Y@w\t\u001apo;\u0004\u000fg\u0010S\u001a]#fem2\\rII\u000eGY\u001eJJO\u0012R~{XeBr;YOx\u001fz\r\u001eZQ\u0011}\u0001GTq>\u0002.^E\b\u000bf:|PV\u0019\f\u0018duz\u0012M\u0019&\u0013ZGA<AEV\u000b\r9&";
      i[107] = "Y*)3\u000e\u0011Z%yu\\u\u00058o\u0014\u007f$\u000bF~.c\u0013\u0001t !_\u0014\u001dZ\u0012\u0011Z9\u001aH-tR\bZX\b\u0011C9\u0006l*0@<+{\u00061\u0004\u0014\u001ci\u0011pBL\u001f\u007f\u0011y`\u0010%_\u0012\n\u0007.\u001c+>)`\u001f\rS\u00189f%9N&\u000eT\u00162o\u0006/f\t;z=3\u0000J&^\"\r?K\u000f~--VM\u000b.rH\u0005\u0012\u0010q!$GJ\u0004%C";
      i[108] = "l(e\n\u001a\\<,+CAb0~'\u0012\u001f\u000e\u0002*dMHYU*`\f\u001a['n&\u000bB]U";
      i[109] = "5\u0010;_/\u007f(\u001a6G\u0012v4\f(G\u007fw%\u0014.AOk/\u000e.DtV-\u001a$;s56\n4Fuoqht\u0002xn}\u0014x[+qL\u0012&_}d&\u0001%\u0000#\r";
      i[110] = "\u001b\u000e\u0016\"\tO\u000b]\u001cf9J\u0019\u001b\u0017~UxJWG&\t/N\u0000\u0007|[C\fX\u0013(9";
      i[111] = "\u0001\bv\u0002\u0013\u0014G]k\u0016}\u001e\u0016\u0018E8,\u0010h\t\u007f$\u001b\u001aZWp\u0018\u001c\u0006te@\u001d1\u0001fZ%\u0015\u0000Av\u007f@\u00041\u001dB]a\u000740Uq`C\u001c\u0007Gf!\u0005D\u0004Qf('\u0018>qe[@&\u0007\u0005Ix'\u0017\u0016}oh!-\"`Q_\u0013\u001e)Aq~!\u0001 TJbGB=pU\\xF\u0004U\u0004|E\u0012\u001fHF\u0019C\u0002\u0014\nQ$\u0017\u0019\tH4#\u001f\r\u001eXXaG\u0019J:";
      i[112] = "P\"w\u0004\u0018U\u0016wj\u0010v_G2D>'Q9#~\"\u0010[\u000b}q\u001e\u0017G%OA\u001b:@7p$\u0013\u000b\u0000'UA\u0002:\\\u0013w`\u0001?q\u0004[aE\u0017F\u0016L \u0003OE\u0000L)!\u0013\u007f OZF-FTcy!\u001cW,Ei'&c1{^\u0015\u0015h\u0010[\u007f'\na\u0005`cAI|!\u007f]~ME\u0004.}C\u0019^\u0019l\u0018\u0015F\u0000\u0002#sOF\u0003\u0002\u001erF\u0011^\u0019n{\u0000\u001a\u0006k";
      i[113] = "S\f2q9+G\u001e'x\u0000&L\u00040Ra>P>8Tg?A\u00062\u0018yzM\u000f=%1)MR_r8%O\u0010/{~.\u0017b";
      i[114] = "\u0012\u0014o\"@\u001e\u0004\u0015d}.\u001a\b\u0001auTtPUv!\u0017\u0016T\u000eag^t\u0012\u0014o\"@\u001e\u0004\u0015d}.";
      i[115] = "\u001e]\u0004\u0000?\b\b\\\u000f_Q\u001e\u0002h\u0017A-bUPIB-][\u001d\u001a\u0004Q";
      i[116] = "\u001a =\u000b\u000fV\u0019r \u0016\u0019-Fu0\u000b\u0010At#vTF-\u001a!/\u001a\u001a@Hd'\u0006\u0019-";
      i[117] = ">p\u0004\u0013fpntJZ=Nb&F\u000bc\"Pr\u0005T4v\u0007r\u0006\u0001i.v'\u0004\tx2\u0007";
      i[118] = "}\r:VH>?Ti\u0017\\\u000f:\u00055\u0011JtDU3TKq#U \u0010BmD";
      i[119] = ">\u0005Ql<;xPLxR1)\u0015Gm30i~_{\u0010*@uzk6$iszx\u000b\u0013W\t\u0003F\u0018\u0016|kt|>\n}xY&l\bIrYh)\u0014xgrX\u001ce_]`S\u001e\u000f?guH0&]Zeu\u001fi}Yz*\u00003y{P/\u001e\u000f{}pG\u0012\u001eCD\u007fF8;gSW\u0016n,9VY\u007f)2u\b>,5$`[Rnm049";
      i[120] = "\u0005[|knBD\n>5`|Y\u001cl=\n2`\\,\u001bk\u0013cy \u001baL~u\u0019\u000f\f>uW%2(\u0018M_\tb\u0019\u0003d\b0\f\u000f\u001b\u007fW\u001an!EFJ~\u0018:&Cs+)-\u001a\u0006T\u001f,.E^b\u0011j1EMz8\u0019\u001b>\u0007P;\u001d+<wm8\u001f\f#\u007f\u0000{\nk\u0017A\n\r\u001bPEWN;?,\u001aAB*,PF[@%0<\u0004\u0003TqR";
      i[121] = "J|j+nsD19m\u0012+\u0014\u0000l8r<\u0017846.>z9>3b!Ba0o`LCk5#\u007ft\u001bei!\u0012|\u0006?-/-rKlkS";
      i[122] = "m\u0018!86:dU`wL:%DfG\u0017dr:6t\u001e=1V\u000bT=\u001b@\u000b\u0002mp\u001eE8?2\u0015:H\u0007#O6\u0003C\u0017 `s%x\n4T1\u0010L9cwv2e+kL\u000f\rd$cK\u000e CQ%M1\u0004@7>M\u0014\rf\f\u00193\f\u00141Y\u001fV\u0002\u0016j!)P\u0012\u001533a\tqfc\u000bju}?0\u0014[l|bw\u0013>r+3wh";
      i[123] = "\\S\u007f\u001c|\u0018]Sk\u0000M\u001d\u001b\u001a_.-:XTP\nw\u0018f\u0006C_.*Sqx\u001eq\u001e\r\nq\"\u0001?miV814\u0007{&Y.A\u0007QU%*;K\u000eG\u000e2\u0017H\u000e@\u0001\n\u0002s}'\u001f\u0007\u0019\tSvY3<oH|\u00077#{\u000bw<!=\u0006RH<\r$mm^>\n<q]^eq\u0000\u000bY}\f6\u001eG\u0007\u001aU1GOJ%[|\u0014\t6";
      i[124] = "(xs{H\u0016j! :\\'pbU$_[`\u0019\"&WBsu`~C\u0016\u0011";
      i[125] = "@Lc-q0\u0011Vn=\u001c*\u0010Ud#p\u0018F\u0010;|-OGNt!~#\u0005\u0016`u\u001c";
      i[126] = "62\u001aN\u000b\u00157 X\u0005v\b&7\u0004\u0013\u001a:rs[Ov\u0010&1\u001f\u0006\u0019\u0012:6\u001bt";
      i[127] = "G;4i\u0017\u0003Td8jgZ[w?k\u000bh\t:e0g\u0002Sl6a\u0018SIa&\f\u0004\u0002Ly:5\bV\u000eg_";
      i[128] = "r\"JizI( \u0014`GWy#Is<@^,Xd<-)dNjvQ%=\u001duG\u0010-7G8;\u001ctdX\t";
      i[129] = "9j]\u0010accc\t\u0013%\u001eegMO=rW3\f\u0010d/\u00000V_?|lr\u000eKk\u001e";
      i[130] = "{(e}\u000eohwi~~6gdn\u007f\u0012\u00045)3!~no\u007fgu\u0001?urw\u0018D4z}lt\u0006ln)\u000e";
      i[131] = "zZ\u0017\u0000D!+@\u001a\u0010);*C\u0010\u000eE\t~\u0006NT\u0015^xP\u001a\n\u00184}T\u000fQ)a5\u0003\fRW yVMi";
      i[132] = "/{b\f8<{h6\u000eg[s9w<\u0017\n}Gf\u0006\u000b=wu8\t7:k[\n92\u0017lI5\\:&,Y\u00109+\u0017pm2\u0018(\u0012]z\u001e\u0019l:jh\tX*bi~\tQ\b>S^\n\"o\u0000j*&\u0001\b1{R\u0000\u0011\u000e\u000bOO>&<8Dn\u001e\u0007\u000e'M{%\u001bhdP_:%Wb{)&\u001f04wej\u001aWb-+#\u0002i2)ejYW";
      i[133] = "_c-\u00047\u001c[41MX\u0001Sx=S43\u0003:l\fX\u0005Ov-J'TDb14";
      i[134] = "\u0007&Wdby\u0017u] R|\u00053V8>NVw\u000bnRyY/Wc8y\u0002,\f_h~\u0018*T3*&\f~6";
      i[135] = "C]\u0015zW\u001d\u0007\u0002\u0016/Tb\u001f^\u0006\"W\u000e-\nE}\u0000Yz\nA<R[\bN\u0007;\n]z";
      i[136] = "u\"\u00040\u000fm4=\\7`lg>\u0003(\f^7\u007f\\\u007f`43(\u0000~\u001c8j{\u001fO";
      i[137] = "uS*r\u0014\u0010mOb|w\f&\u001b\u0006Q&\u0002X\n<M\u0011\bjT3q\u0016\u0014Df\u0003t;\u0013VYf|\nSF|\u0003m;\u000fr^\"n>\"er#*\u0016\u0015weblN\u0016aekN\u0012,Af\u0018),\u00155J;N\u001d\u0004Ml+H'0PR\u001cz\u0014;qr=H\u000b2dI!.H/@V\u001f\u0011\u001a\t3Y\"x\nYj\u000eZ`G\u0002oGfs\u0018\u000el7g(\u001d\n;KkqN\u0015\n";
      i[138] = "\tH\"8:oO\u001d?,Te\u001eX\u0011\u0002\u0005k`I+\u001e2aR\u0017$\"5}|%\u0014'\u0018zn\u001aq/):~?\u0014>\u0018fJ\u001d5=\u001dK]14y5|O&u?m\u007fY&|\u001d1Ey%\u000fz\u000f|\r\t,\u001d>mu/<\u001b\u0004Yh\u0011\u000b)7RI1*\u001b([\\\n6}kFx\u0015\bBo\u007f]D(\u007f;d@\u0006M{0iX\u00184\u007f(nQtw%$eP\u00185}012";
      i[139] = "\u001d/%Ae\u0015Z1i\u001f\u0002\u0019L+yIn+\u0018o!\u001e<|\u001cnsM3\u0000\u00107 R\u0002@YkvIk\u0007G'(.";
      i[140] = "\r:I\u0015\u0019:\\ D\u0005t ]#N\u001b\u0018\u0012\fb\u0012CHE\n8^\u0019\u0016)H`JMt";
      i[141] = "=zU\u0006Cn{/H\u0012-d*jJAtA:\u0002\u0001\u001cKlwwC\u0011tnZ<X#jpj\u0004|?RBM\u001ex=B\\wvb=kAJ>XE|E>\u001c\u0005%\\[g:w.D;W?\u007f'\u001cCZ}\n\u0018\u0015`c:\u0006\u0002Wd<|v\u0018jkZ7\u000b\u001ad][\u007fX\u0007@=J\tA|Jk<>XG\u0013{<x:FJqc$V\u0004\u0012e7F\u0007EGb7:\u000b\u001c\u0014}\u00068[GB}{*T@\u001d\u0001";
      i[142] = ")t.\bWh,x|\u0006\u0001\u0013B\u00009==r{+\"Q6.):\u00013(,I\u001d&\b\u0017v(y\u0001\u000b\u001eb(\u001d\u0001V\fZK5\u001f<QlI\r\f\u0005\u0007nt\u0006\u007f\u0006P]}\n&#\u0016_j\u001d.10Kk\u001b\u0011]&Wu\u0004~\u000e\u0016a~x\u0002\u000b1CV*x=7S{\u000e\u0006\u001cUS`$\r,lj(\",\u000eQ\"{\"qlQ*z'p\u0010]s)8A";
      i[143] = "\u001foT:Q^[0WoR!ClGbQMq8\u0004=\u0006\u001d&:Dm\u0006D\u001bn_pD!";
      i[144] = "<+\u0010(C\u0003{5\\v$\u000fm/L H=9k\u0014x\u0018j<+\u0010(C\u0003{5\\v$";
      i[145] = "K\u000eV\u0006ao\u001f\u0015KD\u00047\u001d\rYQh\u0005JM\b\u000b?RIO\u0004U>b@AZUkRK\u000eV\u0006ao\u001f\u0015KD\u0004";
      i[146] = ")k\u007fS=j'&,\u0015A2w\u0017y@!%t/!N}'\u0019.+K18!v%\u00173U | [,mxr|YAlrw0Fy4|+2+x>yg-\u0013 0%e@\u0012*5izxJ$ik\u0017y@!%t/!N}'\u0019'<\u00149)&)qG\u007fU";
      i[147] = "!l]\u000e\u0001Pae]UaT} BP\rf g\u0018\u000fa\rh`MP\bJv,\u00137\\Tw5OH\rNz%\"";
      i[148] = "uE?\u0005Tx2[s[3t$Ac\r_Fp\u00059T\u000f\u0011t\u0004i\t\u0002mx]:\u00163";
      i[149] = "j):\u0010*&;37\u0000G<:0=\u001e+\u000em}gH~Ym+-\u001c%5/s9HG";
      i[150] = "\u001e\u0010tB\u000fx\u0010]'\u0004s&R\u00011S\u000f Tl*\u0002\t%S\u0011,XNG";
      i[151] = "o7\":i\n57!:T\u0004i{x486:; hoa?xwc1\\kcj!T";
      i[152] = "_M\u0006\u001d\bi\u000bV\u001b_m1\tN\tJ\u0001\u0003]\nS\u0017mo\u001b]YHP;\u0000@\u001b-\u0007l\u0003V\u001b]\u000e*\b\u000ei";
      i[153] = "\u001fZ\u0017%JP\u0016\u000b\u0003{^oC\u0006\u000e|K\u0003qQK#\u0017W&VKvO^ZZ\u0012%Po\u001bR\u0018\u007f\u001d\u0013\u0017\u000bK`,VO\u0000\u0011!R\u000f\u0016W\u000b~,";
      i[154] = "-]\u0012)~$|G\u001f9\u0013>}D\u0015'\u007f\f*\u0006Ox/[.W\u001f.v2(SOq\u0013";
      i[155] = "U\u0006tY\u0011\u0001M\u001a<Wr\u001d\u0006N~K\u0015\u0004f:AH0 P?BdHEs8{S,\ts\u000e{{-\u0017@\u000eXx\fDF(es8(Q\u0002?k\n\u0013E,k^\u000e\u0006h\u0002aCO\u0002l\u001e9\u0001\u000fBV:>e\n5R\u0019>u6\u0003@\u001eaW\u001c2n\u000bY\u00007)\u0017]iA\u001f\u0016[/V:\u001f\u0018\u0013\f|S\u000fHJ[\u0004J\u0011\u001bH\u001fgD\u0016\u0012Kb>]\u0002\u001dH\u000e|\u0005\u0016I*";
      i[156] = "\u000b\\.%\"'\u0005\u0011}c^\u007fU (6>hV\u0018p8bj;\u0019z=.u\u0003Ata,\u0018\u0002Kq-3 ZE-/^!P@a0fy^\u001cc]gs[P|e?}\u0007R\u0011m\"'C\\.cot\u0005 ";
      i[157] = "O\u0002_F\u00161IX\u0018$\u000b%U|HT\u0017L\u0014]UA\t V\u0005A\u0015k";
      i[158] = "#w\u001a\u0000b3!k\u001d\u0004\u001093f\u0000\u001c|\u000bg#YC\u0010f9j\u0005\u0019|$a~Q{";
      i[159] = "_N\u0005]q\u0018\u000fJK\u0014*&\u0003\u0018GEtJ1L\u0004\u001a,\u0019fIC\u0019|A\u000f\u000e]U\"&";
      i[160] = "\u0017\n\u0011`P\"\u0007Y\u001b$`'\u0015\u001f\u0010<\f\u0015BXKaYB\u0012[\u0017?\u00122\u001b\u001d\u001cg`";
      i[161] = "Ys\u001e^<1\u0001p\u0016\\:L\u0005=]\u007fep\u001aO\rs\u0006s2*:C14\u0006K*\u0002\u0007\u0013#O<\u0000\u0001\u000b<\\H`\u001a)\u001e|\fv\u0007+*m#u6<!AK\u0007\u000fw&[\u001aQ1&<.-X\u0011v:/\b|n\n.K\fF\u0001\u0016:l\u001fv\u001e1ZwA\u007f/-]o\u0000~c<>C\u000f}_qY{\u0012\u000b#}\u0000(\r:fu\u0003`\u001cW40\u000b|\u001f:";
      i[162] = "\u007f$\tYH\u007f.>\u0004I%e/=\u000eWIWx~^\r\u001f\u0000|.\u0004^@iz*T\u0001%:%1\u000bRIx}%_0";
      i[163] = "T\u0018;m+P\u0005\u00026}FJ\u0004\u0001<c*xSCf={/S\u001a,a$C\u0011B85F";
      i[164] = "\u0005\u0007,u\" \u000bJ\u007f3^tR\u001dod?yN{*f>oXCrhbm5At};}Y\u0003,io\u001f";
      i[165] = "7uf+e}$bl5\u001bb6g~)wPk $v\u001b;#'q)r|=k/N&b<rs1wx1b\u001e";
      i[166] = "M.\u0002dH\n\u0017,\\mu\u0014F/\u0001~\u000e\u0003+lUn\u0016_W`\f=\tn\u0016h\u0006gD\u0012\u001a1Uxu";
      i[167] = "\u0015,W\u0016h,\u0006s[\u0015\u0018u\t`\\\u0014tG[-\u0002K\u0018*\u0003lY\u0011th[x\rs";
      i[168] = "/\u0015\u0018dp\u0018?F\u0012 @\u001d-\u0000\u00198,/}CF`@\n?L\u0000 &\u001f8\u001a\u0019_z\u001f0\u0019\u001b38G$My";
      i[169] = "7#\"^q\u007f(%\"\n\nh+!2\u0006fZ{`m\\\ni}:;\u001aoq$,+a74,>c\u001d;m\u007f!R";
      i[170] = "BX#+~IQO)5\u0000VCJ;)ld\u0017\tdr:3\u0017\f>0cR@V4+;3\u0017\re6b\rG\t+\u007f93";
      i[171] = "t\u0005>[Y12P#O7;c\u0015+PP\"\u0003a\u0014Su\u00065d\u0017\u007f\rc\u0016c.Hi/\u0016U.`h1%U\rcIb#s0h}\u000e4YjpO5 w>EK \rY4X\n$\tEl\u001aJd3ak~O\u00137Bkns%%E4LY\u0014\u000bP\f\u001br\u000fr\u0006<ZZ0>t\u0003!Fn$\\!\u001dU1(_Q\u001cR9&T.MH469kFG;-U)\u001eSoOSiFS,?Z/M\u000b^";
      i[172] = "1M}zM\u0015aC,|+\u00010IEq\u0013\u00035]5xU\bm//#L\u0000#_&eGXQE}|O\u0016!L;w\u0017d";
      i[173] = "6uF*(5goK:E/flA$)\u001d1.\u001by}Jw/X9,)g-\u001e=Evs,N$,1m`\u0010C8'qkS,:;vo!";
      i[174] = ".H3_5l>\u0018j\bM`.TjV!Ry\u00193\u000er\u0005-\u0013:A}~*\u00156AM";
      i[175] = "+\u001b\u0001PI4 \u001a\u0003K/0mM?Kw<\f//z\u00101/\u00055@m8-\u0018^Ej\u0013\u0007=\u001f]m;\u0004\u0002\fzJh$\"\t\u0002\u0010j\u0005'#\u0004ud\u000eP*bu\u0013\u001c\\\u001fVvl\u0002<\u0010Tci\u001b\u001d-dc$!9\u0011{\u0016?\u001b>Vpl.\n\u0007QDF%!\u0002\u0004IH\u001c\u0007\u0003\u0015;Kn&\b\u0014^S70\u0018o\u0006\u0016?\"P\u0013\nOl=a\u0004\u000b\u0015<|\n^\u000b\u0016<A";
      i[176] = "*\u007fW(5Z?b\n8W\u0001-|T\u001a0\r)\u0007\th=\u0002u{\u00051n\u001dD";
      i[177] = "ku\u0002b>pgt\u0001x\\j`g\u0013c0X0+I5\\d=!\u001a97>=\"\u001a\u0004";
      i[178] = "=GPg\u000e`{\u0012Ms`j*WV]\u001b4[&^S)}M\u0004B\u007fPJg\u0004cM\u001aDy%Cy\u0004h76}D\u001aJaE\u000e\"!j[\u001c]Z[T^&By_^b\u0006_o/w;K{'\u001fFz\u0000E]+@: Gb.wh\u0011Z\u007f.MB8sA\u0002A7\u0007g-\u0003}W!\u000f\u001d[piKZ \u000fkt\t? YeeJC,\u00006z{\u0005z\u0010jd\u0017G\"\u0004>\u0006";
      i[179] = "EO\u0011vV\u001f\u0002Q](1\u0013\u0014KM~]!E\u0006\u0013\"\u0001v@\u000b_gCGEP\u0017t@vEO\u0011vV\u001f\u0002Q](1";
      i[180] = "xG\u0011EU\nsF\u0013^3\u000e>\u0011\u0005_T\u0017^e:\\q3h`9p\tVKg\u0000Gm\u001aKQ\u0000ol\u0004xQ#lMW~w\u001egy;i]D\u007fK\u0000}s\u0010JO\u0015P]\u001aW\u000e\u0011TAB\u0015NQneEqK&jFEaw\u0010xA\u001aC]!VT\"\u0014v:/\u0002\u0012U^\u0005cp-.\b\u0014}\r\u001a\u0013\\\u000f`O\u007fE\u0003Q{\u0000\u0014\u001f\u0003R{=DQ\\[w\u0000\u0010JA\u0019\u0012";
      i[181] = "cH&\u0002{|:X&D\u0019\"i^|\u001du\u00109\u0012&K\u0019,4\u0018uGrv4\u001buz";
      i[182] = "k\u001b\b\td\u0013x\f\u0002\u0017\u001a\fj\t\u0010\u000bv>=DKQ\u001aP6\u0010I\n%Yg\u0004\u0017\u001e\u001a";
      i[183] = "Z\\#Y}\"EZ#\r\u00065F^3\u0001j\u0007\u0016\u001flX\u00064\u0010E:\u001dc,IS*f<7[G1\n~oO\u0013S";
      i[184] = "\u007f\nQi\u007fYb\u0004S(@\u001ax\u001cNp%a~\tGv)\u000bm\n\u0018(@[c\u0016F{,\u0019;\u0002\u0012\u0019;\u0010v\\Ms-\u0011}\u0003#";
      i[185] = "n\"9l%\u000f~q3(\u0015\nl780y8;pcn*oks?3g\u001fb54k\u0015";
      i[186] = "q{Ro.)(\"\u0005uqW-\u007fElt;\u001f+\u00036*kH+Xg)8yi\u00014h,H";
      i[187] = "<.{\u0004\u007f:m4v\u0014\u0012 l7|\n~\u0012;u&T.E}te\u0017{&mv#\u0013\u0012yyws\n{>g;-mqx{9yT},9'\u001c";
      i[188] = "\t`+[U/O56O;%\u001ep;eA<^\u0007tSW\u0011H9\u001fyZzr\u0018 @\u00000nd\u001c~\u0000,\\\u0004\u001dax\u0002V\"\u0005Qq\u0012`\"!Cg\u0002y -Aq~r'}fv-\b\u0005>\\F*B\u0007~Cd=s5}a}#Y0\rN\u0001pT-\u001b\u0019y\u0019`\u0017(kv\u0004i\u000e\u0005!\u0006yX?u]\n \u000b DH\u0006zNc*]C:P\\";
      i[189] = "\u000eB^(s:\u001e\u0011TlC?\fW_t/\r\\\u0014\u0002*C9\\QMvz5\b\u0013S\u0013";
      i[190] = "\u0019[v'sYZPm.7bE\\o)/\u000ew\r)tpY \bz5'REPx#$R ";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "the_nether";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "the_end";
   }

   static {
      String[] var40 = new String[]{"N\u00aaVof7a", "\u00a6\u00afK\u00cf\u00ce(\u000e\u00a4^\u0083"};
      c = var40;
      String[] var41 = new String[2];
      d = var41;
      long[] var42 = new long[]{
         5257686437418796435L,
         4381005569449747723L,
         4156061976168993963L,
         5404431947485309073L,
         -2671799001022629335L,
         -3800937399648485767L,
         -5217754152477594698L,
         7939347847367267555L,
         -5807593741181678482L,
         2047961619529220161L,
         -4657135901813013242L,
         7682035030197336089L,
         -4447750936851496871L,
         49154680797825917L,
         -2788866914241478567L,
         285565770077835681L,
         -8863243630795770926L,
         -4241918013242428732L,
         2311430061196341727L,
         -3774958397418103211L,
         -678586567165910906L,
         8388396160174990981L,
         -4597799132635718825L,
         3441933528768382028L,
         1816650249954181143L,
         -7101706306456780281L,
         -5293394382480631005L,
         8616914740431054780L,
         7221566012279271846L,
         4285859136046601532L,
         5780047592579159908L,
         -3716461151426882498L,
         3997412490308538235L,
         3007731283799231303L,
         -784842474933381766L,
         -3009304928568827588L,
         4440119218655851385L,
         5260488310221993360L,
         6263570491299403401L,
         6045464851803133621L,
         6026770889765754564L,
         -8995429943174934706L,
         4771794888330376219L,
         9033459824168238149L,
         1912567633090334012L,
         -2466747100640901104L,
         3611698680809381307L,
         -3691617583084073487L,
         -5181517005916268020L,
         -5263189594427178712L,
         6054845769480646526L,
         -5554253047716154829L,
         -5925819113467899307L,
         -8822811313976443821L,
         3015344180160679176L,
         -3317214529509904455L,
         6284436842809454228L,
         7479049939293343904L,
         4162004490806673500L,
         7434311845430614116L,
         111233583751218408L,
         110720615881834998L,
         -4595400386662218995L,
         8171042460710163677L,
         -4029116941222595521L,
         -3457694331473060171L,
         2089831896530471383L,
         -6530426053711142265L,
         6633271637538973031L,
         -292842586331467250L
      };
      e = var42;
      Integer[] var43 = new Integer[70];
      f = var43;
      long[] var44 = new long[]{
         1849781793837072995L,
         2858853637033878634L,
         4718881700965057679L,
         5178352784682000042L,
         7296710786462105295L,
         4801068287218288490L,
         1259466108224339320L,
         3710176366915694143L,
         858720609268364703L,
         6202884386807534078L
      };
      g = var44;
      Long[] var45 = new Long[10];
      h = var45;
      Object[] var46 = new Object[]{
         "CRZi+f]Z@&LgLAM|ja",
         "`\u0015S2 |k\u001aB}Ar`\u0011F'",
         "2ZY0SU9UH\u007f4M=IN3\u0011\\",
         boolean.class,
         "\u00039K.S\u0018\r0\f&T\u0003@1AgQ\u001c)oT6p\u0018\\3W0s\u001b\n\u0015\u000b/T\u0011#3(\u0016r#V0.\u000b\u00021\u0019=4\bV4V,-uq\u001b\u0014\u0015/\u0000x\u001c#\u001a\u0016zn\u0006\u001b/+%|\u001e\bj\f)m-X*\b5M\u0019\u00165$.K\u00194-\u000b\u000bi9\fh\u0014:I <4\u0004\u0010}",
         "d:lWr7d:{\u000b~8~q{\u0015~-y\u0000*M,",
         "L8X/dkL8OshdVsOmhqQ\u0002\u001e2::",
         int.class,
         "\u0007\\g!O&\u0007\\p}C)\u001d\u0017pcC<\u001af!9\u001a\u007f",
         "\f~\u0013\u000b\u0013\u0018\f~\u0004W\u001f\u0017\u00165\u0004I\u001f\u0002\u0011DU\u0017JI",
         "\u001dO\u0011\u0004sL\u001dO\u0006X\u007fC\u0007\u0004\u0006F\u007fV\u0000uW\u001d(\u001c",
         "20FW4\"9?W\u0018Y!5!QD{,44",
         "t6SYO9j>I\u0016-%m#",
         "M9sx\u0005jM9d$\teWrd:\tpP\u00035aQ2",
         "\u0014#W1A}\u001a*\u00109FfW+]xOc\u001f$2j^%\u000e\u000f6=[e-<I8jq?\u0001H5O~<%\u0011\u0004nfJr4\u001fP{36\t\u0019^CN\u0003\u00102GJ\u0016\t\u001d8oa\u001fw7\u0016LXM#\u001d\u000e^_7\u0014K\u0019jW,(=.DQ\u001f\u001c1drs\f?M1C&\u0011\u0017+lO",
         double.class,
         "QN6\u001f\"K_Gq\u0017%P\u0012F<V\u001b`\u000biI$\u0004VsC)\u001f>MzSrC-uTf)\u0006>]T\u001bz<\u0018\\m\u001ca\u00013pEgK\u001e\u0007\u0016fC+#\u0007WHbS8&]zJ]<\u0013VLR+**`{HH4\u0001bDI-*!se\u001aM\u0013 @_|J!\tjO\u001c~?%",
         "L]$\u0006\r\u0004L]3Z\u0001\u000bV\u00163D\u0001\u001eQgb\u001bX",
         "zjI~j)tc\u000evm29bC7Q-vl\tv2 '{Q$p<\\A&D`\nGB\u0006j:-~^\u000eGN\fF=6KD\u001e~d\n~A+oh\u0012\u007fL4Nh%TN+MvR^l\tS]*u34ge\u0002!3#Q@Tp`\u001c]<\u0016il\u0005Z?.qA>[i\u0004\\V",
         "\u0018\u0015A\\\u000f\u0012\u0018\u0015V\u0000\u0003\u001d\u0002^V\u001e\u0003\b\u0005/\u0003AZ",
         "\u0019:cQ\u000e)\u0019:t\r\u0002&\u0003qt\u0013\u00023\u0004\u0000\"LQq",
         "ec\u001cn48ec\u000b287\u007f(\u000b,8\"xYZyoa",
         "-X%VQI&W4\u0019,Q5P=P",
         "5Hgp\u0007X5Hp,\u000bW/\u0003p2\u000bB(r$j\\",
         "@\u0016\n9Wt@\u0016\u001de[{Z]\u001d{[n],H/\u0002-",
         "/Em%dX$J|j\u0007U1L",
         "_p.k\u0015$_p97\u0019+E;9)\u0019>BJkpI}",
         ";jz>\u0012b\rOz>\u0005>\u0001@`u\u0005 \u0001Ug\u0004WyP\u001e/",
         "Bp=`\nKI\u007f,/bKGp?",
         float.class,
         "\u0015\u000b;\u0001[A\u0015\u000b,]WN\u000f@,CW[\b1~\u001c\u0006\u0011",
         "*iRKk8$`\u0015Cl#iaX\u0002A\u001b\u0013J\r\u0012:\u0000%F\u0014S14\u000f\\>vZ\u00116J\u0005\u0014p\u0001p|\u001bmHf!Y\u0004qL;>=\u0011JV\u0002\u0016O;jn\u000e\u001dtHEqg!u\u0005pf\u001c\u0011Z\bU1\u0010>y:lK 1h\u0017vU$\tF\u0018Bq\u001e\u000bm\b\u0015Z;\"Y\u0004\u00163",
         "!_",
         "o@C;Lto@Tg@{u\u000bTy@nrz\u0006 \u0011%",
         "!L9I\u0002\f*C(\u0006e\u000e?H(M^",
         "taHO!\u0019ta_\u0013-\u0016n*_\r-\u0003i[\rSuG",
         "\u0012!\bX\u0003k\u0019.\u0019\u0017ih\r\"\u0012\\",
         long.class,
         "\u0017k\u0014m{w\tc\u000e\"\u0006r\u0011c\u0016i'c\te\u0010\u007f",
         "f?K*M4x7Qe01`7I.\u0011 x1O",
         "\\lM~>yBdW1cxDhZr>_B\u007f^~}_C}Kpbx",
         "?rW\u0011HW!zM^\u0015V'v@\u001dHq!aD\u0011\u000b",
         "WC\u0011$\u001azWC\u0006x\u0016uM\b\u0006f\u0016`JyT3E!",
         "rTyi\u000b\u001frTn5\u0007\u0010h\u001fn+\u0007\u0005on?qS",
         "2\bx9)f2\boe%i(Co{%|/2>\"}",
         "d?P\u001d$yj6\u0017\u0015#b'7ZT&}NiO\u0005\u0007y;5L\u0003\u0004zm\u0013\u0010\u001c#pD53%\u0005B1658uP~;/;!U1*6F\u0006zs\u001343\u000f}D\u001c\rI\u0019g|)0\u0016\u000b\u007fol\u0017\u001a\u001aL?,\u0013\u0006:xq3?\u001d<xS+\u00108\u001eXkn\u000f\t>A[2\u001f#\n2d~Z$\u0005Oj\u0000K\u001e\u0019x`2\u0015\u0011%\u007f|\u001c'! R{\u000e\u0018D(c;\u001e=!9Rg*\u001f\u0000:WJ=3\u0001~\u007f}/$@8'~9$I\u001a{D\u0019':}E}m\u000b\u0019\u001atl\u0015-\t\u001cNX\b\u0013>.}S)3\u001f\u001cbZ<\b\u0003z!G\u0018\u0017=",
         "\u001cD{8e\u000b\u001cDldi\u0004\u0006\u000flzi\u0011\u0001~>$1Q",
         "\u001e:5{\u0006\u007f\u00103rs\u0001d]2?2\r{):HT=q*\u001aMr-r$\u000eMX$I\u0007+('\u0006$C\u0007}s\u0002$!\u001c]\"5I\"1m/\u0006b!=iB;b\u0019\u0010BT\u0018G'(nb\u0018$\u0018gQu+ 7\u001d]t[V\u001e\u0011.N\u0002F lQu-@G\u0006oN-@F\u0011pY\u001d",
         "\nW\u0016\u0002W\u001c\nW\u0001^[\u0013\u0010\u001c\u0001@[\u0006\u0017mS\u001f\nA",
         "l\u000exEg\u0012l\u000eo\u0019k\u001dvEo\u0007k\bq4=\\3B",
         "JN:d\u0012>JN-8\u001e1P\u0005-&\u001e$Wt\u007fxFe",
         "\u0000?_q51\u0000?H-9>\u001atH39+\u001d\u0005\u001dgnj",
         "qDI\u0007I)\u007fM\u000e\u000fN22LCNe2Qn\u0001.c\u0011_q5\u0019h\u0005\u007fu=^n6KD^!c\u0004x\u0012\u0003\u0012t)JR\r#f3Yy\u0016\u001fZ+NL\u0015<i\u0017z\u0012\r\u001c\u0010~]p6$l\u0005Xs0-YpJ\u0010\u000f3m\u0012rRT\rS-QW7]J\u007fP\u0012^\u0001B\u0017XM\u0006\fT",
         "v\u001d>Ft^v\u001d)\u001axQlV)\u0004xDk'}^(",
         void.class,
         "\u007fbPn(?\u007fbG2$0e)G,$%bX\u0017ypo",
         " w,*%\u0018 w;v)\u0017:<;h)\u0002=Mk=~D",
         "1~Yh\u0004\u000f1~N4\b\u0000+5N*\b\u0015,D\u001fuPB<wL5\u001a9m/\u001d",
         "\tTTN( \tTC\u0012$/\u0013\u001fC\f$:\u0014n\u0012Spy",
         "r[\u0002>\u001a\u0014r[\u0015b\u0016\u001bh\u0010\u0015|\u0016\u000eoaD#@I",
         "KbW\u0001_gKb@]ShQ)@CS}VX\u0011\u001c\n<",
         "otG;W\u001ba}\u00003P\u0000,|MrQ\u0003zfQf\f.iY\u001a8{\u0004z}\u001f.\n\u0006v)\n\u0015p;xP,\u001fJ1a}\u000f/G\u0016@s1aWEa~\u0006<]\u001as!\u0004\u0013|E0|(:z\u001a3z/bu\u0015R\u007f\u001c%L\u0003MY+\u0014U>cDY\"\f<3(\u001b3D#zk\u0002\u001aM",
         "{Q\u001fyGL{Q\b%KCa\u001a\b;KVfkXn\u001c\u0013",
         "P\u00068*p<N\u000e\"e8<T\u0004:\"1'\u00147<.: Y\u0006:.",
         ",j\u001fuq<\"cX}v'ob\u0015<]\u00106JTtSe\u000ebt+t\u0014.k`~VkwHUsa\u000238Fl-=#|YNQ\u0016\u000fiW_Z\u001c\u00038DrZ\u001c\u0019KVry\u00002ne_Y\u0004\u0004xX U\u001a\u0010mZYRdshYN.\n5_{t\u007f5uZ\u0006UT6\u00156tUY",
         "\u0016\u001b`A\"^\u0016\u001bw\u001d.Q\fPw\u0003.D\u000b!\"\\~",
         "\u001c\u0016q%w!\u001c\u0016fy{.\u0006]fg{;\u0001,73+p",
         "ma%\u0017=\u0016ma2K1\u0019w*2U1\fp[f\bgM",
         "RL\u000eU\u001c;RL\u0019\t\u00104H\u0007\u0019\u0017\u0010!OvIJD",
         "#LY' I-E\u001e/'R`DSn\u0010\u0010\u0017\u00104\r\u007f\u0010,}F\b\u007f\u0015(D=/$K\u0006z\u0007&\u0003l\u0005H\u0018\"p~\"N\u0016~\u0003k~X=\u0005+J>[\u001c\u001c\u001bm#s\u0007>&w\u0007}\u0003\u0002+G8c&\u00183E?^2\u0019 v-}?\u0018\u001f\u0016$\u001d4\u001f|\u0015;jD01d{\u001d20\b",
         "9#>=\u000f\"9#)a\u0003-#h)\u007f\u00038$\u0019{%W|",
         "rBd{b\u0017|K#se\f1Jn2L:j\u0017>To)pd\u000b~m\u0015V`<]a\u0015GU{`y\b*\u00142R~3(a\u000ezY xP&As\u0019Q]\u001b_|\u0015pT\u000et}\u0012Zf\u0006gQ\u0015Qs;Q{\u0013m\u0016=U\u007fMwV\"P3\u001fWa\u001fPi\u0015Rc\fo@\u001cpk\u0005Ed\\r\u0003nBC!|}\u007fx_\u0016vO!wc\u0011ja\u0013Gf<ms,\"n\r-c\tG\u007f<qW+f|9\\@\u0007g8\u0011kR\u0010&~IhD\u0010/\\\u0015Rd\u0013\\;+k\u0010?\u007f\\\u001azh\u0019oZ Nu'Xh\u0013ET\u0007yZ\fLA<e<OQe#[",
         "T\f\u00103G#Z\u0005W;@8\u0017\u0004\u001azi\u000eLYJ\u001cJ\u001dV*\u007f6H!p.H\u0015D!a\u001b\u000f(\\<\fZF\u001a[\u0007\u000e/z2|\u0014^\u001eR\tV-w\u0013o\u0017Y!V\u001az<X&|(r/t!w=O\u0019^'KXI\u001dZyQ\u0018V\u0018\u0016+q/k\u0018L!t-x'e(V%q\rA",
         "%\u0006:fMl+\u000f}nJwf\u000e0/u3\u0012\u000fz^\u001dF\u001cWVR|t\u000b\u0016DRnP-0dcu:\"\u0001LbWv$\u0004Fhgdx\bbr\u0013T\t\u0000z:b5*%\\MHf\u0005-mLC{\u001d\u0000~JWQ\u0002\u0015NJGk+3~YLn)\u001a|zmT\u00194n}jpq*LXk",
         "*\u0000h`1\f*\u0000\u007f<=\u00030K\u007f\"=\u00167:.}e",
         ">=w\r\u007fD040\u0005x_}5}Dna\u001f\u0013\u0003\toM\"j\u0011\u0012!fk\f\t8]A+\u001f<0x\u001b\u00151 #Wf\u0017-\u0012\u0010p`7)\u0003TeZ\u0004\u0010\u0014:gd':#\u000b@_$.\u00012Z\u001b\u001dm\u001d\u0016QB1\u001a3\u0001XQ<:\u0013(oo&\u001b-\tQ]\u0018\u0011:5EH9\u000f \"b",
         "\u0006kT;4B\bb\u001333YEc^r\u001e\\\u001cZ\u0018/\u0019u\u0003y\u0015\f7I\u0012i\u001dn)FSh\u0002\u00007X-d8\u001e\u001fk\u001eC;\u0006\n^#\\I;*\u001bY?J!7\u001b\u0018b\u000f&nN\u0012j\u0002/)F\tk\u0013&>g\tf\u000fa?h\u0003DB\u000f6\u001e&f\u0013\u001am\u0014\u001ee?'\u0015|\n>/?\u001a",
         "y\u001cH`Lry\u001c_<@}cW_\"@hd&\u000fx\u0010+",
         "S\u0015\\x\b\u001fM\u001dF7k\u000bI",
         "\u0010Uo[g;\u000e]u\u0014\n!\u0016X|Y='\u0015Z",
         "*\t\u0005HsQ$\u0000B@tJi\u0001\u000f\u0001Q_0XeToF\u001fTz\u0012s\t\n\u0014M\u0010_M\"\u001c]T-{\u0012\u001a}IB\n\u0012:rKhF\u001e \u001cm^o\u0011\u001cZ\\R\\,/X\u0013Rt\u0017+zO\"t.\u0007qj-z=^sD[Z\u000e\\xAwG>\u001drn\\N5\"MSp\f1\u0002jNS",
         "'9t-;p56srGhut\"\u0007<7\u0018\t\u000f\b9d\u001a >\u0002\nF\u000b\u0004s)6\\b(29:6(\u0007\u0011\u0010\u000bk0\u001c#\u0004x3>)1\u0013\u001fJ\u00014=<)c3(\u001dy\u0005]\u0016`\u007f871:e\u0010?\u0001C\u0010g)\u001d\u0018G\u001f5r~|78:0.\u0001}g8-{!f\u001b5\u000fB-5><=2$s5dO",
         "-)q|\u001d\u0011w+/u \u0014-*AuD\b&V\"%J\u0016z*.|\u0019\tK",
         "9!X\t\\\n*6R\u0017\"\u001583@\u000bN'et\u0019R\"L-sO\u000bK\u000b3?\u0011l\u001b\u00109p\u001b\u0011A\u0019ms_l",
         "L`i\u000f9n\u0015piI[0Fv3\u00107\u0002\u0016:kJ[oLz6\u00157-\u0014nbw",
         "\u0000[</I(\u0010\b6ky-\u0002N=s\u0015\u001fQ\u000bd.y(^R<(\u0013(\u0005Qg\u0014\u0006(\bM2pG7PJ]",
         "l\u001c\u001e@e\u0014jFY\"~\u0004}Xd\u001bs\t}I\\C}U\u007f$",
         "?7V\u00180%, \\\u0006N:>%N\u001a\"\bif\u001fMu_>9\u0017\u001366.iNDN",
         "~[Z\u0016uSp\u0016\tP\t\u0005\"KeWb\f>J]\u000flP<'_\ty\t,K\u001dQm]N",
         "C_I|NQ\u0018\u000f\u0017*\u007f]F\u0019b \u0003G|\u0002f%\u0018U\\e\u0015x\u0015_\u0011\u0019\u0019!F@ \u0006\u0015;\rY\u0019\nAy\u0013<",
         "\u0002\u0018\u0000,7}IK^ j\u001e^J\u0019/hrl\u001eZp?$;@\u000fuw|\u0000\u0019\u001fu1\u001e",
         "w\u0012k\u0005\u0014&#\tvGq~!\u0011dR\u001dLuU?\fqqt\n`G\u0001x2\u000185\u001b#+\tvE\u0012e Q\u0004_I|(\u001ftV\u000fwpm?J\u001e+)PkQ\u0003iL",
         "a\u0007H\u0017X%)\u0013\u0011PZU$\u0005\u000bS'i T\u001fHN.>\u0018A/\u001a0?\u0001\u001dPK*2\u0011p\u0016Gi\"\u0001\u0010P\u001f;)Qp",
         "mj'\u0011oD+?:\u0005\u0001Nzz\u0014+P@\u0004k.7gJ65!\u000b`V\u0018\u0007\u0011\u000eMQ\n8t\u0006|\u0011\u001a\u001d\u0011\u0017MM.?0\u0014H`9\u00131P`W+\u0004p\u00168T=\u0004y4dn\u001d\u0007\nSZWi+)4kF\u0011\r92Qr\f3\u000e\u0000by-\u0013/2}p8(3T>m\u001c7\rk:T9f-VnO$$HP~Df3u\u0004eY$Vt\u0013=D1?3\rq\u001aVot\u0001lK':v\t}WVl/\u001bdI:.w\u000f0+",
         "%S{pYw!K|y5o`ZhsIif7s\"OlaJux\b\u000e",
         "t\u0002k-P\u0002zO8k,T(\u0012\u001d1H=}\u001cl9RZ}\u000f(0N=~\u0019$0NQ<A0d,",
         "#\\nUK\t$ZbU{\u0017 \u001b>B\u0017%t]n\u001eAr#\u001f=\\\u0019I6\u0002`L{",
         "b\u00149X/%rG3\u001c\u001f `\u00018\u0004s\u00126Fe\\&E6\u00027Szxb\u0019*\u0011\u001f",
         "d\u0013ID4\u00185\tDTY\u00024\nNJ50cH\u0014\u0014ig%IWW0\u00045K\u0011SY[!JAJ0\u001c?\u0006\u001f-$\n#\r\\B&\u0016$\t.",
         "\u0016j<E[\u001dP?!Q5\u0017\u0001z\u000f\u007fd\u0019\u007fk5cS\u0013M5:_T\u000fc\u0007\nZy\bq8oRHHa\u001d\nCy\u0014U?+@|9B\u0013*\u0004T\u000eP\u0004kB\f\rF\u0004b`P7f\u0007\u0011\u0007n\u000e\u0012+2`_\u001fj\r\"fe+w3\u0015TV V\u00134fI)C((\u0000\n4g7\u0016?\u000e\rBf6\u0002Z\u0016_$S\\\b\b_3jP\\JAV(NGHC<>OL\u0017-",
         ")\u0019\u0000PtBq\u001b\u0016St'u\u001d\u0000_#KGLE\u0000y\u001c\u0010I\u0017_4J(\u0011\u0019\u00036'",
         ";\u0006B\u000b\u0004O+UHO4J9\u0013CWXxhR\u0018\n\t/4^CQ\bE4\u0005@\n4El\bGBDL*\u0003\u001f0",
         "Q0X*8#\u0017eE>V)F w\u001f5/Toxm1*\u0006sj\u001a\u000er72R\"2\u0013ZLe\u001am5\u0005ol\u000e,v\nb~\u001d\u0004> bZ:-\u001c\u0013of\u001a,\u001eQT\u00062\u001bu\nBY\u0017n7)`E\u0019/|SqP\u0010\u001a#&6Kk4\u0002\u001bn\\:\u00120\u0000wu>\u0007=\u000bmPPku\u0000o\u0006,g,Sp7`*s\u0012p\bng T\f",
         "Qs(\u0006eeBd\"\u0018\u001bzPa0\u0004wH\u0006$n[&\u001f\u0000$:\u0000*c\f}i\u001f\u001b",
         "[<}\u00014>\u001f9xYvO\u0007(h\u001f\u001c,\\D\u0007W\u0010\u0017\b}$7\u001253\\\u001e\u0002,\u0014.v(\tsu)B-[\u0010(2{$\r\u000049\\\u0005(400d\u0019\"\f5:A-\u000e\u000b(\u001d{\r\u0007\u0002>\u0018?\u0000<\u0001\u0016-u\u007f(\u0003\u000e>o)\u000264RFz \u0017s$i\u0014\u0002\u001e~\t^+>Ls\u001a8+\u0000%4\u0004tugqv\bgu\u001b}/[xD]+?\u0007f(\u001fs+S\u0004",
         "\u0012\\9]Qq\u0001K3C/n\u0013N!_C\\E\u000b\u007f\u0000\u0010\u000bC\u000b+[\u001ewORxD/",
         "\u000e\u0017^zV\u001bP\u0011\u0003x_*RW\u0010\u0003Trw\u001a@?oST4|2FuT\u001b\\'B\u0011Y@w\t\u001apo;\u0004\u000fg\u0010S\u001a]#fem2\\rII\u000eGY\u001eJJO\u0012R~{XeBr;YOx\u001fz\r\u001eZQ\u0011}\u0001GTq>\u0002.^E\b\u000bf:|PV\u0019\f\u0018duz\u0012M\u0019&\u0013ZGA<AEV\u000b\r9&",
         "Y*)3\u000e\u0011Z%yu\\u\u00058o\u0014\u007f$\u000bF~.c\u0013\u0001t !_\u0014\u001dZ\u0012\u0011Z9\u001aH-tR\bZX\b\u0011C9\u0006l*0@<+{\u00061\u0004\u0014\u001ci\u0011pBL\u001f\u007f\u0011y`\u0010%_\u0012\n\u0007.\u001c+>)`\u001f\rS\u00189f%9N&\u000eT\u00162o\u0006/f\t;z=3\u0000J&^\"\r?K\u000f~--VM\u000b.rH\u0005\u0012\u0010q!$GJ\u0004%C",
         "l(e\n\u001a\\<,+CAb0~'\u0012\u001f\u000e\u0002*dMHYU*`\f\u001a['n&\u000bB]U",
         "5\u0010;_/\u007f(\u001a6G\u0012v4\f(G\u007fw%\u0014.AOk/\u000e.DtV-\u001a$;s56\n4Fuoqht\u0002xn}\u0014x[+qL\u0012&_}d&\u0001%\u0000#\r",
         "\u001b\u000e\u0016\"\tO\u000b]\u001cf9J\u0019\u001b\u0017~UxJWG&\t/N\u0000\u0007|[C\fX\u0013(9",
         "\u0001\bv\u0002\u0013\u0014G]k\u0016}\u001e\u0016\u0018E8,\u0010h\t\u007f$\u001b\u001aZWp\u0018\u001c\u0006te@\u001d1\u0001fZ%\u0015\u0000Av\u007f@\u00041\u001dB]a\u000740Uq`C\u001c\u0007Gf!\u0005D\u0004Qf('\u0018>qe[@&\u0007\u0005Ix'\u0017\u0016}oh!-\"`Q_\u0013\u001e)Aq~!\u0001 TJbGB=pU\\xF\u0004U\u0004|E\u0012\u001fHF\u0019C\u0002\u0014\nQ$\u0017\u0019\tH4#\u001f\r\u001eXXaG\u0019J:",
         "P\"w\u0004\u0018U\u0016wj\u0010v_G2D>'Q9#~\"\u0010[\u000b}q\u001e\u0017G%OA\u001b:@7p$\u0013\u000b\u0000'UA\u0002:\\\u0013w`\u0001?q\u0004[aE\u0017F\u0016L \u0003OE\u0000L)!\u0013\u007f OZF-FTcy!\u001cW,Ei'&c1{^\u0015\u0015h\u0010[\u007f'\na\u0005`cAI|!\u007f]~ME\u0004.}C\u0019^\u0019l\u0018\u0015F\u0000\u0002#sOF\u0003\u0002\u001erF\u0011^\u0019n{\u0000\u001a\u0006k",
         "S\f2q9+G\u001e'x\u0000&L\u00040Ra>P>8Tg?A\u00062\u0018yzM\u000f=%1)MR_r8%O\u0010/{~.\u0017b",
         "\u0012\u0014o\"@\u001e\u0004\u0015d}.\u001a\b\u0001auTtPUv!\u0017\u0016T\u000eag^t\u0012\u0014o\"@\u001e\u0004\u0015d}.",
         "\u001e]\u0004\u0000?\b\b\\\u000f_Q\u001e\u0002h\u0017A-bUPIB-][\u001d\u001a\u0004Q",
         "\u001a =\u000b\u000fV\u0019r \u0016\u0019-Fu0\u000b\u0010At#vTF-\u001a!/\u001a\u001a@Hd'\u0006\u0019-",
         ">p\u0004\u0013fpntJZ=Nb&F\u000bc\"Pr\u0005T4v\u0007r\u0006\u0001i.v'\u0004\tx2\u0007",
         "}\r:VH>?Ti\u0017\\\u000f:\u00055\u0011JtDU3TKq#U \u0010BmD",
         ">\u0005Ql<;xPLxR1)\u0015Gm30i~_{\u0010*@uzk6$iszx\u000b\u0013W\t\u0003F\u0018\u0016|kt|>\n}xY&l\bIrYh)\u0014xgrX\u001ce_]`S\u001e\u000f?guH0&]Zeu\u001fi}Yz*\u00003y{P/\u001e\u000f{}pG\u0012\u001eCD\u007fF8;gSW\u0016n,9VY\u007f)2u\b>,5$`[Rnm049",
         "\u0005[|knBD\n>5`|Y\u001cl=\n2`\\,\u001bk\u0013cy \u001baL~u\u0019\u000f\f>uW%2(\u0018M_\tb\u0019\u0003d\b0\f\u000f\u001b\u007fW\u001an!EFJ~\u0018:&Cs+)-\u001a\u0006T\u001f,.E^b\u0011j1EMz8\u0019\u001b>\u0007P;\u001d+<wm8\u001f\f#\u007f\u0000{\nk\u0017A\n\r\u001bPEWN;?,\u001aAB*,PF[@%0<\u0004\u0003TqR",
         "J|j+nsD19m\u0012+\u0014\u0000l8r<\u0017846.>z9>3b!Ba0o`LCk5#\u007ft\u001bei!\u0012|\u0006?-/-rKlkS",
         "m\u0018!86:dU`wL:%DfG\u0017dr:6t\u001e=1V\u000bT=\u001b@\u000b\u0002mp\u001eE8?2\u0015:H\u0007#O6\u0003C\u0017 `s%x\n4T1\u0010L9cwv2e+kL\u000f\rd$cK\u000e CQ%M1\u0004@7>M\u0014\rf\f\u00193\f\u00141Y\u001fV\u0002\u0016j!)P\u0012\u001533a\tqfc\u000bju}?0\u0014[l|bw\u0013>r+3wh",
         "\\S\u007f\u001c|\u0018]Sk\u0000M\u001d\u001b\u001a_.-:XTP\nw\u0018f\u0006C_.*Sqx\u001eq\u001e\r\nq\"\u0001?miV814\u0007{&Y.A\u0007QU%*;K\u000eG\u000e2\u0017H\u000e@\u0001\n\u0002s}'\u001f\u0007\u0019\tSvY3<oH|\u00077#{\u000bw<!=\u0006RH<\r$mm^>\n<q]^eq\u0000\u000bY}\f6\u001eG\u0007\u001aU1GOJ%[|\u0014\t6",
         "(xs{H\u0016j! :\\'pbU$_[`\u0019\"&WBsu`~C\u0016\u0011",
         "@Lc-q0\u0011Vn=\u001c*\u0010Ud#p\u0018F\u0010;|-OGNt!~#\u0005\u0016`u\u001c",
         "62\u001aN\u000b\u00157 X\u0005v\b&7\u0004\u0013\u001a:rs[Ov\u0010&1\u001f\u0006\u0019\u0012:6\u001bt",
         "G;4i\u0017\u0003Td8jgZ[w?k\u000bh\t:e0g\u0002Sl6a\u0018SIa&\f\u0004\u0002Ly:5\bV\u000eg_",
         "r\"JizI( \u0014`GWy#Is<@^,Xd<-)dNjvQ%=\u001duG\u0010-7G8;\u001ctdX\t",
         "9j]\u0010accc\t\u0013%\u001eegMO=rW3\f\u0010d/\u00000V_?|lr\u000eKk\u001e",
         "{(e}\u000eohwi~~6gdn\u007f\u0012\u00045)3!~no\u007fgu\u0001?urw\u0018D4z}lt\u0006ln)\u000e",
         "zZ\u0017\u0000D!+@\u001a\u0010);*C\u0010\u000eE\t~\u0006NT\u0015^xP\u001a\n\u00184}T\u000fQ)a5\u0003\fRW yVMi",
         "/{b\f8<{h6\u000eg[s9w<\u0017\n}Gf\u0006\u000b=wu8\t7:k[\n92\u0017lI5\\:&,Y\u00109+\u0017pm2\u0018(\u0012]z\u001e\u0019l:jh\tX*bi~\tQ\b>S^\n\"o\u0000j*&\u0001\b1{R\u0000\u0011\u000e\u000bOO>&<8Dn\u001e\u0007\u000e'M{%\u001bhdP_:%Wb{)&\u001f04wej\u001aWb-+#\u0002i2)ejYW",
         "_c-\u00047\u001c[41MX\u0001Sx=S43\u0003:l\fX\u0005Ov-J'TDb14",
         "\u0007&Wdby\u0017u] R|\u00053V8>NVw\u000bnRyY/Wc8y\u0002,\f_h~\u0018*T3*&\f~6",
         "C]\u0015zW\u001d\u0007\u0002\u0016/Tb\u001f^\u0006\"W\u000e-\nE}\u0000Yz\nA<R[\bN\u0007;\n]z",
         "u\"\u00040\u000fm4=\\7`lg>\u0003(\f^7\u007f\\\u007f`43(\u0000~\u001c8j{\u001fO",
         "uS*r\u0014\u0010mOb|w\f&\u001b\u0006Q&\u0002X\n<M\u0011\bjT3q\u0016\u0014Df\u0003t;\u0013VYf|\nSF|\u0003m;\u000fr^\"n>\"er#*\u0016\u0015weblN\u0016aekN\u0012,Af\u0018),\u00155J;N\u001d\u0004Ml+H'0PR\u001cz\u0014;qr=H\u000b2dI!.H/@V\u001f\u0011\u001a\t3Y\"x\nYj\u000eZ`G\u0002oGfs\u0018\u000el7g(\u001d\n;KkqN\u0015\n",
         "\tH\"8:oO\u001d?,Te\u001eX\u0011\u0002\u0005k`I+\u001e2aR\u0017$\"5}|%\u0014'\u0018zn\u001aq/):~?\u0014>\u0018fJ\u001d5=\u001dK]14y5|O&u?m\u007fY&|\u001d1Ey%\u000fz\u000f|\r\t,\u001d>mu/<\u001b\u0004Yh\u0011\u000b)7RI1*\u001b([\\\n6}kFx\u0015\bBo\u007f]D(\u007f;d@\u0006M{0iX\u00184\u007f(nQtw%$eP\u00185}012",
         "\u001d/%Ae\u0015Z1i\u001f\u0002\u0019L+yIn+\u0018o!\u001e<|\u001cnsM3\u0000\u00107 R\u0002@YkvIk\u0007G'(.",
         "\r:I\u0015\u0019:\\ D\u0005t ]#N\u001b\u0018\u0012\fb\u0012CHE\n8^\u0019\u0016)H`JMt",
         "=zU\u0006Cn{/H\u0012-d*jJAtA:\u0002\u0001\u001cKlwwC\u0011tnZ<X#jpj\u0004|?RBM\u001ex=B\\wvb=kAJ>XE|E>\u001c\u0005%\\[g:w.D;W?\u007f'\u001cCZ}\n\u0018\u0015`c:\u0006\u0002Wd<|v\u0018jkZ7\u000b\u001ad][\u007fX\u0007@=J\tA|Jk<>XG\u0013{<x:FJqc$V\u0004\u0012e7F\u0007EGb7:\u000b\u001c\u0014}\u00068[GB}{*T@\u001d\u0001",
         ")t.\bWh,x|\u0006\u0001\u0013B\u00009==r{+\"Q6.):\u00013(,I\u001d&\b\u0017v(y\u0001\u000b\u001eb(\u001d\u0001V\fZK5\u001f<QlI\r\f\u0005\u0007nt\u0006\u007f\u0006P]}\n&#\u0016_j\u001d.10Kk\u001b\u0011]&Wu\u0004~\u000e\u0016a~x\u0002\u000b1CV*x=7S{\u000e\u0006\u001cUS`$\r,lj(\",\u000eQ\"{\"qlQ*z'p\u0010]s)8A",
         "\u001foT:Q^[0WoR!ClGbQMq8\u0004=\u0006\u001d&:Dm\u0006D\u001bn_pD!",
         "<+\u0010(C\u0003{5\\v$\u000fm/L H=9k\u0014x\u0018j<+\u0010(C\u0003{5\\v$",
         "K\u000eV\u0006ao\u001f\u0015KD\u00047\u001d\rYQh\u0005JM\b\u000b?RIO\u0004U>b@AZUkRK\u000eV\u0006ao\u001f\u0015KD\u0004",
         ")k\u007fS=j'&,\u0015A2w\u0017y@!%t/!N}'\u0019.+K18!v%\u00173U | [,mxr|YAlrw0Fy4|+2+x>yg-\u0013 0%e@\u0012*5izxJ$ik\u0017y@!%t/!N}'\u0019'<\u00149)&)qG\u007fU",
         "!l]\u000e\u0001Pae]UaT} BP\rf g\u0018\u000fa\rh`MP\bJv,\u00137\\Tw5OH\rNz%\"",
         "uE?\u0005Tx2[s[3t$Ac\r_Fp\u00059T\u000f\u0011t\u0004i\t\u0002mx]:\u00163",
         "j):\u0010*&;37\u0000G<:0=\u001e+\u000em}gH~Ym+-\u001c%5/s9HG",
         "\u001e\u0010tB\u000fx\u0010]'\u0004s&R\u00011S\u000f Tl*\u0002\t%S\u0011,XNG",
         "o7\":i\n57!:T\u0004i{x486:; hoa?xwc1\\kcj!T",
         "_M\u0006\u001d\bi\u000bV\u001b_m1\tN\tJ\u0001\u0003]\nS\u0017mo\u001b]YHP;\u0000@\u001b-\u0007l\u0003V\u001b]\u000e*\b\u000ei",
         "\u001fZ\u0017%JP\u0016\u000b\u0003{^oC\u0006\u000e|K\u0003qQK#\u0017W&VKvO^ZZ\u0012%Po\u001bR\u0018\u007f\u001d\u0013\u0017\u000bK`,VO\u0000\u0011!R\u000f\u0016W\u000b~,",
         "-]\u0012)~$|G\u001f9\u0013>}D\u0015'\u007f\f*\u0006Ox/[.W\u001f.v2(SOq\u0013",
         "U\u0006tY\u0011\u0001M\u001a<Wr\u001d\u0006N~K\u0015\u0004f:AH0 P?BdHEs8{S,\ts\u000e{{-\u0017@\u000eXx\fDF(es8(Q\u0002?k\n\u0013E,k^\u000e\u0006h\u0002aCO\u0002l\u001e9\u0001\u000fBV:>e\n5R\u0019>u6\u0003@\u001eaW\u001c2n\u000bY\u00007)\u0017]iA\u001f\u0016[/V:\u001f\u0018\u0013\f|S\u000fHJ[\u0004J\u0011\u001bH\u001fgD\u0016\u0012Kb>]\u0002\u001dH\u000e|\u0005\u0016I*",
         "\u000b\\.%\"'\u0005\u0011}c^\u007fU (6>hV\u0018p8bj;\u0019z=.u\u0003Ata,\u0018\u0002Kq-3 ZE-/^!P@a0fy^\u001cc]gs[P|e?}\u0007R\u0011m\"'C\\.cot\u0005 ",
         "O\u0002_F\u00161IX\u0018$\u000b%U|HT\u0017L\u0014]UA\t V\u0005A\u0015k",
         "#w\u001a\u0000b3!k\u001d\u0004\u001093f\u0000\u001c|\u000bg#YC\u0010f9j\u0005\u0019|$a~Q{",
         "_N\u0005]q\u0018\u000fJK\u0014*&\u0003\u0018GEtJ1L\u0004\u001a,\u0019fIC\u0019|A\u000f\u000e]U\"&",
         "\u0017\n\u0011`P\"\u0007Y\u001b$`'\u0015\u001f\u0010<\f\u0015BXKaYB\u0012[\u0017?\u00122\u001b\u001d\u001cg`",
         "Ys\u001e^<1\u0001p\u0016\\:L\u0005=]\u007fep\u001aO\rs\u0006s2*:C14\u0006K*\u0002\u0007\u0013#O<\u0000\u0001\u000b<\\H`\u001a)\u001e|\fv\u0007+*m#u6<!AK\u0007\u000fw&[\u001aQ1&<.-X\u0011v:/\b|n\n.K\fF\u0001\u0016:l\u001fv\u001e1ZwA\u007f/-]o\u0000~c<>C\u000f}_qY{\u0012\u000b#}\u0000(\r:fu\u0003`\u001cW40\u000b|\u001f:",
         "\u007f$\tYH\u007f.>\u0004I%e/=\u000eWIWx~^\r\u001f\u0000|.\u0004^@iz*T\u0001%:%1\u000bRIx}%_0",
         "T\u0018;m+P\u0005\u00026}FJ\u0004\u0001<c*xSCf={/S\u001a,a$C\u0011B85F",
         "\u0005\u0007,u\" \u000bJ\u007f3^tR\u001dod?yN{*f>oXCrhbm5At};}Y\u0003,io\u001f",
         "7uf+e}$bl5\u001bb6g~)wPk $v\u001b;#'q)r|=k/N&b<rs1wx1b\u001e",
         "M.\u0002dH\n\u0017,\\mu\u0014F/\u0001~\u000e\u0003+lUn\u0016_W`\f=\tn\u0016h\u0006gD\u0012\u001a1Uxu",
         "\u0015,W\u0016h,\u0006s[\u0015\u0018u\t`\\\u0014tG[-\u0002K\u0018*\u0003lY\u0011th[x\rs",
         "/\u0015\u0018dp\u0018?F\u0012 @\u001d-\u0000\u00198,/}CF`@\n?L\u0000 &\u001f8\u001a\u0019_z\u001f0\u0019\u001b38G$My",
         "7#\"^q\u007f(%\"\n\nh+!2\u0006fZ{`m\\\ni}:;\u001aoq$,+a74,>c\u001d;m\u007f!R",
         "BX#+~IQO)5\u0000VCJ;)ld\u0017\tdr:3\u0017\f>0cR@V4+;3\u0017\re6b\rG\t+\u007f93",
         "t\u0005>[Y12P#O7;c\u0015+PP\"\u0003a\u0014Su\u00065d\u0017\u007f\rc\u0016c.Hi/\u0016U.`h1%U\rcIb#s0h}\u000e4YjpO5 w>EK \rY4X\n$\tEl\u001aJd3ak~O\u00137Bkns%%E4LY\u0014\u000bP\f\u001br\u000fr\u0006<ZZ0>t\u0003!Fn$\\!\u001dU1(_Q\u001cR9&T.MH469kFG;-U)\u001eSoOSiFS,?Z/M\u000b^",
         "1M}zM\u0015aC,|+\u00010IEq\u0013\u00035]5xU\bm//#L\u0000#_&eGXQE}|O\u0016!L;w\u0017d",
         "6uF*(5goK:E/flA$)\u001d1.\u001by}Jw/X9,)g-\u001e=Evs,N$,1m`\u0010C8'qkS,:;vo!",
         ".H3_5l>\u0018j\bM`.TjV!Ry\u00193\u000er\u0005-\u0013:A}~*\u00156AM",
         "+\u001b\u0001PI4 \u001a\u0003K/0mM?Kw<\f//z\u00101/\u00055@m8-\u0018^Ej\u0013\u0007=\u001f]m;\u0004\u0002\fzJh$\"\t\u0002\u0010j\u0005'#\u0004ud\u000eP*bu\u0013\u001c\\\u001fVvl\u0002<\u0010Tci\u001b\u001d-dc$!9\u0011{\u0016?\u001b>Vpl.\n\u0007QDF%!\u0002\u0004IH\u001c\u0007\u0003\u0015;Kn&\b\u0014^S70\u0018o\u0006\u0016?\"P\u0013\nOl=a\u0004\u000b\u0015<|\n^\u000b\u0016<A",
         "*\u007fW(5Z?b\n8W\u0001-|T\u001a0\r)\u0007\th=\u0002u{\u00051n\u001dD",
         "ku\u0002b>pgt\u0001x\\j`g\u0013c0X0+I5\\d=!\u001a97>=\"\u001a\u0004",
         "=GPg\u000e`{\u0012Ms`j*WV]\u001b4[&^S)}M\u0004B\u007fPJg\u0004cM\u001aDy%Cy\u0004h76}D\u001aJaE\u000e\"!j[\u001c]Z[T^&By_^b\u0006_o/w;K{'\u001fFz\u0000E]+@: Gb.wh\u0011Z\u007f.MB8sA\u0002A7\u0007g-\u0003}W!\u000f\u001d[piKZ \u000fkt\t? YeeJC,\u00006z{\u0005z\u0010jd\u0017G\"\u0004>\u0006",
         "EO\u0011vV\u001f\u0002Q](1\u0013\u0014KM~]!E\u0006\u0013\"\u0001v@\u000b_gCGEP\u0017t@vEO\u0011vV\u001f\u0002Q](1",
         "xG\u0011EU\nsF\u0013^3\u000e>\u0011\u0005_T\u0017^e:\\q3h`9p\tVKg\u0000Gm\u001aKQ\u0000ol\u0004xQ#lMW~w\u001egy;i]D\u007fK\u0000}s\u0010JO\u0015P]\u001aW\u000e\u0011TAB\u0015NQneEqK&jFEaw\u0010xA\u001aC]!VT\"\u0014v:/\u0002\u0012U^\u0005cp-.\b\u0014}\r\u001a\u0013\\\u000f`O\u007fE\u0003Q{\u0000\u0014\u001f\u0003R{=DQ\\[w\u0000\u0010JA\u0019\u0012",
         "cH&\u0002{|:X&D\u0019\"i^|\u001du\u00109\u0012&K\u0019,4\u0018uGrv4\u001buz",
         "k\u001b\b\td\u0013x\f\u0002\u0017\u001a\fj\t\u0010\u000bv>=DKQ\u001aP6\u0010I\n%Yg\u0004\u0017\u001e\u001a",
         "Z\\#Y}\"EZ#\r\u00065F^3\u0001j\u0007\u0016\u001flX\u00064\u0010E:\u001dc,IS*f<7[G1\n~oO\u0013S",
         "\u007f\nQi\u007fYb\u0004S(@\u001ax\u001cNp%a~\tGv)\u000bm\n\u0018(@[c\u0016F{,\u0019;\u0002\u0012\u0019;\u0010v\\Ms-\u0011}\u0003#",
         "n\"9l%\u000f~q3(\u0015\nl780y8;pcn*oks?3g\u001fb54k\u0015",
         "q{Ro.)(\"\u0005uqW-\u007fElt;\u001f+\u00036*kH+Xg)8yi\u00014h,H",
         "<.{\u0004\u007f:m4v\u0014\u0012 l7|\n~\u0012;u&T.E}te\u0017{&mv#\u0013\u0012yyws\n{>g;-mqx{9yT},9'\u001c",
         "\t`+[U/O56O;%\u001ep;eA<^\u0007tSW\u0011H9\u001fyZzr\u0018 @\u00000nd\u001c~\u0000,\\\u0004\u001dax\u0002V\"\u0005Qq\u0012`\"!Cg\u0002y -Aq~r'}fv-\b\u0005>\\F*B\u0007~Cd=s5}a}#Y0\rN\u0001pT-\u001b\u0019y\u0019`\u0017(kv\u0004i\u000e\u0005!\u0006yX?u]\n \u000b DH\u0006zNc*]C:P\\",
         "\u000eB^(s:\u001e\u0011TlC?\fW_t/\r\\\u0014\u0002*C9\\QMvz5\b\u0013S\u0013",
         "\u0019[v'sYZPm.7bE\\o)/\u000ew\r)tpY \bz5'REPx#$R "
      };
      i = var46;
      String[] var47 = new String[191];
      var47[3] = "java/lang/Boolean";
      var47[7] = "java/lang/Integer";
      var47[15] = "java/lang/Double";
      var47[29] = "java/lang/Float";
      var47[37] = "java/lang/Long";
      var47[54] = "java/lang/Void";
      j = var47;
      Block var27 = Blocks.GILDED_BLACKSTONE;
      Block var26 = Blocks.POLISHED_BLACKSTONE_BRICKS;
      Block var25 = Blocks.BLACKSTONE;
      m$$3nZ8Hd4ET2MT2Cto2wyXLj1M830dvZYpP3PfFpucuEkTOzUtrpnBB9paqRBu3ivufcCk2I4inee1dv9v4Z7DNH9soNl2GZ7n3 = List.of(var25, var26, var27);
      Block var34 = Blocks.SCULK;
      Block var33 = Blocks.CHISELED_DEEPSLATE;
      Block var32 = Blocks.DEEPSLATE;
      Block var31 = Blocks.CRACKED_DEEPSLATE_TILES;
      Block var30 = Blocks.DEEPSLATE_TILES;
      Block var29 = Blocks.CRACKED_DEEPSLATE_BRICKS;
      Block var28 = Blocks.DEEPSLATE_BRICKS;
      m$$YYbuJ2DlpwFCxX10bW6nFUbRSG8KdtwiCijMKjmAoqalAjoSEBN4t4jODowchlWaTWyX9yIpYXOXLeJ4xspwGKEb12Yyze089 = List.of(
         var28, var29, var30, var31, var32, var33, var34
      );
      Block var39 = Blocks.CHISELED_TUFF_BRICKS;
      Block var38 = Blocks.WAXED_OXIDIZED_COPPER_GRATE;
      Block var37 = Blocks.WAXED_COPPER_BLOCK;
      Block var36 = Blocks.WAXED_OXIDIZED_CUT_COPPER;
      Block var35 = Blocks.WAXED_OXIDIZED_COPPER;
      m$$Shk3UEz87iLbt3pV5yIwY5iIH5VfhV6GfsSJRSpWalxwxvOECsUxVznCH68u4TJWYRMJr0biVZmwy9DXUF8SYxMZskd3Pl5df = List.of(var35, var36, var37, var38, var39);
   }

   public record MioType1313(double a, Vec3d b) {
   }

   private static class MioType1314 extends AbstractIterator {
      private final BlockPos m$$GO1O07yT9TmkpzNb27Kq8FlU9IQVdm6AoI9obAbncSgR8gFa5JsbnlKRPi8tejQXesCg5Xy5FkHJjQFLH18CsFJtx4jwdksFA;
      private final float m$$i7xO2dgT50KRuwyuOOgjw9vEQnTNThd4noLsaTf2DnJ841OxHaPb7te4d7AHKnSonH56b0oCXpa2XvntOPD5EmA66z0ps9CJI;
      private final int m$$1MVr3eJZgXtMVja8TBP6chBYrxC7A9EzEdVsmluUUEff24E0nql1csl7q4TL5BrM7hrWI1dyGtLEPryGWLrRmd6dmEohD8x7i;
      private int m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk;
      private int m$$PD7BQVOrOh1muiFxj1fQhM1tuyh0bNSxQ7ysxTyLSlL2Zh3QLstIKJmyFaENXrpy3XaDGcPFJFxb5XjWY1UakdcWRSBNs7fMn;
      private int m$$HGkk6kG5ondwUBP6U6mzlW8HZB3qgkSVr2hfAEZzBfebsXqkYBrZ3P9jE1hFfO0sKdzAq81uoHDgD2t3jFyjcbLtbsJfYyiio;

      public MioType1314(Vec3d var1, float var2) {
         Vec3d var3 = var1;
         this.m$$GO1O07yT9TmkpzNb27Kq8FlU9IQVdm6AoI9obAbncSgR8gFa5JsbnlKRPi8tejQXesCg5Xy5FkHJjQFLH18CsFJtx4jwdksFA = BlockPos.ofFloored((Position)var3);
         this.m$$i7xO2dgT50KRuwyuOOgjw9vEQnTNThd4noLsaTf2DnJ841OxHaPb7te4d7AHKnSonH56b0oCXpa2XvntOPD5EmA66z0ps9CJI = var2;
         double var4 = var2;
         this.m$$1MVr3eJZgXtMVja8TBP6chBYrxC7A9EzEdVsmluUUEff24E0nql1csl7q4TL5BrM7hrWI1dyGtLEPryGWLrRmd6dmEohD8x7i = (int)Math.ceil(var4);
         this.m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk = -this.m$$1MVr3eJZgXtMVja8TBP6chBYrxC7A9EzEdVsmluUUEff24E0nql1csl7q4TL5BrM7hrWI1dyGtLEPryGWLrRmd6dmEohD8x7i;
         this.m$$PD7BQVOrOh1muiFxj1fQhM1tuyh0bNSxQ7ysxTyLSlL2Zh3QLstIKJmyFaENXrpy3XaDGcPFJFxb5XjWY1UakdcWRSBNs7fMn = -this.m$$1MVr3eJZgXtMVja8TBP6chBYrxC7A9EzEdVsmluUUEff24E0nql1csl7q4TL5BrM7hrWI1dyGtLEPryGWLrRmd6dmEohD8x7i;
         this.m$$HGkk6kG5ondwUBP6U6mzlW8HZB3qgkSVr2hfAEZzBfebsXqkYBrZ3P9jE1hFfO0sKdzAq81uoHDgD2t3jFyjcbLtbsJfYyiio = -this.m$$1MVr3eJZgXtMVja8TBP6chBYrxC7A9EzEdVsmluUUEff24E0nql1csl7q4TL5BrM7hrWI1dyGtLEPryGWLrRmd6dmEohD8x7i;
      }

      protected BlockPos m$$vbahMKxGXCMHhxqLybZSXH3j3lb9BQNvpbuS7GJiqO6iDSPBYucv8SeA1mMc5XUeAfCavlLyIgno5IXDswKEcPxhmsG0oJYOr() {
         while (
            this.m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk
               <= this.m$$1MVr3eJZgXtMVja8TBP6chBYrxC7A9EzEdVsmluUUEff24E0nql1csl7q4TL5BrM7hrWI1dyGtLEPryGWLrRmd6dmEohD8x7i
         ) {
            while (
               this.m$$PD7BQVOrOh1muiFxj1fQhM1tuyh0bNSxQ7ysxTyLSlL2Zh3QLstIKJmyFaENXrpy3XaDGcPFJFxb5XjWY1UakdcWRSBNs7fMn
                  <= this.m$$1MVr3eJZgXtMVja8TBP6chBYrxC7A9EzEdVsmluUUEff24E0nql1csl7q4TL5BrM7hrWI1dyGtLEPryGWLrRmd6dmEohD8x7i
            ) {
               while (
                  this.m$$HGkk6kG5ondwUBP6U6mzlW8HZB3qgkSVr2hfAEZzBfebsXqkYBrZ3P9jE1hFfO0sKdzAq81uoHDgD2t3jFyjcbLtbsJfYyiio
                     <= this.m$$1MVr3eJZgXtMVja8TBP6chBYrxC7A9EzEdVsmluUUEff24E0nql1csl7q4TL5BrM7hrWI1dyGtLEPryGWLrRmd6dmEohD8x7i
               ) {
                  int var5 = this.m$$HGkk6kG5ondwUBP6U6mzlW8HZB3qgkSVr2hfAEZzBfebsXqkYBrZ3P9jE1hFfO0sKdzAq81uoHDgD2t3jFyjcbLtbsJfYyiio;
                  int var4 = this.m$$PD7BQVOrOh1muiFxj1fQhM1tuyh0bNSxQ7ysxTyLSlL2Zh3QLstIKJmyFaENXrpy3XaDGcPFJFxb5XjWY1UakdcWRSBNs7fMn;
                  int var3 = this.m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk;
                  BlockPos var2 = this.m$$GO1O07yT9TmkpzNb27Kq8FlU9IQVdm6AoI9obAbncSgR8gFa5JsbnlKRPi8tejQXesCg5Xy5FkHJjQFLH18CsFJtx4jwdksFA;
                  BlockPos var1 = var2.add(var3, var4, var5);
                  this.m$$HGkk6kG5ondwUBP6U6mzlW8HZB3qgkSVr2hfAEZzBfebsXqkYBrZ3P9jE1hFfO0sKdzAq81uoHDgD2t3jFyjcbLtbsJfYyiio++;
                  double var8 = this.m$$i7xO2dgT50KRuwyuOOgjw9vEQnTNThd4noLsaTf2DnJ841OxHaPb7te4d7AHKnSonH56b0oCXpa2XvntOPD5EmA66z0ps9CJI;
                  BlockPos var7 = var1;
                  BlockPos var6 = this.m$$GO1O07yT9TmkpzNb27Kq8FlU9IQVdm6AoI9obAbncSgR8gFa5JsbnlKRPi8tejQXesCg5Xy5FkHJjQFLH18CsFJtx4jwdksFA;
                  if (((Vec3i)var6).isWithinDistance((Vec3i)var7, var8)) {
                     return var1;
                  }
               }

               this.m$$HGkk6kG5ondwUBP6U6mzlW8HZB3qgkSVr2hfAEZzBfebsXqkYBrZ3P9jE1hFfO0sKdzAq81uoHDgD2t3jFyjcbLtbsJfYyiio = -this.m$$1MVr3eJZgXtMVja8TBP6chBYrxC7A9EzEdVsmluUUEff24E0nql1csl7q4TL5BrM7hrWI1dyGtLEPryGWLrRmd6dmEohD8x7i;
               this.m$$PD7BQVOrOh1muiFxj1fQhM1tuyh0bNSxQ7ysxTyLSlL2Zh3QLstIKJmyFaENXrpy3XaDGcPFJFxb5XjWY1UakdcWRSBNs7fMn++;
            }

            this.m$$PD7BQVOrOh1muiFxj1fQhM1tuyh0bNSxQ7ysxTyLSlL2Zh3QLstIKJmyFaENXrpy3XaDGcPFJFxb5XjWY1UakdcWRSBNs7fMn = -this.m$$1MVr3eJZgXtMVja8TBP6chBYrxC7A9EzEdVsmluUUEff24E0nql1csl7q4TL5BrM7hrWI1dyGtLEPryGWLrRmd6dmEohD8x7i;
            this.m$$dbjQqCyspW6qRxPU94ud4rFEDLFIQXF1oe9hTqukbPkVQJZfHTk2cE9gw0EwDSEIdQxYOBh2QVaE9zQ9P8OWVpc9iYUEm5yhk++;
         }

         MioType1312.MioType1314 var10 = this;
         return (BlockPos)var10.endOfData();
      }

      // $VF: synthetic method
      @Override
      protected Object computeNext() {
         MioType1312.MioType1314 var1 = this;
         return var1.m$$vbahMKxGXCMHhxqLybZSXH3j3lb9BQNvpbuS7GJiqO6iDSPBYucv8SeA1mMc5XUeAfCavlLyIgno5IXDswKEcPxhmsG0oJYOr();
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
