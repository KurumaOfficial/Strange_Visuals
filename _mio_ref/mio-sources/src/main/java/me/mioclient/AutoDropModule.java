package me.mioclient;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.AnvilBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ConcretePowderBlock;
import net.minecraft.block.DragonEggBlock;
import net.minecraft.block.SandBlock;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.World;

public class AutoDropModule extends MioType0259 {
   private static SpeedMineModule m$$Manf1uv0dNmiCb4P5Enb6NDsyNeoEa8qmR1J9u6WuClkhOqujJ9NlQdSf0NXv5Ykp0yifCkkiPNwHajUlIFfqCrBbOyyCOrHS;
   private static final Mutable m$$AKdZqRFfUhkoXw0Vtfm7DsgfCPSkI1CYj78Uh1U47tSxigjOB7KlZnOqoyRJGSEuTCxDdpRWcYY4L0b14O7VLo40iCWnAeoS9 = new Mutable();
   protected MioType0042 m$$PQGBXRAO2zSVZCkkEDjcayAv3piItkkuTYxSVNXFSS9oxVLIJHQcCVjUr8BnHPuOa8ldG0PLPUhpfZmrp2W2JUbi4MLGZZFTm;
   protected MioType0042 m$$QF0z2PpUi5Am49Fyt6Uevd5Ji9brsSerVNZNx8p3ekqP5pUp0UOsNl62aM78NEUhxbiXWXnP9Kdoa7Tira1fEhskvsWJhooMv;
   protected MioType0042 m$$yxPiTx5Zo3ZmkiVkZrZUXEHlfAsbWXGM5XhrWnnWiQY5UZBY5I46nIwEm1HLNefLBafAAUitDtlwHkUDtLJXe3WQCxvTGswr0;
   protected MioType0042 m$$DrjExNVpJMtMTNc6aQay0Q0yVkffdMyCn4z4oOUsmpifRGcufKSb3XzEA4S0ChVl60Dne0JeqsnoSJhQqgSe9G7hRlJLWqPE0;
   protected MioType0042 m$$bs4M0mrVv8o8lIcn2EpleSwzKXrkLjmRjnfDsVOiVwGpuC94nkBGd2YqLNPWwh9c2EUc4qWbGmjGwdhNErrSYSFnn0A0cJf1O;
   protected MioType0042 m$$RfGJFg6dIWFkkGqa0dFuOG9702mcJljiXltjwNMnGqB1Zb4TwhAH3WasWojw0zczZWtkc7PN8lxZ14Zuzo1zo4IQn6puDlqW7;
   protected MioType0042 m$$UW8FLLJghMz8jTv1zgfKx7dtbD7G9YjZUonGVW87cwzOXEkqKxDwRN6gLKGB1XPgjPU7x6wKNeDELMbrrjul0Xw2yRsFGVOJr;
   protected MioType0042 m$$r6VCjiVpvU4MT1ocYxgPSzw70eO6Xw1p9JPFeFwDaBbISH3RAomtYHJqICZi5oQqn7bODFGqMjJQe2bHWLM9HBBPdJzTrrbfq;
   private final Object m$$9WbJHEUlGt0EfjILjhQ3209CnvGjrE12WvNzWB4WKVOM1P8mwYLT80Iz866uBVwyYdU9fLo8FgwhmZjEznGgcdqNmsI2xCujt;
   private boolean m$$3jmNnsGD5AJogYnKGxhzoB6vRKueuFCkkvdY9wzr9O0FIqpQ5qOEj6mm6JRviBO4RrrUR0gWrK4U6t0zzlqpFKcYMOdZ7tx5X;
   private static int protectionSeed = 1902314686;
   private static final String[] g;
   private static final String[] h;
   private static final long[] i;
   private static final Integer[] j;
   private static final long[] o;
   private static final Long[] p;
   private static final Object[] q;
   private static final String[] r;

