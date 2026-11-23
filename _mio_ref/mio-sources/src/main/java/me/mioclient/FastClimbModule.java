package me.mioclient;

import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class FastClimbModule extends Module {
   private static AntiCheatModule m$$OrgyuiVsFTcGpCfcIb196PVWQ3gI0sREjb5uRVzv6nd4ieEUwspyAv9eozKA4U6zLSLqzrXifXVKUWTCAjFOeL0MKZqWaknVq;
   public MioType0042 m$$1z5m38uhaJMPPUQGiIoH3Wldgli0559pLzei0Cu9FisbrYrQPV5pUb9XpzYRvUKikj2dz5CbC9Szh8uryTX8iX4HGfvLh71qQ;
   public MioType0042 m$$zjSWmwfKFnFcX5xgDNBi1Wv5mVzVMUlBkJaYDadqENDlwti9qkuD9oAW5ezBCP1zdjjNdAd856MfQfWBTjn4VuxWXnKFmYz3f;
   private boolean m$$uffgqk20hEYCSWNCyDORtfl4kX3vJQvEFPc5MCT4QDOsNdnneZlXQL6RQUsSvOF1RhmsEKe0bJgrHkW9fpxIlTKY3GX390egg;

   public FastClimbModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.MOVEMENT);
      FastClimbModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      MioType0042 var10000 = this.m$$1z5m38uhaJMPPUQGiIoH3Wldgli0559pLzei0Cu9FisbrYrQPV5pUb9XpzYRvUKikj2dz5CbC9Szh8uryTX8iX4HGfvLh71qQ;
      String var10001 = recoveredText$2();
      MioEnum0731 var4 = MioEnum0731.MIN;
      String var3 = var10001;
      MioType0042 var2 = var10000;
      var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0515 var1) {
      MioType0515 var2 = var1;
      if (var2.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() == MioEnum0880.Pre) {
         int var4 = 786688282;
         FastClimbModule var3 = this;
         var3.m$$7eJaqVy52u0ZQ1HlT7WWialvg3qmQuGfWhpQg3fahIYOt9hJKerskN0vCv7RJbJHj2FH5d51At6dDfBjQC6m3F3gdIZKfbosm(var4);
      }

      MioType0515 var5 = var1;
      if (var5.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() != MioEnum0880.Post) {
         int var6 = -1555323580;
         if (MioType0626.m$$RN5ZXlxS4VnXkZ8r9mXb4UaZenDRRxerDnJRMwfs7eeNqflY7pnS6XiVRrg4WwZFfhD5P5d6Cj5VXBpghCNepGrLSoJFa8bXh(var6)) {
            int var8 = -976033382;
            FastClimbModule var7 = this;
            if (!var7.m$$0QhKZRWGjxfvQm1rZHsu5I4z3O5V1IvAYsa3FSRGDqom86lFjdHp00snSQqGjiyNRGAbqBMl2I0PV6CpbDQIfV13ok8Zsihbw(var8)) {
               return;
            }

            ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Box var10000 = ((Entity)var9).getBoundingBox();
            long var10 = 4591870180066957722L;
            double var13 = 0.1;
            Box var12 = var10000;
            Box var15 = var12.expand(var13);
            Stream var22 = BlockPos.stream(var15);
            Function<BlockPos, BlockPos> lambdaLocal17 = BlockPos::toImmutable;
            Stream var16 = var22;
            Stream var23 = var16.map(lambdaLocal17);
            Predicate<BlockPos> lambdaLocal19 = this::m$$iJ3keIJPFMSwQY3nHndeUnfkrB0lyN1xkQCzF23cDor7WVazbedxUdP2f0JCNFz6BiuVeRFJz2EMQU10MeSs3AQvrhT7h0ruX;
            Stream var18 = var23;
            Stream var24 = var18.filter(lambdaLocal19);
            Consumer<BlockPos> lambdaLocal21 = var0 -> {
               AntiCheatModule var10000x = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
               int var2x = -780296236;
               AntiCheatModule var1x = var10000x;
               if (!var1x.m$$ChrnjTEzNG9415EldTBjV1bblLHCb8rl3cr1B0xvFhThigK4iGQmHK8Tf7eQRZDifRrJtNEyyW3j8TSOiiuHiXTq7OGEPndVD(var2x)) {
                  Direction var5x = Direction.UP;
                  BlockPos var4x = var0;
                  Action var3x = Action.ABORT_DESTROY_BLOCK;
                  MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3x, var4x, var5x);
               }

               Direction var8x = Direction.UP;
               BlockPos var7x = var0;
               Action var6x = Action.STOP_DESTROY_BLOCK;
               MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6x, var7x, var8x);
            };
            Stream var20 = var24;
            var20.forEach(lambdaLocal21);
            return;
         }
      }
   }

   public boolean m$$0QhKZRWGjxfvQm1rZHsu5I4z3O5V1IvAYsa3FSRGDqom86lFjdHp00snSQqGjiyNRGAbqBMl2I0PV6CpbDQIfV13ok8Zsihbw(int var1) {
      FastClimbModule var2 = this;
      if (var2.isToggled()) {
         MioType0042 var3 = this.m$$zjSWmwfKFnFcX5xgDNBi1Wv5mVzVMUlBkJaYDadqENDlwti9qkuD9oAW5ezBCP1zdjjNdAd856MfQfWBTjn4VuxWXnKFmYz3f;
         Boolean var4 = (Boolean)var3.getValue();
         if (var4 || this.m$$uffgqk20hEYCSWNCyDORtfl4kX3vJQvEFPc5MCT4QDOsNdnneZlXQL6RQUsSvOF1RhmsEKe0bJgrHkW9fpxIlTKY3GX390egg) {
            return true;
         }
      }

      return false;
   }

   private void m$$7eJaqVy52u0ZQ1HlT7WWialvg3qmQuGfWhpQg3fahIYOt9hJKerskN0vCv7RJbJHj2FH5d51At6dDfBjQC6m3F3gdIZKfbosm(int var1) {
      ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (((Entity)var5).isOnGround()) {
         boolean var2 = false;
         ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         Box var10000 = ((Entity)var6).getBoundingBox();
         long var7 = 4591870180066957722L;
         double var10 = 0.1;
         Box var9 = var10000;
         Box var12 = var9.expand(var10);
         Iterable var13 = BlockPos.iterate(var12);
         Iterator var3 = var13.iterator();

         while (true) {
            Iterator var14 = var3;
            if (!var14.hasNext()) {
               break;
            }

            Iterator var15 = var3;
            BlockPos var4 = (BlockPos)var15.next();
            BlockPos var17 = var4;
            FastClimbModule var16 = this;
            if (var16.m$$iJ3keIJPFMSwQY3nHndeUnfkrB0lyN1xkQCzF23cDor7WVazbedxUdP2f0JCNFz6BiuVeRFJz2EMQU10MeSs3AQvrhT7h0ruX(var17)) {
               var2 = true;
               break;
            }
         }

         this.m$$uffgqk20hEYCSWNCyDORtfl4kX3vJQvEFPc5MCT4QDOsNdnneZlXQL6RQUsSvOF1RhmsEKe0bJgrHkW9fpxIlTKY3GX390egg = var2;
      }
   }

   private boolean m$$iJ3keIJPFMSwQY3nHndeUnfkrB0lyN1xkQCzF23cDor7WVazbedxUdP2f0JCNFz6BiuVeRFJz2EMQU10MeSs3AQvrhT7h0ruX(BlockPos var1) {
      BlockPos var4 = var1;
      ClientWorld var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var2 = ((World)var3).getBlockState(var4);
      TagKey var6 = BlockTags.CLIMBABLE;
      BlockState var5 = var2;
      if (!((AbstractBlockState)var5).isIn(var6)) {
         return false;
      }

      ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Vec3d var8 = ((Entity)var7).getEntityPos();
      return BlockPos.ofFloored((Position)var8).equals(var1);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "FastClimb";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Makes you climb faster.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Ignore";
   }
}
