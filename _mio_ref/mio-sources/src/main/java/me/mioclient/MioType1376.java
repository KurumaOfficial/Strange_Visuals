package me.mioclient;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.stream.Stream;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;

public final class MioType1376 extends MioType1523 {
   private static SpeedMineModule m$$Np8RpY7SINCiHCBvoQoTwRVfqvBrlEDofm9BVemwcXWcruhm1auNO4levCuAbi6JGbUdLf06IQclvm1WJ1Bhukn9j7z721uaX;

   public MioType1376(AutoMineModule var1) {
      super(var1);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0206 var1) {
      int var11 = -1536874292;
      MioType1784 var10 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$mTj1yXzDfempgMy0fQQsR7WgAJHuCqMgN91KAxBfalgXf9eFeeTR8UYVWyMwvmWaJgGfN8H8fWOrbz5OiWZ8VZQMihKUAPnOh;
      PlayerEntity var2 = var10.m$$sYqkAAA3qeIRZyJNr1Bv4m1BJkSuXSpUY4f7ufYpVMcz3MAR0FLyRoW4tD1XOdNuMSoL6rScle5gf7kZBLWrPeKjighsCgXVr(var11);
      if (var2 != null) {
         int var14 = -558427316;
         PlayerEntity var13 = var2;
         MioType1376 var12 = this;
         if (!var12.m$$uQVXs8br23FlfWBdKBcbvwlHmZ8gzOwrTUETvyoeL8V5TVHCk4ZAZgmLzYTjr77v9rl7s0HalgfR7H8hZddzfRn1SDUFpwnuC((Entity)var13, var14)) {
            PlayerEntity var15 = var2;
            Vec3d var16 = ((Entity)var15).getEntityPos();
            BlockPos var3 = BlockPos.ofFloored((Position)var16);
            BlockPos var18 = var3;
            ClientWorld var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            BlockState var19 = ((World)var17).getBlockState(var18);
            Block var4 = ((AbstractBlockState)var19).getBlock();
            Block var20 = var4;
            float var10000 = var20.getBlastResistance();
            int var21 = 1142292480;
            boolean var5 = var10000 >= 600.0F && var4 != Blocks.AIR;
            int var23 = -1432481553;
            PlayerEntity var22 = var2;
            Set var24 = MioType0342.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
               (LivingEntity)var22, var23
            );
            Stream var44 = var24.stream();
            Predicate<BlockPos> lambdaLocal26 = var0 -> {
               int var2x = 1558846575;
               BlockPos var1x = var0;
               return !MioType1312.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(var1x, var2x);
            };
            Stream var25 = var44;
            boolean var6 = var25.anyMatch(lambdaLocal26);
            if (var5 && !var6) {
               return;
            }

            int var28 = -106414197;
            MioType0206 var27 = var1;
            if (var27.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var28) != null) {
               int var30 = -106414197;
               MioType0206 var29 = var1;
               BlockPos var31 = var29.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var30);
               int var45 = ((Vec3i)var31).getY();
               BlockPos var32 = var3;
               if (var45 == ((Vec3i)var32).getY()) {
                  BlockPos var46;
                  if (var6) {
                     int var34 = 158224397;
                     MioType0206 var33 = var1;
                     var46 = var33.m$$0ZKFxqHvHlYAWxU6TrnvD4BnyWuuC1yGGzsPSMpB3Tx7W999ghxLbNv8XNXWG9l3X68njTXPfJMEha02F3kE0WLnuFW3x8l0f(var34);
                  } else {
                     int var36 = -106414197;
                     MioType0206 var35 = var1;
                     var46 = var35.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var36);
                  }

                  BlockPos var7 = var46;
                  BlockPos var40 = var7;
                  BlockPos var39 = var3;
                  PlayerEntity var38 = var2;
                  MioType1376 var37 = this;
                  BlockPos var8 = var37.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var38, var39, var40
                  );
                  if (var8 == null) {
                     return;
                  }