   public AutoDropModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.COMBAT, recoveredText$2());
      AutoDropModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      int var3 = -965585665;
      AutoDropModule var2 = this;
      this.m$$9WbJHEUlGt0EfjILjhQ3209CnvGjrE12WvNzWB4WKVOM1P8mwYLT80Iz866uBVwyYdU9fLo8FgwhmZjEznGgcdqNmsI2xCujt = var2.m$$lPodpRjVe5fGo7LJ8Z4sYcKvdzhSwupYoF9mx2TE7i0yuappGXoH52rmDwooTecxCw26fuVp46x6sfJIc243qsjztCPedynDV(
         var3
      );
      int var6 = -450665252;
      MioType0042 var5 = this.m$$3vCpSJ0Z0jaAvC5h8u548Sr2CDZKKEtoSTqwuGmjZqmdFwHBrfrvpOi7arVnpyn9Pizuux1YowLFgx3tQBBw6CcTLQylhkSgi;
      AutoDropModule var4 = this;
      var4.unregister(var5, var6);
   }

   @Override
   public List m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba() {
      Predicate<ItemStack> var10000 = this::m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV;
      int var6 = 140598435;
      Predicate<ItemStack> lambdaLocal5 = var10000;
      int var1 = MioType1253.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(lambdaLocal5, var6);
      ArrayList var2 = new ArrayList();
      this.m$$3jmNnsGD5AJogYnKGxhzoB6vRKueuFCkkvdY9wzr9O0FIqpQ5qOEj6mm6JRviBO4RrrUR0gWrK4U6t0zzlqpFKcYMOdZ7tx5X = false;
      int var8 = -1952620535;
      AutoDropModule var7 = this;
      MioType0214 var3 = var7.m$$aFV1mPBVANyUlptvFjd5Jwn0ob7o7uiDJLucmzbYHGiGmirXP2YgPbMBSsN1UVtmlpmMohtceIrDf1vbkxjmvte982A0CKe3v(var8);
      if (var3 == null) {
         return var2;
      }

      int var10 = -1114675243;
      MioType0214 var9 = var3;
      if (var9.m$$J9Anh0XNkdx60fqhbtxzLASsGHAxuPpAbneMGtAtOd2cDpsUV4JDnZsfAWCWeVPRipSwmN6WrSGgsa2T8Xh7T3ddLk473FyYa(var10) == MioEnum0813.CAGE && var1 != -1) {
         for (int var4 = 0; var4 < 3; var4++) {
            int var12 = 840917805;
            MioType0214 var11 = var3;
            PlayerEntity var10001 = var11.m$$mc7Uh6kVbafhUNN9XcuN2xgHdtbtQoot5IXzgQscNhla84rtq5fqGEWGWcTKVmEBF5QdhQAg0ebKpjJ4XV2il7qd7fBofIg9v(var12);
            int var14 = 524634962;
            PlayerEntity var13 = var10001;
            BlockPos var33 = MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
               (LivingEntity)var13, var14
            );
            int var16 = 1321684413;
            MioType0214 var15 = var3;
            Direction var18 = var15.m$$3Qk2NqccWCwh5Uu92ID0bLSknybZ8JN9ubDh5dnLTqFLZgXN06Q7L2e4S3YocLjAXsZ2MNGKxtKdjkAlMcH0BsRsUm1FA7DaB(var16);
            BlockPos var17 = var33;
            BlockPos var34 = var17.offset(var18);
            int var20 = var4;
            BlockPos var19 = var34;
            BlockPos var22 = var19.up(var20);
            ArrayList var21 = var2;
            var21.add(var22);
         }
      } else {
         int var24 = 840917805;
         MioType0214 var23 = var3;
         PlayerEntity var26 = var23.m$$mc7Uh6kVbafhUNN9XcuN2xgHdtbtQoot5IXzgQscNhla84rtq5fqGEWGWcTKVmEBF5QdhQAg0ebKpjJ4XV2il7qd7fBofIg9v(var24);
         AutoDropModule var25 = this;
         BlockPos var28 = var25.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA((LivingEntity)var26);
         ArrayList var27 = var2;
         var27.add(var28);
         this.m$$3jmNnsGD5AJogYnKGxhzoB6vRKueuFCkkvdY9wzr9O0FIqpQ5qOEj6mm6JRviBO4RrrUR0gWrK4U6t0zzlqpFKcYMOdZ7tx5X = true;
      }

      int var30 = -1851848036;
      AutoDropModule var29 = this;
      if (var29.m$$iWiLVfSMAQR8e1amHufgQlDjujUb5luDsluekc3a9wcBGYn5GVPCghYDP9fekiozyx0BqBiwvgtjKPuxPH66n97vqEBeF5Cnj(var30)) {
         ArrayList var31 = var2;
         if (var31.isEmpty()) {
            AutoDropModule var32 = this;
            var32.disable();
         }
      }

      return var2;
   }

   @Override
   protected MioType1253.MioType1254 m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN() {
      if (this.m$$3jmNnsGD5AJogYnKGxhzoB6vRKueuFCkkvdY9wzr9O0FIqpQ5qOEj6mm6JRviBO4RrrUR0gWrK4U6t0zzlqpFKcYMOdZ7tx5X) {
         Predicate<ItemStack> var10000 = this::m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV;
         boolean var2 = false;
         Predicate<ItemStack> lambdaLocal1 = var10000;
         return MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(lambdaLocal1, var2);
      } else {
         return super.m$$QrVwFi97paDED2BXJsOdKyxhs6rxar8H4XwjzCgtVLjpDp5UR7cVyvlzAo9EQEv4GsDZkpts9shTTqtmrvFkmrFXto87uBngN();
      }
   }

   private MioType0214 m$$aFV1mPBVANyUlptvFjd5Jwn0ob7o7uiDJLucmzbYHGiGmirXP2YgPbMBSsN1UVtmlpmMohtceIrDf1vbkxjmvte982A0CKe3v(int var1) {
      long var13 = 9218868437227405311L;
      double var2 = Double.MAX_VALUE;
      MioType0214 var4 = null;
      ClientWorld var15 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      List var16 = var15.getPlayers();
      Iterator var5 = var16.iterator();

      while (true) {
         Iterator var17 = var5;
         if (!var17.hasNext()) {
            return var4;
         }

         Iterator var18 = var5;
         AbstractClientPlayerEntity var6 = (AbstractClientPlayerEntity)var18.next();
         AbstractClientPlayerEntity var19 = var6;
         if (((LivingEntity)var19).isAlive()
            && m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player != var6) {
            AbstractClientPlayerEntity var21 = var6;
            MioType0973 var20 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
            if (!var20.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA((PlayerEntity)var21)) {
               MioType0042 var22 = this.m$$QF0z2PpUi5Am49Fyt6Uevd5Ji9brsSerVNZNx8p3ekqP5pUp0UOsNl62aM78NEUhxbiXWXnP9Kdoa7Tira1fEhskvsWJhooMv;
               Boolean var23 = (Boolean)var22.getValue();
               if (var23) {
                  int var25 = (
                        (((1080281488 ^ protectionSeed + var1) >>> 7 | (1080281488 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                           | (((1080281488 ^ protectionSeed + var1) >>> 7 | (1080281488 ^ protectionSeed + var1) << 25) ^ var1) << 29
                     )
                     ^ protectionSeed;
                  AbstractClientPlayerEntity var24 = var6;
                  if (!MioType0342.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(
                     (LivingEntity)var24, var25
                  )) {
                     continue;
                  }
               }

               int var28 = (-1211321736 + (~var1 & protectionSeed) ^ var1 >>> 3) - -980675848;
               AbstractClientPlayerEntity var27 = var6;
               AutoDropModule var26 = this;
               if (!var26.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8((PlayerEntity)var27, var28)) {
                  AbstractClientPlayerEntity var30 = var6;
                  AutoDropModule var29 = this;
                  BlockPos var7 = var29.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(
                     (LivingEntity)var30
                  );
                  ClientPlayerEntity var31 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  Vec3d var10000 = ((Entity)var31).getEyePos();
                  AbstractClientPlayerEntity var32 = var6;
                  Vec3d var34 = ((Entity)var32).getEntityPos();
                  Vec3d var33 = var10000;
                  double var8 = var33.distanceTo(var34);
                  MioType0042 var35 = this.m$$PQGBXRAO2zSVZCkkEDjcayAv3piItkkuTYxSVNXFSS9oxVLIJHQcCVjUr8BnHPuOa8ldG0PLPUhpfZmrp2W2JUbi4MLGZZFTm;
                  Float var36 = (Float)var35.getValue();
                  if (!(var8 > var36.floatValue())) {
                     ClientWorld var58 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                     BlockPos var37 = var7;
                     BlockPos var39 = var37.down();
                     ClientWorld var38 = var58;
                     BlockState var40 = ((World)var38).getBlockState(var39);
                     if (((AbstractBlockState)var40).isReplaceable()) {
                        int var41 = -530918728;
                        int var10002 = (Integer.reverseBytes(var41) ^ var1 - 37) + 43 << 16;
                        int var42 = -530918728;
                        int var43 = (var10002 | (Integer.reverseBytes(var42) ^ var1 - 37) + 43 >>> 16) ^ 1902314727;
                        int var46 = Integer.reverse(var43) - 37;
                        boolean var45 = false;
                        BlockPos var44 = var7;
                        if (MioType1431.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                           var44, var45, var46
                        )) {
                           int var49 = (int)(-218686080L ^ var1 >>> 8);
                           BlockPos var48 = var7;
                           AutoDropModule var47 = this;
                           if (!var47.m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(var48, var49)) {
                              MioType0214 var11;
                              label52: {
                                 int var50 = ((-294173797 + var1 >>> 15 | -294173797 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
                                 boolean var52 = MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(
                                    var50
                                 );
                                 BlockPos var51 = var7;
                                 Direction var10 = MioType1431.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
                                    var51, var52
                                 );
                                 if (var10 == null) {
                                    MioType0042 var53 = this.m$$ywteiHVECEZ0CwP37eHoQb0tpO8uz4gWEm9lKqYlWS66wxkNd5Zm5DZRwC0IJDhuUdh6wtlX4aLzyeQflCblVGUJJrzErozWf;
                                    Boolean var54 = (Boolean)var53.getValue();
                                    if (!var54) {
                                       int var57 = (1015994819 ^ var1 >>> 4) - 980675844 ^ protectionSeed & var1;
                                       BlockPos var56 = var7;
                                       AutoDropModule var55 = this;
                                       Direction var12 = var55.m$$r9FoprATTdFhoi1IbvsnMQPGcfyLECzBFdc7GfVRel3qdhXfvrWSTjointCkUbuTstyJWKhHk3DbPdt7NyubFzf5vi2MlU0pt(
                                          var56, var57
                                       );
                                       if (var12 == null) {
                                          continue;
                                       }

                                       var11 = new MioType0214(var6, MioEnum0813.CAGE, var12);
                                       break label52;
                                    }
                                 }

                                 var11 = new MioType0214(var6, MioEnum0813.HEAD, null);
                              }

                              if (var8 < var2) {
                                 var4 = var11;
                                 var2 = var8;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(PlayerEntity var1, int var2) {
      PlayerEntity var5 = var1;
      Set var6 = MioType0342.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL((LivingEntity)var5);
      Iterator var3 = var6.iterator();

      BlockPos var9;
      int var10;
      do {
         Iterator var7 = var3;
         if (!var7.hasNext()) {
            return false;
         }

         Iterator var8 = var3;
         BlockPos var4 = (BlockPos)var8.next();
         var10 = (786213928 + (~var2 & protectionSeed) ^ var2 >>> 3) - -980675848;
         var9 = var4;
      } while (MioType1312.m$$qiVrG1ODQa89y9Ve7q8zfW5AzB43decCD9lWi7Gj1RRzbNHIiwZXTdlhk61o7B2aYPIi7MkA7LDFVY7WW76bAnzjuQlrMZUad(var9, var10) != Blocks.COBWEB);

      return true;
   }

   private Direction m$$r9FoprATTdFhoi1IbvsnMQPGcfyLECzBFdc7GfVRel3qdhXfvrWSTjointCkUbuTstyJWKhHk3DbPdt7NyubFzf5vi2MlU0pt(BlockPos var1, int var2) {
      short var10000 = 25999;
      BlockPos var12 = var1;
      List var3 = MioType1431.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var12);
      int var4 = (16778550 + (var2 & 3) ^ 0) - (var2 & 65536) ^ 16777216;
      Direction var5 = null;

      for (Direction var9 : Direction.values()) {
         Direction var13 = var9;
         Direction var15 = var13.getOpposite();
         List var14 = var3;
         if (!var14.contains(var15)) {
            int var16 = ((-394666318 + var2 >>> 5 | -394666318 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
            if (MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(var16)) {
               continue;
            }
         }

         int var10 = 0;

         for (int var11 = 0; var11 < ((-1699537728 + var2 >>> 15 | -1699537728 + var2 << 17) ^ var2 >>> 4) - protectionSeed; var11++) {
            Mutable var29 = m$$AKdZqRFfUhkoXw0Vtfm7DsgfCPSkI1CYj78Uh1U47tSxigjOB7KlZnOqoyRJGSEuTCxDdpRWcYY4L0b14O7VLo40iCWnAeoS9;
            BlockPos var17 = var1;
            int var10001 = ((Vec3i)var17).getX();
            Direction var18 = var9;
            var10001 += var18.getOffsetX();
            BlockPos var19 = var1;
            int var10002 = ((Vec3i)var19).getY() - var11;
            BlockPos var20 = var1;
            int var10003 = ((Vec3i)var20).getZ();
            Direction var21 = var9;
            int var25 = var10003 + var21.getOffsetZ();
            int var24 = var10002;
            int var23 = var10001;
            Mutable var22 = var29;
            var22.set(var23, var24, var25);
            Mutable var27 = m$$AKdZqRFfUhkoXw0Vtfm7DsgfCPSkI1CYj78Uh1U47tSxigjOB7KlZnOqoyRJGSEuTCxDdpRWcYY4L0b14O7VLo40iCWnAeoS9;
            ClientWorld var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            BlockState var28 = ((World)var26).getBlockState((BlockPos)var27);
            if (!((AbstractBlockState)var28).isReplaceable()) {
               var10 = var11;
               break;
            }

            var10 = -1;
         }

         if (var10 != -1 && var10 < var4) {
            var4 = var10;
            var5 = var9;
         }
      }

      return var5;
   }

   private boolean m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(BlockPos var1, int var2) {
      SpeedMineModule var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      int var5 = ((1608485744 - (((protectionSeed ^ var2) & 0xFF) << 2) ^ var2) - (((protectionSeed ^ var2) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var2) & 0xFF);
      SpeedMineModule var4 = var10000;
      float var13 = var4.m$$VYaI0CQbtllTBalatniyf17kYALDbb7G681DSsxj0F85P6TvdZvIJFEhNemLZYW5hqO7XMxQeQxsk6fhds1CDbrhQmle0p2qN(var5);
      MioType0042 var6 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$YJcUwwZy2Q7zrjW7kQ8j3G8F2FMLXwFF7lSUTOdh1Dthi04MbqSU5gQzwCDHpPKouR5jwgv7MQNmhhy05hs6SoV7jP05qXaDq;
      Float var7 = (Float)var6.getValue();
      float var3 = var13 / var7;
      SpeedMineModule var8 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      if (var8.isToggled()) {
         int var9 = (
               (((-779285284 ^ protectionSeed + var2) >>> 7 | (-779285284 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                  | (((-779285284 ^ protectionSeed + var2) >>> 7 | (-779285284 ^ protectionSeed + var2) << 25) ^ var2) << 29
            )
            ^ protectionSeed;
         if (var3 >= Float.intBitsToFloat(var9)) {
            MioType0042 var10 = ((SpeedMineModule)NativeBridge.module(SpeedMineModule.class)).m$$hVrmgElQK0sbEd9Dp79SNqMzaaqEhZ1gu7IDxT3jqHV3OrORTJNUwErnv9YdnhC8CtoGrAzO9TQNuZ6baBj88zSkI96UwCefE;
            if (var10.getValue() == MioEnum1507.INSTANT) {
               SpeedMineModule var10001 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
               int var12 = (-738302184 + (var2 & 3) ^ 0) - (var2 & 65536) ^ 16777216;
               SpeedMineModule var11 = var10001;
               if (var1.equals(var11.m$$1R9WejmiNHGK0HLtf02SlH4LO5B6waqy9FKT3XP6dzQ6RF2qZKNIFyBiC8vFtNhDOyrhRexP2Qi7lRGIgvzTxmM7qmBwQRfHJ(var12))) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private boolean m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(ItemStack var1) {
      ItemStack var4 = var1;
      if (!(var4.getItem() instanceof BlockItem var2)) {
         return false;
      } else {
         BlockItem var5 = var2;
         Block var16 = var5.getBlock();
         MioType0042 var6 = this.m$$DrjExNVpJMtMTNc6aQay0Q0yVkffdMyCn4z4oOUsmpifRGcufKSb3XzEA4S0ChVl60Dne0JeqsnoSJhQqgSe9G7hRlJLWqPE0;
         Boolean var7 = (Boolean)var6.getValue();
         if (var7 && var16 instanceof AnvilBlock) {
            return true;
         }

         MioType0042 var8 = this.m$$bs4M0mrVv8o8lIcn2EpleSwzKXrkLjmRjnfDsVOiVwGpuC94nkBGd2YqLNPWwh9c2EUc4qWbGmjGwdhNErrSYSFnn0A0cJf1O;
         Boolean var9 = (Boolean)var8.getValue();
         if (var9 && var16 instanceof SandBlock) {
            return true;
         }

         MioType0042 var10 = this.m$$RfGJFg6dIWFkkGqa0dFuOG9702mcJljiXltjwNMnGqB1Zb4TwhAH3WasWojw0zczZWtkc7PN8lxZ14Zuzo1zo4IQn6puDlqW7;
         Boolean var11 = (Boolean)var10.getValue();
         if (var11 && var16 == Blocks.GRAVEL) {
            return true;
         }

         MioType0042 var12 = this.m$$UW8FLLJghMz8jTv1zgfKx7dtbD7G9YjZUonGVW87cwzOXEkqKxDwRN6gLKGB1XPgjPU7x6wKNeDELMbrrjul0Xw2yRsFGVOJr;
         Boolean var13 = (Boolean)var12.getValue();
         if (var13 && var16 instanceof ConcretePowderBlock) {
            return true;
         }

         MioType0042 var14 = this.m$$r6VCjiVpvU4MT1ocYxgPSzw70eO6Xw1p9JPFeFwDaBbISH3RAomtYHJqICZi5oQqn7bODFGqMjJQe2bHWLM9HBBPdJzTrrbfq;
         Boolean var15 = (Boolean)var14.getValue();
         return var15 && var16 instanceof DragonEggBlock;
      }
   }

   private BlockPos m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(LivingEntity var1) {
      int var3 = 524634962;
      LivingEntity var2 = var1;
      BlockPos var10000 = MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var2, var3);
      LivingEntity var4 = var1;
      double var5 = ((Entity)var4).getHeight();
      int var8 = (int)Math.ceil(var5);
      BlockPos var7 = var10000;
      return var7.up(var8);
   }

   private Object m$$lPodpRjVe5fGo7LJ8Z4sYcKvdzhSwupYoF9mx2TE7i0yuappGXoH52rmDwooTecxCw26fuVp46x6sfJIc243qsjztCPedynDV(int var1) {
      String var10003 = recoveredText$3();
      boolean var2 = false;
      MioType1316 var10001 = new MioType1316(var10003, var2);
      MioType0042[] var4 = new MioType0042[]{this.m$$NbM8TVvBTpqA9oVQdQImBju5KGyZcNjlIGaiJF5O5WJwYXiEMTXvkqdAIvgWDs5tXDcPDwJwpzgt4JSVBFbJVHYJ6NblGzReg};
      MioType1316 var3 = var10001;
      MioType0042 recoveredSettingResult$0 = var3.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4);
      MioType0042 var7 = this.m$$NbM8TVvBTpqA9oVQdQImBju5KGyZcNjlIGaiJF5O5WJwYXiEMTXvkqdAIvgWDs5tXDcPDwJwpzgt4JSVBFbJVHYJ6NblGzReg;
      MioType0042 var6 = recoveredSettingResult$0;
      AutoDropModule var5 = this;
      return var5.add(var6, var7);
   }

   private boolean m$$iWiLVfSMAQR8e1amHufgQlDjujUb5luDsluekc3a9wcBGYn5GVPCghYDP9fekiozyx0BqBiwvgtjKPuxPH66n97vqEBeF5Cnj(int var1) {
      MioType0042 var2 = (MioType0042)this.m$$9WbJHEUlGt0EfjILjhQ3209CnvGjrE12WvNzWB4WKVOM1P8mwYLT80Iz866uBVwyYdU9fLo8FgwhmZjEznGgcdqNmsI2xCujt;
      Boolean var3 = (Boolean)var2.getValue();
      return var3;
   }

   private static CrashException b(CrashException var0) {
      return var0;
   }

   private static void g() {
      q[0] = "(jWe4L&c\u0010m3Wkb],\b\u0017p@\u000fZ\u001cq\u0003y=j'\u0015'U0O*z1K)i6gvn\u0014r\u000fMrgMI<\u0016&}\u001dJ7w\u0012_Oc-E(9\u0015k?Oq=\u00019\u0005z\t>\rA\u0019NwH2]j{\u0017IHl%K<E>EhW*n=9\u0012z0C\u0017O\r";
      q[1] = int.class;
      r[1] = "java/lang/Integer";
      q[2] = float.class;
      r[2] = "java/lang/Float";
      q[3] = "yY\u001a)\u001b)rV\u000bfs)|Y\u0018";
      q[4] = "t\u000by\t_az\u0002>\u0001Xz7\u0003s@w^*_\u0015\"^lKV\u0019!\u0006mw9.\fX=lW#(amU\u000256Rb,\u0006\u001cRL@w\u00023\u001c\u0002ZZ\u00015\u0016\u00038R\u0001/\u0000XeQ#\u00196X{![&\u0003|;z%`4\u0003>h=`.u~!/8%d}A\u001a:'S:.\u0002o2n";
      q[5] = boolean.class;
      r[5] = "java/lang/Boolean";
      q[6] = "l\u0002p>\thl\u0002gb\u0005gvIg|\u0005rq86#W9";
      q[7] = "b\u0019_j\u0015\rl\u0010\u0018b\u0012\u0016!\u0011U#L5A&\u0005]O\u0003J\u0016HpO[=N\u0019l0\u0018e\f%I*\r<99@4\u0012}\u001b\u0002I\u000f\u000bv1=d\u0015/U\f\u001ar&\f7\u0014AtH\nK\u0010CV\u001d7{(73=\t@\u001f\u0015w:PU/)B$2F$HA5)@DG`\r\u001ab\u0013\u0016N\u0018";
      q[8] = "r?k[\u001f`y0z\u0014~nr;~N";
      q[9] = "8fe()[8frt%T\"-rj%A%\\#0|\u0002";
      q[10] = "zg&$W\u001bdo<k0\u001aut11\u0016\u001c";
      q[11] = "\u00044F<)\u0019\n=\u00014.\u0002G<Lu\u0019@0h+\u0016v@\u000b\u0005Y\u0013vE\u000f<\"4-\u001b!\u0002\u0018=\n<\"0\u00079y.\u00056\te\n;Y \"\u001e\"\u001a\u0019#\u0003\u0007\u0012=\u0004\u000b\u0018%/' \u0005\u001c\u0019\"\u0017\u001f\u001b9\u0003:\u0015\u0018&-\u0002)&\n\u0005 \u0003\u0016F\u0003e+\u0004uE\u001c\u0012[+84\\e-+\u0001";
      q[12] = ">k\"8\u001a<>k5d\u00163$ 5z\u0016&#Qg Bb";
      q[13] = "9\u000fV\u0016\tp9\u000fAJ\u0005\u007f#DAT\u0005j$5\u0014\u000b\\";
      q[14] = "Bu\u0006\u0013NeL|A\u001bI~\u0001}\fZH}Wg\u0010N\u0015PDX[\u0010bzW|^\u0006\u0013x[(K=iEUQm7SOL|N\u0007^hmrpIN;L\u007fG\u0014Dd^ E;e;\u001d}i\u0012cd\u001e{nJlk\u007f~]\rU}`Xj<L@NE\u0018\n\u0015B\u001e)Z\u001b]]WjC2T";
      q[15] = "\u0018*m\nd2\u0018*zVh=\u0002azHh(\u0005\u0010.\u0010?";
      q[16] = "\u0016#sSK<\u0016#d\u000fG3\fhd\u0011G&\u000b\u00195I\u0015";
      q[17] = "Ar\u00119K^J}\u0000v,\\_v\u0000=\u0017";
      q[18] = "zF\u0012LP\u0014tOUDW\u000f9N\u0018\u0005_CdS\tR}1YV\u0004\u0012N*om\u000fq\u0001\"rtrhV\u001az`Hb_)sB\u000fHN*NysCS\u0019oI\bsL\u0017UhTBa\u0016ME{`MH`\u0013d{\u000e6svMi@\u000e`nwsVC$GuJT\b.bKP}\u0003PgWWl";
      q[19] = "Z?Qve\u0002Z?F*i\r@tF4i\u0018G\u0005\u0014k8R";
      q[20] = "@\u0012rib$^\u001ah&\u00008Y\u0007";
      q[21] = "V\u0015\u0011%\u0013RV\u0015\u0006y\u001f]L^\u0006g\u001fHK/R?L";
      q[22] = "+{:YC,%r}QD7hs0\u0010i\u000f\u0012Xe\u0000\u0012\u0014$T|A\u0019 \u000eNVdr\u00057Xm\u0006X\u0015qns\u007f`r Klcd/?/yX~\u0016\u0017]SxF\u001a\u001cf WYs gmbN\b\u0010H`G\u0019\u0004?kR~c40z\u007fd}0\bTpPY\n\n\u007f`\u0007r/#Kl\u0004\u001b";
      q[23] = double.class;
      r[23] = "java/lang/Double";
      q[24] = "L\u0015]j|)G\u001aL%\u0010*I\u0018Nj<";
      q[25] = "\u001c2UczG\u001c2B?vH\u0006yB!v]\u0001\b\u0013~\"\u001e";
      q[26] = "D\rJKkNO\u0002[\u0004\u0001M[\u000ePO";
      q[27] = long.class;
      r[27] = "java/lang/Long";
      q[28] = "\u0019v\u0001/9(\u0019v\u0016s5'\u0003=\u0016m52\u0004LD6`v";
      q[29] = "g\u007f\u0019u+8g\u007f\u000e)'7}4\u000e7'\"zE_iri";
      q[30] = "OIyy\tSOIn%\u0005\\U\u0002n;\u0005IRs<`]\u0003";
      q[31] = "\u001d \u001fq_w\u001d \b-Sx\u0007k\b3Sm\u0000\u001aZh\u000b,";
      q[32] = "r%KM%Yl-Q\u0002XIl";
      q[33] = "\u0019Jv&-l\u0017C1.*wZB|o/h3\u001ci>\u000elF@j8\ro\u0010f6'*e9@\u0015\u001e\fWLC\u0013\u0003|E\u0003N\t\u0000(@L_\u0010}\u000fo\u000ef\u0012\b\u0006h9i+r\u0010r\u0001\\\u0016-\u0002j\u0012\u00191!\u0013YBY5=3m\fF\u0019&5m.^6\u0003\u0017M\u0016\u001b)27T&G9\u0018\u0003";
      q[34] = "6jq@~,\u0004I\u007fI9$\u0003R2Hte]qR\u007f$\u001b^GYOi6^\u001f.\u00178*!\\vU\u0004\u000f;I/`\u0018\u0006%VnB#\u000f\u001eOeh\u001c\"\u0004kFU;47H$M`2YNXIb\u0010\fshq\u0016u,MSF41+\u0014Fv\b\u00045vU}i\u0007$mS\u001df&\u001c^qJ7\b\t\u001d";
      q[35] = " \u0001ei$W.\b\"a#Lc\to z\u000b\u0015\u0013:m(W:\b\u000fJ\u0003q>%\u0003B\"U52 r }\u00030\u000e]#L7.\u0002Ayj\u001e\u0002\u0000U\u0015J\u0005\u0012\u0005a\u0018\\\u001e\u0017)P|`%\u0002\u0011v\u001dQy=~U\u0005P\u0001\u0002>^|Y8 ,M\u007fO.\u0015\u0003m:h\u0001U&g#[\u007f\u0017\bH\f";
      q[36] = "Ku&Xk~E|aPle\b},\u0011QK\u0014}RdDHkiOdI)gakrGS\u0017aLmpU\u007fBXyQugrzBWys`G[iU\u0016 ]_aA\u001fx0\rz}ofmR{teQFb:PeyxoaC@UnyV\u007f\u0015X@oFeM`[Dc^|ZdvI";
      q[37] = "\u0001\u0018vw\u0017t\u000f\u00111\u007f\u0010oB\u0010|>\u0017Q_\u0016=S4K*0\u000bm/B_\u0013\u0010t\u001a~9\u0013>q\fY\\\u0011!TOc\u0007,\u001b`8)_\u001e\u001cu\f,;+9`\u001c~\b\u0005\r~.)\nM\u0012Y0]\u0016K\u001as\u000bM\t/\u001eP\u0004))0\tOO+!\u0018\u000biMZ=\u000b*r*,\u0004M*o&";
      q[38] = " /1d\u001a\u000b>'++R\u000b$-3l[\u0010d\u001e5`P\u0017)/3`";
      q[39] = void.class;
      r[39] = "java/lang/Void";
      q[40] = "/\u0011VKs\u0001$\u001eG\u0004\u0010\f1\u0018";
      q[41] = "`A/b\u0017{nHhj\u0010`#I%+;Wzadc5\"BID<\u0012Sb@Pi0,;ced\u0007E\u007f\u0013v{KzoWiY7QCBgH<[O\u0013te<[U`fe\u001fG~EUH?CHSh73]\\FjN4#?CiYHMytKc\u0019r9q6B2qY\u001dDB?";
      q[42] = "\\{/$e>\\{8xi1F08fi$AAi9;o\u0016}7k{$m,h91";
      q[43] = "?\u0013y^\u001d%\t6y^\ny\u00059c\u0015\ng\u0005,dd[8Qo,";
      q[44] = "@\u00071\u001br=N\u000ev\u0013u&\u0003\u000f;Rr\u0018\u001e\tz?Q\u0002k/L\u0001J\u000b\u001e\fW\u0018\u007f7x\fy\u001di\u0010\u001d\u000ef8**F3\\\f]`\u001e\u0001[\u0019iez4~\fy7I\u001aJ\u0012K`KRU5U\u0014WT]\u001fn\u0004H0Y<a`h/N#*b`\u0007L\u0005(\u0013|\u0014m\u001eOeERm\u0003Cv@F;\"S\u000bN8*\u0018O<D\nt\u0017s;X$F'v\u0016_6yB~'\u001f&\\'o\u0016C\u0012~\u0006l\u0013n\u0005R\u0007(;Y\u0017EFncZ\u0001EOL?`!F<+\u0001YUj\u001fL0H-L\u000fJ\n|0r8x9w\u0011R\u0019J&~\u0004i\u0005,ec v;";
      q[45] = "~RN\u0005'2~\u0001T\u000e\u001f(/BU\u001bs\u001a{\u0006\rL!M{\u0001EF/ +W\t\u0004\u001fq.ELD`q}_G|";
      q[46] = "*-3GH3*~)Lp){=(Y\u001c\u001b/yr\u0000HL/~8\u0004@!\u007f(tFp";
      q[47] = "L1-;\u0014r\u000e6{{/(\u001f*$cC\u001aNkx;\u0013MNlt|O|Il)n/";
      q[48] = "2^\u001el\u00058oF\u0013<};`O\u0000\u0006@>2Q\u00138@#\u007fS|";
      q[49] = "\n\u0015C0\u001e1\u0012L\u0006iy7AX9:04\rL+M\u001a>\u001dJCe\u00002\u0007\b\u000by=\u001b6\u000f4K0\"\u0010,\u0003B\u00134\u000014w0.*\u0018A`5*\u0016)%7;\u001e\u000b&\u0000e0\r&+\u0016U!\b\f\f t\u001c\u0014S+\u0001P6=\u0016\u001dAWI\u0002\rK'0\u0015>)\u0017G4B\u001c\u001c%\u0012\u000b@m\u001dNKf\u0010;Q\f{sH0\t\u000eDu\u001c \tt";
      q[50] = "U;xK]iK$s^!>U)\u0001\u0012BhW*?\u0012_%UE=\u0015\u0011/Yt:\u0015L=9";
      q[51] = "7rP=\u0001#lkFinrkjh2\u0012hQql7\tzq\u0016\u001bl\u001e)={K:Rk\r/SjPw6mB9\u001c\u0013";
      q[52] = "V\u0001pv62VRj}\u000e(\u0007\u0011khb\u001aSU3>5M\n\u001cz232\u0015R`w\u000eq\u0006\u0016r7qqU\fy\u000f";
      q[53] = "\u0012);;cVT0~=Zx-4\u0010\r;A\u0006/|\u0006g\u0013\u0017\f\u001e\u0018es0+%'?\u0012T\f&.+\u00120\f{<\u0013q\u0018\u0012\u0011a%s \u0001(7'N+r+`\u0014G'+\u000e&\u0016P0#\u001c\u0000\u0002Q6\u001cp\u0016\u001eO)s#&(DU\u000f&\u0001\nl\u0007u\u0010\u0007\u001aA#\u000b1e\u001aZ\t\u0000\u0001\\8\u0017\u0004(&5*Z\u001b(AeeZS|,53\u0016\u0011L";
      q[54] = "\u001azA AfN.T{->_lK\u0019h%N%p}\u0012\u00193\r^~G\u001f\u001f\u0011e~b\u0000))\t'\u0015&\u0013\n]{I\n5z\\#T;* p(\u001670x}\u0007A6\u0003\nk\u000fN\u000b\"$\u0002\u0015`*\u0003\u000e^4v\u0002<\tc\u0001`:/\u0018\u0002$v=I0P#G\u001fH+b6\\\u0005\r\u0000]D\u0014d\u0003z\t)D2O89x\u0017k\u000b \b\u007f\u00176\u0019@";
      q[55] = "~ciynh~0srVr/srg:@{7*?j\u0017~ciynh~0srV";
      q[56] = " |Q#Lzpc\\q d$`\u0000tLVr'],\u0019\u0001#q\\,\u0010;*r[\" ";
      q[57] = "W0m4}jRskw\f0Ajm\fc1\u0015q6|1=@h\tcfbV4y1j7O\u000b";
      q[58] = "\u0013>\u0000Hp{\u0013m\u001aCHaB.\u001bV$S\u0016jA\u000ft\u0004\u0016m\u000b\u000bxiF;GIH";
      q[59] = "\u001aN7\b(\u001e\u001fIp\u0006\u0011C]\u0018a-_z\u001dXGL~y8TGF!d4mS+So\u0016Qn\u000fuW\u001e}>>n~IDP(ve\u0016n2\u0006(\\\u000b\nD\u001dKY2_u\nw\u001c\u0015kp\t(D#e6\u0016(W;LE<S\u001d\u0011OA\fQm,LC+NeA\u000fVLz[KyGw}^\u0011Vw\nxLLS\u000eK}]\b\fqK.G\u00034";
      q[60] = "l9%gH*r&.r4u|*&jHszGcbV~x\">z[.\u0000";
      q[61] = "eS\u0004e\t`6QW$5cf\u0015UyYQ4R\f.\u0004\u0006a\u0004\t!\u0005<h\u0007\u000e/5";
      q[62] = "J^,<f;\u001b\u0013bi\u001bh\u001a\u001f\f8\u007fz\u001aco2$i\u0018]o/ikw";
      q[63] = "A\u0006S(f\u0007N\u0004\u0019LaH\u0002#y%E\\e$B0`\u0000r7A(m\u0018H\u001cY\"=[M,a\bH\u000eDBgr4]b&S<f\\`M\u0015\u0014:8P\u0011z2E&`0H\ni\u0001j/y\u00139\u0004W:\u0017\u001cA\u0014w\u0010q<\u007f\u0007\u0010\u0013H \u007f]e1B6d=K\u0019Et|^W;(u;\u0014\u0014ME%mXV}\u0011==ZJFS,n\u0016.";
      q[64] = "O~>BB3\u0006?+F=n\u001ao6KZwz\u001b\tH\u007fSL\u001e\nd\u00076o\u00193Sczo/3{bd\\/\u0010xC7Z\t-sw[M#wkE`Y\r#^Aut#)C\u0000qp?q\u0001@1J\u001bveEFN8vuyp\\?)WSAr*\u0011\u0000xZ\u000b|!APeG\u000e\u001e:G3P 0[V`\b-L\u0006\u0007;N#}\u0001\u0007f\\C1F\u0003r\u000e:0\\Sn6";
      q[65] = "0\u001a\u001c'A59\u0019\u001b)qj7\u000b@\u007f\u001dXcO\u001a\"qe7K\u001f(Kl4L\u0011\u0018\u001eec\r\u001fhLi6\u0014 ";
      q[66] = "\u001ar#\"jYGww#\rC\u0013(13JSzpvnu]Kwv3g=\u001ar#\"jYGww#\r";
      q[67] = "Q\bpa6i\n\u0011f5Y7\u000f\u000bks\u00070\u000f\u0011o\u000f`(RRf4\"9\u0001\u001e\u0002";
      q[68] = "\u0007Y\u0004\f=\u0007\u0002^C\u0002\u0004Z@\u000fW2d\u0000>\u0019\\\f>\u00056bm*BF\toe\u000fJR2\u001eCN<v\u001cmM<F\u00041OD\u0012;g\u0013XS>]N\u0011HA\u0002~\u007f5fQ19A)If0Uf(c\u0004M~}+\u007f\u0003(\\f*lY\u001e;n\u000ejq\u0011H\u0003\rFv\u001c?`<LDs8S\u0017Z\u0005\f8\u0000\rQ=J;OV\u0013P\u001am\u0003\u0014#\u0001I4G\f\u0012\u0006IiUl";
      q[69] = "\u00046!\u001dHL\u00011f\u0013q\u0011C`bS?\u0013\u00176Q>-\u0018!,\u007f\u0003H5\u00052c\u00044-7\u0003s\f\u00000\"\u0007j(?\u0018\u0004sW\f/.\u0002(#\u001b\u001d\u0014?\"f\u0018./3.\u007f\u0003\u0017\b$/E\b\f(\u00140i .7\u000f\f{Y=\u001e7 d]7\u0005\u0012&V\u0010\u001fI\u0011-\"'\u0015)W4dbM\u0018\u00145 \u001dMK\u000e>\u0018[N\u0004U|u\u000b\u0018H\u0017Lx\u0013\u0000IR3g]\u001a\fo";
      q[70] = "\u0016;P<4*_tK0Q\"Ai(cl5@x\u00142!{\u0015\u0005\u0015c/&P9D.as-8\u0015 <6\u0011iXniK";
      q[71] = "jKY^%KoL\u001eP\u001c\u0016-\u001d\toBJdi*\u007fU5pl\u0004Y`\rOS\f\u001c^\fg\t\u0007K#\u0014>L\u0001m^7|Z\u0005Sv\"A~\u0001ny\u0012{a8\u001bM\u001cY[%kG\bG\b=\u007f`\u0016eI\u0005d{\u0013}Z\r`f?o\b\u001eK\u007f\u0003cT\u001e]qB1\u000b)\u0019W0l\n\u001e!%Lq\u000bPLu\u001a=I`F}K:V\u0003^$\u000ec1";
      q[72] = "v[*\u001f\u0013\u0007i\u00150Z.\u0006\u007fN&OUxk\u0016%P\u0016\t&L>B.";
      q[73] = "Zl\u0018!MW\u0001?\u0001*3_\u0006~\u001d|_mR2A&\r:\u0007|\u0004\u007fO\u0004\u0019c\u000fj3";
      q[74] = "\u0010\t\u0004>o\nM\u0011\tn\u0017\u000fF\u0013 9g\u0013/T\\do\u000f\u001eS\\9}o";
      q[75] = "W<-eIC\u0003h8>%\u001b\u0012*<A^Ec[4Ol\fuy(c\u0015;_y\tQ_5AX)eA\u0019\u000fK\u0017X_;Y8d>d\u001bca7F\u001e%f[(e\u001a/Z{5sj\u0006\u00036\u0011;Z7B}/An1\u0002]-~k\u0006Pl0ck<zE\u0019]G0\u000fz\r1F\fo\\e\u0001\u0019\u0012E\u007fm~\u0019A_tU=\u001fNFfd:\u001f\u0013T\u0006l>UD\u000ek<h\u0019\u0006>:o1]\u001e\u000f=olO~";
      q[76] = "\u0013$\u0016\u001dsPU=S\u001bJJ\u0013$1\u0007\u0015j\u0015}40\u0016u+(\u000b7$p9<\u0002\u0003\u0016`4\u001d\r&8u\u0001\u00066\"\ttQ\u000e\tK&O%+\u0015$(LW&W;\u0015sP\u0006S0\u0017O\fy\u0007<$|3-P\"wW\"?\u0012\bs\u0010&*(7.c\u0012<3\b&F)\u001a\"70V\u0013%\u001ezwOW/\u0003DwR\u001a-l\u0000,J\u0013~\u0000\u001e4\u0012\rA";
      q[77] = "A\u0012\u0015\u00052yN\u0010_a56\u0002P4P\u000fwL\f\u000f'\u0010UmQ.%,t\u0016S5\u0005\u0010&j.S+neG\u0010\u001fP\u001eYrR>9nv\\0P;\u001e W;-'\u0011T_#\u000f*`d`\u0015(\u0001\u001c]_\u0013\u000e;=jvS7\u0000o~t&/\u000e.hr\u0019\u000b$ocK#\u00118\ntn+nXoj\u0014Y\u0003\b9&ViR\r+c\u0016\u0016R^1h.";
      q[78] = "\u0000W\u0006Pgb\u0018\u000eC\t\u0000dK\u001a\u00052c;!OU\u0000_J\u0018V\u00036}0]wrSjE<UX\u001ajSWtxZ}k+V\u0003\u0007fE;Op/Rn7p\u0006UY>#\fSW[:6QU/bH7MlQEG(uN\u0017Cm\u0005Uw\u000fEj'\u000et\u0010Zz:S\u0007%I>+_tk9>\u0017\f\u000e\u0006ih[N>\u000bqpZ\u000bA\u0014?j\u001f6";
      q[79] = "/I\u001d6\u00182/\u001a\u0007= (~Y\u0006(L\u001a*\u001d\\q\u001bM*\u001a\u0016u\u0010 zLZ7 ";
      q[80] = "Rex_\u001fNWw%ZfVSaxZ\nd\u0007\"&\r\\3\u0007l!\u0003\u0002\bE}rOf";
      q[81] = "%\u0018m\ff\u001e|Kq]W\u0015#\u001d`-6\r?'h+0\f.\u001fbg5L)\u001fh\u000e'\u00016\u001f\u000f\b=H>D\u007fZ1\u001d'{";
      q[82] = "K\u001b\u001c\f^\u001a\u0002T\u0007\u0000;\u0017\u0011^\r\u0004_\u0016p_\u0002\b@D\u001cA\u001aP^{";
      q[83] = "w<mB\u0003;hrw\u0007>!z1|\u0018R\u0013.u%A\u0003D.rlE\u000e)~$ \u0007>";
      q[84] = "#\u0010x/[T\"\u001052;N*\\d*W|x\u0011<|;O8[y/WD?MzM";
      q[85] = "/X>X6[{\f+\u0003Z\u0003jN<M=\u001a\n:\u0003N\u0018><?\u0000b`[\u001f89U\u0004\u0017\u001f\u000e9}\u0005\t,\u000e\u001a~$Z*('u\u00106=\u0002}m\"\r),)X&\u0018\u0004\u0002#Eg\u001c\u0000\u001e{\u0007'\\::|c\"+>\u0019|s\u001e\u001d,\u001e#Q4,\u0002\u000b\u001b\u0006\u001f7{]+G7\b7/\u0014<f\n=\u001b~CfY'\u0010F\u0000`V>\u0002w\u0007`\u000b,b&M+[{\u001d9\u00031\u001eF";
      q[86] = "\u0016\\\u0015\u000e?\u0005\u000f^\u001e[S[\u0019M\u0012U?iK\u000eK\u000bS]\u0018[O@/[\u001bV\u00152";
      q[87] = "A!\u0019\u0010\u0014\u0004\bn\u0002\u001cq\u0018\u001ce\f\u001d\u0010\u001e\u0006r\u001brLX\u0004r\u001cN\u001d\u0015J'aKN\u0015@/\f\u001b\u0018Y\u0002\u001f]HA\u001d\u001a.ZH\u001c\u000fz";
      q[88] = "DD#k\u0000s\bXmr{&UC\u007fv\u0017\u0014\u0001\u0007&)@C\u0001\u0000o+K.QV#i{z\u0007O%!\u0016*Q\u0003g\u0011B|H\u0005/|\u0012*\u0004G\u001fm\u0000\u007fBD/!\u001c1[?";
      q[89] = "N\u0012\u0004}1UP\r\u000fhM\u0000E\n\u0001p,\rYl@zr\u0005MR@g?\u0007\"PG)5\u000b\u0013WGt'k";
      q[90] = "n\u0012*\t\u0000c?_d\\}:\u007f\u0003\b$,4\u0001\u001228\u001b>3L=\u0004\u001c\"\u001d~\r\u00011%\u000fAh\t\u0000e\u001fd\r\u001819+F,\u001b4\u0014<j-_\u001c#.}l\u0019D 8}e;\u0018\u001a\u0018~\u0016\\&#lR5;\u00172\u0014t%=-\u0006\tJ\u0012\u000f\u001e\r(j3=\u0001\u0004=Q/[B\u0019\u0019N\u0011d\u001b<0Q+TL`<DTY@!>Rh\b\rok/";
      q[91] = "2-N@]U7*\tNd\bu{\u0016`\u0005)\u00079,z-4\u0003g\u001a\u0006\r\b\u0019*\u0019P=\t\u00155\n]9\u0007d3\ns\u001f\t$:\u0014T_\u0004h(\u001cu+<?j8a<&67&s<\\7:\u0014^\u0003\u001f('Ou\u001d'8(\tP\u0018\u000f\u001a\u000f\nO<-gi\u0011\u000e[\u0013 \u001a=R*P\u00121\u0015?]R)mGR\r\u0004e/w\u0003^]!7F\u0004^\u00003W";
      q[92] = "y\u0011zCg`0^aO\u0002`9seNme/C\u0002\u001d81:O3\u001a8l(/";
      q[93] = "&n\u007fREA\u007fey\u0002;^59k9uguyMXTdPuMR\u000by\\LY?yr~pd\u001b_Jv\\4*Dc!eZ<\\x~O8\u0012\u0002Ac+N\taDZ~\u007f\u001e]\u0001}Jz\u001d\u0002YKD<\u0002\u0002JSmO(y\u0000ynK\u0018{pDmI?dx).\\XPF#XMc\u000bV%+g\\\u0002]ip\u0004_\u0001\u000bau5X\u0001Vs\u0015";
      q[94] = "`\u0018C$Gi;KZ/9a<\nFyUSaM\u001c&98=\r_&F8n\u0017T\u001e\u0007c8I\u001d!Edn\t&";
      q[95] = "2{;\n3\u000b*\"~ST\ry6fZk55$`o>\u0001;z^w\u0012Y\u0005q~wn\u0018:ZoM>\u0014\f}dMi)\u0005hlh/\u0003\u0013zgXdT/fz\f:\u0011\u001aW\\~\u000b\u0003\tY]T\u0019\"\u001b'Z]41\u001cu;\\>+-xA\r\u00046o{g\u000e-\u0004jtIV:):+}1mW% 3\\=\u0001ib\u0003\u00019Tky<\b2\u00180\u001a";
      q[96] = "E,\u007f>\u0010\\M+g9)_B)h~RH/n:t\u0013\u0015B>l8Q%\u0016hu>\u0019HF>9|)";
      q[97] = "!r\")\u001d:rpqh!9\"4s5M\u000brx+o!`uxk2\u0010gu%yR";
      q[98] = "<\u0014\u0018%QGuU\r!.\u001ai\u0005\u0003\u001dUD\u0018t\u000b\u0013g\r\u000eV\u0017?\u001e:$V6\rT4:w\u00169J\u0018td(\u0004T:\"\u0017[bo\u001a\u0018N\b\u001a\u0015$\u001dt\u00179\u0011.!T\n/a\u0007x\u0019.gQ69R\u0010\u001de0yr\u0012\"`\u0007+C\u000f?`=\u0001j&\u0001L1tU2mM\r\u0014sZ]TG#J\u0016<E\u0014{Gjd\u0011\u000f\u007f\u0019\u00074GC=)Sb^EuD\u00034\u0012\u0007E";
      q[99] = "Zcre]{E-h `aWnc?\fS\u0003*:dP\u0004\u0003-sbPiS{? `";
      q[100] = "A4;pqjI3#wHiF1,03~a>='3\u0013\u0012p1px~B&}2H*\u0014?{z%zBs9J";
      q[101] = "5u&!Yd*;<dd~8x7{\bLl<n!_\u001b5u&!Yd*;<dd";
      q[102] = "DYWsUvI\u001bD'3)\u0006\u000bL7\u000b\t`nJ\u0012J\u001cgcq%tsn]Q4\u000b\u0013pX\u001f%Pt\u0013ius}6CUsuh<aye\u0000m\u0010\u0011^A#\n\u0016ax\\7S-Ux\u0016\u0013\\utcH%urCXR'\u0002\u0013s[_(T\u001dD\\P\u0003cpz\\@\u0006Trv^HJ_4JEW7Z&\u0017@.s\f<\u0010\u0017C#ZpR'\u0012p\u00034J\u0016\u0015p^&*";
      q[103] = ",WI2l1qR\u001d3\u000b?+\u000eB#b3\u0012\u0000B3fUpS\u00166kdwSK$\u000b";
      q[104] = "\u0012Ba^\u001cI\u000fMrHcR\u000bBuN\u001fT\r/0F\u0001Y\u000fJm^\f\tw";
      q[105] = "\u000e\u007f5\bm*\u000bxr\u0006TwI)h/3~\u001d_n)9/\u000bJkH\u0010PUW0\f\u0005y&{`\u00054I\u001axt&3\\T`|M\b_Zd4\u0006){\u001d}C'3RX?v\u0012\u0018m\u0002bP\u001a?b.z6I:o;}0I$,\u001ekN6?(Y>u\f6`\u0019NT\u001a8c\u0003IRwm-\u0015?<\u001a={Y}\fJ7-\u000bj2J*`\t\u0005";
      q[106] = "\u0002E!RYL\u001cZ*G%\u0013\u0015v=NY\u0003n\u0007b\u0006]\u0012_\u0000b[Or";
      q[107] = "bv{-\u001e\u001c6\"nvrD'`m\f>Y5rg9\u0003xW D\u0017\u0014QE\u001cy*\u000be0=S+3xR%@.\u0016\u001eN/O Nl4\u0010>p\u001d}S\u00119\u0002.hM)N0\u0013\u001ch\u00108\u00079P5\bL$3gi<<q\u0010lN7y\",}B\u0002?p5S3t~v;gG+_INMp5;6N\u001ej>\u0003%\fXo0=;\u0013SzL";
      q[108] = "S2K\r\u001dV^pXY{\t\u0011`[t\u0000W`\u0011Sz2\u001ev3OVK)\\3nd\u0001'B\u0012NP\u001f\u000b\f\u0001pm\u0001)Zr\u0003\u000b:\t`+Ps@7e\u0011OPD=Y1RF4\u0014\u0000|v\u000e\u0004%A7Ht0#\u0001\u0017JK5\u0014S&WV5.y\u000f~h\u0019\"\f0j\u0004\u0018\u001el\u0016\u00024\u0017\u0014].KI\u0012\u0006\u0000+2\rD\u001c\u0007|_]\u0012PEL\u000eX\u0000\u0015\u00053\u000e\u000b\u001a\u001e=";
      q[109] = "G?\u0015l\u0000\u001fJ}\u00068f@\u0005m)\u001e\u0006gF#&:\\Exq5o\u0005wM\u0006\u000e.ZC\u0013}\u0007\u0012*bs\u001e \b\u001ai\u0019\fPi\u0005\u001c\u0019&#\u0015\u0001fUy1>\u0019JVy61!_m\nQ/,D\u0017$\u0000i\u0018aq?\n7\u001c~e|\u0001\f\n`\u0018%>\f&ys\u001a(\u000e!ao*(U\n]I#\u0015(\u000fO\u0014&l0\u000bKP>\u0016-\u0004XFA";
      q[110] = "I(\u0011s&~L/V}\u001f#\u000e~ALd}\u007f\u000fIBV4i-Un/\u0003C-t\\e\r]\fTh{!\u0013\u001fjUe\u0003El\u00193^#\u007f5JK$\u001dz\u000fUh \u0017F/H~P>\u001fbl6`\u000f^)RLT\t\u001e\tPsQ>L8MnQ\u0004f\u0011dP}\b\u0013.p<|4s\b\u0018\f/+\u001elK3& R7(5 6\u0018bEevzZR\u00146/>Bc\u00136r,\"";
      q[111] = "\r3e]zs\u0015m=\u001a\u001d+G#|\u0007C4$6B*D'[>tWC#Tv5\u0014s\u0011VFw,!u\u0007bn-Q\u007f\u000fPdYR,RU_\u0014w\b+Nd\u0019O\u001e7ca\u0006~pRh:,'':WD\u0007\"\u000b\bF:\"Q\u00005^:9BqUeL\u0000o,\u0016Va\u001cX\u001c6fif!\"\u0010v=\u0019!q\n}\u0005_\">Q?h\u000ftr\u0013\u000ff\nws\u0019s`\tz)k";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AutoDrop";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Drops gravity blocks on your enemies.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "dropaura";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Complete";
   }

   static {
      String[] var25 = new String[]{
         "h\u00f5\u008a\u00f2\u00b2Ui\u0010",
         "6a\u00db\u0098\u00c5\u00e3\u001b0",
         "\u0094\u0001\u00d4\u00d26AS\u0084",
         "\u00d9\u0094\u0098\u00de\u00e2\u0085&\u00e6.\u0096\u00e1\u001e\u0001\u0019\u0014k\u00c3\u00ef\u0091\u0081\u0014B\u00c8\u00ea\u00c3\u0016[2\u0090\u001fXO\u00c5I\u001d\u001eD"
      };
      g = var25;
      String[] var26 = new String[4];
      h = var26;
      long[] var27 = new long[]{
         -5237801872963813388L,
         -9195059287457869453L,
         -1051028410435201347L,
         -3806913240535069231L,
         -4464065510938901266L,
         -7327461434324151516L,
         4204610483739079962L,
         -3116718101353225712L,
         110236874104453503L,
         8281737227000342378L,
         -6584068884093308994L,
         1658532991918954403L,
         -5474043491044774774L,
         4886374699065186141L,
         7991256421606655507L,
         -7623668761684156729L,
         -5120130492912227675L,
         -6206958469437892297L,
         -4725593044294672937L,
         2697416135914066121L,
         -1315906921587811410L,
         766417903288236241L,
         5368106356891457606L,
         407849361249480076L,
         2751950619227787124L,
         -1319357554285028746L,
         3562129228047064279L,
         -374887930817845208L,
         1086684649850677213L,
         8102085547843105342L,
         4384850959579323308L,
         -6354869675827242952L,
         -3113016739925615607L,
         6865009189547415334L,
         6976082340784399712L,
         8841003489405733191L,
         -3211468711729443924L,
         -9104100823394017706L,
         1797546118992262734L,
         -5824410938560151428L,
         -335477823599589981L,
         -7461164841976236260L,
         -432560455198990531L,
         626382773332149941L,
         -4465449392429581518L,
         7730981795551793558L,
         2620597879462432154L,
         -9181915937067587522L,
         7512076328313969522L,
         2060983545228176781L,
         4375381990664639565L,
         -2438103960040397617L,
         -7880854187431413417L,
         3223359289447561913L,
         8129765516520505842L,
         -8903890893919337927L,
         -5443634336221596322L,
         -3529434630031352489L,
         1817529150944991695L,
         -2154237418567352515L,
         8504907193285189253L,
         -960817742093289286L,
         881043136528382948L,
         -7300516204285972035L,
         4882492600982384263L,
         3746756656195002086L,
         -7217466620911406850L,
         8000435459309252330L,
         -8540002780642246678L,
         91038717191333793L,
         7739857944693639298L,
         -7264998757316447241L,
         8093653706636261570L,
         821450994559790895L,
         -1217728978189850215L,
         4094824274967142920L,
         -1857646063276150014L,
         3527596898665758105L,
         -1871416670784273503L,
         5798928075614204908L,
         7819195090937275006L,
         7063520630786313126L
      };
      i = var27;
      Integer[] var28 = new Integer[82];
      j = var28;
      long[] var29 = new long[]{2601829951312138134L, 8685536296089698668L, -3229996867797922079L};
      o = var29;
      Long[] var30 = new Long[3];
      p = var30;
      Object[] var31 = new Object[]{
         "(jWe4L&c\u0010m3Wkb],\b\u0017p@\u000fZ\u001cq\u0003y=j'\u0015'U0O*z1K)i6gvn\u0014r\u000fMrgMI<\u0016&}\u001dJ7w\u0012_Oc-E(9\u0015k?Oq=\u00019\u0005z\t>\rA\u0019NwH2]j{\u0017IHl%K<E>EhW*n=9\u0012z0C\u0017O\r",
         int.class,
         float.class,
         "yY\u001a)\u001b)rV\u000bfs)|Y\u0018",
         "t\u000by\t_az\u0002>\u0001Xz7\u0003s@w^*_\u0015\"^lKV\u0019!\u0006mw9.\fX=lW#(amU\u000256Rb,\u0006\u001cRL@w\u00023\u001c\u0002ZZ\u00015\u0016\u00038R\u0001/\u0000XeQ#\u00196X{![&\u0003|;z%`4\u0003>h=`.u~!/8%d}A\u001a:'S:.\u0002o2n",
         boolean.class,
         "l\u0002p>\thl\u0002gb\u0005gvIg|\u0005rq86#W9",
         "b\u0019_j\u0015\rl\u0010\u0018b\u0012\u0016!\u0011U#L5A&\u0005]O\u0003J\u0016HpO[=N\u0019l0\u0018e\f%I*\r<99@4\u0012}\u001b\u0002I\u000f\u000bv1=d\u0015/U\f\u001ar&\f7\u0014AtH\nK\u0010CV\u001d7{(73=\t@\u001f\u0015w:PU/)B$2F$HA5)@DG`\r\u001ab\u0013\u0016N\u0018",
         "r?k[\u001f`y0z\u0014~nr;~N",
         "8fe()[8frt%T\"-rj%A%\\#0|\u0002",
         "zg&$W\u001bdo<k0\u001aut11\u0016\u001c",
         "\u00044F<)\u0019\n=\u00014.\u0002G<Lu\u0019@0h+\u0016v@\u000b\u0005Y\u0013vE\u000f<\"4-\u001b!\u0002\u0018=\n<\"0\u00079y.\u00056\te\n;Y \"\u001e\"\u001a\u0019#\u0003\u0007\u0012=\u0004\u000b\u0018%/' \u0005\u001c\u0019\"\u0017\u001f\u001b9\u0003:\u0015\u0018&-\u0002)&\n\u0005 \u0003\u0016F\u0003e+\u0004uE\u001c\u0012[+84\\e-+\u0001",
         ">k\"8\u001a<>k5d\u00163$ 5z\u0016&#Qg Bb",
         "9\u000fV\u0016\tp9\u000fAJ\u0005\u007f#DAT\u0005j$5\u0014\u000b\\",
         "Bu\u0006\u0013NeL|A\u001bI~\u0001}\fZH}Wg\u0010N\u0015PDX[\u0010bzW|^\u0006\u0013x[(K=iEUQm7SOL|N\u0007^hmrpIN;L\u007fG\u0014Dd^ E;e;\u001d}i\u0012cd\u001e{nJlk\u007f~]\rU}`Xj<L@NE\u0018\n\u0015B\u001e)Z\u001b]]WjC2T",
         "\u0018*m\nd2\u0018*zVh=\u0002azHh(\u0005\u0010.\u0010?",
         "\u0016#sSK<\u0016#d\u000fG3\fhd\u0011G&\u000b\u00195I\u0015",
         "Ar\u00119K^J}\u0000v,\\_v\u0000=\u0017",
         "zF\u0012LP\u0014tOUDW\u000f9N\u0018\u0005_CdS\tR}1YV\u0004\u0012N*om\u000fq\u0001\"rtrhV\u001az`Hb_)sB\u000fHN*NysCS\u0019oI\bsL\u0017UhTBa\u0016ME{`MH`\u0013d{\u000e6svMi@\u000e`nwsVC$GuJT\b.bKP}\u0003PgWWl",
         "Z?Qve\u0002Z?F*i\r@tF4i\u0018G\u0005\u0014k8R",
         "@\u0012rib$^\u001ah&\u00008Y\u0007",
         "V\u0015\u0011%\u0013RV\u0015\u0006y\u001f]L^\u0006g\u001fHK/R?L",
         "+{:YC,%r}QD7hs0\u0010i\u000f\u0012Xe\u0000\u0012\u0014$T|A\u0019 \u000eNVdr\u00057Xm\u0006X\u0015qns\u007f`r Klcd/?/yX~\u0016\u0017]SxF\u001a\u001cf WYs gmbN\b\u0010H`G\u0019\u0004?kR~c40z\u007fd}0\bTpPY\n\n\u007f`\u0007r/#Kl\u0004\u001b",
         double.class,
         "L\u0015]j|)G\u001aL%\u0010*I\u0018Nj<",
         "\u001c2UczG\u001c2B?vH\u0006yB!v]\u0001\b\u0013~\"\u001e",
         "D\rJKkNO\u0002[\u0004\u0001M[\u000ePO",
         long.class,
         "\u0019v\u0001/9(\u0019v\u0016s5'\u0003=\u0016m52\u0004LD6`v",
         "g\u007f\u0019u+8g\u007f\u000e)'7}4\u000e7'\"zE_iri",
         "OIyy\tSOIn%\u0005\\U\u0002n;\u0005IRs<`]\u0003",
         "\u001d \u001fq_w\u001d \b-Sx\u0007k\b3Sm\u0000\u001aZh\u000b,",
         "r%KM%Yl-Q\u0002XIl",
         "\u0019Jv&-l\u0017C1.*wZB|o/h3\u001ci>\u000elF@j8\ro\u0010f6'*e9@\u0015\u001e\fWLC\u0013\u0003|E\u0003N\t\u0000(@L_\u0010}\u000fo\u000ef\u0012\b\u0006h9i+r\u0010r\u0001\\\u0016-\u0002j\u0012\u00191!\u0013YBY5=3m\fF\u0019&5m.^6\u0003\u0017M\u0016\u001b)27T&G9\u0018\u0003",
         "6jq@~,\u0004I\u007fI9$\u0003R2Hte]qR\u007f$\u001b^GYOi6^\u001f.\u00178*!\\vU\u0004\u000f;I/`\u0018\u0006%VnB#\u000f\u001eOeh\u001c\"\u0004kFU;47H$M`2YNXIb\u0010\fshq\u0016u,MSF41+\u0014Fv\b\u00045vU}i\u0007$mS\u001df&\u001c^qJ7\b\t\u001d",
         " \u0001ei$W.\b\"a#Lc\to z\u000b\u0015\u0013:m(W:\b\u000fJ\u0003q>%\u0003B\"U52 r }\u00030\u000e]#L7.\u0002Ayj\u001e\u0002\u0000U\u0015J\u0005\u0012\u0005a\u0018\\\u001e\u0017)P|`%\u0002\u0011v\u001dQy=~U\u0005P\u0001\u0002>^|Y8 ,M\u007fO.\u0015\u0003m:h\u0001U&g#[\u007f\u0017\bH\f",
         "Ku&Xk~E|aPle\b},\u0011QK\u0014}RdDHkiOdI)gakrGS\u0017aLmpU\u007fBXyQugrzBWys`G[iU\u0016 ]_aA\u001fx0\rz}ofmR{teQFb:PeyxoaC@UnyV\u007f\u0015X@oFeM`[Dc^|ZdvI",
         "\u0001\u0018vw\u0017t\u000f\u00111\u007f\u0010oB\u0010|>\u0017Q_\u0016=S4K*0\u000bm/B_\u0013\u0010t\u001a~9\u0013>q\fY\\\u0011!TOc\u0007,\u001b`8)_\u001e\u001cu\f,;+9`\u001c~\b\u0005\r~.)\nM\u0012Y0]\u0016K\u001as\u000bM\t/\u001eP\u0004))0\tOO+!\u0018\u000biMZ=\u000b*r*,\u0004M*o&",
         " /1d\u001a\u000b>'++R\u000b$-3l[\u0010d\u001e5`P\u0017)/3`",
         void.class,
         "/\u0011VKs\u0001$\u001eG\u0004\u0010\f1\u0018",
         "`A/b\u0017{nHhj\u0010`#I%+;Wzadc5\"BID<\u0012Sb@Pi0,;ced\u0007E\u007f\u0013v{KzoWiY7QCBgH<[O\u0013te<[U`fe\u001fG~EUH?CHSh73]\\FjN4#?CiYHMytKc\u0019r9q6B2qY\u001dDB?",
         "\\{/$e>\\{8xi1F08fi$AAi9;o\u0016}7k{$m,h91",
         "?\u0013y^\u001d%\t6y^\ny\u00059c\u0015\ng\u0005,dd[8Qo,",
         "@\u00071\u001br=N\u000ev\u0013u&\u0003\u000f;Rr\u0018\u001e\tz?Q\u0002k/L\u0001J\u000b\u001e\fW\u0018\u007f7x\fy\u001di\u0010\u001d\u000ef8**F3\\\f]`\u001e\u0001[\u0019iez4~\fy7I\u001aJ\u0012K`KRU5U\u0014WT]\u001fn\u0004H0Y<a`h/N#*b`\u0007L\u0005(\u0013|\u0014m\u001eOeERm\u0003Cv@F;\"S\u000bN8*\u0018O<D\nt\u0017s;X$F'v\u0016_6yB~'\u001f&\\'o\u0016C\u0012~\u0006l\u0013n\u0005R\u0007(;Y\u0017EFncZ\u0001EOL?`!F<+\u0001YUj\u001fL0H-L\u000fJ\n|0r8x9w\u0011R\u0019J&~\u0004i\u0005,ec v;",
         "~RN\u0005'2~\u0001T\u000e\u001f(/BU\u001bs\u001a{\u0006\rL!M{\u0001EF/ +W\t\u0004\u001fq.ELD`q}_G|",
         "*-3GH3*~)Lp){=(Y\u001c\u001b/yr\u0000HL/~8\u0004@!\u007f(tFp",
         "L1-;\u0014r\u000e6{{/(\u001f*$cC\u001aNkx;\u0013MNlt|O|Il)n/",
         "2^\u001el\u00058oF\u0013<};`O\u0000\u0006@>2Q\u00138@#\u007fS|",
         "\n\u0015C0\u001e1\u0012L\u0006iy7AX9:04\rL+M\u001a>\u001dJCe\u00002\u0007\b\u000by=\u001b6\u000f4K0\"\u0010,\u0003B\u00134\u000014w0.*\u0018A`5*\u0016)%7;\u001e\u000b&\u0000e0\r&+\u0016U!\b\f\f t\u001c\u0014S+\u0001P6=\u0016\u001dAWI\u0002\rK'0\u0015>)\u0017G4B\u001c\u001c%\u0012\u000b@m\u001dNKf\u0010;Q\f{sH0\t\u000eDu\u001c \tt",
         "U;xK]iK$s^!>U)\u0001\u0012BhW*?\u0012_%UE=\u0015\u0011/Yt:\u0015L=9",
         "7rP=\u0001#lkFinrkjh2\u0012hQql7\tzq\u0016\u001bl\u001e)={K:Rk\r/SjPw6mB9\u001c\u0013",
         "V\u0001pv62VRj}\u000e(\u0007\u0011khb\u001aSU3>5M\n\u001cz232\u0015R`w\u000eq\u0006\u0016r7qqU\fy\u000f",
         "\u0012);;cVT0~=Zx-4\u0010\r;A\u0006/|\u0006g\u0013\u0017\f\u001e\u0018es0+%'?\u0012T\f&.+\u00120\f{<\u0013q\u0018\u0012\u0011a%s \u0001(7'N+r+`\u0014G'+\u000e&\u0016P0#\u001c\u0000\u0002Q6\u001cp\u0016\u001eO)s#&(DU\u000f&\u0001\nl\u0007u\u0010\u0007\u001aA#\u000b1e\u001aZ\t\u0000\u0001\\8\u0017\u0004(&5*Z\u001b(AeeZS|,53\u0016\u0011L",
         "\u001azA AfN.T{->_lK\u0019h%N%p}\u0012\u00193\r^~G\u001f\u001f\u0011e~b\u0000))\t'\u0015&\u0013\n]{I\n5z\\#T;* p(\u001670x}\u0007A6\u0003\nk\u000fN\u000b\"$\u0002\u0015`*\u0003\u000e^4v\u0002<\tc\u0001`:/\u0018\u0002$v=I0P#G\u001fH+b6\\\u0005\r\u0000]D\u0014d\u0003z\t)D2O89x\u0017k\u000b \b\u007f\u00176\u0019@",
         "~ciynh~0srVr/srg:@{7*?j\u0017~ciynh~0srV",
         " |Q#Lzpc\\q d$`\u0000tLVr'],\u0019\u0001#q\\,\u0010;*r[\" ",
         "W0m4}jRskw\f0Ajm\fc1\u0015q6|1=@h\tcfbV4y1j7O\u000b",
         "\u0013>\u0000Hp{\u0013m\u001aCHaB.\u001bV$S\u0016jA\u000ft\u0004\u0016m\u000b\u000bxiF;GIH",
         "\u001aN7\b(\u001e\u001fIp\u0006\u0011C]\u0018a-_z\u001dXGL~y8TGF!d4mS+So\u0016Qn\u000fuW\u001e}>>n~IDP(ve\u0016n2\u0006(\\\u000b\nD\u001dKY2_u\nw\u001c\u0015kp\t(D#e6\u0016(W;LE<S\u001d\u0011OA\fQm,LC+NeA\u000fVLz[KyGw}^\u0011Vw\nxLLS\u000eK}]\b\fqK.G\u00034",
         "l9%gH*r&.r4u|*&jHszGcbV~x\">z[.\u0000",
         "eS\u0004e\t`6QW$5cf\u0015UyYQ4R\f.\u0004\u0006a\u0004\t!\u0005<h\u0007\u000e/5",
         "J^,<f;\u001b\u0013bi\u001bh\u001a\u001f\f8\u007fz\u001aco2$i\u0018]o/ikw",
         "A\u0006S(f\u0007N\u0004\u0019LaH\u0002#y%E\\e$B0`\u0000r7A(m\u0018H\u001cY\"=[M,a\bH\u000eDBgr4]b&S<f\\`M\u0015\u0014:8P\u0011z2E&`0H\ni\u0001j/y\u00139\u0004W:\u0017\u001cA\u0014w\u0010q<\u007f\u0007\u0010\u0013H \u007f]e1B6d=K\u0019Et|^W;(u;\u0014\u0014ME%mXV}\u0011==ZJFS,n\u0016.",
         "O~>BB3\u0006?+F=n\u001ao6KZwz\u001b\tH\u007fSL\u001e\nd\u00076o\u00193Sczo/3{bd\\/\u0010xC7Z\t-sw[M#wkE`Y\r#^Aut#)C\u0000qp?q\u0001@1J\u001bveEFN8vuyp\\?)WSAr*\u0011\u0000xZ\u000b|!APeG\u000e\u001e:G3P 0[V`\b-L\u0006\u0007;N#}\u0001\u0007f\\C1F\u0003r\u000e:0\\Sn6",
         "0\u001a\u001c'A59\u0019\u001b)qj7\u000b@\u007f\u001dXcO\u001a\"qe7K\u001f(Kl4L\u0011\u0018\u001eec\r\u001fhLi6\u0014 ",
         "\u001ar#\"jYGww#\rC\u0013(13JSzpvnu]Kwv3g=\u001ar#\"jYGww#\r",
         "Q\bpa6i\n\u0011f5Y7\u000f\u000bks\u00070\u000f\u0011o\u000f`(RRf4\"9\u0001\u001e\u0002",
         "\u0007Y\u0004\f=\u0007\u0002^C\u0002\u0004Z@\u000fW2d\u0000>\u0019\\\f>\u00056bm*BF\toe\u000fJR2\u001eCN<v\u001cmM<F\u00041OD\u0012;g\u0013XS>]N\u0011HA\u0002~\u007f5fQ19A)If0Uf(c\u0004M~}+\u007f\u0003(\\f*lY\u001e;n\u000ejq\u0011H\u0003\rFv\u001c?`<LDs8S\u0017Z\u0005\f8\u0000\rQ=J;OV\u0013P\u001am\u0003\u0014#\u0001I4G\f\u0012\u0006IiUl",
         "\u00046!\u001dHL\u00011f\u0013q\u0011C`bS?\u0013\u00176Q>-\u0018!,\u007f\u0003H5\u00052c\u00044-7\u0003s\f\u00000\"\u0007j(?\u0018\u0004sW\f/.\u0002(#\u001b\u001d\u0014?\"f\u0018./3.\u007f\u0003\u0017\b$/E\b\f(\u00140i .7\u000f\f{Y=\u001e7 d]7\u0005\u0012&V\u0010\u001fI\u0011-\"'\u0015)W4dbM\u0018\u00145 \u001dMK\u000e>\u0018[N\u0004U|u\u000b\u0018H\u0017Lx\u0013\u0000IR3g]\u001a\fo",
         "\u0016;P<4*_tK0Q\"Ai(cl5@x\u00142!{\u0015\u0005\u0015c/&P9D.as-8\u0015 <6\u0011iXniK",
         "jKY^%KoL\u001eP\u001c\u0016-\u001d\toBJdi*\u007fU5pl\u0004Y`\rOS\f\u001c^\fg\t\u0007K#\u0014>L\u0001m^7|Z\u0005Sv\"A~\u0001ny\u0012{a8\u001bM\u001cY[%kG\bG\b=\u007f`\u0016eI\u0005d{\u0013}Z\r`f?o\b\u001eK\u007f\u0003cT\u001e]qB1\u000b)\u0019W0l\n\u001e!%Lq\u000bPLu\u001a=I`F}K:V\u0003^$\u000ec1",
         "v[*\u001f\u0013\u0007i\u00150Z.\u0006\u007fN&OUxk\u0016%P\u0016\t&L>B.",
         "Zl\u0018!MW\u0001?\u0001*3_\u0006~\u001d|_mR2A&\r:\u0007|\u0004\u007fO\u0004\u0019c\u000fj3",
         "\u0010\t\u0004>o\nM\u0011\tn\u0017\u000fF\u0013 9g\u0013/T\\do\u000f\u001eS\\9}o",
         "W<-eIC\u0003h8>%\u001b\u0012*<A^Ec[4Ol\fuy(c\u0015;_y\tQ_5AX)eA\u0019\u000fK\u0017X_;Y8d>d\u001bca7F\u001e%f[(e\u001a/Z{5sj\u0006\u00036\u0011;Z7B}/An1\u0002]-~k\u0006Pl0ck<zE\u0019]G0\u000fz\r1F\fo\\e\u0001\u0019\u0012E\u007fm~\u0019A_tU=\u001fNFfd:\u001f\u0013T\u0006l>UD\u000ek<h\u0019\u0006>:o1]\u001e\u000f=olO~",
         "\u0013$\u0016\u001dsPU=S\u001bJJ\u0013$1\u0007\u0015j\u0015}40\u0016u+(\u000b7$p9<\u0002\u0003\u0016`4\u001d\r&8u\u0001\u00066\"\ttQ\u000e\tK&O%+\u0015$(LW&W;\u0015sP\u0006S0\u0017O\fy\u0007<$|3-P\"wW\"?\u0012\bs\u0010&*(7.c\u0012<3\b&F)\u001a\"70V\u0013%\u001ezwOW/\u0003DwR\u001a-l\u0000,J\u0013~\u0000\u001e4\u0012\rA",
         "A\u0012\u0015\u00052yN\u0010_a56\u0002P4P\u000fwL\f\u000f'\u0010UmQ.%,t\u0016S5\u0005\u0010&j.S+neG\u0010\u001fP\u001eYrR>9nv\\0P;\u001e W;-'\u0011T_#\u000f*`d`\u0015(\u0001\u001c]_\u0013\u000e;=jvS7\u0000o~t&/\u000e.hr\u0019\u000b$ocK#\u00118\ntn+nXoj\u0014Y\u0003\b9&ViR\r+c\u0016\u0016R^1h.",
         "\u0000W\u0006Pgb\u0018\u000eC\t\u0000dK\u001a\u00052c;!OU\u0000_J\u0018V\u00036}0]wrSjE<UX\u001ajSWtxZ}k+V\u0003\u0007fE;Op/Rn7p\u0006UY>#\fSW[:6QU/bH7MlQEG(uN\u0017Cm\u0005Uw\u000fEj'\u000et\u0010Zz:S\u0007%I>+_tk9>\u0017\f\u000e\u0006ih[N>\u000bqpZ\u000bA\u0014?j\u001f6",
         "/I\u001d6\u00182/\u001a\u0007= (~Y\u0006(L\u001a*\u001d\\q\u001bM*\u001a\u0016u\u0010 zLZ7 ",
         "Rex_\u001fNWw%ZfVSaxZ\nd\u0007\"&\r\\3\u0007l!\u0003\u0002\bE}rOf",
         "%\u0018m\ff\u001e|Kq]W\u0015#\u001d`-6\r?'h+0\f.\u001fbg5L)\u001fh\u000e'\u00016\u001f\u000f\b=H>D\u007fZ1\u001d'{",
         "K\u001b\u001c\f^\u001a\u0002T\u0007\u0000;\u0017\u0011^\r\u0004_\u0016p_\u0002\b@D\u001cA\u001aP^{",
         "w<mB\u0003;hrw\u0007>!z1|\u0018R\u0013.u%A\u0003D.rlE\u000e)~$ \u0007>",
         "#\u0010x/[T\"\u001052;N*\\d*W|x\u0011<|;O8[y/WD?MzM",
         "/X>X6[{\f+\u0003Z\u0003jN<M=\u001a\n:\u0003N\u0018><?\u0000b`[\u001f89U\u0004\u0017\u001f\u000e9}\u0005\t,\u000e\u001a~$Z*('u\u00106=\u0002}m\"\r),)X&\u0018\u0004\u0002#Eg\u001c\u0000\u001e{\u0007'\\::|c\"+>\u0019|s\u001e\u001d,\u001e#Q4,\u0002\u000b\u001b\u0006\u001f7{]+G7\b7/\u0014<f\n=\u001b~CfY'\u0010F\u0000`V>\u0002w\u0007`\u000b,b&M+[{\u001d9\u00031\u001eF",
         "\u0016\\\u0015\u000e?\u0005\u000f^\u001e[S[\u0019M\u0012U?iK\u000eK\u000bS]\u0018[O@/[\u001bV\u00152",
         "A!\u0019\u0010\u0014\u0004\bn\u0002\u001cq\u0018\u001ce\f\u001d\u0010\u001e\u0006r\u001brLX\u0004r\u001cN\u001d\u0015J'aKN\u0015@/\f\u001b\u0018Y\u0002\u001f]HA\u001d\u001a.ZH\u001c\u000fz",
         "DD#k\u0000s\bXmr{&UC\u007fv\u0017\u0014\u0001\u0007&)@C\u0001\u0000o+K.QV#i{z\u0007O%!\u0016*Q\u0003g\u0011B|H\u0005/|\u0012*\u0004G\u001fm\u0000\u007fBD/!\u001c1[?",
         "N\u0012\u0004}1UP\r\u000fhM\u0000E\n\u0001p,\rYl@zr\u0005MR@g?\u0007\"PG)5\u000b\u0013WGt'k",
         "n\u0012*\t\u0000c?_d\\}:\u007f\u0003\b$,4\u0001\u001228\u001b>3L=\u0004\u001c\"\u001d~\r\u00011%\u000fAh\t\u0000e\u001fd\r\u001819+F,\u001b4\u0014<j-_\u001c#.}l\u0019D 8}e;\u0018\u001a\u0018~\u0016\\&#lR5;\u00172\u0014t%=-\u0006\tJ\u0012\u000f\u001e\r(j3=\u0001\u0004=Q/[B\u0019\u0019N\u0011d\u001b<0Q+TL`<DTY@!>Rh\b\rok/",
         "2-N@]U7*\tNd\bu{\u0016`\u0005)\u00079,z-4\u0003g\u001a\u0006\r\b\u0019*\u0019P=\t\u00155\n]9\u0007d3\ns\u001f\t$:\u0014T_\u0004h(\u001cu+<?j8a<&67&s<\\7:\u0014^\u0003\u001f('Ou\u001d'8(\tP\u0018\u000f\u001a\u000f\nO<-gi\u0011\u000e[\u0013 \u001a=R*P\u00121\u0015?]R)mGR\r\u0004e/w\u0003^]!7F\u0004^\u00003W",
         "y\u0011zCg`0^aO\u0002`9seNme/C\u0002\u001d81:O3\u001a8l(/",
         "&n\u007fREA\u007fey\u0002;^59k9uguyMXTdPuMR\u000by\\LY?yr~pd\u001b_Jv\\4*Dc!eZ<\\x~O8\u0012\u0002Ac+N\taDZ~\u007f\u001e]\u0001}Jz\u001d\u0002YKD<\u0002\u0002JSmO(y\u0000ynK\u0018{pDmI?dx).\\XPF#XMc\u000bV%+g\\\u0002]ip\u0004_\u0001\u000bau5X\u0001Vs\u0015",
         "`\u0018C$Gi;KZ/9a<\nFyUSaM\u001c&98=\r_&F8n\u0017T\u001e\u0007c8I\u001d!Edn\t&",
         "2{;\n3\u000b*\"~ST\ry6fZk55$`o>\u0001;z^w\u0012Y\u0005q~wn\u0018:ZoM>\u0014\f}dMi)\u0005hlh/\u0003\u0013zgXdT/fz\f:\u0011\u001aW\\~\u000b\u0003\tY]T\u0019\"\u001b'Z]41\u001cu;\\>+-xA\r\u00046o{g\u000e-\u0004jtIV:):+}1mW% 3\\=\u0001ib\u0003\u00019Tky<\b2\u00180\u001a",
         "E,\u007f>\u0010\\M+g9)_B)h~RH/n:t\u0013\u0015B>l8Q%\u0016hu>\u0019HF>9|)",
         "!r\")\u001d:rpqh!9\"4s5M\u000brx+o!`uxk2\u0010gu%yR",
         "<\u0014\u0018%QGuU\r!.\u001ai\u0005\u0003\u001dUD\u0018t\u000b\u0013g\r\u000eV\u0017?\u001e:$V6\rT4:w\u00169J\u0018td(\u0004T:\"\u0017[bo\u001a\u0018N\b\u001a\u0015$\u001dt\u00179\u0011.!T\n/a\u0007x\u0019.gQ69R\u0010\u001de0yr\u0012\"`\u0007+C\u000f?`=\u0001j&\u0001L1tU2mM\r\u0014sZ]TG#J\u0016<E\u0014{Gjd\u0011\u000f\u007f\u0019\u00074GC=)Sb^EuD\u00034\u0012\u0007E",
         "Zcre]{E-h `aWnc?\fS\u0003*:dP\u0004\u0003-sbPiS{? `",
         "A4;pqjI3#wHiF1,03~a>='3\u0013\u0012p1px~B&}2H*\u0014?{z%zBs9J",
         "5u&!Yd*;<dd~8x7{\bLl<n!_\u001b5u&!Yd*;<dd",
         "DYWsUvI\u001bD'3)\u0006\u000bL7\u000b\t`nJ\u0012J\u001cgcq%tsn]Q4\u000b\u0013pX\u001f%Pt\u0013ius}6CUsuh<aye\u0000m\u0010\u0011^A#\n\u0016ax\\7S-Ux\u0016\u0013\\utcH%urCXR'\u0002\u0013s[_(T\u001dD\\P\u0003cpz\\@\u0006Trv^HJ_4JEW7Z&\u0017@.s\f<\u0010\u0017C#ZpR'\u0012p\u00034J\u0016\u0015p^&*",
         ",WI2l1qR\u001d3\u000b?+\u000eB#b3\u0012\u0000B3fUpS\u00166kdwSK$\u000b",
         "\u0012Ba^\u001cI\u000fMrHcR\u000bBuN\u001fT\r/0F\u0001Y\u000fJm^\f\tw",
         "\u000e\u007f5\bm*\u000bxr\u0006TwI)h/3~\u001d_n)9/\u000bJkH\u0010PUW0\f\u0005y&{`\u00054I\u001axt&3\\T`|M\b_Zd4\u0006){\u001d}C'3RX?v\u0012\u0018m\u0002bP\u001a?b.z6I:o;}0I$,\u001ekN6?(Y>u\f6`\u0019NT\u001a8c\u0003IRwm-\u0015?<\u001a={Y}\fJ7-\u000bj2J*`\t\u0005",
         "\u0002E!RYL\u001cZ*G%\u0013\u0015v=NY\u0003n\u0007b\u0006]\u0012_\u0000b[Or",
         "bv{-\u001e\u001c6\"nvrD'`m\f>Y5rg9\u0003xW D\u0017\u0014QE\u001cy*\u000be0=S+3xR%@.\u0016\u001eN/O Nl4\u0010>p\u001d}S\u00119\u0002.hM)N0\u0013\u001ch\u00108\u00079P5\bL$3gi<<q\u0010lN7y\",}B\u0002?p5S3t~v;gG+_INMp5;6N\u001ej>\u0003%\fXo0=;\u0013SzL",
         "S2K\r\u001dV^pXY{\t\u0011`[t\u0000W`\u0011Sz2\u001ev3OVK)\\3nd\u0001'B\u0012NP\u001f\u000b\f\u0001pm\u0001)Zr\u0003\u000b:\t`+Ps@7e\u0011OPD=Y1RF4\u0014\u0000|v\u000e\u0004%A7Ht0#\u0001\u0017JK5\u0014S&WV5.y\u000f~h\u0019\"\f0j\u0004\u0018\u001el\u0016\u00024\u0017\u0014].KI\u0012\u0006\u0000+2\rD\u001c\u0007|_]\u0012PEL\u000eX\u0000\u0015\u00053\u000e\u000b\u001a\u001e=",
         "G?\u0015l\u0000\u001fJ}\u00068f@\u0005m)\u001e\u0006gF#&:\\Exq5o\u0005wM\u0006\u000e.ZC\u0013}\u0007\u0012*bs\u001e \b\u001ai\u0019\fPi\u0005\u001c\u0019&#\u0015\u0001fUy1>\u0019JVy61!_m\nQ/,D\u0017$\u0000i\u0018aq?\n7\u001c~e|\u0001\f\n`\u0018%>\f&ys\u001a(\u000e!ao*(U\n]I#\u0015(\u000fO\u0014&l0\u000bKP>\u0016-\u0004XFA",
         "I(\u0011s&~L/V}\u001f#\u000e~ALd}\u007f\u000fIBV4i-Un/\u0003C-t\\e\r]\fTh{!\u0013\u001fjUe\u0003El\u00193^#\u007f5JK$\u001dz\u000fUh \u0017F/H~P>\u001fbl6`\u000f^)RLT\t\u001e\tPsQ>L8MnQ\u0004f\u0011dP}\b\u0013.p<|4s\b\u0018\f/+\u001elK3& R7(5 6\u0018bEevzZR\u00146/>Bc\u00136r,\"",
         "\r3e]zs\u0015m=\u001a\u001d+G#|\u0007C4$6B*D'[>tWC#Tv5\u0014s\u0011VFw,!u\u0007bn-Q\u007f\u000fPdYR,RU_\u0014w\b+Nd\u0019O\u001e7ca\u0006~pRh:,'':WD\u0007\"\u000b\bF:\"Q\u00005^:9BqUeL\u0000o,\u0016Va\u001cX\u001c6fif!\"\u0010v=\u0019!q\n}\u0005_\">Q?h\u000ftr\u0013\u000ff\nws\u0019s`\tz)k"
      };
      q = var31;
      String[] var32 = new String[112];
      var32[1] = "java/lang/Integer";
      var32[2] = "java/lang/Float";
      var32[5] = "java/lang/Boolean";
      var32[23] = "java/lang/Double";
      var32[27] = "java/lang/Long";
      var32[39] = "java/lang/Void";
      r = var32;
   }
}
