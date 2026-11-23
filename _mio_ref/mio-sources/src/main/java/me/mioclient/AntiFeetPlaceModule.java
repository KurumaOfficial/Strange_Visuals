package me.mioclient;

import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;

public class AntiFeetPlaceModule extends Module {
   private static SpeedMineModule m$$vH0N4sPpp0xNNQVSG0hVBUUKblfH3iymaekjeLT1ik499b4ok35NaWKujTUAe0P5oqjrycVTmdGLuP5VXGpQsgNvPFPgJFosd;
   private static MultiTaskModule m$$5bHQIUaiha2iIp4qkBv6fgqEsVhEVOwRgUrkc3BCR3sezXpxWhHrUxnn93mooswKwA7iXugxQs0k1618JQHQ1aZweUPUWYxhc;
   private static AntiCheatModule m$$NknvIcNWFs0pVwDh2QouKj81fTE9fDMsjvVnuv9X63ATET0yeVhGzalATjVzU2AgxiWuGGy5qaiTFhnptwRkkB8vjSpTBTOSB;
   private MioType0042 m$$nCMd0aZbWkWOfuars6o9wi1OogxB5bOuObKkHscuF0jfMP0012cJO4TY9XbrfktXImITpdN18fXnTarMKniqjCZLKWbljVNtU;
   private MioType0042 m$$MexMEMkct87BoxnzDot71CqZxgAbPIADOHwCaQ20Gcv6BOMIiePW0HZydSXEI08gTnUH83p2rxh3VhBSwSz6x3MnFhSYAmWef;
   private MioType0042 m$$mvlElLjEqLtRCO4vZasuCxBnwgE0YOxG8uZ8RDz5vz0N1uHP4bFLMfGlOfMc4O51QUXxQIxJMvO150ahvZ0r3HGHk0IGj9wiU;
   private MioType0042 m$$x3mpv60iRENkrGUBO4IZFOwQnBNQrgvLpIdkCnYcc20gCGFvxMySqEy8EyzJgxoDGkFXepope6phJIoPFKe22OBX09YLhQuJN;
   private MioType0042 m$$9Gtie21fKRkpNjlCWvPMOzXo3Xcwg3kBEOhJEzXW8LJU3fky6PsRsd5bUeMN1ZjGr8pqQCOSXtdRyrsIzKQzmlGnkOMm1D1rr;
   private MioType0042 m$$cab2dBiSfXjppArOonRi7XiwmqrKo29qchjP4qAkjsJ5mCkfdxeojQbyAphhw52tW1mt8JiV7gbIwKa3uQIVxAraRD4fRnbqx;
   private MioType0042 m$$tvEnY3BvD4sqD45qmHClaci3rfsJkg8iaI47FwxyZcZnM6IeKkzyUxomDuZOwMPh0n1vZjTeXsJfNKaEkcmQVoNJKXMo8nHUi;
   private MioType0042 m$$AIawk8PpIZSFJjBnfCMUE4Q3VxVJW9yvh7850RJiyC2Z12jFbDKvaqnADDN1LFOViRaBq2EhaN5LSx1JNJiwZdfnr0ju5EK8c;
   private MioType0042 m$$uQmbBEWZrx66yc3Kfk7HTnZTO6tFE4KV0WRKZ5aaK0XIESyH8B9WxJ7w9S30JkTg8rl0fuqEGrRGfYYLx6DkDGBEBRgoo8tFV;
   private MioType0042 m$$l9h7AzKN90ZgpurBkX5J0iL5ZrEA7Yf3hWxoWQZJrq3mXsjgsHCujgtIKnA8qc0IPScX9ixh7NccjXpK6EkgBCLfp8yYfcIlC;
   private MioType0042 m$$tEyo79SPWJCyXZIbgiQFH12CAl7GfO61wimjPZIOCcaJJ4m2YV3z6jmTQ3A5VFMDAW70xptRlBsa8xrtNrKwypZwujobhFs3S;
   private final MioType0557 m$$h0SdOE7mXtT5fPqyaqnKf8hzuUng9pWnjFlh6wW1lysKtYIvIAWO0yBt2va8HUOcFCQDXhMjF5v0wZtS0c96QVNa4K9IibbcG;
   private static int protectionSeed = 821427354;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AntiFeetPlaceModule() {
      super(
         recoveredText$0(),
         new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(Formatting.RED))
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$1()),
         MioEnum1311.COMBAT
      );
      AntiFeetPlaceModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$h0SdOE7mXtT5fPqyaqnKf8hzuUng9pWnjFlh6wW1lysKtYIvIAWO0yBt2va8HUOcFCQDXhMjF5v0wZtS0c96QVNa4K9IibbcG = new MioType0557();
      MioType0093 var10000 = MioClient.m$$tn3qOUlrze9I3dIhS9u0kEUKL4AARWSwIgvd7I5nJPj8mHtDkL95ygNaabAKESjADPYQELC3zzqiSAO2deulWxG2GQ63v3NsE;
      MioType0093.MioType0095 var3 = new MioType0093.MioType0095(
         this,
         this.m$$tvEnY3BvD4sqD45qmHClaci3rfsJkg8iaI47FwxyZcZnM6IeKkzyUxomDuZOwMPh0n1vZjTeXsJfNKaEkcmQVoNJKXMo8nHUi,
         this.m$$AIawk8PpIZSFJjBnfCMUE4Q3VxVJW9yvh7850RJiyC2Z12jFbDKvaqnADDN1LFOViRaBq2EhaN5LSx1JNJiwZdfnr0ju5EK8c,
         this.m$$uQmbBEWZrx66yc3Kfk7HTnZTO6tFE4KV0WRKZ5aaK0XIESyH8B9WxJ7w9S30JkTg8rl0fuqEGrRGfYYLx6DkDGBEBRgoo8tFV,
         this.m$$tEyo79SPWJCyXZIbgiQFH12CAl7GfO61wimjPZIOCcaJJ4m2YV3z6jmTQ3A5VFMDAW70xptRlBsa8xrtNrKwypZwujobhFs3S,
         () -> {
            boolean var0 = true;
            return var0;
         },
         this.m$$l9h7AzKN90ZgpurBkX5J0iL5ZrEA7Yf3hWxoWQZJrq3mXsjgsHCujgtIKnA8qc0IPScX9ixh7NccjXpK6EkgBCLfp8yYfcIlC,
         450
      );
      MioType0093 var2 = var10000;
      var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3);
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = -100)
   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0516 var1) {
      int var3 = 216536608;
      AntiFeetPlaceModule var2 = this;
      var2.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var3);
   }

   private void m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(int var1) {
      int var8 = ((-1722320408 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-1722320408 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ 821427371;
      AntiFeetPlaceModule var7 = this;
      if (!var7.m$$NNQMUKHGam3GXC1pv6uFm2rUwxa18bZxY0m0B8e2Nvo2zLcgNtIwGXFMNLxOTfZQ1Qmy00ow5QUhwHC4cSmEci1MJuTuewXT6(var8)) {
         SpeedMineModule var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
         int var9 = (666759908 ^ var1 << 3) + 3208700 ^ var1;
         int var11 = Integer.reverse(var9) - protectionSeed;
         SpeedMineModule var10 = var10000;
         BlockPos var45;
         if (var10.m$$1R9WejmiNHGK0HLtf02SlH4LO5B6waqy9FKT3XP6dzQ6RF2qZKNIFyBiC8vFtNhDOyrhRexP2Qi7lRGIgvzTxmM7qmBwQRfHJ(var11) != null) {
            var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
            int var12 = (666759908 ^ var1 << 3) + 3208700 ^ var1;
            int var14 = Integer.reverse(var12) - protectionSeed;
            SpeedMineModule var13 = var10000;
            var45 = var13.m$$1R9WejmiNHGK0HLtf02SlH4LO5B6waqy9FKT3XP6dzQ6RF2qZKNIFyBiC8vFtNhDOyrhRexP2Qi7lRGIgvzTxmM7qmBwQRfHJ(var14);
         } else {
            var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
            int var15 = -1211595701;
            int var10001 = (Integer.reverseBytes(var15) ^ var1 - 37) + 43 << 16;
            int var16 = -1211595701;
            int var17 = (var10001 | (Integer.reverseBytes(var16) ^ var1 - 37) + 43 >>> 16) ^ 821427395;
            int var19 = Integer.reverse(var17) - 37;
            SpeedMineModule var18 = var10000;
            var45 = var18.m$$EYqaHxD2cVxaJKtYjW0A5SaIvUIMiFyVYl5WbxMRgDKWxKn4nroK0uDgrzoWRANqRjcN3GrK2tWsgFmEUyQk39moHG1C6gz5r(var19);
         }

         BlockPos var2 = var45;
         Box var3 = new Box(var2);
         BlockPos var21 = var2;
         AntiFeetPlaceModule var20 = this;
         if (!var20.m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt(var21)) {
            int var23 = (1595531749 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 0;
            BlockPos var22 = var2;
            if (!MioType1431.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(var22, var23)) {
               boolean var26 = true;
               boolean var25 = true;
               Box var24 = var3;
               if (!MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var24, var25, var26)) {
                  BlockPos var27 = var2;
                  BlockPos var47 = var27.down();
                  int var29 = (
                        (((911660812 ^ protectionSeed + var1) >>> 7 | (911660812 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                           | (((911660812 ^ protectionSeed + var1) >>> 7 | (911660812 ^ protectionSeed + var1) << 25) ^ var1) << 29
                     )
                     ^ protectionSeed;
                  BlockPos var28 = var47;
                  if (!MioType1312.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(var28, var29)) {
                     return;
                  }

                  int var30 = ((-466211775 + var1 >>> 5 | -466211775 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
                  boolean var48 = MioType1431.m$$zUMv5mA17JHEo2bLdYT2GSRa8k0uhBl7lYN2moqhQhAd3dK0LKdexBZCkXYl3YEyxFoxSQGARMEiTP3hSn2xaobL3cSzyVvHl(var30);
                  MioType0042 var31 = this.m$$x3mpv60iRENkrGUBO4IZFOwQnBNQrgvLpIdkCnYcc20gCGFvxMySqEy8EyzJgxoDGkFXepope6phJIoPFKe22OBX09YLhQuJN;
                  Boolean var32 = (Boolean)var31.getValue();
                  boolean var35 = var32;
                  boolean var34 = var48;
                  BlockPos var33 = var2;
                  Direction var4 = MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                     var33, var34, var35
                  );
                  if (var4 == null) {
                     MioType0042 var36 = this.m$$mvlElLjEqLtRCO4vZasuCxBnwgE0YOxG8uZ8RDz5vz0N1uHP4bFLMfGlOfMc4O51QUXxQIxJMvO150ahvZ0r3HGHk0IGj9wiU;
                     Boolean var37 = (Boolean)var36.getValue();
                     if (!var37) {
                        return;
                     }
                  }

                  int var38 = (1517428458 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 0;
                  int var5 = MioType1253.m$$iJ3keIJPFMSwQY3nHndeUnfkrB0lyN1xkQCzF23cDor7WVazbedxUdP2f0JCNFz6BiuVeRFJz2EMQU10MeSs3AQvrhT7h0ruX(var38);
                  int var40 = 1328467488 - (-821427355 | var1) ^ var1 >>> 1;
                  AntiFeetPlaceModule var39 = this;
                  MioType1253.MioType1254 var6 = var39.m$$URz94mMgE29lerXo1U2bYEM4mM8VguCqWbZ5033256aELJtx1MeElqVmQbA87rFiEsjnP7YLyNTqBV6JHzR03Etny3EM1TwFR(
                     var40
                  );
                  Runnable var43 = () -> {
                     boolean var4x = false;
                     MioType1253.MioType1254 var6x = var6;
                     Hand var5x = var6x.c();
                     int var8x = -1014201358;
                     AntiFeetPlaceModule var7x = this;
                     if (var7x.m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(var8x)) {
                        AntiCheatModule var10000x = (AntiCheatModule)NativeBridge.module(AntiCheatModule.class);
                        int var10x = -624793359;
                        AntiCheatModule var9x = var10000x;
                        if (!var9x.m$$HOe9QSdvFlrCY0xlzu9Vulbj8QYGUaioq8C0jtFcmQ2QOPGOKiaI3R4Ljqp3E0bPN4JlOb0xVHIli9B9uPH0jVNNnkEJrtb0t(var10x)) {
                           int var11x = 711019043;
                           MioType1000.m$$p7eYc2pLpP9ZQhtg1T3K2MtmeVdFhcNWaefipc9eLXXBFRjUjFqzXDiWg8cf4qa668gHbpTO3ymSmX5ZuOESHUNtuMrENWICS(var11x);
                           int var13x = 235895651;
                           Hand var12x = var5x;
                           var5x = MioType0342.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
                              var12x, var13x
                           );
                           var4x = true;
                        }
                     }

                     Hand var17x = var5x;
                     Direction var16x = var4;
                     BlockPos var15x = var2;
                     AntiFeetPlaceModule var14x = this;
                     var14x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var15x, var16x, var17x);
                     if (var4x) {
                        int var18x = 711019043;
                        MioType1000.m$$p7eYc2pLpP9ZQhtg1T3K2MtmeVdFhcNWaefipc9eLXXBFRjUjFqzXDiWg8cf4qa668gHbpTO3ymSmX5ZuOESHUNtuMrENWICS(var18x);
                     }
                  };
                  MioType1253.MioType1254 var42 = var6;
                  int var41 = var5;
                  MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var41, var42, var43);
                  return;
               }
            }
         }
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(BlockPos var1, Direction var2, Hand var3) {
      int var5 = -1036018400;
      MioType0557 var4 = this.m$$h0SdOE7mXtT5fPqyaqnKf8hzuUng9pWnjFlh6wW1lysKtYIvIAWO0yBt2va8HUOcFCQDXhMjF5v0wZtS0c96QVNa4K9IibbcG;
      var4.reset(var5);
      MioType0042 var6 = this.m$$mvlElLjEqLtRCO4vZasuCxBnwgE0YOxG8uZ8RDz5vz0N1uHP4bFLMfGlOfMc4O51QUXxQIxJMvO150ahvZ0r3HGHk0IGj9wiU;
      Boolean var7 = (Boolean)var6.getValue();
      boolean var10003 = var7;
      int var13 = 520718947;
      Hand var12 = var3;
      boolean var11 = var10003;
      Direction var10 = var2;
      Object var9 = null;
      BlockPos var8 = var1;
      MioType1431.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
         var8, (Vec3d)var9, var10, var11, var12, var13
      );
      MioEnum0366 var16 = MioEnum0366.INTERACT;
      Hand var15 = Hand.MAIN_HAND;
      MioType0038 var14 = MioClient.m$$WJo1vFFRvBQTIDoD76lwq8JRi5CHAWFdHVJvIvHeGOKP5Yfm4h4pNyd27yRnYaVNWBEE3Eqo5LqmVdrtouUBe65tMLW7j0WMQ;
      var14.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var15, var16);
      MioType0042 var17 = this.m$$cab2dBiSfXjppArOonRi7XiwmqrKo29qchjP4qAkjsJ5mCkfdxeojQbyAphhw52tW1mt8JiV7gbIwKa3uQIVxAraRD4fRnbqx;
      Boolean var18 = (Boolean)var17.getValue();
      if (var18) {
         BlockPos var21 = var1;
         AntiFeetPlaceModule var20 = this;
         MioType0093 var19 = MioClient.m$$tn3qOUlrze9I3dIhS9u0kEUKL4AARWSwIgvd7I5nJPj8mHtDkL95ygNaabAKESjADPYQELC3zzqiSAO2deulWxG2GQ63v3NsE;
         var19.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var20, var21);
      }

      MioType0042 var22 = this.m$$9Gtie21fKRkpNjlCWvPMOzXo3Xcwg3kBEOhJEzXW8LJU3fky6PsRsd5bUeMN1ZjGr8pqQCOSXtdRyrsIzKQzmlGnkOMm1D1rr;
      Boolean var23 = (Boolean)var22.getValue();
      if (var23) {
         int var25 = -1014201358;
         AntiFeetPlaceModule var24 = this;
         if (!var24.m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(var25)) {
            MioType0626 var10000 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
            int var27 = 738368793;
            BlockPos var26 = var1;
            float[] var10001 = MioType0626.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(var26, var27);
            short var30 = 350;
            float[] var29 = var10001;
            MioType0626 var28 = var10000;
            var28.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var29, var30);
         }
      }
   }

   private MioType1253.MioType1254 m$$URz94mMgE29lerXo1U2bYEM4mM8VguCqWbZ5033256aELJtx1MeElqVmQbA87rFiEsjnP7YLyNTqBV6JHzR03Etny3EM1TwFR(int var1) {
      MioType0042 var4 = this.m$$nCMd0aZbWkWOfuars6o9wi1OogxB5bOuObKkHscuF0jfMP0012cJO4TY9XbrfktXImITpdN18fXnTarMKniqjCZLKWbljVNtU;
      AntiFeetPlaceModule.MioEnum1085 var2 = (AntiFeetPlaceModule.MioEnum1085)var4.getValue();
      Predicate var10000 = var2.m$$i3JkrlkMtyicxMpoOF4azD8wsYtRqWclxjI69JnnDsWaHYRfL2TSqbXPREiw1ih0rm4sTapp4DYrXKnqxykKB6DGDoJWp7Mpz;
      int var5 = ((-2043303273 + (protectionSeed - var1) >>> 6 | -2043303273 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
      int var7 = Integer.reverseBytes(var5) ^ protectionSeed;
      Predicate var6 = var10000;
      int var3 = MioType1253.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var6, var7);
      int var9 = (1824286189 ^ var1 >>> 4) - 1009257876 ^ protectionSeed & var1;
      AntiFeetPlaceModule var8 = this;
      if (var8.m$$L1aGy8gn23rowBMDrpMRGkuhUlkMXRuAAOZgaRpq0r6yg0I8Q0GnaJz0SGmVmfjFSPGTCs458UZV9hhKsggNv6PTnH99N63sP(var9)) {
         int var10 = (1517428455 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 0;
         return new MioType1253.MioType1254(
            MioType1253.m$$iJ3keIJPFMSwQY3nHndeUnfkrB0lyN1xkQCzF23cDor7WVazbedxUdP2f0JCNFz6BiuVeRFJz2EMQU10MeSs3AQvrhT7h0ruX(var10), true, Hand.OFF_HAND
         );
      }

      if (var3 == MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD) {
         int var10001 = ((275447045 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (275447045 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ 821427371;
         int var13 = ((1202680340 + var1 >>> 15 | 1202680340 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
         int var12 = var10001;
         MioType0948 var11 = MioClient.m$$4Qdsuca4hnM7NambPA6kfZdU4UfRfMCBOnFwQJn5rRbIAkE852xRDpcm0fSroCQF2kfV0cQeRQQD0ToLpa1fYY02LJpsG6VE7;
         if (!var11.m$$uDOZLWXwsG672kb7sUIk4Qh2qzHAQ6bhBkwirUIafQWRSWp3OLkAQlI9JYEcOgKWPhGOLx7hVcTAtdF9X2ZQqvKCbcF9u5ZYV(var12, var13)) {
            boolean var15 = true;
            Predicate var14 = var2.m$$i3JkrlkMtyicxMpoOF4azD8wsYtRqWclxjI69JnnDsWaHYRfL2TSqbXPREiw1ih0rm4sTapp4DYrXKnqxykKB6DGDoJWp7Mpz;
            return new MioType1253.MioType1254(
               MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var14, var15),
               false,
               Hand.MAIN_HAND
            );
         }
      }

      return new MioType1253.MioType1254(var3, true, Hand.MAIN_HAND);
   }

   private boolean m$$L1aGy8gn23rowBMDrpMRGkuhUlkMXRuAAOZgaRpq0r6yg0I8Q0GnaJz0SGmVmfjFSPGTCs458UZV9hhKsggNv6PTnH99N63sP(int var1) {
      MioType0042 var2 = this.m$$nCMd0aZbWkWOfuars6o9wi1OogxB5bOuObKkHscuF0jfMP0012cJO4TY9XbrfktXImITpdN18fXnTarMKniqjCZLKWbljVNtU;
      Predicate var10000 = ((AntiFeetPlaceModule.MioEnum1085)var2.getValue()).m$$i3JkrlkMtyicxMpoOF4azD8wsYtRqWclxjI69JnnDsWaHYRfL2TSqbXPREiw1ih0rm4sTapp4DYrXKnqxykKB6DGDoJWp7Mpz;
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var5 = ((LivingEntity)var3).getOffHandStack();
      Predicate var4 = var10000;
      return var4.test(var5);
   }

   private boolean m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(int var1) {
      return false;
   }

   private boolean m$$rVzl1xTEwg4n3bN60uXYvq4oA038pJGqLvD07WwAElqIBJ9rweiXxnKjiq8QT3ms7eJlM4gWkojRdgvd1kQEPR62D0Y9wOiVt(BlockPos var1) {
      ClientWorld var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      List var9 = var8.getPlayers();
      Iterator var2 = var9.iterator();

      while (true) {
         Iterator var10 = var2;
         if (!var10.hasNext()) {
            return true;
         }

         Iterator var11 = var2;
         AbstractClientPlayerEntity var3 = (AbstractClientPlayerEntity)var11.next();
         if (var3 != m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player) {
            AbstractClientPlayerEntity var13 = var3;
            MioType0973 var12 = MioClient.m$$Y3EygfAaXTXFKdEOwHBOnjsDo73o4zecfNgv1fSrHum3HixVVfBceiK9sZAFpArjMVxwcptRIv5E3CRP3luwwTLhSivhslFDX;
            if (!var12.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA((PlayerEntity)var13)) {
               AbstractClientPlayerEntity var14 = var3;
               if (!((LivingEntity)var14).isDead()) {
                  AbstractClientPlayerEntity var15 = var3;
                  if (((LivingEntity)var15).isAlive()) {
                     BlockPos var16 = var1;
                     double var10001 = ((Vec3i)var16).getX();
                     BlockPos var17 = var1;
                     double var10002 = ((Vec3i)var17).getY();
                     BlockPos var18 = var1;
                     double var24 = ((Vec3i)var18).getZ();
                     double var22 = var10002;
                     double var20 = var10001;
                     AbstractClientPlayerEntity var19 = var3;
                     double var10000 = ((Entity)var19).squaredDistanceTo(var20, var22, var24);
                     long var26 = 4630263366890291200L;
                     if (!(var10000 > 36.0)) {
                        int var29 = 369094740;
                        AbstractClientPlayerEntity var28 = var3;
                        if (MioType0342.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(
                           (LivingEntity)var28, var29
                        )) {
                           int var31 = -1432481553;
                           AbstractClientPlayerEntity var30 = var3;
                           Set var4 = MioType0342.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
                              (LivingEntity)var30, var31
                           );
                           BlockPos var33 = var1;
                           Set var32 = var4;
                           if (var32.contains(var33)) {
                              boolean var5 = true;
                              AbstractClientPlayerEntity var34 = var3;
                              Set var35 = MioType0342.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(
                                 (LivingEntity)var34
                              );
                              Iterator var6 = var35.iterator();

                              while (true) {
                                 Iterator var36 = var6;
                                 if (!var36.hasNext()) {
                                    break;
                                 }

                                 Iterator var37 = var6;
                                 BlockPos var7 = (BlockPos)var37.next();
                                 BlockPos var39 = var7;
                                 ClientWorld var38 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
                                 BlockState var40 = ((World)var38).getBlockState(var39);
                                 if (((AbstractBlockState)var40).isAir()) {
                                    BlockPos var42 = var1;
                                    BlockPos var41 = var7;
                                    if (((Vec3i)var41).getManhattanDistance((Vec3i)var42) == 1) {
                                       var5 = false;
                                       break;
                                    }
                                 }
                              }

                              if (!var5) {
                                 return false;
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

   private boolean m$$NNQMUKHGam3GXC1pv6uFm2rUwxa18bZxY0m0B8e2Nvo2zLcgNtIwGXFMNLxOTfZQ1Qmy00ow5QUhwHC4cSmEci1MJuTuewXT6(int var1) {
      SpeedMineModule var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      int var4 = (((1674548162 ^ var1 + 18) + 16 >>> 16 | (1674548162 ^ var1 + 18) + 16 << 16) ^ protectionSeed) - 18;
      SpeedMineModule var3 = var10000;
      BlockPos var32;
      if (var3.m$$1R9WejmiNHGK0HLtf02SlH4LO5B6waqy9FKT3XP6dzQ6RF2qZKNIFyBiC8vFtNhDOyrhRexP2Qi7lRGIgvzTxmM7qmBwQRfHJ(var4) != null) {
         var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
         int var6 = (int)(-771352470L ^ var1 >>> 8);
         SpeedMineModule var5 = var10000;
         var32 = var5.m$$1R9WejmiNHGK0HLtf02SlH4LO5B6waqy9FKT3XP6dzQ6RF2qZKNIFyBiC8vFtNhDOyrhRexP2Qi7lRGIgvzTxmM7qmBwQRfHJ(var6);
      } else {
         var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
         int var7 = (136925823 ^ var1 << 3) + 3208700 ^ var1;
         int var9 = Integer.reverse(var7) - protectionSeed;
         SpeedMineModule var8 = var10000;
         var32 = var8.m$$EYqaHxD2cVxaJKtYjW0A5SaIvUIMiFyVYl5WbxMRgDKWxKn4nroK0uDgrzoWRANqRjcN3GrK2tWsgFmEUyQk39moHG1C6gz5r(var9);
      }

      BlockPos var2 = var32;
      SpeedMineModule var10 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
      if (var10.isToggled() && var2 != null) {
         var10000 = (SpeedMineModule)NativeBridge.module(SpeedMineModule.class);
         int var12 = (-969287142 ^ var1 >>> 4) - 1009257876 ^ protectionSeed & var1;
         SpeedMineModule var11 = var10000;
         double var35 = var11.m$$sYrWZGkNLs1JUgSaY24hhpaeOrOwtSp5HIZVoO7EtKGTUj3bwmw0lV5wlw5gKjSgWnEdoFEwXOB2wzD1BUQLMmOY4ig4z7Lsf(var12);
         long var13 = 4606732058837280358L;
         if (var35 < 0.95) {
            BlockPos var15 = var2;
            if (!MioType1312.m$$qsildOieJvMDLulxdBLfQOZ85XBJqZBbdVpIo86TDCovsHuVDFF9RlVMDS2VCVjzPkSkE5phL4ZotJf1DSvLFYHBNuIXbgjba(var15)) {
               return true;
            }
         }

         MultiTaskModule var36 = (MultiTaskModule)NativeBridge.module(MultiTaskModule.class);
         AntiFeetPlaceModule var17 = this;
         MultiTaskModule var16 = var36;
         if (var16.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var17)) {
            return true;
         }

         MioType0557 var37 = this.m$$h0SdOE7mXtT5fPqyaqnKf8hzuUng9pWnjFlh6wW1lysKtYIvIAWO0yBt2va8HUOcFCQDXhMjF5v0wZtS0c96QVNa4K9IibbcG;
         MioType0042 var18 = this.m$$MexMEMkct87BoxnzDot71CqZxgAbPIADOHwCaQ20Gcv6BOMIiePW0HZydSXEI08gTnUH83p2rxh3VhBSwSz6x3MnFhSYAmWef;
         Integer var19 = (Integer)var18.getValue();
         long var10001 = var19.intValue();
         int var20 = -1096891044;
         int var10002 = (Integer.reverseBytes(var20) ^ var1 - 37) + 43 << 16;
         int var21 = -1096891044;
         int var22 = (var10002 | (Integer.reverseBytes(var21) ^ var1 - 37) + 43 >>> 16) ^ 821427395;
         int var26 = Integer.reverse(var22) - 37;
         long var24 = var10001;
         MioType0557 var23 = var37;
         if (!var23.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var24, var26)) {
            return true;
         }

         int var27 = (916152559 ^ var1 >>> 4) - 1009257876 ^ protectionSeed & var1;
         if (MioType1431.m$$6nzajOCqGH5wOdNjVV06fhcELsJnULNjwu6IUzH9Q5qCLD0psJwPKSCF76Aww8NOSDFYq0bzgGE0iV3AVhiUQdLZTzMiG5Qad(var27)) {
            int var28 = (143929777 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
            if (!MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var28)) {
               int var29 = (2094185804 + (var1 & 3) ^ 0) - (var1 & 65536) ^ 0;
               if (!OffhandModule.m$$NNQMUKHGam3GXC1pv6uFm2rUwxa18bZxY0m0B8e2Nvo2zLcgNtIwGXFMNLxOTfZQ1Qmy00ow5QUhwHC4cSmEci1MJuTuewXT6(var29)) {
                  int var30 = (((1057628887 ^ var1 + 13) + 16 >>> 16 | (1057628887 ^ var1 + 13) + 16 << 16) ^ protectionSeed) - 13;
                  if (!SpeedMineModule.m$$I83SmjFEQ0MjxuGnW8O1cPhNPZWu44Jh8o6I5iz4VNPACCSP854G3PIogo7r6xupI45REGMMe8wkj5beZSDoO37x7YSLtKeib(var30)) {
                     return false;
                  }
               }

               return true;
            }
         }

         return true;
      } else {
         return true;
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "\u00e9\u0080\u008aIf\u00c0\u00a5Sn\u009a\u008c\u001f4\u00fc\u0004\u00b7\u00afK\u00b9\u00f6rr\u0004\u00e2N\u00ec.\u00b8&l\u0085B\r\u00a19|f\r%\u008e\u00d5\u009cW\u00bf0\u00f3\u0002U\u0005s\u0099\u0016\u00bb&)>n\u009aow\u0085\u00cd3],L\bJ\u00ebP9c\u009bZ\u00daj\u0014\u00a4\u00cc\u00c0\u00c5\u0003\u0015\u00e4#\u0016EA\fc%\u009b \u00cd\u00c5\u0015\u00f2\n\u009f`\u00b8\u0089\u00f0",
         "\u00970\u00ef\u00ccA\u00b8\u00c3\u00aa\u00e1\u00c3\u0007\u00fa\u00c8"
      };
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -7586521483552934196L,
         -5618754409691127480L,
         4190506019269092517L,
         -594306724023932116L,
         7238370660592978128L,
         159952613656956045L,
         5544734700168867595L,
         -869716431613221933L,
         4042443970860756821L,
         -6591894950003449730L,
         757113089080035527L,
         6913572130130239027L,
         39573547566115563L,
         -3084770871321593584L,
         2168075661868269725L,
         2143079017538887820L,
         1958817788441493306L,
         -4891373963676248401L,
         4848452659037930594L,
         -6281327732847686497L,
         1517531847516289896L,
         525903300269415127L,
         4824664394703506439L,
         4155003841026655365L,
         7563312624839424875L,
         6218180753555252988L,
         -641619930608701622L,
         -3551556737922497684L,
         2975046481194471407L,
         4564876351490754570L,
         6305883726729612690L,
         -3745040289289544446L,
         3595233780149594718L,
         -1345059629023277524L,
         6483522710433368413L,
         2889593157542728922L,
         -3620860263940342058L,
         -4134236073320722513L,
         2309733278010491987L,
         -5223521002261513825L,
         -8843907337416159536L,
         -4634839710231658739L,
         -7158145175383626414L,
         9138252825055550122L,
         1883522041944086719L,
         -1485374361090921743L,
         7219384005248473513L,
         7904906746138072753L,
         5303442619955835241L,
         -1373609406514683155L,
         3380463132440739480L,
         -7869029815857658382L,
         -2772768248598856282L,
         7897950155359430731L,
         -1565953935036039015L,
         7740154274100263318L,
         2452706624680599600L,
         -7379533196054182650L,
         4433285659102451801L,
         2004169327676006095L,
         133545324431265060L,
         -6563147887739572025L,
         -2410579826055165085L,
         -1268807539673213068L,
         -892290659186957297L,
         397976926474363L,
         -3719807856857822795L,
         -6503719114792739307L,
         8416047963548125873L,
         -7049720684659058809L,
         -3483092435149395777L,
         5237689712096345646L,
         7953372391672489393L,
         1586118990642759350L,
         5238772111642231858L,
         -5164981834508807140L,
         -8895631607875018869L,
         714804784516738889L,
         -2421064245764494918L,
         6467735555734102014L,
         -3744253043596855440L,
         2540537089200908136L,
         2313692788592316481L,
         -3031743612278666899L,
         3429254296611487272L,
         -6458174633528409044L,
         -5550104762379728173L,
         1012404394601889358L,
         7589694564500198934L,
         -3658553680942708197L,
         2155511392819091529L,
         -3188984936945291468L,
         2440312246078629998L,
         8921648901470525419L,
         7797852892246942981L,
         -5965391307372281519L,
         5072503927783196010L,
         2192037374518676604L,
         -1307707674371879312L,
         3154144929314181806L,
         8117731323967763348L,
         -6367198955062093602L,
         -4131246493921123613L,
         -2656397650936788275L
      };
      g = var2;
      Integer[] var3 = new Integer[104];
      h = var3;
      long[] var4 = new long[]{
         4767043392650429261L,
         3246230822480336709L,
         7986835415401441219L,
         532540929022799901L,
         3258160799876701805L,
         6032251782383527266L,
         2947553271922066421L,
         8818237903040919088L,
         3214715405548496300L,
         3541018434720007153L
      };
      i = var4;
      Long[] var5 = new Long[10];
      j = var5;
      Object[] var6 = new Object[]{
         "6Gg\u000eh1=HvA\u000423Jt\u000e(",
         boolean.class,
         "\u0019ck\u0016\u0003.\u0012lzYd,\u0007gz\u0012_",
         int.class,
         "^'\\48\u0005P.\u001b<?\u001e\u001d/V}\u0012&g\u0004\u0003mi=Q\b\u001a,b\t{\u00120\t\t,B\u0004\u000bk#<\u00042\u0015\u0012\u001b[U\u0017\n\u000e\u001f\u0006Js\u001f5\u0005?b\u00015\u0015=3i:F:\"ZU;\u000b\u000f5!e\u0014\u0006*b-J74\u0013\u0018\u001dE&\u0019\t\u0006\u0019}\b\u0016=\"#\u007f#\u0006j\t\u0006V\u0017\ni`",
         ")y<'\u0019L'p{/\u001eWjq6n%\u0017qSd\u00181q\u0002jV(\n\u0015&F[\r\u0007z0XB+\u001bgw}\u007f0\"Mst&\u000b\u0011\u0016'nv\b\u001aw\u0013L$!\u0000E)*~)\u0012Op.j{(z\b-f\u00034Nv[Y\u001fG{\u0016Z#.\bK=VU\u0007EW+}V{?z1P|\r ",
         float.class,
         "\ff9\u000fwP\u0002o~\u0007pKOn3F|f&1v\u0014v{PR`4o\r\u0005D_;Kx\u0017M.\u0013Ly\u000b:D\u0006K]0EN..Y\u001bi%\u0018zP\u0005IB\u0018Oi33u-XV\u000ffe\u000f\u007f[\u0010lE$IVTtR\u0015/\b'mS\u000e*y94N\rN|\u0010WA\u0013]\u000e\u00186]-g",
         "!=l\u0016\r+!={J\u0001$;v{T\u00011<\u0007*\u000bSz",
         "\u0010/i>GZ\u001e&.6@AS'cwE^:yv&dZO%u gY\u0019\u0003)?@S0%\n\u0006faE&\f\u001b\u0016s\n+\u0016\u0018BvE:\u000feeY\u0007\u0003\r\u0010l^0\f4jzD\b9\t5h\\\u001b|.9yoK<*%Y[\u0005#\u0006>_[';)\u001b}{\u001f~6*]b/\"&\u0000i",
         "\u0003=ptGx\r47|@c@5z=oG]i\u001c_Fu<`\u0010\\\u001et\u0000\u000f'q@$\u001ba*Uyt\"4<KJ{[0\u0015/TY\u00004:a\u001aC-7<k\u001b!%7&}@|&\u0015\u0010K@bVm/~d\"\r\u0013iI\u001b'\u001f\u000biSmgV\u00191X|d6,3ZK#Y4fOv",
         "An$/\u0012EJa5`xF^m>+",
         long.class,
         double.class,
         ":L;T^v4E|\\YmyD1\u001d}A\u001anG}cT6`qn\u0003n!}`cmjcxpn\u000fH\u0003N_N|l5Yb\boo4Zb`\u0005Z?\u001bS\u007fAX1QRxD\u007f\u0016^#\u000fu[\u000e`aK\u0004!#cLPVP\u001c|@}uV\u0013pTWbs\u001dMbl\u0001Z\u0013\u001b'Iy",
         " 5\u0002\u0002p;.<E\nw c=\bK)\u0003\u0003\nX5*5\b:\u0015\u0018*m\u007fbD\u0004U.' x!O;~\u0015d(Q$?7_!j=4\u001d`\fp\u0019\u0017 G\u001aC:u8\u001c\u001c-<\t<\u001e>x\u00019\u0004j[X?\u00023H\u001f_f\u0017\u0003t*A\u0004\u0004\b\u0015)P\u001f\u0002h\u001a\bh, ?K&}",
         "\u0012\u001c=B\\\u000f\u0019\u0013,\r=\u0001\u0012\u0018(W",
         "\u001b\u0017Rv;c\u0015\u001e\u0015~<xX\u001fX?\u0002O\u0004\u00046O7O>G\u001fu??8!\u0017*\u0013^!\u0001?h\u001bm\u0003\u0004:q$U=\"\u0017R;c\f\u0001\u0016q\u001bX$7\u0012k\"\u007f\u001e\"LK>_\f\"$R$F\u0012:%B\u001dx\u000f:KX\u0015A\u0000\u001e\u0019X\u0004UEA\u0015P\u001de1$K,\u0002\u007f!<3pd",
         "C\u0001\u0001>q+M\bF6v0\u0000\t\u000bww3V\u0013\u0017c*\u001eE,\\=]4V\bY+,6Z\\L\u0010V\u000bT%j\u001al\u0001M\bI*a&l\u0006wdquM\u000b@9{*_TB\u0016Zu\u001c\tn?\\*\u001f\u000figS%~\nZ j3a,m\u0011s\u000eO1\u001f'*\f\u001f]]6b\u0013V\u001eD\u001fk",
         "\u000b\u0013\u0016gx`\u0005\u001aQo\u007f{H\u001b\u001c.E7\u00121iE}aW?\niK}17Olkh\u0014\u001d\u0000c^DP!\u0001~Y[?\u0007q\u007fB@\u00111vYK]\r7\u0001@Ic!\ft^Bm_\u0001W8uv\u001e$[s\"y57PyT7\b\u0010@LT~\u0004\u001dnh}?5:\u000blAa7\u0007SSE",
         "k'k\u0007\u0016'e.,\u000f\u0011<(/aN\u001c9E\u0010\u000f\u001f\u0019\u0006k\u0001 \u0001M\u000e>\u0010p\u001e\u0018\u001d3\u0006\u001f\u001cH*O8\u0014-\f#j\u0011r .\u000f6\u0004*\u0007\u001c*O\u0015<\u00066>cw*>0+cp|!\u0019\u00035\u0001\t\u000f\f\fo\u0013q+5:1\u000e\u0000%\u001e?N2\u000e\u0001,:Bw\n\"5\rup3?\u001e",
         "\u001fmQ(\u000eC\u001fmFt\u0002L\u0005&Fj\u0002Y\u0002W\u00175V\u001a",
         "d.35?8d.$i37~e$w3\"y\u0014v)di",
         void.class,
         "ks\u0010\u001d\u000b\u0018ezW\u0015\f\u0003({\u001aT\u000b=5}[9('@[m\u00073.5xv\u001e\u0006\u0012SxX\u001b\u001056zG>S\u000fmG}\n$E5uz\u001f\u0010@Q@_\n\u0000\u0012bnk\u00142E`&t3,1| |\u0019\u0017!cDx:\u0018EC[o%SGKsm\u0003Q6W`L\u00186@n&L\u0005:Sk2\u001a$*.eL\u000b\u001e6\u0019o~U\u0011\n\u001esPg!\u000f3tBXD\u0007\u00024R}!\u00163hf_\u0000\u00156Eqs\u0001Q\u001ercd@\u0017FqudI5\u001aKUg:R$r!K\u00195\u0015cYm\t3/WDS>\u0001\u001c\\es\u001f3\u0003UpH\u0003U@HTW=",
         "y%yFH`w,>NO{:-s\u000f{W\\\u0013\u0002XS:X\f%\u001d{cE\u00129\u001ctKN\u0001!\u0018WgN9\u0016X\u0011H^t\u0013Rflr7\u0010RE_a\foqpUN\u000eom\u0012Y,\t\u0007\u0018\u0012Mn6n@bWS\u0014\u0006H\u0013Uf\u000e\u000fBB\u007fm\u001a\u0010OExY06ZK\u007fZ\u0006;Fx",
         "\tb)Bzf\tb>\u001evi\u0013)>\u0000v|\u0014Xl_'6",
         "\u0011h2J/b\u000f`(\u0005Rr\u000f",
         "bvj|z\fbv} v\u0003x=}>v\u0016\u007fL)f%",
         "\u001d+)D1\u0003\u0003#3\u000bV\u0002\u00128>Qp\u0004",
         "\u0018WQ?\u0007\u0011\u0018WFc\u000b\u001e\u0002\u001cF}\u000b\u000b\u0005m\u0017'RH",
         "F!d\t\u000e\nH(#\u0001\t\u0011\u0005)n@>Sr}\t#QSI\u0010{&QVM)\u0000\u0001\n\bc\u0017:\b-/`%%\f^=G#+P-(\u001b5\u0000+\u0005\t[6!25.F\u001e:\u0010\b4b\u0010>,\u0005\u0004]\u000e\u001b6\u001d\u0006Z3\u000f7\u000e5H\u0010\u000261UAp\t1RV^\u0007y\u001e\u001f'\u001ep\u000f\u001e&",
         "q\u001c\u000b\u001f\u0011lq\u001c\u001cC\u001dckW\u001c]\u001dvl&N\u0007I2",
         ")\":-\u0016e)\"-q\u001aj3i-o\u001a\u007f4\u0018x0C",
         "pRNQ^PnZT\u001e<LiG",
         "1m)Z)\u00181m>\u0006%\u0017+&>\u0018%\u0002,WoG|C",
         "][;O\rBSR|G\nY\u001eS1\u0006!nG{pN/\u001b\u007fSP\u0011\bj_ZDD*\u0015\u0006yqI\u001d|B\tbVQCRM}t-h~Xse&br\t`H&bhzrH\u0005~C_Ae%zuI|\u001a)da\\~c.\u001a\u0002Y}tRtDn_N\u0003K\u0004k\"o(Hd\u0007Po%",
         "\rIU\u0002\u000e}\u0003@\u0012\n\tfNA_KUx/k?^\u0012E/\u001c**\u0001U#e\u0010!\u0012S9\u0019\u0019( t2\\:_^BQK\u0003\u001f\rD\u0007\\J(\r$S\u001b\u001a\u001c7zU@+Y\u0003W\u0014{N\u0001\t]\nX69\u000b|\u0016M(;#u\u0014F8\u0017\u0012Y\nb\u0019\t\u0013e\ro\u0002\b\ra\bf\u0011*>",
         "\u000fK;|%<\u0001B|t\"'LC15~9-iQ 9\u0004-\u001eDT*\u0014!g~_9\u0012;\u001bwV\u000b50^T!u\u0003SIma&\u0005\u0005^$V&eQ\u0019tb\u001c;WBE'(\u0016\u0016y \u007f\"\u001c\bZXG =\u0014OFE\b4\u0016DVi9\u0018\b`ww8$\u000fmlv& \nd\u007fT\u0015w\u000f\n1c5<\u0016jE\\6\u00192\\@_\u001aaW\u007fGf-\u0005\u001b\u007fqf\u0005\u0004\u0005LqE\u0006%VJWx\r\u0011:]}\"\u0015#\u0001ISv '\u0014d}|=f\u0010`a$\u007f&PZE#\u001b#'^f#\u000b\u001f\u0011La|)5 btD~\u001e;\u001b\"t?6\u0004WPK",
         "\u00176\u0011V`\b\t>\u000b\u0019(\b\u00134\u0013^!\u0013S\u0007\u0015R*\u0014\u001e6\u0013R",
         "XdfRt\u0005Xdq\u000ex\nB/q\u0010x\u001fE^%H/",
         "\u0015/\rB=\u001e\u0015/\u001a\u001e1\u0011\u000fd\u001a\u00001\u0004\b\u0015H[iN",
         "\u000f\u0003`hA}\u0001\n'`FfL\u000bj!AXQ\r+LbB$+\u001dryKQ\b\u0006kLw7\b(nZPR\n7K\u0019j\t7\r\u007fn Q\u0005\njZ%50/\u007fJw\u0006\u001e\u001bax \u0004V\u0004FfT\u0018P\fl]D\u00074\bOR '+\u001fP\u0019\"/\u0003\u001dv\u001bS3\u0010<m|%\nV<pp",
         "x@&[kQx@1\u0007g^b\u000b1\u0019gKez`F>",
         "C#WJo]H,F\u0005\u0013DG,@I-T",
         "\u0005*Y\u001eHR\u000b#\u001e\u0016OIF\"SWl\b\u0012\t?$\u0011o?\u0000\u0000\u0015eq\u0006zN\u001anz'{5*Yh+x\u0019\u0017n\u000e\u0010z\u0007\u0014EZQ\"3;ly\u0000,5\u0002q\u000f !\u0004\u0002[[\r\u001aC\u001b\u0016w*8 \u0015Ig[.8Au~],\u00160dP%:30o\u0004\u0002!?\u001fWt9\u0007!\u0018d",
         " K",
         ";/.\u0017z\u001d;/9Kv\u0012!d9Uv\u0007&\u0015h\r$",
         "D`p\u0015%YJi7\u001d\"B\u0007hz\\|xnJ9\u0010<fcJ\r-\u000b}gp\t\u0011\u000bfgL'I\u0000Wfv.\u000f\rbhU93\npLo&\f&Efi\u0019= nF4$\u0016xLMg\t\u001f t|7\t\u0013\u0004`K_\u0015!6E\u007fa\u00171 SgB\u00071's\u001aBlH\u0007\u0003\u0019D5>~",
         "x9s\u0007w\u0015v04\u000fp\u000e;1yNZIX+\n]s\u0000M6-S(+,l\u000f:w\u0019Ti\u0014]_\r{k1\\J=l\u00121#t\r%5j:w\u0014F\r0[(I \u0013lX+?%%<+R={\u001d8,P(E5j\u0003K6x/\u001a+JM\"(\f\rU#&(\u0018,i\u0014w$\u0004\u0005/",
         "-\u000b",
         "Q\\%G\u0010+_UbO\u00170\u0012T/\u000e\u0001qmq?fJ,R\\r\u0013\b!m^_X\u0013\u0013s@o`7\u000fKrHz3\r[lr\u0012)\rrqOZ\u0013ueu;xN\u0015Ekb^<\u001e]\u000bR[4\u0017\u0005s_\u0019A(\fPf^M2NT9\u0018=(s[_S@*}m^\u001b\u00137Y\rOm\n",
         "([tXqa&R3PvzkS~\u0011@M(q\u0011lHK.z.g(E2\nlph\u007f,G\u0017\u0005H8+l=}UJqK7\f t*|\u0002@\u007fO\u0007F\u0013\u0004*c\u001ch\b]I{pX2\u007f[O$t7\u0003W?2p9\u0004hJ\tm4\u0002,:w\u0006iry6\u0015hnr`[\u0007x1|V",
         "\u001a\u0006X\u0006e~G\u0011\u0004G\u0014bE\u001f=Qp~NcYZrb@XSW-3#",
         ":5\u0005J+\u001d:7\u0014FK\bj4\u0004C':>p^\u001asm=*\u0002E(V7']\u0014K",
         ">sJ?>B\"i]n\u000eA1jD3bsf'\u0019l2$e|X.\u007fAczB3\u000e",
         " qnw@/'1mb}!p%bOF'1HAU3\u0001\u0007vZ\\F\"\u001coo` \"2jyGE -O:}\u001e\u001d\u0017{M7F/\u0010ny2\"\u001a5{i`\u00114\u0001e[7\u0013|\u001eBEC\u000fz\u0016h~S\u0010\u001e\u0012Kq70\u0001\u0005T:58)\u0007r8D$:&i_2\u001d|&tS\rG&:h`6M+e9\u00037\u001f\"=j8=\u0012}l\t",
         "#0~\u001e\u000b\u0019'dxZg\u001c-*oa\rE<=l\u001f\u001dC!<\u0013",
         "-r\\R\u0007u\"kCM9(m!f{`\b\u001cN`rP(zBpv\u00005?3]s\\w;P_MPtqgrMhu$5j\rTw\u0007sG\u0007K\t*bfAx2\u000e]nx\u007f\t1J|Sk\u0014xTEL\u0001u&r\u001ddd->Mk\u0001R\u0016$@K\\\u0000\b\u0003p|@T2\u0011Q\u001e=\u0003/'lC\u0006\t\"x= \u0004S1;|E\u0002U+&\r",
         "GYC>l<AX]v\u001dh\u0007NL{DM\u0017&\u0007&{`ZSE+Dbw\u0018^\u0019Z|G z\u0005bN`:~\u0007rPZRd\u0007[Mg\u001a^\u007fLI\u00138\u0003\u001flWJ\u001eq\u0014t7z\u001by\u001d,OwY\f\"%lN\u001e\u00008gh\u0011Xp\"Zgw\u0013\r TQv[^=p1g-GF pJ\f\\6 r[\u0000<9x7\u0013\u001c\u0002;mlIbQ#c|\u0015_\\>,}+[V:g|N]P z\rE\u001e\\}rdF\u001b\ry\u001d7I\u0004]%&=D[\fF$gW\u0018M#\"aM\u0005<",
         "wCo\u000eR\u0002q\u0013{IklK\u000bU!\nU`\u00109*V\u0007q3[4TgV\u0014`\u000b\u000e\u000623c\u0002\u001a\u0006V3>\u0010\"e~-TM\u0014gF>m\u001b\u0016ZMMnL%SA\u0014K\n'DV\u001cY,3EP#5:/[OLf\n\u0019P30c-;xaJU++UE4tI+No?Dp[TdH}N\u0004]3\t\u0004J\tXn\u0010?@\u0004\u0007?s",
         "f\u0017b@O,`\u0016|\b>x&\u0000oe{c7IT\u0001\u0001_Jaz\u0002TYf}A\u0002qFPE-[\u0006`jfy\u0007ZLL\u0016x_G}SLTT\u0005qI\u0014Y{RpzfOs]M[H&islzbzHeDEeG}s|Vt&Xe{0\\t_TY1GFJOCtly8\u0004\u007flM~\u0003\u000er3\u001c\u001d\u0001Tap]x\u0007R{m,",
         "O\bs:3@\u001aP<5W\u001b_\u001fBfl%\u0016QM\u001b\u000eF6Qs+\u0018\u0018,\u0003Do<&\u0013u[\u0004\b\u0003O\u000fA6g\u0019Mr>7%B-u[\u001f\u001c5(k3kk1HkB18\u0019LI=&*\u00062\u000f>\f\u001a16vnf(\u001d\u0011\u000ei;\u0005%?TDmh\u000eLbX\u0012+=\u001eRiVm\u001c\u0015R`mg\u0011J\u0003\u0003o=\u0002\tBfi;\u0018\u00143",
         "Oz8$H=Ox)(((\u001f{9-D\u001aK?au\u0014MOz8$H=Ox)((",
         "}$E\u000b~l}e^\u0003@dj3]1;:\u001bBU?\ts\r`I\u0013pD'`h!:J9AH\u0015$fwRv(:D!!\u0005N\u0001d\u001bxV6{Z\u001eBI\u0015\u007fP\"bT\u0003\u000fy{/pK?H:dN1\u000bNzDL\u000e\u000ey(uQ\u0013\u000eC\u0002\\x-\"OwclA#s\u0017E\u0004q.}&$[\u0018-xw 4K\"g'|\u000fA/8v\u001fZ\r :)vY\bq>F",
         "&A;I;2 J}^I/\"S+DIo-N'[re \u0011v8&?.H6\u00059.uAF",
         "\u007f~@8\u0002m\u007f|Q4bx/\u007fA1\u000eJ{;\u001bh^\u001dxaG7\u0001&rl\u0018fb",
         "!R\u001c1(^#\u0005\u00158HY:\u0003\u0014?4_<n\r<%G*\r\th#\u0003F",
         "F\u0018\u0001&\fyF]\u00134fs\u0012M6\u00067}l\\\f\u001a\u0000w^\u0002\u0003&\u0007kp03#*lb\u000fV+\u001b,r*3:*pF\b\u00129/]Q$\u0013}\u0007jC3R;_iU3[\u0019\u0003Su0(~=j\u0001\u001c\u000b\u0019\f{y:\u001b\u001f6Od\u0004,-\u0005DE$\r\u001f\u001aMP\u001f\u0011yYPt\u0000/F\u001fy\u000f\u001dR+\u001f/OZj\u007f\fjD\u0010\u000fy\npYa",
         "O\u0011(>\u0015\u0013I\u001an)g\u0011\nT<\u000f\u001cO{%4\u0001.\u0006m\u0007(-W1G\u0007\t\u001f\u001d?Y&)+\u0003\u0013\u00175\u0017\u0016\u001d1AFdp&\u0011{\u001f7\b\\/~%(+X%B\u00055=(\f\u001bH\u0011u\u0018=Z\u0003/\u000f,;\u001a#-0)\fH\u00120-)6b;\u0019\u0013\u0005:\u0017\u0004\r\u007f\u0004\u0006w\"eOW\u001eMC,q\b\u0017\u001a\u0002Uu\u0005\u0012G\u001bn\u007f\bM\u0016xl%\u001b\u000eW\u001dj#\u0001\u0013&",
         ",NM\nLR}\u000ePKsY(Hb\u001a\u0017K(4VL\u000fQ:JFJ\u0012PE",
         "&\u0018\u001c\u0018\u001d\u0005*\u0012\u001aBg_a_\u0011{)f!\u001f7\u001a\be\u0004\u00137\u0010Wx\b*#}%s*\u0016\u001eY\u0003K\":Nh\u0018bu\u0003 ~\u0000y*)BP^@7M4K=E\u000e\u0018\u0005\\\u0001\u0000),\u0000_^X\u001f\"F@^K\u0007\u000b5j%\u0001-\b1Z'q\u0010\u000b3}8y}H&\u001a\fGw>7!XX.\u000e\u001cJ\u001dG2\u0001~\u0018\rF7\u0002\u001b\u001e\u000b\\*s",
         "~t\u000e0\\-~v\u001f<<8.u\u000f9P\nz8Sc\u0001]$`\u0012/C<9f\u0003=<g!o\u000e=\u0007m,0_^",
         "\u0014dEV<m\u0013$FC\u0001cD0tlPm:!Npgg\b\u007fAL`{&MqIM|4r\u0014A|<$WqPM`\u0010uPSHM\u0007YQ\u0017`z\u0015N\u0010Q8y\u0003N\u0019sdC#Mj\u0014ZzWaIskk/GYuQ_2ynGbT\u0013YOu}]\u0006bS\u0013>@\"}m,{a\u0013,L\u00121i\u0014`(\u0015kz\u0012mM\u0013m`\u000f\u001c\u0012Ngg\u000b'\u0018C86h",
         "Bgchy`\u0011jj\r;gH~7J+\u000e\u0015i&w4k\u0013o<jE`H:?1+3E3Z",
         "_]J\u001a\b;\n\u0005\u0005\u0015l`OJA'\u0016Z1)Y0(~Z$g\u00197l2\\\u0006\u0016\f}\n\u000b}\f+z\u001f=BK,D18]1SH\u001f%u*1gX\fE\u0013\u0013=\u00078\u0007\t\bz^\ty\u00147j<\u0000w\u001a\u000bK.\u0019j1&?\u001c\u0014vO&X:\"\u007f\u0013+T_\u0007UJ\u001e:'\u001dTvVg\u0005\u0007YM\\jZV:J\u0006:\u0006W_\u0019Q5Sf",
         "\t\u000eyKme\u000f\u000fg\u0003\u001c1I\u0019VCD=({Fr#0\u000bQ\\H^9\tL7MY\u0012#ivU^: Veryi\u0000v`\n#k!sJ\fFe*\u0004CjF\u00128\bv^Em&hy\\Ph?IDlP%\u0005mxs%>?j?x_/.S8Lu$\u0005VmA{\u001d#W|3!)\u0004[fC!+\u0015W\u0006\t~2\u0004V=\u0003smU5?Y`.\u0014P9_z3e",
         "9_\bd\u00125sW\u000f(vw.C\u000fT\u001c4?_\f*\f2\"^sm\u001cw9I\u0016k\u001am$8",
         "\u0002pp{pP\u0004qn3\u0001\u0004BgSCP\n<vi_g\u0000\u000e(fc`\u001c \u001aVfM\u001b2%3n|[\"\u0000V\u007fM\u0007\u0016\"w|H*\u0001\u000ev8`\u001d\u0013\u00197~8\u001e\u0005\u0019>\\d$%\u001aM;Z\u001dQ6n\\k\f)\u0010~ZQ84.Ihb3\u0015\u000ehZ}:\u00005t<>'$*J\u0003<\u001c\u000f%os<\u001e\u001e)\u000f:k\u001d\u0014:j<m\u0007\tK6i}\u001b\u001f.0og\u0006n&j}p_S+w2qa",
         "*0]b([%)B}\u0016\u0006jc[Sd\u0007\u007f?}@i\fz)\u001agP]~2q\\h\u001az(h5-S>\rntR\u001d\nw\u001eRi*\u000b+XL\\!w5^`w36)bow\u001av\u0016}6s\u0018y\"ciS_)\u0010Bjt9* _a/\u0000\u001f\u0002yW(Y\nwp<i$'\u0011]\r+\u001e'!A}+\u001c6-!4|\u001f<>D2z\u0005!O",
         "<I\u00152|\t3P\n-BT|\u001a5\u001d\u0013Z\u0002\u000b\u000f\u0001$P0U\u0000=#L\u001eg08\u000eK\fXU0?\u000b\u001c}0!\u000eW(_\u0011\"\u000bz?s\u0010f#M-dQ {N;dX\u0002't\u001bg+e\u0019MoK\b\u0002(\\\u0017m\u0018\u0004\u0012h\nS/6!c+s\u000e\u0004>j>H\u0012b}w\u001aW,]\u007fL1X\t-\u007fN Ti0'O!\bT=:\u0000 6\u0007!\"\n?_\u0004$s\u000ePY\u0003<\"AmF\u0012g+1",
         "\u0001y}lfW\b6h`^[\tzzb2i]6&8`>\u0003:hb>X\u0001mak^",
         ";5y 7\b?a\u007fd[\u000b1$R2+\u0017Xf~#!\u001a=`x9<k",
         "iRgf>mo\u0002s!\u00077j\u0007QeX\u0017l^TR[\bR\u000bkUi\r@\u001fba[\u001dM>mDu\bx%V@D\t(-i)k2\\\buFe1.\u00057YX\u000e)%3RZ2uZg^i\u0001J\u000e0@:*[\u001crj>m_\tHUc\u001ek\u001fSjk;P9BU}+j\u0006~\u0018mnm\u0005sf}hp\u0004\fwm0q\u00121h|kxb",
         ",\u000f('<K#\u001678\u0002\u0016l\\\t\u0012pB|\u0015\u0011'OIq\u001492R\u0014y-n\"S>\u0005L1\r2-/\r\u001f1]\u0019\u0012Mls9I}N=\u0005F1<\u0000m\ro>$\t\n-[\u0019\t@k2L\u0012\r\u000b6.ZL\u00114%\u000e^\n\n.j\nB\u0001\u001aHo\u0005~\u00151K\u0019\r;/?>\u000eH8\u0011&\u00117s2\u001cy@T'}\u0012&\to9m\u0012\"p",
         "aeF\ffBetKY\u0007Z3(e}VTM9_aa^\u007fgP]fBQU`XKECj\u0005Pz\u0005SO`AKYgmABNtpA@\u0006fCbV\u0001@>@tV\bbbzTU{\u0005\\C yXbmRX_HdWfEa\u007fVdmdA^d{dqzB\u00028yUe|=u\u0003.?I\f6Muo9\u0007eY~g\u0002\rh\u0006/\u0004VWf_o9IF=V\u001f",
         "\u0016JcP~\rC\u0012,_\u001aV\u0006]*f+lG\u0013v]\\se2+|^ODI)g~s\u00165T\u0001P\rU\u0018jM+}i-(lB\rF\u0003J\u0002@}\u0010\bA\u007f\\rd\u0000Y]Q\u0003T?ozz\u007fm\u0000i\\@^Z))e{\fN+\\}uMX-cY_\fS\u0014YCCiD1Q< QL\u0010p\u0007*\\\u0013A\u0013\u0001gRD\u0011c\u0001eCHq",
         "%\u001dx\u0019\u0013T;\rx\u001dj\nfNF\u0016V5\u000b>[B\u0007\u0001\u0010\u001d .01pS_8\u0003>{3WD;\tz$\u007f?\u0015\u000e\u001a_}\u001c\u000f\u001e%=i\u001aR=\u001a\\X\u000e'\u000b\u00189k4\u0013\u0012s,C\u0011)7t S3\u0004W\u0015:X1U5t')\u000e)\"\u0017\fR'\u001b\u0015\n\u001bf\u0015\u0011^\u0017\u001b@\u007f\u0004\u0013*Yv\u0016\u0007\u0016{]\u0019",
         "E\u001a/|[\u0000E\u0018>p;\u0015\u0015\u001b.uW'A_t,\u0000pB\u0005(sXKH\bw\";",
         "A{OfJ.\u0016hF66;\u0016tPAW#\nNXGQ\"\u001bvR\u000b\u00065\u001a)F5Y<Mh?:\u000b/\u0003k\u0004tN=@\u0012",
         "\u000bU\u0011+qB\\\\\u0003<\u001bJ\u0019\u001e\u0016.a^\t|\n/E\u001fU\u0002\u0018)UrS\\7\u000f+Wul\u0004\u0006 U_UU\tW\u0010gy%\u0001jThi\u0014<fRV\u007fZ$y\u007fJI.:]\u001fL[\u001b|&H^i\b\u0007&n\u0005Y\u000b8+\u0011l\\8tuMWk\b)!eeO3yie_CWE&RT\\\n5&PEPj\u007fyITQQut\u0016\u00052S/gUDWU)}H5",
         "+zr}$Z$&*%OL. 0s.A2F&%3@686#.AI\u007f&f5V,y |('",
         "/\t\u0019GCM%\u0001\u000b\u0010|AcW\u0018H\u0011u$A\u00183\u0004|~)9\u0017\u0000Kv'[4Fa3\u001e\r)\u0010j/\u0010&(\u0015I!\u001a\u0018\u001cMI\u000b+0=2~-&\u00029\u0005V\u001f7\u0001(\u0013\u0014$\u0015\\\u000e\u0015\u001aqK\u000f7\u0016\\\u0013<[\u0006\u0019\u007f*+]%\u0001c\u0002  *:X2>\u001a::{\u000e0;wFF)\u001a\u0003LLKvK`\u0018\u0016E/\u000b]\u0007\u0007\u001e&{",
         "d))L{\u0013z:%C\u0003\u001as%$Vo( a{\u0000\u0003\u0004a99@y\u0002g!)1",
         "\u0005L];o|\u0002\f^.RrU\u0018l\u0001\u0003|+\tV\u001d4v\u0019WY!3j7ei$\u001em%Z\f,/-5\u007fi=\u001eq\u0001]H>\u001b\\\u0016qIz3k\u0004f\b<kh\u0012f\u0001\u001e7R2ery\tkFIQ\u001e8z>oA\u0018\u0002N#Qv*1E\u0002qW\u0018.L\u0017JK~mQ3UuAhu\u001fUSzbx@\u00040.-v\u001fM\u000b0=v\u001b4M 6oCPB9?py[Z 2gDDK{;\u0017",
         "T~V\\k&[gICU{\u0014-\u0011_*{ISni:fzpp\r\tE\u007fb\u001b\u0002\u0014!\u0002Odb9D\u0001OLm\u0017qjx`\r'A~|dL\u0018B@MGS\u0018P[c\u001bHlaDk\u0015K+AEN\u0012]\t\\|pzv*SI;Uo/n^S@RmNiauB\u0014#uN\u00173o|^`I\beq\u00011*\\?\u007fXq\u0017C.$Q\u0001",
         "*7!iZq*v:ady= mi\u0014V*n3i-A.H(y\b](b j\u001dVl1\u0002o\u0003q*A;s&}pe1t\u0002vpo\u0010(\"F\\l\u001c\"\u001e_-e*|*Vqv\u0015V:z@L2i\u001f-cg\u0016t\u0018&K^;K?~nK?O-D@t\u0019W\u000f pj\u0013\u0013^~wm3(Ts(<P*\u000e`k}5,\bzv\f",
         "\u00070%/5G\u001471.TEGp\u000bR9\u00112\u0007'k\u001aD\u0011\u0017\u001a-$D\u0019!zK)D\u0001>{L\u0005o65*r-\u0010 d)i\u001aK\u000e\u0005qL\u0013x$\u001b\bt=aP\u0006wQ6Y\u0013g\u0006->x-`\tq\u0013JS,\u0015U\u0015D\nm\u0001$)x+d)K\u0012f\r?\u0006W.\\\u0001d7\u0015nB\r=(.dORlK,>\\\u0011-.*8F\f\\",
         ":Q\u0001:a|o\tN5\u0005'*F<\u0007|+F\u001a=ln\u001cv\u00033\u0015y\u0013d5I\u001f8\u0019o+\u000f\u000bD\u0007g$\u0000\bT&;5\u001b&@\u0018i&2\tu\u0001`V\u0017,b\u0001>\u0017=9\u007f0a5+\u001fC;\\\b\u001a\u0010>\r|)K*Z9i$\u0014\u001bX3_\tJg`%F%H\u001d;-tW\u000bV? `\u000b\u0012m5-?Zqkx#h\n\u0001kz2dj",
         ":\u0004`\\jc8L M\u001bk3I}GwYd\u000b'\u0019&\u000eg_aZjkaY{G\u001b",
         "*\u00018}T\r.\u00105(5\u0015xL:\u0000r\"\u0010?\u00173N?j_}/_O/=\u0006/\t)4Z>>u9\r^-,\u007f\u0013+\u0001=\u0011t\u0019:9\u0018\u0016n/,[\u0000\bV9\r\u0004\u0006}w!\u0019\u000b\u0000#v/\f\u0000\b\u000bq\u0000k\u0000\u0019'i9(\f\t}eJ\u00069>2v;>\u000b\t}HM\u00061\u0019L\b\r5\u000e'<\b\u000f$\u0002GvW\u00165\u0003||ZId`5p\u0004K$Qv>_\u001bT",
         "%J8DT^rC*S>V7\u0001:Q_Wwj\"G|M^a\u0007WZCwg\u0007DgtI\u001d~ztqb\u007f\t@Rmcl$\u001a\u0000oWf$TEsfs\u000fdp\u0002AI\u001dorh!s\bt\\ACN\u0018Is\u000ecM\u0007\u0016lTgo-\u0013rhei\r{~y]P\u0002zT\\yG**\u0003NzC#Z\u0003LkOC\u0013TOa\\&\u0015RU|-",
         "\u0005(~Z\u0004{\u00146o\u0015vlYaA$'b'p{8\u0010h\u0015.t\u0004\u0017t;\u001cD\u0001:s)#!\t\u000b39\u0006D\u0018:o\r$e\u001b?B\u001a\bd_\u0017u\b\u001f%\u0019Ov\u001e\u001f,;\u0013L>\u001c_\\-uJ0|;\u001cd2\u0016l=&P/([\u000f\u0015[\u000e\bz=\nR\u001b3f[IO?,Xd\u0018u\u0015vr\r\u001bpDr\u001d\u0015Jr\u0019wxYM{\u0004Mr\u000e\u0017i\u0005pm\u001fL`u",
         "sz\u0018\u00156'6e\u0004\u001aT-7D\u001c\u0007;(!t{Q>06i\u001eW8*+\u0018",
         "\u000f/.\fO[Tg\"Js\u0002Gq#i=;\u00071\u0005\b\u001c8\"=\u0005\u0002C%.\u0004\u0011o1.\f8,K\u0017\u0016\u0004\u0014|z\f?S-\u0012l\u0014$\f\u0007pBJ\u001d\u0011c\u0006Y)\u0018(67N\u0015]\u000f\u00022MJ\u00059\ftRJ\u0016!%\u0007x1\\\u000b&\u0003H3,6%\u0001o,$[f\u0014\b\u0018\u001aQ\u0010\u00053\u0016\u001bV'#YM\u0000\rbL\n\u0019\u001b\u0011,)\f\u001f\u0001\f]",
         "J%\"\u0014]*Cj7\u0018e&B&%\u001a\t\u0014\u001fa\u007fEe~R;+\u001d\u0015~P*'}\u0001rR&4\u0010\u0003:\u00127E",
         "~\u0015'_ \u000e#\u0002{\u001eQ\t*\u000eq\u001b*\u001eGJ~\u00070\u0010|@sXas}\u0012z\u00002Hw\u001f%QQ",
         "s<Yx\u001a\u0010|%Fg$M3oa.MgnsJq\u001e\u0013e$Z]ade;`MkKb#xsGmO\u0019X^moM,LM\\Q'9\u001bfK\u0010^s|/kNv\u0001W/\u007fgz\u001d@yFfD\u001bjKoS#~\u0015Jvv.#ET_Gp\u0005[)|ty\u0003\u0014&b\u0016$8}\u0017\u001eJy\"F,\u0014G&s%.NTe2@(HNxC",
         "9\fM\u001a;i9I_\bQcmYz:\u0000m\u0013H@&7g!\u0016O\u001a0{\u000f$\u007f\u001f\u001d|\u001d\u001b\u001a\u0017,<\r>\u007f\u0006\u001d`9\u001c^\u0005\u0018M.0_A0z<'\u001e\u0007hy*'\u0017%4C\n$dB\nz~\bG%;k\u0006.W#\u0001_\u001b\u0010`\u00112T:0A#-]/\u000b]En@\u000b\u0014cz#v=\u0019JF=c{\u0016&G,g/\u0015VG.v#uI\u00100f1HV\u0001koA",
         ":\u001alY\u0006?5\u0003sF8bzI d~x3\u0002@\u007f\u0003=&+,o`A$/Uq]\\6\u001fs\nz;\u0010XRQEL\u0007/ZF\u0004uf![HgI\n>]VRH=\u0005)Hs965(I\u0005K(X/tC}\u0017\bAmW^\u0014\u001b rU]\u0007Xt\u007f\u0005@o\u001cRM\u0007b\r\u0017~6\u0002e0\u0004s\r\bhoU\u0010\u000fR{,\u0014u\tTa1e",
         "X9M\u0019*xD#ZH\u001a{W C\u0015vI\u0007l\u001bO\u001a'P Y\u0003\u007f!V:Dr",
         "vT-NgEq\u0014.[ZK&\u0000)t!\u0015Wq!z\u0013\\AS=VjkkS\u001cd eur<P>I;a\u0002m km\u0012q\u000b\u001bKWK\"sauRq=Pe\u007fnQ F\u0015V7\u001c\u0004\u000e%gvW:t\u0011a6w8K\u0014VdF%V\u0014lNo\fh8`;P\u0018\u00049\\[vp4 Iq\u001c$\njAvP@\u000e8HkO{\u00045\u0017:,zV<Oi\u0017p[c\u001e\n",
         "z0\u001b\u007fu1|1\u00057\u0004e:'ZavitL/~K@+t#kBbHU\\9j`}F |FfKO\"e{}(J9uD1O6\u001dL@L.s\u001fE{XUP/I;>_t\u001b7BGMG*V}8|y\u000bHI8wU_NZ`wV=k@RJy!fK=Ob\b\u0007>bpj\u0007<4o/;d>n|lz\u00018hfq\u000b",
         "Z\u001a/\u0003tl\u0007\rsB\u0005k\u000e\u0001yG~|)\u000ehP~\u0011Y\u001dr\\f*S\u0010-\r\u0005+\u0001\u0019u^>!\fF$=",
         "'\u001eC),\u0014'_X!\u0012\u001c0\tk3Y\u001bYxx\fr$\u007fx[-i>\"y\u0002\u0017q\u001c}\u007fB0U\u000b%{k\u001f\"7\\[o7q\u0013]ui1-\u0010Qa^\u0018]DQ\u001f\t?t0xTT(w7Sb\ncy'xBCj.)u^vkC8Pz`\u0014M\tC\u0018k\u0017(>AD\u0002Ss\u001cxE\u000emc\u0014&G2ip\u001f}F\tc}@,%Po,\u001ewX_3tF\u001c",
         "MBwu7jM\u0003l}\tbZUdr1B<0bWpW;=Y`N82\u0003yq1X,\u00067`j?O7]6G}\u001f\u000b[0Rw='MEW[M\u0000if0]=&trif\t&>Vf>(=``O9\u001f\u0006zb8X/\u0005wmnV\u0018\u0002xFY;&\u0002hCn9*\u0000`\u000fhb\u0012\u0019:1xjL\u001b\u00065ka\u0017\u001a=?f>Fy?eu}\u0007\u001c9co`v",
         "\u007f\t-Y6\f$J:\u0011<a#\u001ddT\u000b&\u0014u\u0017y8\u001a\t\u000fw\u0013$\u000byJ\u0015h$]\u001fQrP5!\u000fhvC'+%N)S\u001a /_\u0011v\u001d:\u0019Isn\u0003\u0002\u000fh,hv#\u0017|#n(\"\u0019i(f\u0000%6\u000e(w,=\u000fM$gv1|c\u0011P9\"\r[#gv\u001c{c\u0019wG[$W)J|Q)\bx)}\u0003 P+\u0012w\u000e\u007f\u0001H\u0010-\u001d<@-\u0016+\u0007!1",
         "\u0013c\u0019I\u0012\u0002\u000fy\u000e\u0018\"\u0001\u001cz\u0017EN3L8K\u0013\"ULv\u0005[\u0019\u001b\tdF\"\u0013Y\u0001t\u000e\u0019]\u001c\u00137w\u0013\u001f\u0014\u0003\u007fL]Z\u0006@\u0006F\u001fR\u0016\b=\bZ@Uq",
         "2'CLEK4&]\u00044\u001fr0`te\u0011\f!ZhR\u001b>\u007fUTU\u0007\u0010MeQx\u0000\u0002r\u0000YI@\u0012WeHx\u001c&uDK}11YE\u000fU\u0006#N\u0004I\r\u00055N\rkQ?\u0015M~\fo\u0006aa]k^\u0017\u0019GMmd#\u0004yz_W(%Y[mH!0bG\u000b\u000b<\u0014}y4I@9lL^U\u0019?{<\r^\u0006$mY\u000bX\u001c9\u001c\u0005^H\u0000/y\u0003XR\u001d^%VHN\u000b;#PRSz",
         "|\u0006,|\u001e\b\"]13$\u000fm@\u0018\n}/\u001c/\u001e\u0003M\u000fz#\u000e\u0007\u001d\u0012?R#\u0002AP;1!<MSq\u0006\f<uR$T\u0014|IP\u0007\u00129vV.*\u0003\u00180e\u0015\u000e<\u0010\tb.1+\u0002\"v3x5;=\u001cR&\u0013c\u0015y\n>,\u0015pO1$!5-\u001d/\u0003\u0011\u00021I\u0015\u00110`L\u001e\b'\r=w\u0014\u0005x\\^uN\u0016;\u001d;sH\f&l",
         "cZ\u0000\u00159cl\u0006XMR\u007f}\u000bD\u001b.y{f]\u0018?am\u0005YL9%\u0001",
         "c~W\u000b\u001a.0s^nL'j~\u0003\u0007@\u001ed~\u0013\u0003&ygf\u0014\u001fC\u007fa|\tn",
         "P%%!i\\Pd>)WTG2\u0011\u00107s\u0004|\u001e4mQ:.\ra4c\u000fY6 kWQ\"?\u001c\u001bv1A\u0018\u0006+}[Shg4\b[y\u001b\u001b0r\u0017&\t0(^\u0014&\u000e?\u0010K/Ui!\u001dPU{8g)u3`29-j'#9\u0002;tZz\u0006\u0002\u0017m1E\u0010\u0000\u0010u-u\u0010[6T\u000f~he&\\Q|T9k\u000f\fu)67WT\u001e"
      };
      m = var6;
      String[] var7 = new String[123];
      var7[1] = "java/lang/Boolean";
      var7[3] = "java/lang/Integer";
      var7[6] = "java/lang/Float";
      var7[12] = "java/lang/Long";
      var7[13] = "java/lang/Double";
      var7[23] = "java/lang/Void";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AntiFeetPlace";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Tries to replace the enemy's feet block with a faster-breaking one.\n\u0001Requires SpeedMine module enabled.";
   }

   private enum MioEnum1085 implements MioContract1193 {
      GLASS("Glass", var0 -> {
         ItemStack var1 = var0;
         Item var10000 = var1.getItem();
         int var3 = 1367363302;
         Item var2 = var10000;
         return MioType0373.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var2, var3);
      }),
      ICE("Ice", var0 -> {
         Item var2 = Items.PACKED_ICE;
         ItemStack var1 = var0;
         if (!var1.isOf(var2)) {
            int var4 = 52081136;
            MioType0406 var3 = MioClient.m$$FJxmcmkBHpodLdRLCa4VqVbos8mkceZMCATI7nANyaBhe0eiwx8qWP69CybjbkUqevo1gzz1x5Ex01RQ4npWc4ONc1iRWER7b;
            MioEnum1200 var5 = var3.m$$wLrtdS8zdYrmSPi2HLli3xT0PW3dfPQHKJlvIxBZZvmjTJCtahB6Hs1OEe2QruubxS2jWuIa1HNkcdAg28nyW0JQZCdBELSZI(var4);
            if (!var5.m$$GPnbVS9PPHQGV8R5X62isqWrN5VOVMOOngn6pqF39jTYcyioFP5ErPFCulirjnluWDGRA0NZvlxdQhJAVN2GxdCo1Sg175RkA()) {
               Item var7 = Items.ICE;
               ItemStack var6 = var0;
               if (var6.isOf(var7)) {
                  return true;
               }
            }

            return false;
         } else {
            return true;
         }
      }),
      ANVIL("Anvil", var0 -> {
         Item var2 = Items.ANVIL;
         ItemStack var1 = var0;
         return var1.isOf(var2);
      });

      private final String m$$kq3vx9T5Cge1WtcAHr7LfQs28dEcyL1ofbzFQSF7XjgtGjIeh2On84bOTeemO8nSY7uAmLCfLWje2FonH8zCgr8PvAOzlVjR2;
      private final Predicate<ItemStack> m$$i3JkrlkMtyicxMpoOF4azD8wsYtRqWclxjI69JnnDsWaHYRfL2TSqbXPREiw1ih0rm4sTapp4DYrXKnqxykKB6DGDoJWp7Mpz;

      MioEnum1085(String var3, Predicate<ItemStack> var4) {
         this.m$$kq3vx9T5Cge1WtcAHr7LfQs28dEcyL1ofbzFQSF7XjgtGjIeh2On84bOTeemO8nSY7uAmLCfLWje2FonH8zCgr8PvAOzlVjR2 = var3;
         this.m$$i3JkrlkMtyicxMpoOF4azD8wsYtRqWclxjI69JnnDsWaHYRfL2TSqbXPREiw1ih0rm4sTapp4DYrXKnqxykKB6DGDoJWp7Mpz = var4;
      }

      @Override
      public String getName() {
         return this.m$$kq3vx9T5Cge1WtcAHr7LfQs28dEcyL1ofbzFQSF7XjgtGjIeh2On84bOTeemO8nSY7uAmLCfLWje2FonH8zCgr8PvAOzlVjR2;
      }

      // $VF: synthetic method
      private static AntiFeetPlaceModule.MioEnum1085[] m$$EinacgGzhH1GazMDOOR7yan5wdLHToYRv0oLug1O0XOGu4WX2zOPXBvVAp3GIuHAK6DJDfZjHlHqmwYHUo75puElATLtA5Uj6() {
         return new AntiFeetPlaceModule.MioEnum1085[]{GLASS, ICE, ANVIL};
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private AntiFeetPlaceModule m$$frat9QKpxQhJbRUzo8o41eEBLfbY62WAjf9MSgNwl1VaCroSXyY4Nslei4lXUs3d4mx63zB1HN0pAhZTSpBs13WIJ6dW17xKe;

      public VisibilityRule01(AntiFeetPlaceModule var1) {
         this.m$$frat9QKpxQhJbRUzo8o41eEBLfbY62WAjf9MSgNwl1VaCroSXyY4Nslei4lXUs3d4mx63zB1HN0pAhZTSpBs13WIJ6dW17xKe = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$frat9QKpxQhJbRUzo8o41eEBLfbY62WAjf9MSgNwl1VaCroSXyY4Nslei4lXUs3d4mx63zB1HN0pAhZTSpBs13WIJ6dW17xKe.m$$cab2dBiSfXjppArOonRi7XiwmqrKo29qchjP4qAkjsJ5mCkfdxeojQbyAphhw52tW1mt8JiV7gbIwKa3uQIVxAraRD4fRnbqx;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private AntiFeetPlaceModule m$$rmZsihNyInahMeHJpdD9TmbMU38Q8vTDKrzcAO9bBRLaEDrBZLzhZ2Rykm9lntbSdNjKfhTHt881ACLAiluXWDVrJpEZM0aLg;

      public VisibilityRule02(AntiFeetPlaceModule var1) {
         this.m$$rmZsihNyInahMeHJpdD9TmbMU38Q8vTDKrzcAO9bBRLaEDrBZLzhZ2Rykm9lntbSdNjKfhTHt881ACLAiluXWDVrJpEZM0aLg = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$rmZsihNyInahMeHJpdD9TmbMU38Q8vTDKrzcAO9bBRLaEDrBZLzhZ2Rykm9lntbSdNjKfhTHt881ACLAiluXWDVrJpEZM0aLg.m$$cab2dBiSfXjppArOonRi7XiwmqrKo29qchjP4qAkjsJ5mCkfdxeojQbyAphhw52tW1mt8JiV7gbIwKa3uQIVxAraRD4fRnbqx;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }
}
