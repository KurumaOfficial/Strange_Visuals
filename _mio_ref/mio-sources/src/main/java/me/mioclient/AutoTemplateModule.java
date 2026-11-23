package me.mioclient;

import java.util.AbstractList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.client.gui.screen.ingame.SmithingScreen;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.RepairableComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.crash.CrashException;

public class AutoTemplateModule extends Module {
   private static final ItemStack m$$FRIqoMQBz9aIuOUqNzx39GEmhayKHUf1wblY9q3mSru187qpuLx0vyjzCdPl6s72iCaH9ceA6zod3oDwBqWglsplrwO1CT51u = new ItemStack(
      Items.DIAMOND
   );
   private static final int m$$zyOF9eQm8FrdSQJ6xLR0TwbHkFtKsAzzph5fbNDprhXWwrfQvMueESWv89DwO65DTNoewXQkE7Jp0mTDCv0BLTLx3GMmVNnH6 = 0;
   private static final int m$$Tbny4bSYP2uUbE50Z20SfIQ4iol01Ca6OY338NmYvXR2ioB5jvE95H4X7bFbd8QD99H2TEDDl9k5ntMdwMbXYMPUB8PSuTJea = 1;
   private static final int m$$SNipH4Y4s15oqLWfK4DDtWqmR7BT8O3o0ICFvgBcE2dITANSmk60gT85mRCGMwlHoVuKBOXvzRmsDMz9el5hT6vdF2Bvga3mw = 2;
   private static final int m$$4NAXykuXJygxve9PLSxh09mvUAPeLEdMrlxKvacqZiW5Qgun9RCk1SRZqmhsYsQGrXV3BSXo5MCYwIf9W1woFtyyESXsY73zF = 3;
   private static final Comparator m$$5Fq6kK2odfzIiOYwpm8GDw0YwcMI42Htf92K4fDTRNKQJ70xfx0ELnXCidf1twM426K5zoi7FQT1mLF5pgtAypWcjne6aCDCO;
   private MioType0042 m$$AeHKY4688AzU6mGP8UyA1Q2kg3bmQanRO6aTsPbxO5DS7rw9lHXUUXQ7prEYqTRafkO9k4nQSniIaiRhGeVPuvlQfJjcQYhL9;
   private MioType0042 m$$lGHGtMiEGiLG6JlnesHEjy6VG42QxoafdVaRqEPmtAqbchOLBw8Ac3EGP6xU5LJPuYE7WkPGmtm5frHLUUDMhGYMbtkjvhtt6;
   private MioType0042 m$$fWCZLfV565bEUzJfmvYQGWKfC9bkKDRzXP6jIQlsdqYxcVvdOI933gWpRa9uyeOoSP7ZbLIXHQ6HwVIasFBfG5dz0P8AI1PB4;
   private MioType0042 m$$ER5oEvLt77wFEej04tanPj7YTsdlxczro7P33ncME4Dzo6N4K0IU9lDI2m4z9csPoboKLtRM2Jnm158OvULBXYeCkF4HpcFna;
   private MioType0042 m$$D45S5sDuKOy2V2hpblxc02RUw09Zk60l0TL8lTcQI11lq5IoOuH6DDb4GtZFEMzfxqnF8lufLae7352RgWDUdKT8HPmglPIwL;
   private final MioType0557 m$$WLMASW8SPTVgLljRg0kN4S2Qi62BSbB7OvnVEs9WmF4rOjYfzjPZqqx6JjUT2H77gfU3lOcwZ6jwtLTkE8YmRZNRh60GuA8KS;
   private static int protectionSeed = -1011431224;
   private static final String[] e;
   private static final String[] f;
   private static final long[] g;
   private static final Integer[] h;
   private static final long[] i;
   private static final Long[] j;
   private static final Object[] m;
   private static final String[] n;

   public AutoTemplateModule() {
      super(recoveredText$0(), recoveredText$1(), MioEnum1311.PLAYER);
      AutoTemplateModule var1 = this;
      NativeRuntime.nsmUuWNu4PBTQKaoEfTYufqTDTTiTzQaORPKP1Gm9dkEbqVjh7o3IWW0O7BUkl0cNfXSd4P5sBvvz14FcLElGruWzdbISFErrslz(var1);
      this.m$$WLMASW8SPTVgLljRg0kN4S2Qi62BSbB7OvnVEs9WmF4rOjYfzjPZqqx6JjUT2H77gfU3lOcwZ6jwtLTkE8YmRZNRh60GuA8KS = new MioType0557();
   }

