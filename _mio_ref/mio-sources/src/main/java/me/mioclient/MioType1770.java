package me.mioclient;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;

public final class MioType1770 extends MioType1523 {
   private static AutoTrapModule m$$TOmIuJKhYAM2CvOtMAGqaaODb30ugrKnW5CQr9bSGmScSAJmd3ty70L08Uzha1mSD6OGkkDkMFLMTjYVF6hav8cLHmXhfevLW;
   private static AntiCheatModule m$$NccRcAmrjEywCAcL8R6QbvGocooij35jQBFJPETOF9j5SDCyA2JgozFfZF2O83tC0990cBlSyol7dvWuSF1GP1jqKaLvaiNEX;
   private static int protectionSeed = 225130056;
   private static final long[] e;
   private static final Integer[] f;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public MioType1770(AutoMineModule var1) {
      super(var1);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0206 var1) {
      int var12 = -1536874292;
      MioType1784 var11 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$mTj1yXzDfempgMy0fQQsR7WgAJHuCqMgN91KAxBfalgXf9eFeeTR8UYVWyMwvmWaJgGfN8H8fWOrbz5OiWZ8VZQMihKUAPnOh;
      PlayerEntity var2 = var11.m$$sYqkAAA3qeIRZyJNr1Bv4m1BJkSuXSpUY4f7ufYpVMcz3MAR0FLyRoW4tD1XOdNuMSoL6rScle5gf7kZBLWrPeKjighsCgXVr(var12);
      if (var2 != null) {
         int var15 = -558427316;
         PlayerEntity var14 = var2;
         MioType1770 var13 = this;
         if (!var13.m$$uQVXs8br23FlfWBdKBcbvwlHmZ8gzOwrTUETvyoeL8V5TVHCk4ZAZgmLzYTjr77v9rl7s0HalgfR7H8hZddzfRn1SDUFpwnuC((Entity)var14, var15)) {
            MioType0042 var16 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$VSAn4JfGqcXJSocZlgJ1733QBzJ2JFmnmo3lywOSyN5SHAKG7vcJ6Dqhvy0vA3EACXs4i5SMahdD2DDNgZymSfoxdjEIz5W40;
            Boolean var17 = (Boolean)var16.getValue();
            if (!var17) {
               PlayerEntity var18 = var2;
               if (((Entity)var18).isCrawling()) {
                  return;
               }
            }

            PlayerEntity var19 = var2;
            Set var3 = MioType0342.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL((LivingEntity)var19);
            PlayerEntity var20 = var2;
            Box var4 = ((Entity)var20).getBoundingBox();
            int var22 = -80891341;
            AutoMineModule var21 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq;
            boolean var5 = var21.m$$WcBldmjNCYbDfl3vvS6hSzl9IqdMJcn28QHrjsW3aBjZGS5M41t9isVImuJcSJiAhqW4rpjeGAgBlGqUrntsso3e9SukN0cjw(var22);
            double var24 = var4.minY;
            Box var23 = var4;
            Box var26 = var23.withMaxY(var24);
            Stream var10000 = BlockPos.stream(var26);
            Predicate<BlockPos> lambdaLocal28 = var0 -> {
               int var2x = -676057083;
               BlockPos var1x = var0;
               return MioType1431.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var1x, var2x)
                  == Blocks.BEDROCK;
            };
            Stream var27 = var10000;
            boolean var6 = var27.anyMatch(lambdaLocal28);
            long var29 = 4587366580439587226L;
            long var31 = 4587366580439587226L;
            long var33 = 4587366580439587226L;
            double var40 = 0.05;
            double var38 = 0.05;
            double var36 = 0.05;
            Box var35 = var4;
            Box var42 = var35.contract(var36, var38, var40);
            var10000 = BlockPos.stream(var42);
            Predicate<BlockPos> lambdaLocal44 = var1x -> {
               int var3x = -676057083;
               BlockPos var2x = var1x;
               Block var4x = MioType1431.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var2x, var3x);
               float var10000x = var4x.getBlastResistance();
               int var5x = 1142292480;
               if (var10000x >= 600.0F) {
                  int var7x = 1604512314;
                  MioType1770 var6x = this;
                  if (!var6x.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var7x)) {
                     int var9x = -676057083;
                     BlockPos var8x = var1x;
                     if (MioType1431.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var8x, var9x)
                        != Blocks.AIR) {
                        return true;
                     }
                  }
               }

