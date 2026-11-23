package me.mioclient;

import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Vec3d;

public class AutoNameTagModule extends Module {
   public MioType0042 m$$K5jjbBI7iDkfGHlEL3exPa9ytYujPHNuJu39T3lSO1x2jryQOCFvUPtMBDEsv36zbDvNlnDHImZ7ftpTECOQGkKIdd5v65JWG;
   private MioType0042 m$$inmjpvJYtSnox6B2cn0EN6OL6FgyV4BlO2wtQBvVE1wXueb2NB2lw5PkcfAqCIzmqmVREsWAevFsCs0qrHcukPR3S3ZVILakQ;
   private MioType0042 m$$GGWvIvHIICDumH6jfIf0o4vFXR2GpAG34ErWjGrjTcoZpyltGzuNa4QJf7PJUaTtn17dCHuWJdJ6iUmcZhwzySQLzG42BJ4ko;
   private MioType0042 m$$6HbhL0yqnX7OEInQwDjBFOn20BfT1ShfyN8tXeRkUk79A1phJmdWTTPl50rwicbKt4y041PzInU27OkLutFEAGZ09rA1FzxKD;
   private MioType0042 m$$soEUHJIaZF0Em6a1JozWbAgh2ojdMp3zLdQ9EH12eFwd5UMErfZ1saKBKLXDTy6G4u6VQ6dpyBUM87hbUfXhOUors6q3ai54k;
   private MioType0042 m$$E1XyD1B1jkMXk2t96OJQnkvbItYMkufj0HdORqzOGp37CYZt4QI8V6QKeeCHyLpFHb6AqVuSj2my6UOl6RQrszUHMvGbJhzYN;
   private MioType0042 m$$EcG4CpHZS3eKOzpXTrWj5pkGQAIYG7ohRijkY0x4pp0ywC25HQIVXinJ35hO9F9wN2DhP25TDCixLTu4MqdtMwOrNXYWFk16v;
   private final MioType0557 m$$mLAJKetKrPTT6ybO1bcNN24xcwdxYV9qeKSf6ioYYEbutm79ObrOqG1iOtx8cYSodcr7SMc1A0hZa1WyRVsonurqMrWWWJv2I;