   @MioContract0703
   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType1257 var1) {
      ScreenHandler var2 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.currentScreenHandler;
      if (m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.currentScreen instanceof SmithingScreen) {
         MioType0557 var10000 = this.m$$WLMASW8SPTVgLljRg0kN4S2Qi62BSbB7OvnVEs9WmF4rOjYfzjPZqqx6JjUT2H77gfU3lOcwZ6jwtLTkE8YmRZNRh60GuA8KS;
         MioType0042 var9 = this.m$$ER5oEvLt77wFEej04tanPj7YTsdlxczro7P33ncME4Dzo6N4K0IU9lDI2m4z9csPoboKLtRM2Jnm158OvULBXYeCkF4HpcFna;
         Integer var10 = (Integer)var9.getValue();
         long var10001 = var10.intValue();
         int var14 = -1642444778;
         long var12 = var10001;
         MioType0557 var11 = var10000;
         if (var11.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var12, var14)) {
            byte var16 = 3;
            ScreenHandler var15 = var2;
            Slot var17 = var15.getSlot(var16);
            ItemStack var18 = var17.getStack();
            if (!var18.isEmpty()) {
               byte var21 = 3;
               ScreenHandler var20 = var2;
               AutoTemplateModule var19 = this;
               var19.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var20, var21);
            } else {
               ScreenHandler var23 = var2;
               AutoTemplateModule var22 = this;
               Item var3 = var22.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var23);
               if (var3 != null) {
                  Predicate<ItemStack> lambdaLocal4 = var1x -> {
                     Item var3x = var3;
                     ItemStack var2x = var1x;
                     return var2x.isOf(var3x);
                  };
                  int var26 = -541882031;
                  Item var25 = var3;
                  AutoTemplateModule var24 = this;
                  Predicate var5 = var24.m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(var25, var26);
                  int var29 = 1554915620;
                  Item var28 = var3;
                  AutoTemplateModule var27 = this;
                  Predicate var6 = var27.m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(var28, var29);
                  Comparator var33 = m$$5Fq6kK2odfzIiOYwpm8GDw0YwcMI42Htf92K4fDTRNKQJ70xfx0ELnXCidf1twM426K5zoi7FQT1mLF5pgtAypWcjne6aCDCO;
                  Predicate var32 = var6;
                  ScreenHandler var31 = var2;
                  AutoTemplateModule var30 = this;
                  int var7 = var30.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var31, var32, var33);
                  Predicate<ItemStack> lambdaLocal35 = var2x -> {
                     if (var7 != MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD) {
                        Comparator var10000x = m$$5Fq6kK2odfzIiOYwpm8GDw0YwcMI42Htf92K4fDTRNKQJ70xfx0ELnXCidf1twM426K5zoi7FQT1mLF5pgtAypWcjne6aCDCO;
                        int var4x = var7;
                        ScreenHandler var3x = var2;
                        Slot var5x = var3x.getSlot(var4x);
                        ItemStack var10001x = var5x.getStack();
                        ItemStack var8x = var2x;
                        ItemStack var7x = var10001x;
                        Comparator var6x = var10000x;
                        if (var6x.compare(var7x, var8x) < 0) {
                           return false;
                        }
                     }

                     return true;
                  };
                  Predicate var34 = var6;
                  Predicate var8 = var34.and(lambdaLocal35);
                  Predicate<ItemStack> lambdaLocal39 = lambdaLocal4;
                  byte var38 = 0;
                  ScreenHandler var37 = var2;
                  AutoTemplateModule var36 = this;
                  if (!var36.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var37, var38, lambdaLocal39)) {
                     Predicate var43 = var5;
                     byte var42 = 1;
                     ScreenHandler var41 = var2;
                     AutoTemplateModule var40 = this;
                     if (!var40.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var41, var42, var43)) {
                        Predicate var47 = var8;
                        byte var46 = 2;
                        ScreenHandler var45 = var2;
                        AutoTemplateModule var44 = this;
                        if (!var44.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var45, var46, var47)) {
                           Predicate<ItemStack> lambdaLocal50 = lambdaLocal4;
                           ScreenHandler var49 = var2;
                           AutoTemplateModule var48 = this;
                           int var54 = var48.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
                              var49, lambdaLocal50
                           );
                           byte var53 = 0;
                           ScreenHandler var52 = var2;
                           AutoTemplateModule var51 = this;
                           if (var51.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var52, var53, var54)) {
                              return;
                           }

                           Predicate var57 = var5;
                           ScreenHandler var56 = var2;
                           AutoTemplateModule var55 = this;
                           int var61 = var55.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var56, var57);
                           byte var60 = 1;
                           ScreenHandler var59 = var2;
                           AutoTemplateModule var58 = this;
                           if (var58.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var59, var60, var61)) {
                              return;
                           }

                           int var65 = var7;
                           byte var64 = 2;
                           ScreenHandler var63 = var2;
                           AutoTemplateModule var62 = this;
                           var62.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var63, var64, var65);
                           return;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      ScreenHandler var1, int var2, Predicate var3
   ) {
      int var6 = var2;
      ScreenHandler var5 = var1;
      Slot var7 = var5.getSlot(var6);
      ItemStack var4 = var7.getStack();
      ItemStack var8 = var4;
      if (!var8.isEmpty()) {
         ItemStack var10 = var4;
         Predicate var9 = var3;
         if (!var9.test(var10)) {
            int var13 = var2;
            ScreenHandler var12 = var1;
            AutoTemplateModule var11 = this;
            var11.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12, var13);
            return true;
         }
      }

      return false;
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ScreenHandler var1, int var2, int var3) {
      if (var3 != MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD) {
         int var5 = var2;
         ScreenHandler var4 = var1;
         Slot var6 = var4.getSlot(var5);
         ItemStack var7 = var6.getStack();
         if (var7.isEmpty()) {
            int var10 = -1023718069;
            int var9 = var2;
            int var8 = var3;
            MioType1253.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var8, var9, var10);
            int var12 = -1036018400;
            MioType0557 var11 = this.m$$WLMASW8SPTVgLljRg0kN4S2Qi62BSbB7OvnVEs9WmF4rOjYfzjPZqqx6JjUT2H77gfU3lOcwZ6jwtLTkE8YmRZNRh60GuA8KS;
            var11.reset(var12);
            return true;
         }
      }

      return false;
   }

   private Item m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ScreenHandler var1) {
      MioType0042 var5 = this.m$$D45S5sDuKOy2V2hpblxc02RUw09Zk60l0TL8lTcQI11lq5IoOuH6DDb4GtZFEMzfxqnF8lufLae7352RgWDUdKT8HPmglPIwL;
      Boolean var6 = (Boolean)var5.getValue();
      int var2 = var6 ? 1 : 0;
      MioType0042 var7 = this.m$$AeHKY4688AzU6mGP8UyA1Q2kg3bmQanRO6aTsPbxO5DS7rw9lHXUUXQ7prEYqTRafkO9k4nQSniIaiRhGeVPuvlQfJjcQYhL9;
      Set var8 = (Set)var7.getValue();
      Iterator var3 = var8.iterator();

      while (true) {
         Iterator var9 = var3;
         if (!var9.hasNext()) {
            return null;
         }

         Iterator var10 = var3;
         Item var4 = (Item)var10.next();
         Item var13 = var4;
         ScreenHandler var12 = var1;
         AutoTemplateModule var11 = this;
         if (var11.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12, var13) > var2) {
            int var16 = -541882031;
            Item var15 = var4;
            AutoTemplateModule var14 = this;
            Predicate var20 = var14.m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(var15, var16);
            byte var19 = 1;
            ScreenHandler var18 = var1;
            AutoTemplateModule var17 = this;
            if (var17.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var18, var19, var20)) {
               int var23 = 1554915620;
               Item var22 = var4;
               AutoTemplateModule var21 = this;
               Predicate var27 = var21.m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(var22, var23);
               byte var26 = 2;
               ScreenHandler var25 = var1;
               AutoTemplateModule var24 = this;
               if (var24.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var25, var26, var27)) {
                  return var4;
               }
            }
         }
      }
   }

   private java.util.function.Predicate<net.minecraft.item.ItemStack> m$$DkoFkB6f560pYkrjzuWA1rnczGfxb5tKOccl1Uu1u7ercrjXvhf87cJz5RTCVun0Q11h4H2xvckzA5UpurwA5aKH2W79Jk4JD(Item var1, int var2) {
      return var1 == Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE
         ? this::m$$AMN71RvqEGcWfZeS3juoiW5zF7SjsgFrx6yxM8mwYvtvXRjmBk88C2FtcVXSbctJuUpmtqVuZtRsfyUe6Ih9I6gaMeaaBEMx1
         : var0 -> {
            TagKey var2x = ItemTags.TRIMMABLE_ARMOR;
            ItemStack var1x = var0;
            if (var1x.isIn(var2x)) {
               ComponentType var4 = DataComponentTypes.TRIM;
               ItemStack var3 = var0;
               if (!((ComponentHolder)var3).contains(var4)) {
                  return true;
               }
            }

            return false;
         };
   }

   private java.util.function.Predicate<net.minecraft.item.ItemStack> m$$8ZNwmoXA32xF4QPNzBMOmShrk4J4N5JouCYBBx4z8LCvWFTSEhbGch1vC6hX0w5Dv57JsrIeYSgQJv8LeRY5lA5O1qJs7mSzf(Item var1, int var2) {
      return var1 == Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE ? var0 -> {
         Item var2x = Items.NETHERITE_INGOT;
         ItemStack var1x = var0;
         return var1x.isOf(var2x);
      } : var1x -> {
         MioType0042 var2x = this.m$$lGHGtMiEGiLG6JlnesHEjy6VG42QxoafdVaRqEPmtAqbchOLBw8Ac3EGP6xU5LJPuYE7WkPGmtm5frHLUUDMhGYMbtkjvhtt6;
         Set var10000 = (Set)var2x.getValue();
         ItemStack var3 = var1x;
         Item var5 = var3.getItem();
         Set var4 = var10000;
         return var4.contains(var5);
      };
   }

   private boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      ScreenHandler var1, int var2, Predicate var3
   ) {
      int var5 = var2;
      ScreenHandler var4 = var1;
      Slot var6 = var4.getSlot(var5);
      ItemStack var8 = var6.getStack();
      Predicate var7 = var3;
      if (!var7.test(var8)) {
         Predicate var11 = var3;
         ScreenHandler var10 = var1;
         AutoTemplateModule var9 = this;
         if (var9.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10, var11)
            == MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD) {
            return false;
         }
      }

      return true;
   }

   private int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ScreenHandler var1, Predicate var2) {
      for (int var3 = 4; var3 < 40; var3++) {
         int var6 = var3;
         ScreenHandler var5 = var1;
         Slot var7 = var5.getSlot(var6);
         ItemStack var4 = var7.getStack();
         ItemStack var8 = var4;
         if (!var8.isEmpty()) {
            ItemStack var10 = var4;
            Predicate var9 = var2;
            if (var9.test(var10)) {
               return var3;
            }
         }
      }

      return MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;
   }

   private int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      ScreenHandler var1, Predicate var2, Comparator var3
   ) {
      short var10000 = 28005;
      int var4 = MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD;

      for (int var5 = 4; var5 < 40; var5++) {
         int var8 = var5;
         ScreenHandler var7 = var1;
         Slot var9 = var7.getSlot(var8);
         ItemStack var6 = var9.getStack();
         ItemStack var10 = var6;
         if (!var10.isEmpty()) {
            ItemStack var12 = var6;
            Predicate var11 = var2;
            if (var11.test(var12)) {
               if (var4 != MioType1070.m$$UB3uOLTCHUxRQxNCbmDQs8OjQVPs8z59QUH1UpxDhbvpQg3eudgXJfoZJSYWJalCsabePWvUnZNVKlTtx6kUdqXvb5gJwwgpD) {
                  int var14 = var4;
                  ScreenHandler var13 = var1;
                  Slot var15 = var13.getSlot(var14);
                  ItemStack var18 = var15.getStack();
                  ItemStack var17 = var6;
                  Comparator var16 = var3;
                  if (var16.compare(var17, var18) >= 0) {
                     continue;
                  }
               }

               var4 = var5;
            }
         }
      }

      return var4;
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ScreenHandler var1, int var2) {
      SlotActionType var6 = SlotActionType.QUICK_MOVE;
      byte var5 = 0;
      int var4 = var2;
      int var3 = var1.syncId;
      MioType1253.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4, var5, var6);
      int var8 = -1036018400;
      MioType0557 var7 = this.m$$WLMASW8SPTVgLljRg0kN4S2Qi62BSbB7OvnVEs9WmF4rOjYfzjPZqqx6JjUT2H77gfU3lOcwZ6jwtLTkE8YmRZNRh60GuA8KS;
      var7.reset(var8);
   }

   private int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(ScreenHandler var1, Item var2) {
      int var3 = 0;
      DefaultedList var6 = var1.slots;
      Iterator var4 = ((AbstractList)var6).iterator();

      while (true) {
         Iterator var7 = var4;
         if (!var7.hasNext()) {
            return var3;
         }

         Iterator var8 = var4;
         Slot var5 = (Slot)var8.next();
         Slot var9 = var5;
         ItemStack var10000 = var9.getStack();
         Item var11 = var2;
         ItemStack var10 = var10000;
         if (var10.isOf(var11)) {
            Slot var12 = var5;
            ItemStack var13 = var12.getStack();
            var3 += var13.getCount();
         }
      }
   }

   private boolean m$$AMN71RvqEGcWfZeS3juoiW5zF7SjsgFrx6yxM8mwYvtvXRjmBk88C2FtcVXSbctJuUpmtqVuZtRsfyUe6Ih9I6gaMeaaBEMx1(ItemStack var1) {
      int var6 = 29550563;
      ItemStack var5 = var1;
      AutoTemplateModule var4 = this;
      if (!var4.m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(var5, var6)) {
         return false;
      }

      MioType0042 var7 = this.m$$fWCZLfV565bEUzJfmvYQGWKfC9bkKDRzXP6jIQlsdqYxcVvdOI933gWpRa9uyeOoSP7ZbLIXHQ6HwVIasFBfG5dz0P8AI1PB4;
      boolean var2 = var7.getValue() == AutoTemplateModule.MioEnum1392.TOOLS;
      MioType0042 var8 = this.m$$fWCZLfV565bEUzJfmvYQGWKfC9bkKDRzXP6jIQlsdqYxcVvdOI933gWpRa9uyeOoSP7ZbLIXHQ6HwVIasFBfG5dz0P8AI1PB4;
      boolean var3 = var8.getValue() == AutoTemplateModule.MioEnum1392.ARMOR;
      if (!var2) {
         ComponentType var10 = DataComponentTypes.EQUIPPABLE;
         ItemStack var9 = var1;
         if (((ComponentHolder)var9).contains(var10)) {
            return true;
         }
      }

      if (!var3) {
         ComponentType var12 = DataComponentTypes.TOOL;
         ItemStack var11 = var1;
         if (((ComponentHolder)var11).contains(var12)) {
            return true;
         }
      }

      return false;
   }

   private boolean m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe(ItemStack var1, int var2) {
      ComponentType var6 = DataComponentTypes.REPAIRABLE;
      ItemStack var5 = var1;
      if (((ComponentHolder)var5).get(var6) instanceof RepairableComponent var3) {
         ItemStack var8 = m$$FRIqoMQBz9aIuOUqNzx39GEmhayKHUf1wblY9q3mSru187qpuLx0vyjzCdPl6s72iCaH9ceA6zod3oDwBqWglsplrwO1CT51u;
         RepairableComponent var7 = var3;
         return var7.matches(var8);
      } else {
         return false;
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void f() {
      m[0] = "[E,_8fULkW?}\u0018M&\u00168C\u0005Kg{\u001bYpmQE\u0000P\u0005NJ\\5lcNdY#K\u0006L{|`q]qAH\u0017;\u0005CF]#>avcH3lRXWV\u0001;P\u0010Hq\u001fOL\u0016@[$_SrDx+;smSg`9{EQAbHgVpZ\u0005>^\u0010pG\t";
      m[1] = int.class;
      n[1] = "java/lang/Integer";
      m[2] = void.class;
      n[2] = "java/lang/Void";
      m[3] = "~!o;jh~!xgfgdjxyfrc\u001b*\"44";
      m[4] = "x.v\u0017D2x.aKH=beaUH(e\u00143\u000e\u0010b";
      m[5] = "`(X0v\n`(Olz\u0005zcOrz\u0010}\u0012\u001d)+P";
      m[6] = "*8c^?G$1$V8\\i0i\u0017\u001cp\n\u001a\u001fw\u0002e&\u0014)db_1\t8i\f[s\f(dny\u0013:\u0007D\u001d]%-:\u0002\u000e^$.:jdk/o\u000bu i!%\nr%N\u0006*{\u0005\u0014j\u001e\u00149Ae\u00103\u0017\u0014Z7a\f\b\u0018w\u0014g\u0003\u0004\f]\u0003B\r9:f`k\u0003o\u007fC\u0018";
      m[7] = boolean.class;
      n[7] = "java/lang/Boolean";
      m[8] = "&\\\b9\u001fZ&\\\u001fe\u0013U<\u0017\u001f{\u0013@;fE$A\u0002";
      m[9] = "R0\u001f=*R\\9X5-I\u00118\u0015t-vG\u0019\u0001e9o^\u0012Y\u001f\u0004jt=@>{ZN\u0002T\u00142\\\\#h\u0003\u0016p\n\u000fhe7sx%g8%o\n t5![z0E71Y\u000e\u0003z!\r\rM\u001fC87\f~\"ac\"GR3r5\u0011gw\u0002^\u001f/Rich\u0000 H\b\u0013y56";
      m[10] = "\u007fO\u0013a\bhqFTi\u000fs<G\u0019(QP\\pIVRfW@\u0004{R> \u0018Ug-}xZiB7h!ouK)w`MNB\u0012nkgqo\bJHZVy;i*B\r\u007fUoVF\u000f]\u0000Rf~{8 l]IY|'5HyeI9W[r\u0004J(L]\u0012\u000bk\u0010\u007f\u007fEZE\u0005";
      m[11] = "^AYV6kUNH\u0019We^ELC";
      m[12] = "O&C\u0006PBQ.YI=XH7T\u0015\u001fCJ5";
      m[13] = "W\u0017L[c\u0010I\u001fV\u0014+\u0010S\u0015NS\"\u000b\u00130OT.\u0011T\u0019T";
      m[14] = "-p\u0011IB`#yVAE{nx\u001b\u0000nL7PZH`9\u000fxz\u0017GH/qnBe7vR[OR^2\"HP\u001ea\"fWrbJ\u000esYci@\u0002\"JNi@\u0018QXNJ\\3tkcjX\u0005bV\u001cfF\u0011wTea8rrWr\u001dV4EuHLit@\bigj\u0014,zij";
      m[15] = long.class;
      n[15] = "java/lang/Long";
      m[16] = "\u0003>(V&e\u001d62\u0019ne\u0007<*^g~G\u000f,Rly\n>*R";
      m[17] = "3c^CY=3cI\u001fU2)(I\u0001U'.Y\u001cU\u0002f";
      m[18] = "4x0+;b*p*d\\c;k'>ze";
      m[19] = "\u001d2\fYK\u0017\u001d2\u001b\u0005G\u0018\u0007y\u001b\u001bG\r\u0000\bI@\u001fL";
      m[20] = "&\u0010Co\u0015\b&\u0010T3\u0019\u0007<[T-\u0019\u0012;*\u0005rOP";
      m[21] = "d\u007f&:5td\u007f1f9{~41x9nyEc#i.";
      m[22] = "K0F\u0001A&U8\\N<6U";
      m[23] = " \u001b\u0002>+L+\u0014\u0013qGO%\u0016\u0011>k";
      m[24] = "YK\u0000\u0014*fYK\u0017H&iC\u0000\u0017V&|DqM\u0002~?";
      m[25] = "@ \\c2UK/M,UW^$Mgn";
      m[26] = "\fe\u0000fo\u0000\u0005b\u000bb\u000bY\nb4hoE\u0001\u001eS?f\u0000\u0012~\u0014b{\u0000l";
      m[27] = "Kr7yKQ\u0011mi\u0014B\r\u0002dLo\u001c|slB]UjQpn$b@QQ\\nl^pqhp@\u0010cOUnbF\u0010<3UB|IoK/|ysph+vESm~[_\u001c\u001eI6kn]UwL_h\u001duusZ_ODhnZeemAPvi\u0010RU<wUpt=\f-\u0019L\u0016sljDQ\u0016\r5*J\u0019PmrwW\u0019.42y\u001f_Nsod\u001f!\u0017\u007fcvFZGl=%'";
      m[28] = "cfcNiN<`zKU\u0016q6]v\u0004\u0018\u000f'gj3\u0012=yhV4\u000e\u0013KXS\u0019\t\u0001t=[(I\u0011QXJ\u0019\u0015%syI\u001c82_x\r4\u000f H9Kl\f6H0i06\u0016KC\u000e\u000e\u000fbg`i?\u001e\u001aApo\u0005*\u0007\u007fG]6!&_fo)(3dz\tj5\u0017{D6iO?f}_3\u001e j\u0001\u000fk\u001eedaH6\u0003e\u001a8D:\u0011<ahWdB]";
      m[29] = "\u0019p$\t\u0015\u0013Fv=\f)K\u000b v#oQBk\u00168\u0012\u0014WBz(qhUF\u00036LuGv%Mk\u0012a1\u0004\u0016TevF\f\u0001\u0015\\\u0017H\r\u000fv`{W\u000b\u0011CaLl\u007f\u000fb\u0010G\\~\u000e\u0014bY1y3RTfa\u0017*Fwerv5Dtv1\"8\u0014i\u001eu\u0004\n\u0016K|~(qECNu\"JXB]qFH\u0017C\u001fr&\u000fJ^\u001f\f,\u001fCHM|*HBO'";
      m[30] = "6\fsIi\u0004&\u000e2C\u0010\r7G5./\u001b(\b;\u0015.R$II";
      m[31] = "M(M.\u0011\u000f\u0012.T+-W_xU'JN?\fj$oj\t\ti\b\u0017\u000f*\u000eP?sC*8P\u0017r]\u00198s\u0014S\u000e\u001f\u001eN\u001fgb\b4\u0014\u0007UY\u001c\u001a@2QL14J/\u0010H5(\u0012mP\b\u000f\f\u0015\tU\u007f\u000b/\u0015\u0019iI\u0019(J;Cx7=rlhcNkB-@\\\u0002\u0019}V\u0011\u000e\u0011(S?K_\u000e$/o\u0013_K*O(NBKTE8GT\u0019$CoFSsh_'\u0017UOn]0\u00162";
      m[32] = "J.[\u001fv\u0011@/I\u000fNJ\u001d#I\u0018\"xOn\u0015@N\u0016N2\u0011\u0001.Q\u0013/\u0011\u007f";
      m[33] = "#*E\u000f*V>6\u000f\\RI!'\u0014\u0002>{rbK\\i,v*\u0006\u0005j\u0012|+\u0014\u0015R\u0010<*N\u0002n\u0016>=Oe";
      m[34] = "(3itC{+dtc)\u0019\u0005 X_H .;4T\u0014r?\u0018VJ\u0016\u0012\u0018?muLs|\u0018n|Xs\u0018\u00183n`\u00100\u0006Y3V\u0012\b\u0015`eT/\u0003fc2g&\u000f?Fte1\u00187TRq0\u001e\b8Dm.\u0001gkt[%}\u001bnSy\r/aXUi \u000b\u001fy7i;!\u0014I\u000e@2$`v\u007fM+~i\t7\u0017&y&ipJ;yX";
      m[35] = "&kv:\u0017\u0011|z+g{Dqti>\u0001B\u0016.a%D]-/()\u0005/)ach\t\u0014((o){\u0016(|))\u001bQua)W";
      m[36] = " nf\u0004Vr*ot\u0014n)wct\u0003\u0002\u001b'/*URL'{.\u0005\u0000| !k[nsjm+\u0016Ur#ajd";
      m[37] = "\u0003\u0013D\u001b\u0000H\\\u0015]\u001e<\u0010\u0011Cz#m\u001eoR@?Z\u0014]\fO\u0003]\bs>\u007f\u0006p\u000fa\u0001\u001a\u000eAOq$\u007f\u001fp\u0013E\u0006^\u001cu>R*_X]\t@=\u001e\u001e\u0005\nV=\u0017<Y0v>d[g\t\u0002\u0012G<V\u0018z4W:l,g\n`\b_'F*A:@.S\u0011]\\\u00033w\u000ecc\u0000I_\u0013Z\nZ\u0018@\u001f&\u000fQ\u001cD\u000b\u001d\u0012P\u000f@o\u001f]QMC\u000fX\u0000LM=";
      m[38] = "+i#a;yto:d\u0007!99\u001dYV/G('Ea%uv(yf9[D\u0018|K>I{}tz~Y^\u0018eK\"m|9fN\u000fzP8\"f8hGyd>;~GpFb\u0001^D\u0003!\\8*h Fm)RN0@W\u001dOp\u0007rd\u0016nP&@{\u001f{k:&8\u0002_t\u0004\u0019;xwi=pa)heAsi.s\u007f1u>/t\u0015qc`)y++r=t\u0015,\u007ft?:uk\"i?D";
      m[39] = "\u007fNt]0}<Wz\\M6.Os_Mu}Y&]-2 D&#t>,V\u007fX$-r\u0005\u001e";
      m[40] = "n;sy\u0005Ji.hkd\u0011\u007f;my\u0018\u0017yV{+^\u0017z9k)\u001f\u001d\u0003";
      m[41] = "~x5\r\u0012,!~,\b.tl(\u000b5\u007fz\u001291)Hp g>\u0015Ol\u000eU\u000e\u0010bk\u001cjk\u0018S+\fO\u000e\tbw8m/\ngZ/A.NOm=Vo\b\u0017n+Vf*KT\u000bU\u0015Mum\u007fy6*D|\u0007_&,~H\u001aa\u0011\u001eMC;A0,RJ.z,J\u0011W\ne\u0012u\u0012-\"x+\u001cH|=tWL\u0010|xz7\u000bMax\u0004=\u001bDw*t;LEp@8'\u0004\u0014v|>%\u0013\u0015\u0011";
      m[42] = "{P \u000et\u001a$V9\u000bHBi\u0000\u000e\u0015/i&f|\u0018u\u0019}T\u0013\u00152E7Q\u001d?q]#G09&W/\u0011>5\u000fL.H{+5\u001e8\u0013/\f#]'|<\u0016&\u0017zG\u0000\u0004u}\u0019g\u001c\u000b.\u001f\u001c\u0015{\u0016tg\u007f\\<\u001d+U\f\u0011\u001f\u000e5]:e\u007f\u001f\u000bg\u007fs}G\nDyn\u000ev$J,U&M9K?QBOvJ}R\"\b+W},(\u0018\"A/\\.O#FE";
      m[43] = ")[\u0011=\u001d\u0003#Z\u0003-%X~V\u0003:Ij,\u001b]e%\u0001c[Y:\u0019\u0007aLX]";
      m[44] = "\u001e_d\u000by,]Fj\n\u0004x\u000e\tg5\u007f&\u007fxo;MoiZs\u00174XCZR%~V]{r\u0011`z\u0013hL,~XE\u001b?JEx\u007fBl2?Fzxs\u0011;LFXn\u0007Ke\u001f\u0015JO{T^^t5OR\u001e~v\nJeLOk\u0017J_ffB)fS\u0013YVEgos\u007f>umdG\u001dq\u0004`}\u001d\u0014\u000eL:p\u001a[n\u000bgm\u001a%2\u0005u'E\u00194\u0007b&\"";
      m[45] = "YbE\u0000n~X7\u001b]\nc\u000bs#\u0005nq\u000b\u000fB\u001cx3\u00144CUtrf";
      m[46] = "VY]a3!\u0005\u0001Y`Q'P\u0000Cv\u001679XNjk>\u0005^L}jYVY]a3!\u0005\u0001Y`Q";
      m[47] = "6\u0014m\u001d7iq\u000b)\u000eNsa\u000ev\u0004\"A3L)\\N,}\u0000v[p&|\u0012fc";
      m[48] = "\u0002QN]YlQ\tJ\\;~\n\u000bIJRr3\u0005IZV\u0014Q\u001c\\\u001d\\(W\u001eK\u001c;";
      m[49] = "\\7\u001f\u0005\u0010R^%\u001c\u0007sHN&\u0017Q\u000fNHK\u0001\u0003INK$\u0011\u0001\bD2";
      m[50] = "_\u0013J\u001dMT\u0005BU\u00111X\u000eSH\u0006]j\\\u0011\u0011X1\u0004]B\u0010\u001fQC\u0000_\u0010a\u000b[\u0018QQ\u001eLD\\B(";
      m[51] = "\u000f%;\r\u007f}\tr:\n\u0015q\b0-k*}\u0017t#P+4\u001b5QWe|_,mQgk^K";
      m[52] = "!j?Ez~~l&@F&3:\u0001}\u0017(M+;a \"\u007fu4]'>QG\u0004X\n9CxaP;yS]\u0004A\n%g\u007f%B\u000f\bpS$\u0006'?bDe@\u007f<tDlb#\u0006TG\u001f\u0005\u001d? k<b,.XM,d\u0016\u001aEs\u001bV%\u0011dS:d:\u0018qh&\u0002y\u0005Uw\u0018=z\u007f}j!T .bf]W()y|-Q\u007f(~\u0016d\u0003+{av#^6{\u001f";
      m[53] = "E\u0013\u001dNAQ\u001a\u0015\u0004K}\tWC#v,\u0007)R\u0019j\u001b\r\u001b\f\u0016V\u001c\u00115>&S1\u0016'\u0001C[\u0000V7$&J1\n\u0003\u0006\u0007I4'\u0014*\u0006\r\u001c\u0010\u0006=GKD\u0013\u0010=Ni\u0018)0>=\u000e&\u0010D\u0012\u001ei\u0017\u0001<4\u000eo-5!\n9]\u001e>\u0000*\u0018o\u00017\u0015\u0011\u0004\tB*1\u000e:6AP\u0019\u0013\u0003_\u001b\u0001\u0006\u001f\u007fZ\u0010\u0005\u0002\u000bDG\u0011\u0016\u0006o";
      m[54] = "m2\u001a8:27#GeVg:-\u0005<,m;'}dm1:u\u00004kn%HM/1a1v\u0017>l<]";
      m[55] = ".%a\n\u0015Fq#x\u000f)\u001e<u_2x\u0010Bde.O\u001ap:j\u0012H\u0006^\bZ\u0017e\u0001L7?\u001fTA\\\u0012Z\u000ee\u001dh0{\r`0\u007f\u001czIH\u0007m\u000b;\u000f\u0010\u0004{\u000b2-L>[\bAJr\u0007/$b-C\u0016W\u0002r+y\"J<E\u0019J)k\u001cd+U ~'xM\u0016=Z8Fr\u0015Gr%\u007f\u001bO\u0016m)\u0003K\u0017\u0016('c\fJ\u000b(Y:LDCn9}\u0011YC\u0010es\u0003\u0013\u001c,cq\u0014\u0012{";
      m[56] = "-4\u000f ^\u0000'5\u001d0f[z9\u001d'\ni,|@\u007fZ>{(\u00149\u0002\u0005f)\u0007=f\u0002g4G'Z\u0004e#F@";
      m[57] = "S`OV#\u0018Cb\u000e\\Z\u0017V 3\\*\u000b?g\u0005@`\u0010\u0003a\u0007Waw";
      m[58] = "n@|sc\u0010m\u0017ad\tF|NAtVfz\u0017DCUyDB{Dg|VVrpUl[w}U{ynlFQJx>dy8eCJAeWk@8L'HV\u007f?l#CTCc\u0013wOgp\\G Q4[MUb{0\u001cI@XDmo}VC{eJFpRDsZ|On\t6Pu\u0014n27\u0019yU\u001c0{OeJg`h\u00116+";
      m[59] = "\u0007|E`\td\r}Wp1?PqWg]\r\u00002\u0007:\u000fZ\u0000i\ra_j\u00073H?1fM|\rg\r`Ok\f\u0000";
      m[60] = "{%\u0006R:=!:X?3a2\u0006}n=\u001f#<aY7-}3]^+\u0003O\u0003Xs,\u0011pfPBl\u0001U\u0003As05w\"Bv\u001d\"[#\u0006^*0Lb@\u0006)&LkbZ\u0013\u0006O\u0018\u0005d*rc;bU;\nE+do\u000f\u0017{\u001cV\\\u00046[=dC\r#`!\u0002\u0000\u0010\u0007\u007f\u001f=\u0006h &$]A5=&Z\u0004\u0001;u`:C\\&u\u001ec\u0003Rn3~$^OnMs$\u0003\u0000+3q+PAVtl5_^-$\u007fk\f?";
      m[61] = "['y\u0017:0]px\u0010P)W%\u0013\u001b>*W#c\u001di+PIy\u001f:&[9\u007fH;!1";
      m[62] = "=6p]'eb0iX\u001b=/fKLi:\\){OY\u0006\\rCLag?{}xVgA,xtG?N\u0000_GJ3n\u0003K\u0015j%8\nIBj\u0019=\u0017)Fc(ouVj\\&S\u0007Sbv\u0013X%_xy(E!X\\|:o5j\u001bt8C\u0005{Hp`:1Ka&\u0018\\\u0017\u007f%!)q**\u001b+(c:\u0012\u001c%5;4r[x(;J.Ujbdv(W}c\u0003";
      m[63] = "y9jvgKs8xf_\u0010.4xq3\"xq%)du(v#pd\u001c1)'j_I39\"qcO1.#\u0016";
      m[64] = "`T~<*MbF}>I]iNph(Pu(3q;\t|\u0013287H\u000e\u0014|psQ2\u0012~gr6";
      m[65] = "w\u001f\u001fUu\u007f}\u001e\rEM$ \u0012\rR!\u0016r_U\u0004M- \u0007\u0014Qv0!\u0014\u00105";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "AutoTemplate";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Automatically applies selected smithing templates.";
   }

   static {
      String[] var26 = new String[]{
         "\n'\\P\u001c\u00e97\u0019\u007f\u0006\u008c\u00e1\t\u00fd\u0016\u00eb\u00ffo\u00e8i*\u00c4+\u00d9\u0014\u0097\u0000Ojw\u00a4u\u00dd\u00da\u000fwr\u00e5m?R\u00a6\u00ddm\u0017\u00b2w~g(",
         "\u00e2WA^\u0086,c<\u00c0\u0098\u008d;"
      };
      e = var26;
      String[] var27 = new String[2];
      f = var27;
      long[] var28 = new long[]{
         1484252353716453654L,
         -5603654074118908251L,
         2703036626019251807L,
         -7306143355418889744L,
         814087158771888178L,
         -2166208079364201256L,
         -8119682959066528564L,
         3867831323987183768L,
         7925491283153565071L,
         -8191313891406706334L,
         8029441614709914760L,
         -6656650744409746332L,
         7417991127677151176L,
         -5858993134098051028L,
         5901938405020463896L,
         -2823056927696211232L,
         8490912297563201992L,
         6619981252768789799L,
         6695371500021669104L,
         1357497272819165874L,
         3791666239624255453L,
         -2280465946137176067L,
         -8742132895806645895L,
         8478178323595498280L,
         117204491247512167L,
         -8119140200068619504L,
         -6899991214752474253L,
         -5023141108497766057L,
         -5679940751027989889L,
         -7998440010895014695L,
         -1125792930247382767L,
         8952942003741909742L,
         4099491958719113062L,
         6721086223888108736L,
         -8470523432210690440L,
         -5236452548346704987L,
         4192877222396076513L,
         -3563791646967415000L,
         -3109623234063006270L,
         1780496047521041511L,
         5494955574126249692L,
         -5879239905864869375L,
         853610034420433671L,
         1529953515961990728L,
         3148922657424067972L,
         -1769799371769031734L,
         5506311991812586625L,
         243059284582484367L,
         -3689451357107675909L,
         2116265219664291453L,
         1327678401207339659L,
         7930949423393683086L,
         -369680778718101223L,
         -4694501864743769729L,
         -7511852665985553279L,
         389527857681438480L,
         4449048009595561987L,
         -3185372552787271173L
      };
      g = var28;
      Integer[] var29 = new Integer[58];
      h = var29;
      long[] var30 = new long[]{
         3686482783031865507L,
         8934488098731569694L,
         7540061735648282781L,
         6261276846461556856L,
         7754844349717417478L,
         7884149344123257299L,
         453047631223352561L
      };
      i = var30;
      Long[] var31 = new Long[7];
      j = var31;
      Object[] var32 = new Object[]{
         "[E,_8fULkW?}\u0018M&\u00168C\u0005Kg{\u001bYpmQE\u0000P\u0005NJ\\5lcNdY#K\u0006L{|`q]qAH\u0017;\u0005CF]#>avcH3lRXWV\u0001;P\u0010Hq\u001fOL\u0016@[$_SrDx+;smSg`9{EQAbHgVpZ\u0005>^\u0010pG\t",
         int.class,
         void.class,
         "~!o;jh~!xgfgdjxyfrc\u001b*\"44",
         "x.v\u0017D2x.aKH=beaUH(e\u00143\u000e\u0010b",
         "`(X0v\n`(Olz\u0005zcOrz\u0010}\u0012\u001d)+P",
         "*8c^?G$1$V8\\i0i\u0017\u001cp\n\u001a\u001fw\u0002e&\u0014)db_1\t8i\f[s\f(dny\u0013:\u0007D\u001d]%-:\u0002\u000e^$.:jdk/o\u000bu i!%\nr%N\u0006*{\u0005\u0014j\u001e\u00149Ae\u00103\u0017\u0014Z7a\f\b\u0018w\u0014g\u0003\u0004\f]\u0003B\r9:f`k\u0003o\u007fC\u0018",
         boolean.class,
         "&\\\b9\u001fZ&\\\u001fe\u0013U<\u0017\u001f{\u0013@;fE$A\u0002",
         "R0\u001f=*R\\9X5-I\u00118\u0015t-vG\u0019\u0001e9o^\u0012Y\u001f\u0004jt=@>{ZN\u0002T\u00142\\\\#h\u0003\u0016p\n\u000fhe7sx%g8%o\n t5![z0E71Y\u000e\u0003z!\r\rM\u001fC87\f~\"ac\"GR3r5\u0011gw\u0002^\u001f/Rich\u0000 H\b\u0013y56",
         "\u007fO\u0013a\bhqFTi\u000fs<G\u0019(QP\\pIVRfW@\u0004{R> \u0018Ug-}xZiB7h!ouK)w`MNB\u0012nkgqo\bJHZVy;i*B\r\u007fUoVF\u000f]\u0000Rf~{8 l]IY|'5HyeI9W[r\u0004J(L]\u0012\u000bk\u0010\u007f\u007fEZE\u0005",
         "^AYV6kUNH\u0019We^ELC",
         "O&C\u0006PBQ.YI=XH7T\u0015\u001fCJ5",
         "W\u0017L[c\u0010I\u001fV\u0014+\u0010S\u0015NS\"\u000b\u00130OT.\u0011T\u0019T",
         "-p\u0011IB`#yVAE{nx\u001b\u0000nL7PZH`9\u000fxz\u0017GH/qnBe7vR[OR^2\"HP\u001ea\"fWrbJ\u000esYci@\u0002\"JNi@\u0018QXNJ\\3tkcjX\u0005bV\u001cfF\u0011wTea8rrWr\u001dV4EuHLit@\bigj\u0014,zij",
         long.class,
         "\u0003>(V&e\u001d62\u0019ne\u0007<*^g~G\u000f,Rly\n>*R",
         "3c^CY=3cI\u001fU2)(I\u0001U'.Y\u001cU\u0002f",
         "4x0+;b*p*d\\c;k'>ze",
         "\u001d2\fYK\u0017\u001d2\u001b\u0005G\u0018\u0007y\u001b\u001bG\r\u0000\bI@\u001fL",
         "&\u0010Co\u0015\b&\u0010T3\u0019\u0007<[T-\u0019\u0012;*\u0005rOP",
         "d\u007f&:5td\u007f1f9{~41x9nyEc#i.",
         "K0F\u0001A&U8\\N<6U",
         " \u001b\u0002>+L+\u0014\u0013qGO%\u0016\u0011>k",
         "YK\u0000\u0014*fYK\u0017H&iC\u0000\u0017V&|DqM\u0002~?",
         "@ \\c2UK/M,UW^$Mgn",
         "\fe\u0000fo\u0000\u0005b\u000bb\u000bY\nb4hoE\u0001\u001eS?f\u0000\u0012~\u0014b{\u0000l",
         "Kr7yKQ\u0011mi\u0014B\r\u0002dLo\u001c|slB]UjQpn$b@QQ\\nl^pqhp@\u0010cOUnbF\u0010<3UB|IoK/|ysph+vESm~[_\u001c\u001eI6kn]UwL_h\u001duusZ_ODhnZeemAPvi\u0010RU<wUpt=\f-\u0019L\u0016sljDQ\u0016\r5*J\u0019PmrwW\u0019.42y\u001f_Nsod\u001f!\u0017\u007fcvFZGl=%'",
         "cfcNiN<`zKU\u0016q6]v\u0004\u0018\u000f'gj3\u0012=yhV4\u000e\u0013KXS\u0019\t\u0001t=[(I\u0011QXJ\u0019\u0015%syI\u001c82_x\r4\u000f H9Kl\f6H0i06\u0016KC\u000e\u000e\u000fbg`i?\u001e\u001aApo\u0005*\u0007\u007fG]6!&_fo)(3dz\tj5\u0017{D6iO?f}_3\u001e j\u0001\u000fk\u001eedaH6\u0003e\u001a8D:\u0011<ahWdB]",
         "\u0019p$\t\u0015\u0013Fv=\f)K\u000b v#oQBk\u00168\u0012\u0014WBz(qhUF\u00036LuGv%Mk\u0012a1\u0004\u0016TevF\f\u0001\u0015\\\u0017H\r\u000fv`{W\u000b\u0011CaLl\u007f\u000fb\u0010G\\~\u000e\u0014bY1y3RTfa\u0017*Fwerv5Dtv1\"8\u0014i\u001eu\u0004\n\u0016K|~(qECNu\"JXB]qFH\u0017C\u001fr&\u000fJ^\u001f\f,\u001fCHM|*HBO'",
         "6\fsIi\u0004&\u000e2C\u0010\r7G5./\u001b(\b;\u0015.R$II",
         "M(M.\u0011\u000f\u0012.T+-W_xU'JN?\fj$oj\t\ti\b\u0017\u000f*\u000eP?sC*8P\u0017r]\u00198s\u0014S\u000e\u001f\u001eN\u001fgb\b4\u0014\u0007UY\u001c\u001a@2QL14J/\u0010H5(\u0012mP\b\u000f\f\u0015\tU\u007f\u000b/\u0015\u0019iI\u0019(J;Cx7=rlhcNkB-@\\\u0002\u0019}V\u0011\u000e\u0011(S?K_\u000e$/o\u0013_K*O(NBKTE8GT\u0019$CoFSsh_'\u0017UOn]0\u00162",
         "J.[\u001fv\u0011@/I\u000fNJ\u001d#I\u0018\"xOn\u0015@N\u0016N2\u0011\u0001.Q\u0013/\u0011\u007f",
         "#*E\u000f*V>6\u000f\\RI!'\u0014\u0002>{rbK\\i,v*\u0006\u0005j\u0012|+\u0014\u0015R\u0010<*N\u0002n\u0016>=Oe",
         "(3itC{+dtc)\u0019\u0005 X_H .;4T\u0014r?\u0018VJ\u0016\u0012\u0018?muLs|\u0018n|Xs\u0018\u00183n`\u00100\u0006Y3V\u0012\b\u0015`eT/\u0003fc2g&\u000f?Fte1\u00187TRq0\u001e\b8Dm.\u0001gkt[%}\u001bnSy\r/aXUi \u000b\u001fy7i;!\u0014I\u000e@2$`v\u007fM+~i\t7\u0017&y&ipJ;yX",
         "&kv:\u0017\u0011|z+g{Dqti>\u0001B\u0016.a%D]-/()\u0005/)ach\t\u0014((o){\u0016(|))\u001bQua)W",
         " nf\u0004Vr*ot\u0014n)wct\u0003\u0002\u001b'/*URL'{.\u0005\u0000| !k[nsjm+\u0016Ur#ajd",
         "\u0003\u0013D\u001b\u0000H\\\u0015]\u001e<\u0010\u0011Cz#m\u001eoR@?Z\u0014]\fO\u0003]\bs>\u007f\u0006p\u000fa\u0001\u001a\u000eAOq$\u007f\u001fp\u0013E\u0006^\u001cu>R*_X]\t@=\u001e\u001e\u0005\nV=\u0017<Y0v>d[g\t\u0002\u0012G<V\u0018z4W:l,g\n`\b_'F*A:@.S\u0011]\\\u00033w\u000ecc\u0000I_\u0013Z\nZ\u0018@\u001f&\u000fQ\u001cD\u000b\u001d\u0012P\u000f@o\u001f]QMC\u000fX\u0000LM=",
         "+i#a;yto:d\u0007!99\u001dYV/G('Ea%uv(yf9[D\u0018|K>I{}tz~Y^\u0018eK\"m|9fN\u000fzP8\"f8hGyd>;~GpFb\u0001^D\u0003!\\8*h Fm)RN0@W\u001dOp\u0007rd\u0016nP&@{\u001f{k:&8\u0002_t\u0004\u0019;xwi=pa)heAsi.s\u007f1u>/t\u0015qc`)y++r=t\u0015,\u007ft?:uk\"i?D",
         "\u007fNt]0}<Wz\\M6.Os_Mu}Y&]-2 D&#t>,V\u007fX$-r\u0005\u001e",
         "n;sy\u0005Ji.hkd\u0011\u007f;my\u0018\u0017yV{+^\u0017z9k)\u001f\u001d\u0003",
         "~x5\r\u0012,!~,\b.tl(\u000b5\u007fz\u001291)Hp g>\u0015Ol\u000eU\u000e\u0010bk\u001cjk\u0018S+\fO\u000e\tbw8m/\ngZ/A.NOm=Vo\b\u0017n+Vf*KT\u000bU\u0015Mum\u007fy6*D|\u0007_&,~H\u001aa\u0011\u001eMC;A0,RJ.z,J\u0011W\ne\u0012u\u0012-\"x+\u001cH|=tWL\u0010|xz7\u000bMax\u0004=\u001bDw*t;LEp@8'\u0004\u0014v|>%\u0013\u0015\u0011",
         "{P \u000et\u001a$V9\u000bHBi\u0000\u000e\u0015/i&f|\u0018u\u0019}T\u0013\u00152E7Q\u001d?q]#G09&W/\u0011>5\u000fL.H{+5\u001e8\u0013/\f#]'|<\u0016&\u0017zG\u0000\u0004u}\u0019g\u001c\u000b.\u001f\u001c\u0015{\u0016tg\u007f\\<\u001d+U\f\u0011\u001f\u000e5]:e\u007f\u001f\u000bg\u007fs}G\nDyn\u000ev$J,U&M9K?QBOvJ}R\"\b+W},(\u0018\"A/\\.O#FE",
         ")[\u0011=\u001d\u0003#Z\u0003-%X~V\u0003:Ij,\u001b]e%\u0001c[Y:\u0019\u0007aLX]",
         "\u001e_d\u000by,]Fj\n\u0004x\u000e\tg5\u007f&\u007fxo;MoiZs\u00174XCZR%~V]{r\u0011`z\u0013hL,~XE\u001b?JEx\u007fBl2?Fzxs\u0011;LFXn\u0007Ke\u001f\u0015JO{T^^t5OR\u001e~v\nJeLOk\u0017J_ffB)fS\u0013YVEgos\u007f>umdG\u001dq\u0004`}\u001d\u0014\u000eL:p\u001a[n\u000bgm\u001a%2\u0005u'E\u00194\u0007b&\"",
         "YbE\u0000n~X7\u001b]\nc\u000bs#\u0005nq\u000b\u000fB\u001cx3\u00144CUtrf",
         "VY]a3!\u0005\u0001Y`Q'P\u0000Cv\u001679XNjk>\u0005^L}jYVY]a3!\u0005\u0001Y`Q",
         "6\u0014m\u001d7iq\u000b)\u000eNsa\u000ev\u0004\"A3L)\\N,}\u0000v[p&|\u0012fc",
         "\u0002QN]YlQ\tJ\\;~\n\u000bIJRr3\u0005IZV\u0014Q\u001c\\\u001d\\(W\u001eK\u001c;",
         "\\7\u001f\u0005\u0010R^%\u001c\u0007sHN&\u0017Q\u000fNHK\u0001\u0003INK$\u0011\u0001\bD2",
         "_\u0013J\u001dMT\u0005BU\u00111X\u000eSH\u0006]j\\\u0011\u0011X1\u0004]B\u0010\u001fQC\u0000_\u0010a\u000b[\u0018QQ\u001eLD\\B(",
         "\u000f%;\r\u007f}\tr:\n\u0015q\b0-k*}\u0017t#P+4\u001b5QWe|_,mQgk^K",
         "!j?Ez~~l&@F&3:\u0001}\u0017(M+;a \"\u007fu4]'>QG\u0004X\n9CxaP;yS]\u0004A\n%g\u007f%B\u000f\bpS$\u0006'?bDe@\u007f<tDlb#\u0006TG\u001f\u0005\u001d? k<b,.XM,d\u0016\u001aEs\u001bV%\u0011dS:d:\u0018qh&\u0002y\u0005Uw\u0018=z\u007f}j!T .bf]W()y|-Q\u007f(~\u0016d\u0003+{av#^6{\u001f",
         "E\u0013\u001dNAQ\u001a\u0015\u0004K}\tWC#v,\u0007)R\u0019j\u001b\r\u001b\f\u0016V\u001c\u00115>&S1\u0016'\u0001C[\u0000V7$&J1\n\u0003\u0006\u0007I4'\u0014*\u0006\r\u001c\u0010\u0006=GKD\u0013\u0010=Ni\u0018)0>=\u000e&\u0010D\u0012\u001ei\u0017\u0001<4\u000eo-5!\n9]\u001e>\u0000*\u0018o\u00017\u0015\u0011\u0004\tB*1\u000e:6AP\u0019\u0013\u0003_\u001b\u0001\u0006\u001f\u007fZ\u0010\u0005\u0002\u000bDG\u0011\u0016\u0006o",
         "m2\u001a8:27#GeVg:-\u0005<,m;'}dm1:u\u00004kn%HM/1a1v\u0017>l<]",
         ".%a\n\u0015Fq#x\u000f)\u001e<u_2x\u0010Bde.O\u001ap:j\u0012H\u0006^\bZ\u0017e\u0001L7?\u001fTA\\\u0012Z\u000ee\u001dh0{\r`0\u007f\u001czIH\u0007m\u000b;\u000f\u0010\u0004{\u000b2-L>[\bAJr\u0007/$b-C\u0016W\u0002r+y\"J<E\u0019J)k\u001cd+U ~'xM\u0016=Z8Fr\u0015Gr%\u007f\u001bO\u0016m)\u0003K\u0017\u0016('c\fJ\u000b(Y:LDCn9}\u0011YC\u0010es\u0003\u0013\u001c,cq\u0014\u0012{",
         "-4\u000f ^\u0000'5\u001d0f[z9\u001d'\ni,|@\u007fZ>{(\u00149\u0002\u0005f)\u0007=f\u0002g4G'Z\u0004e#F@",
         "S`OV#\u0018Cb\u000e\\Z\u0017V 3\\*\u000b?g\u0005@`\u0010\u0003a\u0007Waw",
         "n@|sc\u0010m\u0017ad\tF|NAtVfz\u0017DCUyDB{Dg|VVrpUl[w}U{ynlFQJx>dy8eCJAeWk@8L'HV\u007f?l#CTCc\u0013wOgp\\G Q4[MUb{0\u001cI@XDmo}VC{eJFpRDsZ|On\t6Pu\u0014n27\u0019yU\u001c0{OeJg`h\u00116+",
         "\u0007|E`\td\r}Wp1?PqWg]\r\u00002\u0007:\u000fZ\u0000i\ra_j\u00073H?1fM|\rg\r`Ok\f\u0000",
         "{%\u0006R:=!:X?3a2\u0006}n=\u001f#<aY7-}3]^+\u0003O\u0003Xs,\u0011pfPBl\u0001U\u0003As05w\"Bv\u001d\"[#\u0006^*0Lb@\u0006)&LkbZ\u0013\u0006O\u0018\u0005d*rc;bU;\nE+do\u000f\u0017{\u001cV\\\u00046[=dC\r#`!\u0002\u0000\u0010\u0007\u007f\u001f=\u0006h &$]A5=&Z\u0004\u0001;u`:C\\&u\u001ec\u0003Rn3~$^OnMs$\u0003\u0000+3q+PAVtl5_^-$\u007fk\f?",
         "['y\u0017:0]px\u0010P)W%\u0013\u001b>*W#c\u001di+PIy\u001f:&[9\u007fH;!1",
         "=6p]'eb0iX\u001b=/fKLi:\\){OY\u0006\\rCLag?{}xVgA,xtG?N\u0000_GJ3n\u0003K\u0015j%8\nIBj\u0019=\u0017)Fc(ouVj\\&S\u0007Sbv\u0013X%_xy(E!X\\|:o5j\u001bt8C\u0005{Hp`:1Ka&\u0018\\\u0017\u007f%!)q**\u001b+(c:\u0012\u001c%5;4r[x(;J.Ujbdv(W}c\u0003",
         "y9jvgKs8xf_\u0010.4xq3\"xq%)du(v#pd\u001c1)'j_I39\"qcO1.#\u0016",
         "`T~<*MbF}>I]iNph(Pu(3q;\t|\u0013287H\u000e\u0014|psQ2\u0012~gr6",
         "w\u001f\u001fUu\u007f}\u001e\rEM$ \u0012\rR!\u0016r_U\u0004M- \u0007\u0014Qv0!\u0014\u00105"
      };
      m = var32;
      String[] var33 = new String[66];
      var33[1] = "java/lang/Integer";
      var33[2] = "java/lang/Void";
      var33[7] = "java/lang/Boolean";
      var33[15] = "java/lang/Long";
      n = var33;
      Function<ItemStack, Boolean> lambdaLocal25 = var0 -> {
         Item var2 = Items.NETHERITE_INGOT;
         ItemStack var1 = var0;
         boolean var3 = var1.isOf(var2);
         return var3;
      };
      m$$5Fq6kK2odfzIiOYwpm8GDw0YwcMI42Htf92K4fDTRNKQJ70xfx0ELnXCidf1twM426K5zoi7FQT1mLF5pgtAypWcjne6aCDCO = Comparator.comparing(lambdaLocal25);
   }

   public enum MioEnum1392 implements MioContract1193 {
      ANY("Any"),
      TOOLS("Tools"),
      ARMOR("Armor");

      private final String m$$1o21WMfixl9l16bRfyVKZDcFe4znwYt4UMlz7P6flzdGe7xD9WdQHxZTQ92adqD6gMShxCSSBNihflPB2BEjHrgq51PVTXodh;

      MioEnum1392(String var3) {
         this.m$$1o21WMfixl9l16bRfyVKZDcFe4znwYt4UMlz7P6flzdGe7xD9WdQHxZTQ92adqD6gMShxCSSBNihflPB2BEjHrgq51PVTXodh = var3;
      }

      @Override
      public String getName() {
         return this.m$$1o21WMfixl9l16bRfyVKZDcFe4znwYt4UMlz7P6flzdGe7xD9WdQHxZTQ92adqD6gMShxCSSBNihflPB2BEjHrgq51PVTXodh;
      }

      // $VF: synthetic method
      private static AutoTemplateModule.MioEnum1392[] m$$Ph2W5ZvYCPlgJLFGlfIJ6ArdvzMv6N4oSDzhDqDthTu9xcKHOZiAiDEvQj0WRBe3iKKeoJRazJWoArUsm4UpMKqPg3CM6ViLt() {
         return new AutoTemplateModule.MioEnum1392[]{ANY, TOOLS, ARMOR};
      }
   }
}