                  int var9 = var6 ? 700 : 650;
                  Consumer<MioType0206> lambdaLocal43 = var2x -> {
                     if (var6) {
                        int var5x = -1681455399;
                        BlockPos var4x = var8;
                        MioType0206 var3x = var2x;
                        var3x.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var4x, var5x);
                     } else {
                        int var8x = 1160696203;
                        BlockPos var7x = var8;
                        MioType0206 var6x = var2x;
                        var6x.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq(var7x, var8x);
                     }
                  };
                  int var42 = var9;
                  MioType0206 var41 = var1;
                  var41.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var42, lambdaLocal43);
                  return;
               }
            }

            return;
         }
      }
   }

   private BlockPos m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      PlayerEntity var1, BlockPos var2, BlockPos var3
   ) {
      byte var4 = 2;
      int var10 = -1432481553;
      PlayerEntity var9 = var1;
      Set var5 = MioType0342.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8((LivingEntity)var9, var10);
      byte var14 = -2;
      byte var13 = -1;
      byte var12 = -2;
      BlockPos var11 = var2;
      BlockPos var10000 = var11.add(var12, var13, var14);
      byte var18 = var4;
      byte var17 = -1;
      byte var16 = var4;
      BlockPos var15 = var2;
      BlockPos var20 = var15.add(var16, var17, var18);
      BlockPos var19 = var10000;
      Stream var54 = BlockPos.stream(var19, var20);
      Function<BlockPos, BlockPos> lambdaLocal22 = BlockPos::toImmutable;
      Stream var21 = var54;
      Stream var55 = var21.map(lambdaLocal22);
      Predicate<BlockPos> lambdaLocal24 = var1x -> {
         BlockPos var2x = var1x;
         BlockPos var4x = var2x.up();
         Set var3x = var5;
         return !var3x.contains(var4x);
      };
      Stream var23 = var55;
      Stream var56 = var23.filter(lambdaLocal24);
      Predicate<BlockPos> lambdaLocal26 = var1x -> {
         int var3x = -1492826137;
         BlockPos var2x = var1x;
         if (!MioType1312.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(var2x, var3x)) {
            BlockPos var5x = var1x;
            MioType1376 var4x = this;
            if (!var4x.m$$yKKu9FKqCeJjAyraGzakFTRgRlKZD1UrW3IqDcX2whQOJ7Embwoi9iFqdQqGRCWa4xanTBDADTDvvSyGQLLmgrZFCbQ63V2WZ(var5x)) {
               return false;
            }
         }

         return true;
      };
      Stream var25 = var56;
      Stream var57 = var25.filter(lambdaLocal26);
      Predicate<BlockPos> lambdaLocal28 = var1x -> {
         BlockPos var2x = var1x;
         BlockPos var10001 = var2x.up();
         int var5x = -322491209;
         BlockPos var4x = var10001;
         MioType1376 var3x = this;
         if (!var3x.m$$OcXXUuSYuDYunjRHG588RsemYwGSutpgzdafUTosQywAOt4n9rn86ovqxm4i7dkJHC0qTNFg6COj2OROCNdldqigBJHFgTWz7(var4x, var5x)) {
            BlockPos var6x = var1x;
            if (!MioType1312.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var6x)) {
               return false;
            }
         }

         return true;
      };
      Stream var27 = var57;
      Stream var58 = var27.filter(lambdaLocal28);
      Function<BlockPos, MioType1376.MioType1377> lambdaLocal30 = var2x -> {
         PlayerEntity var5x = var1;
         BlockPos var4x = var3;
         BlockPos var3x = var2x;
         return MioType1376.MioType1377.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var3x, var4x, var5x
         );
      };
      Stream var29 = var58;
      Stream var31 = var29.map(lambdaLocal30);
      List var6 = var31.toList();
      List var32 = var6;
      Stream var59 = var32.stream();
      Predicate<MioType1376.MioType1377> lambdaLocal34 = var0 -> {
         MioType1376.MioType1377 var1x = var0;
         BlockPos var10000x = var1x.a();
         int var3x = -1492826137;
         BlockPos var2x = var10000x;
         if (MioType1312.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(var2x, var3x)) {
            MioType1376.MioType1377 var4x = var0;
            double var7x = var4x.b();
            long var5x = 4618441417868443648L;
            if (var7x >= 6.0) {
               return true;
            }
         }

         return false;
      };
      Stream var33 = var59;
      boolean var7 = var33.anyMatch(lambdaLocal34);
      if (var7) {
         return null;
      }

      List var35 = var6;
      Stream var60 = var35.stream();
      ToDoubleFunction<MioType1376.MioType1377> lambdaLocal36 = MioType1376.MioType1377::m$$zlBWPI7IJb21LJUuBNw2NRSdTHDho2LCUhAxflAQQF6G3WkoERPGlmcUvRnbouvVPRkuxEvN6dt2xf9rlQIhJbXSaxIPorJgy;
      Comparator var38 = Comparator.comparingDouble(lambdaLocal36);
      Stream var37 = var60;
      Optional var61 = var37.max(var38);
      Object var40 = null;
      Optional var39 = var61;
      MioType1376.MioType1377 var8 = (MioType1376.MioType1377)var39.orElse(var40);
      if (var8 == null) {
         return null;
      }

      MioType1376.MioType1377 var41 = var8;
      BlockPos var42 = var41.a();
      if (MioType1312.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var42)) {
         return null;
      }

      MioType1376.MioType1377 var43 = var8;
      if (!var43.c()) {
         MioType1376.MioType1377 var44 = var8;
         double var62 = var44.b();
         long var45 = 4616189618054758400L;
         if (var62 <= 4.0) {
            return null;
         }
      }

      MioType1376.MioType1377 var47 = var8;
      var10000 = var47.a();
      int var49 = 1558846575;
      BlockPos var48 = var10000;
      if (!MioType1312.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(var48, var49)) {
         MioType1376.MioType1377 var50 = var8;
         var10000 = var50.a();
         int var52 = -1492826137;
         BlockPos var51 = var10000;
         if (!MioType1312.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN(var51, var52)) {
            MioType1376.MioType1377 var53 = var8;
            return var53.a();
         }
      }

      return null;
   }

   private boolean m$$OcXXUuSYuDYunjRHG588RsemYwGSutpgzdafUTosQywAOt4n9rn86ovqxm4i7dkJHC0qTNFg6COj2OROCNdldqigBJHFgTWz7(BlockPos var1, int var2) {
      BlockPos var6 = var1;
      BlockPos var7 = var6.up();
      if (!MioType1312.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var7)) {
         return false;
      }

      Box var10000 = new Box(var1);
      long var8 = 4607182418800017408L;
      double var15 = 0.0;
      double var13 = 1.0;
      double var11 = 0.0;
      Box var10 = var10000;
      Box var3 = var10.stretch(var11, var13, var15);
      ClientWorld var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      Iterable var18 = var17.getEntities();
      Iterator var4 = var18.iterator();

      while (true) {
         Iterator var19 = var4;
         if (!var19.hasNext()) {
            return true;
         }

         Iterator var20 = var4;
         Entity var5 = (Entity)var20.next();
         Entity var21 = var5;
         if (!var21.isRemoved()) {
            Entity var22 = var5;
            if (var22.isAlive() && !(var5 instanceof EndCrystalEntity)) {
               Entity var23 = var5;
               var10000 = var23.getBoundingBox();
               Box var25 = var3;
               Box var24 = var10000;
               if (var24.intersects(var25)) {
                  return false;
               }
            }
         }
      }
   }

   @Override
   public boolean m$$HyVGf3nMYUvwiuXeuPamad4XDka6e4IOyhm0ptAeNs4nsVbuTRu8JQqfDAIS0IxdzgFaxO9JGL80KqY2poYLQ1zMkex3fUCVB() {
      MioType0042 var1 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$GZBhOTTwEAS4S9vTHzbtdTuxDKb0rpbB6GO3BehxK86HTyKO5dnvXa58Vw12UlqHgxtYDVik4GGEGldYjM3sfv2I0OFmcKBQt;
      Boolean var2 = (Boolean)var1.getValue();
      return var2;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private record MioType1377(BlockPos a, double b, boolean c) {
      private static int protectionSeed = 731405;
      private static final long[] recordAuxiliary_a;
      private static final Integer[] recordAuxiliary_b;
      private static final long[] recordAuxiliary_c;
      private static final Long[] d;
      private static final Object[] e;
      private static final String[] f;

      static MioType1376.MioType1377 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
         BlockPos var0, BlockPos var1, PlayerEntity var2
      ) {
         float var3;
         boolean var35;
         label13: {
            BlockPos var5 = var0;
            Vec3d var10000 = var5.toCenterPos();
            double var11 = 0.0;
            double var9 = MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
            double var7 = 0.0;
            Vec3d var6 = var10000;
            Vec3d var31 = var6.add(var7, var9, var11);
            PlayerEntity var13 = var2;
            Box var10002 = ((Entity)var13).getBoundingBox();
            long var14 = b(32242, 3265719840643998283L);
            double var10003 = Double.longBitsToDouble(var14);
            BlockPos var16 = var0;
            BlockPos var24 = var16.down();
            BlockPos var23 = var1;
            boolean var22 = true;
            double var20 = var10003;
            Box var19 = var10002;
            PlayerEntity var18 = var2;
            Vec3d var17 = var31;
            var3 = MioType1623.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var17, (LivingEntity)var18, var19, var20, var22, var23, var24
            );
            SpeedMineModule var32 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
            int var26 = (1810747228 ^ protectionSeed) >>> (protectionSeed & 31) | (1810747228 ^ protectionSeed) << 32 - (protectionSeed & 31);
            SpeedMineModule var25 = var32;
            if (var25.m$$q0fWKCj3gzUQosg2XRK0ysoJvxZ4UvAgrPin46NhLly7wWr8PDr5ZeQuY1oq3kLZNecSKsyXzYCC6OvJZpBMDgTEA1EpLdMbm(var26) != null) {
               SpeedMineModule var33 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
               int var28 = (
                     (418524886 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (418524886 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19
                  )
                  ^ protectionSeed >>> 8;
               SpeedMineModule var27 = var33;
               MioType0502 var34 = var27.m$$q0fWKCj3gzUQosg2XRK0ysoJvxZ4UvAgrPin46NhLly7wWr8PDr5ZeQuY1oq3kLZNecSKsyXzYCC6OvJZpBMDgTEA1EpLdMbm(var28);
               int var30 = ((-1772353366 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (-1772353366 ^ protectionSeed ^ protectionSeed << 1) << 29)
                  ^ protectionSeed
                  ^ protectionSeed >>> 1;
               MioType0502 var29 = var34;
               if (var29.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var30).equals(var0)) {
                  var35 = true;
                  break label13;
               }
            }

            var35 = false;
         }

         boolean var4 = var35;
         return new MioType1376.MioType1377(var0, var3, var4);
      }

      public double m$$zlBWPI7IJb21LJUuBNw2NRSdTHDho2LCUhAxflAQQF6G3WkoERPGlmcUvRnbouvVPRkuxEvN6dt2xf9rlQIhJbXSaxIPorJgy() {
         double var10000;
         if (this.c) {
            long var1 = b(21765, 8116375179114957501L);
            var10000 = Double.longBitsToDouble(var1);
         } else {
            var10000 = this.b;
         }

         return var10000;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }

      private static long b(int var0, long var1) {
         int var3 = (var0 ^ (int)var1 ^ 8121) & 32767;
         if (d[var3] == null) {
            d[var3] = recordAuxiliary_c[var3] ^ var1;
         }

         return d[var3];
      }

      private static void recordAuxiliaryMethod_a() {
         e[0] = "nL\u0006\u001c\u0018(`EA\u0014\u001f3-D\fU4\u0004tlM\u001d:qLDmB\u001d\u0000lMy\u0017?\u007f5nL\u001a\b\u0016q\u001e_\u0005D)aZ@'8\u0002MON63\bA\u001e]\u001b3\b[mO\u001b\u0010\u0014pH|60\u0010F^AI<\u000eRKC0;p1N@'G\u001ewyb\u001d\u0016!7|\u001f<=\"W\u0010m<0";
         e[1] = long.class;
         f[1] = "java/lang/Long";
         e[2] = int.class;
         f[2] = "java/lang/Integer";
         e[3] = ")`e2zu'i\":}njho{f}rm<\bpI|n.m_B\u0002I\u0011\u001bEu!p\u0000ktV74\u001f;eR\u0011|\u0002\u000ejP\u0010h=\u0005dk(B#\u0010`p*`\u00051tp>\u007f\u000f2}R\u0002I\u000f\u0005UnuC=.{l\u001cL 2\u007fN-n\u0006\u001aEX-]\u0019ox#\u000e5\f4Z";
         e[4] = "\u0014Xu\u001cs\u0015\u0014Xb@\u007f\u001a\u000e\u0013b^\u007f\u000f\tb3\u0006-";
         e[5] = "yQ\"+\f\u000fyQ5w\u0000\u0000c\u001a5i\u0000\u0015dkg6Q_";
         e[6] = "CDut|0CDb(p?Y\u000fb6p*^~3i)";
         e[7] = double.class;
         f[7] = "java/lang/Double";
         e[8] = boolean.class;
         f[8] = "java/lang/Boolean";
         e[9] = "')\t!\u007fM')\u001e}sB=b\u001ecsW:\u0013O<!\u001c";
         e[10] = float.class;
         f[10] = "java/lang/Float";
         e[11] = ":^\u0002CD\u00044WEKC\u001fyV\b\nx_btZ|l9\u0011MhLW]5aeiZ2#\u007f|OF/dZAT\u007f\u0005`S\u0018oL^4IHlG?\u0000k\u001aE]\r:\r@MO\u0007c\tT\u001fu2\u001b\nXgi\u0006e|g{\u001a3\u0005}\u001dJU\u0003.qkc\u0018\u001f8Zh\u001fb2\"wBi}";
         e[12] = "\u0002?O>1`\f6\b66{A7Ew\u0010@\nc0\u0000<y)6\u0013\u0010\u0001?\u00176\u001b&aY\u001a6\u00039`^6\u001d421`\u001eb\"c2{)9\f\u0002j^ \n&\u001c\u0013f\u000e\u0013R\u0001lC\u0005+\u0011`\u001d?\r\n/g\u0012c 8Q+\u000eG&6\bj\u001a6\u001a\n)c2Y!\u0014\u000f8\u001dE\u001d.\u0003c,";
         e[13] = "\u0015y\u000fQ\u0017T\u0015y\u0018\r\u001b[\u000f2\u0018\u0013\u001bN\bCJIO\n";
         e[14] = "TEQ$_V_J@k5UKFK ";
         e[15] = "_lq$[JTc`k:D_hd1";
         e[16] = "\th3L3\u000bZt'\u001dPVZw>F<d\u000e3f\u001el3\th3L3\u000bZt'\u001dP";
         e[17] = "E''\u0012+0\t\"?\u000bSlYm$%\bK?8\u00034l3\u0013{\u0006\u000b\u000fs'?o5)sD\u00031$0j\u0015#=(\u00197\u0013\u0007fS\"O\u001c\u0010\u0007/\nG8\u0005\u0004\b,q\f#1\u00196`$\u001d\u001cP\u0013k\u000e\r#*\nP\f.\u0013Y\u001f1\u001b:d)\u0014X>\u000b\u0005\u00172X\u0005\u0010< \u0014r\u00131\u0007ijr\u00070/\f\"q\u001f#^W0d\u0018\"f\u0004,pIA";
         e[18] = "2\u001c\u001d\u007fg5h\u0012\t=\u00156n\t\u0017'y\u0004>EMq\u0015o\u007f\u0013\u000e~$m|\u0016\u001a@";
         e[19] = "\t-\u000eMQJ\u0002`\f\u0005j\u0012\u0007t\u0003~\u000b\n\u001bN\u000bx\r\u000b\nv\u00014SJ\u001anTV\u001aJY/l\t\u0004K\\#\nI\u0012\u0017\u0012\u0012";
         e[20] = "\u0000+w\u0000emA$p\r\u001b5\u0016cA&J;hr{:}1Z,t\u0006z-t\u001eD\u0003W*f!!\u000bfjv\u0004D\u001aW6B&e\u0019R\u001bU\nd]z,G\u001d%\u001b\"/Q\u001d,9~\u0015q\u001e_^@,\u00052|9q=}\u0014l?K\t`*[\rx\u0002A\nz?g\u000bT1fY$\u0016p.Xf a_pg\u001fv.C>\u001dZ\":Z+eX*3SO!\u001a})\u0004~#\u0019x=:rs['a\\2e\u0007iP\u0004t}\u0004kkK&%\u0006\u001bnY\"p\u0005#=E6!f%3W\"~^v/Cs\u001dYw0\u0004s}\u0014'\"\u0004O";
         e[21] = "\u001b\u001d$\u001cwL\u0004S*x\u001di\u0003=J\u0019$B\u0018QAEvS;3_G\u0016t\u001c\b`\u001dw\u0010;\u000bi\twt;V{1\u0014\\%<&\u0007\u0016d6\u0005p\u0005+oE\u0006'6\"c\u001c#a45t\u00141G 4r+]Q<*mD\u000ea\n!\u00118\u000bF(\tCB=@8$g<\u001c\"8?M7,\u001bAsW\u0007Ty\bs\u0014Fl\"\u0003=\\\n\tj\u0000%O{";
         e[22] = "4\u001e\\\u001d&NbQ@S\\RbSYE0`6\u0017\u0002\u001b\\\na\u0012\u0005\u0013:JwNK\"aY2\u0013\bD!On]9\u001f2\n3\u001e__$V}/\u0002\u00139\buVT\\%F\u000f";
         e[23] = "X1D\u000b2\u001c\u0015t\u001cZ\t\u000bKf^Yg1$\u0001EZf\u001c:\u0013@\u001afT7\u0010dYx\u0015\u0000\bY\u0011[R:4n\u000es6\u0006,\u001b_O\u000e#.V^v1\u001dz\u007f-sS5'~\u001cXW\u00003\u001c\u0002M<!'L:J\u0015\u0016\u001aU0B%Y\rY#[\u0016-\u000fk\u000eU#.sj\u0019M\u0002\" Ba0\u0015\u0015;V\u0004x\u0016\r('Qo\u0017\u001c2\u001e\u001dj\u000f\u0005J";
         e[24] = "=z[NKKnfO\u001f(\u0016neVDD$?'\u000b\u001e\u0018s8(S\u001cR\nngOR(";
      }

      static {
         long[] var18 = new long[]{
            82047988925138361L,
            3069269537361399988L,
            -5670730882012770480L,
            8916859851263709659L,
            -8896650807328863551L,
            6288578565050146763L,
            -2252970102643843171L,
            4959949493237648331L,
            8488494606191518958L,
            -7113005697738408873L,
            1451253788228515902L,
            5566156966444820139L,
            2300715885815170989L,
            4709874596190118361L,
            -3521005167446537317L,
            -6135948787726144855L,
            -8958999653665127101L,
            -7165054104258844811L,
            -7652632466712808868L,
            868831728633633179L
         };
         recordAuxiliary_a = var18;
         Integer[] var19 = new Integer[20];
         recordAuxiliary_b = var19;
         long[] var20 = new long[]{7875154059257700939L, 1102493258112447810L, 5156824760572645336L};
         recordAuxiliary_c = var20;
         Long[] var21 = new Long[3];
         d = var21;
         Object[] var22 = new Object[]{
            "nL\u0006\u001c\u0018(`EA\u0014\u001f3-D\fU4\u0004tlM\u001d:qLDmB\u001d\u0000lMy\u0017?\u007f5nL\u001a\b\u0016q\u001e_\u0005D)aZ@'8\u0002MON63\bA\u001e]\u001b3\b[mO\u001b\u0010\u0014pH|60\u0010F^AI<\u000eRKC0;p1N@'G\u001ewyb\u001d\u0016!7|\u001f<=\"W\u0010m<0",
            long.class,
            int.class,
            ")`e2zu'i\":}njho{f}rm<\bpI|n.m_B\u0002I\u0011\u001bEu!p\u0000ktV74\u001f;eR\u0011|\u0002\u000ejP\u0010h=\u0005dk(B#\u0010`p*`\u00051tp>\u007f\u000f2}R\u0002I\u000f\u0005UnuC=.{l\u001cL 2\u007fN-n\u0006\u001aEX-]\u0019ox#\u000e5\f4Z",
            "\u0014Xu\u001cs\u0015\u0014Xb@\u007f\u001a\u000e\u0013b^\u007f\u000f\tb3\u0006-",
            "yQ\"+\f\u000fyQ5w\u0000\u0000c\u001a5i\u0000\u0015dkg6Q_",
            "CDut|0CDb(p?Y\u000fb6p*^~3i)",
            double.class,
            boolean.class,
            "')\t!\u007fM')\u001e}sB=b\u001ecsW:\u0013O<!\u001c",
            float.class,
            ":^\u0002CD\u00044WEKC\u001fyV\b\nx_btZ|l9\u0011MhLW]5aeiZ2#\u007f|OF/dZAT\u007f\u0005`S\u0018oL^4IHlG?\u0000k\u001aE]\r:\r@MO\u0007c\tT\u001fu2\u001b\nXgi\u0006e|g{\u001a3\u0005}\u001dJU\u0003.qkc\u0018\u001f8Zh\u001fb2\"wBi}",
            "\u0002?O>1`\f6\b66{A7Ew\u0010@\nc0\u0000<y)6\u0013\u0010\u0001?\u00176\u001b&aY\u001a6\u00039`^6\u001d421`\u001eb\"c2{)9\f\u0002j^ \n&\u001c\u0013f\u000e\u0013R\u0001lC\u0005+\u0011`\u001d?\r\n/g\u0012c 8Q+\u000eG&6\bj\u001a6\u001a\n)c2Y!\u0014\u000f8\u001dE\u001d.\u0003c,",
            "\u0015y\u000fQ\u0017T\u0015y\u0018\r\u001b[\u000f2\u0018\u0013\u001bN\bCJIO\n",
            "TEQ$_V_J@k5UKFK ",
            "_lq$[JTc`k:D_hd1",
            "\th3L3\u000bZt'\u001dPVZw>F<d\u000e3f\u001el3\th3L3\u000bZt'\u001dP",
            "E''\u0012+0\t\"?\u000bSlYm$%\bK?8\u00034l3\u0013{\u0006\u000b\u000fs'?o5)sD\u00031$0j\u0015#=(\u00197\u0013\u0007fS\"O\u001c\u0010\u0007/\nG8\u0005\u0004\b,q\f#1\u00196`$\u001d\u001cP\u0013k\u000e\r#*\nP\f.\u0013Y\u001f1\u001b:d)\u0014X>\u000b\u0005\u00172X\u0005\u0010< \u0014r\u00131\u0007ijr\u00070/\f\"q\u001f#^W0d\u0018\"f\u0004,pIA",
            "2\u001c\u001d\u007fg5h\u0012\t=\u00156n\t\u0017'y\u0004>EMq\u0015o\u007f\u0013\u000e~$m|\u0016\u001a@",
            "\t-\u000eMQJ\u0002`\f\u0005j\u0012\u0007t\u0003~\u000b\n\u001bN\u000bx\r\u000b\nv\u00014SJ\u001anTV\u001aJY/l\t\u0004K\\#\nI\u0012\u0017\u0012\u0012",
            "\u0000+w\u0000emA$p\r\u001b5\u0016cA&J;hr{:}1Z,t\u0006z-t\u001eD\u0003W*f!!\u000bfjv\u0004D\u001aW6B&e\u0019R\u001bU\nd]z,G\u001d%\u001b\"/Q\u001d,9~\u0015q\u001e_^@,\u00052|9q=}\u0014l?K\t`*[\rx\u0002A\nz?g\u000bT1fY$\u0016p.Xf a_pg\u001fv.C>\u001dZ\":Z+eX*3SO!\u001a})\u0004~#\u0019x=:rs['a\\2e\u0007iP\u0004t}\u0004kkK&%\u0006\u001bnY\"p\u0005#=E6!f%3W\"~^v/Cs\u001dYw0\u0004s}\u0014'\"\u0004O",
            "\u001b\u001d$\u001cwL\u0004S*x\u001di\u0003=J\u0019$B\u0018QAEvS;3_G\u0016t\u001c\b`\u001dw\u0010;\u000bi\twt;V{1\u0014\\%<&\u0007\u0016d6\u0005p\u0005+oE\u0006'6\"c\u001c#a45t\u00141G 4r+]Q<*mD\u000ea\n!\u00118\u000bF(\tCB=@8$g<\u001c\"8?M7,\u001bAsW\u0007Ty\bs\u0014Fl\"\u0003=\\\n\tj\u0000%O{",
            "4\u001e\\\u001d&NbQ@S\\RbSYE0`6\u0017\u0002\u001b\\\na\u0012\u0005\u0013:JwNK\"aY2\u0013\bD!On]9\u001f2\n3\u001e__$V}/\u0002\u00139\buVT\\%F\u000f",
            "X1D\u000b2\u001c\u0015t\u001cZ\t\u000bKf^Yg1$\u0001EZf\u001c:\u0013@\u001afT7\u0010dYx\u0015\u0000\bY\u0011[R:4n\u000es6\u0006,\u001b_O\u000e#.V^v1\u001dz\u007f-sS5'~\u001cXW\u00003\u001c\u0002M<!'L:J\u0015\u0016\u001aU0B%Y\rY#[\u0016-\u000fk\u000eU#.sj\u0019M\u0002\" Ba0\u0015\u0015;V\u0004x\u0016\r('Qo\u0017\u001c2\u001e\u001dj\u000f\u0005J",
            "=z[NKKnfO\u001f(\u0016neVDD$?'\u000b\u001e\u0018s8(S\u001cR\nngOR("
         };
         e = var22;
         String[] var23 = new String[25];
         var23[1] = "java/lang/Long";
         var23[2] = "java/lang/Integer";
         var23[7] = "java/lang/Double";
         var23[8] = "java/lang/Boolean";
         var23[10] = "java/lang/Float";
         f = var23;
         long var16 = b(30529, 4630843646265125114L);
         protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var16);
      }
   }
}
