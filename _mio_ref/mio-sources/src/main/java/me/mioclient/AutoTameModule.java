package me.mioclient;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Tameable;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.CatEntity;
import net.minecraft.entity.passive.ParrotEntity;
import net.minecraft.entity.passive.TameableEntity;
import net.minecraft.entity.passive.WolfEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

public class AutoTameModule extends Module {
   private MioType0042 m$$UJ9p9VtqjqURlOSl7OWsDMhOjjgZqVxWYo4LPNQBirjIziPMMVvHs8E5VDuL7NHLnF1E63dd3ly8o9fKwGdd7uqRyhJVbXS8X;
   private MioType0042 m$$kwSPYFlp5bAJrAwz3G7s3ezfVUY2qL6SyCPRJkvlSNHuZ4DLQV5dgYYld0FoLL1VGZJRdsKyRmlcipaF27zPVV7WHK9eabaFg;
   private MioType0042 m$$fPhrQcQWmV4gRUU5oihvehruYOof7veCv2FF0ofwytkXRn3LqXja8tptZ9xcxeItkNcA3pY78qKfieeZ4ryuK3jZUQYefWxjE;
   private MioType0042 m$$jc12fTnzR8pJ7YBbzVjpH2JqfLDMb6rCk8jhXjb5L0qYYJOkQSwv2q0gxNtTvD8EdlUSFD4sJ7DRjE5X4zzQA3vMoo6UufRLv;
   private MioType0042 m$$paAKO6FtiwRTAoxGPKtlfwf5uUocyRtQcBkn3Ml2dgxLmfMTX5RUsQ8Sk8iYWUWouqj9ujoC25TZ1aUs3XCJ0NXILMHmYW4VZ;
   private MioType0042 m$$27sWvgs7Y91MlX1C3S2DRSAs6TX5uZ86WIOq2bMMWHLSoDnqnCzZLECmtuRoef43YX7wlCLYPaa5bWwP3iFlWdy54ITFnNttn;
   private MioType0042 m$$smHP9llSiiKCAtUqO0XIPWB5JSr1QCGIS2J7KPG2EiqXuZrIlqoowKZx4f4EG5SMszTkZoIw129ube1XOkRvJXkMvDXP9pzQw;
   private MioType0042 m$$R4qusm5MbGRaXje6IhK5FRSm3ABAwNxuV4N64iMScC52b5FlcYyX4qa6VwOIheEK4sitaLVjLBRVZwQQnqFG3obO7TN89GsUL;
   private MioType0042 m$$rVRZ9KbCyHYV2KnpameR6IOyPBHx1pleMOu6puZwTvtlk5kp2sWZnLRcSmGGlZws4CnwVN82hYo8sblLHcsAQck1P1oXlNn3U;
   private final MioType0557 m$$8eAOAlja9eUJC0HVV9vrJEaTPluqymiFKX4XClkS5YgSAq74RissDsyDG0saPgKkpUuvKNO7C8YkLPe7i5UOPDxt0V5bwXQCJ;

