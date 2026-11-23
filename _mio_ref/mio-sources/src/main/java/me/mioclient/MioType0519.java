package me.mioclient;

import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public final class MioType0519 extends MioType1523 {
   public MioType0519(AutoMineModule var1) {
      super(var1);
   }

   @Override
   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0206 var1) {
      int var8 = -80891341;
      AutoMineModule var7 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq;
      boolean var2 = var7.m$$WcBldmjNCYbDfl3vvS6hSzl9IqdMJcn28QHrjsW3aBjZGS5M41t9isVImuJcSJiAhqW4rpjeGAgBlGqUrntsso3e9SukN0cjw(var8);
      int var10 = -1536874292;
      MioType1784 var9 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$mTj1yXzDfempgMy0fQQsR7WgAJHuCqMgN91KAxBfalgXf9eFeeTR8UYVWyMwvmWaJgGfN8H8fWOrbz5OiWZ8VZQMihKUAPnOh;
      PlayerEntity var3 = var9.m$$sYqkAAA3qeIRZyJNr1Bv4m1BJkSuXSpUY4f7ufYpVMcz3MAR0FLyRoW4tD1XOdNuMSoL6rScle5gf7kZBLWrPeKjighsCgXVr(var10);
      if (var3 != null) {
         PlayerEntity var11 = var3;
         double var12 = ((Entity)var11).getY();
         float var10000 = (float)Math.round(var12);
         int var14 = 1056964608;
         float var4 = var10000 + 0.5F;
         PlayerEntity var15 = var3;
         Box var45 = ((Entity)var15).getBoundingBox();
         double var21;
         double var10001 = var21 = -MioType0725.m$$xKPTRfnvQ8e4cz8ltPsNjeMSRqX6qYDZAym2ckjvL1SuMNERu9ZP8Q9kJlUWkVk0WDxEd58tlgc3NilDUuOsy2cFNjylvGtAb;
         double var19 = 0.0;
         double var17 = var10001;
         Box var16 = var45;
         Box var46 = var16.expand(var17, var19, var21);
         double var24 = var4;
         Box var23 = var46;
         Box var47 = var23.withMinY(var24);
         double var27 = var4;
         Box var26 = var47;
         Box var29 = var26.withMaxY(var27);
         Stream var48 = BlockPos.stream(var29);
         Function<BlockPos, BlockPos> lambdaLocal31 = BlockPos::toImmutable;
         Stream var30 = var48;
         Stream var49 = var30.map(lambdaLocal31);
         Predicate<BlockPos> lambdaLocal33 = var1x -> {
            BlockPos var3x = var1x;
            MioType0519 var2x = this;
            return var2x.m$$yKKu9FKqCeJjAyraGzakFTRgRlKZD1UrW3IqDcX2whQOJ7Embwoi9iFqdQqGRCWa4xanTBDADTDvvSyGQLLmgrZFCbQ63V2WZ(var3x);
         };
         Stream var32 = var49;
         Stream var50 = var32.filter(lambdaLocal33);
         Predicate<BlockPos> lambdaLocal35 = var0 -> {
            BlockPos var3x = var0;
            ClientWorld var2x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            BlockState var4x = ((World)var2x).getBlockState(var3x);
            Block var1x = ((AbstractBlockState)var4x).getBlock();
            Block var5x = var1x;
            float var10000x = var5x.getBlastResistance();
            int var6x = 1142292480;
            return var10000x >= 600.0F && var1x != Blocks.COBWEB && var1x != Blocks.ANVIL;
         };
         Stream var34 = var50;
         Stream var51 = var34.filter(lambdaLocal35);
         Function<BlockPos, Double> lambdaLocal36 = var2x -> {
            int var5x = 977366956;
            BlockPos var4x = var2x;
            MioType0519 var3x = this;
            if (var3x.m$$Ln4J1aMxsEdgRZNR4vio6nw7XfMceEqOL35B8YE4NjxDY9OkFZ4sWHeaN4tQQOpCC07Ec33wXd9QYxWIRYPG7lG4kSzGXG4vz(var4x, var5x)) {
               long var6x = -4616189618054758400L;
               double var8x = -1.0;
               return var8x;
            } else {
               BlockPos var10x = var2x;
               Vec3d var12x = var10x.toCenterPos();
               PlayerEntity var11x = var3;
               double var13 = ((Entity)var11x).squaredDistanceTo(var12x);
               return var13;
            }
         };
         Comparator var38 = Comparator.comparing(lambdaLocal36);
         Stream var37 = var51;
         Stream var39 = var37.sorted(var38);
         List var5 = var39.toList();
         List var40 = var5;
         if (!var40.isEmpty()) {
            short var6 = 700;
            if (var2) {
               List var41 = var5;
               if (var41.size() == 1) {
                  var6 = 500;
               }
            }

            Consumer<MioType0206> lambdaLocal44 = var2x -> {
               if (!var2) {
                  List var3x = var5;
                  BlockPos var23x = (BlockPos)var3x.getFirst();
                  int var6x = -1681455399;
                  BlockPos var5x = var23x;
                  MioType0206 var4x = var2x;
                  var4x.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var5x, var6x);
               } else {
                  List var7x = var5;
                  if (var7x.size() == 1) {
                     List var8x = var5;
                     BlockPos var10001x = (BlockPos)var8x.getFirst();
                     int var11x = 1160696203;
                     BlockPos var10x = var10001x;
                     MioType0206 var9x = var2x;
                     var9x.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq(var10x, var11x);
                  } else {
                     List var12x = var5;
                     BlockPos var21x = (BlockPos)var12x.getFirst();
                     int var15x = -1681455399;
                     BlockPos var14x = var21x;
                     MioType0206 var13 = var2x;
                     var13.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var14x, var15x);
                     byte var17x = 1;
                     List var16x = var5;
                     var21x = (BlockPos)var16x.get(var17x);
                     int var20 = 1160696203;
                     BlockPos var19x = var21x;
                     MioType0206 var18 = var2x;
                     var18.m$$4o9Fu4gBowLJhKKWTeJo2GJ4uke6u8omIBSJKgnESYuxNywydEbI5mjFuhiFCVcszRcqOX9ViHQG9mG9ULgtePBPj6LfwAPAq(var19x, var20);
                  }
               }
            };
            short var43 = var6;
            MioType0206 var42 = var1;
            var42.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var43, lambdaLocal44);
         }
      }
   }

   @Override
   public boolean m$$HyVGf3nMYUvwiuXeuPamad4XDka6e4IOyhm0ptAeNs4nsVbuTRu8JQqfDAIS0IxdzgFaxO9JGL80KqY2poYLQ1zMkex3fUCVB() {
      MioType0042 var1 = this.m$$hDihXa4SndazoXm2aeDfUg8YHKsiR6pDsOIShmSP4LgI06jVhJqeLh8mhCy4KP2HQw7aQyJTTGmeodksHiLvbE6LPTMFHRCgq.m$$MGWlTB2C9mLB78auLYCix4IumdL8vNFzzEXVOeZ2lhekkA6SBuYFoqicFtg8VECrE3T0dp5TrmyXHk47JCwJoTFVt9Fja0l9q;
      Boolean var2 = (Boolean)var1.getValue();
      return var2;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
