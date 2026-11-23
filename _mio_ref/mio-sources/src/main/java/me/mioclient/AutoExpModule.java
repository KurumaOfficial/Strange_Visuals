package me.mioclient;

import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class AutoExpModule extends Module {
   private static AntiAimModule m$$W5pPv7dyALJWbvmFvCCtxKUcwaH67TCZ96KKVfMKSOzEDdwSGH3AfHUCoZYcUBXW2MsFj4d76fXAyoZeJFXqt7dHOaWDKk8i4;
   private static ElytraFlyModule elytrafly;
   public MioType0042 m$$CTDchprrFZIYG0tTvGJSMerKQf2ww5nVmG8e8Deg6DoKz66owa7e5zJ83OiBamjAtnGXTJwz1CHHPtZD0rXPZWhpxDESJE5y9;
   private MioType0042 m$$BIdsRRY56rL2YgkPB6ddLpkTMPMQW5hHv5gx53MBEP8LEJzzWrOdCcmHzw1jZz4gywO23o9VrmGjPNFwMGgpWjRevfUQT1WpC;
   private MioType0042 m$$IPXPMjwOBIfY1pfBPv44QkipXv1ZbT6uCA6APd97jMjHH3yDVA3cuwppjaiajDrL80VbidRa3mvn5wz2jMMWc6VpmZW1D32ci;
   private MioType0042 m$$DQ0fwb4lNWo9Y72e8eZ9vUWpNr71VdPX2ordkJj6bvXLuZo4xjtkeu5Et8VNEkrJ1z8kTRUdx1JN7Y2TmK21jutWHCEnoDg2k;
   private MioType0042 m$$Sy4V2Jv8AhRmIzc7WRNNXC3SayudytBofmorh2c5Qn4RVQrycFuShuR8GzjocEXZJF1grhoCWkPmpqaS526bPYZMx54LCCJ5j;
   private MioType0042 m$$VCaNFt5gjxCzH67bbURizbutuKYq7Ll6xRkYY7qQyCDBSJi0NLlj7RyjL27ck2oNMbZF5eKkXQ0sb5IaWsPjhFBs7MVigXhrX;
   private MioType0042 m$$vzzq48PqBq7C8Va2qKzQbA2x2IKQ7Zf5feNrLDr4jeRluXGfiYCpRE2Gn6wRvcEYMkHppSdGkoxWDsXyZW81VUYCcI9E6CFBQ;
   private MioType0042 m$$2iozwZX3h87mGQhekv2D2Tx17Msz9W17B1OIiUeyFfpBEX2KnPqlRM27F2wbVp1qjWTWekYArW05ovW39qJMc3a3BehDyW6u5;
   private MioType0042 m$$AToADOSeGODVQB460NA5tmRoLPfcVvMiqd2CZ97vkuhEwOc3DBylKDqHYtN8hFkk9qVGcCsoiyfOfaUSOLzAjtbEreyz0mEkL;
   private MioType0042 m$$dCsTsiccwDYNnO2aP5Mjx9rt8LvMYeAqy8u9xqsDQQuvTUN1D00CwcK0rQ9KDbYMqMkCcq9h9UGeE74JkH1wEaXr5Iy5HBXOx;
   private final MioType0557 m$$gZxg65QPzr2rvU70qrBohdPWUzCZA0RPBJMkIey0CZVImZt5N5zfRK5eewSuMPAd7NDN62wy4aI7YMtpBFVMp5xRCPTBuqq1V;
   private int m$$Ao9Qz0jQ2WphbYjKkSTPWmhiwvv8t5Z3VutiaRBfFkaxvJuJWHOLW7C3tEJKWhX88TuD3d2VKLiPLZQ87ZOsWoPzewlSJgJ8Q;
   private int m$$ZrdXgUTfnV99Z4RttCla8ynm0gys9NfZgg2QkpvjK9k5SqG7DaKB9MJjlB3y7zd9jmGJPBi57i9wk6QjQAgh6DwxBV5WDLppV;
   private int m$$ZVEGUbsMwTbvFscm8JgWs2KxVi2Ou7tJgMVXuE1WbEoDsQia2ed6gRYF0RrRxM3p0Hta6d3Onkc79ziy5F9uPx0xEA3aRiQGQ;
   private boolean m$$T07LUbi1dw4XnboZVX4Ml0XdusdjehpeUyiyobHAxZR3AEH46qOEfZveLIU5Fk3NtRDWaqDLcUuy3nGYpJPNtyymqgcVRkjA1;
   public boolean m$$VatZ3GwZfWgcPl7HHZW33ngASaKAPxp2kjpiPJYD7mMsEFp2h4bdVd6AV7WSYsUc6xfhMWsd2RhVaZvdUGQHIPkbZqRKDK6pJ;
   private static int protectionSeed = -586195164;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AutoExpModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.COMBAT);
      AutoExpModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$gZxg65QPzr2rvU70qrBohdPWUzCZA0RPBJMkIey0CZVImZt5N5zfRK5eewSuMPAd7NDN62wy4aI7YMtpBFVMp5xRCPTBuqq1V = new MioType0557();
      this.m$$VatZ3GwZfWgcPl7HHZW33ngASaKAPxp2kjpiPJYD7mMsEFp2h4bdVd6AV7WSYsUc6xfhMWsd2RhVaZvdUGQHIPkbZqRKDK6pJ = false;
   }

   @Override
   public void onEnable() {
      AutoExpModule var1 = this;
      if (!var1.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         MioType0042 var2 = this.m$$DQ0fwb4lNWo9Y72e8eZ9vUWpNr71VdPX2ordkJj6bvXLuZo4xjtkeu5Et8VNEkrJ1z8kTRUdx1JN7Y2TmK21jutWHCEnoDg2k;
         Boolean var3 = (Boolean)var2.getValue();
         if (var3) {
            int var5 = -1036018400;
            MioType0557 var4 = this.m$$gZxg65QPzr2rvU70qrBohdPWUzCZA0RPBJMkIey0CZVImZt5N5zfRK5eewSuMPAd7NDN62wy4aI7YMtpBFVMp5xRCPTBuqq1V;
            var4.reset(var5);
         }

         AntiAimModule var6 = (AntiAimModule)NativeBridge.module(AntiAimModule.class);
         if (var6.isToggled() && !this.m$$VatZ3GwZfWgcPl7HHZW33ngASaKAPxp2kjpiPJYD7mMsEFp2h4bdVd6AV7WSYsUc6xfhMWsd2RhVaZvdUGQHIPkbZqRKDK6pJ) {
            AntiAimModule var10000 = (AntiAimModule)NativeBridge.module(AntiAimModule.class);
            int var8 = -1887219177;
            AntiAimModule var7 = var10000;
            var7.m$$9XzW64oKT2YZPwg84ss4Ru7Auc3pXw65ALmFzeXj760gTucnn2SvAs1TZ6g4WFf3WHAeMOKwZZYzIwSYgDn4sVKHlDiIzDLBH(var8);
         }

         ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var10 = ((PlayerEntity)var9).getInventory();
         this.m$$ZVEGUbsMwTbvFscm8JgWs2KxVi2Ou7tJgMVXuE1WbEoDsQia2ed6gRYF0RrRxM3p0Hta6d3Onkc79ziy5F9uPx0xEA3aRiQGQ = var10.getSelectedSlot();
      }
   }

   @Override
   public void onDisable() {
      this.m$$T07LUbi1dw4XnboZVX4Ml0XdusdjehpeUyiyobHAxZR3AEH46qOEfZveLIU5Fk3NtRDWaqDLcUuy3nGYpJPNtyymqgcVRkjA1 = false;
      AutoExpModule var1 = this;
      if (var1.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         this.m$$ZrdXgUTfnV99Z4RttCla8ynm0gys9NfZgg2QkpvjK9k5SqG7DaKB9MJjlB3y7zd9jmGJPBi57i9wk6QjQAgh6DwxBV5WDLppV = MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
      } else {
         int var3 = -706159063;
         AutoExpModule var2 = this;
         var2.m$$iaM3N1cJOXkxukTaiiTH3NvPeyP29HQKMZST7YPAOOS5UmrJFXta0VQb0KmHNParTUIwtgfHaTpp6l2xGVO7oSxxTCvrqiqsa(var3);
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var5 = ((PlayerEntity)var4).getInventory();
         if (var5.getSelectedSlot() != this.m$$ZVEGUbsMwTbvFscm8JgWs2KxVi2Ou7tJgMVXuE1WbEoDsQia2ed6gRYF0RrRxM3p0Hta6d3Onkc79ziy5F9uPx0xEA3aRiQGQ) {
            MioType0042 var6 = this.m$$CTDchprrFZIYG0tTvGJSMerKQf2ww5nVmG8e8Deg6DoKz66owa7e5zJ83OiBamjAtnGXTJwz1CHHPtZD0rXPZWhpxDESJE5y9;
            if (var6.getValue() == AutoExpModule.MioEnum1435.NORMAL) {
               int var8 = -1456070922;
               int var7 = this.m$$ZVEGUbsMwTbvFscm8JgWs2KxVi2Ou7tJgMVXuE1WbEoDsQia2ed6gRYF0RrRxM3p0Hta6d3Onkc79ziy5F9uPx0xEA3aRiQGQ;
               MioType1253.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(var7, var8);
            }
         }
      }
   }

   @Override
   public String getInfo() {
      if (this.m$$VatZ3GwZfWgcPl7HHZW33ngASaKAPxp2kjpiPJYD7mMsEFp2h4bdVd6AV7WSYsUc6xfhMWsd2RhVaZvdUGQHIPkbZqRKDK6pJ) {
         return recoveredText$2();
      }

      Predicate<ItemStack> var10000 = var0 -> {
         Item var2x = Items.EXPERIENCE_BOTTLE;
         ItemStack var1x = var0;
         return var1x.isOf(var2x);
      };
      int var2 = -1219961081;
      Predicate<ItemStack> lambdaLocal1 = var10000;
      int var3 = MioType1253.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(lambdaLocal1, var2);
      return String.valueOf(var3);
   }

   @MioContract0703(m$$I0hpFmod054zNFNRNklViSn90N0i3NKPOnZB9GIsU6sDSjcruMRMswhF3QKYlhkv7XFgVbDqrDQCyPsJEeo0eEn1UO2qzMoXs = 250)
   private void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(MioType0516 var1) {
      this.m$$T07LUbi1dw4XnboZVX4Ml0XdusdjehpeUyiyobHAxZR3AEH46qOEfZveLIU5Fk3NtRDWaqDLcUuy3nGYpJPNtyymqgcVRkjA1 = false;
      int var9 = 1320580710;
      AutoExpModule var8 = this;
      if (!var8.m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3(var9)) {
         int var11 = 1513307379;
         AutoExpModule var10 = this;
         float[] var2 = var10.m$$b3gAFkuy4acqQNam4zGHIA3RePjnrOtQ07vhcRR4VOdWFxGeodB4z2aWedpXReyM2fN3wMK00QAYKBDIKiuXRdR8UR4hHd4Ga(var11);
         boolean var13 = false;
         Item var12 = Items.EXPERIENCE_BOTTLE;
         MioType1253.MioType1254 var3 = MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
            var12, var13
         );
         Item var15 = Items.EXPERIENCE_BOTTLE;
         ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         boolean var4 = ((LivingEntity)var14).isHolding(var15);
         if (!var4) {
            MioType1253.MioType1254 var16 = var3;
            if (!var16.m$$ZH20gWjdxubCOv4I14QKY2SugEl4bm03pL8PbmjNVjAxnaQKDz6gkaQKRFU8ktNJA3LrnDogJGXFyKhDsjNqxBuOokHCdI95S()) {
               int var18 = -1643353398;
               AutoExpModule var17 = this;
               if (var17.m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ(var18)) {
                  var4 = true;
               }
            }
         }

         label112: {
            MioType0042 var19 = this.m$$vzzq48PqBq7C8Va2qKzQbA2x2IKQ7Zf5feNrLDr4jeRluXGfiYCpRE2Gn6wRvcEYMkHppSdGkoxWDsXyZW81VUYCcI9E6CFBQ;
            Boolean var20 = (Boolean)var19.getValue();
            if (var20) {
               boolean var5 = true;
               ClientPlayerEntity var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               List var22 = MioType1238.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                  (PlayerEntity)var21
               );
               Iterator var6 = var22.iterator();

               while (true) {
                  Iterator var23 = var6;
                  if (!var23.hasNext()) {
                     break;
                  }

                  Iterator var24 = var6;
                  ItemStack var7 = (ItemStack)var24.next();
                  int var27 = 399167817;
                  ItemStack var26 = var7;
                  AutoExpModule var25 = this;
                  if (var25.m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR(var26, var27)) {
                     var5 = false;
                     break;
                  }
               }

               label88: {
                  ClientPlayerEntity var28 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  ItemStack var10001 = ((LivingEntity)var28).getMainHandStack();
                  int var31 = 399167817;
                  ItemStack var30 = var10001;
                  AutoExpModule var29 = this;
                  if (!var29.m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR(var30, var31)) {
                     ClientPlayerEntity var32 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     var10001 = ((LivingEntity)var32).getOffHandStack();
                     int var35 = 399167817;
                     ItemStack var34 = var10001;
                     AutoExpModule var33 = this;
                     if (!var33.m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR(var34, var35)) {
                        break label88;
                     }
                  }

                  MioType0042 var36 = this.m$$dCsTsiccwDYNnO2aP5Mjx9rt8LvMYeAqy8u9xqsDQQuvTUN1D00CwcK0rQ9KDbYMqMkCcq9h9UGeE74JkH1wEaXr5Iy5HBXOx;
                  Boolean var37 = (Boolean)var36.getValue();
                  if (var37) {
                     var5 = false;
                  }
               }

               if (var5) {
                  break label112;
               }

               MioType1253.MioType1254 var38 = var3;
               if (!var38.m$$ZH20gWjdxubCOv4I14QKY2SugEl4bm03pL8PbmjNVjAxnaQKDz6gkaQKRFU8ktNJA3LrnDogJGXFyKhDsjNqxBuOokHCdI95S() && !var4) {
                  break label112;
               }
            }

            MioType1253.MioType1254 var42 = var3;
            if (var42.m$$ZH20gWjdxubCOv4I14QKY2SugEl4bm03pL8PbmjNVjAxnaQKDz6gkaQKRFU8ktNJA3LrnDogJGXFyKhDsjNqxBuOokHCdI95S() || var4) {
               MioType0557 var10000 = this.m$$gZxg65QPzr2rvU70qrBohdPWUzCZA0RPBJMkIey0CZVImZt5N5zfRK5eewSuMPAd7NDN62wy4aI7YMtpBFVMp5xRCPTBuqq1V;
               MioType0042 var43 = this.m$$BIdsRRY56rL2YgkPB6ddLpkTMPMQW5hHv5gx53MBEP8LEJzzWrOdCcmHzw1jZz4gywO23o9VrmGjPNFwMGgpWjRevfUQT1WpC;
               Integer var44 = (Integer)var43.getValue();
               long var81 = var44 * 50;
               int var48 = -1642444778;
               long var46 = var81;
               MioType0557 var45 = var10000;
               if (var45.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var46, var48)) {
                  this.m$$VatZ3GwZfWgcPl7HHZW33ngASaKAPxp2kjpiPJYD7mMsEFp2h4bdVd6AV7WSYsUc6xfhMWsd2RhVaZvdUGQHIPkbZqRKDK6pJ = false;
                  ClientPlayerEntity var49 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                  PlayerInventory var50 = ((PlayerEntity)var49).getInventory();
                  int var76 = var50.getSelectedSlot();
                  MioType1253.MioType1254 var51 = var3;
                  MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var51);
                  int var77 = 0;

                  while (true) {
                     MioType0042 var52 = this.m$$IPXPMjwOBIfY1pfBPv44QkipXv1ZbT6uCA6APd97jMjHH3yDVA3cuwppjaiajDrL80VbidRa3mvn5wz2jMMWc6VpmZW1D32ci;
                     Integer var53 = (Integer)var52.getValue();
                     if (var77 >= var53) {
                        MioType0038 var79 = MioClient.m$$WJo1vFFRvBQTIDoD76lwq8JRi5CHAWFdHVJvIvHeGOKP5Yfm4h4pNyd27yRnYaVNWBEE3Eqo5LqmVdrtouUBe65tMLW7j0WMQ;
                        MioType1253.MioType1254 var62 = var3;
                        Hand var83 = var62.c();
                        MioEnum0366 var65 = MioEnum0366.INTERACT;
                        Hand var64 = var83;
                        MioType0038 var63 = var79;
                        var63.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var64, var65);
                        MioType0042 var66 = this.m$$CTDchprrFZIYG0tTvGJSMerKQf2ww5nVmG8e8Deg6DoKz66owa7e5zJ83OiBamjAtnGXTJwz1CHHPtZD0rXPZWhpxDESJE5y9;
                        if (var66.getValue() == AutoExpModule.MioEnum1435.SILENT) {
                           MioType1253.MioType1254 var68 = var3;
                           int var67 = var76;
                           MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var67, var68);
                        }

                        int var70 = -1036018400;
                        MioType0557 var69 = this.m$$gZxg65QPzr2rvU70qrBohdPWUzCZA0RPBJMkIey0CZVImZt5N5zfRK5eewSuMPAd7NDN62wy4aI7YMtpBFVMp5xRCPTBuqq1V;
                        var69.reset(var70);
                        break;
                     }

                     MioType0042 var54 = this.m$$DQ0fwb4lNWo9Y72e8eZ9vUWpNr71VdPX2ordkJj6bvXLuZo4xjtkeu5Et8VNEkrJ1z8kTRUdx1JN7Y2TmK21jutWHCEnoDg2k;
                     Boolean var55 = (Boolean)var54.getValue();
                     if (var55) {
                        MioType1253.MioType1254 var56 = var3;
                        Hand var78 = var56.c();
                        float var82 = var2[0];
                        float var59 = var2[1];
                        float var58 = var82;
                        Hand var57 = var78;
                        MioType1000.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var57, var58, var59);
                     } else {
                        MioType1253.MioType1254 var60 = var3;
                        Hand var61 = var60.c();
                        MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var61);
                     }

                     var77++;
                  }
               }
            }

            MioType0042 var71 = this.m$$DQ0fwb4lNWo9Y72e8eZ9vUWpNr71VdPX2ordkJj6bvXLuZo4xjtkeu5Et8VNEkrJ1z8kTRUdx1JN7Y2TmK21jutWHCEnoDg2k;
            Boolean var72 = (Boolean)var71.getValue();
            if (var72) {
               short var75 = 400;
               float[] var74 = var2;
               MioType0626 var73 = MioClient.m$$ieGRbQSaEAdBsNmw3w7A4ALxX5w9a2JvEvCRlvkpamfN2X03QKNgfT48RFX7lUPDeoldobdQHrXMiX2SKG2Vn7NvdluEJeIbN;
               var73.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var74, var75);
            }

            this.m$$T07LUbi1dw4XnboZVX4Ml0XdusdjehpeUyiyobHAxZR3AEH46qOEfZveLIU5Fk3NtRDWaqDLcUuy3nGYpJPNtyymqgcVRkjA1 = true;
            return;
         }

         this.m$$VatZ3GwZfWgcPl7HHZW33ngASaKAPxp2kjpiPJYD7mMsEFp2h4bdVd6AV7WSYsUc6xfhMWsd2RhVaZvdUGQHIPkbZqRKDK6pJ = true;
         MioType0042 var39 = this.m$$AToADOSeGODVQB460NA5tmRoLPfcVvMiqd2CZ97vkuhEwOc3DBylKDqHYtN8hFkk9qVGcCsoiyfOfaUSOLzAjtbEreyz0mEkL;
         Boolean var40 = (Boolean)var39.getValue();
         if (var40) {
            AutoExpModule var41 = this;
            var41.disable();
         }
      }
   }

   private float[] m$$b3gAFkuy4acqQNam4zGHIA3RePjnrOtQ07vhcRR4VOdWFxGeodB4z2aWedpXReyM2fN3wMK00QAYKBDIKiuXRdR8UR4hHd4Ga(int var1) {
      int var4 = ((2084998009 + var1 >>> 5 | 2084998009 + var1 << 27) ^ var1 >>> 8) - protectionSeed;
      AutoExpModule var3 = this;
      if (var3.m$$LbrtKKDYiKU81wyRniIHzTFiJ5FEJFwPQ7dAxkF5GbdL2DTDJ9EdO7D2G5CApJAOmfpOdRS4HrYzV1wIenEmZzPyCcbLk10wg(var4)) {
         float[] var14 = new float[((-947790397 + (protectionSeed ^ var1) ^ 19) >>> 10 | (-947790397 + (protectionSeed ^ var1) ^ 19) << 22) - (var1 << 18)
            ^ 1854386066];
         ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         var14[0] = ((Entity)var5).getYaw();
         int var6 = (
               (((-1012894268 ^ protectionSeed + var1) >>> 7 | (-1012894268 ^ protectionSeed + var1) << 25) ^ var1) >>> 3
                  | (((-1012894268 ^ protectionSeed + var1) >>> 7 | (-1012894268 ^ protectionSeed + var1) << 25) ^ var1) << 29
            )
            ^ protectionSeed;
         var14[1] = Float.intBitsToFloat(var6);
         return var14;
      } else {
         byte var9 = 1;
         ClientPlayerEntity var8 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         MioType0332 var7 = MioClient.m$$txOUqO32iGgvXJaVSvVeT5G1g76LYpGYfpvqnP6DsrGNmsklQqAmyeuLnx9MCk5qk0ig23ZHwwQxKNmjri8t5PjPxwCSlgOOR;
         Box var2 = var7.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((PlayerEntity)var8, var9);
         Box var10 = var2;
         Vec3d var10000 = MioType0725.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10);
         int var11 = ((-257024804 + (protectionSeed - var1) >>> 6 | -257024804 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;
         int var13 = Integer.reverseBytes(var11) ^ protectionSeed;
         Vec3d var12 = var10000;
         return MioType0626.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var12, var13);
      }
   }

   public boolean isActive(int var1) {
      return this.m$$T07LUbi1dw4XnboZVX4Ml0XdusdjehpeUyiyobHAxZR3AEH46qOEfZveLIU5Fk3NtRDWaqDLcUuy3nGYpJPNtyymqgcVRkjA1;
   }

   private boolean m$$xFef56RU7WHwt56YI9qdWyg2xtIeKdCoYmTICx4UKI6JhOxLyKssuc6b5O3dneuQJEM9ii7ib4guq07LGjwBvFrue1gkl2esQ(int var1) {
      MioType0042 var4 = this.m$$VCaNFt5gjxCzH67bbURizbutuKYq7Ll6xRkYY7qQyCDBSJi0NLlj7RyjL27ck2oNMbZF5eKkXQ0sb5IaWsPjhFBs7MVigXhrX;
      Boolean var5 = (Boolean)var4.getValue();
      if (!var5) {
         return false;
      }

      Item var6 = Items.EXPERIENCE_BOTTLE;
      int var2 = MioType1253.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var6);
      ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var8 = ((PlayerEntity)var7).getInventory();
      int var3 = var8.getSelectedSlot();
      if (var2 == MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD) {
         return false;
      }

      SlotActionType var11 = SlotActionType.SWAP;
      int var10 = var3;
      int var9 = var2;
      MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10, var11);
      this.m$$ZrdXgUTfnV99Z4RttCla8ynm0gys9NfZgg2QkpvjK9k5SqG7DaKB9MJjlB3y7zd9jmGJPBi57i9wk6QjQAgh6DwxBV5WDLppV = var2;
      this.m$$Ao9Qz0jQ2WphbYjKkSTPWmhiwvv8t5Z3VutiaRBfFkaxvJuJWHOLW7C3tEJKWhX88TuD3d2VKLiPLZQ87ZOsWoPzewlSJgJ8Q = var3;
      return true;
   }

   private void m$$iaM3N1cJOXkxukTaiiTH3NvPeyP29HQKMZST7YPAOOS5UmrJFXta0VQb0KmHNParTUIwtgfHaTpp6l2xGVO7oSxxTCvrqiqsa(int var1) {
      if (this.m$$ZrdXgUTfnV99Z4RttCla8ynm0gys9NfZgg2QkpvjK9k5SqG7DaKB9MJjlB3y7zd9jmGJPBi57i9wk6QjQAgh6DwxBV5WDLppV
         != MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD) {
         SlotActionType var4 = SlotActionType.SWAP;
         int var3 = this.m$$Ao9Qz0jQ2WphbYjKkSTPWmhiwvv8t5Z3VutiaRBfFkaxvJuJWHOLW7C3tEJKWhX88TuD3d2VKLiPLZQ87ZOsWoPzewlSJgJ8Q;
         int var2 = this.m$$ZrdXgUTfnV99Z4RttCla8ynm0gys9NfZgg2QkpvjK9k5SqG7DaKB9MJjlB3y7zd9jmGJPBi57i9wk6QjQAgh6DwxBV5WDLppV;
         MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, var3, var4);
         this.m$$ZrdXgUTfnV99Z4RttCla8ynm0gys9NfZgg2QkpvjK9k5SqG7DaKB9MJjlB3y7zd9jmGJPBi57i9wk6QjQAgh6DwxBV5WDLppV = MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
         this.m$$Ao9Qz0jQ2WphbYjKkSTPWmhiwvv8t5Z3VutiaRBfFkaxvJuJWHOLW7C3tEJKWhX88TuD3d2VKLiPLZQ87ZOsWoPzewlSJgJ8Q = MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
      }
   }

   private boolean m$$ySbvHlzVaVZZ0xM1FStoyjiNNERd0sw40ruo6NI23oZNb5KzzKrjySOx35bPaeLQwlplwJUvyIKvCtPpa5hbGWTyODvS20VtR(ItemStack var1, int var2) {
      ItemStack var4 = var1;
      RegistryKey var3 = Enchantments.MENDING;
      if (!MioType1060.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3, var4)) {
         return false;
      }

      ItemStack var5 = var1;
      if (var5.isDamageable()) {
         ItemStack var6 = var1;
         if (!var6.isEmpty()) {
            int var7 = -829949601;
            int var10001 = (Integer.reverseBytes(var7) ^ var2 - 37) + 43 << 16;
            int var8 = -829949601;
            int var9 = (var10001 | (Integer.reverseBytes(var8) ^ var2 - 37) + 43 >>> 16) ^ -586195123;
            int var11 = Integer.reverse(var9) - 37;
            ItemStack var10 = var1;
            int var10000 = MioType1623.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var10, var11);
            MioType0042 var12 = this.m$$2iozwZX3h87mGQhekv2D2Tx17Msz9W17B1OIiUeyFfpBEX2KnPqlRM27F2wbVp1qjWTWekYArW05ovW39qJMc3a3BehDyW6u5;
            Integer var13 = (Integer)var12.getValue();
            if (var10000 < var13) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean m$$1xPD4dYA9nyLsv0BKP3UpZqAwTVP2lxeJeXHSZUP8P6Kis8ADTmOejAuKEL9RDvRJZwEM2zeWCVkUC3D5Zf1wryTLufsAl2C3(int var1) {
      MioType0042 var4 = this.m$$Sy4V2Jv8AhRmIzc7WRNNXC3SayudytBofmorh2c5Qn4RVQrycFuShuR8GzjocEXZJF1grhoCWkPmpqaS526bPYZMx54LCCJ5j;
      Boolean var5 = (Boolean)var4.getValue();
      if (!var5) {
         HitResult var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget;
         if (var6.getType() == Type.MISS) {
            return true;
         }

         if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.crosshairTarget instanceof BlockHitResult var2
            )
          {
            ClientWorld var10000 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
            BlockHitResult var7 = var2;
            BlockPos var9 = var7.getBlockPos();
            ClientWorld var8 = var10000;
            BlockState var10 = ((World)var8).getBlockState(var9);
            if (((AbstractBlockState)var10).isReplaceable()) {
               return true;
            }
         }
      }

      int var11 = ((-278358425 - (((protectionSeed ^ var1) & 0xFF) << 2) ^ var1) - (((protectionSeed ^ var1) & 0xFF) << 1) ^ protectionSeed)
         - ((protectionSeed ^ var1) & 0xFF);
      if (!OffhandModule.m$$NNQMUKHGam3GXC1pv6uFm2rUwxa18bZxY0m0B8e2Nvo2zLcgNtIwGXFMNLxOTfZQ1Qmy00ow5QUhwHC4cSmEci1MJuTuewXT6(var11)) {
         ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (((LivingEntity)var12).isGliding()) {
            int var13 = 178940490;
            int var10001 = (Integer.reverseBytes(var13) ^ var1 - 37) + 43 << 16;
            int var14 = 178940490;
            int var15 = (var10001 | (Integer.reverseBytes(var14) ^ var1 - 37) + 43 >>> 16) ^ -586195123;
            int var17 = Integer.reverse(var15) - 37;
            AutoExpModule var16 = this;
            if (!var16.m$$LbrtKKDYiKU81wyRniIHzTFiJ5FEJFwPQ7dAxkF5GbdL2DTDJ9EdO7D2G5CApJAOmfpOdRS4HrYzV1wIenEmZzPyCcbLk10wg(var17)) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   private boolean m$$LbrtKKDYiKU81wyRniIHzTFiJ5FEJFwPQ7dAxkF5GbdL2DTDJ9EdO7D2G5CApJAOmfpOdRS4HrYzV1wIenEmZzPyCcbLk10wg(int var1) {
      MioType0042 var3 = this.m$$DQ0fwb4lNWo9Y72e8eZ9vUWpNr71VdPX2ordkJj6bvXLuZo4xjtkeu5Et8VNEkrJ1z8kTRUdx1JN7Y2TmK21jutWHCEnoDg2k;
      Boolean var4 = (Boolean)var3.getValue();
      if (!var4) {
         return false;
      }

      MioType0042 var5 = ((ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class)).m$$5CdkSO3xdAAGyH9KDh4XIROFk62qy7sahoVxg68vqG9T2IIyUk7HpHyBG3eHg1CHgYPj3Gu7NFLetPZAg4yf47fhVmMGxY76t;
      ElytraFlyModule.MioEnum0824 var2 = (ElytraFlyModule.MioEnum0824)var5.getValue();
      ElytraFlyModule var6 = (ElytraFlyModule)NativeBridge.module(ElytraFlyModule.class);
      if (var6.isToggled()) {
         int var7 = (int)(-2011130153L ^ var1 >>> 8);
         if (MioType0342.m$$5rxB3jkrAU7LpbdI1fxqqBu5Ztoe3EchJiiaionbikH3NREhD9rK4argFBhrMMVnYHjrs9zcNot2RZcPSjwOgTAPYpALc4inK(var7)) {
            int var8 = (520741615 ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1);
            if (!MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var8)
               && (var2 == ElytraFlyModule.MioEnum0824.CONTROL || var2 == ElytraFlyModule.MioEnum0824.NEWGRIM)) {
               return true;
            }
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "7al\u0081]\u00f8\u00cfT\u00daz\u00a0\u0012Bb\u001b\u00fe\u00c1\u0085sh\u00ccH\u00d2*\u00f6",
         "&\u00b4\u00d9\"\u0084\u00be\r",
         "N\u00e9\u009f\u00b7\u0001\u00ed:"
      };
      e = var0;
      String[] var1 = new String[3];
      f = var1;
      long[] var2 = new long[]{
         4446281137139772659L,
         5659161298223758817L,
         1629629132720542238L,
         7655101146713393727L,
         -8230668911660147228L,
         -8612288889190820486L,
         -2651552544326957153L,
         8340358031343937429L,
         -7218831217367168755L,
         4490246734132322855L,
         -9047060242968097787L,
         -1226896745964680816L,
         699142701045333791L,
         8118828533181493368L,
         8867745411710428323L,
         -246520466874990247L,
         -8475518368617140654L,
         2766351251779304301L,
         5957539528932610889L,
         16357567913040687L,
         5989406386693403369L,
         -6127094089288081740L,
         8111495535935728863L,
         907920890904712129L,
         3797689496490402756L,
         3798799925766104456L,
         -5988903571569949938L,
         -2008810227116841850L,
         -301180425677822094L,
         3741514423667902386L,
         1437840174863037244L,
         -7149395045581751802L,
         815536702142754994L,
         -8296570415200308817L,
         1114905240352941950L,
         -2509619200435035862L,
         3874853520862153574L,
         6593420682949787873L,
         607061546875958020L,
         -7825624420198912222L,
         -1921944570147756409L,
         6370174318253791593L,
         6007228871727803190L,
         -2978408794011809884L,
         6742304041808810653L,
         -8789691166353939852L,
         1689610583810662612L,
         -1032514667154863929L,
         7922878603725810949L,
         9048153075201616491L,
         2389785536703065321L,
         -3520117850313658277L,
         5213796569337342602L,
         -8073786802935010707L,
         3885851517646861298L,
         -5108311571160311628L,
         5332903537613022544L,
         -2762969513351263020L,
         158583662937927358L,
         -6276653119311634963L,
         -8357485983600184221L,
         4399479032365759920L,
         4289118863863331232L,
         -4153720533650933308L,
         6673160882275823398L,
         8138480432921656419L,
         6321974183853500491L,
         -3763034331274042872L,
         -6091485262990886693L,
         783846999978547322L,
         -7940605613378926727L,
         -2917390644206137817L,
         -1094132081675171451L
      };
      g = var2;
      Integer[] var3 = new Integer[73];
      h = var3;
      long[] var4 = new long[]{
         3561388367768202769L,
         7987255838184039097L,
         6841767324746611896L,
         5585851172011233136L,
         7271401188642386687L,
         7752210023319177758L,
         7039656820007468222L,
         -7276967375854016664L,
         314203012786990625L,
         5565552377162114538L
      };
      i = var4;
      Long[] var5 = new Long[10];
      j = var5;
      Object[] var6 = new Object[]{
         "\u001ac\u001fJ&\u0017\u0014jXB!\fYk\u0015\u0003?J&5Vp)\f\u0019?X\u0012\u0017H8ugq>=\u0016RuI5(OTW\u0011~5;HHB\u00041#5Y}9\u00141Ga@{\u001f.WB\u0011\u0019O\u001dLRf\u001c\u001fFJ`_\u000b/C_Iqx\u000eOwGL\t\u0019/JYj\u001a\u001f84\b}\f\"\u0002oAJ=",
         int.class,
         void.class,
         "!yR\n\u0000H/p\u0015\u0002\u0007SbqXC\u0006czRN\u00119N\u0003.,\u0000\"r6q\u001f(\u001aq(~&W,\u001f.Z)T8stL;\u0006\u0002J6u4>-l\u0002m3R-l\u0002fK\u0003\r\u0010}.>2QC\u0000X\u0013\u0006\u0013p\nU\u0010^\u0019\u00166i\u0016\u0003;h\u0000f>1\u001dO\u0001{I=-suo/\u0012?",
         boolean.class,
         "`\u0004\u0017\u001e\u0012]`\u0004\u0000B\u001eRzO\u0000\\\u001eG}>R\u0006I\u0005",
         "R}&F\u0007\u0017R}1\u001a\u000b\u0018H61\u0004\u000b\rOGe\\\\",
         "6Kn=\u0004'8B)5\u0003<uCdt\u0004\u0002hE%\u0019'\u0018\u001dc\u0013'<\u0011h@\b>\t-\u000e@&;\u001f\nkB9\u001e\\00\u007f\u0003*+zhM\u0004?\u001f\u007f\fx!*\u000f-?V\u00154=z=\u001e\n\u0013#\u000e!\u0018\u00029\u0018\u001e>|\u0006\u001a\u0017z\u001ec\u0011\u0005\\x\u0016K\u0013#^\t\nX289\u007f3\u001e2%5",
         "\u001c'UGEh\u0012.\u0012OBs_/_\u000e\u001cP?\u0018\u000fp\u001ff4(B]\u001f>Cp\u0013A`}\u001b2/dzhB\u00073mdw\u0003%\bd_n\b\u000f7IEJ+2\u0010_viI*KY\u0018o5.I{MR\u0005\u0016=\u001eml>!\u001fZj5+\u0011#otW8\u001aBleL>zMM]\u007f\u001c-\u001ccH",
         "VIJk\u000e8]F[$o6VM_~",
         "|\u0017y!,/r\u001e>)+4?\u001fsh\u0006pW\u001fo'\u0001\u0005#\u0007\u001a)-\u0015u\u001c\u001a\u0000\"\u000be(\"!\u001f\u0006!\u000b=x\nyb@0\u007f2\u0007);\u0000{\u0015\u0013`C=5+tV\u001d\u0000}&\u0018u6?)|\u0006#\u001a\u001a%\u0002\t\u007f\n./pxg=d\b\f\bZ\u0005;\u00183\u0005]#> q\u0016B9\u0004\u000e+",
         "\u0001lQe\u0013\u0000\u0001lF9\u001f\u000f\u001b'F'\u001f\u001a\u001cV\u0014}K^",
         ")t3Xj<)t$\u0004f33?$\u001af&4NuE?",
         "\u007f\u0011N|Kht\u001e_3#hz\u0011L",
         float.class,
         ">8#Q3\u001b572\u001eT\u0019 <2Uo",
         "\b\u0013$Tf\"\u0006\u001ac\\a9K\u001b.\u001dBx\u001f0Bn?\u001f29}_K\u0001\u000bC3P@\n*BH`w\u0018&Ad]@~\u001dCz^k*\\\u001bNqB\t\r\u0015HH_\u007f-\u0018yHu+\u0000#>Q8\u0007'\u0001]_g\u0017V\u0017E\u000b[\u000eP\u0015kzJ (\u0003NzAt\u000f\u0018BUy\u00044>\\RJ",
         "jgl>kLjg{bgCp,{|gVw]*$5",
         "&!",
         "\u0018\u007fVAw8\u0016v\u0011Ip#[w\\\bN\u0013BX)zQ%:rIAk>3b\u0012\u001dx\u0006\u001dWIXk.\u001d*\u001abM/$-\u0001_f\u0003\fV+@Re/rK}R$\u0001S3fs.3{=bF%\u0005cKt\u007f\u00132y(jT\u0011\rxMtt\u0000,+-Mu3\u0016M*\u007f\\\u0019\u0006-\u001eap",
         "\u0002fCo,$\fo\u0004g+?AnI&\u0006\u0007;E\u001c6}\u001c\rI\u0005wv('S/R\u001d\r\u001eE\u001407\u001dXs\nI\u000fz\tV\u0015U\u000b'\u00162\u0000n\u0011\u001e>@*N)\u00125{Ya6{\tz\u0014T!\u00009U\u0019qv\f\u0016v+H\f<\u0019g\u0006R\u00128!I\tf6\u0002#b\u00191\u001d'\nV\u00152t",
         "Y\u0002uy7\u0010R\rd6[\u0013\\\u000ffyw",
         "Q(\u007fgz\u0012_!8o}\t\u0012 u.R-\u000f|\u0013L{\u001fnu\u001fO#\u001eR\u001a(b}NIt%FD\u001ep!3Xw\u0011\t%\u001a<i3R!5r')\u007f\"3x&Kw\")n}\u0016t\u0000\u001fX}\b\u0004x mYH_\u0006fZ&MM\u001ef@P\r\u0004\f>KA\u000ed9<IvI\u000b!i\\K",
         "\u0001%un]+\u000f,2fZ0B-\u007f'n\f^p<T^ \u001459@{2X\tj7e\u000f5r\bvS\u0001\u0000t9n\u0004w\u001c\fcSV)\u0006\u000e\riu<\u0002!\nHp>Z'0be\u000f>\u0006\u000e;_0\"\n\u001a0x6\u0002\u00044d~\u00034\u0006\"H\\\u0000\u001f*\u0015rL\u0006\u0019\u000f4h|\u0007\b\tb6g",
         "\u001f\u0015$L\u0005T\u0011\u001ccD\u0002O\\\u001d.\u0005)x\u00055oM'\r=\u001dO\u0012\u0000|\u001d\u0014[G\"\u0003D7nJ\u0015j\u0000G}UYU\u0010\u0003bw%~<\u0016lf.t0G\u007fK.t*4mK\rh\u0001\u0011^f-l7\u0007c\u0019!r#\u0012a`&\f@\u0017bwZb\u0006 @M\u000b]F%=l ^&IOl-",
         long.class,
         "\u000es'\f11\u000es0P=>\u001480N=+\u0013Ia\u0014dh",
         "d\\^9\n!jU\u00191\r:'TTp\u0001\u0017N\u000b\u0011\"\u000b\n8h\u0007\u0002\u0012|m~8\r6\t\u007fwI%1\bc\u0000#06,X\u007f)\u0018S(sSB.\u0007!ms%.2\u0018[\t\u0012\u001b%'g\\\u00029\u0002*xV\"\u00124'<N5#RyOW48W\bQ\u000e);3\rxm&% \u007fp\f:\u001b\u001a",
         "\u001b}Dn}Q\u001b}S2q^\u00016S,qK\u0006G\u0006s(",
         "CxAu(\u0006CxV)$\tY3V7$\u001c^B\u0007hvW",
         "Bl(Y\u000b3Bl?\u0005\u0007<X'?\u001b\u0007)_VnD_",
         "\u0003i1r\u0000\u001b\u0003i&.\f\u0014\u0019\"&0\f\u0001\u001eSwoTV\u000e`$/\u001e-_8u",
         "G\" #vDG\"7\u007fzK]i7az^Z\u0018g4-\u0018",
         "@f@\u0000I\u0014@fW\\E\u001bZ-WBE\u000e]\\\u0005\u0019\u001dO",
         "\u001b}\u00191jh\u0015t^9msXu\u0013xjMEsR\u0015IW0Ud+R^Ev\u007f2gb#vQ7qEFtN\u00122\u007f\u001dIt&E5E{s3q0!NV&ab\u0012`b8S5\u0010(}\u001fMA\f.u5vQ\u0013Jq\u0016y53Uf\t27;}d/0F'nE4W0\u001e(E)[#\u001b<\u0013\bK^\u0015B\u00022Wi\u001fp\\=kn\u0003^n\rnC\u0004LQhfrD\\t\rwC\u0018hV,tF5\u007fz-0n\u0002mmlv6\u0001{meTj;[n\u00163T\u0002/B5Te\u0013Wd%R_'JZ\u0012`l,kz3Rs%~A/408Z^\u0011",
         "[Fr\u0018R_UO5\u0010UD\u0018NxQah~p\t\u0006I\u0005zo.Ca\\gq2Bntlb*FMXlZ\u001d\u0006\u000bw|\u0017\u0018\f|SPT\u001b\f_`Cod/jjlmd3\bf\u000ej\fF\brLUe\u001exhqw\r\u0016\tjDm\u0004\u001cX@Oy\u001b\u0011_G{S=\u0004Q@xe0\u0018b",
         "8b\u0019 8\u00168b\u000e|4\u0019\")\u000eb4\f%X\\<cG",
         "*\\W\rJn4TMB-o%O@\u0018\u000bi",
         "H,z\t\u001flF%=\u0001\u0018w\u000b$p@\u001ey\u0013#.!Ge\u0010-\u0004+'QS#\u001b\u001d.i\u0017\u001fd/=M`\u0006\u0013\u000f1rN3\u0019SDno,:\u0011F3h\u000f\u0017TCP\u001c\u0013-W<y\u001cz#\r/Wr\u0001\u0015U\u0004wu*\u00114\"Er\u000b\u0001&CES%g1\u0002v_\u001ba=53m97T\u0010",
         "m\u001e.7\u0007Os\u00164xeSt\u000b",
         "`5\u000e\u001fzDn<I\u0017}_#=\u0004VYs@\u0017r6Gfl\u0019D%'\\{\u0004U(IX9\u0001E%+zY7j\u0005X^o WCK]n#W+!hebf4ejk(g3`ML'\u0016DQiT\u0019T\u0000 \u0013y\u001ay\u001brbF\u0005u6QdI\ta\u001cFAG4W'%hIb\u0012\u0002]",
         "(g-\u000f\u007fa&nj\u0007xzko'F&@\u0002Md\nf^\u000fMP7QE\u000bwT\u000bQ^\u000bKzSZo\nqs\u0015WZ\u0004Rd)PH h{\u0016|}\nnD'zV*3y\f\"t!`T\u0005zL\u00100T\t^X'XH;l}\u0013fJ+zk\u000bEZ+}KvE1R];uCh$$",
         "\u0003,2\u001bnM\r%u\u0013iV@$8RC\u0011#>KAjX6#lO1sWyN&nA/|UAFU\u0000~p@Se\u0017\u0007p?mU^ +&nL=\u0018qG1\u0011[\u0006-D2g^0}7Ke\u0000\by0Ip> +\u001fRn\u0003:[7S\u0015Y=M\u0011L{]=Y0pL\f1E\u00196",
         "\"SW5!*\"S@i-%8\u0018@w-0?i\u0012,uz",
         "M ",
         "%\u007f",
         "\u0000@xPT\t\u001eHb\u001f\u001c\t\u0004BzX\u0015\u0012Dq|T\u001e\u0015\t@zT",
         "7e6*g+<j'e\u001a3/m.,",
         "s))C7Cs)>\u001f;Lib>\u0001;Yn\u0013lZk\u0019",
         "cFVeu\bmO\u0011mr\u0013 N\\,p\u0015WI)\\u\u0003[G\u0015BL/{\u0015\b?s%cm;XL>xS\u0002}V>fu\tb~\u000eGG\u001a{.\u0005Z\u0014(k-1kl9iXWGVNE%\tkF!^f-fSOze\u0012V\u0013!b_#:t,:E\u000fbE\u001e\u007fl\u0003ZEH\\q",
         "#8:Zu&-1}Rr=`00\u0013i.x5c`\u007f\u001av6q\u0005P\u0011\b\u0011NsJ&+(_\u0003{\u0005=l@Sj\u0001\u001b$]fe\u0003\u001a0bmk8\"\u001a|xo# 8ZY{#4'PZr\u0001\b\u0011PmZ=\u007f\u001bbFt?\u0016\u0014\u007fZp\u001d'6YrJ\u000b'\u0005F\u0007wp\u0004mS\\U",
         "1_PS|c?V\u0017[{xrWZ\u001awg\u0006_-|Gm\u0005\u007f(ZWn\u000bk(p^U(NM\u000f|8lb\u0018[x8\u000ey8\nOU\rT\b\u0007|~\u000eX\fjA~6u'|b[\bM\u000bJb87\u00024]Q<\u0018x8\\!J1tKfxZ\u000f\t4]W\\hc\nfW\\it\u0015qg",
         "2'LVpG2'[\n|H(l[\u0014|]/\u001d\rK/\u001f",
         "AVl\u0000B#\fVl^/yPBs\u0014H`06L\u0017mD\u00063O;\u0015!%4v\fqm%\u0002v$ps\u0016\u0002U'Q \u0010$h,eL\u0007\u000e24Ww\u0013 f\u0001Sb>\u000el\u001c\u0012f:\u00124^R&\u000063:WQ\u0004\u00153*kg\u0016\u0012l\bAV8\u0007T_jMAQd\u001eBr\r#[eI|\u001f\u0016p\u001fHq\u0000\u0002\t^\u0016`\u0000\u000f0\u0014B Fno\u001cWf\u001e\fm\u0019Ex|",
         "m#u\u001a9N}=7\u001c\u0001Cb1Q\u0013e_iM6Cz_v}k\u0018aB\u0004",
         "*8\u0005@1Pg8\u0005\u001e\\\n;,\u001aT;\u0013[X%W\u001e7m]&{fRNZ\u001fL\u0002\u001eNl\u001fd\u0003\u0000}l<g\"S{J\u0001l\u0016?l`[t$\u0004xN\u000fA \u0011U`\u0005\\a\u0015Q|]\u001e!UkXZz$\"o{Zj\u0018\u0014}|\u0005H2%Si=\u001f\u0019>*?\r^1\u0001fM2%:\u000ftx\u0019_;\u0002kl`\u001ce\u0014jrPA>\u000fw\u0000",
         "v\t/\u0003~\u0017&\u000e*\u0017\u0014\u0016zM,\u001ex$+\fpF(s,\b0\u0005uJf\\pC\u0014",
         "C\f\tQ`IE\u0019V\u0010]^V\u0004\u0016-c]\u000bJZ\u00170I\u0001\u0012j",
         "9\u0004>?\u0012Wt\u0004>a\u007f\r(\u0010\u0002:4\nAa\u0011\u0005\u001f5ga2$\u0004/:`k\u001e\u001c\ref+98\u001a=b\u0002\u0016O&DB\u0006>\u001c\u0002El\u00008@\u0001Ix7\u00110UI\u0006`6\u0019!`M=!\u001a&K{cj\u00146`[*cC8mG\u001fb.)Hc\t\u001d \u0018[\u0001\u0002\u001eE/Y]kZ\u0000SgEe5\u000f\u0006v_[cF\u0013yNk>\u001d\bd<bc\u0004\u0015v\f?8\u001f\b\u0004",
         "\u000b\u0005!@%0\u001cQ!S\u001bhVBr`iRDR$sG7+<\u001bOt=F\u00158\fApE'>[ u*\u0011}\rRI\u001f 1]KoEP{_Gp\u0011\b%\n@s3\u0015zlI3\u0015R\u001c~u6%.\n]^J9\u0011\u0011bJ\u007f;\u0011\u0018atA\u001cR8nXM\u001e\"\"qiA>$\u00030\"4\u0001\u00131\u0000\u007fo\u001a\u000eC\tbfC\u001e&H%6\u0001n",
         "3M\u0007F\u0014qr\\\u001e\u000f}nbR\u001d\u0010\u0011\\5\u0012@NM\u000biN\u001e\u000f\u0004qhC\u0001\u001b}06R\u0001\u0016Dzb\u0012Gw",
         "%\u0017Z\u0019R|)LG\u0013;t5TJ\u000fWFg\u0019\u0014S;*aTV\t\u0002`5\u0014\u0010h",
         ":\u0019j\u0018'\u0011lK<LUL)Z[3\u0004BWKa/3He\u0015n\u00134TK'^\u0016\u0019SY\u0018;\u001e(\u0013I=^\u000f\u0019O}\u001f\u007f\f\u001cbj3~H4Ux$?\u000elVn$6,0lN'EK\u000eU:\u000bf,?DB-v*\u0005p_\u0013A\u00186{~3`*)rk\b|LjoO\u0017BsjS>Ny\u000fkM<F\u0007JlRx\u00047\u00177Iev7\u00172Gu\r6B-B\u0005",
         "*\u0016\u00074><g\u0016\u0007jSf;\u0002\u0018 4\u007f[v'#\u0011[ms$\u000fi>Nt\u001d8\rrNB\u001d\u0010\fl}B>\u0013-?{d\u0003\u0018\u0019SlNY\u0000+hx`\r5/}UN\u0007(nyQR_j.9kvX\u000e+NoUX\u001e\u0017x}R\u0007<=ISG?k\u0016R*\u0011\u000f*>mfc0Q5zoT\u000037\u007f}Jbh*h.^\u0007)m8l.",
         "2\u001e)6\r~}\u0014u!wue\u0005R)\u000bo_\u001eV,\u0010}\u007fy!q\fiqI|*\u0017t\u0003\u0010s'Ly>\bc(\t\u0014",
         "F~Uz<\u0004^yU%_1bo8\u001b>\bItT\u0010bZXW6\u000e`:\u007fp\r1:[\u001bW\u000e8.[\u007fWS*\u00168WI9w :oZ\u0000!\"\u0007d)\u0003v\u0011\u000ehp&0\u0013\u0019\u007fx4\u0016\u0007\u0018yGX\u0000\u001b\u0006f(\u000b0-\r\u001aT\u000e\u0017\u000f%H.8\u0011\u001f\blP\u0019s\u001f\u0013F[)J?\u0013Hh\u0018&$\u001a\u0016visf\u0018[eY.=\u0003F\u0017",
         "Fg\u0006\u0012\u000b\u0019\u0007v\u001f[b\u0006\u0017x\u001cD\u000e4A:@\u001e^c\u0013o\u0013\u0018\u000f^\u000b\u007f\u001c]b",
         "_\u001a|+*x\u001e\u0015u#Sp\n[C[\u0002~tJyG5tF\u0014v{2hh&F~\u001foz\u0019#v./j<Fg\u001fs^\u001egd\u001a^I2f 2i[%'fjjM%.D6Pm&]#\bi\u0019\n~D9xa,nB\u0003L|\u0012Yp0G]2xB/NH\td$lSl\u0016Z\u001blo\u001dOagmq\u001fG\u001fab\u007fW\b`j9s\u001dw",
         ";\u0018GzE\u0014!U\u0018\u0001Q\u0006rY9lZ\u0017`s*>kj!UJ?ekoP\u001b^EEdY\u000b@Yi2b\u0010PQv\u001fb\u0007=ii\u001f\u00175asZ\u001aX4zOW5\u0017\u001d<s\u00112O\u001a|mh\u0013lF`U\u0015?CKnISf\u00163NVU\u0014W9{IGgF\u0014e\u000eG%pw8\rQ#[GeVJ>)L8HV?\u0010\u0006l\b\u0010^",
         "3W]aM`#CR| *$]]x ip]Mv\u00104+FP\u0004\u0019)\"\u001f@aXnr]0",
         "]\u0012d|4CVIh6K][Ntd7[]#vu(@\u001aRp`w\u0001'",
         "E\u001dbZd:\b\u001db\u0004\t`T\t6_Pt9@a`7<\u0003JIAmKCx`yE9\u001cU~\u000eeb'\u001fcyf{AHY\\xk$T{][k;b8eDf\u0019_X]5\u007f\u0011dmSe;$W>mhy\u0006b|PT[\u0006Oa\u0000F]HH_bsT'G[GRd6\u0015d?0<\u0003Xu\u000fmg\u0018E\u0007\u00060~\u0005W7[ke\u0018%>Fb<\b@\u007f\u00012~x",
         "8\ns!gC(\u001e|<\n\u0016nWw\u0004qH\u001f&\u007f\nC\u0001\t\u0004c&:6#\u0004B\u0014p8=%b n\u0014s6\\\u001dp6%E/{K\u0016\u001f\u001c|\u00031(\u001a&c 5\"&\u0006~6E\u000b\u007fKZ~u:>\u0000d\u0004A<~ f;D\u000b,\u0011{&D1\u00068R\u0018h=s\u0007Fti\u0001\u0013!.Dj\u0003,\u0004o(q\nr\u001a\u001e}3\b?\t. h\u0013\"{%}v\u000f#Bo)6IB",
         "1y\r nL.jTpUOo)\u001en2V\u000f]!m\u0017r9X\"Ao\u0017\u001a_\u001bv\u000b[\u001ai\u001b^\nE)i8]+\u0016/O\u0005V\u001fz8e_N-A,K\u000b{)T\u0001e\u0001fhP\u0005yY$(\u0010?]^@-g;~^P\u0011Q)y\u0001r;`\u0007l9%\u0010{~:\td8D2H6\u001fl\u0012\u007fiU`.P;z\u000b\u001f(\u00153t\rr$N.~d$lV?d]n8\u0016y\u0005",
         "ji\u0019Y\u0007Ko&I\u0013;\u001c:j.J_\u000e:\u0016NF\u000bMg,\u001dR\u0001\u0015W",
         "'2O7Nj02C(03pfZ%W*\u0010\u0012e&r\u000e&\u0017f\n\nk\u0005\u0010_=n'\u0005&_\u0015o96&|\u0016Nj0\u0000A\u001dz\u0006'*\u001b\u0005H=3\u0004O0L(\u001e*E-\r,\u001a6\u001doMl \u0012\u001a\u000bH\u001b$1\u001a\u001bt-66E9^\u001c\u0018#}nu\u0007auM/]8-\u0007rTHn' X;^.>) (\u000fg#(J;\u000f,.J\u0019-[o,/Xj\u000b-\\",
         "\u0019v M%%\u001e)*\u000fB<_k'\u0011\u0005(\u0015++%\u0010\u001aN\u001a\u0015\u0012yd1~6\u000e'&J=w\u0005\u001c\u0016C\"*+\u007f\u001c\r}\u0019/\u0000\u0013!\u000b\u00072z\u001d\"\u0019\fI,c\r~w\u001c\u001b7\u001ex|\u001f\u0010?\u001a\u007f\nN\r\u001e\u0014?89{\u000b*?\u001a\f)\u0014>z\t\u00183;\u0013#;\u0004\u0002\"6\u0000yu)0\u0001+'\u0013|$\u001c$GL{\"\u000e5w\u0011 9\u0013G9\r)eB?!\u000e&2s",
         "z2_b~\u001372_<\u0013Ik&fGBG\u00157\\[uM'iSgrQ\t[cb_V\u001bd\u0006jn\u0016\u000bAc{_J?cBxZg(OC<rP:X\u0002z*S,X\u000bXvi\f[x?HPxw[XyA\u0000QK^Cu\u001do|lp~<O]^ow)tA8,j\rk\u007f\u0007*\u0015<wH7wN'j:ajT=hXcoF#\n\u0003~x\u00157oB9(WG",
         "X\u001bk\u0001G=\u0015\u001bk_*gI\u000fR${i7\u001eh8Lc\u0005@g\u0004K\u007f+rW\u0001fx9M2\tW8)hW\u0018fd\u001dJv\u001bcI\nfw_K~\u0018q6\u0019\u0013}\u000eq?;OG.rL\\q~Z^o;@o\"x\u007f=z[?FH\u000fIP\u001efi=VY\u000b]u[\u0015D/BKd\u0013;\u001e^|TN`\u0005C\u000e]\u0013y\u0018Q>\u0000Hb\u0005#~\u0014Cz\u0003A|^P`e\u001aw\u000f\u0013r\u0000[0_Q\u0002",
         "$0v\"-\u00011?2\"B\u000bobv8%\u0012\u000f\u0016I;\u000069\u0013J\u0017xS\u001a\u0014s \u001c\u001f\u001a\"s\b\u001d\u0001)\"P\u000b<R/\u0004m\u0000\b>8.7\u0018:\u0005,\u0000c->\u0010\u0001.i0\u007f\u0014\u000521r?T?\u00166\u0016:#;56\u0006\u0006\u0015)2i$,$\u0007'Qs\u0007?~qa2/\u00002\u0003^I:V8$t&,\u0016!-\fp;\u0005z>i1|U8N",
         "\u0018K\u007fI_\u0019\u001e^ \bb\b\tHZX\u0012\u0014`\b%I\u001e\tYBq\tXh",
         "\u001ckCRs^\u0006&\u001c)gLU0HFK.\u001a'\u0002\u0015k\u000b\u0000\u00035@g\\\u000b\u00153hK[#7+Kd\u001a>&*\u0011=\u001e\u00191)s>>>6,gr/\u0014=\u001fc>\u0012C3,Dn\u0018)\u0000\u001eXGZ\u0017\u001cHVG#Ab*`S#3\u00162jc\u001d)\u0000\u001fs2=#f\u0013in\\63s\u0010;\u001b\u0004(CM`\u0000\u0019Z\rQi\\H\"\u0015Rf\u000by",
         "\u0018/I{0\u001a\u0000(I$S\u001b\u0003#(6\f;\u0005z-\u0001\u000f$;/\u0012\u0006=!);\u001b2\u000f1$\u001a\u0014\u0017!$\u0011\u0001/\u0013\u0010%A\t\u0010z?\u001e5,\f\u00151\u001dG!N\n\f\"@\u0001J\u0001\u000e\u001e\u001c~\u001e\r=-#*I\u0013n\u000628\u000b9jA6-1\u000672\u0002;*9?\u00179\u001d;\u0006)\u0007\u0003\"\u0007Km\u0018HxEq>\fB ur*\u0016A6\u00103mF\u0003F",
         "\u0011#:gJ#\u0010+0~4:G> pX\b\u0014}},\u000e_\u0013{;jFoN  w4",
         "\u0011chDX?\u0016<b\u0006?&W~S<n()oi Y\"\u001b1f\u001c^>5\u0003V\u0019s9'<3\u0011By7\u0019V\u0000s%\u0003;w\u0003v\b\u0014\u0017vG^?\u0006\u00007\u0001\u0006<\u0010\u0000>#Z\u00060\u0003MDd?D/n#U.<\t~%o\u001a!7I\u0017\\\u0011\u0000\u0017h%C\u0018\u0015,tC\u0000\u000513J|A;\u0010n>\u0004Y8\u001f9\u000fE\u00068\u0006 ?\u0018]#\u001bR6\u0005Tz\u000b7wB\u00048{",
         "3X#HZ%1]1V8\"y\r\u0004[\u0004\u001d\u0014}\u0019\u000fU)\u000f^bcb\u0019o\u0010\u001duQ\u0016dp\u0015\ti!eg=rG&\u0005\u001c?Q]6:~+W\u0000\u0015\u0005\u001f\u001aCu#\u0007z)yA:lo\u0001\\{\u001fkc\u0011~V\u007f\ny\u001a|\u0007\u001dkdkC{\n\bO\u0010jI=\u0015X$XCv\bX\u00022@\u007f.K#]V?7B[",
         ",G1q!U.B#oCRf\u0012\u001bKy\u000f%a+g3J u\u000eu\u007fvs\u0002\u0010H\u0012\r\u0011C&F'\u000b [q0;szf#n!q\u0014\\\u0000{%^\u0013}\u0005y}X)W\u0010H\u0019y\u0017\u000e*w\u0005u\u0003\u0005\rq%{-Q\u000bD\u0013y;})G8U\fG9A>p-]\t@/v{\u0003\u0012\u000bx\u000e6B(22Zv\u0004I",
         "U\u001a\u0013\u0002{\t\u0014\u000b\nK\u0012\u0016\u0004\u0005\tT~$W@S\u0003\u0012HP\u0005\u0015R+\u0002\u0004ES3",
         "e79|*c$& 5C|4(#*/Ngl||Cdf$2$.h=98M",
         "nl'{s60e6nI0a{%i-1\u000095hp,exr82\\",
         "\u0004\f\u0004R{^^\u001c\u000b\u000f\u0019_\f\u001e[\u000eumX]\u0004V&:\u0002\u0003\u0001SaD\u000bSU\u0002\u0019",
         "\r$\u001c{B\r\fdOu,\u0001MyLk\\.Z7\u0012ke9^\u0011\t{@%X;\u0001hU.\u001ch#mK\tZ\u0018\u001aqn\u0005\u0000<\u0010vJ\u000e\u000061*j>,5= V']<\u000b~b.\u0001/4Tr\u00020\u0015\u0013kWU\u0013>7vP^;\u0007\u001aIw\u0006\u001e\u0012\u001eMe<0-8UGX\u000032\u0011\u0015]\u001a(\u0003!H\u0006\u00015q*\u0015\u0018\u001d4H`AX[U",
         "|&ZUb\u0019i)\u001eU\r\u00137t|~\\\u001dIeFbk\u0017{;I^l\u000bU\ty[A\fG6\u001cSpLW\u0013yBA\u0010c1XAD=t\u001dY\u0005l\nf\n\u0018C4\tp\n\u0011ah3P\tb\u0006V\n$%Aag\u001b\\\u0003Qg]/A=fUn$`\u001dGgq-u&[\u000120Q9e>uN`2XQc\u000ey; Wf\u0019 5\u001dOv\u0016eXIUbMveQEm\b\u001baYU4\u0006~ \u001e\u0005vv",
         "\u001eL\u001bHN]\u0004\u0001D3ZOW\u001cBv\u0004%B\u0016ito\u0000\u000b\u0000HoV\u0002\u001a!k\by\u001d#\u0010Zk\u0005R;$hvm8'Bzkv$<&\u0016nZ\u001993{OV[%$A\u000b|\u0006;;sZE?&<TOP\r;\u0014wKG]\u001fG[|a$D\u001apCO?0\u0003QJ^\u001a\u0000\u0014+\n\u0006\u0018\u0006\u000f\u001bW]\u0003\u001b}\u0012JTZ\u000b\u0018S\r\u0004\u0018{",
         ":\u0016y1~ d\u001fh$D+/&u&+.9\u0016\u0012r}6(\u001b+8)vnz",
         "\u0006\u0002\t(\u0013\u0017\u0006\u000b\u0013{+\u0014\t\u0005\r&G&TBWy+\u0012\u0005CW9U\u001bU\u0017\u0006AJI\u0007\u0003\u0007%\u001aN\u0002\u0017m",
         "\u001c\u001a?X&'\u001f\u000e2EG=AO!\u001d\u001e\u0018Q'j@!5\u001cR(M\u001e71\u00193\u007f\u0000)\u0001!\u0017c8\u001b&;\u0013a(\u0005\u001cS\ta\u0001\u0018!\u001b3\u0019\u0016\u001cU9ny6\u0002\f\u001f\u001cr.b<\u001a\u0014{v\u001a1XaD\u007f9\b\u001fm^==WY\u001dD\u000021\u0012`F\u000e\u00040Z3[*d!,* :g\u001d\u00128M6<\u0000\u0018Q\u0019~#\u0010\u0011aD%8\rch\u0019<%\u001fS5B'8m",
         "\u0013;\u001f*Qe\u0003%],is\u0017+\b0\u0012dzl\\1\u0014{J1\u0007*\t\tCl\u001e7\u001b9\u001e7\u0005*i",
         "\u001e\u001da:^m\u0012F|07e\u000e^q,[W\\\u0013/s7;Z^m*\u000eq\u000e\u001e+K",
         "D\n5:O\u000f\u0005\u001b,s&\u0010\u0015\u0015/lJ\"CPr7\u0016uC\b5{X\tB\u0000?b&",
         "1\u001d6u/t=O:1Ocr]&\u0000>?\f\n\u0004q~6;!\u001e2+T\u0005\rf!qd\u0011\u0011l \u0013b3\u0017d6\u0013|\u001049&\u007fI\u0000*706L\u0005 ,\u000f=G/?8{\u001fw\f\t3\b-]>\u001a6((F\u0000\t81\u000eH\u001b\b?$!>f/-1\u0015_.\u0013mp&W\u0013\u0015\u001bKv?%\f/{+d>\u0011]pvz\"\u0010d:\":dq",
         "\u0017E5}Ff\u0007[w{~p\u0013U\"g\u0005g4Z3p\u0005\nG\u00124`\f:\u001aI/}~3GP2oNn\u001cK/\u001d",
         "@\u000bD\u0016f\u0015HV\u0015B\u001b\u001dJ\b\u001fBr\u0011s\u0006\u001fRvw\u0016V\u0007SzN\\\u0002G\u0015\u001b",
         "a\u000e\u0018z1H2\u0003\u001d-KB/\u001eg\u0005\u0012b^qa\f\"B8}q\br_}\f\\\r.\u001dyo^3\"\u001e3Xs3\u001a\u001ff\nks&\u001dELFy9ch]g?\nXLbo\u0006\rcsu}-\u0019~:kD2s\u001fdM\u001c\u001a\u0016G|rj\u007f |f\u007fJ\"rbAO}>&XSn\u001fCr\u001exOSs/EcR!xr[\u007fS\u00182&\u001b92",
         "\u001cQ|Q-\u001a]@e\u0018D\u0005MNf\u0007(7\u001e\n:_D\u001d\u001fBw\t)\u0011D_}`",
         "\u0000\u0006fF[\u0010@Bg[c\u001e\u0016\u0017[|\u0013\u0017\u0000ukX_\u000bGD@d)\tAtGD;8X~@jS*Q\u0003)a\r\u001f|\u000b)A(\u0004yAys\u000f#}cDk\u0000?\u0001_$\\9D@r{f\u0018=@\u0002Ge\u0013\u0012Z~e\u0019S0}z\\\u0019**h\u0006'q\u00188^\u0006pJ)\u0015e\u0003]!XBFGx\u0018\u0012\u0016\u0006\u0001\u0019",
         "\u000b- sr\u0004\u00057+}\u0002\u0010\u0005!%\u007fn\"Qbz(9u\f!& 3\u001e\u0001gxj\u0002",
         "&_u0\u001c\u0010*\u0004h:u\u00186\u001ce&\u0019*`Y8~I}=\u0000f9\f\u0007<\ry-uFb\u001cy L\f6\\?A",
         "\u0010\u001d3'>;\nPl\\*)Yhi&3F6`R=\fXE\u0015|-\u0015c\u0014mC.\u0013K\u0014n>\u0012\u0002G;S[\u0005pi<\\`\u0012rJ\u001f@Gf\u0003Y9n2\u0011#BJ`9\u0013rN<TA\u0015\b`\u001bTD0\u0015^Ily\r=[LSB1)H\u0010~q\u0004>N\u001eFG?v=\nC\u0003ev~\b^38-e\u0015,8e3y\u0014\u0015r1s?u",
         "\u0018iT?Q\u0011\u0002$\u000bDE\u0003Q)?.^o\u0019*:-~}/`\u0014\u0001\u0019a&$\u00035BN;\u001e)\u001eL\u0017\u0006'X|ZR\u001af\"\u0005\u001a\u0014\u001a\n\".\u001dl\u000f*'>B^&\u001f\u0014\u007f\u001dE%1\t\u0000yP\u0019 \u0000;br\u0003)%\u0007^d\u0001\u0000\u001c-\u001dO\u0017\u0017;\u0018Qh1&?~\u0018q\u0001\u0002d9\u001f_\f1\t5DB\u0006X]}[R\u000fh\u0000&@O}c]8\\ND)\tx\u001a/",
         "\u001dP\b4uJ\u001dO[k\u0007\t\u000bM\u0018g@\u0019b\u0010\\qz\u0005RM\u0007jgw\u001dP\b4uJ\u001dO[k\u0007",
         "U>n\\nNOs1'z\\\u001c6.\u007fSL\\^\u0017\u0016y\u0001tt \u001fU3h4\u0003_M\typ\u0002yGJT\u007f3er pT\fzG@h1\u001dFd@yC\u0002BX\u001dRF#dR4\u0001U\u0012YE2bp\u0013b%\u0002]P\u0015y|-{4\u0012\u001aM\u001e\tp$VC4Ma%n{J{4^\u001e&\u000bM}nC}\u0010P\u000fe\u001ec\fQ6/J#J0",
         "1i\u007f!M>g(q~7'qzRXf)\u000fkhDQ#=5gxV?\u0013\u0007W}{8\u000182uJx\u0011\u001dWd{$%?vg~\t2\u0013w#V> \u00046e\u000e=6\u0004?GR\u0007\u0016\u0007L l>b+oG]/\u001a\r\u007fAg\u001b\u00073HsT\u0010&\u0013iAK\u00193(u'\b\u0004\u00177K\u0018\u0007&:8~c\u0006s%=\u000es^016h&J->V"
      };
      m = var6;
      String[] var7 = new String[113];
      var7[1] = "java/lang/Integer";
      var7[2] = "java/lang/Void";
      var7[4] = "java/lang/Boolean";
      var7[14] = "java/lang/Float";
      var7[25] = "java/lang/Long";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AutoExp";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Mends your armor for you.";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "Stopped";
   }

   public enum MioEnum1435 implements MioContract1193 {
      NORMAL("Normal"),
      SILENT("Silent");

      private final String m$$xBAe9yGDMc8GoYXLVugICbQI1sihpq1jhB2BnzkTqfEIW5h4YPqAJ9ReUjCHRMEwiwIfI35ARKWKrZHc8jK3XwxijHOdI5eRh;

      MioEnum1435(String var3) {
         this.m$$xBAe9yGDMc8GoYXLVugICbQI1sihpq1jhB2BnzkTqfEIW5h4YPqAJ9ReUjCHRMEwiwIfI35ARKWKrZHc8jK3XwxijHOdI5eRh = var3;
      }

      @Override
      public String getName() {
         return this.m$$xBAe9yGDMc8GoYXLVugICbQI1sihpq1jhB2BnzkTqfEIW5h4YPqAJ9ReUjCHRMEwiwIfI35ARKWKrZHc8jK3XwxijHOdI5eRh;
      }

      // $VF: synthetic method
      private static AutoExpModule.MioEnum1435[] m$$og2aJH8e38hAp98Euowz5iZcLXa50VG2REBNSVu2LvgwBgOkYEZM0ndaFE37OdLj7AbZV9rXCMnYpZlKk5LvhxJy4a5q9wpJ3() {
         return new AutoExpModule.MioEnum1435[]{NORMAL, SILENT};
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private AutoExpModule m$$JtqtyToweASFWoaxJ28WojrtQ6oMkYtrZ4912nrmhSR8jf1rBLXorKjMvfWZUUe2pyUzKZYBNUL1jf7YyV8SjoVV5egiPIvhl;

      public VisibilityRule01(AutoExpModule var1) {
         this.m$$JtqtyToweASFWoaxJ28WojrtQ6oMkYtrZ4912nrmhSR8jf1rBLXorKjMvfWZUUe2pyUzKZYBNUL1jf7YyV8SjoVV5egiPIvhl = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$JtqtyToweASFWoaxJ28WojrtQ6oMkYtrZ4912nrmhSR8jf1rBLXorKjMvfWZUUe2pyUzKZYBNUL1jf7YyV8SjoVV5egiPIvhl.m$$vzzq48PqBq7C8Va2qKzQbA2x2IKQ7Zf5feNrLDr4jeRluXGfiYCpRE2Gn6wRvcEYMkHppSdGkoxWDsXyZW81VUYCcI9E6CFBQ;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }
}