               return false;
            };
            Stream var43 = var10000;
            Stream var45 = var43.filter(lambdaLocal44);
            List var46 = var45.toList();
            if (!var46.isEmpty()) {
               return;
            }

            long var47 = 4602678819172646912L;
            double var50 = var4.maxY + 0.5;
            Box var49 = var4;
            Box var52 = var49.withMaxY(var50);
            Stream var10002 = BlockPos.stream(var52);
            Function<BlockPos, BlockPos> lambdaLocal54 = BlockPos::toImmutable;
            Stream var53 = var10002;
            var10002 = var53.map(lambdaLocal54);
            Predicate<BlockPos> lambdaLocal56 = this::m$$AcykhH1Z6oaECx7ss6rM7O5uDmRPkne5gIQwRjolmdpjFxyoF3ki0DoYbCtlBNdvP8uGxpGUQrJDxxXfqUkra5oAvDVcyPk2z;
            Stream var55 = var10002;
            var10002 = var55.filter(lambdaLocal56);
            Function<BlockPos, Boolean> lambdaLocal57 = var1x -> {
               int var4x = 977366956;
               BlockPos var3x = var1x;
               MioType1770 var2x = this;
               boolean var5x = var2x.m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz(var3x, var4x);
               return var5x;
            };
            Comparator var59 = Comparator.comparing(lambdaLocal57);
            Stream var58 = var10002;
            Optional var119 = var58.max(var59);
            Object var61 = null;
            Optional var60 = var119;
            AtomicReference var7 = new AtomicReference<>((BlockPos)var60.orElse(var61));
            int var63 = -1432481553;
            PlayerEntity var62 = var2;
            Set var64 = MioType0342.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
               (LivingEntity)var62, var63
            );
            var10002 = var64.stream();
            Function<BlockPos, BlockPos> lambdaLocal66 = BlockPos::toImmutable;
            Stream var65 = var10002;
            var10002 = var65.map(lambdaLocal66);
            Function<BlockPos, BlockPos> lambdaLocal68 = BlockPos::up;
            Stream var67 = var10002;
            var10002 = var67.map(lambdaLocal68);
            Predicate<BlockPos> lambdaLocal70 = this::m$$AcykhH1Z6oaECx7ss6rM7O5uDmRPkne5gIQwRjolmdpjFxyoF3ki0DoYbCtlBNdvP8uGxpGUQrJDxxXfqUkra5oAvDVcyPk2z;
            Stream var69 = var10002;
            var10002 = var69.filter(lambdaLocal70);
            Function<BlockPos, Integer> lambdaLocal71 = var2x -> {
               MioType0206 var5x = var1;
               BlockPos var4x = var2x;
               MioType1770 var3x = this;
               int var6x = var3x.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var4x, var5x);
               return var6x;
            };
            Comparator var73 = Comparator.comparing(lambdaLocal71);
            Stream var72 = var10002;
            Optional var124 = var72.max(var73);
            Object var75 = null;
            Optional var74 = var124;
            AtomicReference var8 = new AtomicReference<>((BlockPos)var74.orElse(var75));
            int var77 = 1604512314;
            MioType1770 var76 = this;
            if (var76.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var77) && var6) {
               Object var79 = null;
               AtomicReference var78 = var8;
               var78.set(var79);
            }

            AtomicReference var80 = var7;
            if (var80.get() == null) {
               AtomicReference var81 = var8;
               if (var81.get() != null) {
                  int var83 = 1604512314;
                  MioType1770 var82 = this;
                  if (!var82.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var83)) {
                     AtomicReference var84 = var8;
                     BlockPos var86 = (BlockPos)var84.get();
                     AtomicReference var85 = var7;
                     var85.set(var86);
                     Object var88 = null;
                     AtomicReference var87 = var8;
                     var87.set(var88);
                  }
               }
            }

            AtomicReference var89 = var7;
            if (var89.get() == null) {
               return;
            }

            int var91 = 1604512314;
            MioType1770 var90 = this;
            if (var90.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var91)) {
               int var9;
               if (var6) {
                  var9 = var5 ? 900 : 1000;
               } else {
                  var9 = var5 ? 499 : 599;
               }

               Consumer<MioType0206> lambdaLocal94 = var3x -> {
                  if (!var5) {
                     AtomicReference var4x = var7;
                     BlockPos var23x = (BlockPos)var4x.get();
                     int var7x = -1681455399;
                     BlockPos var6x = var23x;
                     MioType0206 var5x = var3x;
                     var5x.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var6x, var7x);
                  } else {
                     AtomicReference var8x = var8;
                     if (var8x.get() != null) {
                        AtomicReference var9x = var7;
                        BlockPos var10001x = (BlockPos)var9x.get();
                        int var12x = 1160696203;
                        BlockPos var11x = var10001x;
                        MioType0206 var10x = var3x;
                        var10x.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq(var11x, var12x);
                        AtomicReference var13x = var8;
                        var10001x = (BlockPos)var13x.get();
                        int var16x = -1681455399;
                        BlockPos var15x = var10001x;
                        MioType0206 var14x = var3x;
                        var14x.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var15x, var16x);
                     } else {
                        AtomicReference var17x = var7;
                        BlockPos var22x = (BlockPos)var17x.get();
                        int var20x = -1681455399;
                        BlockPos var19x = var22x;
                        MioType0206 var18x = var3x;
                        var18x.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var19x, var20x);
                     }
                  }
               };
               int var93 = var9;
               MioType0206 var92 = var1;
               var92.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var93, lambdaLocal94);
            } else {
               short var114 = 599;
               AtomicReference var95 = var7;
               BlockPos var10001 = (BlockPos)var95.get();
               int var98 = 977366956;
               BlockPos var97 = var10001;
               MioType1770 var96 = this;
               boolean var10 = var96.m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz(var97, var98);
               if (var10) {
                  var114 = 650;
               }

               MioType0042 var99 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$GMJpd1VUJkfsiJPNqzZAhFQL21q5MXwoIb3yUqI7XA3p1QXNjfMitoYztyGT1p0xvpLykBRA27b2YYZrqtzyLodteojJNjhQr;
               Boolean var100 = (Boolean)var99.getValue();
               if (var100) {
                  AutoTrapModule var101 = (AutoTrapModule)NativeBridge.module(AutoTrapModule.class);
                  if (var101.isToggled()) {
                     var114 = 650;
                  }
               }

               PlayerEntity var102 = var2;
               if (((Entity)var102).isCrawling()) {
                  Set var103 = var3;
                  if (var103.size() == 1) {
                     ClientWorld var116 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                     ClientPlayerEntity var104 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     BlockPos var106 = ((Entity)var104).getBlockPos();
                     ClientWorld var105 = var116;
                     BlockState var107 = ((World)var105).getBlockState(var106);
                     if (((AbstractBlockState)var107).isAir()) {
                        Consumer<MioType0206> lambdaLocal110 = var1x -> {
                           AtomicReference var2x = var7;
                           BlockPos var10001x = (BlockPos)var2x.get();
                           int var5x = 1160696203;
                           BlockPos var4x = var10001x;
                           MioType0206 var3x = var1x;
                           var3x.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq(var4x, var5x);
                        };
                        short var109 = 650;
                        MioType0206 var108 = var1;
                        var108.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var109, lambdaLocal110);
                        return;
                     }
                  }
               }

               Consumer<MioType0206> lambdaLocal113 = var1x -> {
                  AtomicReference var2x = var7;
                  BlockPos var10001x = (BlockPos)var2x.get();
                  int var5x = -1681455399;
                  BlockPos var4x = var10001x;
                  MioType0206 var3x = var1x;
                  var3x.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var4x, var5x);
               };
               short var112 = var114;
               MioType0206 var111 = var1;
               var111.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var112, lambdaLocal113);
            }

            return;
         }
      }
   }

   @Override
   public boolean m$$HyVGf3nMYUvwiuXeuPamad4XDka6e4IOyhm0ptAeNs4nsVbuTRu8JQqfDAIS0IxdzgFaxO9JGL80KqY2poYLQ1zMkex3fUCVB() {
      MioType0042 var1 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$rQxycYogeL21ccJFZuZmtzF9EdSkJngLnn6Gg2hvawYtP41Qxp1ypU90fXGv7QfXIvhZrFehUhSKOC5h2rfD3n2FH7RoNdmFV;
      Boolean var2 = (Boolean)var1.getValue();
      return var2;
   }

   private int m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(BlockPos var1, MioType0206 var2) {
      int var5 = 977366956;
      BlockPos var4 = var1;
      MioType1770 var3 = this;
      if (var3.m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz(var4, var5)) {
         return 2;
      }

      int var7 = 158224397;
      MioType0206 var6 = var2;
      if (!var1.equals(var6.m$$0ZKFxqHvHlYAWxU6TrnvD4BnyWuuC1yGGzsPSMpB3Tx7W999ghxLbNv8XNXWG9l3X68njTXPfJMEha02F3kE0WLnuFW3x8l0f(var7))) {
         int var9 = -106414197;
         MioType0206 var8 = var2;
         if (!var1.equals(var8.m$$rDSJBqUU72n2PjTrZv9Trr9JgEkkhjkIB6nN02yNaYQNQFELRiwpqjgxmaYTJ1HjsDuKQQqgE8D0fs2HOYCBSviYxYjAOsnxQ(var9))) {
            return 0;
         }
      }

      return 1;
   }

   private boolean m$$AcykhH1Z6oaECx7ss6rM7O5uDmRPkne5gIQwRjolmdpjFxyoF3ki0DoYbCtlBNdvP8uGxpGUQrJDxxXfqUkra5oAvDVcyPk2z(BlockPos var1) {
      int var6 = 631308600;
      BlockPos var5 = var1;
      MioType1770 var4 = this;
      if (var4.m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI(var5, var6)) {
         return false;
      }

      boolean var10000;
      label46: {
         int var8 = -676057083;
         BlockPos var7 = var1;
         if (MioType1431.m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var7, var8) != Blocks.OBSIDIAN) {
            int var10 = 1604512314;
            MioType1770 var9 = this;
            if (!var9.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var10)) {
               var10000 = false;
               break label46;
            }
         }

         var10000 = true;
      }

      boolean var2;
      label41: {
         var2 = var10000;
         ClientWorld var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockPos var11 = var1;
         BlockPos var13 = var11.up();
         ClientWorld var12 = var20;
         if (!((WorldView)var12).isAir(var13)) {
            int var15 = 1604512314;
            MioType1770 var14 = this;
            if (!var14.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var15)) {
               var10000 = false;
               break label41;
            }
         }

         var10000 = true;
      }

      boolean var3 = var10000;
      BlockPos var16 = var1;
      if (!MioType1312.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var16) || !var2) {
         int var19 = 977366956;
         BlockPos var18 = var1;
         MioType1770 var17 = this;
         if (!var17.m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz(var18, var19)) {
            return false;
         }
      }

      return var3;
   }

   private boolean m$$n7eJQzT9Tjiv97G8HEqp7XcBFgWcHLhkVRcp5Dvj2LXon24cDvUO1qXi9ynfbfUXb2REr2VGi321Phg88SYx9FgMK2qR5DTdI(BlockPos var1, int var2) {
      Box var3 = new Box(var1);
      ClientWorld var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      List var7 = var6.getPlayers();
      Iterator var4 = var7.iterator();

      Box var11;
      Box var12;
      do {
         Iterator var8 = var4;
         if (!var8.hasNext()) {
            return false;
         }

         Iterator var9 = var4;
         AbstractClientPlayerEntity var5 = (AbstractClientPlayerEntity)var9.next();
         AbstractClientPlayerEntity var10 = var5;
         Box var10000 = ((Entity)var10).getBoundingBox();
         var12 = var3;
         var11 = var10000;
      } while (!MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11, var12));

      return true;
   }

   private boolean m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(int var1) {
      AntiCheatModule var10000 = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
      int var3 = ((2001450145 + var1 >>> 5 | 2001450145 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      AntiCheatModule var2 = var10000;
      return var2.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var3);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         2458190166349915059L,
         -5703578654230363026L,
         -1771214940496930206L,
         -1187879846282483327L,
         582423635278424143L,
         64880150082494490L,
         -4941190801779544143L,
         -3079593985525867741L,
         -6939918088098572689L,
         5299889400598897194L,
         -916309359675329852L,
         6022376287528050619L,
         5917940786559455335L,
         5194229253526674766L,
         7502872505427266364L,
         -7878102512569611510L,
         8372769573037084172L,
         -8049359167807072087L,
         -8050317956761828760L,
         7032062938566381054L,
         -387387182991838360L,
         -3075405888353498895L,
         -3010975514124981146L,
         2458927170194239163L,
         -3189737507138044360L,
         -9095970962034012991L,
         2294781757769727842L,
         -7580658162110522424L,
         5452239560360422374L,
         902788452114132533L,
         8250568046991850564L,
         1253172549047580547L,
         1228640069523545154L,
         -1599685944560381128L,
         -1505110240530192055L,
         -8752141696508552422L,
         -4067342491817883168L,
         4209985650051085416L,
         5756652131802673188L,
         1414354807996876386L,
         -8049469302328321590L,
         5514181495966146989L,
         6963166183715682336L,
         -7725306361146904128L,
         7772501424940523936L,
         5531004651811896921L,
         -95850186863184799L,
         5199897742806827721L,
         2980877802307812204L,
         4446316857671482929L,
         -5944172074143470824L,
         -6252714741818389581L,
         5528736294813310066L,
         4179408203391083451L,
         -1900497295788011071L,
         159558961585424686L,
         -2682851246747924122L,
         -5442634461193942659L,
         918345380283198078L,
         -8064050797877356839L,
         5749668054646903285L,
         8504177366975822154L,
         4711671929910485126L,
         -6258200300649158919L,
         -2019938015341915359L,
         1664304006763223420L,
         -9169963253831891802L,
         -5221504473590978299L,
         7071297032622119823L,
         6740450955062618486L,
         -4779675174706024132L,
         -2053322983357795246L,
         -5077178038251958765L,
         -2325759000716892221L,
         8182157376457584207L,
         -597805810097788791L,
         -3388347005397777551L,
         2499084322581559459L,
         665051179207417266L,
         -6915653720822423158L,
         -8073234276021165958L,
         -7708300802815218991L,
         -5263748132585958757L,
         4446434284293026559L,
         -2148929023682816708L,
         8683841987431370568L
      };
      e = var0;
      Integer[] var1 = new Integer[86];
      f = var1;
      long[] var2 = new long[]{
         3387210267137617672L,
         2032569223959147359L,
         -6643054938554979317L,
         -3266480042425981350L,
         -3463203959054719972L,
         1425222333453236603L,
         7599949792068492913L,
         5081043007107778676L,
         8476409239840360662L,
         6784667858446729709L,
         95680391487778825L,
         7081871980810494337L,
         8996483798088250290L,
         3058973168225255065L,
         8360015857719194222L,
         1458160648909601770L,
         816003535403643586L,
         3024751707907190410L,
         457574324108032297L,
         4133621677675762959L
      };
      i = var2;
      Long[] var3 = new Long[20];
      j = var3;
      Object[] var4 = new Object[]{
         "HBB\u00152\u001fFK\u0005\u001d5\u0004\u000bJH\\(3|i\u00076\u001d\u0013\u001c}#2\t\u0019Pw\u00034\u0012*Sh\u001e\u0001\u0015\u0013Uo-M\u0010\u0016Q\u0014\u0001\r\n<dR\u0003\u001b>=\u001cJT*cGHs\u0000\u001d7\u0016VM\u001c\u001dl\u0015ph\u00055iBL`\u0001+\u0001*nf\"/\u0013\u0015\u0016S\u0000(2CkW>\u001c0\u0015Vj[(!",
         "\b\u001c\u0005{\u001e8\b\u001c\u0012'\u00127\u0012W\u00129\u0012\"\u0015&Cf@i",
         int.class,
         boolean.class,
         "\u0013D^R}\\\u0018KO\u001d\u0011_\u0016IMR=",
         "-\\\u000eA`J3T\u0014\u000e\u0007K\"O\u0019T!M",
         "p@%@KI{O4\u000f*GpD0U",
         "Z\u001943F\u0004T\u0010s;A\u001f\u0019\u0011>z\u007f/\u0000>K\b`\u0019x\u0014+3Z\u0002q\u0004poI:_1+*Z\u0012_Lx\u0010|\u0013fKc-W?N0I2cYm\u0014)\u000fc\u0018C5Q\u0014B\u0012q\u001d_\u0010w\u0019G\u0005)\u0006N/p\u001fJ\u0018e-O\u001e/\u0006E<nMO?D\u000fT+H\rm%DK|\u0013A",
         "bN(:\u001c\u0007bN?f\u0010\bx\u0005?x\u0010\u001d\u007ftn'I",
         "3v1*\u0003N3v&v\u000fA)=&h\u000fT.Ls7V",
         "#\u007f\u0018{%%=w\u00024G9:j",
         "QG?KE\u001cQG(\u0017I\u0013K\f(\tI\u0006L}|Q\u001a",
         "4Xd85@:Q#02[wPnqlx\u0017g>\u000foN\u001cWs\"o\u0016k\u000f\">\u0010U3M\u001e\u001b\n@jx\u0002\u0012\u0014_+Z9\u001b/F p\u000665b\u0003M! \u0006AaUz&hG\u001dQx\u0004=z-i\fa\u001dD\u0016^.%\u001a\u001d\u0003n\u0012\u0010\u0004\u007f\u0010es\u0013\u0015d\u0016\u0005|2-W4R-\u001c8",
         " P#\u0014:y.Yd\u001c=bcX)]e{\u0003\u00019\u0018\u001aB(BK\u0013j{zD]1\u0001B\u0006\u0002f\bjn?ltM\u0004c7y\u007f.=B;\r]\u001f\u001eOztZL;R7Tw\n?E=~L<\u0015}u\u0000]\u0011\u0019&\u0000P\\ \u0019S\u001c]~\u0001j]#\u0006f#\t&\u000f@U \u0004A#P@\u0014\u0018",
         void.class,
         "\u001aF+(aQ\u0004N1g,K\u001eD(;=A\u001eSs(;K\u001dN>g\u000eP\u001fJ4*\u001dA\u0016B/,!G\u0015",
         "\u007f<\tc\r q5Nk\n;<4\u0003*\u000b8j.\u001f>V\u0015y\u0011T`!?j5QvP=faDM*\u0000h\u0018bG\u0010\nq5Aw\u001d-P;\u007f9\r~q6Hd\u0007!ciJK&~ 4fb !#2a:/.B7R}\u00168]\u0011eL\u000f\u0005s\f\u0017zV\u0007#`Uk\u001e\u0018j#LB\u0017",
         "\\jA\u0003[5\\jV_W:F!VAW/AP\u0007\u001f\u0002d",
         "y1\nkeig9\u0010$8ha5\u001dgeOg\"\u0019k&",
         "SR2Yv\u0002MZ(\u0016>\u0002WP0Q7\u0019\u0017c6]<\u001eZR0]",
         "Kq\u001e\u0014\u0016?Kq\tH\u001a0Q:\tV\u001a%VKX\fCf",
         "&\u0012a\u001a><8\u001a{Uv<\"\u0010c\u0012\u007f'b0x\u0015c<!\u0016e",
         "76\u001b{\u001ds)>\u00014|v)>\u0002tRj",
         "\u0006\u0001aI!0\b\b&A&+E\tk\u0000\t\u000fXU\rb =9\\\u0001ax<\u000536L&l\u001e];h\u001f<'\b-v,3^\f\u0004\u00122\u0011\u0005\b+\\|\u000b(\u000b-V}i \u000b7@&4#)\u0001v&*SQ>C\u0002j\b/xt}o\u001a7xn\u000b/S% e\u001a,3\u0010\"g-k\\\bwr\u0010",
         double.class,
         "xSr\"U\fxSe~Y\u0003b\u0018e`Y\u0016ei7:\rR",
         "V\u0007uesFV\u0007b9\u007fILLb'\u007f\\K=6\u007f(",
         "\u0002\u001085CG\f\u0019\u007f=D\\A\u00182|\u007fL\u000e%[\u000bIL\u00060G<\u0012~\f\f :_b\u0002:$=Oy\\\u0000N<mG?%Z>\u001dM<\u001c&\b\u001fi\u0000\u0002L,@\u0018<$C\u001bM\u001a=\u001a!1O|\u001fFN3Dm+$.?]R\u000b\r$3aDW=R\u000b\\p\u001b\u001ey\u001f\u001a\u0010\u0007D\"\u0015`",
         "\u0001f\u0012Nmy\u001fn\b\u0001%y\u0005d\u0010F,bEA\u0011A x\u0002h\n",
         "(d5M)\t&mrE.\u0012kl?\u0004\u0003*\u0011Gj\u0014x1'KsUs\u0005\rQYp\u0018 4Gb\u001220rq|k\nW#Tcw\u000e\n<0vL\u00143\u0014B\\l,?\u001fy/C3V#xbv$-\u0013WoSs!<t]j\t\u00113epp\u0017\u0015\u000bK\u007fD3/\t`o\u0013\u0018\n Tc\u0010q",
         "NL;\u001dYANL,AUNT\u0007,_U[Sv~\u0000\u0004\u0011",
         "4Q\b~\u0018\u0015*Y\u00121e\u0005*",
         "!7?.\u0002\u000f??%ao\u0015&&(=M\u000e$$",
         "0b!T3v>kf\\4msj+\u001d u\u001cpcp-h\rE?@oa-wen\u0012U\rN6h/@\u001bWaN\u0019x,?lq3r\u0007EzV*a\u001fBK\r0z-?VK(X\u000f?Vx\u0019okUVN\u0018!+RGS7p\u0016b\u007f\u000e\u001etduYs9|\u0005kJ]jR/SzP\u0012",
         "%|3oh@%|$3dO?7$-dZ8Fvs<\u001e",
         "\u0013noZRG\u0018a~\u00158D\fmu^",
         long.class,
         "+LFo;D%E\u0001g<_hDL&(\u001c6A\f6\u0015\\vGQ;+\u001ew^\u00061'g0y8Z\b[3_1n\u0016y$D0I\u0000b\u000bo?K0D\u0005\u001d\u0003E4B\t[+vd}\r~/Jkh._ n'd\t\u001d0h\n@$\u001b*Te^\u0000c]Q\u001c\u001a\u000fE\u001bz6B,{*U\u0003",
         float.class,
         "IC\n\u0019\u001fbBL\u001bVwbLC\b",
         "i\u001dysT\u0004b\u0012h<3\u0006w\u0019hw\b",
         "{ME\u007f!CuD\u0002w&X8EO6\u001c\u0014bo:]$B'aYq\u0012^Ai\u001ct2KdCS{\u0007g \u007fRf\u0000xOY\"g\u001bcao%A\u0012~}iRX\u0010@QR'F\u001bN/_\u0004 ,Unz\bk{ZEi\u0003a\r\u0014xN\u0013T\r]tC=p$\u001cEdXt\u0018BGY\u0000K\u001c",
         "\u001er]3\u0015)\u0010{\u001a;\u00122]zWz9\u0005\u0004R\u001627p<z6m\u0010\u0001\u001cs\"82~EP\u00175\u0005\u0017\u0001 \u0004*I(\u0011d\u001b\b5\u0003=q\u0015\u0019>\t1 \u00064>\t+S\u00144\u001d\u0015\u0000v'\u0019=\u00116`\u001af1\u000f\"u\u0018\u001f6qAp\u001b\bJ\u001f\u0007G92\u001b GBD\u00130#'.6\u0013=",
         "}5VfM\bs<\u0011nJ\u0013>=\\/O\fWcI~n\b\"?Jxm\u000bt\u0019\u0016gJ\u0001]?5^l3(<3C\u001c!g1)@H$( 0=o\u000bj\u00192Hf\f]\u0016\u000b2p\u0016e#6mb\u000evf\u0011as=&&\u0015}S\th99fU\tJ!\u0016Cw)rd\trW0B8\u0019Xc",
         "Xy\u007fl/V\u000f\"iiA\u0005Un@`=\u0007S\u001fir'\u0011Ivzo,\u00133%bm\"\u0015Pg{`\u007fl",
         "Gs\u0011\u000e\u0015iAoPTl1\u0011}\u00167P6\u0001b\u0017]\u001d3Bqj",
         "4lJ=~&4~Uj\u00118e/U\u000e_\u0001%oso~\u0002\u0000cse!\u001f\fZg\bS\u0014.fZ,u,&J\n\u001dn\u0005qsd\u000bv\u001e.Y\u0006%('3=p>K\"\nhA)wg-\\D*(?\u001bR\u00025(,\u0003{q\u001fSf)xu/Q\u0016\u0014{w\bN\u001ey8boz sNsT(6q~\u0001/,%2c:nv9*zY,o4w\u0003",
         "8#I\u0001\"T3i\u0019FY_$n<\\%E\u001eu8Y>W>\u0012OL<_\"q\u0018B\"[BhN\u00035ByoL^+>",
         "o_f?pgwT2>\u001aRWH\fV{k|S`]'9mp\u0002C%YJW9|\u007f8.p:uk8JpggS[bn\r:eYZ}4lgdQ\u000e7;Tm]W\u0012}VzJ_\u0000[B{L`lM^eS\u000f?}hn/s:ZJF}\t\f\\ZkYw->Zps|\u001d\u0007bcb\\8~dpuT]>kerP>ie{v0",
         "g\b\u0006%\u007fa7\u0007^ \u001594J\\9y\u000bb\u000b\u0001n-\\6MY'(;(D\rc\u00153\"SEcr-+\u0007\u0001^z'<O\u00019d.h\u000b<`+f\"\\\u00010$>'6",
         "L/D\"\u0004\u0010T-\u0012;n\u0015H0{{\u000f\u0007J1\u00116\nDYL",
         "\u001a\u001e]N{\u0016\u0002\u001c\u000bW\u0011\u0007\u001e\u0001b\u0017p\u0001\u001c\u0000\bZuB\u000f}\u000b\u001b}ELES\u0015u\u0006s",
         "8\u001d\bx8\u001ce\u001d\u001d>U\u0004{\u0013\u001d,)\u0002}~\\;.\\~@Z'o\u0006\u0007",
         "$7g\u0001AWsa-\u001d0Uy&\u0001\u0012TGyZc\u001aMUi0.\u001f\u000eF\u0014",
         "Gt,!g-\u0005x>3\t7\u0014m,=N'}364j0\u001eq/97IGt,!g-\u0005x>3\t",
         "(:\u001b2r\u001e;.\u000e9\u0000F/;\u001f<ltszEc\u0000Yzy\u0013';^x$\r[",
         "w-OI\u001a\u001e,<^[+B$>@WGppr\u001c\r\u0015'v!O\rF^+!ZK+",
         "?_\u0016EN\u0000h\u0004\u0000@ _=IlEIS,Y\u0014^@F.9\u0002IM\u0006j\u0005U\u001dA\\T",
         "y$\n\u0018\u00182\u007f8KBal+!7L\u0011pB`\u0016E\u0002u!\"\u000fH_\f",
         "i\u001e`+(O0\\u3T\nmPcSm\u0000iCn0:\u000ewG\u000e",
         "@\ton\u0011C\u001a\u0000+}}[@\f>^\u001cC\\66X\u001aBM\u000e<\u0014\u0005\\V\u00064m\u0003OA\u000eQ{\u0006Z^W6e\u000f\u000e\u001aj",
         "\u0015p; J6B+-%$b\u001fr=(^\f\u0012m'8^e\u0001p,:$g\u0018l$+\u001e0Cz!E",
         "U!=+q#\u0014md~\u0015>\u0000=F%o=NM@7S\u0014\u001d-4xX?@MG'KbF{i\u0001U\u0010F!w!.0V(G}e%bqQ%t4o-l\nL>lR=\u0019{dAHW\u0017Y:BKw\u0007i\u001da`|\u001a.9\u001cMV\u0002t:QQl\u0015I\"\u0013VB\bM=@OAE,*Ipm&{$Wt\r\u007fr?Ohn=k2\u0012\u0011",
         "Xj$Ox(\u0019&}\u001a\u001c5\rvnP{,m\u0002QS^\b[\u0007R\u007f&mx\u0000kHB!x6k`C?K6HcblM\u0010uhV\u0000Z:/pd;N\u0014{E`.c:qX!*g&)\u001aaj]\u0002.~d\u001dY!.nX+K&qLr\u001ae3I\u001bY\u0001\u001ceyZq>P\u0017F!%;\u0019'/Z!(Z:\u0014\u0010{7Pd(K!(HZ-Py1A9z^g5!",
         "-7U8|\u0019#fRg\u0016Gkq}@L@)%ZVwN9\u0019LTSm \u0018J`xOy2|6'A+0DV}[~-\by|K<f[yI@\u0004\u000f[Wgf|\u0006\fqZ`)3N6F`\u0001evBG\u001b\u0003\u001aYTWe}\u0011O[jB~;RkKe 6\nO_N!>\u000b\t/I\u007f \rr+Z<=60gG&=UgiY\"]\\trK5`O`g@G",
         "OUo\u001fdX\u0018\u000ey\u001a\n\u001eCwt\u0001vb\u001bPzGg\u001bFPo\u0001\n",
         "\u001c'\u0015\u000b8UG6\u0004\u0019\t\tO4\u001a\u0015e;\u0018rAN6l\u001b#B\u000f2\u0017\u001f0\u0001\u0012\tVE,\u0019\u000bj\u0014\\!Dr",
         "-\u0010ZHtV4T\u0010L\u0014B>\u000fVASRWRZIu\\4\u0005TWq<-\u0010ZHtV4T\u0010L\u0014",
         "k7W-I0`!\u0015>s0k'\t2\u001f\u0002<eSlNU<<\r6\n6~%\u0000ks",
         "cOmRLO8\u0015rJr\u0016~\u0004Vc#\u0018\u0000\u0015l\u007f\u0014\u00122KcC\u0013\u000e\u001cySF>\t\u000eF6N\u000fI\u001ecS_>\u0015*Ar\\;8=ms\u0018\u0013\u000f/z2^K\f9z;|\u00176\u0019yH\u001b)\u000fmUk|\u0018\u001e\u0015s{z\"*\bMLH\u0011!)mmz\u000e(<Vq\u001cM5\u0018IO#K\u00027Ij@\u001c\f)M\nN\u0017\u0001 CjO\t\fh(c\u0013\u001eJm\u0010;\u001d\u0016\tR",
         "I\u001a\b\u0006\u0012;M\tK\u001b)%\u001d\rP\u001cE\u0017J@\u000fB\u0014@NO\n\u0000C}\u001e@R\u0005)+\u0016\u000bU\u0015\u0013|M\u001dP{",
         "%\"Qn]\u0006dn\b;9\u001bp>\u0007?T<\u0005`=1e\u001c=lP?vN\u001c_\u0018x\u0006.7X/of\u0015\u001cV\u0001cg$7j\\LG\u001cfV1g_D`y-~d9ek1a\b\u000f:|\u000bnd.6(;MCD\u0002]\u0000;\u0003G\u0004r\u000e0\t%\rbPNV;\u001f(\u0018Z\u00042\u0000~ \u0000\u0000\u0015doZ{\u0004\u0006'ra9H\u001b=r\u0002nF\u00059\u0012[g]\u001d%q\u0019~P@\\",
         "\u0015cV\bOX@~YPuZ\u0005?5!$T{.\u000f=\u0013^Ip\u0000\u0001\u0014BgB0\u00049Eu}U\f\b\u0005eX0\u001d9YQz\u0011\u001e<tFV\u0010Z\u0014CTAQ\u001cL@BAX>\u0010zbB+Y.C\u0016n\b>\u001fRnH\u00188%fsv/\n\u0016mRV\u000e8\tdGm\u0012^Jycr,aK\u0001\u0013h\u0003\\\u001b\u000eKmi_K\u0005RyT\u000fD]W\u0013S\u0006\u0011\\Pp\u0011\u001f\u001c\u0001)",
         "/\u000eVy~WxZZ#@\f;*_>-k}\u0006F*=\u00010\u0003\u00059@W \u001aT8*\u001a%YGE",
         "J;*poM\u0014)3jRS^\r5}=VH=R(5VF(1j,[\u001bQ",
         "M\u001aT\u000el\u0014\u0016\u000bE\u001c]H\u001e\t[\u00101zCN\u0001O]\u0014\u0018MFL&\u0010\u000b\u000e[w0AM\r\u0001\u0012;W\u000f\u001e;",
         "`a`xF6 |`x;c7=TgA`yMRu}I*-&:vbwMUee?q{{C{Mq!ec\u0000ma(U?KxUqCgZiX-~Hbc[R/[U9vHEUwguKeEG@V`nX\u0000d+MD@ZgfQ~Wg\u007f$VPJc`wOS\u0007\u0002w~p\u007fdUy`t\u001f=\\bxh|\u007fEo%\u0011",
         "+\u0013C92)pI\\!\fp6X\u0018/=[gHK\u0002kj^6D\u000bOJF\u0019f/6ZXHY+a+gDC-M_A6g'jXA%Y8Jde\u0005H\u0005fT'\u0011F\u0006qu{:o\u0016gnh.O1KE+*E\bUZ+\u0011kyQQu\bI\u0010FMxJ`&s\\B=]H5~\"\t\u001f31ma\u0014$q}p{\u0014G&sn\u007ftMx`,%L\u0015vho\u001a",
         "FPDV\u0003_\u0011QDV?E\u001b\u0012JVSwK^\u0010\u0000?\u001eHTQ[\u0002NG\fT1",
         "i`6+Hsng& 1)d{;5]\u001b47ac1r7= 8\f\"8e%R",
         "\u000269am\u0003\u001f=<d\u0017_\u000e,2i{mYlo7*:Z;js,A^()n\u0017",
         "S\u0004=n?\u0015\u0003\u000bekUM\u0000Fgr9\u007fV\u0007:*e(\u0002AblhO\u001cH6(U\u0016S\u0000|\u007fhF\\Xy\u0015",
         "E^\u0016\u0006\u0019CV\u0016\u0013\tw]\b\u00032\u000b=\\HJ\u000f&<iNc\u0003\u0004LFZtS\u0000,J@\u001e,\u0019\u001b}fD\u000bZGadU\u000f\u001b(\u0003Me\u000f28c\u0019jQY\u000b\tET3!\u0012EfD6\"\u0016qDV2\\\r@FB\")\u0018r@`\u0014=\r^XT\u0016\u0007LU\u0015t\u0010\u00031\u0000OM\u0012`NIAN\r\u0003\u0019G_JmZ\u0010\\GV\u000e\u0018\tQ\u001a/",
         "\u0014P9S\u0017\u000bC\u000b/VyT\u0016NCUAS\u001a\f<L\u001fU\u001b6(P\u0003T\u0011\f\u007f\u000b\u0015Q\u007f",
         "\u0016\u001d\u0019!EfH\u0000Ec{3YV'z040'4E\u001b\u000b\u0016'\u0017d\u0000\u0011K&N^\u00183\u0014 \u000ey<$L$'VK\u00185\u0004#~\u0018<4*%xD?8>\u0012Q4k8@Ev\u001d\u001f\u0011\u000b\u0018a\u001e\u0018:=F*\u0010\b\u0011\u001d\u000f#G\u0006\u001c\u0001:\"*\u00179%,]$&*G'^A\u0011(\u001bN\u001a\u001f;\t\u001f\u0005+\u0012-JF~#\n3\u0014\u001a\u001dt\u0004-\u0010z\u001b&\u0015.\tDBd\u00006u",
         "\u0016Z\u0018}4\u0004FM\u0002\u00172R[t\u0015+\u0015G\u001eu\u0003l\u001a\u0012\u0018j!Q\rB\tQ\u0014)1\u0001H`\u001dR<\u0013:I4SlC=\u0000\"Zk8\u0015@?Ff9\u0014~!+,!7]\u001aQk\u0002.i4o\u001c5O\u000f>|lE\b`\u001f&\u000e/\u0007o2M\u0006&8\u000f\u0017Xk\u001d,B<G\u0018B\tBs.<F\n\u000b\b*/\u0005\u00170Jf2\u001f\u0017S\u001dh,\u001bw\n\u0014s4\u0007\u0014H\r~i~",
         "GA\r\u0005k^\u0005M\u001f\u0017\u0005P\u001a[\u0014\u0019l\\#U\u0014\th:G[\u0014\u0017|Y\u0005B\u0019J\u0005",
         "\u001cxxs#g\u0007qmqCt\u001etib9~\u001f~\u0011h{}\u001c+nq%{\u001d\u0011tb*g\u0019iok?ey",
         "$\"{\u000fO\u000f\u007fxd\u0017qV9if2*q_<A#N\ts\u007fD\u001c-IG;-\"\u000bI$\u0007s3\u0012Pu'\u007f?;\rs\u0003$D\u0000u|\u0014E8(}X\u0001F\u001f\u000eKl's\u000e\u0014ZD\u0019^G1Qn\ta=(jl*QN=\u000b{>&>6b^\u000fG\u0000\u0010be\u0014~76Hs5E~HBp$|\u001d\u001fLn \u001cG\u001a\u000bh~gC\tHuE",
         "u#VKYm(#C\r4u1\r\\\u000eHeJz^\u0012Wm)8G\u001f\n\u0014",
         "QV\fv3\u0006\bY\u0006vI_\u001b\u0014G\u001a0Y~qup0Wvbn:\u000b|M\u0001v5u_\u000er~(\u0012GgcD\u0016\u0018\u0006Y\u0007A%\u0018Bi}W9r\u007f~b\u0004\u0005\rKm_cw5v\u000eh{'\u000fGrc[\u000fw@lSX&tUY\u0007_\u0019\u0003~hBd&\nXVW\\0\u0002UgfFKpKRY\\('EL]<+.WNA\u0003,)GE8",
         "\u001e4\u0012[cwN#\b1e!S# oPvO4\u0003\u000b;C\u001b0&{lN55\u0013O\u007fi?;+\u0001o\u007f8!\u0003m]@# \bVmIO\u0000Dm^M4=EcI_\u0010;=CQQ\u001d$F\u000e~<\u0005:FJ8M\u0016:\u0016_Z2?n\u0019cla\r0#W9V3\u00037I\u007fk\u0002\u0015yW|cC,\u0000\rgw\u0010^@@el\u001f=\u0017N{h\u007fd\u001eUct\u001c&\u0007X>\r",
         "\u0000SZV\":\u0004@\u0019K\u0019$TD\u0002Lu\u0016\u0000\u0000Z\u001b%A\u0000SZV\":\u0004@\u0019K\u0019",
         "X{B\fHA_|R\u00071\u001bU`O\u0012])\u0002$\u0013I\u0001~\u0002{K\u0016H\u001d@bFK1",
         "h\u001aSM\u0015\u00101XFUiUq\\P\\\f.f@GP\u0007\u00141\u001bQUi",
         "tJ\u00063Tf/\u0010\u0019+j?i\u0001\u000e\u001a$&\u001d\u0016^!\u0007&\u0017k\r&2%8`*\u0001!<\u0001\u001dY)(7\bu<2:3?N\u0000\u0013[7\u007fC\u001d&\u0011`\u0018m9\u001f\u0018\u001bzA%\"U\u0017\u0002\u001dP\r\u000f\u000b\u001aR\u001d\u0000*\u0017:JY>;1{n\u0007\u00198\u0014,`$ :\u001c.sY005\u007fw&BS1}PZ9W\">Ma{\u001b?$M\u0002,\u0015! -\br\u0006cz\u0015P|\u000e E",
         "}\u0017r2[r&Mm*e+`\\-\u0011&\u0000<\tU=%*\u001d9J38p\u0010\ns=)r\u0006\u0016d\u001c\u00183\u0007Id\f*<7(N\u0006\u001d\u0004w,e|:\u007f}Az#\u0015\n&6ks5\b\u001c/Zr\u0001u\u001cN%%\u0007\u0012\u001c({\u0001 \u0003,\u0019-y+u/=-\u001c!(1>Jx\u0015~(H{C\\?)\u0011u \u000b17\u0015\u0015z\u000ev1Kn~\u001d5,p",
         "I8p\u0019Ci\u0017%,[}<\u0006sRi\u001d\u001bE=]MG9{oN\u0018\u001e\u000bN\u0018uYA?\u0010c|e1\u001ep\u0000[\u007f\u0001\u0015\u001a\u0012+\u001e\u001e`\u001a8Xb\u001a\u001aVgJI\u00026UgMF:#n\u0014*X78\u0014:{\u001e\u0003\u001dr!q@\u0007\u0002fbz{\u0011\u001c\u001b;E{=\u0005p\u0004Sy:\u001dl4S\"\u00194V:l\u0013\u0014\"\u0015c\u0017GA7R#)\u001e\u0003\"J_"
      };
      m = var4;
      String[] var5 = new String[98];
      var5[2] = "java/lang/Integer";
      var5[3] = "java/lang/Boolean";
      var5[14] = "java/lang/Void";
      var5[24] = "java/lang/Double";
      var5[36] = "java/lang/Long";
      var5[38] = "java/lang/Float";
      n = var5;
   }
}
