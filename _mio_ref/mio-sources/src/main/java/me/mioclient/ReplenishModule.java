package me.mioclient;

import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.Vec3d;

public class ReplenishModule extends Module {
   private static MultiTaskModule m$$dzC9ID2gPLQiZtjashAAzWolWXSlFZbNYrx0EXpPfiIOKDEOCLPDMAC2O73BzOwp0MGturS2naAZVDxH5pq30yqElyOlCvJIY;
   private static XCarryModule m$$O0RnYTv9oOBSsYkhDMu9BEqmCK6wtPhoOlvHbj4QFW0TWFQvC1PLxX7ceHyNtcWKZ4Sy8DcpOjzqSLUJyrA13s3m5g6M1sXX6;
   private static AutoCrystalModule m$$pXQGK4vzd7nPAkd9UUMCf9SZy8Rec8y81HmErytXVDHASb8aVcsioWDN74BST66vdhILuDSgeZoSV50RJdalIBT1yUSgGBE0n;
   private MioType0042 m$$IxCDzE5Ns9RUDsEt4Xu9jB1K4N4onWx932JRtBtch8Bmlsykpv9cPuFozXGf3LgZG9J8EtdKD9FX95uJp9VqpeGvKKXR7MwIq;
   private MioType0042 m$$bmDbsXWZQUlfaiubk8u0s2FX8BOdVGZMd11KjIUulNfVJutb4nuNHCWVjstn2j9E99hFY0dCpd9CkHOJiynALxHcMwLPxgAB5;
   private MioType0042 m$$VjGgbyDsTdkI9NgDv9O2Mh4PbOROLzeYRWT99lCGUMcYnXBLXtx8UWvLi0JYek3VB54vnbtX5pNhevkC0L07WViJUiLRYsJN7;
   private MioType0042 m$$HwkOq8k8nIyoUjyQnZaoPnzHfKr4lFoqmH5KTNOs8yFDJt6djSWYcXvUuoI3dbG0uhrZzkQR6f96k973BGePZQc80bt510yup;
   private MioType0042 m$$fDi7zQnt1SyyqgF9ds9Ux6inW4PXpQg7zF2bO18x78sXoHVZNjmL9OyFovfEyOURFv1a1ejZ1QHvmXvhmw36XUueUFAtCWnMm;
   private MioType0042 m$$HyAGOxIzr1tTf5u0Nhc5ufmGChrCL6BUabskhSKUtkc0n3oPBHh4fYc9QSVJSC8vW2pFs4CtZq9Clk3FVLzDgV2NaYbf3RebR;
   private MioType0042 m$$cfjovQE18ZuA9mZNTjDYQHeg4SUoof8EcILF6Hu2WExNIZTNSyXtxQiyHSjzQaIGJT6qUgRudRXXyPEnWl9s1bA7pX9Wy58Qa;
   private MioType0042 m$$Adcbancsk3vcld60gI8sYjP7X3bw4k8jYuDrGhmDT0ont89Nh3Cs8dk9NOMWCnUz0fTMseCyUiGqg9WlCioyxYlfJsXThZPaj;
   private MioType0042 m$$SQqJIyZMQChpRnShl4gqsXawkYJx7ngM7wiaNyzHBuYMUyW03nn9pQetEfux62qnSEXnoSJ2yFnkHeEQMrf6V8HARPtyt2e3I;
   private MioType0042 m$$Ac5d2BLnbvevDH6ITpzCEM5IFuYP0DkkpOj1nOcRW7SRIXPsnqMDBJE4tO6XqdqLBGyv8BChahgmL9tDGjS8j6uBiEGSRhpXZ;
   private final List m$$xzohu6l9kzirbDRyJ99afpb0ZYBGF4n10jVvFNO0uQrZ4cX0TgWAfY8DoIhh2K6eEuTbiFh6OHlaNDlFLZQlU7IARUF2H2b72;
   private final MioType0557 m$$aVPZgBWQIswxZ1vfVerTJ0iBHA7tw6MMMDi5OGV2Jfb6Z9uIEh7uUslerB5XeUFWvZRRLIlUGXqBVxF45jMyNSSUI95gWTQJl;
   private static int protectionSeed = -495483345;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public ReplenishModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
      ReplenishModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      ReplenishModule.MioType0283 var3 = ReplenishModule.MioType0283.m$$thYL3D6G5cK6jCffMg4hbUw8tIiMaEMlOK3Rn4S4CfhXk22HBOl51lU5dFsj1R9OjhMBBn8VX3haVIwR5xQB2tnCACEt47Gse;
      byte var2 = 9;
      this.m$$xzohu6l9kzirbDRyJ99afpb0ZYBGF4n10jVvFNO0uQrZ4cX0TgWAfY8DoIhh2K6eEuTbiFh6OHlaNDlFLZQlU7IARUF2H2b72 = DefaultedList.ofSize(var2, var3);
      this.m$$aVPZgBWQIswxZ1vfVerTJ0iBHA7tw6MMMDi5OGV2Jfb6Z9uIEh7uUslerB5XeUFWvZRRLIlUGXqBVxF45jMyNSSUI95gWTQJl = new MioType0557();
      int var6 = 11325847;
      boolean var5 = false;
      ReplenishModule var4 = this;
      var4.setDrawn(var5, var6);
   }

   @MioContract0703
   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioType0320 var1) {
      MioType0557 var10000 = this.m$$aVPZgBWQIswxZ1vfVerTJ0iBHA7tw6MMMDi5OGV2Jfb6Z9uIEh7uUslerB5XeUFWvZRRLIlUGXqBVxF45jMyNSSUI95gWTQJl;
      MioType0042 var7 = this.m$$VjGgbyDsTdkI9NgDv9O2Mh4PbOROLzeYRWT99lCGUMcYnXBLXtx8UWvLi0JYek3VB54vnbtX5pNhevkC0L07WViJUiLRYsJN7;
      Integer var8 = (Integer)var7.getValue();
      long var10001 = var8.intValue();
      int var12 = -1642444778;
      long var10 = var10001;
      MioType0557 var9 = var10000;
      if (var9.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var10, var12)) {
         ScreenHandler var13 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler;
         ItemStack var14 = var13.getCursorStack();
         if (var14.isEmpty()) {
            int var15 = -1661869041;
            if (MioType0993.m$$sCy1ZsQ298mXKqlZSt3b6jGh9cTlen1uTrFMle8GVSbsqBSYyLzIyFm8XyZpfKjShcckoHVpmrIFMqjgf00VxrRQxj83aYElN(var15)) {
               MioType0042 var16 = this.m$$SQqJIyZMQChpRnShl4gqsXawkYJx7ngM7wiaNyzHBuYMUyW03nn9pQetEfux62qnSEXnoSJ2yFnkHeEQMrf6V8HARPtyt2e3I;
               Boolean var17 = (Boolean)var16.getValue();
               if (var17) {
                  return;
               }
            }

            ClientPlayerEntity var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            Vec3d var19 = ((Entity)var18).getVelocity();
            if (var19.getY() > 0.0) {
               MioType0042 var20 = this.m$$Ac5d2BLnbvevDH6ITpzCEM5IFuYP0DkkpOj1nOcRW7SRIXPsnqMDBJE4tO6XqdqLBGyv8BChahgmL9tDGjS8j6uBiEGSRhpXZ;
               Boolean var21 = (Boolean)var20.getValue();
               if (var21) {
                  return;
               }
            }

            MultiTaskModule var52 = (MultiTaskModule)NativeBridge.module(MultiTaskModule.class);
            int var23 = -1452413153;
            MultiTaskModule var22 = var52;
            if (var22.m$$k8JSdTHDxlAhG0YsAKmB8AEeEUKyxkeXFeHMEqHuYf6ulxuFIJws9YYlGBEGYvEyfFSznbqJ4DGmxInTlP0k8oBHEKJwAyg41(var23)) {
               return;
            }

            boolean var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof HandledScreen;

            for (int var3 = 0; var3 < 9; var3++) {
               ClientPlayerEntity var24 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               PlayerInventory var53 = ((PlayerEntity)var24).getInventory();
               int var26 = var3;
               PlayerInventory var25 = var53;
               ItemStack var4 = var25.getStack(var26);
               int var28 = var3;
               List var27 = this.m$$xzohu6l9kzirbDRyJ99afpb0ZYBGF4n10jVvFNO0uQrZ4cX0TgWAfY8DoIhh2K6eEuTbiFh6OHlaNDlFLZQlU7IARUF2H2b72;
               ReplenishModule.MioType0283 var5 = (ReplenishModule.MioType0283)var27.get(var28);
               boolean var6 = false;
               MioType0042 var29 = this.m$$HyAGOxIzr1tTf5u0Nhc5ufmGChrCL6BUabskhSKUtkc0n3oPBHh4fYc9QSVJSC8vW2pFs4CtZq9Clk3FVLzDgV2NaYbf3RebR;
               Boolean var30 = (Boolean)var29.getValue();
               if (var30) {
                  Item var31 = var5.a;
                  var6 = var31.getMaxCount() == 1;
                  MioType0042 var32 = this.m$$cfjovQE18ZuA9mZNTjDYQHeg4SUoof8EcILF6Hu2WExNIZTNSyXtxQiyHSjzQaIGJT6qUgRudRXXyPEnWl9s1bA7pX9Wy58Qa;
                  Boolean var33 = (Boolean)var32.getValue();
                  if (var33 && var5.b) {
                     var6 = true;
                  }
               }

               if (var6) {
                  ItemStack var34 = var4;
                  if (var34.isEmpty()) {
                     ReplenishModule.MioType0283 var35 = var5;
                     if (var35.a() != Items.AIR && !var2) {
                        ReplenishModule.MioType0283 var36 = var5;
                        Item var55 = var36.a();
                        int var39 = var3;
                        Item var38 = var55;
                        ReplenishModule var37 = this;
                        if (var37.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var38, var39)) {
                           int var41 = -1036018400;
                           MioType0557 var40 = this.m$$aVPZgBWQIswxZ1vfVerTJ0iBHA7tw6MMMDi5OGV2Jfb6Z9uIEh7uUslerB5XeUFWvZRRLIlUGXqBVxF45jMyNSSUI95gWTQJl;
                           var40.reset(var41);
                           return;
                        }
                     }
                  }
               }

               List var54 = this.m$$xzohu6l9kzirbDRyJ99afpb0ZYBGF4n10jVvFNO0uQrZ4cX0TgWAfY8DoIhh2K6eEuTbiFh6OHlaNDlFLZQlU7IARUF2H2b72;
               ItemStack var42 = var4;
               ReplenishModule.MioType0283 var45 = ReplenishModule.MioType0283.m$$r9FoprATTdFhoi1IbvsnMQPGcfyLECzBFdc7GfVRel3qdhXfvrWSTjointCkUbuTstyJWKhHk3DbPdt7NyubFzf5vi2MlU0pt(
                  var42
               );
               int var44 = var3;
               List var43 = var54;
               var43.set(var44, var45);
            }

            if (var2
               && !(
                  m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof InventoryScreen
               )) {
               return;
            }

            for (int var51 = 0; var51 < 9; var51++) {
               int var48 = -2018406090;
               int var47 = var51;
               ReplenishModule var46 = this;
               if (var46.m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(var47, var48)) {
                  int var50 = -1036018400;
                  MioType0557 var49 = this.m$$aVPZgBWQIswxZ1vfVerTJ0iBHA7tw6MMMDi5OGV2Jfb6Z9uIEh7uUslerB5XeUFWvZRRLIlUGXqBVxF45jMyNSSUI95gWTQJl;
                  var49.reset(var50);
                  return;
               }
            }

            return;
         }
      }
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Item var1, int var2) {
      MioType0042 var5 = this.m$$bmDbsXWZQUlfaiubk8u0s2FX8BOdVGZMd11KjIUulNfVJutb4nuNHCWVjstn2j9E99hFY0dCpd9CkHOJiynALxHcMwLPxgAB5;
      MioEnum1089 var10000 = (MioEnum1089)var5.getValue();
      MioType0042 var6 = this.m$$IxCDzE5Ns9RUDsEt4Xu9jB1K4N4onWx932JRtBtch8Bmlsykpv9cPuFozXGf3LgZG9J8EtdKD9FX95uJp9VqpeGvKKXR7MwIq;
      Collection var9 = (Collection)var6.getValue();
      Item var8 = var1;
      MioEnum1089 var7 = var10000;
      if (!var7.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8, var9)) {
         return false;
      }

      boolean var32;