   public AutoTameModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
      AutoTameModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$8eAOAlja9eUJC0HVV9vrJEaTPluqymiFKX4XClkS5YgSAq74RissDsyDG0saPgKkpUuvKNO7C8YkLPe7i5UOPDxt0V5bwXQCJ = new MioType0557();
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0515 var1) {
      MioType0515 var7 = var1;
      if (var7.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() != MioEnum0880.Post) {
         MioType0557 var10000 = this.m$$8eAOAlja9eUJC0HVV9vrJEaTPluqymiFKX4XClkS5YgSAq74RissDsyDG0saPgKkpUuvKNO7C8YkLPe7i5UOPDxt0V5bwXQCJ;
         MioType0042 var8 = this.m$$jc12fTnzR8pJ7YBbzVjpH2JqfLDMb6rCk8jhXjb5L0qYYJOkQSwv2q0gxNtTvD8EdlUSFD4sJ7DRjE5X4zzQA3vMoo6UufRLv;
         Float var9 = (Float)var8.getValue();
         double var10001 = var9.floatValue();
         TimeUnit var13 = TimeUnit.SECONDS;
         double var11 = var10001;
         MioType0557 var10 = var10000;
         if (var10.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11, var13)) {
            int var2 = 0;
            ClientWorld var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            Iterable var15 = var14.getEntities();
            Iterator var3 = var15.iterator();

            while (true) {
               Iterator var16 = var3;
               if (!var16.hasNext()) {
                  break;
               }

               Iterator var17 = var3;
               Entity var4 = (Entity)var17.next();
               if (var4 instanceof TameableEntity var5) {
                  TameableEntity var19 = var5;
                  AutoTameModule var18 = this;
                  if (var18.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var19)) {
                     ClientPlayerEntity var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     Entity var20 = var4;
                     float var37 = var20.distanceTo((Entity)var21);
                     MioType0042 var22 = this.m$$kwSPYFlp5bAJrAwz3G7s3ezfVUY2qL6SyCPRJkvlSNHuZ4DLQV5dgYYld0FoLL1VGZJRdsKyRmlcipaF27zPVV7WHK9eabaFg;
                     Float var23 = (Float)var22.getValue();
                     if (var37 <= var23) {
                        MioType0042 var24 = this.m$$UJ9p9VtqjqURlOSl7OWsDMhOjjgZqVxWYo4LPNQBirjIziPMMVvHs8E5VDuL7NHLnF1E63dd3ly8o9fKwGdd7uqRyhJVbXS8X;
                        AutoTameModule.MioEnum0129 var38 = (AutoTameModule.MioEnum0129)var24.getValue();
                        TameableEntity var26 = var5;
                        AutoTameModule.MioEnum0129 var25 = var38;
                        Vec3d var6 = var25.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var26);
                        if (var6 != null) {
                           var2++;
                           MioType0042 var27 = this.m$$paAKO6FtiwRTAoxGPKtlfwf5uUocyRtQcBkn3Ml2dgxLmfMTX5RUsQ8Sk8iYWUWouqj9ujoC25TZ1aUs3XCJ0NXILMHmYW4VZ;
                           Boolean var28 = (Boolean)var27.getValue();
                           if (var28) {
                              int var30 = 628622988;
                              Vec3d var29 = var6;
                              float[] var32 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(
                                 var29, var30
                              );
                              MioType0515 var31 = var1;
                              var31.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var32);
                           }

                           MioType0042 var33 = this.m$$fPhrQcQWmV4gRUU5oihvehruYOof7veCv2FF0ofwytkXRn3LqXja8tptZ9xcxeItkNcA3pY78qKfieeZ4ryuK3jZUQYefWxjE;
                           Integer var34 = (Integer)var33.getValue();
                           if (var2 >= var34) {
                              break;
                           }
                        }
                     }
                  }
               }
            }

            int var36 = -1036018400;
            MioType0557 var35 = this.m$$8eAOAlja9eUJC0HVV9vrJEaTPluqymiFKX4XClkS5YgSAq74RissDsyDG0saPgKkpUuvKNO7C8YkLPe7i5UOPDxt0V5bwXQCJ;
            var35.reset(var36);
         }
      }
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(TameableEntity var1) {
      if (var1 instanceof CatEntity) {
         MioType0042 var2 = this.m$$R4qusm5MbGRaXje6IhK5FRSm3ABAwNxuV4N64iMScC52b5FlcYyX4qa6VwOIheEK4sitaLVjLBRVZwQQnqFG3obO7TN89GsUL;
         Boolean var3 = (Boolean)var2.getValue();
         if (var3) {
            return true;
         }
      }

      if (var1 instanceof WolfEntity) {
         MioType0042 var4 = this.m$$smHP9llSiiKCAtUqO0XIPWB5JSr1QCGIS2J7KPG2EiqXuZrIlqoowKZx4f4EG5SMszTkZoIw129ube1XOkRvJXkMvDXP9pzQw;
         Boolean var5 = (Boolean)var4.getValue();
         if (var5) {
            return true;
         }
      }

      if (var1 instanceof ParrotEntity) {
         MioType0042 var6 = this.m$$rVRZ9KbCyHYV2KnpameR6IOyPBHx1pleMOu6puZwTvtlk5kp2sWZnLRcSmGGlZws4CnwVN82hYo8sblLHcsAQck1P1oXlNn3U;
         Boolean var7 = (Boolean)var6.getValue();
         if (var7) {
            return true;
         }
      }

      return false;
   }

   private static java.util.function.Predicate<net.minecraft.item.ItemStack> m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(TameableEntity var0) {
      if (var0 instanceof WolfEntity) {
         return var0x -> {
            Item var2 = Items.BONE;
            ItemStack var1 = var0x;
            return var1.isOf(var2);
         };
      } else {
         return var0 instanceof ParrotEntity ? var0x -> {
            Item var4 = Items.BEETROOT_SEEDS;
            Item var3 = Items.PUMPKIN_SEEDS;
            Item var2 = Items.MELON_SEEDS;
            Item var1 = Items.WHEAT_SEEDS;
            List var10000 = List.of(var1, var2, var3, var4);
            ItemStack var5 = var0x;
            Item var7 = var5.getItem();
            List var6 = var10000;
            return var6.contains(var7);
         } : var0::isBreedingItem;
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AutoTame";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Automatically interacts with tame-able entities.";
   }

   private enum MioEnum0129 implements MioContract1193 {
      TAME("Tame") {
         @Override
         Vec3d m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(TameableEntity var1) {
            TameableEntity var3 = var1;
            if (((Tameable)var3).getOwner() != null) {
               return null;
            }

            TameableEntity var4 = var1;
            Predicate var10000 = AutoTameModule.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var4);
            int var6 = 140598435;
            Predicate var5 = var10000;
            int var2 = MioType1253.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var5, var6);
            if (var2 == -1) {
               return null;
            }

            int var8 = -1456070922;
            int var7 = var2;
            MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var7, var8);
            Hand var10 = Hand.MAIN_HAND;
            TameableEntity var9 = var1;
            MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Entity)var9, var10);
            TameableEntity var11 = var1;
            Box var12 = ((Entity)var11).getBoundingBox();
            return var12.getCenter();
         }

         private static CrashException a(CrashException var0) {
            return var0;
         }
      },
      SIT("Sit") {
         @Override
         Vec3d m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(TameableEntity var1) {
            TameableEntity var2 = var1;
            if (!var2.isInSittingPose()) {
               TameableEntity var3 = var1;
               if (!var3.isSitting()) {
                  TameableEntity var4 = var1;
                  if (MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
                     == ((Tameable)var4).getOwner()) {
                     ClientPlayerEntity var5 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh
                        .player;
                     ItemStack var7 = ((LivingEntity)var5).getMainHandStack();
                     TameableEntity var6 = var1;
                     if (!((AnimalEntity)var6).isBreedingItem(var7)) {
                        Hand var9 = Hand.MAIN_HAND;
                        TameableEntity var8 = var1;
                        MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Entity)var8, var9);
                        TameableEntity var10 = var1;
                        Box var11 = ((Entity)var10).getBoundingBox();
                        return var11.getCenter();
                     }
                  }
               }
            }

            return null;
         }

         private static CrashException a(CrashException var0) {
            return var0;
         }
      },
      STAND("Stand") {
         @Override
         Vec3d m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(TameableEntity var1) {
            TameableEntity var2 = var1;
            if (!var2.isInSittingPose()) {
               TameableEntity var3 = var1;
               if (!var3.isSitting()) {
                  return null;
               }
            }

            TameableEntity var4 = var1;
            if (MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player
               == ((Tameable)var4).getOwner()) {
               ClientPlayerEntity var5 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               ItemStack var7 = ((LivingEntity)var5).getMainHandStack();
               TameableEntity var6 = var1;
               if (!((AnimalEntity)var6).isBreedingItem(var7)) {
                  Hand var9 = Hand.MAIN_HAND;
                  TameableEntity var8 = var1;
                  MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Entity)var8, var9);
                  TameableEntity var10 = var1;
                  Box var11 = ((Entity)var10).getBoundingBox();
                  return var11.getCenter();
               }
            }

            return null;
         }

         private static CrashException a(CrashException var0) {
            return var0;
         }
      };

      private final String m$$TifKuJj1c4RaHCnoddT3OrhRWMASQKmXFfeFpbUO187meEbWDAOcuSl28k7ZYB5RujLUDbGp0i6kexM1CRr8Ve7zFFZ27ljQ4;

      MioEnum0129(String var3) {
         this.m$$TifKuJj1c4RaHCnoddT3OrhRWMASQKmXFfeFpbUO187meEbWDAOcuSl28k7ZYB5RujLUDbGp0i6kexM1CRr8Ve7zFFZ27ljQ4 = var3;
      }

      @Override
      public String getName() {
         return this.m$$TifKuJj1c4RaHCnoddT3OrhRWMASQKmXFfeFpbUO187meEbWDAOcuSl28k7ZYB5RujLUDbGp0i6kexM1CRr8Ve7zFFZ27ljQ4;
      }

      abstract Vec3d m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(TameableEntity var1);

      // $VF: synthetic method
      private static AutoTameModule.MioEnum0129[] m$$BmkBY6TrRp5aEScsHiDMFL7NAvozQr5rvaADH5PDOy7y6b9WL1sDmGd87iUH54lvtfgJqDdPVMzN2m7dMDDfAnqkBYj9jmSAV() {
         return new AutoTameModule.MioEnum0129[]{TAME, SIT, STAND};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private AutoTameModule m$$RWboFQJdL1tnG94gtuFxyPohKXdsIxZ4p5r8Y0SLYKrnv7STwUse5GnTrHWkKRopHc75Un2N5vjNF7RkspvXHSszjwg2TtAt3;

      public VisibilityRule01(AutoTameModule var1) {
         this.m$$RWboFQJdL1tnG94gtuFxyPohKXdsIxZ4p5r8Y0SLYKrnv7STwUse5GnTrHWkKRopHc75Un2N5vjNF7RkspvXHSszjwg2TtAt3 = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$RWboFQJdL1tnG94gtuFxyPohKXdsIxZ4p5r8Y0SLYKrnv7STwUse5GnTrHWkKRopHc75Un2N5vjNF7RkspvXHSszjwg2TtAt3.m$$27sWvgs7Y91MlX1C3S2DRSAs6TX5uZ86WIOq2bMMWHLSoDnqnCzZLECmtuRoef43YX7wlCLYPaa5bWwP3iFlWdy54ITFnNttn;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private AutoTameModule m$$yQ8c2f18fDEPnO6x2HT29GQzQWDqr3c7p8nLg1JuJc1Gg3CInx2efVEevcJGdsDGDyY5zmVamBWt21y4HZjepEwDYRjIwQK5G;

      public VisibilityRule02(AutoTameModule var1) {
         this.m$$yQ8c2f18fDEPnO6x2HT29GQzQWDqr3c7p8nLg1JuJc1Gg3CInx2efVEevcJGdsDGDyY5zmVamBWt21y4HZjepEwDYRjIwQK5G = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$yQ8c2f18fDEPnO6x2HT29GQzQWDqr3c7p8nLg1JuJc1Gg3CInx2efVEevcJGdsDGDyY5zmVamBWt21y4HZjepEwDYRjIwQK5G.m$$27sWvgs7Y91MlX1C3S2DRSAs6TX5uZ86WIOq2bMMWHLSoDnqnCzZLECmtuRoef43YX7wlCLYPaa5bWwP3iFlWdy54ITFnNttn;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule03 implements Predicate {
      private AutoTameModule m$$jnRI9I36AwIPTwDnH03vG3GCaVKLop2f7Ye1c8pX5IJK9STaE96tipm8TfwRkUX2j4Z9fxBH63s8IkzeUkJX9yxHpbtPvPqAd;

      public VisibilityRule03(AutoTameModule var1) {
         this.m$$jnRI9I36AwIPTwDnH03vG3GCaVKLop2f7Ye1c8pX5IJK9STaE96tipm8TfwRkUX2j4Z9fxBH63s8IkzeUkJX9yxHpbtPvPqAd = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$jnRI9I36AwIPTwDnH03vG3GCaVKLop2f7Ye1c8pX5IJK9STaE96tipm8TfwRkUX2j4Z9fxBH63s8IkzeUkJX9yxHpbtPvPqAd.m$$27sWvgs7Y91MlX1C3S2DRSAs6TX5uZ86WIOq2bMMWHLSoDnqnCzZLECmtuRoef43YX7wlCLYPaa5bWwP3iFlWdy54ITFnNttn;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }
}