   public AutoNameTagModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
      AutoNameTagModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$mLAJKetKrPTT6ybO1bcNN24xcwdxYV9qeKSf6ioYYEbutm79ObrOqG1iOtx8cYSodcr7SMc1A0hZa1WyRVsonurqMrWWWJv2I = new MioType0557();
   }

   @MioContract0703
   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0515 var1) {
      MioType0515 var7 = var1;
      if (var7.m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ() != MioEnum0880.Post) {
         MioType0557 var10000 = this.m$$mLAJKetKrPTT6ybO1bcNN24xcwdxYV9qeKSf6ioYYEbutm79ObrOqG1iOtx8cYSodcr7SMc1A0hZa1WyRVsonurqMrWWWJv2I;
         MioType0042 var8 = this.m$$soEUHJIaZF0Em6a1JozWbAgh2ojdMp3zLdQ9EH12eFwd5UMErfZ1saKBKLXDTy6G4u6VQ6dpyBUM87hbUfXhOUors6q3ai54k;
         Float var9 = (Float)var8.getValue();
         double var10001 = var9.floatValue();
         TimeUnit var13 = TimeUnit.SECONDS;
         double var11 = var10001;
         MioType0557 var10 = var10000;
         if (var10.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11, var13)) {
            Predicate<ItemStack> var63 = this::m$$tPGyk1Tzo5VjMf1BV6Fnsr7N05IVHPnSubjcYBOv3eXWukGSCWPQEKIVfEPgs5hjVLY0GC7JyeodLOQ6ZfWgsgPlsczHnneAW;
            int var15 = 140598435;
            Predicate<ItemStack> lambdaLocal14 = var63;
            int var2 = MioType1253.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(lambdaLocal14, var15);
            ClientPlayerEntity var16 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            PlayerInventory var17 = ((PlayerEntity)var16).getInventory();
            int var3 = var17.getSelectedSlot();
            int var4 = 0;
            MioType0042 var18 = this.m$$EcG4CpHZS3eKOzpXTrWj5pkGQAIYG7ohRijkY0x4pp0ywC25HQIVXinJ35hO9F9wN2DhP25TDCixLTu4MqdtMwOrNXYWFk16v;
            if (var18.getValue() != MioEnum0127.NONE) {
               int var20 = -1456070922;
               int var19 = var2;
               MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var19, var20);
            }

            ClientWorld var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            Iterable var22 = var21.getEntities();
            Iterator var5 = var22.iterator();

            while (true) {
               Iterator var23 = var5;
               if (!var23.hasNext()) {
                  break;
               }

               Iterator var24 = var5;
               Entity var6 = (Entity)var24.next();
               ClientPlayerEntity var25 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               ItemStack var27 = ((LivingEntity)var25).getMainHandStack();
               AutoNameTagModule var26 = this;
               if (!var26.m$$tPGyk1Tzo5VjMf1BV6Fnsr7N05IVHPnSubjcYBOv3eXWukGSCWPQEKIVfEPgs5hjVLY0GC7JyeodLOQ6ZfWgsgPlsczHnneAW(var27)) {
                  break;
               }

               MioType0042 var28 = this.m$$inmjpvJYtSnox6B2cn0EN6OL6FgyV4BlO2wtQBvVE1wXueb2NB2lw5PkcfAqCIzmqmVREsWAevFsCs0qrHcukPR3S3ZVILakQ;
               MioEnum1089 var64 = (MioEnum1089)var28.getValue();
               Entity var29 = var6;
               EntityType var68 = var29.getType();
               MioType0042 var32 = this.m$$K5jjbBI7iDkfGHlEL3exPa9ytYujPHNuJu39T3lSO1x2jryQOCFvUPtMBDEsv36zbDvNlnDHImZ7ftpTECOQGkKIdd5v65JWG;
               EntityType var31 = var68;
               MioEnum1089 var30 = var64;
               if (var30.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var31, var32)
                  && !(var6 instanceof PlayerEntity)) {
                  ClientPlayerEntity var33 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  ItemStack var34 = ((LivingEntity)var33).getMainHandStack();
                  Text var35 = var34.getName();
                  String var65 = var35.getString();
                  Entity var36 = var6;
                  String var69;
                  if (var36.hasCustomName()) {
                     Entity var37 = var6;
                     Text var38 = var37.getCustomName();
                     var69 = var38.getString();
                  } else {
                     var69 = "";
                  }

                  String var40 = var69;
                  String var39 = var65;
                  if (!var39.equalsIgnoreCase(var40)) {
                     ClientPlayerEntity var41 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     Vec3d var66 = ((Entity)var41).getEyePos();
                     Entity var42 = var6;
                     Vec3d var44 = var42.getEntityPos();
                     Vec3d var43 = var66;
                     double var67 = var43.distanceTo(var44);
                     MioType0042 var45 = this.m$$GGWvIvHIICDumH6jfIf0o4vFXR2GpAG34ErWjGrjTcoZpyltGzuNa4QJf7PJUaTtn17dCHuWJdJ6iUmcZhwzySQLzG42BJ4ko;
                     Float var46 = (Float)var45.getValue();
                     if (!(var67 > var46.floatValue())) {
                        Hand var48 = Hand.MAIN_HAND;
                        Entity var47 = var6;
                        MioType1431.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var47, var48);
                        var4++;
                        MioType0042 var49 = this.m$$E1XyD1B1jkMXk2t96OJQnkvbItYMkufj0HdORqzOGp37CYZt4QI8V6QKeeCHyLpFHb6AqVuSj2my6UOl6RQrszUHMvGbJhzYN;
                        Boolean var50 = (Boolean)var49.getValue();
                        if (var50) {
                           Entity var51 = var6;
                           Vec3d var70 = var51.getEntityPos();
                           int var53 = 628622988;
                           Vec3d var52 = var70;
                           float[] var55 = MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(
                              var52, var53
                           );
                           MioType0515 var54 = var1;
                           var54.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var55);
                        }

                        MioType0042 var56 = this.m$$6HbhL0yqnX7OEInQwDjBFOn20BfT1ShfyN8tXeRkUk79A1phJmdWTTPl50rwicbKt4y041PzInU27OkLutFEAGZ09rA1FzxKD;
                        Integer var57 = (Integer)var56.getValue();
                        if (var4 >= var57) {
                           break;
                        }
                     }
                  }
               }
            }

            MioType0042 var58 = this.m$$EcG4CpHZS3eKOzpXTrWj5pkGQAIYG7ohRijkY0x4pp0ywC25HQIVXinJ35hO9F9wN2DhP25TDCixLTu4MqdtMwOrNXYWFk16v;
            if (var58.getValue() == MioEnum0127.SILENT) {
               int var60 = -1456070922;
               int var59 = var3;
               MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var59, var60);
            }

            int var62 = -1036018400;
            MioType0557 var61 = this.m$$mLAJKetKrPTT6ybO1bcNN24xcwdxYV9qeKSf6ioYYEbutm79ObrOqG1iOtx8cYSodcr7SMc1A0hZa1WyRVsonurqMrWWWJv2I;
            var61.reset(var62);
         }
      }
   }

   private boolean m$$tPGyk1Tzo5VjMf1BV6Fnsr7N05IVHPnSubjcYBOv3eXWukGSCWPQEKIVfEPgs5hjVLY0GC7JyeodLOQ6ZfWgsgPlsczHnneAW(ItemStack var1) {
      Item var3 = Items.NAME_TAG;
      ItemStack var2 = var1;
      if (var2.isOf(var3)) {
         ComponentType var5 = DataComponentTypes.CUSTOM_NAME;
         ItemStack var4 = var1;
         if (((ComponentHolder)var4).contains(var5)) {
            return true;
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AutoNameTag";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Will use name tags on nearby entities.";
   }
}
