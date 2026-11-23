package me.mioclient;

import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import me.mioclient.mixin.MioContract1955;
import me.mioclient.portable.NativeBridge;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.inventory.RecipeInputInventory;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public final class MioType1253 implements MioContract1416 {
   private static ItemSaverModule m$$oxU0g0027FV9tGufV3BigyztyEAeGHi23mAvxTa5T6ptLeIlrJpycxlAMX5iFhuVnUYrdF68IDmc0QvrLXeRnK9xQfLE6w7H3;
   private static final Text m$$vgnXaFxsevx8LjO2mQoixbmmhulvtwmqLfq9e2Vo0Gc2YBLnodYWn1bDqOxU0UUV9Oz9RRMJ2ug8iCy0fuo7unKgg8Ty318nz = Text.translatable(
      "container.enderchest"
   );
   private static int protectionSeed = -1749871003;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   private MioType1253() {
   }

   public static void m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(int var0, int var1) {
      if (var0 >= 0
         && var0 <= (((-1447249070 + (protectionSeed ^ var1) ^ 18) >>> 10 | (-1447249070 + (protectionSeed ^ var1) ^ 18) << 22) - (var1 << 17) ^ 1272548146)) {
         ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var10000 = ((PlayerEntity)var2).getInventory();
         int var4 = var0;
         PlayerInventory var3 = var10000;
         var3.setSelectedSlot(var4);
         ((MioContract1955)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager).sync();
      }
   }

   public static void m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(int var0, int var1) {
      if (var0 >= 0) {
         int var3 = ((452605573 + var1 >>> 15 | 452605573 + var1 << 17) ^ var1 >>> 4) - protectionSeed;
         int var2 = var0;
         int var10000 = m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(var2, var3);
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var5 = ((PlayerEntity)var4).getInventory();
         int var7 = var5.getSelectedSlot();
         int var6 = var10000;
         m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var6, var7);
      }
   }

   public static void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(int var0, int var1) {
      if (var0 >= 0 && var1 >= 0) {
         SlotActionType var4 = SlotActionType.SWAP;
         int var3 = var1;
         int var2 = var0;
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, var3, var4);
      }
   }

   public static void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(int var0, int var1, int var2) {
      if (var0 >= 0 && var1 >= 0) {
         if (var0 < (2005522022 - (1749871002 | var2) ^ var2 >>> 1)) {
            SlotActionType var5 = SlotActionType.SWAP;
            byte var4 = 0;
            int var3 = var0;
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4, var5);
            SlotActionType var8 = SlotActionType.SWAP;
            byte var7 = 0;
            int var6 = var1;
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7, var8);
            SlotActionType var11 = SlotActionType.SWAP;
            byte var10 = 0;
            int var9 = var0;
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10, var11);
         } else {
            int var10001 = var0 - (2005522022 - (1749871002 | var2) ^ var2 >>> 1);
            SlotActionType var14 = SlotActionType.SWAP;
            int var13 = var10001;
            int var12 = var1;
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12, var13, var14);
         }
      }
   }

   public static void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(int var0, int var1, int var2) {
      if (var0 != MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD
         && var1 != MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD) {
         SlotActionType var5 = SlotActionType.PICKUP;
         byte var4 = 0;
         int var3 = var0;
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4, var5);
         SlotActionType var8 = SlotActionType.PICKUP;
         byte var7 = 0;
         int var6 = var1;
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7, var8);
         ScreenHandler var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler;
         ItemStack var10 = var9.getCursorStack();
         if (!var10.isEmpty()) {
            SlotActionType var13 = SlotActionType.PICKUP;
            byte var12 = 0;
            int var11 = var0;
            m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var11, var12, var13);
         }
      }
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      int var0, int var1, SlotActionType var2
   ) {
      int var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler.syncId;
      SlotActionType var7 = var2;
      int var6 = var1;
      int var5 = var0;
      int var4 = var3;
      m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4, var5, var6, var7);
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      int var0, int var1, int var2, SlotActionType var3
   ) {
      ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      SlotActionType var8 = var3;
      int var7 = var2;
      int var6 = var1;
      int var5 = var0;
      ClientPlayerInteractionManager var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager;
      var4.clickSlot(var5, var6, var7, var8, (PlayerEntity)var9);
   }

   public static int m$$iJ3keIJPFMSwQY3nHndeUnfkrB0lyN1xkQCzF23cDor7WVazbedxUdP2f0JCNFz6BiuVeRFJz2EMQU10MeSs3AQvrhT7h0ruX(int var0) {
      ClientPlayerEntity var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var2 = ((PlayerEntity)var1).getInventory();
      return var2.getSelectedSlot();
   }

   public static int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Item var0, boolean var1) {
      Predicate<ItemStack> var10001 = var0x -> true;
      boolean var4 = var1;
      Predicate<ItemStack> lambdaLocal3 = var10001;
      Item var2 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2, lambdaLocal3, var4);
   }

   public static int m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Item var0) {
      Predicate<ItemStack> var10001 = var0x -> true;
      boolean var3 = false;
      Predicate<ItemStack> lambdaLocal2 = var10001;
      Item var1 = var0;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1, lambdaLocal2, var3);
   }

   public static int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Item... var0) {
      Predicate<ItemStack> var10000 = var1x -> {
         ItemStack var2x = var1x;
         Item var4 = var2x.getItem();
         Item[] var3 = var0;
         return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
      };
      boolean var2 = false;
      Predicate<ItemStack> lambdaLocal1 = var10000;
      return m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal1, var2);
   }

   public static int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Item var0, Predicate var1, boolean var2
   ) {
      int var6 = -1963971170;
      MioType0948 var5 = MioClient.m$$4Qdsuca4hnM7NambPA6kfZdU4UfRfMCBOnFwQJn5rRbIAkE852xRDpcm0fSroCQF2kfV0cQeRQQD0ToLpa1fYY02LJpsG6VE7;
      if (!var5.m$$4pMtyZNlpyVjZ5UD0eEOEWI46rB1UfLPj4nUaEn3fUmmcFh7TKgVgZB8Eq1SPfYDsCuNJtlJUHdlnZsUdo1SrbaGqyqxBh3R8(var6)) {
         ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         ItemStack var8 = ((LivingEntity)var7).getOffHandStack();
         if (var0.equals(var8.getItem())) {
            ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            ItemStack var11 = ((LivingEntity)var9).getOffHandStack();
            Predicate var10 = var1;
            if (var10.test(var11)) {
               return MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
            }
         }
      }

      for (int var3 = 36; var3 >= 0; var3--) {
         ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var10000 = ((PlayerEntity)var12).getInventory();
         int var14 = var3;
         PlayerInventory var13 = var10000;
         ItemStack var4 = var13.getStack(var14);
         ItemStack var15 = var4;
         if (var15.getItem() == var0) {
            ItemStack var17 = var4;
            Predicate var16 = var1;
            if (var16.test(var17)) {
               if (var3 < 9) {
                  var3 += 36;
               }

               return var3;
            }
         }
      }

      if (var2) {
         for (int var25 = 0; var25 <= 3; var25++) {
            PlayerScreenHandler var18 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.playerScreenHandler;
            RecipeInputInventory var19 = var18.getCraftingInput();
            List var27 = var19.getHeldStacks();
            int var21 = var25;
            List var20 = var27;
            ItemStack var26 = (ItemStack)var20.get(var21);
            ItemStack var22 = var26;
            if (var22.getItem() == var0) {
               ItemStack var24 = var26;
               Predicate var23 = var1;
               if (var23.test(var24)) {
                  return var25 + 1;
               }
            }
         }
      }

      return MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
   }

   public static int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Predicate var0, boolean var1) {
      for (int var2 = 35; var2 >= (var1 ? 9 : 0); var2--) {
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var10000 = ((PlayerEntity)var4).getInventory();
         int var6 = var2;
         PlayerInventory var5 = var10000;
         ItemStack var3 = var5.getStack(var6);
         ItemStack var8 = var3;
         Predicate var7 = var0;
         if (var7.test(var8)) {
            return var2;
         }
      }

      return MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
   }

   public static int m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Item... var0) {
      for (Item var4 : var0) {
         for (int var5 = 0; var5 < 9; var5++) {
            ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            PlayerInventory var10000 = ((PlayerEntity)var6).getInventory();
            int var8 = var5;
            PlayerInventory var7 = var10000;
            ItemStack var9 = var7.getStack(var8);
            if (var9.getItem() == var4) {
               return var5;
            }
         }
      }

      return MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
   }

   public static int m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Item... var0) {
      Predicate<ItemStack> var10000 = var1x -> {
         for (Item var5 : var0) {
            ItemStack var6 = var1x;
            if (var5.equals(var6.getItem())) {
               return true;
            }
         }

         return false;
      };
      int var2 = 140598435;
      Predicate<ItemStack> lambdaLocal1 = var10000;
      return m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(lambdaLocal1, var2);
   }

   public static int m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Item var0, int var1) {
      Predicate<ItemStack> var10000 = var1x -> {
         ItemStack var2x = var1x;
         return var2x.getItem().equals(var0);
      };
      int var3 = (int)(150623976L ^ var1 >>> 8);
      Predicate<ItemStack> lambdaLocal2 = var10000;
      return m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(lambdaLocal2, var3);
   }

   public static int m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Predicate var0, int var1) {
      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var6 = ((LivingEntity)var4).getMainHandStack();
      Predicate var5 = var0;
      if (var5.test(var6)) {
         ClientPlayerEntity var7 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var8 = ((PlayerEntity)var7).getInventory();
         return var8.getSelectedSlot();
      }

      for (int var2 = 0; var2 < (int)(549205L ^ var1 >>> 8); var2++) {
         ClientPlayerEntity var9 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var10000 = ((PlayerEntity)var9).getInventory();
         int var11 = var2;
         PlayerInventory var10 = var10000;
         ItemStack var3 = var10.getStack(var11);
         ItemStack var13 = var3;
         Predicate var12 = var0;
         if (var12.test(var13)) {
            return var2;
         }
      }

      return MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
   }

   public static int m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(Predicate var0, int var1) {
      short var10000 = 27664;
      int var2 = 0;
      int var5 = ((-928004812 + (protectionSeed - var1) >>> 6 | -928004812 + (protectionSeed - var1) << 26) ^ protectionSeed + var1) - var1;

      for (int var3 = Integer.reverseBytes(var5) ^ protectionSeed; var3 >= 0; var3--) {
         ClientPlayerEntity var6 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var21 = ((PlayerEntity)var6).getInventory();
         int var8 = var3;
         PlayerInventory var7 = var21;
         ItemStack var4 = var7.getStack(var8);
         ItemStack var10 = var4;
         Predicate var9 = var0;
         if (var9.test(var10)) {
            ItemStack var11 = var4;
            var2 += var11.getCount();
         }
      }

      for (int var19 = 0;
         var19 <= (((-159238350 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-159238350 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -1749870986);
         var19++
      ) {
         PlayerScreenHandler var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.playerScreenHandler;
         RecipeInputInventory var13 = var12.getCraftingInput();
         List var22 = var13.getHeldStacks();
         int var15 = var19;
         List var14 = var22;
         ItemStack var20 = (ItemStack)var14.get(var15);
         ItemStack var17 = var20;
         Predicate var16 = var0;
         if (var16.test(var17)) {
            ItemStack var18 = var20;
            var2 += var18.getCount();
         }
      }

      return var2;
   }

   public static Hand m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Item var0, int var1) {
      ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var3 = ((LivingEntity)var2).getOffHandStack();
      if (var3.getItem() == var0) {
         return Hand.OFF_HAND;
      }

      ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var5 = ((LivingEntity)var4).getMainHandStack();
      return var5.getItem() == var0 ? Hand.MAIN_HAND : null;
   }

   public static float m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(PlayerEntity var0) {
      int var5 = 1120403456;
      float var1 = 100.0F;
      PlayerEntity var6 = var0;
      List var7 = MioType1238.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6);
      Iterator var2 = var7.iterator();

      while (true) {
         Iterator var8 = var2;
         if (!var8.hasNext()) {
            return var1;
         }

         Iterator var9 = var2;
         ItemStack var3 = (ItemStack)var9.next();
         ItemStack var10 = var3;
         float var4 = m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var10);
         if (var4 < var1) {
            var1 = var4;
         }
      }
   }

   public static float m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(ItemStack var0) {
      short var10000 = 23570;
      ItemStack var3 = var0;
      float var10001 = var3.getMaxDamage();
      ItemStack var4 = var0;
      var10001 -= var4.getDamage();
      ItemStack var5 = var0;
      float var1 = var10001 / var5.getMaxDamage();
      int var6 = 1065353216;
      float var2 = 1.0F - var1;
      int var7 = 1120403456;
      return 100 - (int)(var2 * 100.0F);
   }

   public static int m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(int var0, int var1) {
      return var0 > MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD
            && var0 < (((-108988790 - (protectionSeed ^ var1) ^ var1 + 31) >>> 13 | (-108988790 - (protectionSeed ^ var1) ^ var1 + 31) << 19) ^ -1749870986)
         ? (117554069 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1) + var0
         : var0;
   }

   public static int m$$DRtGlHbnoO2FU5uFU4sBQc6G92TxC3egt1oI8RRPMff5zmLGl5gngcytNMFAYulKedewFXJlmZikeG6VjwvdhHVQIzRo2c3W6(int var0) {
      short var10000 = 30685;
      int var1 = 0;

      for (int var2 = 36; var2 >= 0; var2--) {
         ClientPlayerEntity var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var8 = ((PlayerEntity)var4).getInventory();
         int var6 = var2;
         PlayerInventory var5 = var8;
         ItemStack var3 = var5.getStack(var6);
         ItemStack var7 = var3;
         if (var7.isEmpty()) {
            var1++;
         }
      }

      return var1;
   }

   public static boolean m$$n1K1lh4Xm332fcDHol835LP0dc7VV9Fi9sEi07Yjp77XknPB8SoD4Mo0wwgTklDdjSV737IoBCnkWfaR3s0e9yDo4l1b65G2e(int var0) {
      for (int var1 = -1459093937 - (1749871002 | var0) ^ var0 >>> 1; var1 >= 0; var1--) {
         ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var10000 = ((PlayerEntity)var3).getInventory();
         int var5 = var1;
         PlayerInventory var4 = var10000;
         ItemStack var2 = var4.getStack(var5);
         ItemStack var6 = var2;
         if (var6.isEmpty()) {
            return false;
         }
      }

      return true;
   }

   public static boolean m$$hBlARq16DfABd9ZSlDrZ0c9f6sMzjdWyDkkngtbULtUuQPpzqnyHZQs6Mko3Khe8BfnCPIpEZsFgV8qRR59VIJC9qaYCqMAPh(int var0) {
      for (int var1 = 0; var1 < (894643896 + (~var0 & protectionSeed) ^ var0 >>> 3) - 1590450580; var1++) {
         ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var10000 = ((PlayerEntity)var3).getInventory();
         int var5 = var1;
         PlayerInventory var4 = var10000;
         ItemStack var2 = var4.getStack(var5);
         ItemStack var6 = var2;
         if (var6.isEmpty()) {
            return false;
         }
      }

      return true;
   }

   public static void m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(int var0, int var1) {
      if (var0 >= 0 && var0 <= ((973991804 + var1 >>> 5 | 973991804 + var1 << 27) ^ var1 >>> 8) - protectionSeed) {
         ClientPlayerEntity var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         PlayerInventory var10000 = ((PlayerEntity)var2).getInventory();
         int var4 = var0;
         PlayerInventory var3 = var10000;
         var3.setSelectedSlot(var4);
         ((MioContract1955)m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.interactionManager).sync();
      }
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      EquipmentSlot var0, ItemStack var1
   ) {
      if (var0 == null) {
         return false;
      } else {
         ComponentType var5 = DataComponentTypes.EQUIPPABLE;
         ItemStack var4 = var1;
         if (((ComponentHolder)var4).get(var5) instanceof EquippableComponent var2) {
            EquippableComponent var6 = var2;
            return var6.slot() == var0;
         } else {
            ItemStack var7 = var1;
            return var7.getItem() == Items.ELYTRA && var0 == EquipmentSlot.CHEST;
         }
      }
   }

   public static EquipmentSlot m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(int var0, int var1) {
      return switch (var0) {
         case 36 -> EquipmentSlot.FEET;
         case 37 -> EquipmentSlot.LEGS;
         case 38 -> EquipmentSlot.CHEST;
         case 39 -> EquipmentSlot.HEAD;
         default -> null;
      };
   }

   public static int m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(BlockPos var0, boolean var1, int var2) {
      double var3 = MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
      int var5 = MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
      BlockPos var12 = var0;
      ClientWorld var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var6 = ((World)var11).getBlockState(var12);
      int var7 = 0;

      while (true) {
         int var10001;
         if (!var1) {
            int var13 = ((1184299898 + (protectionSeed - var2) >>> 6 | 1184299898 + (protectionSeed - var2) << 26) ^ protectionSeed + var2) - var2;
            var10001 = Integer.reverseBytes(var13) ^ protectionSeed;
         } else {
            var10001 = ((-92080886 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (-92080886 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ -1749870986;
         }

         if (var7 >= var10001) {
            return var5;
         }

         label45: {
            ClientPlayerEntity var14 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            PlayerInventory var10000 = ((PlayerEntity)var14).getInventory();
            int var16 = var7;
            PlayerInventory var15 = var10000;
            ItemStack var8 = var15.getStack(var16);
            ItemSaverModule var17 = (ItemSaverModule)NativeBridge.module(ItemSaverModule.class);
            if (var17.isToggled()) {
               int var19 = ((-1099819533 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (-1099819533 - (protectionSeed ^ var2) ^ var2 + 31) << 19)
                  ^ -1749870986;
               ItemStack var18 = var8;
               if (!ItemSaverModule.m$$GRXhVf5beELZZ2RbLDNWzfzWGOMOqFBL08xUbWZp8Q85wrVNkVNy7TQFyVvA8NkeGdEPsPhsMtbXlCAqKtw64NEBBEilreVyk(var18, var19)) {
                  break label45;
               }
            }

            ClientPlayerEntity var20 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            if (((PlayerEntity)var20).isCreative()) {
               TagKey var22 = ItemTags.SWORDS;
               ItemStack var21 = var8;
               if (var21.isIn(var22)) {
                  break label45;
               }
            }

            BlockState var24 = var6;
            ItemStack var23 = var8;
            double var9 = var23.getMiningSpeedMultiplier(var24);
            if (var9 > var3) {
               var3 = var9;
               var5 = var7;
            } else {
               ClientPlayerEntity var25 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
               PlayerInventory var26 = ((PlayerEntity)var25).getInventory();
               if (var7 == var26.getSelectedSlot() && var9 == var3) {
                  var5 = var7;
               }
            }
         }

         var7++;
      }
   }

   public static boolean m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(Item var0, int var1) {
      if (var0 instanceof BlockItem var2) {
         BlockItem var3 = var2;
         if (var3.getBlock() instanceof ShulkerBoxBlock) {
            return true;
         }
      }

      return false;
   }

   public static ItemStack m$$FLpZpz8JLn18QzyHAQRxTCmrNbnlhjroHusRtLNxUkWdgmV9DRKFSZZ3lGzIvt75iXmOtEfaRvAwHO0C78VHVFjrTUhBVSSdP(int var0) {
      ScreenHandler var1 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler;
      return var1.getCursorStack();
   }

   public static MioType1253.MioType1254 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      Item var0, boolean var1
   ) {
      Predicate<ItemStack> var10000 = var1x -> {
         Item var3x = var0;
         ItemStack var2x = var1x;
         return var2x.isOf(var3x);
      };
      boolean var3 = var1;
      Predicate<ItemStack> lambdaLocal2 = var10000;
      return m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(lambdaLocal2, var3);
   }

   public static MioType1253.MioType1254 m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      Predicate var0, boolean var1
   ) {
      ClientPlayerEntity var3 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      ItemStack var5 = ((LivingEntity)var3).getOffHandStack();
      Predicate var4 = var0;
      if (var4.test(var5)) {
         return new MioType1253.MioType1254(-2, false, Hand.OFF_HAND);
      } else {
         int var7 = 140598435;
         Predicate var6 = var0;
         int var2 = m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var6, var7);
         if (var2 == MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD && var1) {
            boolean var9 = true;
            Predicate var8 = var0;
            var2 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8, var9);
            return new MioType1253.MioType1254(var2, false, Hand.MAIN_HAND);
         } else {
            return new MioType1253.MioType1254(var2, true, Hand.MAIN_HAND);
         }
      }
   }

   public static void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1253.MioType1254 var0) {
      MioType1253.MioType1254 var1 = var0;
      if (var1.a() >= 0) {
         MioType1253.MioType1254 var2 = var0;
         if (!var2.m$$LDsOpDgwttLV8GIZsJOF0zpXA7sEPP3ohQfgm6EWxnUdULXiIqRclWqKvctxyw34mg4b93vDwuvIK3qStbnh6SUfXGdcq5C3O()) {
            MioType1253.MioType1254 var3 = var0;
            if (var3.b()) {
               MioType1253.MioType1254 var4 = var0;
               int var10000 = var4.a();
               int var6 = 1002650110;
               int var5 = var10000;
               m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var5, var6);
            } else {
               MioType1253.MioType1254 var7 = var0;
               int var10 = var7.a();
               int var9 = -213459677;
               int var8 = var10;
               m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var8, var9);
            }

            return;
         }
      }
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      int var0, MioType1253.MioType1254 var1
   ) {
      MioType1253.MioType1254 var2 = var1;
      if (var2.a() >= 0) {
         MioType1253.MioType1254 var3 = var1;
         if (var3.b()) {
            int var5 = 1002650110;
            int var4 = var0;
            m$$CARjfpdWidvLrUMGoMtafe6gB79kdezWcq1x6xbas3exWjKZeVyL3S2pDJffp7XJN0HCY1LOgUIO2DqZth1nljUOoc4NAdnk5(var4, var5);
         } else {
            MioType1253.MioType1254 var6 = var1;
            int var10000 = var6.a();
            int var8 = -213459677;
            int var7 = var10000;
            m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var7, var8);
         }
      }
   }

   public static void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      int var0, MioType1253.MioType1254 var1, Runnable var2
   ) {
      MioType1253.MioType1254 var3 = var1;
      if (var3.m$$ZH20gWjdxubCOv4I14QKY2SugEl4bm03pL8PbmjNVjAxnaQKDz6gkaQKRFU8ktNJA3LrnDogJGXFyKhDsjNqxBuOokHCdI95S()) {
         MioType1253.MioType1254 var4 = var1;
         m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var4);
         Runnable var5 = var2;
         var5.run();
         MioType1253.MioType1254 var7 = var1;
         int var6 = var0;
         m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var6, var7);
      }
   }

   private static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Object[] var0, Object var1) {
      for (Object var5 : var0) {
         if (var5.equals(var1)) {
            return true;
         }
      }

      return false;
   }

   public static boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Screen var0) {
      if (var0 != null) {
         Screen var1 = var0;
         if (var1.getTitle().equals(m$$vgnXaFxsevx8LjO2mQoixbmmhulvtwmqLfq9e2Vo0Gc2YBLnodYWn1bDqOxU0UUV9Oz9RRMJ2ug8iCy0fuo7unKgg8Ty318nz)) {
            return true;
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      g[0] = "u\u001d)4W\u000eu\u001d>h[\u0001oV>v[\u0014h'l,\fV";
      g[1] = int.class;
      h[1] = "java/lang/Integer";
      g[2] = "Z*\u001c\u000f\u001d\u000bZ*\u000bS\u0011\u0004@a\u000bM\u0011\u0011G\u0010Y\u0016I[";
      g[3] = boolean.class;
      h[3] = "java/lang/Boolean";
      g[4] = "T\\xXMuT\\o\u0004AzN\u0017o\u001aAoIf;B\u0016";
      g[5] = "_\r]GW9A\u0005G\b\u001f9[\u000f_O\u0016\"\u001b<YC\u001d%V\r_C";
      g[6] = "@+NpzDK$_?\u001bJ@/[e";
      g[7] = ".\u0000l*Y\u0014 \t+\"^\u000fm\bfcY1p\u000e'\u000ez+\u0005(\u00110a\"p\u000b\n)T\u001e\u0016\u000b$,B9s\t;\t\u0001\u0003(4\u0001=vIp\u0006\u0006(BL\u00143#=R\u001e'\u001d\u0017#`I%U\b\u0004~=9S\u0000.E-&7\u0004\rJI\u0006(\u0013\u0012\u0001K\u000e\u0000\u00114\u0003:\u0012\u00130/dL+U02h";
      g[8] = "RIg6T\u001fRIpjX\u0010H\u0002ptX\u0005Os\"/\u0000D";
      g[9] = "ta \u001evFta7BzIn*7\\z\\i[e\u0007*\u001c";
      g[10] = void.class;
      h[10] = "java/lang/Void";
      g[11] = "\u0013Yi<zH\u0013Y~`vG\t\u0012~~vR\u000ec/'!\u0010";
      g[12] = "\u001c\u001b\\\r2B\u0017\u0014MBOZ\u0004\u0013D\u000b";
      g[13] = "Uk(\u0002!*Uk?^-%O ?@-0HQi\u001eys";
      g[14] = "w\u0000&nJzy\tafMa4\b,'fVm moh#U\bM0ORu\u0001Yem-,\"lhZDhR\u007fw\u0016{x\u0016`UjPT\u0003nDaZXR}iaZB!oiBFi\u0004\\DbB_\u0012a;n\\K\u0007cBi\"(\u0002`U\u0015Ln5BoDs.0?NopN\\MNb";
      g[15] = long.class;
      h[15] = "java/lang/Long";
      g[16] = "a\tDxKpo\u0000\u0003pLk\"\u0001N1KU?\u0007\u000f\\hOJ!9bsF?\u0002\"{FzY\u0002\f~P]<\u0000\u0013[\u0013gg=)od-?\u000f.zP([:\u000bo@zh\u0014?qr-j\\ VlYvZ(|WIi>,_X-I!;@\u0013/A\t9f\u0011^]\u001a\u0018}v(d\\\u0018`z;aHNAjFo6_{vqe\u0004\u0001tJvy*3DO[~8\f!Gj>()DV[b\u001c\u000beU^O\u000b'd\u0011vx\u00190%W.{\u000f0,urA/3_\u0012Lx[\u001f|u}i#9lsG]>\u0007[AtV\u001f'zsk_\n\u001cf\u0015(B.\u0003X";
      g[17] = "-|89F5-|/eJ:77/{J/0F} \u001bo";
      g[18] = "j\u0012\u0007\u000e\u001bBd\u001b@\u0006\u001cY)\u001a\rG\u0016@^\u0015O/\u001eFE\u0013xP\u0004]j\rS9\u0000NO\u0018k\f\u0002ke\"fV\u0014ae/p'\u001cIF'\u001b\u0007*wu\u001e\u001b\"\u0006ZV\u0019Y[>U5\u0001c\u00176C>\u0016@\u0019\u0003}a\u0007n\b\u0016T5\u000fX\u0000<\u0014>NO\u0000\u0006\u0018T:\u0011WJ`h._\r\n";
      g[19] = ":%B\u0011\u000474,\u0005\u0019\u0003,y-HX,\bdq.:\u0005:\u0005x\"9];9\u0017\u0015\u0014\u0003k\"y\u00180:;\u001b,\u000e.\t4b('J\u0017\u00169,\b\u0004Y\f\u0014/\u000e\u000eXn\u001c/\u0014\u0018\u00033\u001f\r\".\u0003-ou\u001d\u001b'm4\u000b[,Xh&\u0013[6.(o\u0001\u0003=?+\u000f4\u0001?\bl`,T*5";
      g[20] = "}\u000b\u0018\fJ=}\u000b\u000fPF2g@\u000fNF'`1Z\u0011\u001f";
      g[21] = "\u00129\tf\u0016\r\u00129\u001e:\u001a\u0002\br\u001e$\u001a\u0017\u000f\u0003O{H\\";
      g[22] = "\u0002qp]5'\u0002qg\u00019(\u0018:g\u001f9=\u001fK6E`~";
      g[23] = float.class;
      h[23] = "java/lang/Float";
      g[24] = "\"2\\\u000b=q\"2KW1~8yKI1k?\b\u001e\u001df*";
      g[25] = "\u001fU\u0013,>\u001b\u0014Z\u0002cY\u0019\u0001Q\u0002(b";
      g[26] = "\u0007%A\u001de\"\u0007%VAi-\u001dnV_i8\u001a\u001f\u0004\u0004<|";
      g[27] = "AX\u001c\u0005a@AX\u000bYmO[\u0013\u000bGmZ\\bZ\u00198\u0011";
      g[28] = "UJ\nz\"FKB\u00105EGZY\u001docA";
      g[29] = " 4\u0005\u0002Se+;\u0014M;e%4\u0007";
      g[30] = "LY\u000b\u0010B\u0002BPL\u0018E\u0019\u000fQ\u0001YC\u0017\u0017V_8\u001a\u000b\u0014Xu2z?WVj\u0004s\u0007\u0013j\u00156`#dsb\u0016l\u001cJFhJ\u0019\u0000kYK\b\u001b]lzfM\u001e>\u0018f\\Na\u0017\u0018\u000fR\u0014r9vtdLY\u0019q_`-\u007f+v~p?\u001e+WP\u0016(_\u0018[n\u0010$h]iLFMM";
      g[31] = "'g?8\u0000\u001b'g(d\f\u0014=,(z\f\u0001:]z XE";
      g[32] = "\u0012Z\u0010*`P\fR\ne\u0002L\u000bO";
      g[33] = "' xCY\u000e' o\u001fU\u0001=ko\u0001U\u0014:\u001a=Z\u0006T";
      g[34] = "<=(u?9<=?)36&v?73#!\u0007dndf";
      g[35] = "2\u0016a\u0010\u0017\t9\u0019p_k\u00106\u0019v\u0013U\u0000";
      g[36] = "\u0001Uc+?+tuh$.d\u0015{c/*>a";
      g[37] = ".)Sz(4.)D&$;4bD8$.3\u0013\u0013gr";
      g[38] = "\rl\u0014F\u001c?\rl\u0003\u001a\u00100\u0017'\u0003\u0004\u0010%\u0010VV[G";
      g[39] = ";O@\u0019\t[;OWE\u0005T!\u0004W[\u0005A&u\u0005\u0007U\u000bg";
      g[40] = "9Hhex\u000e9H\u007f9t\u0001#\u0003\u007f't\u0014$r-x%S";
      g[41] = "\u001f72f!2\u001f7%:-=\u0005|%$-(\u0002\r\u007f{\u007fj";
      g[42] = "\"F<\r\u0018;,O{\u0005\u001f aN6D)\u0017\"lY9!\u0011$gf2A\u001f8\u0017$%\u0001%&Z_P!b!qu(<\u0010{V\u007fYI. aJ\u0015\u0016\u0015\r[[QC9\u0016u@\b !zEz*2\u0015.i\u007fV>e8mqQ\u0001\u0010\u0003p|WE`}\u001b!'\u0010l\u001fu&'\t\u0001\rey)?";
      g[43] = "dyh&ML(m?-#U9oa3Ogh(=k\u001a0di?1H]m*s5#\u00011m8dY\b?({T";
      g[44] = "/z0@-\u00155i#\u0004\u0013\u0001 v </\u001fr>'Cv\fvb\\";
      g[45] = "WUixC6\u0004\u001f3l&6FCxcA/&7G`d\u000b\u00102DL\u001cn35}{x\"3\u0003}Sy<\u0000\u0003^PXo\u0006%c[l\u0003\u0011\u000f9C^8\u0005!mvZ-(\u000fgk\u001b),\u0013?)[i\u001678M^\u001e\u0012\u00148]b(\u0000\u0013g\u007fH\u0019.\u0006_(c\u0002WPoiK=\u001b\"P\u0012Lh\u0001^b.Kl\u0001Q\u0002-F(\u0016\nyl^+Zo";
      g[46] = " oh\u0013I\u001f<p;\u0011.\f%s\u001f\u001dR\u0016\u001fh\u001b\u0018I\u0004?\u000flMNP/alLS\u0006C`l\u001dM\u0011:6,\u0016\u0016m";
      g[47] = "\u001ek-\"Ry\u0018q}'#h\u0004q\u0010aCi\u0005rk [jI\u0017";
      g[48] = ".'84\u0007I)-2agG:)97\u000bumdang\u001bf5d<\t\u001bg(2P^\u00137h5>^\u0012*>YiVBj97iW_<Ug4\u0000[n:%2\u0016EW0d2\nG5e$1\r\"h5\",\u0002Y)-!`g";
      g[49] = "A:O5(oI7_hX\f4?c\u000395\u001f$\u000f\beg\u000e\u0007m\u0016g\u0007) V)=fM\u0007U )f)\u0007\b2\u0011\u0005\u0001\u0019bo'\u00079\n[9%:2yXn\u00163> }(\u0014$)(o\u000e\u0000%/\u0017\u0003\u0018\u001c;0xP(*0L\u0004U\u000f\b\u0018\u001e~c\t\u00185:\u0000Bk\u0018.\u0010\u000brR2f\u0016|L(:5\n$2ki>M+\\kh#\u001bG";
      g[50] = "az,\u0010\u0003B*,9\u001fn\u00175a \u0019\u0002%e-~ORr#g|\u0012WL3\"'\u001bnN \"x\u0005\u0011\u00173&$~";
      g[51] = "boA\u0018\u007fL|9\u001d\u0016\u000fP*y~g^^ThD{iTf6KGnHH\u0004{BCOZ;\u001eJr\u000fJ\u001e{[CS~<ZXF~i\u0010[\u001cnI{\u0007\u001aZ6Jm\u0007\u0013xjpM\u0004`\u001fTI9(CxeXA\u000eS~_l\\0dLlg}\u0010E~snh+Y\u00180sL4g'j\bd8GE?Hg?\"BfG95R\u0017lQ?U";
      g[52] = "\b\rz{<L[G oYL\u0019\u001bMQ\bBg\nwM?HUTxq8T{fHt\u0015SiY-|$\u0013y|Hm\u0015OM^in\u0010bZrh*8UHe)l`V^e N<l~fS)\u0002U\nJpN3Drl`H\tpoRWz:{NrvH%r[Ij.fo\u007fVT\u0011!\u0016VNc(#\u0014UX\u0011-!\u0016\rLnt2\u0012Q7+/?DY\u0007.n<F5";
      g[53] = "[\u000bP\u001a2ZZ\u001b\n\u0004PMN\u0007T\u0013<\u007f\u0019F\bHh(\u0013\u0011]\u0006>T_\u0005\n\rP";
      g[54] = "ip\u0010X#_<z\u0006^CNpt\u0018\u000e?Hv\u0019\u0000\u001b/S2k\u001a\b<\u0017\f";
      g[55] = "~$j%6/-n01S/o2]\u000f\u0002!\u0011#g\u00135+#}h/27\rOX*\u001f0\u001fp=\".p\u000fUX3\u001f,;wy0\u001a\u0001,[xt26>L92j5(L0\u00106\u000f\bOCw\b6|c`\u00109'\u0004Ep\u0016\u0003\u0013\u0019{G$0\u00188[f\u0016/\u0011-`zpl\f\t\u007fDOowx.~+!:?\"\u0001um,.r1p,/,\u001e8~3w/p8\u007f.!C";
      g[56] = "sE[dbz \u000f\u0001p\u0007zbSlNVt\u001cBVRa~.\u001cYnfb\u0000.ikKe\u0012\u0011\fcz%\u00024irKy6\u0016HqNT!:I5fc3-\bs>`%-\u0001QbZ\u0005.r6\\cq\u0002QQmr\t$AWWF\u0014\u001avedM5:WW{D \u0001K18Y\u0004\u001eu\u000e>..B\\`>/3\u00140d<t\u007f\u001f\fc8tp\u007f\u000fn|c+\u0004Nv\u007f/N";
      g[57] = "-OK'\"-~\u0005\u00113G-<YZ< 4\\-e?\u0005\u0010j(f\u0013}uI/_$\u00199I\u0019_\f\u0018'z\u0019|\u000f9t|?A\u0004\r\u0018k\u0015\u001b\u001c?#\u007f;O);6R\u0015E4z2V\t\u001dv:rl-\u001a\u0012?\u0005h\u000e\u001a\u0002\u00033z\tE )\u0002T\u001c}w\u0002\u0019-JM6*&a8rM{u+E_)58lI wy.}\u0019\u0010r8-\u007fuJv,ypIMr,v\u0010";
      g[58] = "H\u0005>H1;\u001bOd\\T;Y\u0013\tb\u00055'\u00023~2?\u0015\\<B5#;n\fG\u0018$)QiO)d9t\f^\u00188\rV-]\u001d\u0015\u001az,\u00195\"\bmm_m!\u001emd}1\u001b>n\u0017\u001a\u000f\"JB4}>32d${\u0004\u0007/Z\u0013I7\f\u000ez2{(\u0005\u001bA.\u001dk\u0018?^\u0010\"mo\u0015\u00029Lmn\bTU\u001be>HS;\u001bd#\u001e?kF3'LP)@%9u\u00005Y(;\u000eA-Zd^";
      g[59] = "\u0004rIN* J?\u000eBU8U4\u000e~i<\u0007w\t\u00010/\u0003+rDk\"U#BA*!WO";
      g[60] = "\\(g\u0006rb[,g\t\u0012;\u001a?H{i\u0019N_cHn\"rM<xS\fMQKy*,NCE\bi\u0013nK7Pr\u0007X|i\t_\u0001FuQ[O\u001afrMNH5RLutl5Jc}H)bS|0]#eH_sJl\u001fu(uln4Ps2lO0f\\`\\kc}(K7(`P~`\u0007-!S|\f";
      g[61] = "\r\u000fIx'e\u0004\u0001\u0015\u007f\u0019~\u0005\u0002\u0013yuLROI. \u001b\u000fG\u001e}adR\u0018\u001d&\u0019";
      g[62] = "r4DfZ\u007ft7\u0006W\u0007un0\u001e;5%.kIW[)rm\u00159[(o;yn\u0005t|=I%SasP";
      g[63] = "\u0011^<]cSB\u0014fI\u0006S\u0000H\u000bwW]~Y1k`WL\u0007>WgKb5\u000eRJLp\nkZ{\f`/\u000eKJPT\r/HO}C!.\fgJQ6oJ?IG6fhcsg5\u0015\u000f]J\u0013\u00196hl[k?&nVov\u0001\u0011\\edW!0nzmB\u001a,\b9pf\u0005\u00127;L\u0016\u0000,IzM\u001c_W\u000b;\r\u001c\u001b3EvJ\u0010dm\t`[@ThHcY,]fW;ZB]gJm6";
      g[64] = "X~c\u000b\r|BmpO3nSyI\u001aCr:81\u0011^b\n=p\u0012\\\u000e";
      g[65] = "#wR\bGwv}D\u000e'h+b \u000e\u0016g{rN\u000e\u0017z-\u001e\u001cO\u0018?=aE\\\u001ccF";
      g[66] = "\u0001W\u000e\\TO\u0007TLm\tE\u001dST\u0001;\u0016^\u000e\bWl\u0011PS\u000e\u0001\u0002\u0011QNXm";
      g[67] = "\u0007,$[N\u001bM#e\u0019v\u0015P\"uC\u001a'\u0003n%\u001bFp\u0007`sI\u001a@\u0002!pKv";
      g[68] = "orx%?^hvx*_\u0007)eATeZj\u0016qx/\u001fo\u0002Tjc#<uJW\u000eX^4|Y;^o,+/'&5\u0011yq=$[+Zd9\u000b\\\n_fa\rf JW\u0005,Xyph\u0019 LrWn9.b&Q[\u000f,t\nsX$\u0000C0c^\"%b*S_3#4tH\u0014e\\c$\u007f$`\u001d`&\u0013";
      g[69] = "g\r\u000f\u0006Hw4GU\u0012-wv\u001b\u001e\u001dJn\u0016o!\u001eoJ j\"2\u0017/\u0003m\u001b\u0005sc\u0003[\u001b-r}0[8.S.6}\u0005%gB!W_=Uy5y\u000b\bQl\u0018W\u0001\u0015\u0010h\u001cKYWP(&o^3U_\"L^#ii0K\u0001\u0001CX\u001e^9VhCg\b\t\u0017@|+z6l\u0014#:\n\b\u0002\u0014\"'\\dU\u001crg[\nU\u001do17[\fVn?L\u001a\u0014U\"Z";
      g[70] = ";~US\u001c\u0015p(@\\q@oeYZ\u001dr9 \u0004\u0002J%b\"ZT\bUyaSFq\u001f<\u007fTQA\u001a}|V=";
      g[71] = "l&\u001e= ,&)_\u007f\u0018\";(O%t\u0010hl\u0010s\u0018~18A/(5g-NB";
      g[72] = "(R\u001e\u0014#.c\u0004\u000b\u001bN{|I\u0012\u001d\"I.\u0004JKN#k\u000f\u0016\u00010bj\u0005Iz";
      g[73] = "mQ%p(^>G#?SFj\\ye?t<\u001c#?n#>Gul>\u0013u\u0011`cS";
      g[74] = "\u0010qNgrzC;\u0014s\u0017z\u0001gK0Wa\\\u0017\u0018rUqMrTlKVT\"\\K'bh\u0007NuN\\c'i0H!o6Np,S}t\u001bt)DV\u0016GKQ}q\bolVG\u0016+@C-^w\u0010\\1/T\u0015\u000b~bH~a\u0017AsZ!m!zvu|U5GOIt\u001c)D\r..MvIc./P %4&\u007f\u0010'K4'bFK\u001amlcH0[uo/-";
      g[75] = "\rB^q&9\u001c\u001aP7B;\u0001X@(.\tS\u001b\u0019vB?\u001eY\u0010,>4\u001eUCO";
      g[76] = "\u000ft\u0015\u0001V4\f6L\u0011'`\u0012-P-\u001c2Jt(\u0000Zb\u0013v\u0014\u001cVa\rH";
      g[77] = "\u001f:7EgATl\"J\n\u0014K!;Lf&\u0019lg\u0014\nH\u0017=fGdH\u0016 0+";
      g[78] = "ni5;B\r5n:oyS) \u0017\u000b)V[be;\u0014{A^\nk#\\A@\u001e\u000e\u000bXwS\u0017\u0016<q|B\u0012\u0015A\u0006uQ2\u000e+N5Uhl\u0006L[J;\u000f?G:P\u0001\u001f\bh{Eh\u0017\u001a[J`\u0015\t\u0002new\u001d-\u0013faG\u0011(:Jz2d\u00174|OA95\u0003[[};Q@Qib5a\u000b\u0007|mXhHV8`6hIKn\fbo\u001f[i<g.\u001cY\u0005";
      g[79] = "Hw\u0011\u001aAmX{\u0010\u0006qm_L\u0017\u000b\u001ehI|p^OjI|@[\u000eiK\u0010";
      g[80] = "-q\u0014s-\f~!V~N\r-6Nd\"?pq\u0014;N\u0005$1Ph7S2/\u0015\u0003 \n27K|5\u000f$z.";
      g[81] = "{{dm7\u000f|\u007fdbWV=l]\f\u0017hL;ua\u0013wk~]8\u000eiw\u007fR\u0010\u0005zo{q<\u0005BX;7\u0013\u0015\u000f]1@79L^1c\u0004*w!\u0012V\u000e\u0005u!\u000e4\u0002grI{4\u0016%M #D\f\u0018oH+5\u000e-uA!d$&a^,c#\u0012Kx9m$\u0011}u%^\\n\u0002q}c2n\u0003l+\u000f";
      g[82] = "&'\u0010_R\u0000mq\u0005P?Ur<\u001cVSg qB\t?\n!&\u0011]\u000f\u000f`%\u00131";
      g[83] = "\u0019,B\fz\u000fRzW\u0003\u0017ZM7N\u0005{h\u001fz\u0017S\u0017\u0006\u0011+\u0013\u000ey\u0006\u00106Eb";
      g[84] = "\u0011\u0017;nz\fZA.a\u0017YE\f7g{k\u0017Am<\u0017RJ\u0002*ehGO\u0014g\u0000x\u0005I\u0013+y.EBHW";
      g[85] = "H!\u001a&#{\u0002.[d\u001bu\u001f/K>wGIj\u0016e+\u0010\u00127\u0016h#w\u00144TY";
      g[86] = "2'q~\u000eqoxr%vk8b|z\u001aYh''%K\u000e0wn\"\u0016~e}x$v";
      g[87] = "69lY\"\u0000es6MG\u0000'/ns<^V^f}\u000e\u0017@|zQw j|[c=.t]{W#\u0002:NEj= l=6\f\u0006\u0000Vdet|>S^zWx4o~gA\b\u001d63C\t8,wx}s\f*7X\u007fL\t\u001deibQ\t'O@Ko%+:\u007f_\u0003$\u0017ZY73{X03xW5\u0015w?\u0007\nv\u00056oi\nw\u0018`\u0003>\u0002'Xgm>\u0003:\u000e\u000b";
      g[88] = "K'\"l!;\u0018mxxD;Z1\fM$\u001c\u0019\u007f\u0003i~>'-\u0010<'\f\u0012Z+}x8L!\"A\b\u0019,B\u0005[8\u0012FPu:'gFz\u0006F#\u001d\n%\u0014m;1\t%\u0013b\u0003$2Vt|\u000e?Hx%::\u001a.c/d>\u0005: $_(\u001bGy\u001b_\u0004\u0002,F\r]\u0003\u001a0v\r\u0006}9\u001as$66o\u000f|Ii}?\u0015a0?=4N\u001d";
      g[89] = "\u001bs\u001fJ\tHF$\u0001\u001cfO\u0016b\u000bV\u001dX1m\u001aA\u001d5B-\u0006\u0011\n[B,\u001bGf\fJ|[@\b\fKa\r,";
      g[90] = "\u000f1kY\u0011\u0015J?jV(A_~0^mX\u0002\u0000JBPU-0^\u001buhK?Aae{2n2\\b\u001d.<H~J\u0018\u0015\u000fekN\u001f\u001d\u000fiCCj\u0013mPeGz\u001c\u0000F\u0016e]J\tTHyh\b\u0019q`jX\u0017\u0010QfD@\u0015\u0000w{DCJ\tvLAk\n#uVbDH\b<&\u0011\u0015\u0013o`H\u0011\u0014\u000e9\f\u001c\u0016B\u001e><\u0019WA\u001cR";
      g[91] = "2n7:k'5j75\u000b~ty?DgU9\u001a=V`r\u0013\u001f\u0006@v #\u000b\f@j]3\u001f\u0007OM|\u00130\u0018P6G\u0019$\u0010Ny#a-5k6B\u001b-:qHw(0\u0012fk':\u001b\u0016tjfb33U@Q\u0014+-K0 \u0005,lwa'\u0018\u001e0t2d\u0006:&24y`i\u0010\u000b1%>80;4d=:\\";
      g[92] = "2{vI1P4x4xlZ.\u007f,\u0014^\tk#zF\t\u000ec\u007fv\u0014g\u000ebb x6W)c.\u0003wO*/K";
      g[93] = "\u001b\u0014[2\u0004\u000eQ\u001b\u001ap<\u0000L\u001a\n*P2\u001f^Vr<\\F\n\u0004 \f\u0017\u0010\u001f\u000bM";
      g[94] = "8dM,\b+s2X#e~l\u007fA%\tL::\u001c}Y\u001b<y\u001b&\u001ee}x\u0011ye!?eL.U$~fNB";
      g[95] = "l6\u0006Yey?|\\M\u0000y} \rWGm7`\u0001cR_lQ?T;!\u00135\u001cHechv]C^Sai\u0000m=Y/63iBV\u0003@-t8X\u0000R&\u000fn&/5]ZYr<3VYRz84 \bO[6t\u0012\u007f9N\bt0JkQ\u001c1#^q~1h\u0011B@g\u0014KS39-11\u0001]9,,gm\n1|l`\u0003\n0a:\fT\u0002`!=bT\u0003}wQ";
      g[96] = "-$#[\u00199~nyO|9<2\u0014q-7B#.m\u001a=p}!Q\u001d!^O\u0011T0&Lpt\\\u0001f\\U\u0011M0:hw0N5\u0017\u007f[1\n\u001d mLpLE#{Lyn\u0019\u0019[O\n\t' /c)n\u00161WE9h,\u0005J{\u000eZ\u001f\u000ek[/h\u0000\u0007~`3\u000eC\u001aZ\u007f\r1Emp#$_ElmuH\bM<-r&\bL!{\u001eq\u0000\u001ca|pq\u0001\u00017\u0010 ,V\u0005e\u007fb*@\u001b\\/~3M\u0019'nf0\u0001|";
      g[97] = "\u0002zrhA[Q0(|$[\u0013lRK~\\Q8u]ERA\u0004c_aqX\u0005ekJS\u0001/S=\u0015]S-k]OG\u00060'rNWD{tr{\\|\u0012t\\Uz\u0004\u001b#zh|Q.a=t|yxYIu\u0007{\u0007v_ey\u0005\f`PX^\u0006&}`yyX+%DmRY#$\u0002\u001d\u000f_}ul\u001d\u000eB+\u0019;\u0015^\u0002,w;\u0014CT@&b_BZ;gz\\\u000e?";
      g[98] = "ZF#?9L\u0011\u001060T\u0019\u000e]/68+\\\u0010toTERAr=:ES\\$Q";
   }

   static {
      long[] var21 = new long[]{
         -8058728245437012382L,
         3637873441582603998L,
         -4627453278657756302L,
         4167168763238466001L,
         -8749459057233239787L,
         6854043503686327043L,
         -500249145501652164L,
         -2546778019497931728L,
         -9032413978158813045L,
         5654766908569824093L,
         -2086900330108087008L,
         -4316914174733157156L,
         -2135199032731451947L,
         3583298424065752868L,
         -5443219945360596037L,
         -8436248078290333694L,
         3856909019923369426L,
         8926369840271739295L,
         3555558500740727060L,
         7142391983575234878L,
         475992728542794399L,
         -6214284485520906602L,
         44018260573227570L,
         -3301611276523228036L,
         -8486937605221261632L,
         -4963797153385538139L,
         1503046609762153863L,
         -6007016807875594499L,
         312205624452773259L,
         -1392039295326843390L,
         -8302396723578420161L,
         3372435141129555934L,
         7444121204480861821L,
         -1114548868939555658L,
         8051682685533430529L,
         8657956281421362102L,
         5804984766536501148L,
         7329435807583143266L,
         6173567687675785539L,
         -2441780773618679385L,
         8737803233803100194L,
         -1005097020607380289L,
         -6407880577918822495L,
         4918590670071679302L,
         -674393128552733351L,
         -5121225209758284394L,
         -1355217454809691582L,
         3807757956281286626L,
         3071810311427064660L,
         -7800430128650079062L,
         -6926688563829441797L,
         -5376011017136634375L,
         -3571869475279205665L,
         2297518303388206589L,
         -8558806491366277907L,
         4664931219385422865L,
         5901372927962499965L,
         -3950716610491274206L,
         -2791657650867921766L,
         7720790244348081781L,
         -8522865307479142246L,
         -5133962404317154397L,
         3923988724864843870L,
         7296871833678768879L,
         -5850292601415008613L,
         -5568873507279957156L,
         -1607275535595909736L,
         -4163185075228298813L,
         5399332283890602161L,
         -876414455201652295L,
         -6817685016060344992L,
         5421128473671574576L,
         -6295924597948271235L,
         7942679928003175531L,
         -2264086017031350410L,
         -3631775004869965069L,
         -926832351435335615L,
         6759472949809988773L,
         8839783765443469265L,
         3936775987120476548L,
         37246104465547447L,
         -4420697016479575606L,
         -229576276001125742L,
         1178521015468762701L,
         951160148251521231L,
         4887848901632227942L,
         -18479657012961386L,
         4537297664824074961L,
         -3833164939523630415L,
         -336053033063362228L,
         3110634296897428640L
      };
      c = var21;
      Integer[] var22 = new Integer[91];
      d = var22;
      long[] var23 = new long[]{
         6069179768886078252L,
         7332077152086533140L,
         3022445048236563294L,
         -1526673636239168340L,
         1534201070531961223L,
         -2428747803279712880L,
         7776996213896146483L
      };
      e = var23;
      Long[] var24 = new Long[7];
      f = var24;
      Object[] var25 = new Object[]{
         "u\u001d)4W\u000eu\u001d>h[\u0001oV>v[\u0014h'l,\fV",
         int.class,
         "Z*\u001c\u000f\u001d\u000bZ*\u000bS\u0011\u0004@a\u000bM\u0011\u0011G\u0010Y\u0016I[",
         boolean.class,
         "T\\xXMuT\\o\u0004AzN\u0017o\u001aAoIf;B\u0016",
         "_\r]GW9A\u0005G\b\u001f9[\u000f_O\u0016\"\u001b<YC\u001d%V\r_C",
         "@+NpzDK$_?\u001bJ@/[e",
         ".\u0000l*Y\u0014 \t+\"^\u000fm\bfcY1p\u000e'\u000ez+\u0005(\u00110a\"p\u000b\n)T\u001e\u0016\u000b$,B9s\t;\t\u0001\u0003(4\u0001=vIp\u0006\u0006(BL\u00143#=R\u001e'\u001d\u0017#`I%U\b\u0004~=9S\u0000.E-&7\u0004\rJI\u0006(\u0013\u0012\u0001K\u000e\u0000\u00114\u0003:\u0012\u00130/dL+U02h",
         "RIg6T\u001fRIpjX\u0010H\u0002ptX\u0005Os\"/\u0000D",
         "ta \u001evFta7BzIn*7\\z\\i[e\u0007*\u001c",
         void.class,
         "\u0013Yi<zH\u0013Y~`vG\t\u0012~~vR\u000ec/'!\u0010",
         "\u001c\u001b\\\r2B\u0017\u0014MBOZ\u0004\u0013D\u000b",
         "Uk(\u0002!*Uk?^-%O ?@-0HQi\u001eys",
         "w\u0000&nJzy\tafMa4\b,'fVm moh#U\bM0ORu\u0001Yem-,\"lhZDhR\u007fw\u0016{x\u0016`UjPT\u0003nDaZXR}iaZB!oiBFi\u0004\\DbB_\u0012a;n\\K\u0007cBi\"(\u0002`U\u0015Ln5BoDs.0?NopN\\MNb",
         long.class,
         "a\tDxKpo\u0000\u0003pLk\"\u0001N1KU?\u0007\u000f\\hOJ!9bsF?\u0002\"{FzY\u0002\f~P]<\u0000\u0013[\u0013gg=)od-?\u000f.zP([:\u000bo@zh\u0014?qr-j\\ VlYvZ(|WIi>,_X-I!;@\u0013/A\t9f\u0011^]\u001a\u0018}v(d\\\u0018`z;aHNAjFo6_{vqe\u0004\u0001tJvy*3DO[~8\f!Gj>()DV[b\u001c\u000beU^O\u000b'd\u0011vx\u00190%W.{\u000f0,urA/3_\u0012Lx[\u001f|u}i#9lsG]>\u0007[AtV\u001f'zsk_\n\u001cf\u0015(B.\u0003X",
         "-|89F5-|/eJ:77/{J/0F} \u001bo",
         "j\u0012\u0007\u000e\u001bBd\u001b@\u0006\u001cY)\u001a\rG\u0016@^\u0015O/\u001eFE\u0013xP\u0004]j\rS9\u0000NO\u0018k\f\u0002ke\"fV\u0014ae/p'\u001cIF'\u001b\u0007*wu\u001e\u001b\"\u0006ZV\u0019Y[>U5\u0001c\u00176C>\u0016@\u0019\u0003}a\u0007n\b\u0016T5\u000fX\u0000<\u0014>NO\u0000\u0006\u0018T:\u0011WJ`h._\r\n",
         ":%B\u0011\u000474,\u0005\u0019\u0003,y-HX,\bdq.:\u0005:\u0005x\"9];9\u0017\u0015\u0014\u0003k\"y\u00180:;\u001b,\u000e.\t4b('J\u0017\u00169,\b\u0004Y\f\u0014/\u000e\u000eXn\u001c/\u0014\u0018\u00033\u001f\r\".\u0003-ou\u001d\u001b'm4\u000b[,Xh&\u0013[6.(o\u0001\u0003=?+\u000f4\u0001?\bl`,T*5",
         "}\u000b\u0018\fJ=}\u000b\u000fPF2g@\u000fNF'`1Z\u0011\u001f",
         "\u00129\tf\u0016\r\u00129\u001e:\u001a\u0002\br\u001e$\u001a\u0017\u000f\u0003O{H\\",
         "\u0002qp]5'\u0002qg\u00019(\u0018:g\u001f9=\u001fK6E`~",
         float.class,
         "\"2\\\u000b=q\"2KW1~8yKI1k?\b\u001e\u001df*",
         "\u001fU\u0013,>\u001b\u0014Z\u0002cY\u0019\u0001Q\u0002(b",
         "\u0007%A\u001de\"\u0007%VAi-\u001dnV_i8\u001a\u001f\u0004\u0004<|",
         "AX\u001c\u0005a@AX\u000bYmO[\u0013\u000bGmZ\\bZ\u00198\u0011",
         "UJ\nz\"FKB\u00105EGZY\u001docA",
         " 4\u0005\u0002Se+;\u0014M;e%4\u0007",
         "LY\u000b\u0010B\u0002BPL\u0018E\u0019\u000fQ\u0001YC\u0017\u0017V_8\u001a\u000b\u0014Xu2z?WVj\u0004s\u0007\u0013j\u00156`#dsb\u0016l\u001cJFhJ\u0019\u0000kYK\b\u001b]lzfM\u001e>\u0018f\\Na\u0017\u0018\u000fR\u0014r9vtdLY\u0019q_`-\u007f+v~p?\u001e+WP\u0016(_\u0018[n\u0010$h]iLFMM",
         "'g?8\u0000\u001b'g(d\f\u0014=,(z\f\u0001:]z XE",
         "\u0012Z\u0010*`P\fR\ne\u0002L\u000bO",
         "' xCY\u000e' o\u001fU\u0001=ko\u0001U\u0014:\u001a=Z\u0006T",
         "<=(u?9<=?)36&v?73#!\u0007dndf",
         "2\u0016a\u0010\u0017\t9\u0019p_k\u00106\u0019v\u0013U\u0000",
         "\u0001Uc+?+tuh$.d\u0015{c/*>a",
         ".)Sz(4.)D&$;4bD8$.3\u0013\u0013gr",
         "\rl\u0014F\u001c?\rl\u0003\u001a\u00100\u0017'\u0003\u0004\u0010%\u0010VV[G",
         ";O@\u0019\t[;OWE\u0005T!\u0004W[\u0005A&u\u0005\u0007U\u000bg",
         "9Hhex\u000e9H\u007f9t\u0001#\u0003\u007f't\u0014$r-x%S",
         "\u001f72f!2\u001f7%:-=\u0005|%$-(\u0002\r\u007f{\u007fj",
         "\"F<\r\u0018;,O{\u0005\u001f aN6D)\u0017\"lY9!\u0011$gf2A\u001f8\u0017$%\u0001%&Z_P!b!qu(<\u0010{V\u007fYI. aJ\u0015\u0016\u0015\r[[QC9\u0016u@\b !zEz*2\u0015.i\u007fV>e8mqQ\u0001\u0010\u0003p|WE`}\u001b!'\u0010l\u001fu&'\t\u0001\rey)?",
         "dyh&ML(m?-#U9oa3Ogh(=k\u001a0di?1H]m*s5#\u00011m8dY\b?({T",
         "/z0@-\u00155i#\u0004\u0013\u0001 v </\u001fr>'Cv\fvb\\",
         "WUixC6\u0004\u001f3l&6FCxcA/&7G`d\u000b\u00102DL\u001cn35}{x\"3\u0003}Sy<\u0000\u0003^PXo\u0006%c[l\u0003\u0011\u000f9C^8\u0005!mvZ-(\u000fgk\u001b),\u0013?)[i\u001678M^\u001e\u0012\u00148]b(\u0000\u0013g\u007fH\u0019.\u0006_(c\u0002WPoiK=\u001b\"P\u0012Lh\u0001^b.Kl\u0001Q\u0002-F(\u0016\nyl^+Zo",
         " oh\u0013I\u001f<p;\u0011.\f%s\u001f\u001dR\u0016\u001fh\u001b\u0018I\u0004?\u000flMNP/alLS\u0006C`l\u001dM\u0011:6,\u0016\u0016m",
         "\u001ek-\"Ry\u0018q}'#h\u0004q\u0010aCi\u0005rk [jI\u0017",
         ".'84\u0007I)-2agG:)97\u000bumdang\u001bf5d<\t\u001bg(2P^\u00137h5>^\u0012*>YiVBj97iW_<Ug4\u0000[n:%2\u0016EW0d2\nG5e$1\r\"h5\",\u0002Y)-!`g",
         "A:O5(oI7_hX\f4?c\u000395\u001f$\u000f\beg\u000e\u0007m\u0016g\u0007) V)=fM\u0007U )f)\u0007\b2\u0011\u0005\u0001\u0019bo'\u00079\n[9%:2yXn\u00163> }(\u0014$)(o\u000e\u0000%/\u0017\u0003\u0018\u001c;0xP(*0L\u0004U\u000f\b\u0018\u001e~c\t\u00185:\u0000Bk\u0018.\u0010\u000brR2f\u0016|L(:5\n$2ki>M+\\kh#\u001bG",
         "az,\u0010\u0003B*,9\u001fn\u00175a \u0019\u0002%e-~ORr#g|\u0012WL3\"'\u001bnN \"x\u0005\u0011\u00173&$~",
         "boA\u0018\u007fL|9\u001d\u0016\u000fP*y~g^^ThD{iTf6KGnHH\u0004{BCOZ;\u001eJr\u000fJ\u001e{[CS~<ZXF~i\u0010[\u001cnI{\u0007\u001aZ6Jm\u0007\u0013xjpM\u0004`\u001fTI9(CxeXA\u000eS~_l\\0dLlg}\u0010E~snh+Y\u00180sL4g'j\bd8GE?Hg?\"BfG95R\u0017lQ?U",
         "\b\rz{<L[G oYL\u0019\u001bMQ\bBg\nwM?HUTxq8T{fHt\u0015SiY-|$\u0013y|Hm\u0015OM^in\u0010bZrh*8UHe)l`V^e N<l~fS)\u0002U\nJpN3Drl`H\tpoRWz:{NrvH%r[Ij.fo\u007fVT\u0011!\u0016VNc(#\u0014UX\u0011-!\u0016\rLnt2\u0012Q7+/?DY\u0007.n<F5",
         "[\u000bP\u001a2ZZ\u001b\n\u0004PMN\u0007T\u0013<\u007f\u0019F\bHh(\u0013\u0011]\u0006>T_\u0005\n\rP",
         "ip\u0010X#_<z\u0006^CNpt\u0018\u000e?Hv\u0019\u0000\u001b/S2k\u001a\b<\u0017\f",
         "~$j%6/-n01S/o2]\u000f\u0002!\u0011#g\u00135+#}h/27\rOX*\u001f0\u001fp=\".p\u000fUX3\u001f,;wy0\u001a\u0001,[xt26>L92j5(L0\u00106\u000f\bOCw\b6|c`\u00109'\u0004Ep\u0016\u0003\u0013\u0019{G$0\u00188[f\u0016/\u0011-`zpl\f\t\u007fDOowx.~+!:?\"\u0001um,.r1p,/,\u001e8~3w/p8\u007f.!C",
         "sE[dbz \u000f\u0001p\u0007zbSlNVt\u001cBVRa~.\u001cYnfb\u0000.ikKe\u0012\u0011\fcz%\u00024irKy6\u0016HqNT!:I5fc3-\bs>`%-\u0001QbZ\u0005.r6\\cq\u0002QQmr\t$AWWF\u0014\u001avedM5:WW{D \u0001K18Y\u0004\u001eu\u000e>..B\\`>/3\u00140d<t\u007f\u001f\fc8tp\u007f\u000fn|c+\u0004Nv\u007f/N",
         "-OK'\"-~\u0005\u00113G-<YZ< 4\\-e?\u0005\u0010j(f\u0013}uI/_$\u00199I\u0019_\f\u0018'z\u0019|\u000f9t|?A\u0004\r\u0018k\u0015\u001b\u001c?#\u007f;O);6R\u0015E4z2V\t\u001dv:rl-\u001a\u0012?\u0005h\u000e\u001a\u0002\u00033z\tE )\u0002T\u001c}w\u0002\u0019-JM6*&a8rM{u+E_)58lI wy.}\u0019\u0010r8-\u007fuJv,ypIMr,v\u0010",
         "H\u0005>H1;\u001bOd\\T;Y\u0013\tb\u00055'\u00023~2?\u0015\\<B5#;n\fG\u0018$)QiO)d9t\f^\u00188\rV-]\u001d\u0015\u001az,\u00195\"\bmm_m!\u001emd}1\u001b>n\u0017\u001a\u000f\"JB4}>32d${\u0004\u0007/Z\u0013I7\f\u000ez2{(\u0005\u001bA.\u001dk\u0018?^\u0010\"mo\u0015\u00029Lmn\bTU\u001be>HS;\u001bd#\u001e?kF3'LP)@%9u\u00005Y(;\u000eA-Zd^",
         "\u0004rIN* J?\u000eBU8U4\u000e~i<\u0007w\t\u00010/\u0003+rDk\"U#BA*!WO",
         "\\(g\u0006rb[,g\t\u0012;\u001a?H{i\u0019N_cHn\"rM<xS\fMQKy*,NCE\bi\u0013nK7Pr\u0007X|i\t_\u0001FuQ[O\u001afrMNH5RLutl5Jc}H)bS|0]#eH_sJl\u001fu(uln4Ps2lO0f\\`\\kc}(K7(`P~`\u0007-!S|\f",
         "\r\u000fIx'e\u0004\u0001\u0015\u007f\u0019~\u0005\u0002\u0013yuLROI. \u001b\u000fG\u001e}adR\u0018\u001d&\u0019",
         "r4DfZ\u007ft7\u0006W\u0007un0\u001e;5%.kIW[)rm\u00159[(o;yn\u0005t|=I%SasP",
         "\u0011^<]cSB\u0014fI\u0006S\u0000H\u000bwW]~Y1k`WL\u0007>WgKb5\u000eRJLp\nkZ{\f`/\u000eKJPT\r/HO}C!.\fgJQ6oJ?IG6fhcsg5\u0015\u000f]J\u0013\u00196hl[k?&nVov\u0001\u0011\\edW!0nzmB\u001a,\b9pf\u0005\u00127;L\u0016\u0000,IzM\u001c_W\u000b;\r\u001c\u001b3EvJ\u0010dm\t`[@ThHcY,]fW;ZB]gJm6",
         "X~c\u000b\r|BmpO3nSyI\u001aCr:81\u0011^b\n=p\u0012\\\u000e",
         "#wR\bGwv}D\u000e'h+b \u000e\u0016g{rN\u000e\u0017z-\u001e\u001cO\u0018?=aE\\\u001ccF",
         "\u0001W\u000e\\TO\u0007TLm\tE\u001dST\u0001;\u0016^\u000e\bWl\u0011PS\u000e\u0001\u0002\u0011QNXm",
         "\u0007,$[N\u001bM#e\u0019v\u0015P\"uC\u001a'\u0003n%\u001bFp\u0007`sI\u001a@\u0002!pKv",
         "orx%?^hvx*_\u0007)eATeZj\u0016qx/\u001fo\u0002Tjc#<uJW\u000eX^4|Y;^o,+/'&5\u0011yq=$[+Zd9\u000b\\\n_fa\rf JW\u0005,Xyph\u0019 LrWn9.b&Q[\u000f,t\nsX$\u0000C0c^\"%b*S_3#4tH\u0014e\\c$\u007f$`\u001d`&\u0013",
         "g\r\u000f\u0006Hw4GU\u0012-wv\u001b\u001e\u001dJn\u0016o!\u001eoJ j\"2\u0017/\u0003m\u001b\u0005sc\u0003[\u001b-r}0[8.S.6}\u0005%gB!W_=Uy5y\u000b\bQl\u0018W\u0001\u0015\u0010h\u001cKYWP(&o^3U_\"L^#ii0K\u0001\u0001CX\u001e^9VhCg\b\t\u0017@|+z6l\u0014#:\n\b\u0002\u0014\"'\\dU\u001crg[\nU\u001do17[\fVn?L\u001a\u0014U\"Z",
         ";~US\u001c\u0015p(@\\q@oeYZ\u001dr9 \u0004\u0002J%b\"ZT\bUyaSFq\u001f<\u007fTQA\u001a}|V=",
         "l&\u001e= ,&)_\u007f\u0018\";(O%t\u0010hl\u0010s\u0018~18A/(5g-NB",
         "(R\u001e\u0014#.c\u0004\u000b\u001bN{|I\u0012\u001d\"I.\u0004JKN#k\u000f\u0016\u00010bj\u0005Iz",
         "mQ%p(^>G#?SFj\\ye?t<\u001c#?n#>Gul>\u0013u\u0011`cS",
         "\u0010qNgrzC;\u0014s\u0017z\u0001gK0Wa\\\u0017\u0018rUqMrTlKVT\"\\K'bh\u0007NuN\\c'i0H!o6Np,S}t\u001bt)DV\u0016GKQ}q\bolVG\u0016+@C-^w\u0010\\1/T\u0015\u000b~bH~a\u0017AsZ!m!zvu|U5GOIt\u001c)D\r..MvIc./P %4&\u007f\u0010'K4'bFK\u001amlcH0[uo/-",
         "\rB^q&9\u001c\u001aP7B;\u0001X@(.\tS\u001b\u0019vB?\u001eY\u0010,>4\u001eUCO",
         "\u000ft\u0015\u0001V4\f6L\u0011'`\u0012-P-\u001c2Jt(\u0000Zb\u0013v\u0014\u001cVa\rH",
         "\u001f:7EgATl\"J\n\u0014K!;Lf&\u0019lg\u0014\nH\u0017=fGdH\u0016 0+",
         "ni5;B\r5n:oyS) \u0017\u000b)V[be;\u0014{A^\nk#\\A@\u001e\u000e\u000bXwS\u0017\u0016<q|B\u0012\u0015A\u0006uQ2\u000e+N5Uhl\u0006L[J;\u000f?G:P\u0001\u001f\bh{Eh\u0017\u001a[J`\u0015\t\u0002new\u001d-\u0013faG\u0011(:Jz2d\u00174|OA95\u0003[[};Q@Qib5a\u000b\u0007|mXhHV8`6hIKn\fbo\u001f[i<g.\u001cY\u0005",
         "Hw\u0011\u001aAmX{\u0010\u0006qm_L\u0017\u000b\u001ehI|p^OjI|@[\u000eiK\u0010",
         "-q\u0014s-\f~!V~N\r-6Nd\"?pq\u0014;N\u0005$1Ph7S2/\u0015\u0003 \n27K|5\u000f$z.",
         "{{dm7\u000f|\u007fdbWV=l]\f\u0017hL;ua\u0013wk~]8\u000eiw\u007fR\u0010\u0005zo{q<\u0005BX;7\u0013\u0015\u000f]1@79L^1c\u0004*w!\u0012V\u000e\u0005u!\u000e4\u0002grI{4\u0016%M #D\f\u0018oH+5\u000e-uA!d$&a^,c#\u0012Kx9m$\u0011}u%^\\n\u0002q}c2n\u0003l+\u000f",
         "&'\u0010_R\u0000mq\u0005P?Ur<\u001cVSg qB\t?\n!&\u0011]\u000f\u000f`%\u00131",
         "\u0019,B\fz\u000fRzW\u0003\u0017ZM7N\u0005{h\u001fz\u0017S\u0017\u0006\u0011+\u0013\u000ey\u0006\u00106Eb",
         "\u0011\u0017;nz\fZA.a\u0017YE\f7g{k\u0017Am<\u0017RJ\u0002*ehGO\u0014g\u0000x\u0005I\u0013+y.EBHW",
         "H!\u001a&#{\u0002.[d\u001bu\u001f/K>wGIj\u0016e+\u0010\u00127\u0016h#w\u00144TY",
         "2'q~\u000eqoxr%vk8b|z\u001aYh''%K\u000e0wn\"\u0016~e}x$v",
         "69lY\"\u0000es6MG\u0000'/ns<^V^f}\u000e\u0017@|zQw j|[c=.t]{W#\u0002:NEj= l=6\f\u0006\u0000Vdet|>S^zWx4o~gA\b\u001d63C\t8,wx}s\f*7X\u007fL\t\u001deibQ\t'O@Ko%+:\u007f_\u0003$\u0017ZY73{X03xW5\u0015w?\u0007\nv\u00056oi\nw\u0018`\u0003>\u0002'Xgm>\u0003:\u000e\u000b",
         "K'\"l!;\u0018mxxD;Z1\fM$\u001c\u0019\u007f\u0003i~>'-\u0010<'\f\u0012Z+}x8L!\"A\b\u0019,B\u0005[8\u0012FPu:'gFz\u0006F#\u001d\n%\u0014m;1\t%\u0013b\u0003$2Vt|\u000e?Hx%::\u001a.c/d>\u0005: $_(\u001bGy\u001b_\u0004\u0002,F\r]\u0003\u001a0v\r\u0006}9\u001as$66o\u000f|Ii}?\u0015a0?=4N\u001d",
         "\u001bs\u001fJ\tHF$\u0001\u001cfO\u0016b\u000bV\u001dX1m\u001aA\u001d5B-\u0006\u0011\n[B,\u001bGf\fJ|[@\b\fKa\r,",
         "\u000f1kY\u0011\u0015J?jV(A_~0^mX\u0002\u0000JBPU-0^\u001buhK?Aae{2n2\\b\u001d.<H~J\u0018\u0015\u000fekN\u001f\u001d\u000fiCCj\u0013mPeGz\u001c\u0000F\u0016e]J\tTHyh\b\u0019q`jX\u0017\u0010QfD@\u0015\u0000w{DCJ\tvLAk\n#uVbDH\b<&\u0011\u0015\u0013o`H\u0011\u0014\u000e9\f\u001c\u0016B\u001e><\u0019WA\u001cR",
         "2n7:k'5j75\u000b~ty?DgU9\u001a=V`r\u0013\u001f\u0006@v #\u000b\f@j]3\u001f\u0007OM|\u00130\u0018P6G\u0019$\u0010Ny#a-5k6B\u001b-:qHw(0\u0012fk':\u001b\u0016tjfb33U@Q\u0014+-K0 \u0005,lwa'\u0018\u001e0t2d\u0006:&24y`i\u0010\u000b1%>80;4d=:\\",
         "2{vI1P4x4xlZ.\u007f,\u0014^\tk#zF\t\u000ec\u007fv\u0014g\u000ebb x6W)c.\u0003wO*/K",
         "\u001b\u0014[2\u0004\u000eQ\u001b\u001ap<\u0000L\u001a\n*P2\u001f^Vr<\\F\n\u0004 \f\u0017\u0010\u001f\u000bM",
         "8dM,\b+s2X#e~l\u007fA%\tL::\u001c}Y\u001b<y\u001b&\u001ee}x\u0011ye!?eL.U$~fNB",
         "l6\u0006Yey?|\\M\u0000y} \rWGm7`\u0001cR_lQ?T;!\u00135\u001cHechv]C^Sai\u0000m=Y/63iBV\u0003@-t8X\u0000R&\u000fn&/5]ZYr<3VYRz84 \bO[6t\u0012\u007f9N\bt0JkQ\u001c1#^q~1h\u0011B@g\u0014KS39-11\u0001]9,,gm\n1|l`\u0003\n0a:\fT\u0002`!=bT\u0003}wQ",
         "-$#[\u00199~nyO|9<2\u0014q-7B#.m\u001a=p}!Q\u001d!^O\u0011T0&Lpt\\\u0001f\\U\u0011M0:hw0N5\u0017\u007f[1\n\u001d mLpLE#{Lyn\u0019\u0019[O\n\t' /c)n\u00161WE9h,\u0005J{\u000eZ\u001f\u000ek[/h\u0000\u0007~`3\u000eC\u001aZ\u007f\r1Emp#$_ElmuH\bM<-r&\bL!{\u001eq\u0000\u001ca|pq\u0001\u00017\u0010 ,V\u0005e\u007fb*@\u001b\\/~3M\u0019'nf0\u0001|",
         "\u0002zrhA[Q0(|$[\u0013lRK~\\Q8u]ERA\u0004c_aqX\u0005ekJS\u0001/S=\u0015]S-k]OG\u00060'rNWD{tr{\\|\u0012t\\Uz\u0004\u001b#zh|Q.a=t|yxYIu\u0007{\u0007v_ey\u0005\f`PX^\u0006&}`yyX+%DmRY#$\u0002\u001d\u000f_}ul\u001d\u000eB+\u0019;\u0015^\u0002,w;\u0014CT@&b_BZ;gz\\\u000e?",
         "ZF#?9L\u0011\u001060T\u0019\u000e]/68+\\\u0010toTERAr=:ES\\$Q"
      };
      g = var25;
      String[] var26 = new String[99];
      var26[1] = "java/lang/Integer";
      var26[3] = "java/lang/Boolean";
      var26[10] = "java/lang/Void";
      var26[15] = "java/lang/Long";
      var26[23] = "java/lang/Float";
      h = var26;
   }

   public record MioType1254(int a, boolean b, Hand c) {
      public static final MioType1253.MioType1254 m$$FiY31ppo4Qm6TLCUYW1dXH3mHj29qofvOC0vXj5KBkEpM6q1B7PLXPB6Nw6NUFewss0ssxMbpKWRy2ENW4lKjZqqDu80wCzzN = new MioType1253.MioType1254(
         MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD, false, Hand.MAIN_HAND
      );
      private static int protectionSeed = -1651815680;
      private static final long[] recordAuxiliary_a;
      private static final Integer[] recordAuxiliary_b;
      private static final long[] recordAuxiliary_c;
      private static final Long[] d;
      private static final Object[] e;
      private static final String[] f;

      public boolean m$$ZH20gWjdxubCOv4I14QKY2SugEl4bm03pL8PbmjNVjAxnaQKDz6gkaQKRFU8ktNJA3LrnDogJGXFyKhDsjNqxBuOokHCdI95S() {
         return this.a != MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
      }

      public boolean m$$LDsOpDgwttLV8GIZsJOF0zpXA7sEPP3ohQfgm6EWxnUdULXiIqRclWqKvctxyw34mg4b93vDwuvIK3qStbnh6SUfXGdcq5C3O() {
         if (this.c != Hand.OFF_HAND) {
            int var1 = 1517428458;
            if (this.a != MioType1253.m$$iJ3keIJPFMSwQY3nHndeUnfkrB0lyN1xkQCzF23cDor7WVazbedxUdP2f0JCNFz6BiuVeRFJz2EMQU10MeSs3AQvrhT7h0ruX(var1) || !this.b) {
               return false;
            }
         }

         return true;
      }

      public ItemStack m$$KN3KLxV2FoDnDIC0sgcn6chnVfM0OhazlrsBRb4hrvOL1EPFXtafmL6qnVXJ912ha73U313lmrA0HwUX8DHXx9AIM1UDvLNxV() {
         if (this.c == Hand.OFF_HAND) {
            ClientPlayerEntity var1 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            return ((LivingEntity)var1).getOffHandStack();
         } else {
            ClientPlayerEntity var2 = MioContract1416.m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
            PlayerInventory var10000 = ((PlayerEntity)var2).getInventory();
            int var4 = this.a;
            PlayerInventory var3 = var10000;
            return var3.getStack(var4);
         }
      }

      public static MioType1253.MioType1254 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Hand var0) {
         MioType1253.MioType1254 var10000;
         if (var0 == Hand.OFF_HAND) {
            var10000 = new MioType1253.MioType1254(-2, false, Hand.OFF_HAND);
         } else {
            int var1 = 1517428458;
            var10000 = new MioType1253.MioType1254(
               MioType1253.m$$iJ3keIJPFMSwQY3nHndeUnfkrB0lyN1xkQCzF23cDor7WVazbedxUdP2f0JCNFz6BiuVeRFJz2EMQU10MeSs3AQvrhT7h0ruX(var1), true, Hand.MAIN_HAND
            );
         }

         return var10000;
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }

      private static void recordAuxiliaryMethod_a() {
         e[0] = "9;G6F|9;PjJs#pPtJf$\u0001\u0002.\u001d$";
         e[1] = int.class;
         f[1] = "java/lang/Integer";
         e[2] = "PHQo?\u0006PHF33\tJ\u0003F-3\u001cMr\u0014vkV";
         e[3] = "\u007fc\n~I\u001c\u007fc\u001d\"E\u0013e(\u001d<E\u0006bYId\u0012";
         e[4] = "v@`5j\u0005xI'=m\u001e5Hj|j (N+\u0011I:]h\u001d/R3(K\u00066g\u000fNK(3q(+I7\u00162\u0012pt\r\"EX(F\n7q]Ls/\"a\u000f\u007f]\u001b<SX}\u0015\u0004\u001bM,a\u0013\f1v<~w\b\u0012yX^h\u001f\r2ZV@\u001d+0+JS<0W]s\u0015<-[";
         e[5] = "vy! \u0002sxpf(\u0005h5q+i._lYj! *TqJ~\u0007[tx^+%$-[k&\u0012Mi+x9^ryog\u001b\"YUzi\n)SY+z')SCXh'\nOh}[\n*K^kfu&UJ~d\f!+){g\u001b]EoLE!\fz/I8\u0000'yO%J\u0000*";
         e[6] = long.class;
         f[6] = "java/lang/Long";
         e[7] = "\u0016{\u0016\u0017i.\u001dt\u0007X\b \u0016\u007f\u0003\u0002";
         e[8] = "6xgjz\u0007~a{f\u0014Y *jE/_aGI_ZyWyRV/ZL`gjIZbeqM,X}@2wweGtE=/W@aq8KbetajxLQjS=z\u0004NMMIf\u0002FgvYyfBDy=YyU[2?QQW}0NMBvfW8t\u0004v{[\u0007-\u0003`~yun[q6\u000b>+Ptty}sA<\u0006";
         e[9] = "5i^5\u001bC>nE($IbuB-H{40\u001fv\u0014,dm\\$IU4u\u001fJ";
         e[10] = "+7X}c= 0C`\\7|+De0\u0005/o\u001b3\\k\u007foFo')}1\u001d\u0002";
         e[11] = "v\u001a6\u0013PBtAvR  \t\u0001\u0018yA\u0019\"\u001atr\u001dK39\u0016l\u001f+\u0014\u001e-SEJp9.ZQJ\u00149sHi)<'\u0019\u0015_+\u00044 C]\u0016\u000fG#\u0014n\u001f\u0003\u001e\u0006Rl\b\u0014\u0016\u0014tx\t\u0012)xbd\u0017\rF+RR\u001cq:.up4#@\u0018s`\u0019\u0007>9\u0011`\u0002-5\t(\u001c\u001f=\u0014%JD\u0013,II\u0011\u001f\u001e5\u000b;RG\u000f}y";
         e[12] = "L+,~,(\u001c3o\u0010$<[/5|\u0016l\u001btb\u0010xnK7 b;6Z\u007fR)/iE\")k-7\u001eO";
      }

      static {
         long[] var18 = new long[]{
            2469350446570222170L,
            -135627860762149581L,
            -6815653163270173981L,
            935379884784681636L,
            4813598140553392562L,
            3786455811377249622L,
            -109262147629223214L,
            -1231386144188319728L
         };
         recordAuxiliary_a = var18;
         Integer[] var19 = new Integer[8];
         recordAuxiliary_b = var19;
         long[] var20 = new long[]{8045070576526669554L, 1916253976347766254L, 5212964708477828115L};
         recordAuxiliary_c = var20;
         Long[] var21 = new Long[3];
         d = var21;
         Object[] var22 = new Object[]{
            "9;G6F|9;PjJs#pPtJf$\u0001\u0002.\u001d$",
            int.class,
            "PHQo?\u0006PHF33\tJ\u0003F-3\u001cMr\u0014vkV",
            "\u007fc\n~I\u001c\u007fc\u001d\"E\u0013e(\u001d<E\u0006bYId\u0012",
            "v@`5j\u0005xI'=m\u001e5Hj|j (N+\u0011I:]h\u001d/R3(K\u00066g\u000fNK(3q(+I7\u00162\u0012pt\r\"EX(F\n7q]Ls/\"a\u000f\u007f]\u001b<SX}\u0015\u0004\u001bM,a\u0013\f1v<~w\b\u0012yX^h\u001f\r2ZV@\u001d+0+JS<0W]s\u0015<-[",
            "vy! \u0002sxpf(\u0005h5q+i._lYj! *TqJ~\u0007[tx^+%$-[k&\u0012Mi+x9^ryog\u001b\"YUzi\n)SY+z')SCXh'\nOh}[\n*K^kfu&UJ~d\f!+){g\u001b]EoLE!\fz/I8\u0000'yO%J\u0000*",
            long.class,
            "\u0016{\u0016\u0017i.\u001dt\u0007X\b \u0016\u007f\u0003\u0002",
            "6xgjz\u0007~a{f\u0014Y *jE/_aGI_ZyWyRV/ZL`gjIZbeqM,X}@2wweGtE=/W@aq8KbetajxLQjS=z\u0004NMMIf\u0002FgvYyfBDy=YyU[2?QQW}0NMBvfW8t\u0004v{[\u0007-\u0003`~yun[q6\u000b>+Ptty}sA<\u0006",
            "5i^5\u001bC>nE($IbuB-H{40\u001fv\u0014,dm\\$IU4u\u001fJ",
            "+7X}c= 0C`\\7|+De0\u0005/o\u001b3\\k\u007foFo')}1\u001d\u0002",
            "v\u001a6\u0013PBtAvR  \t\u0001\u0018yA\u0019\"\u001atr\u001dK39\u0016l\u001f+\u0014\u001e-SEJp9.ZQJ\u00149sHi)<'\u0019\u0015_+\u00044 C]\u0016\u000fG#\u0014n\u001f\u0003\u001e\u0006Rl\b\u0014\u0016\u0014tx\t\u0012)xbd\u0017\rF+RR\u001cq:.up4#@\u0018s`\u0019\u0007>9\u0011`\u0002-5\t(\u001c\u001f=\u0014%JD\u0013,II\u0011\u001f\u001e5\u000b;RG\u000f}y",
            "L+,~,(\u001c3o\u0010$<[/5|\u0016l\u001btb\u0010xnK7 b;6Z\u007fR)/iE\")k-7\u001eO"
         };
         e = var22;
         String[] var23 = new String[13];
         var23[1] = "java/lang/Integer";
         var23[6] = "java/lang/Long";
         f = var23;
      }
   }
}
