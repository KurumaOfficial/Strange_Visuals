package me.mioclient;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.FluidBlock;
import net.minecraft.block.Portal;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.math.Direction.Type;
import net.minecraft.world.World;

public final class MioType1494 implements MioContract1416 {
   private static final Direction[] m$$SVyld1wMFw6mC9eb7ZbzXY6GqgzkGzeAee2rYFrhW9oFpD5MIKFw0jVoJVFMXh7OYzALJG3UoPngPF5gavvec3YlSkDj5p6NJ;
   private static final ScheduledExecutorService m$$FFXsHCkXeTg6cNWD8zj76qN1W8TEay1DSk4Whz3lPfNHMMkJdNlPGewxDW9uxLvgapUuacNRep2JAWEywLq0YxF1CejaNKX0m = Executors.newSingleThreadScheduledExecutor();
   private static final Mutable m$$5wkfCGuXAgWOuunI0Y8Hf9SqoP85wRpbf2mQtGvDR0JoCInJyHorz2BvuABP34ByzQoeRxOgSZF2WhrgEW8z9eb4zBCjGSVMG = new Mutable();
   private volatile List m$$71GAhHWvebzVsZDkGCG3Vg6h0oVj6yBOcOzm9mRh6SJKlc2xXGyCEfbFZIETkjKTvSWU1ZdRwNBh0RmouV7uM3rqBsQydb6QB = new ArrayList();
   private boolean m$$thyMgIMtAcqO6mQhXT07Br9OLzX7EgcNbEWIgsSg8PU6Jp2ERVqCaGKrxCrvpdIKgdky8FkMCweib0PsigEE38Ekn9aDGeYtY;
   private static int protectionSeed = -790272571;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType1494() {
      MioType1494 var2 = this;
      MioType0280 var1 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var1.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var2);
      ScheduledExecutorService var10000 = m$$FFXsHCkXeTg6cNWD8zj76qN1W8TEay1DSk4Whz3lPfNHMMkJdNlPGewxDW9uxLvgapUuacNRep2JAWEywLq0YxF1CejaNKX0m;
      MioType0834 var10001 = new MioType0834(this);
      TimeUnit var9 = TimeUnit.MILLISECONDS;
      long var7 = 50L;
      long var5 = 0L;
      MioType0834 var4 = var10001;
      ScheduledExecutorService var3 = var10000;
      var3.scheduleAtFixedRate(var4, var5, var7, var9);
   }

   public boolean m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(BlockPos var1, int var2) {
      Box var4 = new Box(var1);
      MioType1494 var3 = this;
      return var3.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var4);
   }

   private boolean m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(Box var1) {
      List var2 = this.m$$71GAhHWvebzVsZDkGCG3Vg6h0oVj6yBOcOzm9mRh6SJKlc2xXGyCEfbFZIETkjKTvSWU1ZdRwNBh0RmouV7uM3rqBsQydb6QB;
      Stream var10000 = var2.stream();
      Predicate<MioType0045> lambdaLocal4 = var1x -> {
         int var3x = 456285739;
         MioType0045 var2x = var1x;
         Box var10000x = var2x.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var3x);
         Box var5 = var1;
         Box var4x = var10000x;
         return var4x.intersects(var5);
      };
      Stream var3 = var10000;
      return var3.anyMatch(lambdaLocal4);
   }

   public MioType0045 m$$yyYUL0emL1sF6wvglXfcSrC5Ea8SJzIZnx95r5X3bctdQRJgeYfaeqJv4oldsTxEF43Ug8NferELIuDUuYMi2NbcwFUE1BTsB(BlockPos var1, int var2) {
      Box var10001 = new Box(var1);
      int var5 = ((1497853587 + (protectionSeed ^ var2) ^ 26) >>> 10 | (1497853587 + (protectionSeed ^ var2) ^ 26) << 22) - (var2 << 14) ^ 855638;
      Box var4 = var10001;
      MioType1494 var3 = this;
      return var3.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var4, var5);
   }

   private MioType0045 m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(Box var1, int var2) {
      List var3 = this.m$$71GAhHWvebzVsZDkGCG3Vg6h0oVj6yBOcOzm9mRh6SJKlc2xXGyCEfbFZIETkjKTvSWU1ZdRwNBh0RmouV7uM3rqBsQydb6QB;
      Stream var10000 = var3.stream();
      Predicate<MioType0045> lambdaLocal5 = var1x -> {
         int var3x = 456285739;
         MioType0045 var2x = var1x;
         Box var10000x = var2x.m$$g48CdjJPw8qi1rlybIiibhPzN44VAR9wFlXk1AoS0x9o4dQC54Ovzxa3PX8Nxg85rkV14GeBsEg7w7vakDwowrTnpgYMyhwHC(var3x);
         Box var5x = var1;
         Box var4x = var10000x;
         return var4x.intersects(var5x);
      };
      Stream var4 = var10000;
      Stream var6 = var4.filter(lambdaLocal5);
      Optional var9 = var6.findFirst();
      Object var8 = null;
      Optional var7 = var9;
      return (MioType0045)var7.orElse(var8);
   }

   static me.mioclient.MioType0045 m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(net.minecraft.util.math.BlockPos blockPos, net.minecraft.util.math.Direction direction, int n) {
        net.minecraft.util.math.Box box;
        net.minecraft.block.BlockState blockState;
        net.minecraft.block.BlockState blockState2;
        net.minecraft.util.math.BlockPos blockPos2 = blockPos;
        net.minecraft.util.math.BlockPos.Mutable mutable = m$$5wkfCGuXAgWOuunI0Y8Hf9SqoP85wRpbf2mQtGvDR0JoCInJyHorz2BvuABP34ByzQoeRxOgSZF2WhrgEW8z9eb4zBCjGSVMG;
        mutable.set(blockPos2);
        int n2 = ((845033098 + n >>> 15 | 845033098 + n << 17) ^ n >>> 4) - protectionSeed;
        net.minecraft.util.math.BlockPos.Mutable mutable2 = m$$5wkfCGuXAgWOuunI0Y8Hf9SqoP85wRpbf2mQtGvDR0JoCInJyHorz2BvuABP34ByzQoeRxOgSZF2WhrgEW8z9eb4zBCjGSVMG;
        if (me.mioclient.MioType0298.m$$IAD5RLJVaWKIvQ9TtMQpINmfEndsj9qgC4zZ3vaG8pkcxVGpKh4cNJjskh7bu8Bp63RaEZLrBqIzKejSg5zmn8A2s8H1XpkTj(mutable2, n2)) {
            return null;
        }
        net.minecraft.util.math.Direction direction2 = net.minecraft.util.math.Direction.DOWN;
        net.minecraft.util.math.BlockPos.Mutable mutable3 = m$$5wkfCGuXAgWOuunI0Y8Hf9SqoP85wRpbf2mQtGvDR0JoCInJyHorz2BvuABP34ByzQoeRxOgSZF2WhrgEW8z9eb4zBCjGSVMG;
        mutable3.move(direction2);
        net.minecraft.util.math.BlockPos.Mutable mutable4 = m$$5wkfCGuXAgWOuunI0Y8Hf9SqoP85wRpbf2mQtGvDR0JoCInJyHorz2BvuABP34ByzQoeRxOgSZF2WhrgEW8z9eb4zBCjGSVMG;
        net.minecraft.client.world.ClientWorld clientWorld = MioType1494.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
        net.minecraft.block.BlockState blockState3 = ((net.minecraft.world.World)clientWorld).getBlockState(mutable4);
        int n3 = (-662431230 + (~n & protectionSeed) ^ n >>> 3) - 1133877012;
        net.minecraft.block.BlockState blockState4 = blockState3;
        if (!me.mioclient.MioType0298.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(blockState4, n3) || ((net.minecraft.block.AbstractBlock.AbstractBlockState)(blockState2 = blockState3)).getBlock() instanceof net.minecraft.block.Portal || ((net.minecraft.block.AbstractBlock.AbstractBlockState)(blockState = blockState3)).getBlock() instanceof net.minecraft.block.FluidBlock) {
            return null;
        }
        int n4 = ((((0xBAE0818E ^ protectionSeed + n) >>> 7 | (0xBAE0818E ^ protectionSeed + n) << 25) ^ n) >>> 3 | (((0xBAE0818E ^ protectionSeed + n) >>> 7 | (0xBAE0818E ^ protectionSeed + n) << 25) ^ n) << 29) ^ protectionSeed;
        net.minecraft.util.math.Direction direction3 = net.minecraft.util.math.Direction.UP;
        net.minecraft.util.math.BlockPos.Mutable mutable5 = m$$5wkfCGuXAgWOuunI0Y8Hf9SqoP85wRpbf2mQtGvDR0JoCInJyHorz2BvuABP34ByzQoeRxOgSZF2WhrgEW8z9eb4zBCjGSVMG;
        mutable5.move(direction3, n4);
        int n5 = (-1042041117 + (~n & protectionSeed) ^ n >>> 3) - 1133877012;
        net.minecraft.util.math.BlockPos.Mutable mutable6 = m$$5wkfCGuXAgWOuunI0Y8Hf9SqoP85wRpbf2mQtGvDR0JoCInJyHorz2BvuABP34ByzQoeRxOgSZF2WhrgEW8z9eb4zBCjGSVMG;
        if (me.mioclient.MioType0298.m$$jtBtLsnn1ifZ2fpjP6N0dVazrQT5w4mZffHQFmSVlkyKl8SiDG2tPYVxSGs2yyIyWrCkxxu4yETlADJnQikRqVOn1WIEMIpjb(mutable6, n5)) {
            return null;
        }
        net.minecraft.util.math.Direction direction4 = net.minecraft.util.math.Direction.UP;
        net.minecraft.util.math.BlockPos.Mutable mutable7 = m$$5wkfCGuXAgWOuunI0Y8Hf9SqoP85wRpbf2mQtGvDR0JoCInJyHorz2BvuABP34ByzQoeRxOgSZF2WhrgEW8z9eb4zBCjGSVMG;
        int n6 = (-1042041117 + (~n & protectionSeed) ^ n >>> 3) - 1133877012;
        net.minecraft.util.math.BlockPos.Mutable mutable8 = mutable7.move(direction4);
        boolean bl = me.mioclient.MioType0298.m$$jtBtLsnn1ifZ2fpjP6N0dVazrQT5w4mZffHQFmSVlkyKl8SiDG2tPYVxSGs2yyIyWrCkxxu4yETlADJnQikRqVOn1WIEMIpjb(mutable8, n6);
        net.minecraft.block.BlockState blockState5 = blockState3;
        int n7 = ((245375562 + n >>> 5 | 245375562 + n << 27) ^ n >>> 8) - protectionSeed;
        me.mioclient.MioType0045.MioEnum0046 mioEnum0046 = me.mioclient.MioType0298.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(blockState5, n7) ? me.mioclient.MioType0045.MioEnum0046.SAFE : me.mioclient.MioType0045.MioEnum0046.UNSAFE;
        net.minecraft.util.math.Direction direction5 = null;
        for (net.minecraft.util.math.Direction direction6 : m$$SVyld1wMFw6mC9eb7ZbzXY6GqgzkGzeAee2rYFrhW9oFpD5MIKFw0jVoJVFMXh7OYzALJG3UoPngPF5gavvec3YlSkDj5p6NJ) {
            int n8;
            me.mioclient.MioType0406 mioType0406;
            me.mioclient.MioEnum1200 mioEnum1200;
            net.minecraft.util.math.Direction direction7 = direction6;
            if (direction == direction7.getOpposite()) continue;
            net.minecraft.util.math.BlockPos blockPos3 = blockPos;
            net.minecraft.util.math.BlockPos.Mutable mutable9 = m$$5wkfCGuXAgWOuunI0Y8Hf9SqoP85wRpbf2mQtGvDR0JoCInJyHorz2BvuABP34ByzQoeRxOgSZF2WhrgEW8z9eb4zBCjGSVMG;
            net.minecraft.util.math.Direction direction8 = direction6;
            net.minecraft.util.math.BlockPos.Mutable mutable10 = mutable9.set(blockPos3);
            mutable10.move(direction8);
            net.minecraft.util.math.BlockPos.Mutable mutable11 = m$$5wkfCGuXAgWOuunI0Y8Hf9SqoP85wRpbf2mQtGvDR0JoCInJyHorz2BvuABP34ByzQoeRxOgSZF2WhrgEW8z9eb4zBCjGSVMG;
            net.minecraft.client.world.ClientWorld clientWorld2 = MioType1494.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            net.minecraft.block.BlockState blockState6 = ((net.minecraft.world.World)clientWorld2).getBlockState(mutable11);
            int n9 = (int)(0xFFFFFFFF8B9A70F9L ^ (long)(n >>> 8));
            net.minecraft.util.math.BlockPos.Mutable mutable12 = m$$5wkfCGuXAgWOuunI0Y8Hf9SqoP85wRpbf2mQtGvDR0JoCInJyHorz2BvuABP34ByzQoeRxOgSZF2WhrgEW8z9eb4zBCjGSVMG;
            if (!me.mioclient.MioType0298.m$$jtBtLsnn1ifZ2fpjP6N0dVazrQT5w4mZffHQFmSVlkyKl8SiDG2tPYVxSGs2yyIyWrCkxxu4yETlADJnQikRqVOn1WIEMIpjb(mutable12, n9)) {
                if (direction5 == null && direction == null) {
                    net.minecraft.util.math.Direction direction9 = direction6;
                    net.minecraft.util.math.BlockPos blockPos4 = blockPos;
                    int n10 = ((1546559968 - (protectionSeed ^ n) ^ n + 31) >>> 13 | (1546559968 - (protectionSeed ^ n) ^ n + 31) << 19) ^ 0xD0E565D6;
                    net.minecraft.util.math.Direction direction10 = direction6;
                    net.minecraft.util.math.BlockPos blockPos5 = blockPos4.offset(direction9);
                    me.mioclient.MioType0045 mioType0045 = MioType1494.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(blockPos5, direction10, n10);
                    if (mioType0045 == null) {
                        return null;
                    }
                    me.mioclient.MioType0045 mioType00452 = mioType0045;
                    int n11 = (((0x7979F604 ^ n + 13) + 18 >>> 18 | (0x7979F604 ^ n + 13) + 18 << 14) ^ protectionSeed) - 13;
                    if (!mioType00452.m$$PRabLOm2MAfZREQnpbM7JhBJGmJAdHEJq5R3bxaH6xDlrbP5ARPVJ1x4C5uTM37rmA2Yc7drzCdegnknl7N4dEpoMiSXsoati(n11)) {
                        bl = false;
                    }
                    if (mioEnum0046 == me.mioclient.MioType0045.MioEnum0046.SAFE) {
                        int n12 = ((-1870451283 + n >>> 5 | -1870451283 + n << 27) ^ n >>> 8) - protectionSeed;
                        me.mioclient.MioType0045 mioType00453 = mioType0045;
                        mioEnum0046 = mioType00453.m$$6a4b3lnLWY0u40cHZFHl5NELVM1EWHSOUnhhpbzOExpkTrcO5fI5bplnrz8t0hJm9KxiWdBjM9g9HkB3U3B88hLbkJDGk4jEy(n12);
                    }
                    direction5 = direction6;
                    continue;
                }
                return null;
            }
            net.minecraft.block.BlockState blockState7 = blockState6;
            net.minecraft.block.Block block = net.minecraft.block.Blocks.RESPAWN_ANCHOR;
            if (((net.minecraft.block.AbstractBlock.AbstractBlockState)blockState7).isOf(block) && !(mioEnum1200 = (mioType0406 = me.mioclient.MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b).m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(n8 = (52081134 + (n & 3) ^ 0) - (n & 0x10000) ^ 0)).m$$GPnbVS9PPHQGV8R5X62isqWrN5VOVMOOngn6pqF39jTYcyioFP5ErPFCulirjnluWDGRA0NZvlxdQhJAVN2GxdCo1Sg175RkA()) {
                return null;
            }
            net.minecraft.block.BlockState blockState8 = blockState6;
            if (me.mioclient.MioType0298.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(blockState8)) {
                return null;
            }
            net.minecraft.block.BlockState blockState9 = blockState6;
            if (!me.mioclient.MioType0298.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(blockState9)) continue;
            mioEnum0046 = me.mioclient.MioType0045.MioEnum0046.UNSAFE;
        }
        net.minecraft.util.math.BlockPos blockPos6 = blockPos;
        net.minecraft.util.math.BlockPos blockPos7 = blockPos6.toImmutable();
        if (direction5 == null) {
            box = new net.minecraft.util.math.Box(blockPos);
        } else {
            net.minecraft.util.math.Direction direction11 = direction5;
            net.minecraft.util.math.Vec3i vec3i = ((net.minecraft.util.math.Direction)direction11).getVector();
            net.minecraft.util.math.Direction direction12 = direction5;
            net.minecraft.util.math.Vec3i vec3i2 = ((net.minecraft.util.math.Direction)direction12).getVector();
            double d = vec3i2.getZ();
            double d2 = 0.0;
            double d3 = vec3i.getX();
            net.minecraft.util.math.Box box2 = new net.minecraft.util.math.Box(blockPos);
            box = box2.stretch(d3, d2, d);
        }
        return new me.mioclient.MioType0045(mioEnum0046, blockPos7, box, bl);
    }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      int var2 = 1396976350;
      BlockPos var10002 = MioType0342.m$$gPFtP37ketZNdlPwuECKCnL80cJeEPUxXarkiY9e2ftls2UHPUzI7dLh7EO89GmYWwtJHEwo0tYc6KnSZFaEMjXNcV0zRg2RO(var2);
      int var5 = 28274283;
      BlockPos var4 = var10002;
      MioType1494 var3 = this;
      this.m$$thyMgIMtAcqO6mQhXT07Br9OLzX7EgcNbEWIgsSg8PU6Jp2ERVqCaGKrxCrvpdIKgdky8FkMCweib0PsigEE38Ekn9aDGeYtY = var3.m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(
         var4, var5
      );
   }

   public List m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO(int var1) {
      return this.m$$71GAhHWvebzVsZDkGCG3Vg6h0oVj6yBOcOzm9mRh6SJKlc2xXGyCEfbFZIETkjKTvSWU1ZdRwNBh0RmouV7uM3rqBsQydb6QB;
   }

   public void m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(List var1, int var2) {
      this.m$$71GAhHWvebzVsZDkGCG3Vg6h0oVj6yBOcOzm9mRh6SJKlc2xXGyCEfbFZIETkjKTvSWU1ZdRwNBh0RmouV7uM3rqBsQydb6QB = var1;
   }

   public boolean m$$e5aD5lPFjoiq4WB5STjPMHgHaYPTo0uXm0vU5KrnkwtPn8ux5MG9Ia4zjM6vRJjZcg61gDVFg5kMSBzs3VPOHA6pHGBNfVKEO(int var1) {
      return this.m$$thyMgIMtAcqO6mQhXT07Br9OLzX7EgcNbEWIgsSg8PU6Jp2ERVqCaGKrxCrvpdIKgdky8FkMCweib0PsigEE38Ekn9aDGeYtY;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      g[0] = "\r!qB|\u0014\u0003(6J{\u000fN){\u000bgOP1gzR8\"p(_t4\u001at6kaM\u00027j^Q\u000e\u0002p\u0011\u0016L\u0016\u0002\u00014\u0017a\u0016\u0019\u0017hNR5\r<3\u0019&\u0003-\u00026EC+&\u00142}_\t\u001awfZ{\r\u0006\"\u001eWd\u0011\t oL_\u0002\u0016\u0001\r\u007fs\n0\u0006\u000fk^(\u0014q-\u0019c";
      g[1] = "\u000b\u001eF|Wd\u000b\u001eQ [k\u0011UQ>[~\u0016$\u0000a\t5";
      g[2] = int.class;
      h[2] = "java/lang/Integer";
      g[3] = boolean.class;
      h[3] = "java/lang/Boolean";
      g[4] = "]q]\u00070ZSx\u001a\u000f7A\u001eyWN\u001aydR\u0002^abR^\u001b\u001fjVxD1:\u0001sAR\nX+c\u0007d\u0014!\u0013\u0004VA\u000b=\u0017YI%\u001e\u0006\r`aW4&5ljlG\t*\u0005Vm\n<=~fB\u0007\u0019jrIa5 \u0010BFp\u0018:\u000eF~^\u0017\u000e*||u\u0007Y\u0001YUA\u000bZh";
      g[5] = "\u001e+\u0005A\u0018!\u001e+\u0012\u001d\u0014.\u0004`\u0012\u0003\u0014;\u0003\u0011C\\@xT-\u001d\u000e\u0006;/|BZF";
      g[6] = "-Y7f!/3Q-)|.5] j!\t3J$fb";
      g[7] = "MX1\u0010\u0000\u0006SP+_H\u0006IZ3\u0018A\u001d\tp)\u0005h\u0006IZ3\u0018A\u001d";
      g[8] = " 'EGI\u007fU\u0007NHX04\tEC\\j@";
      g[9] = "\th=Dg@\u0017`'\u000b*Z\rj>W;P\r}e`1P\u0000|?J;F";
      g[10] = "~\u0012\u0010fhS`\u001a\n)%Iz\u0010\u0013u4Cz\u0007HT%Nq\u0017\u0013k#BQ\u000b\u0003d3R{\u00015b4P}\u0010\u0003";
      g[11] = "jc|l\t[dj;d\u000e@)kv%%wpC7m+\u0002Hk\u00172\fshb\u0003g.\f1A6j\u0019eu1%uUZeu:W)qI`4F\"{E1'k\"{_B5k\u0001gtg\u0006F!cBq;9-}Vd9@*\u00035a:WVmsV\u0018m\u0007R3SeL,QS?\u0017L!";
      g[12] = long.class;
      h[12] = "java/lang/Long";
      g[13] = "\u001crN?x&\u0012{\t7\u007f=_zDv(3?\"V\u0002Y8:e\u00119Yz\u0013GQ\u001fI<0v.\u0017$\u0002\u0007m(&P.CG7*'qDm\"!S>5t:(^\u0007\u001f`:\u0007E\"\u0003\\\u0001er\u0019\u0004c\u0007\u001d^:\u0010_*kt\u001dC_*7@\u0013\"%\u0012'&\u007f8ST\u000bR\u0010\"@9#V";
      g[14] = ">\u0017&\u001a\u0011s5\u00187Up}>\u00133\u000f";
      g[15] = void.class;
      h[15] = "java/lang/Void";
      g[16] = "M`\u0003c\nLFo\u0012,vUIo\u0014`HE";
      g[17] = "\u0000R8ol9\u001eZ\" !#\u0004P;|0)\u0004G`Z+!\u000ff g6";
      g[18] = "\u0007\u0016\u000f{O8\u0019\u001e\u00154\u0002\"\u0003\u0014\fh\u0013(\u0003\u0003WI\u0002%\b\u0013\fv\u0004)+\u0002\ro\u0013(";
      g[19] = "*r$\u000eI*${c\u0006N1iz.G\u0010!,To\u0006i\tuc`7j\u0011\u0005y[\u0011\u0013\u0003\u0000sS\u000f\u0015!\u0014VpWgp\u0005Q?R\u0012\u0014,mmSA\n\u001dQa\u001bkr\"qI\u0004E\u0013&xH.c<+q}-t\u0011qN_W\u0016\u00006[P\u0012\u0014#\u000fM` N/p`D\u0004l\u000f(CfVF";
      g[20] = "aA&'\u0001\taA1{\r\u0006{\n1e\r\u0013|{`:YP";
      g[21] = "=\u0019\u001d\u0005\u0012\u00143\u0010Z\r\u0015\u000f~\u0011\u0017L:\u0019%Ez>+#i+RQ\u001a42=\n/<-\u0002/D\u0019*\u0015?\u0005c\u0012\u001e.\u001b\u001ep*\u0011J4\u0014T\u0007\bN\u0004\u000e\u0005?.28\u000bfY(*\u0007\u001e@\u0001\u001e8*Ew\u000515\b;W15\u0015\u0015\u0017\u0004X:!#Np%I1b\u000eK*11\u0003\u0010\u00038L";
      g[22] = "rgS;:\u001drgDg6\u0012h,Dy6\u0007o]\u0015#oD";
      g[23] = "\u0019w\u000f\f\u0019G\u0019w\u0018P\u0015H\u0003<\u0018N\u0015]\u0004MI\u0010@\u0016";
      g[24] = "?(us&F?(b/*I%cb1*\\\"\u00123ns";
      g[25] = double.class;
      h[25] = "java/lang/Double";
      g[26] = "`\u0017\u0017\u0015x8n\u001eP\u001d\u007f##\u001f\u001d\\T#@=_<R\u0000N\"k\u000bY\u0014n&cL_'Z\u0017\u00003R\u0015iA]\u0000E8[\u0001S1W\"H*H\rk:_\u001fK.X\u0006kAS\u000e!oL#h6]\u0014I n?ha[CQ!\\\u0003c\u0001\n\u001fb<@\u0004iO{nAA\u0000\u0013s\u0006I\u001eX\u001ee";
      g[27] = "\\NW\u0013u!RG\u0010\u001br:\u001fF]Z{?WI2HjyFb6\u001fo9eQI\u001a^-wlH\u0017{\"tH\u0011&Z:\u0002\u001f4=d'{[\t;j\u001f\u0006n\u0010\u0010s\u0016^d\u001d\u001a[=W\u001a74x\u0004\u0005N\u001d,j\u0003\u007fyK;^\u000bdE=\fp\rWq1FF/DRM\u0013wzYz+N{";
      g[28] = "\u0000\u0001$r\u0003D\u0000\u00013.\u000fK\u001aJ30\u000f^\u001d;boV\u001f";
      g[29] = "\u0012u_,yp\u0012uHpu\u007f\b>Hnuj\u000fO\u001d1,";
      g[30] = "P\u0013)\u001dJ_P\u0013>AFPJX>_FEM)o\u0000\u0014\u000e\u001a\u00151RTEaDn\u0000\u001e";
      g[31] = "y\n3\u0002)\u007fw\u0003t\n.d:\u00029Kpt\u007f,x\n\t\\&\u001bw;\nDV\u0001L\u001dsVS\u000bD\u0003utG.g[\u0007%V)(^rA\u007f\u0015z_!_N)v\u0017\u000b'q\t^\b%Fu\u0000_\"\u0003ix\tj!\u0014D\"6H[vUe#G\u001etv\\5w,.z#\u0018S\b\fZ{;qZ&4yK9;\bIw5(\u0001\u0014~}\u0007v\u000e(ya)D>-Tf;{[%e&+^>4Tz\u001f|\u001f7QW\bP\u001esy`\u001aG_5!c\fGV\u0017}Y,D%pC`Xh\u0006\u0017rq N\u0016\u0011HE=p!#{N\u001cP\u0000\u0011dG\tk\u001cw'Z-t\"";
      g[32] = ")\"[@C\u00137*A\u000f\"\u00167*BO\f\n";
      g[33] = "O>l\u0006#\u0014Q6vIA\bV+";
      g[34] = "\u0010\u0003@;(1\u000e\u000bZt`1\u0014\u0001B3i*T2D?b-\u0019\u0003B?";
      g[35] = "\u0014\u001a\u000e(G8D\u0007\fn$gB\u0000PqHU\u0015M\u000f/\u001a\u0002\u0013\u0011]kTs\u0012@\\z$";
      g[36] = "b'\u0018\u0014<\u001eb$^K]\u001b 1\u0002W\u0017\u0002Hf\u0006Md\u001fbOZE%\u001cT#&\u00131 eo\u001ar\u0001Cs!\u0005y3\u0010LD.N\u0006 h~\u0011h9NW|,dg\u0002TL>[\u00061w'\u0011Z\u001c\u000fSg+H-\u000eq!\u0011f\u0001\u001aEQ\"M\u0004\u001foG\u0019u\u001a\u00185B!f\u0018?t\u007f\n+d@c\"\u001eQ<\u0000}q`\u0012$\u000ec,\u000fN6O`\u001dZ\u0016\"\u0003ht\u001a\u0012!\u001f\f";
      g[37] = "q\u001f\u0006mJ7\u007fAH|14r\f\u0014a]\u0006%OD;\u000bQp\u001e\u00196\u000b>`\u0002\rl1k\"\u000f\tbX+&\f\u0015\u0006";
      g[38] = "v\u0011{:b\u001fw@z+\u0012\u0007,\rS.n\u0005*|p9}\nwAp<q\u0011JF+8o\n#\u0006/;sn";
      g[39] = "\u001eP\u007fbG \u001f\u0001~s7-Ethe^ \"\u0000#c[#KW.o\u0007Q\u001f_cvO2\\^kd7";
      g[40] = "AEM(H\u001dAF\u000bw)\u0018\u0003S[Re\u0005\u0011AQgX$s\u0013rIO\ra/OtP9\u0014\u000eeuh$v\u0016vpMBj\u001cy~\u00150\u0010#\b.F!w\"\u000f\\u4i\u001axnH@L#\u000eYb\f\u0011;zzh;M\u000f\n/K0j\u0004O|w!f1\t.n\u000f\u0017GH(`;c\u0018i\u0017G\u0012]\u0014NqIL\u0013\u00055-\u0014\u0002R\u001b\\m\u0010\u0001N\u007f";
      g[41] = "\u001cB\u00132:\u001a\u001b\u0012S^>N\u000e\u001f\u001ff\u001e(k\u0019:'\u000b/f\"\r\u0019d&X\u0002\u001cf\u00048]L\r=c[l&[\u0010!\u000bP ]\u0005+)|6(\u0000\u0007Y[\u0012\u000bg\u0001)}\u000f\u001f>:\u001d}E;1b<f\u001b\r\u0018e\u000b]\u0001\u000fo\u0004;^\f\u00009\n\fY\u0003+\u000eg2Y\u0013.9e>[\u001bb1%\fZ@Y.#\u000eH}['+\r\u0013\u0012\u00075j\u000e\"\u0011\r14[\u001b\u0005X7>b";
      g[42] = "}m\u0015\u0016 \u000b%\u007f\u000fGZP.\u007f5K<Y'm2J [*l5A:[/}\nG6{3m\u0005W&Q9\u0000Q\u0010$J{9_\u0014jVC";
      g[43] = "TPXy^\u0007\f\u0010F* \u0018\u0000\u0012W!L*TV\u000fw\u001b}\u0000\u000eT{K@\u000e\u001fP  DS\u0001\b8Z\u001c\u0013\u001f[F";
      g[44] = "<\u0016O{`\u001f\"\u001a\u0015i\u0000\u001e#4Hpmyh\u0001\u001dk>\taC\\a\u0000H!HL5pAc\tF\u000b";
      g[45] = "a\u0019\ry$\u0019eU\u0005p_\u0016,\u000b\u0003\f%\u000fl|L:3\"zB'\u0010>I@c\u0018)d\u0003\\\u001f$\u0017d\u001fn\u007f%\b\u001c1dY=8\u0015!RY\u0019*\u00031K[\u0015(\u0015M@\\E\u000f\u0012\u001e:~\u00065\"\u0019p|F*\u0000\u000eANE\b\u0019\u0010kK5'eCfV#p\u001d*Rl\u0010\u0002\u00127[u=Hf\npHM':\u00181K|*b\b:\u001e\u0000r<Kf'";
      g[46] = "/-n`Tuvfl2?,  r9S\u001etd(`\u0004It%b1\u000e&(7#2?";
      g[47] = "qS$L1%t\u00155\u0006\u0001>\u007fT-Qm\f\"\u0013w\u000e\u0001b,GrH{:lY!6o4`C6Paj.RM";
      g[48] = "\u001etnb\tF\u0010ej9b\u001e\u001ehm8\u000e,M.3`_{\u0011eqa\tGH.s3b";
      g[49] = "\u00140%\u00189O\nh%\u000bZ@\u001ds9\u00106rI7`Oc%\u0012~%I1\u0019K5'\u001bZAOs6\u00140_\u0017s%w";
      g[50] = "^im\u001e1\u001b^o;@\\4*(\u0003u=\r\u00013o~a_\u0010\u0010\r`c?776_9^S\u00105V-^7\u0010hD\u0015=\u001f\u000e\u0002\u0019#?'\u001d;O!\u0002,n8\u0018\u0012\u000b 7\u001d^\u0010\u001c7?\u000fx\u0004\u001d1\u0000cn\u0018\u0003.o0^.\bR\u00135y\f \u0000i\u0003\u007f\u001c\r$\u0017\"\u001d\u001c\u0016\u000e\u001c\u0012$l\u0004\u0016k<\u00152\u001c\r2R\u001d%\u0016\u0001a=A7W\u0002P";
      g[51] = "o<cq_z7b -fc!-W\u0013\u0000lSZ)\u0013>FTNF{<;]?\"*\u001d\u007fR{^v8ASD_\f\u0000ik?`2(=<cD\u001a\rwlfV\u0013[KwYV\u0000\u001bbl{z-\u0002{RMW\u0011/>KSf/\u0016jTaZ\u00028@7Nh'-a4ZwrY;WbQK\\;r||\"\u001c?q`\u0018";
      g[52] = "\np47)0\u0000io0\u00113\u0017>lcn3J@\u0013U~.yc\r1M\r|qf>Pi\u0001\\\u0019^}\f\u0002\\1QS9ik\u001d1c\t}o\u0019p\\\nC^:o\\\u0018Xpft()Gxhwo\tF]oaM\u0014\u007fc\u0007Jn\u001bJ((Sk&]@=n)\u0006jr\b~Pkv]j\u000f .\nri\u007f)lKxWfk*A\"&?n2@\u0012";
      g[53] = "E}5\r\tIKy{\u00111\u000b\u0011'&\u001dL\u0014\u0017\u000e7?P\u0000\u0017+\u0011\u0018M\u001dz-{\u0014\u0000\u0013K.,HHpJ%3J_A\u0014=(\u00131@\u0018?p\u001f\u0000\u001e\u0000$)q[\f\u001a\u007f1\u0015V\u000b\u00179K\u001aL\u0002\u0013\"tA\u000e\u000e\u001aG";
      g[54] = "\u001b+6\u0011\u0014M\u0010e>\u000euA\rw4,;Xy`d\u0017\u0018Xs\u001d7\u0010-[\\\u0016\u00107>Bekc\u001f7Il\u0003\u0006\u0004%M[8:%DI\u001b5'\u0010\u000e\u001e|\u001b\u0003)\u0007e\u001e7\u001f\u0014Jifkj;\u0010u~$'65i^<c\b$O\u001f\u0018=/'jH\u0016\u001e\u0016%bJ\u0005c\u0006/K\u001b\u0001\u001ctL]Q4j\u001b\u0010O\u00107[MKK\u001e%!\u0015\u000bUM[";
      g[55] = "9/>jS}'w>y0r0l\"b\\@d(z4\u0000\u00170p!8[*>a%c0sbl-fZm:l>\u0005";
      g[56] = "P8+a \u000fDm-k\u0019S\u0010{+2)}P5\u0006Vf\u0006E6}t}GV\u0016%osVd%\u00022%hu\ruqWRl4}G~m\u0004'ui%Ze\u001cy2^HN'-5Af\f\u00114a)\u000bF4\u001a7%yQ\u001d?Cv\tCh:gzzC0;tEPD8\u0015KhVC\u0017\u000f\u000e OL8ua|]\r;DagXDj\u007f~aZVW";
      g[57] = "D\u0000>_&QEQ?NVN\u0019\u000b?l7Z\u0003\u0011SG9C\b\r5Y5\u0019\u001am";
      g[58] = "n[x>\t`p\u0003x-jog\u0018d6\u0006]3\\=iV\ng\u0004gl\u00017i\u0015c7j3s\u0014k`\u0005oaUhQ\u000e5v\u000bg;\u0010mv\u0018\u0004";
      g[59] = "&z\u0015^\u001cO!*U2\u0018\u001b4\u0000/R?Xz\u000f\u000b\b\u001df(\u001c^Q/S_'\u001f\u000e\u001b\r$.#~:mG\t9N1\u0007UyXQD\u0007\u007f\n$U>K \u0018\u000fM\u0012H \u001f\u0000u\u0007sSx\u001ex\u001c\t})XL9of#\u0006H&{%(=^8\u0006|\u0017=r!mC\u0001?u9qs\u0001d]\u0003Y`x_B\u0005[rE^\u000f\u0002J|,\u001e\u000b\u0001V\u0018";
      g[60] = "%}1\u0006o\u00121(7\fVNe>\u00063?A\rU;S\u0013b'@\u0004$\u000fM1x\u001bV\u0014K\u0003P\u0011\f\u0014b%R\u0013+/\u0016\u0013)4\u0019?kwb\u0012\r,A\u0011/\u00173\u000eu\u000b+.U\u001d\u00164N\u001bRiQ,[d8=\u0014%h,\":F&t=\u000f2\u0014\u000f.2$.L\fs\u00059-L n?ioR9}o\u00063@x~^SkT4v7\u0013oW(\u0012";
      g[61] = "^\\p\u000e72PMtU\\j^@sT0X\n\u0004*\u000eg\u000f^\\p\u000e72PMtU\\";
      g[62] = "$z)E.t;|+W\u0013*&x'Z\u007f\u0018r<~\u0007\u0013/,m7Ph={a.=s(\"t*Fa\u007f.mG]t&;i<O#*\"\u0004(C}7v?7E\u007f%K";
      g[63] = "V.\u0004#5$V-B|T!\u00148\u0015\\/\u007feI\u001dR\u001d6sk\u0001~d\u0001Yk L.\u000fGJ\u0000x0#\tY>E.\u0001_*M#\u0015!es\u001e[o\u001f`I\u0001xk\u0015\\i\u001cn\u001b<\u0005$8&+\rDo\u0006\\\u001f\u000b\u0004O\u0004c\u001a<V~\u0019~\u001a\u0006|W0@6\n\th$,76iNL\u001c:+J\u007f\u0007z4u\u0004n|%-4W%\u0013y?uT\u0014F!+9\\}\u0006%(%8";
      g[64] = "\u0010\u001e}\u0005>|H^cV@cD\\r],Q\u0010\u0018*\u0004z\u0006\u0010\u001e}\u0005>|H^cV@";
      g[65] = "\u000fn\u0002\t\u0004.\b>Be\u0000z\u001d\u0018+^\\\u001c\u007f1\u0019?U\u0010|i\u0018\u0003:'Q7H\u0018T*u\u000e\u0018!\u0001<k=\u0017X\u0005\u0015\u000f#5\u0003\u0001:Am/.\u0002<KlM&\u0002&]7\u0010% \u0010k7\u000eUX/^\u0013N\u000e&iilK\u001c>is\u001a\u000bU,1x\u000b\b5\u00193z<OZ\u0001fo\u0001s\\[9\u000e/\t\u0004\u001b']QJ\u001c\u00159\u0000>\u0016\u000eT:1kN\u001a\u00182X+J\u0019\u0004V";
      g[66] = "(:\u000fx?c/jO\u0014;7:l>oeFKd0],Pix\u001c$\u001bziY.n\u0015dHy\u001ap9*[G'n\u001b|(4AU;Fqg9/\u0005CKx\u001a+\u000f\u007fke\f[&&&ADk\u0017gm\u007f>_\u0011'M}\u0001Z&u|`\u001cZ\u001c_UI\"v\u0010*j]Nw,JL5~-`t){\u0004u jz\u0005\u0013t=&}8\u001de9}\u0016<\u0007d1*y`\u0015%2\u001bzj\u0011{g\"n?\u0017q^";
      g[67] = "(!R\u000eav&\u007f\u001c\u001f\u001au+2@\u0002vG|p\u001a]&\u0010) MU \u007f9<Y\u000f\u001a";
      g[68] = "34]W\u0005\u0005jiP\u000e}F)~Q\u0007\u0018=iiQ\u0013\rLh8P\u0002}";
      g[69] = "=\u007f;6\u001ah\"y9$'6?}5)K\u0004c0iNH-<yhuW+>kUt\u001a,/e<4\u001e/3\u0001";
      g[70] = "s\u0010\r'L*s\u0013Kx-/1\u0006\u0017e\u0015\u000fWc\u0011@T\u001aPn*wjuYP\nf\u0015\u0015GUDwNr$d.!c0tX('v:Vt>Rs\u0016&S\u001aq\u0014\u0010Vu\u0007eM+buMABsCn\u0013wkttU\tu\u001c\u0015DV\u0004zJ\u001bsQ\u000bQ}vMQ\u001bTJtAS\u0013\u0018C%oA\u000e~M{!Pu!T:r\u001b\u001a}F{q*O%R7yC\u000f!Q+\u001d";
      g[71] = "\u0013\bO;\u001e8\u0012YN*n'N\u0001^+\u0014II\u001bM\"StI\u001eA9nuB\b_6\u001ft\u0013\tNF";
      g[72] = "Ox8*n\u0018[-> WD\u000f;i,kK\u0018s1\u0001\bp\u001bjk}<aqY\u0017!jgnS\t\u0000nl|W\f\u0002\nGCw//%fng/&\u000b[HPj+\u0016\u001cIo3#-S\u0013ko%\u0015D\u0012T'$\bMiu\u0012t8\u0010ct\u001d~\n\u001ai'g%\u0013K@U\u001b\n4\u001dAZ&EnXSxf*2J\u0012{W!/G\u0013mhy5A[\u0017";
      g[73] = "\u0014E!_\u0002F\u0014Fg\u0000cCVS\u0018)/\u001b ;\u001b>\ny9>'9Rz\u0006:\u0000\u0018\"`\u001f\u0011\u0014\u0006\u000f]\u0018N \u000f(\u001a\b-b\u001e\niJ\u0007:\u000b\u0013x5\u0007\u001a\u0000_M<=;\u001b\u0000FE\u0015$P)^DD\u0003\t.t>\u0005\u0013\u0019\"T9\u0012;;\f\u001b\b\u001a?P*\u001c\u0001O\u0019Y3^\u0019#;`Z\u0018\u0015@'\u001a\u0002X\u000b\u0013YY\u001aV\u0015N6\u0005\b\u0017\u0016\u007fc]\u001c[\u001e\u0016#Y\u001fGz";
      g[74] = "VM-f(p\u000f\u0006/4C)Y@1?/\u001b\r\u0004kf{L\rE!7r#QW`4C";
      g[75] = "W?\u0014R\u0006EW<R\rg@\u0015))&\u0007gVg&\u0002]Eh55W\u0004w]B\u000e\u0016[C\u00039\u0007*+bcZ 0\u001bi\tHPQ\u0004\u001c\tb#-\u0000fE=1\u0006\u0018JF=6\t _}NQ\u0017-D\u0007`\u0000Q\u0019aa{\n\u000f\u001d~u8\u00014\u000b`\ba>4'yc^(6 a\u007fn(m\tJKn\u0017\u000b\u0007\u0014\u0005\u007flWZZDa\u0005\u0017^YX\u0005";
   }

   static {
      long[] var21 = new long[]{
         906386057902908015L,
         -8748842366738108205L,
         2349687697700421694L,
         -4869589254581009696L,
         8098202723317701458L,
         9073372844011494448L,
         2640502617420625202L,
         7652278705508774759L,
         7081713935295563804L,
         1942047029559718378L,
         -557279985140271311L,
         4236883303517245323L,
         6730990024350000205L,
         -2594461172223932572L,
         645902689771390102L,
         6512246283481028462L,
         6167013858059600406L,
         380717126590071266L,
         4141920912207518860L,
         -1126808357234852162L,
         -2865526967261737613L,
         2334495213899807274L,
         -1270982434556111016L,
         9004491943408437364L,
         5521935164046266228L,
         -1999105867268272877L,
         2843830958342668673L,
         -3765154027156256843L,
         -778771568718226445L,
         4247716901004927945L,
         3028346427381352955L,
         -5008605241581409226L,
         -4298817389088582882L,
         1647638895631953299L,
         3564616400609288137L,
         1531196388337626363L,
         -4055881148810411009L,
         7492649003537346279L,
         4385923815724896131L,
         8334965458766633442L,
         1312688878774394819L,
         6694392674805133368L,
         5757005782107751770L,
         8667184675232378453L,
         -7295011780299606191L,
         -3830270519873426704L,
         -4200609200525919390L,
         5515715902240543150L,
         -1925928258644890493L,
         5413502010289142578L,
         -2541669867910591228L,
         -8530074501523375135L,
         3766824949146975980L,
         -2504978952350075823L,
         229723764463332879L,
         -5926797795649320618L,
         1781408290105568919L
      };
      c = var21;
      Integer[] var22 = new Integer[57];
      d = var22;
      long[] var23 = new long[]{3555996795422211463L, 1639478463726084851L, 5263763746199484633L, 7377081976667668208L, 2006938449442912535L};
      e = var23;
      Long[] var24 = new Long[5];
      f = var24;
      Object[] var25 = new Object[]{
         "\r!qB|\u0014\u0003(6J{\u000fN){\u000bgOP1gzR8\"p(_t4\u001at6kaM\u00027j^Q\u000e\u0002p\u0011\u0016L\u0016\u0002\u00014\u0017a\u0016\u0019\u0017hNR5\r<3\u0019&\u0003-\u00026EC+&\u00142}_\t\u001awfZ{\r\u0006\"\u001eWd\u0011\t oL_\u0002\u0016\u0001\r\u007fs\n0\u0006\u000fk^(\u0014q-\u0019c",
         "\u000b\u001eF|Wd\u000b\u001eQ [k\u0011UQ>[~\u0016$\u0000a\t5",
         int.class,
         boolean.class,
         "]q]\u00070ZSx\u001a\u000f7A\u001eyWN\u001aydR\u0002^abR^\u001b\u001fjVxD1:\u0001sAR\nX+c\u0007d\u0014!\u0013\u0004VA\u000b=\u0017YI%\u001e\u0006\r`aW4&5ljlG\t*\u0005Vm\n<=~fB\u0007\u0019jrIa5 \u0010BFp\u0018:\u000eF~^\u0017\u000e*||u\u0007Y\u0001YUA\u000bZh",
         "\u001e+\u0005A\u0018!\u001e+\u0012\u001d\u0014.\u0004`\u0012\u0003\u0014;\u0003\u0011C\\@xT-\u001d\u000e\u0006;/|BZF",
         "-Y7f!/3Q-)|.5] j!\t3J$fb",
         "MX1\u0010\u0000\u0006SP+_H\u0006IZ3\u0018A\u001d\tp)\u0005h\u0006IZ3\u0018A\u001d",
         " 'EGI\u007fU\u0007NHX04\tEC\\j@",
         "\th=Dg@\u0017`'\u000b*Z\rj>W;P\r}e`1P\u0000|?J;F",
         "~\u0012\u0010fhS`\u001a\n)%Iz\u0010\u0013u4Cz\u0007HT%Nq\u0017\u0013k#BQ\u000b\u0003d3R{\u00015b4P}\u0010\u0003",
         "jc|l\t[dj;d\u000e@)kv%%wpC7m+\u0002Hk\u00172\fshb\u0003g.\f1A6j\u0019eu1%uUZeu:W)qI`4F\"{E1'k\"{_B5k\u0001gtg\u0006F!cBq;9-}Vd9@*\u00035a:WVmsV\u0018m\u0007R3SeL,QS?\u0017L!",
         long.class,
         "\u001crN?x&\u0012{\t7\u007f=_zDv(3?\"V\u0002Y8:e\u00119Yz\u0013GQ\u001fI<0v.\u0017$\u0002\u0007m(&P.CG7*'qDm\"!S>5t:(^\u0007\u001f`:\u0007E\"\u0003\\\u0001er\u0019\u0004c\u0007\u001d^:\u0010_*kt\u001dC_*7@\u0013\"%\u0012'&\u007f8ST\u000bR\u0010\"@9#V",
         ">\u0017&\u001a\u0011s5\u00187Up}>\u00133\u000f",
         void.class,
         "M`\u0003c\nLFo\u0012,vUIo\u0014`HE",
         "\u0000R8ol9\u001eZ\" !#\u0004P;|0)\u0004G`Z+!\u000ff g6",
         "\u0007\u0016\u000f{O8\u0019\u001e\u00154\u0002\"\u0003\u0014\fh\u0013(\u0003\u0003WI\u0002%\b\u0013\fv\u0004)+\u0002\ro\u0013(",
         "*r$\u000eI*${c\u0006N1iz.G\u0010!,To\u0006i\tuc`7j\u0011\u0005y[\u0011\u0013\u0003\u0000sS\u000f\u0015!\u0014VpWgp\u0005Q?R\u0012\u0014,mmSA\n\u001dQa\u001bkr\"qI\u0004E\u0013&xH.c<+q}-t\u0011qN_W\u0016\u00006[P\u0012\u0014#\u000fM` N/p`D\u0004l\u000f(CfVF",
         "aA&'\u0001\taA1{\r\u0006{\n1e\r\u0013|{`:YP",
         "=\u0019\u001d\u0005\u0012\u00143\u0010Z\r\u0015\u000f~\u0011\u0017L:\u0019%Ez>+#i+RQ\u001a42=\n/<-\u0002/D\u0019*\u0015?\u0005c\u0012\u001e.\u001b\u001ep*\u0011J4\u0014T\u0007\bN\u0004\u000e\u0005?.28\u000bfY(*\u0007\u001e@\u0001\u001e8*Ew\u000515\b;W15\u0015\u0015\u0017\u0004X:!#Np%I1b\u000eK*11\u0003\u0010\u00038L",
         "rgS;:\u001drgDg6\u0012h,Dy6\u0007o]\u0015#oD",
         "\u0019w\u000f\f\u0019G\u0019w\u0018P\u0015H\u0003<\u0018N\u0015]\u0004MI\u0010@\u0016",
         "?(us&F?(b/*I%cb1*\\\"\u00123ns",
         double.class,
         "`\u0017\u0017\u0015x8n\u001eP\u001d\u007f##\u001f\u001d\\T#@=_<R\u0000N\"k\u000bY\u0014n&cL_'Z\u0017\u00003R\u0015iA]\u0000E8[\u0001S1W\"H*H\rk:_\u001fK.X\u0006kAS\u000e!oL#h6]\u0014I n?ha[CQ!\\\u0003c\u0001\n\u001fb<@\u0004iO{nAA\u0000\u0013s\u0006I\u001eX\u001ee",
         "\\NW\u0013u!RG\u0010\u001br:\u001fF]Z{?WI2HjyFb6\u001fo9eQI\u001a^-wlH\u0017{\"tH\u0011&Z:\u0002\u001f4=d'{[\t;j\u001f\u0006n\u0010\u0010s\u0016^d\u001d\u001a[=W\u001a74x\u0004\u0005N\u001d,j\u0003\u007fyK;^\u000bdE=\fp\rWq1FF/DRM\u0013wzYz+N{",
         "\u0000\u0001$r\u0003D\u0000\u00013.\u000fK\u001aJ30\u000f^\u001d;boV\u001f",
         "\u0012u_,yp\u0012uHpu\u007f\b>Hnuj\u000fO\u001d1,",
         "P\u0013)\u001dJ_P\u0013>AFPJX>_FEM)o\u0000\u0014\u000e\u001a\u00151RTEaDn\u0000\u001e",
         "y\n3\u0002)\u007fw\u0003t\n.d:\u00029Kpt\u007f,x\n\t\\&\u001bw;\nDV\u0001L\u001dsVS\u000bD\u0003utG.g[\u0007%V)(^rA\u007f\u0015z_!_N)v\u0017\u000b'q\t^\b%Fu\u0000_\"\u0003ix\tj!\u0014D\"6H[vUe#G\u001etv\\5w,.z#\u0018S\b\fZ{;qZ&4yK9;\bIw5(\u0001\u0014~}\u0007v\u000e(ya)D>-Tf;{[%e&+^>4Tz\u001f|\u001f7QW\bP\u001esy`\u001aG_5!c\fGV\u0017}Y,D%pC`Xh\u0006\u0017rq N\u0016\u0011HE=p!#{N\u001cP\u0000\u0011dG\tk\u001cw'Z-t\"",
         ")\"[@C\u00137*A\u000f\"\u00167*BO\f\n",
         "O>l\u0006#\u0014Q6vIA\bV+",
         "\u0010\u0003@;(1\u000e\u000bZt`1\u0014\u0001B3i*T2D?b-\u0019\u0003B?",
         "\u0014\u001a\u000e(G8D\u0007\fn$gB\u0000PqHU\u0015M\u000f/\u001a\u0002\u0013\u0011]kTs\u0012@\\z$",
         "b'\u0018\u0014<\u001eb$^K]\u001b 1\u0002W\u0017\u0002Hf\u0006Md\u001fbOZE%\u001cT#&\u00131 eo\u001ar\u0001Cs!\u0005y3\u0010LD.N\u0006 h~\u0011h9NW|,dg\u0002TL>[\u00061w'\u0011Z\u001c\u000fSg+H-\u000eq!\u0011f\u0001\u001aEQ\"M\u0004\u001foG\u0019u\u001a\u00185B!f\u0018?t\u007f\n+d@c\"\u001eQ<\u0000}q`\u0012$\u000ec,\u000fN6O`\u001dZ\u0016\"\u0003ht\u001a\u0012!\u001f\f",
         "q\u001f\u0006mJ7\u007fAH|14r\f\u0014a]\u0006%OD;\u000bQp\u001e\u00196\u000b>`\u0002\rl1k\"\u000f\tbX+&\f\u0015\u0006",
         "v\u0011{:b\u001fw@z+\u0012\u0007,\rS.n\u0005*|p9}\nwAp<q\u0011JF+8o\n#\u0006/;sn",
         "\u001eP\u007fbG \u001f\u0001~s7-Ethe^ \"\u0000#c[#KW.o\u0007Q\u001f_cvO2\\^kd7",
         "AEM(H\u001dAF\u000bw)\u0018\u0003S[Re\u0005\u0011AQgX$s\u0013rIO\ra/OtP9\u0014\u000eeuh$v\u0016vpMBj\u001cy~\u00150\u0010#\b.F!w\"\u000f\\u4i\u001axnH@L#\u000eYb\f\u0011;zzh;M\u000f\n/K0j\u0004O|w!f1\t.n\u000f\u0017GH(`;c\u0018i\u0017G\u0012]\u0014NqIL\u0013\u00055-\u0014\u0002R\u001b\\m\u0010\u0001N\u007f",
         "\u001cB\u00132:\u001a\u001b\u0012S^>N\u000e\u001f\u001ff\u001e(k\u0019:'\u000b/f\"\r\u0019d&X\u0002\u001cf\u00048]L\r=c[l&[\u0010!\u000bP ]\u0005+)|6(\u0000\u0007Y[\u0012\u000bg\u0001)}\u000f\u001f>:\u001d}E;1b<f\u001b\r\u0018e\u000b]\u0001\u000fo\u0004;^\f\u00009\n\fY\u0003+\u000eg2Y\u0013.9e>[\u001bb1%\fZ@Y.#\u000eH}['+\r\u0013\u0012\u00075j\u000e\"\u0011\r14[\u001b\u0005X7>b",
         "}m\u0015\u0016 \u000b%\u007f\u000fGZP.\u007f5K<Y'm2J [*l5A:[/}\nG6{3m\u0005W&Q9\u0000Q\u0010$J{9_\u0014jVC",
         "TPXy^\u0007\f\u0010F* \u0018\u0000\u0012W!L*TV\u000fw\u001b}\u0000\u000eT{K@\u000e\u001fP  DS\u0001\b8Z\u001c\u0013\u001f[F",
         "<\u0016O{`\u001f\"\u001a\u0015i\u0000\u001e#4Hpmyh\u0001\u001dk>\taC\\a\u0000H!HL5pAc\tF\u000b",
         "a\u0019\ry$\u0019eU\u0005p_\u0016,\u000b\u0003\f%\u000fl|L:3\"zB'\u0010>I@c\u0018)d\u0003\\\u001f$\u0017d\u001fn\u007f%\b\u001c1dY=8\u0015!RY\u0019*\u00031K[\u0015(\u0015M@\\E\u000f\u0012\u001e:~\u00065\"\u0019p|F*\u0000\u000eANE\b\u0019\u0010kK5'eCfV#p\u001d*Rl\u0010\u0002\u00127[u=Hf\npHM':\u00181K|*b\b:\u001e\u0000r<Kf'",
         "/-n`Tuvfl2?,  r9S\u001etd(`\u0004It%b1\u000e&(7#2?",
         "qS$L1%t\u00155\u0006\u0001>\u007fT-Qm\f\"\u0013w\u000e\u0001b,GrH{:lY!6o4`C6Paj.RM",
         "\u001etnb\tF\u0010ej9b\u001e\u001ehm8\u000e,M.3`_{\u0011eqa\tGH.s3b",
         "\u00140%\u00189O\nh%\u000bZ@\u001ds9\u00106rI7`Oc%\u0012~%I1\u0019K5'\u001bZAOs6\u00140_\u0017s%w",
         "^im\u001e1\u001b^o;@\\4*(\u0003u=\r\u00013o~a_\u0010\u0010\r`c?776_9^S\u00105V-^7\u0010hD\u0015=\u001f\u000e\u0002\u0019#?'\u001d;O!\u0002,n8\u0018\u0012\u000b 7\u001d^\u0010\u001c7?\u000fx\u0004\u001d1\u0000cn\u0018\u0003.o0^.\bR\u00135y\f \u0000i\u0003\u007f\u001c\r$\u0017\"\u001d\u001c\u0016\u000e\u001c\u0012$l\u0004\u0016k<\u00152\u001c\r2R\u001d%\u0016\u0001a=A7W\u0002P",
         "o<cq_z7b -fc!-W\u0013\u0000lSZ)\u0013>FTNF{<;]?\"*\u001d\u007fR{^v8ASD_\f\u0000ik?`2(=<cD\u001a\rwlfV\u0013[KwYV\u0000\u001bbl{z-\u0002{RMW\u0011/>KSf/\u0016jTaZ\u00028@7Nh'-a4ZwrY;WbQK\\;r||\"\u001c?q`\u0018",
         "\np47)0\u0000io0\u00113\u0017>lcn3J@\u0013U~.yc\r1M\r|qf>Pi\u0001\\\u0019^}\f\u0002\\1QS9ik\u001d1c\t}o\u0019p\\\nC^:o\\\u0018Xpft()Gxhwo\tF]oaM\u0014\u007fc\u0007Jn\u001bJ((Sk&]@=n)\u0006jr\b~Pkv]j\u000f .\nri\u007f)lKxWfk*A\"&?n2@\u0012",
         "E}5\r\tIKy{\u00111\u000b\u0011'&\u001dL\u0014\u0017\u000e7?P\u0000\u0017+\u0011\u0018M\u001dz-{\u0014\u0000\u0013K.,HHpJ%3J_A\u0014=(\u00131@\u0018?p\u001f\u0000\u001e\u0000$)q[\f\u001a\u007f1\u0015V\u000b\u00179K\u001aL\u0002\u0013\"tA\u000e\u000e\u001aG",
         "\u001b+6\u0011\u0014M\u0010e>\u000euA\rw4,;Xy`d\u0017\u0018Xs\u001d7\u0010-[\\\u0016\u00107>Bekc\u001f7Il\u0003\u0006\u0004%M[8:%DI\u001b5'\u0010\u000e\u001e|\u001b\u0003)\u0007e\u001e7\u001f\u0014Jifkj;\u0010u~$'65i^<c\b$O\u001f\u0018=/'jH\u0016\u001e\u0016%bJ\u0005c\u0006/K\u001b\u0001\u001ctL]Q4j\u001b\u0010O\u00107[MKK\u001e%!\u0015\u000bUM[",
         "9/>jS}'w>y0r0l\"b\\@d(z4\u0000\u00170p!8[*>a%c0sbl-fZm:l>\u0005",
         "P8+a \u000fDm-k\u0019S\u0010{+2)}P5\u0006Vf\u0006E6}t}GV\u0016%osVd%\u00022%hu\ruqWRl4}G~m\u0004'ui%Ze\u001cy2^HN'-5Af\f\u00114a)\u000bF4\u001a7%yQ\u001d?Cv\tCh:gzzC0;tEPD8\u0015KhVC\u0017\u000f\u000e OL8ua|]\r;DagXDj\u007f~aZVW",
         "D\u0000>_&QEQ?NVN\u0019\u000b?l7Z\u0003\u0011SG9C\b\r5Y5\u0019\u001am",
         "n[x>\t`p\u0003x-jog\u0018d6\u0006]3\\=iV\ng\u0004gl\u00017i\u0015c7j3s\u0014k`\u0005oaUhQ\u000e5v\u000bg;\u0010mv\u0018\u0004",
         "&z\u0015^\u001cO!*U2\u0018\u001b4\u0000/R?Xz\u000f\u000b\b\u001df(\u001c^Q/S_'\u001f\u000e\u001b\r$.#~:mG\t9N1\u0007UyXQD\u0007\u007f\n$U>K \u0018\u000fM\u0012H \u001f\u0000u\u0007sSx\u001ex\u001c\t})XL9of#\u0006H&{%(=^8\u0006|\u0017=r!mC\u0001?u9qs\u0001d]\u0003Y`x_B\u0005[rE^\u000f\u0002J|,\u001e\u000b\u0001V\u0018",
         "%}1\u0006o\u00121(7\fVNe>\u00063?A\rU;S\u0013b'@\u0004$\u000fM1x\u001bV\u0014K\u0003P\u0011\f\u0014b%R\u0013+/\u0016\u0013)4\u0019?kwb\u0012\r,A\u0011/\u00173\u000eu\u000b+.U\u001d\u00164N\u001bRiQ,[d8=\u0014%h,\":F&t=\u000f2\u0014\u000f.2$.L\fs\u00059-L n?ioR9}o\u00063@x~^SkT4v7\u0013oW(\u0012",
         "^\\p\u000e72PMtU\\j^@sT0X\n\u0004*\u000eg\u000f^\\p\u000e72PMtU\\",
         "$z)E.t;|+W\u0013*&x'Z\u007f\u0018r<~\u0007\u0013/,m7Ph={a.=s(\"t*Fa\u007f.mG]t&;i<O#*\"\u0004(C}7v?7E\u007f%K",
         "V.\u0004#5$V-B|T!\u00148\u0015\\/\u007feI\u001dR\u001d6sk\u0001~d\u0001Yk L.\u000fGJ\u0000x0#\tY>E.\u0001_*M#\u0015!es\u001e[o\u001f`I\u0001xk\u0015\\i\u001cn\u001b<\u0005$8&+\rDo\u0006\\\u001f\u000b\u0004O\u0004c\u001a<V~\u0019~\u001a\u0006|W0@6\n\th$,76iNL\u001c:+J\u007f\u0007z4u\u0004n|%-4W%\u0013y?uT\u0014F!+9\\}\u0006%(%8",
         "\u0010\u001e}\u0005>|H^cV@cD\\r],Q\u0010\u0018*\u0004z\u0006\u0010\u001e}\u0005>|H^cV@",
         "\u000fn\u0002\t\u0004.\b>Be\u0000z\u001d\u0018+^\\\u001c\u007f1\u0019?U\u0010|i\u0018\u0003:'Q7H\u0018T*u\u000e\u0018!\u0001<k=\u0017X\u0005\u0015\u000f#5\u0003\u0001:Am/.\u0002<KlM&\u0002&]7\u0010% \u0010k7\u000eUX/^\u0013N\u000e&iilK\u001c>is\u001a\u000bU,1x\u000b\b5\u00193z<OZ\u0001fo\u0001s\\[9\u000e/\t\u0004\u001b']QJ\u001c\u00159\u0000>\u0016\u000eT:1kN\u001a\u00182X+J\u0019\u0004V",
         "(:\u000fx?c/jO\u0014;7:l>oeFKd0],Pix\u001c$\u001bziY.n\u0015dHy\u001ap9*[G'n\u001b|(4AU;Fqg9/\u0005CKx\u001a+\u000f\u007fke\f[&&&ADk\u0017gm\u007f>_\u0011'M}\u0001Z&u|`\u001cZ\u001c_UI\"v\u0010*j]Nw,JL5~-`t){\u0004u jz\u0005\u0013t=&}8\u001de9}\u0016<\u0007d1*y`\u0015%2\u001bzj\u0011{g\"n?\u0017q^",
         "(!R\u000eav&\u007f\u001c\u001f\u001au+2@\u0002vG|p\u001a]&\u0010) MU \u007f9<Y\u000f\u001a",
         "34]W\u0005\u0005jiP\u000e}F)~Q\u0007\u0018=iiQ\u0013\rLh8P\u0002}",
         "=\u007f;6\u001ah\"y9$'6?}5)K\u0004c0iNH-<yhuW+>kUt\u001a,/e<4\u001e/3\u0001",
         "s\u0010\r'L*s\u0013Kx-/1\u0006\u0017e\u0015\u000fWc\u0011@T\u001aPn*wjuYP\nf\u0015\u0015GUDwNr$d.!c0tX('v:Vt>Rs\u0016&S\u001aq\u0014\u0010Vu\u0007eM+buMABsCn\u0013wkttU\tu\u001c\u0015DV\u0004zJ\u001bsQ\u000bQ}vMQ\u001bTJtAS\u0013\u0018C%oA\u000e~M{!Pu!T:r\u001b\u001a}F{q*O%R7yC\u000f!Q+\u001d",
         "\u0013\bO;\u001e8\u0012YN*n'N\u0001^+\u0014II\u001bM\"StI\u001eA9nuB\b_6\u001ft\u0013\tNF",
         "Ox8*n\u0018[-> WD\u000f;i,kK\u0018s1\u0001\bp\u001bjk}<aqY\u0017!jgnS\t\u0000nl|W\f\u0002\nGCw//%fng/&\u000b[HPj+\u0016\u001cIo3#-S\u0013ko%\u0015D\u0012T'$\bMiu\u0012t8\u0010ct\u001d~\n\u001ai'g%\u0013K@U\u001b\n4\u001dAZ&EnXSxf*2J\u0012{W!/G\u0013mhy5A[\u0017",
         "\u0014E!_\u0002F\u0014Fg\u0000cCVS\u0018)/\u001b ;\u001b>\ny9>'9Rz\u0006:\u0000\u0018\"`\u001f\u0011\u0014\u0006\u000f]\u0018N \u000f(\u001a\b-b\u001e\niJ\u0007:\u000b\u0013x5\u0007\u001a\u0000_M<=;\u001b\u0000FE\u0015$P)^DD\u0003\t.t>\u0005\u0013\u0019\"T9\u0012;;\f\u001b\b\u001a?P*\u001c\u0001O\u0019Y3^\u0019#;`Z\u0018\u0015@'\u001a\u0002X\u000b\u0013YY\u001aV\u0015N6\u0005\b\u0017\u0016\u007fc]\u001c[\u001e\u0016#Y\u001fGz",
         "VM-f(p\u000f\u0006/4C)Y@1?/\u001b\r\u0004kf{L\rE!7r#QW`4C",
         "W?\u0014R\u0006EW<R\rg@\u0015))&\u0007gVg&\u0002]Eh55W\u0004w]B\u000e\u0016[C\u00039\u0007*+bcZ 0\u001bi\tHPQ\u0004\u001c\tb#-\u0000fE=1\u0006\u0018JF=6\t _}NQ\u0017-D\u0007`\u0000Q\u0019aa{\n\u000f\u001d~u8\u00014\u000b`\ba>4'yc^(6 a\u007fn(m\tJKn\u0017\u000b\u0007\u0014\u0005\u007flWZZDa\u0005\u0017^YX\u0005"
      };
      g = var25;
      String[] var26 = new String[76];
      var26[2] = "java/lang/Integer";
      var26[3] = "java/lang/Boolean";
      var26[12] = "java/lang/Long";
      var26[15] = "java/lang/Void";
      var26[25] = "java/lang/Double";
      h = var26;
      Type var18 = Type.HORIZONTAL;
      Stream var10000 = var18.stream();
      IntFunction<Direction[]> lambdaLocal20 = Direction[]::new;
      Stream var19 = var10000;
      m$$SVyld1wMFw6mC9eb7ZbzXY6GqgzkGzeAee2rYFrhW9oFpD5MIKFw0jVoJVFMXh7OYzALJG3UoPngPF5gavvec3YlSkDj5p6NJ = ((net.minecraft.util.math.Direction[]) (java.lang.Object) (var19.toArray(lambdaLocal20)));
   }
}
