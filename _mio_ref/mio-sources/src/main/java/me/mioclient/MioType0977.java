package me.mioclient;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.thread.ThreadExecutor;
import net.minecraft.world.World;

public final class MioType0977 implements MioContract1416 {
   private final FeetPlaceModule m$$bkZbkfOc14Sv19w6qBjvTk8CiSrHofBa9tvaDoGBJEO78VaIvOYAUmL4Zg2eXODk99HDrOiuLTO3CauQUKAJnUdd3uDpvuG59;
   private final Map m$$vYEnGK1KCxBm4O7R3ewxscMRmJR2f0WDsYfUhiaDqmREQDVmuwWGh9J1TbZl5BwFUWpNhLW8goRklZR2TfaaBLXeqHCIzEAUK = new HashMap();
   private final Map m$$LnLPYq7NAeyLUmE7ipDEZIXEbd4wCSqob2dnR5HuWe1aVEZLPEhe8As6ehkTWFTNGwm6Mp0FJ0FBbH59zBUGt2azZUFJp3eWQ = new HashMap();
   private final Map m$$wUVj72RbPyvrMBWQ6D6ZSf3o0ZruFDfQkWcFrI1l9L5hWtp72eok1STscn1BB6k9OXEQhWCjSqgCM7DfTImxgZJSdnFeX4CwN = new HashMap();
   private static int protectionSeed = 746666922;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public MioType0977(FeetPlaceModule var1) {
      this.m$$bkZbkfOc14Sv19w6qBjvTk8CiSrHofBa9tvaDoGBJEO78VaIvOYAUmL4Zg2eXODk99HDrOiuLTO3CauQUKAJnUdd3uDpvuG59 = var1;
   }

   void onEnable(int var1) {
      Map var2 = this.m$$vYEnGK1KCxBm4O7R3ewxscMRmJR2f0WDsYfUhiaDqmREQDVmuwWGh9J1TbZl5BwFUWpNhLW8goRklZR2TfaaBLXeqHCIzEAUK;
      var2.clear();
   }

