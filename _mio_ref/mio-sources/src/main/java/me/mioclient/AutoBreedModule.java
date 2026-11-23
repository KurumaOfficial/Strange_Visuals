package me.mioclient;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.passive.AllayEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.CatEntity;
import net.minecraft.entity.passive.DonkeyEntity;
import net.minecraft.entity.passive.HorseEntity;
import net.minecraft.entity.passive.ParrotEntity;
import net.minecraft.entity.passive.WolfEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class AutoBreedModule extends Module {
   private MioType0042 m$$YDTWhIZAbaWz2MazPFDg50DbxlOhjzT10u1OPk80ebwas2qMTNISdZrbLvC3d0YRfFNx5OUCHcnFmAeM98faD2FTMZp8dUUXL;
   private MioType0042 m$$psuA4YOJiWk3dTrU001gZV6IWjr2XZu7xYn18KouGIFsA0yp52So39rRtIDPSAtNsCl5YRp9V3NSGz4aDZvUH8hOrg1h80tra;
   private MioType0042 m$$EJh69zHYIDn6M6vtrMaXmd3YrrPHeE4JkvKBNrKu5sxpxTgb4qKigWibdKPjpN6Lj5CmAPmQWjIaz6EQ1FAuMKik29Iv5m6oB;
   private MioType0042 m$$ishBDNO7dR7yplSXCBayCHFt1PCkirFgRIEYLJXHHAUUYM4ca0FK3Ytmwlcd9wKdsxO7pGHO4hq7IsaX9CCOfYI79qOOUzCS6;
   private MioType0042 m$$OOTxgD2h0b08vDPX3kRD1BpXIAwv8dShiZl1Z1xutrap1G3dZp7swyMzAbZc9FgAfQAtg4HVBXZyuIyYLdAiUGpb98zu9uc3J;
   private MioType0042 m$$k2E3qLjs31pqxeRVijO27nR3YoePBo2mZVQSiE0inkRKMeMzzgGG5xKFpXSlY7nTIKdzii1UYLzFyzqrvRUTFKZZ95BlLg3ZV;
   private MioType0042 m$$BcsfYGhXZVKBBzEdQ4ATLXoe9zrMHHXFatWxjdTyRciQMgsCGfEf4U35BZWdTSJ3g2Kvzk2Z5skBTsu2RUpW4ZflkJpatsKfd;
   private MioType0042 m$$0EWM6gtZVlI4HVN2RhfcKs6YhFxziKYKoXBDrIpphGRV6YzXYLdu9rFGYzHLyhJig7v5O8DeRJa59yOlDLXWANOGDSSyfiJck;
   private MioType0042 m$$ZhhAFIkndagLumKOQ268EijPRoD7vyKwOqu76l0G7rF2fISQQT8tKH1TXcpDxiGjttahuU56OG6FTG4tfEXmnhvd4ro5PUzjv;
   private MioType0042 m$$w1zhrCv3XJuxbxWAWzGnWAUnlG4HpHr5IjYh8T2znQ7QskCxki6vDfKMKJz7LPZCcGickzQSiuZODQ9YFb0JxuUm28HxlAmUt;
   private MioType0042 m$$3z14LYCKY91OtHPrrOOztIafnL4WAK1nJf2FrFxU2CV22nJNQPG26ATUYPotVduvvNIgrxOEmu56Tya1qNobCyihpeVau1keG;
   private MioType0042 m$$MM7qxHY1RSNc0TW99HsX8MO9q3XiVFJXS6NzkWl5wydNCfuUbgndAvz83Oe5ItYmaw1gllYUyIDbCoWZHNbxYXg0fUcFTBntt;
   private final MioType0557 m$$8rAwGlQrsk36NnAd6UTfea1phZpwzkHOZcV0toOOp1lTHRAEP6QxnKiPh5epGsCDsnWl4J2QsNj5cIVvRDKnNryt4GPDsOuaE;
   private final List m$$6kCqgAQBp52oM5Uajvv7zFhsmfVB1E0aybDFOHZ43bxTEgDDz25zjab4kAs4MEd3ClDNSNQx5wHcR7NLg1E5DzCjp12tDcQ2j;

   public AutoBreedModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
      AutoBreedModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$8rAwGlQrsk36NnAd6UTfea1phZpwzkHOZcV0toOOp1lTHRAEP6QxnKiPh5epGsCDsnWl4J2QsNj5cIVvRDKnNryt4GPDsOuaE = new MioType0557();
      this.m$$6kCqgAQBp52oM5Uajvv7zFhsmfVB1E0aybDFOHZ43bxTEgDDz25zjab4kAs4MEd3ClDNSNQx5wHcR7NLg1E5DzCjp12tDcQ2j = new ArrayList();
   }

   @Override
   public void onEnable() {
      List var1 = this.m$$6kCqgAQBp52oM5Uajvv7zFhsmfVB1E0aybDFOHZ43bxTEgDDz25zjab4kAs4MEd3ClDNSNQx5wHcR7NLg1E5DzCjp12tDcQ2j;
      var1.clear();
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0516 var1) {
      List var10000 = this.m$$6kCqgAQBp52oM5Uajvv7zFhsmfVB1E0aybDFOHZ43bxTEgDDz25zjab4kAs4MEd3ClDNSNQx5wHcR7NLg1E5DzCjp12tDcQ2j;
      Consumer<MioType0126> lambdaLocal9 = MioType0126::m$$NwCasRiFSHiauOh6hDuYtai5Fid8IYB1VIh87MiqCDYdnJv9kMTXNtYkBgOuDOv6Pj3VgZHKgFOVzYXOSWCHWikBsIQfyw2WU;
      List var8 = var10000;
      var8.forEach(lambdaLocal9);
      var10000 = this.m$$6kCqgAQBp52oM5Uajvv7zFhsmfVB1E0aybDFOHZ43bxTEgDDz25zjab4kAs4MEd3ClDNSNQx5wHcR7NLg1E5DzCjp12tDcQ2j;
      Predicate<MioType0126> lambdaLocal11 = var0 -> {
         int var2x = -1784913627;
         MioType0126 var1x = var0;
         return var1x.m$$TWwMOIZjWqjkkEGFjyXOAlk3bp9vbyKxwgzZjEKBQWFGGG1z91PE94Z1qb8xDrTvfio0KOIh5AAWvmAi4itBPLV7ZlUy0wIGO(var2x) >= 6000;
      };
      List var10 = var10000;
      var10.removeIf(lambdaLocal11);
      MioType0557 var60 = this.m$$8rAwGlQrsk36NnAd6UTfea1phZpwzkHOZcV0toOOp1lTHRAEP6QxnKiPh5epGsCDsnWl4J2QsNj5cIVvRDKnNryt4GPDsOuaE;
      MioType0042 var12 = this.m$$EJh69zHYIDn6M6vtrMaXmd3YrrPHeE4JkvKBNrKu5sxpxTgb4qKigWibdKPjpN6Lj5CmAPmQWjIaz6EQ1FAuMKik29Iv5m6oB;
      Float var13 = (Float)var12.getValue();
      double var10001 = var13.floatValue();
      TimeUnit var17 = TimeUnit.SECONDS;
      double var15 = var10001;
      MioType0557 var14 = var60;
      if (var14.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var15, var17)) {
         int var2 = 0;
         ClientWorld var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
         Iterable var19 = var18.getEntities();
         Iterator var3 = var19.iterator();

         label50:
         while (true) {
            Iterator var20 = var3;
            if (!var20.hasNext()) {
               break;
            }

            Iterator var21 = var3;
            Entity var4 = (Entity)var21.next();
            if (var4 instanceof LivingEntity var5) {
               List var22 = this.m$$6kCqgAQBp52oM5Uajvv7zFhsmfVB1E0aybDFOHZ43bxTEgDDz25zjab4kAs4MEd3ClDNSNQx5wHcR7NLg1E5DzCjp12tDcQ2j;
               Iterator var6 = var22.iterator();

               while (true) {
                  Iterator var23 = var6;
                  if (!var23.hasNext()) {
                     int var29 = 451019991;
                     LivingEntity var28 = var5;
                     AutoBreedModule var27 = this;
                     if (!var27.m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var28, var29)) {
                        break;
                     }

                     ClientPlayerEntity var31 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     LivingEntity var30 = var5;
                     float var61 = ((Entity)var30).distanceTo((Entity)var31);
                     MioType0042 var32 = this.m$$YDTWhIZAbaWz2MazPFDg50DbxlOhjzT10u1OPk80ebwas2qMTNISdZrbLvC3d0YRfFNx5OUCHcnFmAeM98faD2FTMZp8dUUXL;
                     Float var33 = (Float)var32.getValue();
                     if (!(var61 <= var33)) {
                        break;
                     }

                     int var35 = -1572726856;
                     LivingEntity var34 = var5;
                     Predicate var62 = m$$AMN71RvqEGcWfZeS3juoiW5zF7SjsgFrx6yxM8mwYvtvXRjmBk88C2FtcVXSbctJuUpmtqVuZtRsfyUe6Ih9I6gaMeaaBEMx1(
                        (Entity)var34, var35
                     );
                     int var37 = 140598435;
                     Predicate var36 = var62;
                     int var57 = MioType1253.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var36, var37);
                     if (var57 == -1) {
                        return;
                     }

                     LivingEntity var38 = var5;
                     Box var39 = ((Entity)var38).getBoundingBox();
                     Vec3d var58 = var39.getCenter();
                     if (var58 == null) {
                        break;
                     }

                     int var41 = -1456070922;
                     int var40 = var57;
                     MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var40, var41);
                     Hand var43 = Hand.MAIN_HAND;
                     LivingEntity var42 = var5;
                     MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Entity)var42, var43);
                     var10000 = this.m$$6kCqgAQBp52oM5Uajvv7zFhsmfVB1E0aybDFOHZ43bxTEgDDz25zjab4kAs4MEd3ClDNSNQx5wHcR7NLg1E5DzCjp12tDcQ2j;
                     MioType0126 var45 = new MioType0126(var5);
                     List var44 = var10000;
                     var44.add(var45);
                     var2++;
                     MioType0042 var46 = this.m$$ishBDNO7dR7yplSXCBayCHFt1PCkirFgRIEYLJXHHAUUYM4ca0FK3Ytmwlcd9wKdsxO7pGHO4hq7IsaX9CCOfYI79qOOUzCS6;
                     Boolean var47 = (Boolean)var46.getValue();
                     if (var47) {
                        MioType0626 var64 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
                        int var49 = 628622988;
                        Vec3d var48 = var58;
                        float[] var65 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(
                           var48, var49
                        );
                        byte var52 = 5;
                        float[] var51 = var65;
                        MioType0626 var50 = var64;
                        var50.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var51, var52);
                     }

                     MioType0042 var53 = this.m$$psuA4YOJiWk3dTrU001gZV6IWjr2XZu7xYn18KouGIFsA0yp52So39rRtIDPSAtNsCl5YRp9V3NSGz4aDZvUH8hOrg1h80tra;
                     Integer var54 = (Integer)var53.getValue();
                     if (var2 >= var54) {
                        break label50;
                     }
                     break;
                  }

                  Iterator var24 = var6;
                  MioType0126 var7 = (MioType0126)var24.next();
                  int var26 = 527174916;
                  MioType0126 var25 = var7;
                  if (var5 == var25.m$$6iRAgSNb0gGQzWlyMXsui7xFhXl3g3D2L51Ewk0sJQEdmqLKydv8LZPhCZLSiYwdjqw8kXybDSkDrDKPxX2ZOQLQ9e1YiADRm(var26)) {
                     break;
                  }
               }
            }
         }

         int var56 = -1036018400;
         MioType0557 var55 = this.m$$8rAwGlQrsk36NnAd6UTfea1phZpwzkHOZcV0toOOp1lTHRAEP6QxnKiPh5epGsCDsnWl4J2QsNj5cIVvRDKnNryt4GPDsOuaE;
         var55.reset(var56);
      }
   }

   private static java.util.function.Predicate<net.minecraft.item.ItemStack> m$$AMN71RvqEGcWfZeS3juoiW5zF7SjsgFrx6yxM8mwYvtvXRjmBk88C2FtcVXSbctJuUpmtqVuZtRsfyUe6Ih9I6gaMeaaBEMx1(Entity var0, int var1) {
      if (var0 instanceof AllayEntity) {
         return var0x -> {
            Item var2x = Items.AMETHYST_SHARD;
            ItemStack var1x = var0x;
            return var1x.isOf(var2x);
         };
      } else if (var0 instanceof ParrotEntity) {
         return var0x -> {
            Item var4 = Items.BEETROOT_SEEDS;
            Item var3 = Items.PUMPKIN_SEEDS;
            Item var2x = Items.MELON_SEEDS;
            Item var1x = Items.WHEAT_SEEDS;
            List var10000 = List.of(var1x, var2x, var3, var4);
            ItemStack var5 = var0x;
            Item var7 = var5.getItem();
            List var6 = var10000;
            return var6.contains(var7);
         };
      } else {
         return var0 instanceof AnimalEntity var2 ? var2::isBreedingItem : var0x -> false;
      }
   }

   private boolean m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(LivingEntity var1, int var2) {
      Object var12 = var1;
      if (((LivingEntity)var12).isBaby()) {
         return false;
      }

      return switch (var1) {
         case WolfEntity var5 -> {
            MioType0042 var14 = this.m$$k2E3qLjs31pqxeRVijO27nR3YoePBo2mZVQSiE0inkRKMeMzzgGG5xKFpXSlY7nTIKdzii1UYLzFyzqrvRUTFKZZ95BlLg3ZV;
            Boolean var15 = (Boolean)var14.getValue();
            yield var15;
         }
         case CatEntity var6 -> {
            MioType0042 var16 = this.m$$BcsfYGhXZVKBBzEdQ4ATLXoe9zrMHHXFatWxjdTyRciQMgsCGfEf4U35BZWdTSJ3g2Kvzk2Z5skBTsu2RUpW4ZflkJpatsKfd;
            Boolean var17 = (Boolean)var16.getValue();
            yield var17;
         }
         case ParrotEntity var7 -> {
            MioType0042 var18 = this.m$$0EWM6gtZVlI4HVN2RhfcKs6YhFxziKYKoXBDrIpphGRV6YzXYLdu9rFGYzHLyhJig7v5O8DeRJa59yOlDLXWANOGDSSyfiJck;
            Boolean var19 = (Boolean)var18.getValue();
            yield var19;
         }
         case DonkeyEntity var8 -> {
            MioType0042 var20 = this.m$$ZhhAFIkndagLumKOQ268EijPRoD7vyKwOqu76l0G7rF2fISQQT8tKH1TXcpDxiGjttahuU56OG6FTG4tfEXmnhvd4ro5PUzjv;
            Boolean var21 = (Boolean)var20.getValue();
            yield var21;
         }
         case HorseEntity var9 -> {
            MioType0042 var22 = this.m$$w1zhrCv3XJuxbxWAWzGnWAUnlG4HpHr5IjYh8T2znQ7QskCxki6vDfKMKJz7LPZCcGickzQSiuZODQ9YFb0JxuUm28HxlAmUt;
            Boolean var23 = (Boolean)var22.getValue();
            yield var23;
         }
         case AllayEntity var10 -> {
            MioType0042 var24 = this.m$$3z14LYCKY91OtHPrrOOztIafnL4WAK1nJf2FrFxU2CV22nJNQPG26ATUYPotVduvvNIgrxOEmu56Tya1qNobCyihpeVau1keG;
            Boolean var25 = (Boolean)var24.getValue();
            yield var25;
         }
         case AnimalEntity var11 -> {
            MioType0042 var26 = this.m$$MM7qxHY1RSNc0TW99HsX8MO9q3XiVFJXS6NzkWl5wydNCfuUbgndAvz83Oe5ItYmaw1gllYUyIDbCoWZHNbxYXg0fUcFTBntt;
            Boolean var27 = (Boolean)var26.getValue();
            yield var27;
         }
         default -> false;
      };
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AutoBreed";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Breeds animals in between each other automatically.";
   }
}