label38: {
         AutoCrystalModule var10 = (AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class);
         if (var10.isToggled()) {
            MioType0042 var11 = ((AutoCrystalModule)NativeBridge.module(AutoCrystalModule.class)).m$$j0MK1zHEPh7D5iyQtFLjsDi9JooiTdm3oxgrxJkNWbWUhyq394YpIr8WwLwwYwLmDizrxpV5M4oANsaBMvSjEVLJx6Yj3MhMj;
            Boolean var12 = (Boolean)var11.getValue();
            if (var12) {
               var32 = true;
               break label38;
            }
         }

         var32 = false;
      }

      boolean var3 = var32;
      Predicate<ItemStack> var10001 = var1x -> {
         ClientPlayerEntity var2x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         if (var1x != ((LivingEntity)var2x).getOffHandStack()) {
            if (!var3) {
               return true;
            }

            ItemStack var3x = var1x;
            if (var3x.getItem() != Items.TOTEM_OF_UNDYING) {
               return true;
            }
         }

         return false;
      };
      boolean var15 = true;
      Predicate<ItemStack> lambdaLocal14 = var10001;
      Item var13 = var1;
      int var4 = MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var13, lambdaLocal14, var15);
      if (var4 == -1 && var1 == Items.TOTEM_OF_UNDYING && !var3) {
         Predicate<ItemStack> var33 = var1x -> {
            ItemStack var2x = var1x;
            Item var10001x = var2x.getItem();
            int var5x = -219073633;
            Item var4x = var10001x;
            ReplenishModule var3x = this;
            if (var3x.m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i(var4x, var5x)) {
               ClientPlayerEntity var6x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               if (var1x != ((LivingEntity)var6x).getOffHandStack()) {
                  return true;
               }
            }

            return false;
         };
         boolean var17 = true;
         Predicate<ItemStack> lambdaLocal16 = var33;
         var4 = MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal16, var17);
      }

      if (var4 < 36 && var4 != -1) {
         int var20 = 605752999;
         int var19 = var2;
         ReplenishModule var18 = this;
         if (var18.m$$r9FoprATTdFhoi1IbvsnMQPGcfyLECzBFdc7GfVRel3qdhXfvrWSTjointCkUbuTstyJWKhHk3DbPdt7NyubFzf5vi2MlU0pt(var19, var20)) {
            ClientPlayerEntity var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            SlotActionType var25 = SlotActionType.QUICK_MOVE;
            byte var24 = 0;
            int var23 = var4;
            int var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler.syncId;
            ClientPlayerInteractionManager var21 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
            var21.clickSlot(var22, var23, var24, var25, (PlayerEntity)var26);
         } else {
            int var28 = -1867425045;
            int var27 = var2;
            int var34 = MioType1253.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var27, var28);
            int var31 = -1023718069;
            int var30 = var34;
            int var29 = var4;
            MioType1253.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var29, var30, var31);
         }

         return true;
      } else {
         return false;
      }
   }

   private boolean m$$r9FoprATTdFhoi1IbvsnMQPGcfyLECzBFdc7GfVRel3qdhXfvrWSTjointCkUbuTstyJWKhHk3DbPdt7NyubFzf5vi2MlU0pt(int var1, int var2) {
      for (int var3 = 0;
         var3 < (((-1690387696 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (-1690387696 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ -495483328);
         var3++
      ) {
         if (var3 != var1) {
            ClientPlayerEntity var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            PlayerInventory var10000 = ((PlayerEntity)var5).getInventory();
            int var7 = var3;
            PlayerInventory var6 = var10000;
            ItemStack var4 = var6.getStack(var7);
            ItemStack var8 = var4;
            if (var8.isEmpty()) {
               return false;
            }
         }
      }

      return true;
   }

   private boolean m$$VQ1S4FFKWiGTUZ1dIQuBwPBzI9Du7RSGbfdQlbwJJfRbInm3SQNxh7HQhSjkkHs4fh67vdftaxnh1dNbDUI1Meq3xc33GNC9i(Item var1, int var2) {
      return var1 == Items.ENCHANTED_GOLDEN_APPLE || var1 == Items.GOLDEN_APPLE;
   }

   private boolean m$$bIh7Z2iw22RIXQNqmDPtFeV5v50AxFxGJ3Udqi7PwsfEQyuctyrHQMdJ5vMbSKYQLH16rJOT6SPQNGle7YjADjD4imCg3WXgq(int var1, int var2) {
      ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var10000 = ((PlayerEntity)var11).getInventory();
      int var13 = var1;
      PlayerInventory var12 = var10000;
      ItemStack var3 = var12.getStack(var13);
      MioType0042 var14 = this.m$$bmDbsXWZQUlfaiubk8u0s2FX8BOdVGZMd11KjIUulNfVJutb4nuNHCWVjstn2j9E99hFY0dCpd9CkHOJiynALxHcMwLPxgAB5;
      MioEnum1089 var93 = (MioEnum1089)var14.getValue();
      ItemStack var15 = var3;
      Item var10001 = var15.getItem();
      MioType0042 var16 = this.m$$IxCDzE5Ns9RUDsEt4Xu9jB1K4N4onWx932JRtBtch8Bmlsykpv9cPuFozXGf3LgZG9J8EtdKD9FX95uJp9VqpeGvKKXR7MwIq;
      Collection var19 = (Collection)var16.getValue();
      Item var18 = var10001;
      MioEnum1089 var17 = var93;
      if (!var17.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var18, var19)) {
         return false;
      }

      MioType0042 var20 = this.m$$HwkOq8k8nIyoUjyQnZaoPnzHfKr4lFoqmH5KTNOs8yFDJt6djSWYcXvUuoI3dbG0uhrZzkQR6f96k973BGePZQc80bt510yup;
      Integer var21 = (Integer)var20.getValue();
      float var94 = var21.intValue();
      int var22 = (1115750910 + (var2 & 3) ^ 512) - (var2 & 65536) ^ 0;
      float var4 = var94 / Float.intBitsToFloat(var22);
      ItemStack var23 = var3;
      if (!var23.isEmpty()) {
         ItemStack var24 = var3;
         if (var24.getItem() != Items.AIR) {
            ItemStack var25 = var3;
            if (var25.isStackable()) {
               ItemStack var26 = var3;
               float var95 = var26.getCount();
               ItemStack var27 = var3;
               if (!(var95 / var27.getMaxCount() >= var4)) {
                  ItemStack var5 = null;
                  short var96 = 28139;
                  int var6 = -1;
                  long var104 = 8072385016388500878L;
                  int var7 = 0;
                  int var28 = 1560799489;
                  int var97 = (Integer.reverseBytes(var28) ^ var2 - 37) + 43 << 16;
                  int var29 = 1560799489;
                  int var30 = (var97 | (Integer.reverseBytes(var29) ^ var2 - 37) + 43 >>> 16) ^ -495483304;

                  for (int var8 = Integer.reverse(var30) - 37;
                     var8 < (((1152737300 ^ var2 + 2) + 15 >>> 15 | (1152737300 ^ var2 + 2) + 15 << 17) ^ protectionSeed) - 2;
                     var8++
                  ) {
                     ClientPlayerEntity var31 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
                     var10000 = ((PlayerEntity)var31).getInventory();
                     int var33 = var8;
                     PlayerInventory var32 = var10000;
                     ItemStack var9 = var32.getStack(var33);
                     ItemStack var35 = var3;
                     ItemStack var34 = var9;
                     boolean var10 = ItemStack.areItemsAndComponentsEqual(var34, var35);
                     ItemStack var36 = var9;
                     if (!var36.isEmpty() && var10) {
                        ItemStack var37 = var9;
                        if (var37.getCount() > var7) {
                           var6 = var8;
                           var5 = var9;
                           ItemStack var38 = var9;
                           var7 = var38.getCount();
                        }
                     }
                  }

                  XCarryModule var39 = (XCarryModule)NativeBridge.module(XCarryModule.class);
                  if (var39.isToggled()
                     && !(
                        m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof InventoryScreen
                     )) {
                     for (int var88 = 0; var88 <= ((66049 + (var2 & 3) ^ 512) - (var2 & 65536) ^ 0); var88++) {
                        PlayerScreenHandler var40 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.playerScreenHandler;
                        RecipeInputInventory var41 = var40.getCraftingInput();
                        List var99 = var41.getHeldStacks();
                        int var43 = var88;
                        List var42 = var99;
                        ItemStack var90 = (ItemStack)var42.get(var43);
                        ItemStack var45 = var3;
                        ItemStack var44 = var90;
                        boolean var92 = ItemStack.areItemsAndComponentsEqual(var44, var45);
                        ItemStack var46 = var90;
                        if (!var46.isEmpty() && var92) {
                           ItemStack var47 = var90;
                           if (var47.getCount() > var7) {
                              var6 = var88 + 1;
                              var5 = var90;
                              ItemStack var48 = var90;
                              var7 = var48.getCount();
                           }
                        }
                     }
                  }

                  if (var6 == -1) {
                     return false;
                  }

                  label71: {
                     ItemStack var49 = var5;
                     int var89 = var49.getMaxCount();
                     double var100 = var7;
                     double var105 = var89 * var4;
                     long var50 = 4609434218613702656L;
                     boolean var91 = var100 > var105 * 1.5 || var7 == var89;
                     int var54 = (201099247 + (~var2 & protectionSeed) ^ var2 >>> 3) - -1981933380;
                     boolean var53 = true;
                     MioType0948 var52 = MioClient.m$$4Qdsuca4hnM7NambPA6kfZdU4UfRfMCBOnFwQJn5rRbIAkE852xRDpcm0fSroCQF2kfV0cQeRQQD0ToLpa1fYY02LJpsG6VE7;
                     var52.m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(var53, var54);
                     MioType0042 var55 = this.m$$fDi7zQnt1SyyqgF9ds9Ux6inW4PXpQg7zF2bO18x78sXoHVZNjmL9OyFovfEyOURFv1a1ejZ1QHvmXvhmw36XUueUFAtCWnMm;
                     Boolean var56 = (Boolean)var55.getValue();
                     if (var56 && var7 != 1) {
                        ItemStack var57 = var3;
                        int var101 = var57.getMaxCount();
                        ItemStack var58 = var3;
                        if (var101 - var58.getCount() > var7) {
                           SlotActionType var73 = SlotActionType.PICKUP;
                           byte var72 = 0;
                           int var71 = var6;
                           MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var71, var72, var73);
                           SlotActionType var76 = SlotActionType.PICKUP;
                           byte var75 = 1;
                           int var74 = var6;
                           MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var74, var75, var76);
                           int var78 = (-890061855 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2);
                           int var77 = var1;
                           int var102 = MioType1253.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(
                              var77, var78
                           );
                           SlotActionType var81 = SlotActionType.PICKUP;
                           byte var80 = 0;
                           int var79 = var102;
                           MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var79, var80, var81);
                           break label71;
                        }
                     }

                     int var59 = (
                           (((803811480 ^ protectionSeed + var2) >>> 7 | (803811480 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                              | (((803811480 ^ protectionSeed + var2) >>> 7 | (803811480 ^ protectionSeed + var2) << 25) ^ var2) << 29
                        )
                        ^ protectionSeed;
                     if (MioType1253.m$$hBlARq16DfABd9ZSlDrZ0c9f6sMzjdWyDkkngtbULtUuQPpzqnyHZQs6Mko3Khe8BfnCPIpEZsFgV8qRR59VIJC9qaYCqMAPh(var59)) {
                        SlotActionType var62 = SlotActionType.QUICK_MOVE;
                        byte var61 = 0;
                        int var60 = var6;
                        MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var60, var61, var62);
                     } else if (var91) {
                        SlotActionType var65 = SlotActionType.SWAP;
                        int var64 = var1;
                        int var63 = var6;
                        MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var63, var64, var65);
                     } else {
                        int var67 = (int)(-1875448966L ^ var2 >>> 8);
                        int var66 = var1;
                        int var106 = MioType1253.m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(
                           var66, var67
                        );
                        int var70 = ((922405950 + var2 >>> 5 | 922405950 + var2 << 27) ^ var2 >>> 8) - protectionSeed;
                        int var69 = var106;
                        int var68 = var6;
                        MioType1253.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var68, var69, var70);
                     }
                  }

                  MioType0948 var103 = MioClient.m$$4Qdsuca4hnM7NambPA6kfZdU4UfRfMCBOnFwQJn5rRbIAkE852xRDpcm0fSroCQF2kfV0cQeRQQD0ToLpa1fYY02LJpsG6VE7;
                  int var82 = 1989256810;
                  int var10002 = (Integer.reverseBytes(var82) ^ var2 - 37) + 43 << 16;
                  int var83 = 1989256810;
                  int var84 = (var10002 | (Integer.reverseBytes(var83) ^ var2 - 37) + 43 >>> 16) ^ -495483304;
                  int var87 = Integer.reverse(var84) - 37;
                  boolean var86 = false;
                  MioType0948 var85 = var103;
                  var85.m$$7aIsGLf2r8oVJUszDmNNSdqG6Xqgw3Bs0EjSzzCeLdGyj4hHdpfe6F5zoPNPgVgnSdNtUuIe0eGnEF6ToijgKIVFpWXHkQEtI(var86, var87);
                  return true;
               }
            }
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{"= \u00cf\u00a1\u00e2\u00bb\u00fc\u00a7\u00b3\u008c`xhD.x>[\u008czq\u00d4r\u00f9", "\u00c0Xp\u00ae\u0015Z\u0002\u009bl"};
      e = var0;
      String[] var1 = new String[2];
      f = var1;
      long[] var2 = new long[]{
         -7811785634481714926L,
         -6533251742987671862L,
         8541441980586984456L,
         6402171237812091625L,
         -1392922644169537466L,
         -1398260550825764387L,
         7614206534313640085L,
         -7024258619927250264L,
         -7733305500368907160L,
         -6381151029913403802L,
         1579698987740449633L,
         -8450037276689430546L,
         8339738830943039096L,
         -869239841711028983L,
         -8417162735370635238L,
         5724384732249332955L,
         -7031793335570860570L,
         -1300587402147960656L,
         8098579700188953556L,
         -2781741769451413183L,
         -7268709760665579726L,
         -746955467493777604L,
         2945332774489064745L,
         3127168212240543350L,
         -6091915960419493376L,
         -2543025041310132788L,
         -254907237425756129L,
         -2800517177620418685L,
         8464266318340620547L,
         -8967636218359089250L,
         1978231974599086027L,
         -3090079839590871921L,
         -3088268782929042805L,
         -7953165270346011620L,
         5288038334667736749L,
         -7540195849760096974L,
         -5548572599478345273L,
         -1055101861754537702L,
         8723106421464067732L,
         -2295300442833708052L,
         -3058390348027225455L,
         3257221816726300524L,
         -4009873806608539844L,
         -8336938748839093105L,
         -3946094408380673046L,
         5747165830677760812L,
         1797599635494135019L,
         -4337175776107366656L,
         765406764356159531L,
         -1014016207631042433L,
         -4810873822429913040L,
         -2192039837282008886L,
         4658785921518301471L,
         -3967490639273481138L,
         7054778324557017149L,
         -2258817121422813574L,
         -2666394889963893642L,
         -400323735427800334L,
         7450853502264024744L,
         1268801879243303536L,
         -3404699100585454933L,
         8182627252694432106L,
         7406849191635948568L,
         5260028423064815632L,
         -2386183587710566334L,
         -2436895163479474873L,
         8914796105275447364L,
         2401488002234890525L,
         -7271134924537441137L,
         -7948796919316857906L,
         2452572369859214428L,
         -8035593506514901811L,
         3971141942867038789L,
         -181943639110037972L,
         -8496422444880918094L,
         -4552651294678313023L,
         2319206534509656130L,
         -6534007933641455348L
      };
      g = var2;
      Integer[] var3 = new Integer[78];
      h = var3;
      long[] var4 = new long[]{
         2562514552120994428L,
         3016646779764017566L,
         8707141491022533129L,
         1402991717132241484L,
         -5217969178390946815L,
         1904824432692936981L,
         2352668681939233427L
      };
      i = var4;
      Long[] var5 = new Long[7];
      j = var5;
      Object[] var6 = new Object[]{
         "bGKGS!bG\\\u001b_.x\f\\\u0005_;\u007f}\b]\b",
         "\u0015/s=Dk\u0015/daHd\u000fdd\u007fHq\b\u00156$\u0010;",
         "l\u001fT/N4l\u001fCsB;vTCmB.q%\u00116\u001ao",
         "2fX1W\u0019<o\u001f9P\u0002qnRx\u007f&l24\u001aV\u0014\r;8\u0019\u000e\u00151T\u000f4PE*:\u0002\u0010i\u0015\u0013o\u0014\u000eZ\u001ajk=jD81o\u0012$\n\"\u001cl\u0014.\u000b@\u0014l\u000e8P\u001d\u0017N8\u000eP\u0003g6\u0007;tC<HA\f\u000bF.PA\u0016}\u0006gB\u0019\u001dl\u0005\u0007w\u001b\u001f[BhoN\nf",
         boolean.class,
         int.class,
         void.class,
         "\u001bhdV.\u0014\u001bhs\n\"\u001b\u0001#s\u0014\"\u000e\u0006R\"KtL",
         "\u007ff\u0014e\u0001tti\u0005*`z\u007fb\u0001p",
         "uJM\r&\u0005{C\n\u0005!\u001e6BGD\n)oj\u0006\f\u0004\\WB&S#-wK2\u0006\u0001R.h\u0007\u000b6;j\u0018\u0014\u0014z\u0004z\\\u000b6\u0006/VI\u0005'\r%Z\u0018\u0016\n\r%@k\u0004\n.9kN7'\u000e=]X\nX\u0002#IM\b!\u0005]*H\u000b6y3l\u007f)\f(\f,zT-\u0003\u000fL\u0016&-\u000e",
         "Gv^,z\u001aGvIpv\u0015]=Inv\u0000ZL\u001b4!B",
         "2\u001e\u001a\u0014\nV<\u0017]\u001c\rMq\u0016\u0010]\"\u0001+:U\u001a+H48\u0006\u001f\u0014C7\n\u0001\u001a5R'B{\u0018,L\u0006Jr+4\b-\u0014e\b\u001a\u007f\nJW\u000e\nq2\u000bS)WS\u00171_.;c\r5VK2u\n#Y\u0014\fk\u0013)D=$L%\b\f\u0016Rm\u001b?X1\u0017m\u0016,\u0004@\u0002\n\u001d\u000eQ\u00161",
         "\u0013W\u0017\u0006\b>\u0018X\u0006Io<\rS\u0006\u0002T",
         "8IOd\n\u00176@\bl\r\f{AE-\n2fG\u0004@)(\u0013a2~2!fB)g\u0007\u001d\u0000B\u0007b\u0011:e@\u0018GR\u0000>}\"s%JfO%f\u0011O\u0002z\u0000s\u0001\u001d1T4m3J3\u001c+J->/\u001a#`\u0016.0~'C\u0019J\u0010a0\\RH\u0018I2zP9\u0004Z\u0013a7O=\u001c\u0013|;",
         "\u0003'\u0019\u0005\u0004M\b(\bJlM\u0006'\u001b",
         float.class,
         "\u0012}r(\u0006\u001f\u0012}et\n\u0010\b6ej\n\u0005\u000fG>3]@",
         "#/QT&\u0014='K\u001bD\b::",
         "/tlgXA!}+o_Zl|f.\u0001y\fK6P\u0002O\u0007{{}\u0002\u0017p#*a}T(a\u0016DgAqT\nMy^0v1DBG;\\\u000eiXc\u0018a)\u007fk@zyry\u0005F\u0006}p[P{6E\u0004>pE\rr&zw\u001c\u0018B\u001aOi~\u000bI{Lxe\r)tm@V/~%CU",
         "J\u000b\u001a\u0007geJ\u000b\r[kjP@\rEk\u007fW1_\u001e;?",
         "spr\\Jsx\u007fc\u0013&pv}a\\\n",
         "H\u000frg}4F\u00065oz/\u000b\u0007x.pj\u0010\b\u000ea#\u0019\\?;}E\u0017N\"8nc\u0001\u0017,6ku\u0014I\u001e;R`)u\u0012\n9f\u0012W\u0010\u0011rp*A\u0019oGe\u000b\u001d'mKv/t<%f$mv>ilE7S\u0002\b~~,\u0013\u0000-;Lo\u0012 )IA\u0003G\u00139yA\u0017c$\u001ebL",
         "l(;*g{r !e\naj%((=gi'",
         "xHq+IBxHfwEMb\u0003fiEXer42\u0016\u0018",
         ";\u001ds[\u0015G5\u00144S\u0012\\x\u0015y\u0012$k;7\u0016o,m=<)dLc!Lks\fY?\u0001\u0010\u0006,\u001e8*:~1lb\r0\u000fDR9:\u0005C\u001bi\u0014\u0000\u0014\u0007NE\u000f.\u000f^-]c\u001e5|?i720\u00003\u0019!6>\u0007\fl\u001a+3\u0001H\u001cd@nq\u001d\u0010\u0006.iq\u0004}\u0014>6\u007f2",
         "EU\ngE.NZ\u001b(/-ZV\u0010c",
         long.class,
         double.class,
         "U#r\u001b\fkU#eG\u0000dOheY\u0000qH\u00194\u0001R",
         "l6[L0\u001bb?\u001cD7\u0000/>Q\u0005\t7s%?u<7If\u0016O4GO\u0000\u001e\u0010\u0018&V 6R\u0010\u0015t%3K/-J\u0003\u001eh0\u001b{ \u001fK\u0010 S\u0016\u001bQ)\u0007i\u0003Eq5'{\u0003-h/>e\u001b,x\u0016\u0000x\u001bBb\u001e9w?\u0010b\u000f-2`\u001cj\u0016\u001dF\u0005B\u0016\t\u0007V\u001d:Jo",
         "<<b\u0005E 25%\rB;\u007f4hLmw%\u0018-\u000bd>:\u001a~\u000e[59(y\u000bz$)`\u0003\tc:\bh\n:{~#6\u001d\u0019U\t\u0004h/\u001fE\u0007<)+8\u0018%\u0019\u0013'?t\u0015\u0003\u0017.Z}\u0003\u0004\u0001!\u0005C\u001d\u001d\u000b<,k:+*t\u0007\u001d\u001b\u0015\u001d  X\u001b\u0018\u000e|QM|\u0013,)\u0007~k<}h<d\u00162\u0003y\u0006x!81'\tD&$\u001f\u00159A\u000b#\r*\\I:c\u001d\u000f9X\u000b?)-\u0018[\u000e\u0012>\u0001\u0019\u001f&%,\u0016XY~&:\u0016Q{\"\u001c\u001a\u0015\"\u001c\u001c%n9\u0001{-4\u0016\u001f\u0011}\u0017\u0000\u000b!&O$\u000b*\u0001\u0007};\u0002?:\u001b\u001bx\u001f\u001b%%",
         "e\t?\u001f])k\u0000x\u0017Z2&\u00015V~\u001eE+C6`\u000bi%u%\u00001~8d(n5<=t%\f\u0017\\\u000b[\u0005\u007f3j\u001cfCl0k\u001ff+\u0006\u0005`^W4B\u0007n\u0014V3G I\u001b'Dv\u0004Q%e\u0000\u0007~|&H\u001bU\u000fC9D6v\tL5P\u001ca,B\bf'\u0002\u0005L^#\u0002z",
         "<Sn!Tx2Z))Sc\u007f[dhg_c\u0006'\u001bWs)C\"\u000frae\u007fqxl\\\b\u0004\u00139ZR=\u0002\"!\r$!zx\u001c_z;x\u0016&|o?W\u0011\u0007ymgQ+-l\\\u0003p\u0015tVc\u001f|\u0001\u007fqe?r/+wP\tp9\u0007US\"\\\u000e=EU$y/'uT5\u007fyyn",
         "\u0014v5R\u001d\t\u0014v\"\u000e\u0011\u0006\u000e=\"\u0010\u0011\u0013\tLpK@S",
         "s\u00010jzcs\u0001'6vliJ'(vyn;rw!",
         "toM9#\"toZe/-n$Z{/8iU\b!{|",
         "7\u0007|>\u0017()\u000ffq_(3\u0005~6V3s6x:]4>\u0007~:",
         ";|\r.\ncbu\u0004;gfm{4.\u0003zf\u0007Q%\u0015?kmR?Y\u007f\u000b",
         "E+\u0004#\u0004cG|V<||\nh\ru>BJ\u0018.\t\f}o$!}-bo\u0007\u000b\u000fLPk)#\u0018?hV'\u0003\u00152tf\u0001#<<dw*P8\u0018i[\n/\u0007\u0003b\u0017\u0015?!3Sk\u000b?;1hH\n57\u001as_\u0006R\t3|V\u0005\b\u0019\u0018A\u001e'^\"6Yk\u0007,:5hIxWEG{T|\u000e/Da\u0018<n~\u0015w\u001c6_.\u0017tKD",
         "1:gA\u00014r<a\bj7,/n1\u0011i]^f?# K|z\u0013Z\u0017a|[!\u0010\u0019\u007f]{\u0015\u000e51NE(\u0010\u0017g=6N+7]de6Q\tX^z\u0015U\u0003d~g\u0003%*=3CK\u0015\u001b|x}1!\u001d<X\u007f\u000e$*nib\u0013$\u0010D@K-\b\u001c1\u007f_A\t QY7qQ0r;g\u001bR*>{\u0007J\b 8cmI\u0012lx\u0003<\u0013\u0018j`i?\tT*\u0000?}H\u0005i:xi\u000e\u0013R",
         "'\u001fwo9;q\u0005 `H/s\t*n$\u001d!Dv6Hq|\u0007ri\"rfK2\t",
         "$S*Ckv~\u0015)\u0006\u0001&sV\u0001X}<IM\u0005]f.i*p[s\u007fu@sA??\u0015C;\u00040\"kJ,\u00008G",
         "?K\u000eQ\u0017ehEAO/a~u\u001bC@dhE|\u0017Fn?[MGDmh)",
         "k>%[\u000e\u007fu6>H`e`;5A\fW7vm\u0018`;o5mF\n8uy-&[b\u007f\u007f5LXx3?U\u001d\u0002r5'?\u001e\u0018>uG9\u0016\u000714{6W\u0001p\r 3]\u0012|}81L\u0001\u00001=lI[:v)*_`",
         "\f)O{+JZ3\u0018tZ^X?\u0012z6l\nrN#Z\u0000\\-HokP^.\u001f\u001d",
         "\u000b\u0015jD`<^\u001a7\u0010\u0012\u001cq\u0013\u0001,s%Z\bm'/wK+\u000f9-\u0017l\f4\u0006wv\b+7\u000fcvl+j\u001d[\u0015D5\u0000@m\u0017|&9\u0016o*wU:A\\#{\f\u001f\u0007^4l\u0004\r!J5j;a7V+uT2\u0007` \t(7 B\b[R\u0001&R%\u007f, DR>U'\u0010}s(L\u0019)Ajw\u000eUPFp<\r\u000b:EjpMk",
         "%6gL!\u0002|w\"N_\u0000m*$\u001a\u0011\u00029|\u0017w\u0003\t\u000ff9Jf$+x%M\u001a<\u0019I5E.!\fM,a\u0011\t*9\u0011E\u0001?,beR3\u0005\u0011h Q\u0000>\u001dd9J9\u0019\ne\u0003A\"9:z/i\u0000&!F=\u0010\u0013\u000f\u0019j\"\u0014\u0019\u0014<l\u0010Y1X?gdn;8y~\"+f\u000f|`/Z0\u0015+o^Oo\\&x9\u0016.\u0019$\u0006",
         "bb\u007fUQ/;yu\u0001!uq)J$p{\u000f8p8Gq=f\u007f\u0004@m\u0013TO\u0001mj\u0001k*\t\\*\u0011NO\u0018mv%ln\u001bh[2@o_@l W.\u0019\u0018o6W';DU\u0016TT\\zlbxw;K}\u001a^g=qI\u0007`P\u000fBB&@q=]K3{m[\u001eV\u0017dSd\u0018mm>o\u001e\\(a5\u0016_Cbee|\\Y.%\u0005-\rO*/4}\u000fL}]",
         "(ilL\u0007aq`eYj\u007fulf_\u0011h\u0018)iWRer*s\u001b\u0012\u0005#py\u001d\no j5]j",
         "}lu~\b_>js7c\\`yu\u0004\u0007p\u0016,,p/W\u0005\u001fy\u007f1b(\u0019o\u001c[R};+5&K.9J?/Z/3z2\td\b)H3:a4'l(\u0012y\u001e\fnp&Z+nV.\u000e\t\u0006;s\u0005;x4\u0018G5-V\u0012el\u00149\u0004}\u000bT\f(\b5<D\u0005\u001a|\u0005\ruNX[>mu$[Ar-\u0015u\nWv'$%\bT!U",
         "&:\u0010ImI2gU\u001f]K/$GR]\n -\u0012N7\t:aR.aK{0\u0011\u0014&_=&*",
         "qo\u001dF$H'uJIU\\%y@G9nw4\u001e\u0018U\u0002!k\u001aRdR#hM ",
         "6\u0013\u000fT\f\u001f.\u000f\\%V\u000b)\r\u0002Id]lPY\u00153X%\u001c\u0000U\u000f]7\u0000\t%",
         "/\u0000\u000bSy\u00025X@\u0003C[fK\u0001(2\u0007\u0018\u001c#Yr\u000e/79\u001a'l\u0011\u001bA\t}\\\u0005\u0007K\b\u001fZ'\u0001C\u001e\u001fD\u0004\"\u001e\u000esq\u0014<\u0010\u0018:t\u00116\u000b'1\u007f;)\u001fS\u0013O\u0018\u001f\u0014 !e*\f\u0011\u0000$~\u0014\u001f\u001f\u0019\u0002p\u000f\u001e\u0018\f-\u0006r9\n\u0019\u0019g:\u0005JX*o\u0007\u0003<cx\\8_\u001a\t{Ft\u001fzX*Pp\u0015K\b(S'g",
         "B\u001be\u0007R\tC\f-\u0006cWE\u001d=\u0010\u000fe\u0015XfO^2C\u000fb\u001a\u0011\bZ\\&Jc",
         "\rH=Z\u001a\\T\txXd^ET|z>V3(Nx\u001aE'\u0019_v[~\u0005\nAD\u001ckS\u0017iY\u001a]()<\u0007\u001aT\u0004?^x:VW\u0019x\u0007%\u0001\u0013\u001e4a\u0000q\u0018\u0018X\u0004\u000f_\u000b\u0002:\\\u000e`\u0002\u001ekr\u001dU\r%;Z\u001fj\u0007\u0015`c\n_\"\u0018Kb\u001d@\u0015\u0002:P%k\u0012\u0013]=]FYC}G\u0019\u0003UH\u0004",
         "X\u00014W0^L\\q\u0001\u0000C\u0010Hgp{\u001da9o~ITw\u001bsR0c]\u001bR`zmC:rTdA\r)Lizc[Z?\u000fACa\u0003lw;}d9sT?wX\u0019nBO^\u0001TJ\n\u007fo@\u001ftpKi\u0000?vON^R\u000ekRNdx'Blbh\r\u0018V\u0000cTm>>0a@E\u0016w\fx\u001f\u0007Z\u000e\u000bbT\u0004\u0004d\bx\u0018Dd5Yn\u001cNUe[mK<",
         ",je\bZ(uqo\\*r?!v\bdpkwEev{]mkX\u0013Vysw_oNKBgW[S^F~sd{x2CWtM~i7@FwCcrCuLOokXLkXnQSWKhq}{uTsMo\u0002f}Kap\u0006lfngBKD*ml6|NJ+up9\u0011ua5lS\u0012o-u\f\u0002He+mf\u0001R)k\r7PD-a<gRGz\u0013",
         "\u0002L[[E\u0011\u0003DR\u00154\u001c\u0004Wl\u0002P\u000e\u0004+\u000f\u0017R\u000e\u0015LK\u0015\t\u000fi",
         ">j2Iq0}l4\u0000\u001a3#\u007f\u000e9K=]n4%|7o0;\u0019{+A\u0002\u000b\u001cV,S=n\u0014glC\u0018\u000b\u0005V0w:*\u0006S\u001d`\u0016+B{*r\u0001j\u0004#)d\u0001c&\u007f\u0013D\u0002\u0010AA*0.3&p;H\b# J\u000fU6\u0014\u0012y\u0004t\u00165 f\ra-)F%\u0010E2\u0017yb9m77\u0012#=f8RBs85!c\u0012q;bSi\u001bhno9j\u0001$.\u000f",
         "w39'\u000b\u001a.:02f\u0004*634\u001d\u0013\r9\"#\u001d~|*,v\u0006\u0014\u007f0`6fE%:f.\fF?v&N",
         "\u0014WNlc\u0010GV[h\u001d\u001b\u001bHBiq)O\f\u00187!~\u0014\b\u0013`&\u0001H\u0005^5\u001d",
         "IS[QcJ\r\u0016WZ\u001aU\u001dR\u000b\rvgO\u001e[P\u001a\u000b\u0012\\S\np\b\b\u0010\u0013j",
         "HB\u0017c\u0002\"P^D\u0012X6W\\\u001a~jb\u001b\u0003L\"=9HP\u001flSjIE\u001b\u0012",
         "'\u0011<[RZd\u0017:\u00129Y:\u0004\u0000+hWD\u0015:7_]vK5\u000bXAXy\u0005\u000euFJF`\u0006D\u0006Zc\u0005\u0017uZnA$\u0014pwym%PX@kzd\u0016\u0000C}zm4\\y]y\u001eSb@)U=4SQQs-2ieLM\u001a\u0000Znmm;2EgxV'T\u0006z\\I\u0019k\u0002^d\u0010<\u0001\u0001D(P\\P[N.H6SA\u0002n(0[^\r/\u0014?\u001aXL\u0016\u0014&RV\u0007,S2\u0014@<",
         "$V7[2\u0019}M=\u000fBC7\u001d\u00003{}'\u007f\u0010)\u001dGTm\u00038{JZh# =~QC\u001f[\u000e[$k\u0005%(Hwh:\u0000=dY_\u0004\u0000\u0003@~\n\u00053\u0004V{\u000e\u001e3\"}yR=*9\u001auQ`U<JuM7\u001a$F\"]\u0018\u0000\u000e{Z\b\u001b\u0007;\u001dkZeQ\r`P\u0000?j{[+\n'\u0010?\u001e'\u0001^Q T#Q4R:\u0018c1e\u0003,\u001ci\u00005\u0001/K\u001b",
         "S9jVq\u0012LiqW\u0003\u0011Y>i\u0003j\u001d`0i\u0013n{\u00050cTqJU2`\u0003\u0003",
         "eW(o&&2Ygq\u001e82I\u0016hw<95a{py-\u00041ys._\u000e8`&#5\r\",fCcOc}%y$[%k\u001e",
         "n\u007fh/)\u001d\u007f&d-L\u0011,k\t\u0003\u001d\u001fRz3\u001f*\u0015`$<#-\tN\u0016\f&\u0000\u000e\\)i.1NL\f\f?\u0000\u0012x.-<\u0005?o\u0002,x-\b}\u0015m>u\u000bk\u0015d\u001c)1K\u0016\u0017{\u0017\b?:4\u001c&\u0019G\u001c$\u001a\u001c-Z\"\u0013(/&{\u00022\u001a0/n9.|s2J&\u0010Cq\bf:)$5\n=;U-&Iz$()w\u001b|Gn*\"Nrv>(!\u0019\u0000",
         "{fDh \u0010z~EyL\ny~Db 8.3\u001e5uo~x\u001cu}T\u007foTtL",
         "0zB\u001al/f`\u0015\u0015\u001d;dl\u001f\u001bq\t6!F@\u001dekbG\u001cwfq.\u0007|",
         "{\u0017\u001c\u0000V\u000f~\u0005\u0000\t&V(\u001b\r\u0002Jdx[VU&\b'\u0015U\u0005L\u000b=Y\u0015e\u001fYx\u0001\u001c\u0014IC/\u000em",
         "\u0013U_G \u0015PSY\u000eK\u0016\u000e@_\u0013\f\u0002D\u0000S'\u00190\u001f1m\u0010pN`UN\f.\f\u001b\u0016\u000f\u0007\u0015<\u0012\tR)v6\\Va-\t9p \u007f0s7s2tK%I\\U\u000f\u001e\u0012\u001dOS\u0004\u001d\u0019\u0015KTrL\u00044E\u0014@;r!{\u0014b\u000e >oQq\u001a:\u0011B\bC\u0006\u000b\bg+\u0001wp\u0011PT_\u001ds\u000b\u001c\u0014?L)\u0001\u001a\fUO3MZl\u0004\u00159KB\u0006\u0007\u000fu\u000b\"",
         "\u000ez\u001c~\u0017_Wa\u0016*g\u0005\u001d1\u001f\u000e\u0007_c'\u00140]Zk\\%\u0016!\u0019TQ-3)\ro \u000br_)AS\u0005\u0000%[lq\f.X8Nf\u001b\u0002>\u0011Lv\t>\u001d hX\u0019\rZ\u001etw.\f69u]Lq\u001d\"vAK\u0014?9wR\u0011\"X1ST9-+\\Px> \\?ar\fO\\\u0002C%\u0015%_\u0018\u000feut\u0005\u0012\t}\u001fw\u001f^I\u001dN&\tZC,\u001e$\n\r1",
         "^:k'!eGi/wS$X(Tq1-\r4>r+aMTi65\"I3-4n#5i(,.#R-*w/_",
         "{&Fz[9l7\u001c<).8pEkh0[\u0018\u00148S{s\u00028_R9X9<Dr'm\u0013DRP$kg0y\u0011\u0006v\u0007\bpb&P05sKwt\u001c\u0016zG&*\u0012GpN\u0013R\u0004\u0015\\F-O0<~t6U1Bof-Y\u0012D^N*v39Cw\u0005l\u0003*BJ\u0012Y ;\u0002\u0012\"zf\b3B y1z9K9,<\u0010:Qul\\Fx\u0010$/f\u0001lV2\u0014",
         "_eL\f>dF6\b\\L1YwsZ.,\fk\u0019Y4`L\u000bN\u001d*#Hl\n\u001fq\"4",
         "8\r\u000e\u001fJ\u0000{\u000b\bV!\u0003%\u00182op\r[\t\bsG\u0007iW\u0007O@\u001bGe7Jm\u001cUZRB\\\\E\u007f7Sm\u0000q]\u0016Ph-fq\u0017\u0014@\u001atfVR\u0018\u0019bf_pD#Be,\u0017z\u001a6I\u000fpK\u000bNo\u001fvq?SQ(DB4rq\tv]=gJ\u0015\u0010\u001e CU+/\u0018\u001b9\u000f\u0017U\\^5\u0004nWN\u0004mQ\u0005\u0016J\u000fb4UFO\\{\u0005\u0005DL\u000b\t\u000f\f]\u0019\u0006c\f\u0016\u0011Yf",
         "0zi4\u0006\u000b<.=8>\u0001`of.R34+<p\u0005d6qtq^\u000e5k81>Yqu{5Y\u001ds.zI\u0003\rbn>&\u000fY6b\u0006",
         "U\u001de\u0001n\u0018\u0000\u00128U\u001c\f\u0010\u0006\u0002EC,\u0016_\u0007r@3(\n8ur6:\u001e1A@&7?>dn3\u0002$\u0005`_2R,:\tp\t&\t&f~\nT\u0004dyC5S$`rA\t\u000f[4~r:0\u000fc`!\u0011!\u001d!J%V%\b\u001bux%\u0011\u001e\u0000Jp\u0000*8\u0011uf\u0010\u0010\u0007-8!\u0016\r\u001e#_e\u0014V\u001f_\u0004fS\u0004XeCr\u0015\u0012c",
         "\u001d5|?tH\u0016,,%J\u001d\u001a+(\b+\u0005\u0006\u0011 \u000e-\u0004\u0017)*B+\u001f\u0004?>~2@FsG vH\u0013v8|{\u0005FM",
         "q4c,\u0004xi(0]^ln*n1l?*u8]\u0002k/,x,Tqx#\t",
         "[\t$H|\u000e\r\u0013sG\r\u001a\u000f\u001fyIa(]R!\u001f\rF\u001fS\"Ww\u0002Z_).",
         "04\u000e\u001f:6f.Y\u0010K\"d\"S\u001e'\u00102g\u000eFtG04\u000e\u001f:6f.Y\u0010K~ccU\b:(y4Zyp.gdAH ,d33",
         "\"s\u0019f\u001d\u0006>m\u0017>m\u0002*qIg\u00010|1\u0013=Pg~g\u0014f\u001c\u0016(}Cim"
      };
      m = var6;
      String[] var7 = new String[85];
      var7[4] = "java/lang/Boolean";
      var7[5] = "java/lang/Integer";
      var7[6] = "java/lang/Void";
      var7[15] = "java/lang/Float";
      var7[26] = "java/lang/Long";
      var7[27] = "java/lang/Double";
      n = var7;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "Replenish";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Replenishes your hotbar.";
   }

   private record MioType0283(Item a, boolean b) {
      public static final ReplenishModule.MioType0283 m$$thYL3D6G5cK6jCffMg4hbUw8tIiMaEMlOK3Rn4S4CfhXk22HBOl51lU5dFsj1R9OjhMBBn8VX3haVIwR5xQB2tnCACEt47Gse = new ReplenishModule.MioType0283(
         Items.AIR, false
      );
      private static int protectionSeed = -389688566;
      private static final Object[] recordAuxiliary_a;
      private static final String[] recordAuxiliary_b;

      public static ReplenishModule.MioType0283 m$$r9FoprATTdFhoi1IbvsnMQPGcfyLECzBFdc7GfVRel3qdhXfvrWSTjointCkUbuTstyJWKhHk3DbPdt7NyubFzf5vi2MlU0pt(
         ItemStack var0
      ) {
         ItemStack var1 = var0;
         Item var10002 = var1.getItem();
         ComponentType var3 = DataComponentTypes.CUSTOM_NAME;
         ItemStack var2 = var0;
         return new ReplenishModule.MioType0283(var10002, ((ComponentHolder)var2).contains(var3));
      }

      private static void recordAuxiliaryMethod_a() {
         recordAuxiliary_a[0] = " \u0005&||+ \u00051 p$:N1>p1=?ce({";
         recordAuxiliary_a[1] = "kM\u000b)\u001fqkM\u001cu\u0013~q\u0006\u001ck\u0013kvwF4A)";
         recordAuxiliary_a[2] = boolean.class;
         recordAuxiliary_b[2] = "java/lang/Boolean";
         recordAuxiliary_a[3] = "1RC!$m1RT}(b+\u0019Tc(w,h\u00068p6";
         recordAuxiliary_a[4] = "\",v>pQ,%16wJa$|w\\}8\f=?R\b\u0000$\u001d`uy -\t5W\u0006y\u000e<8`o=~/',P-:0\u0005P{\u0001/>\u0014[q\r~-9[q\u0017\r?9xm<(\f\u0014Xi\n>1kTw\u001e+3\u0012S\t}.0\u0005/g;\u0019\u0012?~X{\u001co\u001eU[\u001bp\u001d\u001eX";
         recordAuxiliary_a[5] = long.class;
         recordAuxiliary_b[5] = "java/lang/Long";
         recordAuxiliary_a[6] = int.class;
         recordAuxiliary_b[6] = "java/lang/Integer";
         recordAuxiliary_a[7] = "m$\u0007`24f+\u0016/S:m \u0012u";
         recordAuxiliary_a[8] = "O\\SXF@\u0019E\u0010!\\U\u0003@OMn\u0005@\u0010\u0012\u001f9D\u0002]U\u001e\tCNQ(\u0018X\u0007\u0016\u001fXJR\u0005\u0005 ";
         recordAuxiliary_a[9] = "J\u000eLL\u001eC\u001c\u0017\u000f5\u0004V\u0006\u0012PY6\u0004KJ\u00065[U\u0018OQ\fXF\u001e\u00007";
         recordAuxiliary_a[10] = "mY\u0013\u0013I7*DTQ2\u0000\u0012L;rS99WWy\u000fk(t5g\r\u000b\u000fS\u000eXWjkt\rQCj\u000ftPC{\t'j:\u001eM\u000b\u001fy\u0003HO6\u0014\n\u0000\u001f|?\u0018S%Y~(\u000f[7\u007fj)\td[iv7\u0016\u000b\bY@<jw\r~b\u00148\r;xr9\u001cs\u001a\u001ar\"6x*#\u000ei2SWN_ n\u000fj\u001f]67U\u000eL\u0003-h4";
      }

      static {
         Object[] var10 = new Object[]{
            " \u0005&||+ \u00051 p$:N1>p1=?ce({",
            "kM\u000b)\u001fqkM\u001cu\u0013~q\u0006\u001ck\u0013kvwF4A)",
            boolean.class,
            "1RC!$m1RT}(b+\u0019Tc(w,h\u00068p6",
            "\",v>pQ,%16wJa$|w\\}8\f=?R\b\u0000$\u001d`uy -\t5W\u0006y\u000e<8`o=~/',P-:0\u0005P{\u0001/>\u0014[q\r~-9[q\u0017\r?9xm<(\f\u0014Xi\n>1kTw\u001e+3\u0012S\t}.0\u0005/g;\u0019\u0012?~X{\u001co\u001eU[\u001bp\u001d\u001eX",
            long.class,
            int.class,
            "m$\u0007`24f+\u0016/S:m \u0012u",
            "O\\SXF@\u0019E\u0010!\\U\u0003@OMn\u0005@\u0010\u0012\u001f9D\u0002]U\u001e\tCNQ(\u0018X\u0007\u0016\u001fXJR\u0005\u0005 ",
            "J\u000eLL\u001eC\u001c\u0017\u000f5\u0004V\u0006\u0012PY6\u0004KJ\u00065[U\u0018OQ\fXF\u001e\u00007",
            "mY\u0013\u0013I7*DTQ2\u0000\u0012L;rS99WWy\u000fk(t5g\r\u000b\u000fS\u000eXWjkt\rQCj\u000ftPC{\t'j:\u001eM\u000b\u001fy\u0003HO6\u0014\n\u0000\u001f|?\u0018S%Y~(\u000f[7\u007fj)\td[iv7\u0016\u000b\bY@<jw\r~b\u00148\r;xr9\u001cs\u001a\u001ar\"6x*#\u000ei2SWN_ n\u000fj\u001f]67U\u000eL\u0003-h4"
         };
         recordAuxiliary_a = var10;
         String[] var11 = new String[11];
         var11[2] = "java/lang/Boolean";
         var11[5] = "java/lang/Long";
         var11[6] = "java/lang/Integer";
         recordAuxiliary_b = var11;
      }
   }

   public static class VisibilityRule01 implements Predicate {
      private ReplenishModule m$$0OMmiAijHto2OiSHXlIHVgWICUIatfM9L68VfxXeNGhovSIkjcRS4rE0huBYUvVAZYxI2gKbgauK8oqnXptXgQjTiCNn2YOVG;

      public VisibilityRule01(ReplenishModule var1) {
         this.m$$0OMmiAijHto2OiSHXlIHVgWICUIatfM9L68VfxXeNGhovSIkjcRS4rE0huBYUvVAZYxI2gKbgauK8oqnXptXgQjTiCNn2YOVG = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$0OMmiAijHto2OiSHXlIHVgWICUIatfM9L68VfxXeNGhovSIkjcRS4rE0huBYUvVAZYxI2gKbgauK8oqnXptXgQjTiCNn2YOVG.m$$Adcbancsk3vcld60gI8sYjP7X3bw4k8jYuDrGhmDT0ont89Nh3Cs8dk9NOMWCnUz0fTMseCyUiGqg9WlCioyxYlfJsXThZPaj;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }

   public static class VisibilityRule02 implements Predicate {
      private ReplenishModule m$$FfHp5wrTAEVKGyN4TbTVsHOweTrU3LGPuCDS4PwJbRO0PUilQ9ICCguatt49Mr941XnWPeL67IDLuEdDhPvxqAh03LTMvseOR;

      public VisibilityRule02(ReplenishModule var1) {
         this.m$$FfHp5wrTAEVKGyN4TbTVsHOweTrU3LGPuCDS4PwJbRO0PUilQ9ICCguatt49Mr941XnWPeL67IDLuEdDhPvxqAh03LTMvseOR = var1;
      }

      @Override
      public boolean test(Object var1) {
         int var3 = 298435390;
         MioType0042 var2 = this.m$$FfHp5wrTAEVKGyN4TbTVsHOweTrU3LGPuCDS4PwJbRO0PUilQ9ICCguatt49Mr941XnWPeL67IDLuEdDhPvxqAh03LTMvseOR.m$$Adcbancsk3vcld60gI8sYjP7X3bw4k8jYuDrGhmDT0ont89Nh3Cs8dk9NOMWCnUz0fTMseCyUiGqg9WlCioyxYlfJsXThZPaj;
         return var2.m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(var3);
      }
   }
}