   void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType1552.MioType1554 var1, int var2) {
      long var3 = System.currentTimeMillis();
      MioType1552.MioType1554 var8 = var1;
      Packet var5 = var8.m$$EpV3ahd515goljGIrkIxZlTJjDVkPbjV9pzyiXR10vJw82aLbJQc052gOLQKaLtQaRBv9PC0iOrOkktbnEPbC2pFzmRli1zYD();
      if (var5 instanceof EntitySpawnS2CPacket var6) {
         EntitySpawnS2CPacket var9 = var6;
         if (var9.getEntityType() == EntityType.ITEM) {
            EntitySpawnS2CPacket var10 = var6;
            double var10000 = var10.getX();
            EntitySpawnS2CPacket var11 = var6;
            double var10001 = var11.getY();
            EntitySpawnS2CPacket var12 = var6;
            double var17 = var12.getZ();
            double var15 = var10001;
            double var13 = var10000;
            BlockPos var7 = BlockPos.ofFloored(var13, var15, var17);
            MinecraftClient var25 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            Runnable var20 = () -> {
               Map var10000x = this.m$$LnLPYq7NAeyLUmE7ipDEZIXEbd4wCSqob2dnR5HuWe1aVEZLPEhe8As6ehkTWFTNGwm6Mp0FJ0FBbH59zBUGt2azZUFJp3eWQ;
               Function<BlockPos, Deque> lambdaLocal7 = var0 -> new ArrayDeque();
               BlockPos var6x = var7;
               Map var5x = var10000x;
               Deque var4 = ((java.util.Deque) (java.lang.Object) (var5x.computeIfAbsent(var6x, lambdaLocal7)));
               long var8x = var3;
               Long var11x = var8x;
               Deque var10x = var4;
               var10x.addLast(var11x);
               long var14 = var3;
               Deque var13x = var4;
               MioType0977 var12x = this;
               var12x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13x, var14);
            };
            MinecraftClient var19 = var25;
            ((ThreadExecutor)var19).execute(var20);
         }
      }

      if (var5 instanceof EntitySpawnS2CPacket var24) {
         EntitySpawnS2CPacket var21 = var24;
         if (var21.getEntityType() == EntityType.END_CRYSTAL) {
            MinecraftClient var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh;
            Runnable var23 = () -> {
               Map var10000x = this.m$$wUVj72RbPyvrMBWQ6D6ZSf3o0ZruFDfQkWcFrI1l9L5hWtp72eok1STscn1BB6k9OXEQhWCjSqgCM7DfTImxgZJSdnFeX4CwN;
               EntitySpawnS2CPacket var4 = var24;
               double var10001x = var4.getX();
               EntitySpawnS2CPacket var5x = var24;
               double var10002 = var5x.getY();
               EntitySpawnS2CPacket var6x = var24;
               double var11x = var6x.getZ();
               double var9x = var10002;
               double var7x = var10001x;
               BlockPos var18 = BlockPos.ofFloored(var7x, var9x, var11x);
               long var13x = var3;
               Long var17x = var13x;
               BlockPos var16 = var18;
               Map var15x = var10000x;
               var15x.put(var16, var17x);
            };
            MinecraftClient var22 = var26;
            ((ThreadExecutor)var22).execute(var23);
         }
      }
   }

   boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Set var1, BlockPos var2) {
      int var7 = -655700711;
      MioType0431 var6 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
      long var3 = var6.m$$E9TUCQq6PRMURnhIbGGMqnDJ12F31MvFKyNNnsh7LNSQJpNvr7NgIPVN4eX3hPIXESqmhpunXkdTlVmObTLGt3EVlDkbvZyZC(var7) + 50;
      BlockPos var9 = var2;
      Map var8 = this.m$$vYEnGK1KCxBm4O7R3ewxscMRmJR2f0WDsYfUhiaDqmREQDVmuwWGh9J1TbZl5BwFUWpNhLW8goRklZR2TfaaBLXeqHCIzEAUK;
      MioType0977.MioType0978 var5 = (MioType0977.MioType0978)var8.get(var9);
      if (var5 != null) {
         BlockPos var11 = var2;
         Set var10 = var1;
         if (var10.contains(var11)) {
            return true;
         }

         long var10000 = System.currentTimeMillis();
         MioType0977.MioType0978 var12 = var5;
         if (var10000 < var12.a() + var3) {
            return true;
         }
      }

      BlockPos var14 = var2;
      Set var13 = var1;
      return var13.contains(var14);
   }

   void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(boolean var1, boolean var2) {
      ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      if (!((PlayerEntity)var9).isSpectator()) {
         ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((LivingEntity)var10).isAlive()) {
            ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (!var11.isRiding()) {
               ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (!((LivingEntity)var12).isSleeping()) {
                  long var3 = System.currentTimeMillis();
                  int var16 = 280708438;
                  long var14 = var3;
                  MioType0977 var13 = this;
                  var13.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var14, var16);
                  int var18 = 2097862207;
                  MioType0977 var17 = this;
                  BlockPos var5 = var17.m$$TdLOHOyl9snjhwjrtbN7YBaeXtg93vfpI2fcAtU3v8r5ONz4MyN7bL5SgEr0Vx6d9ATZntEZzFxapHrmeZGXCyjR3jMfluiZ4(var18);
                  if (var5 != null) {
                     int var20 = 1595531749;
                     BlockPos var19 = var5;
                     if (!MioType1431.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var19, var20)) {
                        int var21 = -561111701;
                        boolean var10001 = MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(
                           var21
                        );
                        boolean var24 = var2;
                        boolean var23 = var10001;
                        BlockPos var22 = var5;
                        Direction var6 = MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                           var22, var23, var24
                        );
                        if (var6 == null && !var1) {
                           return;
                        }

                        int var25 = 1517428458;
                        int var7 = MioType1253.m$$iJ3keIJPFMSwQY3nHndeUnfkrB0lyN1xkQCzF23cDor7WVazbedxUdP2f0JCNFz6BiuVeRFJz2EMQU10MeSs3AQvrhT7h0ruX(var25);
                        boolean var27 = true;
                        Item var26 = Items.FIREWORK_ROCKET;
                        MioType1253.MioType1254 var8 = MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                           var26, var27
                        );
                        int var30 = 670469504;
                        byte var29 = 2;
                        MioType0948 var28 = MioClient.m$$4Qdsuca4hnM7NambPA6kfZdU4UfRfMCBOnFwQJn5rRbIAkE852xRDpcm0fSroCQF2kfV0cQeRQQD0ToLpa1fYY02LJpsG6VE7;
                        if (var28.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(var29, var30)) {
                           MioType1253.MioType1254 var31 = var8;
                           if (!var31.b()) {
                              return;
                           }
                        }

                        Runnable var34 = () -> {
                           boolean var6x = false;
                           MioType1253.MioType1254 var9x = var8;
                           Hand var7x = var9x.c();
                           int var11x = 476597723;
                           FeetPlaceModule var10x = this.m$$bkZbkfOc14Sv19w6qBjvTk8CiSrHofBa9tvaDoGBJEO78VaIvOYAUmL4Zg2eXODk99HDrOiuLTO3CauQUKAJnUdd3uDpvuG59;
                           if (var10x.m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(var11x)) {
                              var6x = true;
                              int var13x = 235895651;
                              Hand var12x = var7x;
                              var7x = MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                                 var12x, var13x
                              );
                              int var14x = 711019043;
                              MioType1000.m$$p7eYc2pLpP9ZQhtg1T3K2MtmeVdFhcNWaefipc9eLXXBFRjUjFqzXDiWg8cf4qa668gHbpTO3ymSmX5ZuOESHUNtuMrENWICS(var14x);
                           }

                           Vec3d var10000;
                           if (var6x) {
                              BlockPos var15 = var5;
                              var10000 = var15.toBottomCenterPos();
                           } else {
                              var10000 = null;
                           }

                           Vec3d var8x = var10000;
                           int var21x = 520718947;
                           Hand var20x = var7x;
                           boolean var19x = true;
                           Direction var18x = var6;
                           Vec3d var17x = var8x;
                           BlockPos var16x = var5;
                           MioType1431.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
                              var16x, var17x, var18x, var19x, var20x, var21x
                           );
                           MioEnum0366 var24x = MioEnum0366.INTERACT;
                           Hand var23x = Hand.MAIN_HAND;
                           MioType0038 var22x = MioClient.m$$WJo1vFFRvBQTIDoD76lwq8JRi5CHAWFdHVJvIvHeGOKP5Yfm4h4pNyd27yRnYaVNWBEE3Eqo5LqmVdrtouUBe65tMLW7j0WMQ;
                           var22x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var23x, var24x);
                           int var26x = 476597723;
                           FeetPlaceModule var25x = this.m$$bkZbkfOc14Sv19w6qBjvTk8CiSrHofBa9tvaDoGBJEO78VaIvOYAUmL4Zg2eXODk99HDrOiuLTO3CauQUKAJnUdd3uDpvuG59;
                           if (var25x.m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(var26x)) {
                              int var27x = 711019043;
                              MioType1000.m$$p7eYc2pLpP9ZQhtg1T3K2MtmeVdFhcNWaefipc9eLXXBFRjUjFqzXDiWg8cf4qa668gHbpTO3ymSmX5ZuOESHUNtuMrENWICS(var27x);
                           }

                           Map var33x = this.m$$vYEnGK1KCxBm4O7R3ewxscMRmJR2f0WDsYfUhiaDqmREQDVmuwWGh9J1TbZl5BwFUWpNhLW8goRklZR2TfaaBLXeqHCIzEAUK;
                           MioType1253.MioType1254 var28x = var8;
                           ItemStack var29x = var28x.m$$KN3KLxV2FoDnDIC0sgcn6chnVfM0OhazlrsBRb4hrvOL1EPFXtafmL6qnVXJ912ha73U313lmrA0HwUX8DHXx9AIM1UDvLNxV();
                           MioType0977.MioType0978 var32x = new MioType0977.MioType0978(
                              var3,
                              MioType0373.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var29x),
                              var5
                           );
                           BlockPos var31x = var5;
                           Map var30x = var33x;
                           var30x.put(var31x, var32x);
                        };
                        MioType1253.MioType1254 var33 = var8;
                        int var32 = var7;
                        MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var32, var33, var34);
                        return;
                     }
                  }

                  return;
               }
            }
         }
      }
   }

   private BlockPos m$$TdLOHOyl9snjhwjrtbN7YBaeXtg93vfpI2fcAtU3v8r5ONz4MyN7bL5SgEr0Vx6d9ATZntEZzFxapHrmeZGXCyjR3jMfluiZ4(int var1) {
      ClientPlayerEntity var17 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Set var18 = MioType0342.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL((LivingEntity)var17);
      Stream var10000 = var18.stream();
      Predicate<BlockPos> lambdaLocal20 = MioType1312::m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba;
      Stream var19 = var10000;
      var10000 = var19.filter(lambdaLocal20);
      Collector var22 = Collectors.toSet();
      Stream var21 = var10000;
      Set var2 = ((java.util.Set) (java.lang.Object) (var21.collect(var22)));
      int var24 = ((1866331067 + var1 >>> 5 | 1866331067 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      ClientPlayerEntity var23 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      Set var3 = MioType0342.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8((LivingEntity)var23, var24);
      int var25 = ((948724059 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (948724059 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ 746666939;
      Set var4 = MioType0869.m$$bkZeSBRaYEVdBbWQVNKYtt31i40Xfem4RCF4ZYQnv9irRbrTTrjOYBwWTwutw4k8JcD0DBFb4FmN5XmVS3JcBP4YtXBP5NkOr(var25);
      long var5 = System.currentTimeMillis();
      boolean var7 = false;
      Set var26 = var3;
      Iterator var8 = var26.iterator();

      while (true) {
         Iterator var27 = var8;
         if (!var27.hasNext()) {
            break;
         }

         Iterator var28 = var8;
         BlockPos var9 = (BlockPos)var28.next();
         int var29 = (-125471490 ^ var1 << 3) + 2916667 ^ var1;
         int var32 = Integer.reverse(var29) - protectionSeed;
         BlockPos var31 = var9;
         MioType0977 var30 = this;
         if (var30.m$$oD6N2vPiO2PgKUzmcOsVdbZ0E8bFU3QT8PGakmziHYDKNqO5DKNz7dd712BU8dLDoazWFIl9p1zujdROLzBVthMg5ZDT9sSuV(var31, var32)) {
            int var35 = (1622421232 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1);
            BlockPos var34 = var9;
            MioType0977 var33 = this;
            if (var33.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q(var34, var35)) {
               var7 = true;
               break;
            }
         }
      }

      Set var36 = var3;
      var8 = var36.iterator();

      while (true) {
         Iterator var37 = var8;
         if (!var37.hasNext()) {
            return null;
         }

         Iterator var38 = var8;
         BlockPos var67 = (BlockPos)var38.next();
         int var41 = ((1367377360 + var1 >>> 5 | 1367377360 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
         BlockPos var40 = var67;
         MioType0977 var39 = this;
         if (var39.m$$oD6N2vPiO2PgKUzmcOsVdbZ0E8bFU3QT8PGakmziHYDKNqO5DKNz7dd712BU8dLDoazWFIl9p1zujdROLzBVthMg5ZDT9sSuV(var40, var41)) {
            Set var44 = var2;
            BlockPos var43 = var67;
            MioType0977 var42 = this;
            if (var42.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var43, var44)) {
               BlockPos var45 = var67;
               BlockPos var69 = var45.down();
               int var46 = ((1075686479 + (protectionSeed - var1) >>> 6 | 1075686479 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
               int var48 = Integer.reverseBytes(var46) ^ protectionSeed;
               BlockPos var47 = var69;
               if (MioType1312.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(var47, var48)) {
                  int var49 = -1271942107;
                  int var10002 = (Integer.reverseBytes(var49) ^ var1 - 37) + 43 << 16;
                  int var50 = -1271942107;
                  int var51 = (var10002 | (Integer.reverseBytes(var50) ^ var1 - 37) + 43 >>> 16) ^ 746666963;
                  int var54 = Integer.reverse(var51) - 37;
                  BlockPos var53 = var67;
                  MioType0977 var52 = this;
                  boolean var10 = var52.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q(var53, var54);
                  if (!var7 || var10) {
                     BlockPos var56 = var67;
                     Map var55 = this.m$$vYEnGK1KCxBm4O7R3ewxscMRmJR2f0WDsYfUhiaDqmREQDVmuwWGh9J1TbZl5BwFUWpNhLW8goRklZR2TfaaBLXeqHCIzEAUK;
                     MioType0977.MioType0978 var11 = (MioType0977.MioType0978)var55.get(var56);
                     if (var11 == null) {
                        if (var10) {
                           BlockPos var58 = var67;
                           Set var57 = var4;
                           if (!var57.contains(var58)) {
                              return var67;
                           }
                        }
                     } else {
                        long var12;
                        boolean var71;
label51: {
                           int var60 = ((1373730978 + (protectionSeed ^ var1) ^ 34) >>> 10 | (1373730978 + (protectionSeed ^ var1) ^ 34) << 22) - (var1 << 17)
                              ^ 5696;
                           MioType0431 var59 = MioClient.m$$i5MrzpqlNzjyKaoOoxk5d5Da0kJwUWpcfglBRpOpJX10E3WSU8OoG78xfxi0Xf8z5JZhPzogPsD9QQNZGZqAgAoFsj7IAsuOz;
                           int var70 = var59.m$$E9TUCQq6PRMURnhIbGGMqnDJ12F31MvFKyNNnsh7LNSQJpNvr7NgIPVN4eX3hPIXESqmhpunXkdTlVmObTLGt3EVlDkbvZyZC(var60);
                           int var61 = 1276172614;
                           int var10001 = (Integer.reverseBytes(var61) ^ var1 - 37) + 43 << 16;
                           int var62 = 1276172614;
                           int var63 = (var10001 | (Integer.reverseBytes(var62) ^ var1 - 37) + 43 >>> 16) ^ 746666963;
                           var12 = var70 + (Integer.reverse(var63) - 37);
                           long var14 = var11.a + var11.b * 50L;
                           if (var5 < var14) {
                              BlockPos var65 = var67;
                              Set var64 = var4;
                              if (var64.contains(var65)) {
                                 var71 = false;
                                 break label51;
                              }
                           }

                           var71 = true;
                        }

                        boolean var16 = var71;
                        if (var16 && var5 > var11.a + var12) {
                           return var67;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean m$$oD6N2vPiO2PgKUzmcOsVdbZ0E8bFU3QT8PGakmziHYDKNqO5DKNz7dd712BU8dLDoazWFIl9p1zujdROLzBVthMg5ZDT9sSuV(BlockPos var1, int var2) {
      BlockPos var4 = var1;
      ClientWorld var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var5 = ((World)var3).getBlockState(var4);
      if (((AbstractBlockState)var5).isReplaceable()) {
         ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         BlockPos var6 = var1;
         BlockPos var8 = var6.up();
         ClientWorld var7 = var10000;
         BlockState var9 = ((World)var7).getBlockState(var8);
         if (!((AbstractBlockState)var9).isReplaceable()) {
            return true;
         }
      }

      return false;
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BlockPos var1, Iterable var2) {
      Iterable var5 = var2;
      Iterator var3 = var5.iterator();

      while (true) {
         Iterator var6 = var3;
         if (!var6.hasNext()) {
            return false;
         }

         Iterator var7 = var3;
         BlockPos var4 = (BlockPos)var7.next();
         BlockPos var9 = var1;
         BlockPos var8 = var4;
         if (((Vec3i)var8).getManhattanDistance((Vec3i)var9) == 1) {
            BlockPos var10 = var1;
            int var10000 = ((Vec3i)var10).getY();
            BlockPos var11 = var4;
            if (var10000 == ((Vec3i)var11).getY()) {
               return true;
            }
         }
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Deque var1, long var2) {
      while (true) {
         Deque var5 = var1;
         Long var4;
         if ((var4 = (Long)var5.peekFirst()) != null) {
            Long var6 = var4;
            if (var2 - var6 > 500L) {
               Deque var7 = var1;
               var7.pollFirst();
               continue;
            }
         }

         return;
      }
   }

   private void m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(long var1, int var3) {
      Map var4 = this.m$$LnLPYq7NAeyLUmE7ipDEZIXEbd4wCSqob2dnR5HuWe1aVEZLPEhe8As6ehkTWFTNGwm6Mp0FJ0FBbH59zBUGt2azZUFJp3eWQ;
      Set var10000 = var4.entrySet();
      Predicate<Entry> lambdaLocal6 = var3x -> {
         Entry var4x = var3x;
         Deque var10001 = (Deque)var4x.getValue();
         long var7x = var1;
         Deque var6x = var10001;
         MioType0977 var5x = this;
         var5x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6x, var7x);
         Entry var9x = var3x;
         Deque var10x = (Deque)var9x.getValue();
         return var10x.isEmpty();
      };
      Set var5 = var10000;
      var5.removeIf(lambdaLocal6);
      Map var7 = this.m$$wUVj72RbPyvrMBWQ6D6ZSf3o0ZruFDfQkWcFrI1l9L5hWtp72eok1STscn1BB6k9OXEQhWCjSqgCM7DfTImxgZJSdnFeX4CwN;
      var10000 = var7.entrySet();
      Predicate<Entry> lambdaLocal9 = var2 -> {
         Entry var3x = var2;
         Long var4x = (Long)var3x.getValue();
         return var1 - var4x > 500L;
      };
      Set var8 = var10000;
      var8.removeIf(lambdaLocal9);
   }

   private boolean m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q(BlockPos var1, int var2) {
      long var3 = System.currentTimeMillis();
      BlockPos var7 = var1;
      Map var6 = this.m$$LnLPYq7NAeyLUmE7ipDEZIXEbd4wCSqob2dnR5HuWe1aVEZLPEhe8As6ehkTWFTNGwm6Mp0FJ0FBbH59zBUGt2azZUFJp3eWQ;
      Deque var5 = (Deque)var6.get(var7);
      if (var5 != null) {
         long var10 = var3;
         Deque var9 = var5;
         MioType0977 var8 = this;
         var8.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10);
         Deque var12 = var5;
         if (var12.size() >= ((2031569532 ^ var2 >>> 4) - 1308299604 ^ protectionSeed & var2)) {
            return true;
         }
      }

      MioType1277 var10000 = MioClient.m$$RnC9ZVOaz4XbgjLgTbfd4orKswfxFX4mRkAzI6XyvOz01x9lZgdTp3TCEkZBCcHk7PIy1vxmqwDqN1vR4Q9NFCi44VUdqw3hP;
      int var13 = 2071684412;
      int var10002 = (Integer.reverseBytes(var13) ^ var2 - 37) + 43 << 16;
      int var14 = 2071684412;
      int var15 = (var10002 | (Integer.reverseBytes(var14) ^ var2 - 37) + 43 >>> 16) ^ 746666963;
      int var18 = Integer.reverse(var15) - 37;
      BlockPos var17 = var1;
      MioType1277 var16 = var10000;
      double var21 = var16.m$$lGuulQ6vEza3s83gVqtV7SGSP3ZUVakhu5bJzZV1MYjZUegL6HA8dsQ1X5IA6hLsYMF32lRku8AEHhwmDKzo15BLUdynLAONx(var17, var18);
      long var19 = 4606281698874543309L;
      return var21 > 0.9;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      long[] var0 = new long[]{
         2018918250496036642L,
         -6100375977356440842L,
         -7308350412628334437L,
         1267640181859902201L,
         1960020323226967605L,
         3415723982867863864L,
         4856164058830272461L,
         5779392792878697694L,
         8601120321207776675L,
         6238092637902298974L,
         -6731806281945262289L,
         2594914799851664632L,
         -7136805075853817356L,
         6675540014107809428L,
         -3748563923792900039L,
         9116709512496569759L,
         -2913344010174895396L,
         7049031860698617744L,
         1958615227225885874L,
         7926510324844540521L,
         -4138514442937743264L,
         -5603737224386634901L,
         -6594797884079071740L,
         316005965764209464L,
         8939111735686220725L,
         -4647577850626648873L,
         -6289919241152231459L,
         3623315992407601244L,
         5618875156354444655L,
         901274265055732914L,
         7656134703241256884L,
         7504018716162482674L,
         4255226919120147L,
         -1518506581669518157L,
         -523221558121650746L,
         7474111077622680065L,
         -2674697263913789034L,
         7233299022501528209L,
         -293495766959757503L,
         -7617164649414868141L,
         -8673794094340618449L,
         2281093117278655460L,
         8393509345134274793L,
         -3652193230717539167L,
         -3208264383091601651L,
         -4357965702609212946L,
         5063022222894668963L,
         7396182123278722509L,
         -8264154925940745014L,
         -2158715747088564189L,
         -1228215072709783039L,
         -80862650275105829L,
         -5518072351643360877L,
         1602315897294962232L,
         6837272903475448747L,
         926068931972936885L,
         83720355428698496L,
         5672638133470428243L,
         4101380826229530249L,
         430084658623305052L,
         1037818440649555922L,
         -5502813261881963522L,
         295715884037295286L,
         -1322216341701956546L,
         -1467497263627828979L,
         -6646807631956834643L,
         913085663348483233L,
         7682723711127925819L,
         8299619449557839901L,
         55255635561379594L,
         6872164586924060658L,
         -4095767923317047886L,
         6526448744515331720L,
         -4838993759081112995L,
         35633219503494321L,
         -7408760978086803089L,
         8065985523947338648L,
         1135139747222754977L
      };
      c = var0;
      Integer[] var1 = new Integer[78];
      d = var1;
      long[] var2 = new long[]{
         8466878352172785911L,
         -5896974421810165226L,
         8143079844198027184L,
         -1011148026346471327L,
         8861051884985545730L,
         8460960346331659558L,
         1049623554657899657L,
         -7067894551464301626L,
         1754163941007034988L,
         6818098443298559131L,
         4015181932173745901L,
         633854685429663105L,
         6973191289194669474L,
         8452482063103863685L,
         7728595406838089508L,
         7149450527264734171L,
         931411901524622011L
      };
      e = var2;
      Long[] var3 = new Long[17];
      f = var3;
      Object[] var4 = new Object[]{
         "\u0010`\tO&C\u001eiNG!XSh\u0003\u0006&fNnBk\u0005|;HtU\u001euNkoL+I(kAI=nMi^l~T\u0016TdX\t\u001eNfcM=\u001b*SFX-I\u0019}rF\u001f\u001e\u001b5ma\u0001j\u00073eK:z\u0018Wah5\u001e8Hvw~\u001c0`tQ|m,sUJ\u001b\u001b\u00155UW\u0017\b\u0010!\u0003v\u0007u\u001e_\u0012L\u001bB\u0014mLC'E\bC~s\"h\u000fQA\u0016*YOAds;h\u0013uFR8m>bjS|E\tp}\u0012:\u001d\nf}\u001b\u0018A0F~h\u007f\u007f\t2RK\u0018N\u0018Jt[\u001et,WJl,G'vjM\u001eX.cQQx\u001b3GNo",
         "\u0007n\u00129\u0016C\u0007n\u0005e\u001aL\u001d%\u0005{\u001aY\u001aTW B\u0013",
         "\\7HD+,R>\u000fL,7\u001f?B\r\u0006\u0011E\u0015\na -^\u001dTo\u0017vD\u00143\u001d1\u0001`1Pn{qe*%\u001a'$Ec\t`z\u0011c\u0002+O$vK?*n.vV<\u0001J;7\u007f\u001f h\u001b6]\u0019\u0003M'4w\n,E/\u0019X9\u0003nt\u0015[%\u0010M*\u000bg\u0003/S\u0010,\u00031U~t",
         int.class,
         "\u0015IX\u0016\u0016*\u001b@\u001f\u001e\u00111VAR_\u00102\u0000[NKM\u001f\u0013d\u0005\u0015:5\u0000@\u0000\u0003K7\f\u0014\u001581\n\u0002m32\u000b\u0000\u001b@\u0010\u0002\u0006':N.L\u0016t\u001bC\u0019\u0011\u001c+\t\u001c\u001b>=tJA7\u0017;+IG0O4$(B\u0003\b\r27d49\u0014\u000f\u0019yF\u000fM\rI\u0015\u0004\u001e\u0005\u0012\u0000V\u001d7\f",
         "?8\u0005Nc5?8\u0012\u0012o:%s\u0012\fo/\"\u0002CS=d",
         "<S?EJ)<S(\u0019F&&\u0018(\u0007F3!iy_\u0014",
         "d0K3bxd0\\onw~{\\qnby\n\r.:!",
         boolean.class,
         "*-!DZf*-6\u0018Vi0f6\u0006V|7\u0017dX\u00017",
         "qlOF]E\u007fe\bNZ^2dE\u000f\u0004d[F\u0006CDzVF2~saR|6BszR@\u0018\u001axKSz\u0011\\u~]Y\u0006`rlyc\u0019_^YSe&nXrs8\u001bE\u0000Pxk6LXhI;6@||~S*rNYJm(bXORN8b_o/NS\u001b\u007f\u001f,H\nm\u0006",
         "4nj/Lz:g-'Kawf`fa&\u0014|\u0013uHo\u0001a4{\u0013D`;\u0016\u0012Lv\u0018>\rudb7<(tqR E(\u000bObibs\u0012L{\nZ)s\u0013&lDup\u0010Pir%\u0003iR7J!\u0004kG\tbs+pY4x\u0003\u0003q\"n\u007f\u0015%nLj\u007f\u0001\u0004R{;s\u001d-\u0014",
         void.class,
         "8t5\u0016\u0014\u00036}r\u001e\u0013\u0018{|?_E\u0001\u0006f^\u0018'('|#H\u0019\u000f3al269\u0012Wm\u0018.;/FI\b\u0018?9i~\u0016\t'mvm6%\n'v\"\f7\u0003%k+KH>f(~\u001d7\u000e$wa1.58 u#*\u0006\u001cvU2(\u0002\u001f@W/6\u001c\u0018b+*96&i^JI",
         "7GsH\u001ct)Oi\u0007\u007f`-",
         "zb\u001eK\"bqm\u000f\u0004Clzf\u000b^",
         "^/\u0010\u0019Y\u0011P&W\u0011^\n\u001d'\u001aPs2g\fO@\b)Q\u0000V\u0001\u0003\u001d{\u001a|$h8B\fGFB(\u0004:Y?zOU\u001fF#~\u0012J{S\u0018d+b\ty8\\'i2\n\u0017CNU3G\"T5e\u001cJ\u0007\u00039J?x>y\tE.U$g\r}\u0000Z\u0010C7\u007f+JGh\u0012V\u001fFD\u0001",
         "vu{n\u0018Ex|<f\u001f^5}q'+rSC\u0000p\u0003\u001fW\\'5+FJB;4$nAQ#0\u0007BAi\u0014pAmQ$\u0011z6I}g\u0012z\u0015zn\\mY pA^mEB|#Y\u00050Bhaflh2r\\D\u0004`Cpi^\rj\u0012ZbJ\u0012g\u0015]V`4r\u001bZUV9n(",
         "0?>&\u0010\u0012.7$iz\u0002++-",
         "fh)`:'x`3/r'bj+h{<\"O*ow&ef1",
         "g$e-Rjl+tb0ic\"",
         long.class,
         "n\u0003%[\f\b`\nbS\u000b\u0013-\u000b/\u0012<)Z>yr\u0000%l\t;B\u0006%g\u0012`l\u0001\u0015u-lX=,U\rcD?PR1IS6RI^[N1\u00162\b<b6!h\u0000?|\u001c\u00010\t~T\u001c)wQ]b3\u0011:\u000baG\u00174h'E|\u001f3s!fC]3Q\u001fAf\f+T\u0005LZ\f",
         "AV+\u0000`R_^1O\u0003F[\u0013\u0018\u000f:UR",
         ",\u0019U*=Z,\u0019Bv1U6RBh1@1#\u00107`\n",
         "\b2@vL\u001d\u0016:Z91\r\u0016",
         "}\u0017c\u007fi\u0000v\u0018r0\u0014\u0015d\u0002ps",
         "\u0011\u001dG-X^\u000f\u0015]b?_\u001e\u000eP8\u0019Y",
         "^x\u0013]<mPqTU;v\u001dp\u0019\u0014\u0000[\u0003|Xf=nvEw@\u001ee]qyx\u001a`~Qy~\u0005gj/tE\u0014HwL{s$`Is\u000bH\u0011`\n(g\b<w`pK\t'eZux\u0007\u0003Hb)v\u0002fLVsKt\u0003ZujMr>7\nWGumAQt\u000bUeaYR\u000f\\\u001f",
         ">)NLvp0 \tDqk}!D\u0005Yw\u0016;,GVR>/\u0005\u0013r*;z2QIP%tQh~S;\u0007\u0002K[P25R\u0011&]6{1cH\\<~\u0014\u0019Ik=\u001f\u0003wRt&\u001f*llG=\u001a\u000bUoQ\u0002\"8lggc\t2P,]k6\u000bgJ.\u0016\u001bTYU/`5\u0017Vh",
         "6r}%c9(zgj>8.vj)c\u001f(an% ",
         "k2\u0002h<qu:\u0018'aps6\u0015d<Gn?\u0018lqpn!",
         "_BL>]\rTM]q:\u000fAF]:\u0001",
         "*[HDyD$R\u000fL~_iSB\r{@\u0000\rW\\ZDuQTZYG#w\bE~M\nQ+|X\u007f\u007fR-a(m0_7b|h\u007fN.\u001f[G=w,jR@\nx\u0015\u0010DZ2M(OVB!\b\u000fCGqqH\u000b_gE?W'DaE\u001dO\baCe%\n\u0017Pc|\u0015V\u0007zW",
         "@\u007f\u0015\u000fgm^w\u000f@/mD}\u0017\u0007&v\u0004N\u0011\u000b-qI\u007f\u0017\u000b",
         "\u0016\t\u00049\u00189\u001d\u0006\u0015v\u007f!\u0019\u001a\u0013:Z0",
         ";6H%\u001e\b%>RjC\t#2_)\u001e>>;R!S\t>%M",
         ")z\u001ajIN)z\r6EA31\r(ET4@\\r\u001c\u0017",
         "?\u0002*\f\u0001\t?\u0002=P\r\u0006%I=N\r\u0013\"8h\u0011T",
         double.class,
         "Mr_z1pMrH&=\u007fW9H8=jPH\u0019bl-",
         "WE`T>-YL'\\96\u0014Mj\u001d=ubrwx\u00150{A:za\u0017\r\u0014|w0rpo6C'\u0013|Z=\u00011p\bw\u007f\u007f\u0013\f\\g\u0014q30pe)m`\b\rH\u0005m\u00138vf4Q0*\ni8V>\bh\u0017~H5'\nvvv6._Z\u001c\tf(m\u0012\u0002t?7\u000f\u0013=@\u0006",
         float.class,
         "`\t\"\u000f\u0019Uk\u00063@sV\u007f\n8\u000b",
         " kGS+\u0019.b\u0000[,\u0002ccM\u001a\u00075:K\fR\t@\u0002c,\r.1\"j8X\fN{I\rU;'?9\u001eJw\u0018/}\u0001h\u000b3\u0003h\u000fy\u00009\u000f9\u001cT\u00009\u0015J\u000eT#%>o=y\u0003!\by\u0000\u0006\u000f?\u001cl\u0002\u007f\bA\u007fi\u0001ht/9^#R%\u0010y[^s\u000e\u0013\u00197,s\u0003",
         "\u0007\u001aAC\"^\t\u0013\u0006K%ED\u0012K\n\"{Y\u0014\ng\u0001a,2<Y\u001ahY\u0011'@/T?\u0011\tE9sZ\u0013\u0016`zI\u0001.,T\r\u0003Y\u001c+A9\u0006=)\u000eT)T\u000e\u0007:J\u001b\u0003\fO%m\u0005w\u0010I-G>g\u000f-)d1\u0003/2>{z\u0001'\u001a<]xp;\t\u001dF\u001f\u0006\u0002O\u001d[\u0013",
         "\u000b\u000e?\u000b4\n\u000b\u000e(W8\u0005\u0011E(I8\u0010\u00164z\u0012`Q",
         "x.e\u0000NRx.r\\B]berBBHe\u0014&\u001a\u0015",
         "2%d\u001b\u0002\u0007<,#\u0013\u0005\u001cq-nR3+2\u000f\u0001/;-4\u0004>$[#(t|3\u001b\u001969\u0007F;^1\u0012->&,k5'OS\u00120\u0002\u0012\u0003\f)\u001d8\u0003GY\u0005\u0006\u0016\u0018\u001e:\u001dj&\"<()>\n'@$Y(\u000e)G\u001b,\u0013\u0013$A_\\mxy1\nP\u000f\u0016~1\u0013=\u001d\u0006!?%",
         "\\1j{j\u0010W>{4\u0016\tX>}x(\u0019",
         "<\u0015lVGV<\u0015{\nKY&^{\u0014KL!/+I\u001a",
         "0FQ*sw0FFv\u007fx*\rFh\u007fm-|\u00146''",
         "3\u001a\u0011Y\u0016C=\u0013VQ\u0011Xp\u0012\u001b\u0010\fC\t\u001eHQ\u001c\u0014o\u0017Ic)\u001b0/k@\nm\u001cO[M\b`f\rLB\u0013I77\u000eD\u0016\u001f\u0012=hV6BoFY\u0007Nf7\fou(@\r\u0006eG\u000f~0\u001drS\u0012M\u0007N\f\f'\u001bh1y\u0005'\u001d\u0007\u000ejx\u0005^62J@\nxj\u001d\rRG",
         "\u0005{]3[a\u0005{JoWn\u001f0JqW{\u0018A\u001b(\u000f>",
         ">\nta>Z0\u00033i9A}\u0002~(\u000e{\n7(H2w<\u0000jx4w7\u001b1V3G%$=b\u000f~\u0005\u00042~\r\u0002\u00028\u0018i\u0004\u0000\u0019W\nt\u0003Db\u0001mX\u0004s8\tnF.S`\u0000/n.{'X\fX\u0001Cj\u00020}%f8.\u0014F-a#(7yoa\u0001\u0016\u0010\\>y\u0004\f\u001d`>\u0011>K~X\u001fl05ob\u0003[:\u00071m?\\&)\u0003]:q!;<82@a+\u0019]#q=\u001f;| t\u0010\b\u0017}d\\'\u001a\u0000<\"\u0004$\f\u00005\u0000X\u001e,\u0003Fgf'X/e\u0000W6 \tu\u0006m\u0002=7B4^\t\u001c\u0017c\u0006A\u0000\t,\u007f`\u0002\u001d-3A",
         "`\u0004\u0007T O`\u0004\u0010\b,@zO\u0010\u0016,U}>AIu\u0014",
         "2\u007fil_D-zw=eA`5ur\u0002X\u0000AJq'|6DI]_\u0019\u0015Cpj;U\u0015upB:K&uSA\u001b\u0018 SnJ/t7y4R\u001dO#W`g\u0019Z\u000eyjzX^\ne28\u0018\u001e0A5\\\u001di4b5L!_&ejn\u000bn\bpR9 uq&bx\bJ=T]\u0003\u001a\u001b>&nj\u0001I x\u000f>\u0002^3d`f[Fw\u00196f\t\u001c|}m:\u001a$",
         "@\n/'`o\tU)-\u0001gUI,\u0017O^\u0015\t\nvn]0\u0005\n|1@<<\u001e\u0011CK\u001e\u0000#5es\u0016,s\u0004~ZA\u0015\u001d\u0012fA\u001e?\u007f<8x\u0003[\t'[}:\u000e80g8\u001d:=38`+4{,8s3\u001d\b\u0006C9\u0019\u001e\f6AI$\u001d\u000e\u0011^AI^\u001bvj\u007fC(\nM8n\u001c\u000espf}I\u000fCwf:B\u001d'+l;\be",
         ";XO\u001c*D;F^O\u0012E'D\\ItR\u0006_CIWO>ZG_\u0012@`P\\TsR(RK$",
         "J\u000bO-P\u001dK\u0003\u0018s,\u0018_\u000fHu@*\u000eN\u0014-\u0010}\u000f\u0014RmQ\u0012WMJ),",
         "6\n\u001eQJ\b)\u000f\u0000\u0000p\rd@\u0019|K\u000b%-:f>-\u0013\u0013!oK\u000e\b\n\u0014S-\u000e&\u000f\u0002tH\f9*AN\u00131\u0003\u001e6\u0004K\u0003\u0004\u000b\u0002\u0001/6!\u001e\u0012S\u001c\u0018\u0015\u0000 \u0004\u001eP\n'>p\u0002V\u0002\r\u0005`\u001d2\u0006.\n\u0004=-\u00111A\u00065\u0005\u0013\u0017Cw)\u00162\f$\u0001\u0010P2\u0011(>J\u000fpW\u0000Z\u0016\u0005q\u001dx\u0004\u0017Ps\u0014\u001cX\u001dQ9l",
         "t>@Q$y.x\u0011\u0005\u0018$x4W<q<j5TD{:t#+",
         "*!2Qt\tk2<E\u0006\n=d \u0015_/-\fkH`\u0002`y)E_\u0000M22wA\u001e}\n\u0016ky,Z\u0010\u0012ii2`x\bi@/]02\u0011W+)\u0012oqw5p4\u001dzoU@1\u0015s7-Ms`L>\u000et4lV|\n+r\u001cLA\u0005M9aNO3Lq2SkS]\u0007+(=\nrx R?\u0005x)P\u0014`\u001e/+ T~\u0011oHmDw\u001eq7*Pf^\u0011u7Ry\u0012~-nJ=o/-9W`\u000ej-*C\u0006UvpkPb\t|q!(;\bk7-GcQssP",
         "db:J\rTj}g\u00146^2|r\u000bJX\u0014wC\u001cMX3e\n\u001fHJ$fr\u0015NT2\u0019f\u000e\\S(t3\u0013GPUpt\tGJ-zr\u0017Q5",
         "\u0003JD/uM\u001f\u000eC&\u0018|:Mh\u0011yE\u0011V\u0004\u001a%\u0017\u0000uf\u0004'w'R];}\u0016Cu^2i\u0016'u\u0003 Qu\u000fki}gw7xP+eJ<\u000bS|VC0Rv:TT'Zd\u001c@U!e\b\n\\K>\n[:j@Bv^\u001dHh\u0010\fh\u001bXE4rIyX^\u001eyy@v\u0014\u0010OI!d\\\u0012X9z\u007f\u0016EM]&u\u0017\u000f5",
         "/j4U\u001b\u001any:Ai\u00198/$q,\u0002)f\u001f\u0015V>TN1\u0016\u00038xR\n\u0016&'NjfOQ\u0001tI2\u0013\r-R93K\u0010\u001cMc\u001f@R\u0010W;\u0012o\u0005\u0011dI\u0004g\n,Egm}$\rdM1\\2%[J\fi$\u001dH[mL2\u001a.s?K\u00038/h\r^\u0018\"jC2,S\u001b,8.H\u000f\u0011-rV\u0011\u000e\u0006k~9IW\u001e/\u0003",
         "g\u0007\u0010F$1uBMEB5k\u001dEv#7w\u0005!Q<2}\u0006Y[:,ky",
         "a;y[\u001fYc4s\noF7\"z\f\u0003tcf\"TS#a;y[\u001fYc4s\no",
         "^#{\u0019,\f\u001ca\"Gln\u00027h:%0\\r$\u001b`WZt#\u0013?!&a'6-<\u0003G\u0006\u0015\u00110\u0004C.\u0015\u0003_\u001fi5\u0016\r4^#:5\"^]r\u0000\u001d\u001f7\f#yM2)#B\u0007\u001e\u0019\u0012>r\u001e=#_?P|\u0016\u001a\u0014 x'\u000b7\b*C.<g\u0016)i!-9\u000f^i\u0015;]W^ry\u001b9\u0012\n$8\u001a]",
         "\u0002w$3\u0007G\u0017z4m:\u0016\u0019~<jF\u0010\u001f\u0013'yQ\u001aY(}?\u0000Ne",
         "\u0003>|);\u0015\u0002?}7Z\u001dEwq\u0005!C4\u0006y\u000b\u0013\n\"$e'j=\b$D\u0015 3\u0016\u0005d!>\u001fX\u0016Z\u001c =\u000ee)z\u001b\u001d4<z\u0002a#1\u0006e!e)\r&x7\u0015\u0000Tk\\\u007f%1\u0015 b\u0005\u00117U\u0000`:\u0014\u0000\u00071}'\u0014:-\u0018T\u001986X'@u9\n8\u0001(Ed\u001d\u0000$~$!\u001d\u00130\u0018\u007f=@R#|#7A\u0018[& 3\u0007\u000f:c  \u0013i",
         "yu};O,xuc0]F%`#s\u007f'\u000e\u000bEjb*?2r3`\u001f\u000b-3az\u0002?\u0002Vo\bv\u001e2]tM?&!VCa)1\u001d3p\\~:pnUj9\u00075}lY8z/uL\u000f)\u001224f\u0000=\"\u0001h;{z\u0001)0e`\u000b:,Tjy\u001c\u000e\f\u007fj_}\n&VZ0(z\"uzQ:2 b\n",
         "f,n/{Ht42.\t\u0011t\"cue#'g:)\tI~$|of\u0011'<8\u0012",
         ";;\u007f^ h94u\u000fPwm\"|\t<E9f&Pl\u0012:9$U(vf3%\u001fP",
         "\u0015Xo\u001fG6\u0007\u001d2\u001c!+\u0005k;\u0019];~\u001b9\u001b^7\u0011C`\u0003\u001aJ",
         "\u0007\u000f\u0016\\vh\u0017\bTF\u0015\u007fEB2zDq;S\bfs{\t\r\u0007Ztg'?7_Y`5\u0000RWh %%7FY|\u0011\u0007\u0016E\\Q\u0006+\u0017\u0001tf\u0014<VG,e\u0002<_ep_\"?,\u0002NfV\u0013\u000fe\u007fw.5\u001fcEC3\u000b(QvH\u0012+\tciA\u0007\u0010\u0015\u0005*\\#\u000f+:.\u007f\n^\u001e@,p\u0000\u000fn]qxYS^H|h\u0007nS]oe\u0014\u0001\u000b\u0004w!i",
         "BAD%{\u0012[\u0005X'\u0015_]\"L7\u0015GZ\u000b^ jYD\u0013\u001dK",
         "\u0004=\u0015Q\u001eQ\u00062\u001f\u0000nNR$\u0016\u0006\u0002|\u0006iJ\\S+\u0006b\u0019\u0004\u000fJ\u0004d\u001a\u001b\u0001+\u0005?NZ\u0016OY5O\u0010n",
         "d=M!0Lj\"\u0010\u007f\u000bB8:}tuR$9\u0005~sL2F\u0014ct\\*>\u001eejJU",
         "bHai\u001c\u0016#[o}n\u0015u\rS`6\u0019\u0014oCQQ\u00147EYk,\u001d5X2n+6\u001f}sv,\u001e\u001cB`Q\u000bM<be)QO\u001dgO/4A\u0016\u0010FI46\u0004\u001cs}7I\u001a||\u007f\"L\u0003]AO\"\u00019y}PW\u001a\u0003~:[-\u000b\u0012G=o\u0007\u00009Bhb\t9\u001fCy\u0010U\u0015:\u0011sjW\u001a0@\u0003*\tHbYgv\u0003I(!>w\u0014\u000f$Nf.\fKY",
         "\u0004s\th\u000evE`\u0007||u\u001367Q-{m'\rM\u001aq_y\u0002q\u001dmqK2t0jctW|\u0001*sQ2m0vGs\u0013n5[P_\u0012*\u001dlBHSlEoTHZN\u0019UtK))'l\u0000g\nN\u0016}xA\u001aH,Ie\u007f-z\u001fBD_\fH\u0000KQd\u0010.CVu{.\u0011Gu\\*\u001bkEzV{k,\u001bj@g\u0004tBr\u0004\u001aVv\u0006oBu\u000e/\u001e+?'\u0007`\rp@`\u0013qM\u0010",
         "c\f0W\u007fn{\u00031]\u000e1,\u001e\u001e\tR\tKk*\u0006V\u000eEo\t^n\u0015j}\u001c}w2Lpj\u0002@o9w-vM%Ft5CnkDt\baL,FL)\u0007H;Aj\r~29P\t3`O\u0004Mi*]n,}T\u0003[b\bdl6\u007fd\bD}/\u0003C\nd~0Rp\u0006q`\u00188438\t+\\h99CS\u0002il;J7^cmq2",
         "3U\u007fU%\u00040]-U\u0015\u00061\u0001xIi\u0006A\u001dsM{\u00008\u000boHdkq\u001d}\u000fq\u0010;SlN\u0015",
         "$\u000f+\u0018G\u0015&\u0000!I7\nr\u0016(O[8!Sp\u0018\ro#\f9\u0016T\u001fc\u00126V7",
         "q'Kc8)+a\u001a7\u0004ry&fctn\u0010`Gt{o\u007f8\u001el?\u0012",
         "80]o\u0000yclNWU1-\nXkj\\]\u0017\f:^G~l`\rn'0\u0013v>a,P\u001b\n\u0006V-G3q(QM<1R2Ar^%TobM?\u0014@\u001aTOZ'z.M$O\u000f_\u0014h#C\u001f}9\bBY\u0014\u007fhj#De@\u0014}@o\u001ei&J]x*[,\u0001@x\f1iUt~3P,UgjU",
         "F[>qKg^\u0001\u007f{,>\fFr`V*\u001c$nark@Z|gb\u0006F\u0004SA\u001c#`4`H\u0017!J\r1G`dr!AO] }1prQ&C'>jN\u000b_\u0011JtjkY\u0003\u007f2\u0011<K1lI\u0011\u001a\u0010\u0001ov\u001cey\u0004\\:B9B3lg\u0016\u0011p\u0017W7^\u0011J\u001b3\u000b\u0017>CZ~q\u00151I\u000b\u000e1Kc\u001b\u0012jmAbQj3lV$]\u0005k5N` ",
         "{8yKYBy+y\bbI~1n\u001a\u0018'xj(G\f[b/x\u0018bCr>.L\u0007Aa>mw",
         "f:muo\tj68$\u0017\f|53Qv\u0014`\u000f;Wp\u0015q71\u001byRu),zk\u001aw>\\a,Wam5q~WyS",
         "!*II>.  \u001a\u0014\u0007?&6^Ff2:PKQx%>(AWf3AmEUx).5\u001cM<T",
         "\u0007GI\u000f\u0019/\u0017@\u000b\u0015z8E\nV%D\u001bSXi\b=g1Ir4\b8\u0002aJ7\u00167;\u001e|Y\u0010\u00134\u001dh5J\u0005&OR\f\b<)w}*<$.\u001b}*</VJ]VCg#{\u0001\u0005>\u0011\u000eOC64\u001c\r\u0017IP\b \u000bJk.>/#xM\t?2Tt}5K&2[oiA8\n\u0016A\u0013C7\u0000G1S\u001deR^U\u000f\u0017d\u0018&\f\u000e\u0000\"\u0014ITW\u0018fi",
         "p-\u00179/\t*{\u001ckJ\t7m_9'=p{_B24*\u0013~f6\u0003\"\u001d\u001cEp)g$JX&\"{*aY#\u0001u _m{\u0001_\u0011wL\u00046y\u001cEH3\u001eK\rFY%\\p/\u001b\u007f#R%qHF \u0014G\u0006\u001cw/7~\u0011\u001aT7+V\u001ag[\f\u0010f\u0004]K\f3Z\n|\u0006p\u000b#z_b,\u0001\"0'6;\u0002 %\\|u\u0013aA",
         "$0}\u0017wl;5cFMivzG8\u001cg\bk}$+m:5r\u0018,q\u0014\u0007B\u001d\u0001v\u00068'\u001506\u0016\u001dB\u0004\u0001j\"?c\u0007\u0004G5\u0013bC,p'\u0004#\u0005ts1\u0004*'(I\u0011\u0007Y@\u0016pe+z''a\u001d\rj!\u001dU\u00003]\u0013.^!\u0013|!1W4(`GrJ\u00107^xwkbmc\u001c+ac'\u001bA(`bf\u007f\u001atsZ'{\u0001#g#1g\u0004<\fj'uC)w id\u0002M",
         "Q0|-&G_/!s\u001dM\u0004&%k\u001d\u0016\u0011%wuf\\_46\u0011",
         "w\u0016I\u0005S}g\u0011\u000b\u001f0j5[m\u000ftHY0@\u0007\u0001t\u007f\u0015Q\u001cRue\u001dw\\aEp\u001aa\u001f_>\"\t_\u001bq5w\u001cx\u001fm4gGK^wIkKt\u0012v0s3\f8_BcOo\u0013\u000ec(>m1VsT%C-@fa7K\u0006]]V'z\u0012RU\"\u0015t\rTrx%\rc\nh!LI\u0007Vb \u00061XUl)\u0007KZZfxw",
         "/tKKS.=l\u0017J!w=zF\u0011MEm6\u001eK!/7|Y\u000bNwnd\u001dv",
         "ph?4Q\u0002kjo#/\u001f'<4\u0003R\u0007oIn2b\bb++|\u0014\u0015Ui,\u0012\u0010!DK\bw}'Uy3,RGaR\"\u001eqCNA2\u001er\u0017dTn\ffJgk\tu\u007fGJYn,k\u0001ZU\u001ew\u0015\u001eQs-|f7Kp/)c9ywiqe>V|!*k3LV L\u0014\u001fh  6\u0016\u0010bqPvHB0h4*BCz\u0010,r_Bi|0!\u0011\u0003\u000b",
         "30\nJu}!uWI\u0013h4\"\u007f]h}X'EKb~ -CUt\u0001h?U\u000fwz\"qDN\u0013",
         "\u001f<&$s9\u001e6uyJ9\u0012#*<'\u0002\u0011F*}ps\u0011:08 ,\u007f{*85>\u0010#s qC",
         "Oa\r\n\u001b7\u0012!\u0014^#7\\r)qr9\"c\u0013mE3\u0010=\u001cQB/>\u000f,To(,0I\\^h<\u0015,Mo4\b7\rNj\u0019\u001f\u001b\f\nB.\r\fML\u001a-\u001b\fDnF\u0017;\u000f7\tx.O#\u0014nI?7\u0005\u0004hs\u000b*;3Z@\u0000\u000b\u001b\u0012h_\t\u001e \u000e\u000e\u001c\u0014:?01\u001d7\u0019!\u0013PX7\n5u\u000e],\u001f2\u0010CCl\u000e^E@Mi\u0014%\u000f\u000e\\(p",
         "P\u007f7b\u000bR@xuxhE\u00122+y\u0001cCL\u0015V\u0011\u001b\u000fX\u0013h-l]/\f{\u000fKaR\"44M\u0001Q\by$eu'\u001f52nL}2a!Mo}1HXlFG$]\u0016F\\$\u0013JQESx\u001e\\\"Od~\u000e:\u0003\u0011lS5xUJY_?;0kN rd\u0018^\u007f \u0016\u0004SE].?~QJW\u007fO>\u000f\u0018\u0005f+b\u0005\u0019O\u001erc\u0012_Cq*:\n\u001b>",
         "\u001fI2\u0017\u001dk_T2Cr6\u000bO1\u0015\u001e\u0004V\bkJrh\u0003Pa\u0002\bj\fZ0r\n+\u0001\f-\u0012\u000b#VRQ",
         "PQ\u0017|9!PHN2]+\u001e\u001eE!\u000f#ixu+\f\u0003l^e(\u0002\u0017ltl\u0013!2\t\u000bN~e\u001e\\_J~\u0007\u0005|\u000e}\u0013\u0004(L\u0003N8\u0007$Hns8?\tcxP\u001d\u00011ONP~>~pYcz\u0011\u0004|X\u0013\f8\b\u000fbJ\u001c\u0006upYe\u001aa\u001fNbe\u001a`\bQuUBg)\n\tW&;#\u000bC/\"'%T\u000bU#-v\t2",
         "\u0016\u0012\\V|\u0004KB\u0018\bC\f\u000b\u0005S<\u0005\u0016BN3'xSWg_7\u001b/Uc&)&2GS\u0000R\u0001Ua\u0014!\t>\"vc)\u001e\u007f\u001b\u0017m(\u0010\u001c'{r.\u000e)&LIZ\u0010\bWGy[\u0011~%Y\u0014\\,8\u0013fD25,0eWS*.3v\u0014\u0007'~.\u001eP!\u0015|\f|[\rny\u000e\u001f\u0012\u001b\n%\u0004\u001eXcS$\u0013XT\f\u000b}\u000b\u001c)",
         "#4h65\u001f%vu1V\u000544j::7`q3cg`+4cao\u001088smV",
         "9<|SL\f;/|\u0010w\u0002:5s\u0002\u001c\u0015]5w\u001d\b\u0002\"+i\u0005Ki4/h\u001e\b\u0011>)v\bw",
         "TLQ5\u0005uZS\fk>l\u0018Ka`@k\u0014H\u0019jFu\u00027\bwAe\u001aO\u0002q_se^\u001fvOk\u001dT\u0019hY\u0014",
         "\u00031ALh0\u001f4\u0016BT1\u000b!\u0010_/&fe\u001a\u001do3\u00029\u0010\u001c%K\\8E\u001e,/\u00002DTT",
         "G\u0007R\u001a3\u001eUB\u000f\u0019U\u001aA\u0014\u0000*4\u0018W\u0005c\r+\u001d]\u0006\u001b\u0007-\u0003Ky",
         "\u0004sPZ\n\u0006\u0003r\u0003On\u001f\u0000|BY)\u000fiv\u0005Z\u0014\u0011\bdMX\u0003a\u0004sPZ\n\u0006\u0003r\u0003On",
         "\u0004S\u0015_((\u0002\u0011\bXK2\u0013S\u0017S'\u0000G\u0016N\u000bwW\u0004\u0014HNu>\u0014FHVK",
         "\u0004Q1, 7\u0018Tf\"\u001c6\fA`?g!+Nq(gL[X5~d(\u0007R44\u001cv\u0006\u00076=x*\f\u0006|E",
         "4\u0001*R\u0002`o]9jW(!'\u0000Qq@}:|$UHk(\u0007!\n\u007fb\u000f TYdk:(/\nCm\r4\u000eH\u007fG>,VR~s#\u0002S\u007f\\C4:\u0003\\aIZ?\flTOU\u007fPRm2_\u001bQ\u000b?i\u0001<#\nDr9\u0016Z~D]\u0014w#sA49\n\u0014vB}:FS^afT{\rM4gd",
         "+gg\u000bbE*ff\u0015\u0003Mm.Z\u0007HJ\u0004_I8cu\"_j\u0019xo\u007f^3#`M Xs\u0004DZx\\Z+3f\u0001|^\u0003`B\u0000RX\u0005<A\fFo,L\u0015\f88\u000bea%se\u001cff\u000eE;Whv%er^?x(yG_Ri\r]Q \\X\u001e?Z#9o\u001cc3glV88}^i\u00113\u007f\u0003]d\u0010zzg\u0001n\u00110\u0002c\u001dhNxxb\u0017;\u0013A",
         "\u0014\u0019B7\u0011c\u0016\u0016Hfa|B\u0000A`\rN\u0013M\u001f<^\u0019UG\u001e}_pE\u0015\u001eeac\u0014C[9\bsFCC\u0007\u001b\"\u0010\u0006\u001fn\u000bp\u0010\u001e!<\u0004z\u001f\f[>\u000bpN|",
         "1\t?$}Y;\t\u007f)\u0019@mB?\u0005^w\u00051\u00126bj\u007fQx*s\u001a:3\u0003*%|!T;;Yl\u0018P()SF>\u000f8\u0014XL/7\u001d\u0013Bz9U\u0005\rzl\u0018\n\u0003x[t\f\u0005\u0005&Zz\u0019\u000e\r\u000e]U~\u000e\u001c\"El=\u0002\fxI\u001f\u00137;7Zn+\u0005\fxd\u0018\u0013?\u001cI#ByU:-\u007fHx\u001fBs~\u001dz\u0016&/t\u001c0n\u007f.cZ<\u0001'w{\u001eA",
         "cz3\u001e\u001cHs}q\u0004\u007f_!7+\u001c8Kkw'(-y0F\u0019\u001fD\u0007O\":\u0003\u001aE4a{\b!u=~&&B\u007fs!\u0015\"=p_W\u000b?G~\\E\u0000D\u0011\u0000s\"{\u0011&T`$p\u0012-\\d#\u0006C0}jc44FhTc\u0016\u0001\u0014w@&\u0005\u0015\u000eXm\u007f7\t?AH\\ux\u0011\u0000ca;\u0019\u0003HavKB\u0018\u00026c/\u001e\u0012\u0003|\u001b{\t\u0011\u0001i`1G\u0000@\r",
         "Gj\u0011\u0002b\u0005F`B_[\u001e[}\u0000\r'\u0018]\u0010\u001b\u001e0\u0012\u001b+AXaF'",
         ":\u001dH\u0017-MaA[/x\u0005/\u001bkCSHL\u0019yDtbI\"oR&R](oN[BI#`izbf<\u007f\u0012Ahr4a]%\u0010{\u0011D\u0012Dj{\u001e^lqYf6IO!KM2[N`\u0013e\u0017zdWe}\td\u0014&tzHXE!iH\u0014[\u0016bwl\u0002\u001d\u0010\u007f\u0011?4$\u0012zS|\u0005KJ#K8x",
         "tI;J`\tsHh_\u0004\n~D;zm\ndOTJ>\u0000cR5Xv\u0002t\"",
         "\bP \u0018vO\u001a\u0015}\u001b\u0010H\u0002\\|f*T[\u0015i\u0002v^Z_\u0011",
         "\u0001\u0002=g\u0003S\u0007@ ``I\u0016\u0002?k\f{BGf3],\u0001E`v^E\u0011\u0017`n`",
         "e!\t]\u0010/5q\r\t~8gd-\u000b\u001a*g\u0018\u001a\u001c\u0001&u`\u0010\u001a\u001f0\n",
         ".I3X\bX,F9\txGxP0\u000f\u0014u,\u0014hXD\".I3X\bX,F9\tx",
         "9#|~^\u0012+; \u007f,K+-q$@yyj+~,\u0013!+n>CKx3*C",
         "=Y*\u0000\u0000Y/Av\u0001r\u0000/W'Z\u001e2y\u0012{\u0001rX%Q8@\u001d\u0000|I|=",
         "\u0016Ku8q>\u0018T(fJ2AL?u\u00112[0%~!9\u001eJ$trd'",
         ",e\u0003#E\u001a-oP~|\u001b0e\u0005,\u0019`(r\u0003yG\u0005*a\u0003:|",
         "O';@\fO_ yZoX\rj\u001ff>Vs{%z\t\\A%*F\u000e@o\u0017\u001aC#G}(\u007fK\u0012\u0007m\r\u001aZ#[Y/;Y&vN\u0003:\u001d\u000eA\\\u0014{[VBJ\u0014ry\nxj\u0017\u0001\u001e4A\u001e;\"y\u0005Pf\u001d2\u007f?d{#\u0005M\foZ\u0003$\u007f\u0013fO88\u0019P{k'\u0006&\u0004C\u00108%Z\u0016\u0006M;CHUS[6\"Z\u001dQLFsW\u0001\u0006E=9\u0019\u0010G!",
         "\"z\u0011n\u001f5$8\fi|/5z\u0013b\u0010\u001da?J:BJ\"=L\u007fB#2oLg|",
         "\u007fzMy>\u001d~{Lg_\u001593l^?2z}cze\u0010D/p/<\"qXKnc\u0016/#BR\u00137O@eH#<%R\u0015)<I%xfU83i't~ \u001fj'sq\u0018\nQT\u0014o\u0015\u0011+zE)!4MaOw%+Y\"DL35${{L\u001f,ODmN\u00184Stm\u00150\u000el%W,5Igb)u%\u001bs&St/H.\u001f"
      };
      g = var4;
      String[] var5 = new String[131];
      var5[3] = "java/lang/Integer";
      var5[8] = "java/lang/Boolean";
      var5[12] = "java/lang/Void";
      var5[21] = "java/lang/Long";
      var5[39] = "java/lang/Double";
      var5[42] = "java/lang/Float";
      h = var5;
   }

   record MioType0978(long a, int b, BlockPos c) {
   }
}
