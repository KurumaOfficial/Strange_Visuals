package me.mioclient;

import it.unimi.dsi.fastutil.objects.Object2IntMap.Entry;
import java.awt.Color;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import me.mioclient.mixin.MioContract1970;
import me.mioclient.portable.NativeBridge;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents.AfterInit;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.HopperScreen;
import net.minecraft.client.gui.screen.ingame.ShulkerBoxScreen;
import net.minecraft.client.gui.widget.ClickableWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.resource.language.I18n;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BundleContentsComponent;
import net.minecraft.component.type.ContainerComponent;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.crash.CrashException;

public class MioType1537 {
   private static final String m$$Z4ipGQtJrp1rTzwRhk6V6u7Bq2yxSOulXIYgs4BqYHnnR75E7K1bHkcnYgkR06ZTjFHhBayi2nnzrrDgjEdJJwffQrOftRz3X = "com.replaymod.lib.de.johni0702.minecraft.gui.container";
   private static final boolean m$$HySSV8EgBfjtdUL3D1cvtU7Pe5eAxFfoez3C1ez2Olroz4JW8eWRaR0J7dJLnwK4n81f0pC1Mg6Gm1LNd7M8jFRdGiodFOv7T;
   public static final MioType1537 m$$h3KHFSdl6ypFKYKWI4HfYKgO76uUdwOwDt5SP1khHYkZqylVUv5se5pwABxORVTjfylcUSR86ryRazeN9sgtTmhXbBiSePwBt = new MioType1537();
   private static ChestSearchBarModule m$$YUDhbhs6fuuSVlsOq8YIAPmw0lfuG46KxZROgpslp6620HbZ8dWbOoRq4HHP1yWMGEE5fesekbPmTa6X4jlBcb61slCXjZWzi;
   public static TextFieldWidget m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
   public static String text = "";
   public static int m$$JVZZ25skn8aFXoXcgSykyDWtKNkliDwY0poVt3UI3Z8YEZryp7iEgfIKRlbVOnPcOvTY1Y2HIbEIifMZEZzgRdn9zNbAwj1Sc = 0;
   private static int protectionSeed = 723282380;
   private static final String[] a;
   private static final String[] b;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public void init() {
      m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6 = null;
      text = "";
      Event var10000 = ScreenEvents.AFTER_INIT;
      MioType1537.MioType1538 var2 = new MioType1537.MioType1538();
      Event var1 = var10000;
      var1.register(var2);
   }

   public void onDrawGui(DrawContext var1, Screen var2, MatrixStack var3, float var4, float var5, float var6, int var7) {
      ChestSearchBarModule var18 = (ChestSearchBarModule)NativeBridge.module(ChestSearchBarModule.class);
      if (var18.isToggled() && m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6 != null) {
         MatrixStack var19 = var3;
         var19.push();
         DrawContext var20 = var1;
         var20.createNewRootLayer();
         MioContract1970 var8 = (MioContract1970)var2;
         TextFieldWidget var21 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
         String var22 = var21.getText();
         if (!var22.isBlank() && var2 instanceof HandledScreen var9) {
            HandledScreen var23 = var9;
            ScreenHandler var10 = var23.getScreenHandler();
            int var11 = var8.getX();
            int var12 = var8.getY();
            m$$JVZZ25skn8aFXoXcgSykyDWtKNkliDwY0poVt3UI3Z8YEZryp7iEgfIKRlbVOnPcOvTY1Y2HIbEIifMZEZzgRdn9zNbAwj1Sc = 0;
            DefaultedList var24 = var10.slots;
            Iterator var13 = ((AbstractList)var24).iterator();

            while (true) {
               Iterator var25 = var13;
               if (!var25.hasNext()) {
                  break;
               }

               Iterator var26 = var13;
               Slot var14 = (Slot)var26.next();
               int var15 = var11 + var14.x;
               int var16 = var12 + var14.y;
               Slot var27 = var14;
               ItemStack var17 = var27.getStack();
               TextFieldWidget var28 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
               String var10001 = var28.getText();
               int var31 = (-1692158385 ^ protectionSeed & var7) - (protectionSeed ^ var7) ^ (protectionSeed | var7);
               String var30 = var10001;
               ItemStack var29 = var17;
               if (!namesMatch(var29, var30, var31)) {
                  int var10003 = var15
                     + (((700855080 - (protectionSeed ^ var7) ^ var7 + 31) >>> 13 | (700855080 - (protectionSeed ^ var7) ^ var7 + 31) << 19) ^ 723282397);
                  int var10004 = var16 + ((16777232 + (var7 & 3) ^ 0) - (var7 & 65536) ^ 16777216);
                  int var37 = ((1766560693 + var7 >>> 15 | 1766560693 + var7 << 17) ^ var7 >>> 4) - protectionSeed;
                  int var36 = var10004;
                  int var35 = var10003;
                  int var34 = var16;
                  int var33 = var15;
                  DrawContext var32 = var1;
                  var32.fill(var33, var34, var35, var36, var37);
               } else {
                  m$$JVZZ25skn8aFXoXcgSykyDWtKNkliDwY0poVt3UI3Z8YEZryp7iEgfIKRlbVOnPcOvTY1Y2HIbEIifMZEZzgRdn9zNbAwj1Sc++;
               }

               TextFieldWidget var38 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
               var10001 = var38.getText();
               int var41 = 1561049602 - (-723282381 | var7) ^ var7 >>> 1;
               String var40 = var10001;
               ItemStack var39 = var17;
               if (isFull(var39, var40, var41)) {
                  int var116 = var15
                     + (
                        ((-940559264 - (((protectionSeed ^ var7) & 0xFF) << 2) ^ var7) - (((protectionSeed ^ var7) & 0xFF) << 1) ^ protectionSeed)
                           - ((protectionSeed ^ var7) & 0xFF)
                     );
                  int var123 = var16 + ((1968465219 ^ var7 >>> 4) - 1401837772 ^ protectionSeed & var7);
                  int var47 = MioType1030.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
                     Color.green, ((1792882869 + var7 >>> 15 | 1792882869 + var7 << 17) ^ var7 >>> 4) - protectionSeed
                  );
                  int var46 = var123;
                  int var45 = var116;
                  int var44 = var16;
                  int var43 = var15;
                  DrawContext var42 = var1;
                  var42.fill(var43, var44, var45, var46, var47);
               }
            }
         }

         label31: {
            if (m$$JVZZ25skn8aFXoXcgSykyDWtKNkliDwY0poVt3UI3Z8YEZryp7iEgfIKRlbVOnPcOvTY1Y2HIbEIifMZEZzgRdn9zNbAwj1Sc == 0) {
               TextFieldWidget var48 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
               String var49 = var48.getText();
               if (!var49.isEmpty()) {
                  int var51 = ((1969603985 + (protectionSeed ^ var7) ^ 42) >>> 10 | (1969603985 + (protectionSeed ^ var7) ^ 42) << 22) - (var7 << 18) ^ 43;
                  TextFieldWidget var50 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
                  var50.setEditableColor(var51);
                  break label31;
               }
            }

            byte var53 = -1;
            TextFieldWidget var52 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
            var52.setEditableColor(var53);
         }

         TextFieldWidget var54 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
         int var105 = ((ClickableWidget)var54).getX();
         int var55 = (-131229737 ^ var7 << 3) + 2825321 ^ var7;
         var105 += Integer.reverse(var55) - protectionSeed;
         TextFieldWidget var56 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
         int var10002 = ((ClickableWidget)var56).getY();
         TextFieldWidget var57 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
         int var117 = ((ClickableWidget)var57).getRight();
         TextFieldWidget var58 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
         int var124 = ((ClickableWidget)var58).getBottom();
         int var64 = (-1202428557 ^ var7 >>> 4) - 1401837772 ^ protectionSeed & var7;
         int var63 = var124;
         int var62 = var117;
         int var61 = var10002;
         int var60 = var105;
         DrawContext var59 = var1;
         var59.fill(var60, var61, var62, var63, var64);
         TextFieldWidget var65 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
         var105 = ((ClickableWidget)var65).getX() + (int)(15527000L ^ var7 >>> 8);
         TextFieldWidget var66 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
         var10002 = ((ClickableWidget)var66).getRight();
         TextFieldWidget var67 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
         var117 = ((ClickableWidget)var67).getBottom();
         byte var72 = -1;
         int var71 = var117;
         int var70 = var10002;
         int var69 = var105;
         DrawContext var68 = var1;
         var68.drawHorizontalLine(var69, var70, var71, var72);
         TextFieldWidget var73 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
         var105 = ((ClickableWidget)var73).getRight();
         TextFieldWidget var74 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
         var10002 = ((ClickableWidget)var74).getY();
         TextFieldWidget var75 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
         var117 = ((ClickableWidget)var75).getBottom();
         byte var80 = -1;
         int var79 = var117;
         int var78 = var10002;
         int var77 = var105;
         DrawContext var76 = var1;
         var76.drawVerticalLine(var77, var78, var79, var80);
         DrawContext var81 = var1;
         var81.createNewRootLayer();
         TextFieldWidget var82 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
         var105 = ((ClickableWidget)var82).getX() + ((-1361311060 + (~var7 & protectionSeed) ^ var7 >>> 3) - -1401837776);
         TextFieldWidget var83 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
         var10002 = ((ClickableWidget)var83).getRight();
         TextFieldWidget var84 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
         var117 = ((ClickableWidget)var84).getY();
         int var89 = (1323362288 ^ protectionSeed & var7) - (protectionSeed ^ var7) ^ (protectionSeed | var7);
         int var88 = var117;
         int var87 = var10002;
         int var86 = var105;
         DrawContext var85 = var1;
         var85.drawHorizontalLine(var86, var87, var88, var89);
         TextFieldWidget var90 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
         var105 = ((ClickableWidget)var90).getX() + ((1043337109 - (protectionSeed & ~var7) ^ ~var7) - (protectionSeed & var7));
         TextFieldWidget var91 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
         var10002 = ((ClickableWidget)var91).getY();
         TextFieldWidget var92 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
         var117 = ((ClickableWidget)var92).getBottom() + 1;
         int var97 = 73796433 - (-723282381 | var7) ^ var7 >>> 1;
         int var96 = var117;
         int var95 = var10002;
         int var94 = var105;
         DrawContext var93 = var1;
         var93.drawVerticalLine(var94, var95, var96, var97);
         var10002 = (int)var4;
         var117 = (int)var5;
         float var102 = var6;
         int var101 = var117;
         int var100 = var10002;
         DrawContext var99 = var1;
         TextFieldWidget var98 = m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
         ((ClickableWidget)var98).render(var99, var100, var101, var102);
         MatrixStack var103 = var3;
         var103.pop();
      }
   }

   public static boolean namesMatch(ItemStack var0, String var1, int var2) {
      String var11 = var1;
      String var10000 = var11.trim();
      Locale var13 = Locale.ROOT;
      String var12 = var10000;
      String var14 = var12.toLowerCase(var13);
      var1 = Formatting.strip(var14);
      if (var1 != null) {
         String var15 = var1;
         if (!var15.isEmpty()) {
            ItemStack var16 = var0;
            if (var16.isEmpty()) {
               return false;
            }

            ItemStack var17 = var0;
            Item var3 = var17.getItem();
            int var20 = ((-344062517 + (protectionSeed ^ var2) ^ 34) >>> 10 | (-344062517 + (protectionSeed ^ var2) ^ 34) << 22) - (var2 << 20) ^ 44145;
            String var19 = var1;
            ItemStack var18 = var0;
            if (testContent(var18, var19, var20)) {
               return true;
            }

            int var23 = (-1477318133 + (var2 & 3) ^ 0) - (var2 & 65536) ^ 16777216;
            String var22 = var1;
            ItemStack var21 = var0;
            if (testBundle(var21, var22, var23)) {
               return true;
            }

            ItemStack var24 = var0;
            Text var25 = var24.getName();
            String var4 = var25.getString();
            String var26 = var4;
            var10000 = var26.trim();
            Locale var28 = Locale.ROOT;
            String var27 = var10000;
            String var29 = var27.toLowerCase(var28);
            var4 = Formatting.strip(var29);
            MioType1537.MioContract1539 var5 = String::contains;
            String var30 = var1;
            if (var30.length()
               >= (
                  (
                        (((1067446357 ^ protectionSeed + var2) >>> 7 | (1067446357 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                           | (((1067446357 ^ protectionSeed + var2) >>> 7 | (1067446357 ^ protectionSeed + var2) << 25) ^ var2) << 29
                     )
                     ^ protectionSeed
               )) {
               String var32 = "\"";
               String var31 = var1;
               if (var31.startsWith(var32)) {
                  String var34 = "\"";
                  String var33 = var1;
                  if (var33.endsWith(var34)) {
                     String var35 = var1;
                     int var38 = var35.length() - 1;
                     byte var37 = 1;
                     String var36 = var1;
                     var1 = var36.substring(var37, var38);
                     var5 = String::equals;
                  }
               }
            }

            String var39 = var1;
            if (var39.length() >= ((1606415299 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2))) {
               String var41 = "/";
               String var40 = var1;
               if (var40.startsWith(var41)) {
                  String var43 = "/";
                  String var42 = var1;
                  if (var42.endsWith(var43)) {
                     String var44 = var1;
                     int var47 = var44.length() - 1;
                     byte var46 = 1;
                     String var45 = var1;
                     var1 = var45.substring(var46, var47);
                     var5 = (var0x, var1x) -> {
                        String var2x = var1x;
                        Pattern var10000x = Pattern.compile(var2x);
                        String var4x = var0x;
                        Pattern var3x = var10000x;
                        Matcher var5x = var3x.matcher(var4x);
                        return var5x.find();
                     };
                  }
               }
            }

            ComponentType var49 = DataComponentTypes.STORED_ENCHANTMENTS;
            ItemStack var48 = var0;
            ItemEnchantmentsComponent var6 = (ItemEnchantmentsComponent)((ComponentHolder)var48).get(var49);
            if (var6 != null) {
               ItemEnchantmentsComponent var50 = var6;
               Set var51 = var50.getEnchantmentEntries();
               Iterator var7 = var51.iterator();

               while (true) {
                  Iterator var52 = var7;
                  if (!var52.hasNext()) {
                     break;
                  }

                  Iterator var53 = var7;
                  Entry var8 = (Entry)var53.next();
                  int var57 = 175407105 - (-723282381 | var2) ^ var2 >>> 1;
                  Entry var56 = var8;
                  String var55 = var1;
                  MioType1537.MioContract1539 var54 = var5;
                  if (testEnchant(var54, var55, var56, var57)) {
                     return true;
                  }
               }
            }

            ItemStack var58 = var0;
            if (var58.hasEnchantments()) {
               ItemStack var59 = var0;
               ItemEnchantmentsComponent var60 = var59.getEnchantments();
               Set var61 = var60.getEnchantmentEntries();
               Iterator var95 = var61.iterator();

               while (true) {
                  Iterator var62 = var95;
                  if (!var62.hasNext()) {
                     break;
                  }

                  Iterator var63 = var95;
                  Entry var97 = (Entry)var63.next();
                  int var67 = (
                        (((-69359478 ^ protectionSeed + var2) >>> 7 | (-69359478 ^ protectionSeed + var2) << 25) ^ var2) >>> 3
                           | (((-69359478 ^ protectionSeed + var2) >>> 7 | (-69359478 ^ protectionSeed + var2) << 25) ^ var2) << 29
                     )
                     ^ protectionSeed;
                  Entry var66 = var97;
                  String var65 = var1;
                  MioType1537.MioContract1539 var64 = var5;
                  if (testEnchant(var64, var65, var66, var67)) {
                     return true;
                  }
               }
            }

            Item var68 = var3;
            String var10001 = var68.getTranslationKey();
            Object[] var70 = new Object[0];
            String var69 = var10001;
            var10001 = I18n.translate(var69, var70);
            Locale var72 = Locale.ROOT;
            String var71 = var10001;
            var10001 = var71.toLowerCase(var72);
            String var75 = var1;
            String var74 = var10001;
            MioType1537.MioContract1539 var73 = var5;
            if (var73.test(var74, var75)) {
               return true;
            }

            ComponentType var77 = DataComponentTypes.POTION_CONTENTS;
            ItemStack var76 = var0;
            PotionContentsComponent var96 = (PotionContentsComponent)((ComponentHolder)var76).get(var77);
            if (var96 != null) {
               PotionContentsComponent var78 = var96;
               Iterable var79 = var78.getEffects();
               Iterator var98 = var79.iterator();

               while (true) {
                  Iterator var80 = var98;
                  if (!var80.hasNext()) {
                     break;
                  }

                  Iterator var81 = var98;
                  StatusEffectInstance var9 = (StatusEffectInstance)var81.next();
                  StatusEffectInstance var82 = var9;
                  var10000 = var82.getTranslationKey();
                  Object[] var84 = new Object[0];
                  String var83 = var10000;
                  String var10 = I18n.translate(var83, var84);
                  Locale var86 = Locale.ROOT;
                  String var85 = var10;
                  var10001 = var85.toLowerCase(var86);
                  String var89 = var1;
                  String var88 = var10001;
                  MioType1537.MioContract1539 var87 = var5;
                  if (var87.test(var88, var89)) {
                     return true;
                  }
               }
            }

            String var92 = var1;
            String var91 = var4;
            MioType1537.MioContract1539 var90 = var5;
            if (var90.test(var91, var92)) {
               return true;
            }

            return false;
         }
      }

      return true;
   }

   private static boolean testEnchant(MioType1537.MioContract1539 var0, String var1, Entry var2, int var3) {
      if (var2 == null) {
         return false;
      }

      Entry var6 = var2;
      RegistryEntry var10000 = (RegistryEntry)var6.getKey();
      Entry var7 = var2;
      int var9 = var7.getIntValue();
      RegistryEntry var8 = var10000;
      MutableText var4 = (MutableText)Enchantment.getName(var8, var9);
      MutableText var10 = var4;
      String var20 = var10.toString();
      Locale var12 = Locale.ROOT;
      String var11 = var20;
      String var5 = var11.toLowerCase(var12);
      String var10001 = recoveredText$0();
      String var15 = "";
      String var14 = var10001;
      String var13 = var5;
      var5 = var13.replaceAll(var14, var15);
      String var18 = var1;
      String var17 = var5;
      MioType1537.MioContract1539 var16 = var0;
      return var16.test(var17, var18);
   }

   public static boolean isFull(ItemStack var0, String var1, int var2) {
      MioType0042 var7 = ((ChestSearchBarModule)NativeBridge.module(ChestSearchBarModule.class)).m$$szyW0wCuvXvPMuGkfX4GNonnG894ewfzrhqQveyDHmMj2zJ9low0Ag7SyLKcm73Go1oI3iOq9WUsdVwlH6EmeFhm5esa8VM22;
      Boolean var8 = (Boolean)var7.getValue();
      if (!var8) {
         return false;
      }

      String var9 = var1;
      String var10000 = var9.trim();
      Locale var11 = Locale.ROOT;
      String var10 = var10000;
      String var12 = var10.toLowerCase(var11);
      var1 = Formatting.strip(var12);
      if (var1 != null) {
         String var13 = var1;
         if (!var13.isEmpty()) {
            ItemStack var14 = var0;
            if (var14.isEmpty()) {
               return false;
            }

            ItemStack var15 = var0;
            Item var3 = var15.getItem();
            Item var16 = var3;
            var10000 = var16.getTranslationKey();
            String var18 = recoveredText$1();
            String var17 = var10000;
            if (!var17.contains(var18)) {
               return false;
            }

            ComponentType var20 = DataComponentTypes.CONTAINER;
            ItemStack var19 = var0;
            ContainerComponent var4 = (ContainerComponent)((ComponentHolder)var19).get(var20);
            if (var4 == null) {
               return false;
            }

            ContainerComponent var21 = var4;
            Stream var22 = var21.stream();
            List var23 = var22.toList();
            if (var23.size() != ((2128870947 ^ protectionSeed & var2) - (protectionSeed ^ var2) ^ (protectionSeed | var2))) {
               return false;
            }

            ContainerComponent var24 = var4;
            Stream var25 = var24.stream();
            List var26 = var25.toList();
            Iterator var5 = var26.iterator();

            ItemStack var29;
            String var30;
            int var31;
            do {
               Iterator var27 = var5;
               if (!var27.hasNext()) {
                  return true;
               }

               Iterator var28 = var5;
               ItemStack var6 = (ItemStack)var28.next();
               var31 = ((718623272 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (718623272 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ 723282397;
               var30 = var1;
               var29 = var6;
            } while (namesMatch(var29, var30, var31));

            return false;
         }
      }

      return false;
   }

   private static boolean testContent(ItemStack var0, String var1, int var2) {
      ComponentType var7 = DataComponentTypes.CONTAINER;
      ItemStack var6 = var0;
      ContainerComponent var3 = (ContainerComponent)((ComponentHolder)var6).get(var7);
      if (var3 != null) {
         ContainerComponent var8 = var3;
         Iterable var9 = var8.iterateNonEmpty();
         Iterator var4 = var9.iterator();

         while (true) {
            Iterator var10 = var4;
            if (!var10.hasNext()) {
               break;
            }

            Iterator var11 = var4;
            ItemStack var5 = (ItemStack)var11.next();
            int var12 = (-166676295 ^ var2 << 3) + 2825321 ^ var2;
            int var15 = Integer.reverse(var12) - protectionSeed;
            String var14 = var1;
            ItemStack var13 = var5;
            if (namesMatch(var13, var14, var15)) {
               return true;
            }
         }
      }

      return false;
   }

   private static boolean testBundle(ItemStack var0, String var1, int var2) {
      ComponentType var7 = DataComponentTypes.BUNDLE_CONTENTS;
      ItemStack var6 = var0;
      BundleContentsComponent var3 = (BundleContentsComponent)((ComponentHolder)var6).get(var7);
      if (var3 != null) {
         BundleContentsComponent var8 = var3;
         Iterable var9 = var8.iterateCopy();
         Iterator var4 = var9.iterator();

         while (true) {
            Iterator var10 = var4;
            if (!var10.hasNext()) {
               break;
            }

            Iterator var11 = var4;
            ItemStack var5 = (ItemStack)var11.next();
            int var14 = ((-336907368 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (-336907368 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ 723282397;
            String var13 = var1;
            ItemStack var12 = var5;
            if (namesMatch(var12, var13, var14)) {
               return true;
            }
         }
      }

      return false;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      g[0] = "6\u000f\u001cm\u0001n6\u000f\u000b1\ra,D\u000b/\rt+5Qq[1";
      g[1] = "^n@\u001b-SUaQTJKQ}W\u0018oZ";
      g[2] = "R4l01AL<v\u007fV@]'{%pF";
      g[3] = "\f_{\u0006\u007fz\u0007PjI\u001et\f[n\u0013";
      g[4] = "\u0016EHD?n\u0018L\u000fL8uUMB\r%X/h$XgNO\u00184E53Bu\u0001s\u0005q\u0002\u0016\u0004B3K*\u0015$je3\u000fP+X\u001bv\f\u0014\bX\u0000L7g\u0004S%T\u0010W\u0015K\u0015G\u0017E\u000f`\u001ekKc!C\u0003F\u001fZ\u000bH4J\u0019\u0014\u0001Fd[\"F<K\u0002i8P.z/F2V(k\u001a";
      g[5] = "`6cc2\"`6t?>-z}t!>8}\f&zfr";
      g[6] = "RAGd\"?YNV+_'JI_b";
      g[7] = int.class;
      h[7] = "java/lang/Integer";
      g[8] = boolean.class;
      h[8] = "java/lang/Boolean";
      g[9] = "X{\u001e\u0015 {X{\tI,tB0\tW,aEAS\b~#";
      g[10] = "z6ONqkz6X\u0012}d`}X\f}qg\f\tU*3";
      g[11] = "\u007f<\b@Dcq5OHCx<4\u0002\t^UF\u0011d\\\u001cC&atAN>+\fAw~|koDFHFCldn\u001e>f)k\\`{emH\\{A^\u001eDW^Yy.UOnJ~<Odef\"\u001aaGxKv#KLOGpmAB\u001fVK?|OydQ)n~TK[/hoa(\u007f}\u0002_Tcf\u001dv`WFB+sc{>'\btZLZk\bBZd[u;Bygz&=dDlNJ*N\u001et|q>`JAxd\u0013N@\\9`\u0017R\u0018\u001ey -v\u001fz|W)U\u001fj@a;R@HjP\u0015Gx\u001fAKl\u0011H^it cw";
      g[12] = "NX'h\u0012YNX04\u001eVT\u00130*\u001eCSbjuO\u0004";
      g[13] = ";\nFJ\u0011O%\u0002\\\u0005l_%";
      g[14] = "\u0004I3S\u0012p\u0004I$\u000f\u001e\u007f\u001e\u0002$\u0011\u001ej\u0019svEK-";
      g[15] = "\u001eO+c$<\u001eO<?(3\u0004\u0004<!(&\u0003un}~a";
      g[16] = "\n]m@OF\u007f}fO^\t\u001esmDZSj";
      g[17] = ">7rjtN>7e6xA$|e(xT#\r7s \u0015";
      g[18] = "}OGjb}}OP6nrg\u0004P(ng`u\u0002v;";
      g[19] = "\u0007\u0004\u0001)\f\u007f\u0003\u0019\u00018\u0011\u007f@\u0016N/\u0016c\u001a\u0019Cr\rt\u0004\u0015L(\u00118!\u0012E9\u0001b\\9A(/w\u001eTj2\u0016d\u0017";
      g[20] = "R\u0016ys\u0018?R\u0016n/\u00140H]n1\u0014%O,<oLe";
      g[21] = "%MleMy;Ev*/c,Mva";
      g[22] = "d8\u00004\btz0\u001a{Tdi<\u000e{v`z-\u0013'H";
      g[23] = "yu~Zh\u001erzo\u0015\u0005\u001arf[^7\u0007vzk^";
      g[24] = "{L}])peDg\u0012u`vHs\u0012JdeNcYu";
      g[25] = "\u0011\"&q<\u0003\u0011\"1-0\f\u000bi130\u0019\f\u0018cgi]";
      g[26] = "~\u0015\u001a/\u000bz~\u0015\rs\u0007ud^\rm\u0007`c/X9^#";
      g[27] = "\u0004W\u001at\u0002?\u0004W\r(\u000e0\u001e\u001c\r6\u000e%\u0019m[hZf";
      g[28] = "\"\r+pQ<.\u001a6=Z>b\u00040?S8>F>.^s\n\t=,^>\u0000\u0007>:R/";
      g[29] = " q;_vL.x|WqWcy1\u0016Z`:Qp^T\u0015\u0002yP\u0001sd\"pDTQ\u001b{SqYfr?#bF*M/g}dVf\u0003rsu]l\u000f#`X]l\u0015PrX~p>uAu^t\bc|\nRj\u001cv~sU\u0014\u007fs}d)z9D_^xEyA\"\u007fSF\u0019-P\u007f^";
      g[30] = long.class;
      h[30] = "java/lang/Long";
      g[31] = "\u0019pl\u000bh\u0006\u0015gqFc\u0004YsyG|\u000e\u0014;yUgI\u0012c}KzI2c}Kz";
      g[32] = void.class;
      h[32] = "java/lang/Void";
      g[33] = "q\u001a\u0007\u0019uQo\u0012\u001dV(Pi\u001e\u0010\u0015uwo\t\u0014\u00196";
      g[34] = "y\u0000\r;Z>g\b\u0017t8\"`\u0015";
      g[35] = "\t>\u000fj\ru\u00021\u001e%av\f3\u001cjM";
      g[36] = "\u0019)?^6\f\u0019)(\u0002:\u0003\u0003b(\u001c:\u0016\u0004\u0013rBc]";
      g[37] = "\u0016:#L<4\u00183dD;/U2)\u0005e\f5\u0005y{f:>54VfbImeJ\u0019!\u0011/Yo\u00034H\u001aEf\u001d+\t8~o&2\u0002\u0012AB<\u0016!/fT\u000f5C7=Ra3?3?p4\u000e\u000f\u000bK\u0015\u001404<iQ\u0013i!\fUd\r\u000b2\u00074g\u001c\u00104g;F$#\u00160jh1";
      g[38] = "}B\u0003[.A}B\u0014\u0007\"Ng\t\u0014\u0019\"[`xFBp\u001d";
      g[39] = "ktT{f~ktC'jqq?C9jdvN\u0013a9";
      g[40] = "\u0006,v\u0010\"|\b%1\u0018%gE$|Y\nCXx\u001a;#q9q\u00168{p\u0005\u001e!\u0015% \u001ep,1\u001cp'%://\u007f^!\u0013K1]\u0005%<\u0005\u007fG(&:\u000f~% & \u0019%x#\u0004\u0016/%fS|)\u001a\u0001&\b\u0002o-~#\u001a\u001ao7\bcS\b7<\u0019`3=5>.'\\%`+\u0013";
      g[41] = "T)rc\b6T)e?\u00049Nbe!\u0004,I\u00135~W";
      g[42] = float.class;
      h[42] = "java/lang/Float";
      g[43] = "\u0015\u0003\ffw\u001a\u001e\f\u001d)\u0010\u0018\u000b\u0007\u001db+";
      g[44] = "y@>84Iy@)d8Fc\u000b)z8Sdzx%n\u0011";
      g[45] = ".J\u001a\u0002\u0002:.J\r^\u000e54\u0001\r@\u000e 3pZ\u001aZ";
      g[46] = "\u0013xVsw@\u0013xA/{O\t3A1{Z\u000eB\u0013j*\u001a";
      g[47] = "\u0000\\]A^Z\u0000\\J\u001dRU\u001a\u0017J\u0003R@\u001df\u001dZ\u000b\u0004";
      g[48] = "92\u001eX-L+0\u0011DSH>2\u0016^>WW!\u001cO:C,4\u0018Th-7q\u001fL:\u0015i'\u000fES";
      g[49] = "e7Vrb\u0012..\u0006uS\u000415\u0015\u0014i^ )R~+Y\"{i";
      g[50] = "q|X||\u00123`@\u007f\u0006\u001b+rAAg\n-\u001e\u0006|d\u00147zD`|\u0017M \u0007!j\u0011)aX{}v";
      g[51] = "nj\u00012_@\"/\nbb\u00013-G[XA\":\u00001\u001aF h;a^\u00012mQ#Y\u0003`V\u0005f]\u001192D9\u0007\u0006^";
      g[52] = "v\u0007\u0015Ho\ri\u0010\u0004\n_\u0003a\u0010\u001fQ310RC\f`f1\u0006ODaYl\u0001OT_";
      g[53] = ".P\u0006RH\r$\u001d\u0004])f\t\u00148jH_\"\u000fTa\u0014\r3,6\u007f\u0016m\u0014\u000b\r@L\fp,\u000eIX\f\u0014,S[`o<29\u0006Vm\u0004!\u0000PTP\u000fR\u0003\u0007gY\u0003\u000b&AeN\u0014\u00034gqO\u0012<XqmQ\rS\u000bA[Zq/\u000efyr#U8`i_\u0007+\u0019\u0002iD- );M\u0005)]WAU\f+Wi\u0006C\u0004?RV[D\u0004/l";
      g[54] = "I!VUn)I'\u001dX\u001c&\tW\u0012LxGN\"VXzy\u001e)\u0005Q\u001c{\u0010{\rRx9\fc\u000e(!-BkQ\u0017|*B{o\u0016!x\u001e~\u000bW~\"\t\u0019";
      g[55] = "[I)EQ\u0010\rL\"Ko\u0013ZV[\u0016\u001e|\r\u0016d\u0017T\u0016O\u0011fEo";
      g[56] = "X@P3\nE\bK\u0003:l\u001e\t\u0007\t$\u0000,YKWrP{Z\u000bW8\u0007G^E\txlAX\u0007\u0005x\u0006\u0003_\u0005WC";
      g[57] = "\u0015\u0018 \u0019\u0005hW\u00048\u001a\u007fvD\u0002&\u0012\u0014a`\u001e&{CnK\u00188\u001f\u0001rS\u001bBG\u001dnK\u0000&\u0005\u0001vHz~\u0019\u001dnS\u001e<\u0005\u0005m)";
      g[58] = "r+~\n3%s+=\b\n67\u007f5Xv01\u0012vC51zb=Ze6K";
      g[59] = "I\u000bw\u000bK\u0014M\u00141\u00166\nH\u001f1\u0010J\fNrr\u000b\t\r\u0005\u00029\u0012Y\n4";
      g[60] = "o\u001d\n\u0000)\u0017-\u0001\u0012\u0003S\u0012(2\r\u001a/\u0002SAU]?\u00147\u0000\n\u0007(s";
      g[61] = "*S]\u001b}\u0000*U\u0016\u0016\u000f\u0012|\u0010\u0018-h\bm\u0006\u0002\u001a\u000fR*R\u0014\u00001\u0002!\u0001\u001df3\fs\t\u001e\u0002q\u0010k\nd[e^cU[\u0006b^skZ[0\u0002v\u000f\u001b\u0004j\u0015\u0011";
      g[62] = "\u001f\u0003s\u0011R\u0016H\u0004w\u0012 N\u0005\u0017t\u0012\\H\u0003z7\t\u001fIH\n|\u0010ONy";
      g[63] = "\u0005\u000bH\bO\u001e\u001eNAL3\u0018\u0013\u000f\u0010U_*CJO\u000e\t}C\u0019@@\rB\u001e\u001e@P3@\u0014C\u0002\f\f\u001d\u0013C\u00122\u000e\u0017N\u0001N\rS\u0010N\u0011p\u000fYM\fMOR^M\u001cs\u0015\f\\\fB\u0018\bNQG~";
      g[64] = "4{Q!l;i6Cy\u001d=2]D<|':\u0006\u0004$\u007f#/bF8g U";
      g[65] = "~SgkyI<\u000b;e@HkI\u0001n$Zk5e;<K=_'<>\u0019\u0006";
      g[66] = "\u001c$Tdad\bn\br[q\u000e#\n~7CYe[!j\u0014\u0006a\u0005hg\u007f\u001b#\b#[";
      g[67] = ".W\u007f\u000fjI5\u0012vK\u0016O8S'Rz}o\u0012}\u0004**hEwG(\u00155BwW\u0016\u0017?\u001f5\u000b)J8\u001f%5+@e]y\nvGeMG\b|\u001a'\u0011xU{\u001a7/z_&Xk\u0010'X&HUJyZg\u0016>W;W,*";
      g[68] = "WHx*bUI\tc=\u0004\u000bZMr!h9\u0007\b-w\u0004\u000f\u000e\\()u\f\u000e\n~F9\u0004\u0007C,yd\u0003\u0007S\u0012y4\u0014[\\.9|\u0003\b1";
      g[69] = "\u001bqYR&FKz\n[@\u001dJ6\u0000E,/\u001az^\u001f\u007fx\u00172\u001d\u0019.\n\u001e!PD@";
      g[70] = "\u0010Q^bX\u0000\u000fFO h\u000e\u0007FT{\u0004<S\n\u0004&hW\bXVf\f\u0015\u0014@U\u001c";
      g[71] = "\u0016D\u001fq\u001dz\tS\u000e3-t\u0001S\u0015hAFU\u001fK?-,\u0006\u001f\u00071\u0012q\u0001\u001f\u0017\u000fH/\u0003^IdUm\u000e\u0015u";
      g[72] = "#\u001d~9jH#\u001b54\u0018@q@*?]OdN'D$\u001d!U!zt\u0016r\\GxzDz_#:f\\y%z.(T&\u001a')(D\u0018\u001bz{tA|Z%!c&";
      g[73] = "X\u0003Sn!LG\u0014B,\u0011BO\u0014Yw}p\u001eV\u0005*/'\u001f\u0002\tb/\u0018B\u0005\tr\u0011";
      g[74] = "]\u0005)NTNKNn_d[HHuH\bi\u0018\u000b)\u001fU>CTpN\u0003BN])Ad";
      g[75] = "p\ri\u0006\"eb\u000ff\u001a\\oy\u0014r\u00018i\u001eMh\u0002>~z\u000ft\u001a=\u0004p\ri\u0006\"eb\u000ff\u001a\\";
      g[76] = "`ca\u0006\u0015 gdwT)+d#qXE\u00194`*\u000e\u0016N0f \u0004\u0010<1fc\u0006)";
      g[77] = "YDm\u0007L\u001a\u0012]=\u0000}\n\tM\u0014\f\r\u0016`\bo^\u0011\r\u0004I0\u0004\u0006j";
      g[78] = "mwt?\u007f\u001d/kl<\u0005\u0005+ts]9\u001b3wl9{\u0007+t\u0016";
      g[79] = "iR\u0003d?.vE\u0012&\u000f ~E\t}c\u0012)\u0004R+3EhAQ s&s\u0004Xd\u000fxy\t\u001b$0%~\t\u000b\u001a2/#KW%o(#[ifc9hV\u0014'~\"x9\f$`4/R\u0011fm\u007f\u0013";
      g[80] = "\u0003]iP\u0005#\u0003[{_d<\u0010DxT\b\u000eD\u0007%\f[Y\u0002U`\\\u001d&\u0017U~\u000bd";
      g[81] = "\b\u0013fil\u0013\b\u0005d8R\r\u000f\u0012yn>?]^&7RT\u0000\f{s6\u0016\u001c\u0014x\t";
      g[82] = "-r2s+^}yazM\u0005|5kd!7.x79M^,vgd)\u001fs,p\u0003";
      g[83] = "\"\u0004rD\u0002\u0001t\u0001yJ<\u0002#\u001b\u0002\u001c@3'\u0003>\u0017<P$W1D\u0003\r#W!z";
      g[84] = "pIqFL1k\fx\u000207fM)\u001b\\\u00054\bq@\u0000Rn\u000f&\r\f9sM+F0";
      g[85] = "\u0011P\u000f$7\u0015\u001cK\txQ\u0011\u0017VW'=#G\u0011\u0006@m\u0016\u0018HM$/\n\u0000K7|3\u0016\u0018PS>/\u000e\u001b*";
      g[86] = "kB>g\u001b8kDuji*=\u0001{W\u000f=0\u0013afifl@n'T*)K>\u001aU42\u0018}~\u0017(*\u001b\u0007v\ngnDk \u000fl`z:pY$nEgwY4PD:%\u000514\u0005e\u007f\u0012V";
      g[87] = "K%\\u7qA*\u0012xYzK4C~5H\u001bu\u0013'Y#D*Ac=aX2B\u0019";
      g[88] = "\nC4\u0017`%H_,\u0014\u001a=Qe1\nw;}H-\u0018\u001a/\t\u0010<\fj}\u000b\u001f.u&#TC,\u0011d?L@V";
      g[89] = "\\of\u001f\u000fC\fd5\u0016i\u0018\r(?\b\u0005*_eg^i\u0017\u001d+?Q\u0012\u0017\u000b)no";
      g[90] = "+\u001b?\u007f|;&\u001c7t\u0018n$\u0004\u0017hc} \u001e=c\u0018c*\u0011'j\"n-\u0019,\u000e";
      g[91] = "|\u0019\u001ao\u0004bq\u001e\u0012d`9e?\u0014r$?w\u0016\u001er`d|\u0018\u0011d\u0004&`\u0000\u0012\u001e^e!\u0016\u0014z\u001f:{\u0001s";
      g[92] = "_VrOf\fR_+@\u0001\f^rvU}p_OjDsI\bHnG\u0001";
      g[93] = ",\ndk9C|\u00017b_\u0018}M=|3*/\u0000c'_B K1vc\u0002h\\b\u001b";
      g[94] = "\u000f\\6Eqj\r\u001fcE\u0001+\u0006HlS}<\u0011'7\u0014}=PMu\u0013\u007fokB3Gpm\u0000_qJ;Q";
      g[95] = "J^oAyT\u001dYkB\u000b\u0016MU\u007f+6\u0007\u001cU,\u0014k\u0000\u001cE\u0012";
      g[96] = "j)n\n6Lu>\u007fH\u0006B}>d\u0013jp-\u007f8H<'-(4\u00068\u0018p/4\u0016\u0006";
      g[97] = "C\u000bd\u0013^J\u0001\u0017|\u0010$U\u0002\u0003}\r^O\u0019\u0006\u0006LN\u001e\rW9\u0011I\u001e\u001di;\u001b\u0014\\AVf\u001c\u0014L\u007fUd\u0013FT\u001b\u0017x\u000bE.";
      g[98] = "L\u0006{S\u0007\u0010\r\n8_6\u0013L3\"MY\u0016Z\u0003E\u001c\u000bM[\b!]T\u0017Lo";
      g[99] = "\u000f}\u0014\u00167\u0001\u0010j\u0005T\u0007\u000f\u0018j\u001e\u000fk=H+BT<jH|N\u001a9U\u0015{N\n\u0007";
      g[100] = "%\u0012\u0003GjI>W\n\u0003\u0016O3\u0016[\u001az}cS\u0004F&*c\u0000\u000b\u000f(\u0015>\u0007\u000b\u001f\u0016\u00174ZIC)J3ZY}+@n\u0018\u0005BvGn\b;@|\u001a,T\u0004\u001d{\u001a<j^Cy[b\u0001C\u0001t\u0010^";
      g[101] = "\u000e|r`iQ\u0017q1%VJ\u001fp c-]r3')$\u000eMn )40Od}kh\u000f\u0012c}{V";
      g[102] = "`W<dk-0\\om\rv1\u0010esaDc];,\r-aSisil>\t~\u0014";
      g[103] = "oN\u0006'L\u0001oHM*>\u00139\rC\u0010C\t8\u0012RZ\u0002Tm\u0006YdR_>\u000f?f\\\r6\f[$@\u00155v\u00020\u000e\u001djI_7\u000e\rTH\u0002eR\b0\t]?Eo";
      g[104] = "\n\u0002h\u0002As\u001cI/\u0013qf\u001fO4\u0004\u001dTO\u0002kZM\u0003K\neXHqJ\n&Zq";
      g[105] = "lxh3I4.dp03+,sp-H\u000f1fjQ\u000f22xp5M.*{\no\u000eo<}n.Q5+\u001a";
      g[106] = "$\u001d\u0014\u001e3N-\u000eYC]Yy\u0019\tB1k)ZT\u001el<%\\\u0004Ya\f+]\u0004H]";
      g[107] = "\u001d\rz q\n[WnYv\r_Uy5D]\u0012\n&i\u0013Y\u001a\u0004%`aX\u001aG'Y";
      g[108] = "4\u001a\u001a/lCq\u0018\u0010cV\u001f \u000bA5:-rI\u001emVFvNQ4h\u0016}\u001dXR";
      g[109] = "_\u007f:p+iQ~:a\u00178\u0012+-ek>\u0014Fn~(?_6%gx8n";
      g[110] = "Q@nG\u0017s\u0013\\vDm|\nDpL\fq\u0016\"cD\u001c~\u0003Yv@\u0007,m\u001c1\u001a\u0001p\t]n@\u0016\u0017";
      g[111] = "mo&^\u0012hw%m\u000bs~mr3^\u001arT|3N\u001e\u00144(h_\u0014puw2Hs";
      g[112] = "EH\u000f`\u0015z\u0005\u0000\u00183x)\u0017\u0004.p\u0002'\u001c\u0017u0\u001a$\u0018\u0002\u0011r\u0006<\u001bx";
      g[113] = "8\u0006\rX\b<fP\u001dQaj9_\u0003*_9gU\bN\u001ef=Bo";
      g[114] = "=n=M\\3\u007fr%N&3lj0SFW<fo]\u0018haaoM&";
      g[115] = "lGkdg3.[sg\u001d6+omo{4P\u001b49q04ZkcfW";
      g[116] = "|zF\u0014\u0014\u0007stI\\,\u000exwTB@<)5\n\u001f,WwiV_H\u0015kqU%F\fn5YHF\u0002+j4\u0019N\twqP[R\u0011t\u000b";
      g[117] = "*M\bC\u0011Y>\u0007TU+L8JVYG~o\f\u0007\u0006\u0010)0\bYO\u0017B-JT\u0004+";
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "enchantment";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "shulker_box";
   }

   static {
      String[] var27 = new String[]{
         "\u00b3\u00fd:\u001aX\u00db+B\u00c1",
         "\u0000=h\u00ae\u00bdQ\u00c3\u00bc&L\u0092",
         "\u00dd\u0012\u00d9\u00ee\u0089S}\u00cf\u00b0a6\u0015b\u000e\u00c8C\u009a\u0002\u0019\u00ce\u00e5z8\u0000\u00eb\f\u00ee\u00f2\u00db\u00bdc\u00ae\u00ee{\u00fc\u00af$\u009b\u00deJ_\u00d4ux[(\u00efd\u000bN\u00f2\u00ea\u007f\u008c",
         "\u00bcI=\u00e2\u00c9W\u0000$\u009f*N"
      };
      a = var27;
      String[] var28 = new String[4];
      b = var28;
      long[] var29 = new long[]{
         -5516902226484227433L,
         -1312232293902953544L,
         -582095943625871706L,
         2557590626264487113L,
         -2868721763132653611L,
         5071955665750677504L,
         -3050797664802386125L,
         -1677485964098518984L,
         -2354015709161500119L,
         2843573007446289258L,
         1758826400025890748L,
         5652924598564026906L,
         3850579462154102481L,
         -7817526306707897529L,
         -2788679927719794708L,
         6926046033039013512L,
         1394640995109431289L,
         7816740974237316140L,
         2686173639164888603L,
         -8496095996155876890L,
         6920322586449421531L,
         -4656448281924593026L,
         -3414091435112243491L,
         -8338352909439724274L,
         3795761071765004840L,
         -803316584098705361L,
         -3163328541722184462L,
         -6534829149489215540L,
         7159458579875501598L,
         1028384840199686660L,
         -2741888879610709679L,
         5146810850130148135L,
         7320150389060492867L,
         7574921004798386021L,
         5317000762678157790L,
         -1437006193589374700L,
         -535448798652298472L,
         4798518592561562611L,
         2625393478489837816L,
         278855503066049516L,
         3165640898272817135L,
         -6762513013151719398L,
         4434828352397463548L,
         4447211185917797470L,
         5112629933966178268L,
         5043441156370381071L,
         -1997167888564504425L,
         -2715044790396830760L,
         -8660783789939160587L,
         -5783810661998456571L,
         -1965352828647218807L,
         -6293433528869972777L,
         3898961862310039052L,
         -8797516459425509530L,
         -8317435236674371934L,
         -3356616019993847070L,
         -2621394705397976796L,
         -450115391145847881L,
         -4518697418858049707L,
         5324366458943134504L,
         2930961490350558651L,
         6725858607709376854L,
         -4747937780684254280L,
         -77662794091656716L,
         -8057370295260113377L,
         -6110043930720020911L,
         -8656654892170977310L,
         -4890727964442338253L,
         8186626351526928651L,
         -4544425540673506104L,
         5304292349955600194L,
         2191134268111293621L,
         -8489163722775460709L,
         195809360501801886L,
         -5215274839080259633L,
         -4223298216705564760L,
         4403263716358943982L,
         7630031173893200726L,
         -6964932666616478066L,
         -622715384749394026L
      };
      c = var29;
      Integer[] var30 = new Integer[80];
      d = var30;
      long[] var31 = new long[]{3650165391852452699L, 4642561423749167788L};
      e = var31;
      Long[] var32 = new Long[2];
      f = var32;
      Object[] var33 = new Object[]{
         "6\u000f\u001cm\u0001n6\u000f\u000b1\ra,D\u000b/\rt+5Qq[1",
         "^n@\u001b-SUaQTJKQ}W\u0018oZ",
         "R4l01AL<v\u007fV@]'{%pF",
         "\f_{\u0006\u007fz\u0007PjI\u001et\f[n\u0013",
         "\u0016EHD?n\u0018L\u000fL8uUMB\r%X/h$XgNO\u00184E53Bu\u0001s\u0005q\u0002\u0016\u0004B3K*\u0015$je3\u000fP+X\u001bv\f\u0014\bX\u0000L7g\u0004S%T\u0010W\u0015K\u0015G\u0017E\u000f`\u001ekKc!C\u0003F\u001fZ\u000bH4J\u0019\u0014\u0001Fd[\"F<K\u0002i8P.z/F2V(k\u001a",
         "`6cc2\"`6t?>-z}t!>8}\f&zfr",
         "RAGd\"?YNV+_'JI_b",
         int.class,
         boolean.class,
         "X{\u001e\u0015 {X{\tI,tB0\tW,aEAS\b~#",
         "z6ONqkz6X\u0012}d`}X\f}qg\f\tU*3",
         "\u007f<\b@Dcq5OHCx<4\u0002\t^UF\u0011d\\\u001cC&atAN>+\fAw~|koDFHFCldn\u001e>f)k\\`{emH\\{A^\u001eDW^Yy.UOnJ~<Odef\"\u001aaGxKv#KLOGpmAB\u001fVK?|OydQ)n~TK[/hoa(\u007f}\u0002_Tcf\u001dv`WFB+sc{>'\btZLZk\bBZd[u;Bygz&=dDlNJ*N\u001et|q>`JAxd\u0013N@\\9`\u0017R\u0018\u001ey -v\u001fz|W)U\u001fj@a;R@HjP\u0015Gx\u001fAKl\u0011H^it cw",
         "NX'h\u0012YNX04\u001eVT\u00130*\u001eCSbjuO\u0004",
         ";\nFJ\u0011O%\u0002\\\u0005l_%",
         "\u0004I3S\u0012p\u0004I$\u000f\u001e\u007f\u001e\u0002$\u0011\u001ej\u0019svEK-",
         "\u001eO+c$<\u001eO<?(3\u0004\u0004<!(&\u0003un}~a",
         "\n]m@OF\u007f}fO^\t\u001esmDZSj",
         ">7rjtN>7e6xA$|e(xT#\r7s \u0015",
         "}OGjb}}OP6nrg\u0004P(ng`u\u0002v;",
         "\u0007\u0004\u0001)\f\u007f\u0003\u0019\u00018\u0011\u007f@\u0016N/\u0016c\u001a\u0019Cr\rt\u0004\u0015L(\u00118!\u0012E9\u0001b\\9A(/w\u001eTj2\u0016d\u0017",
         "R\u0016ys\u0018?R\u0016n/\u00140H]n1\u0014%O,<oLe",
         "%MleMy;Ev*/c,Mva",
         "d8\u00004\btz0\u001a{Tdi<\u000e{v`z-\u0013'H",
         "yu~Zh\u001erzo\u0015\u0005\u001arf[^7\u0007vzk^",
         "{L}])peDg\u0012u`vHs\u0012JdeNcYu",
         "\u0011\"&q<\u0003\u0011\"1-0\f\u000bi130\u0019\f\u0018cgi]",
         "~\u0015\u001a/\u000bz~\u0015\rs\u0007ud^\rm\u0007`c/X9^#",
         "\u0004W\u001at\u0002?\u0004W\r(\u000e0\u001e\u001c\r6\u000e%\u0019m[hZf",
         "\"\r+pQ<.\u001a6=Z>b\u00040?S8>F>.^s\n\t=,^>\u0000\u0007>:R/",
         " q;_vL.x|WqWcy1\u0016Z`:Qp^T\u0015\u0002yP\u0001sd\"pDTQ\u001b{SqYfr?#bF*M/g}dVf\u0003rsu]l\u000f#`X]l\u0015PrX~p>uAu^t\bc|\nRj\u001cv~sU\u0014\u007fs}d)z9D_^xEyA\"\u007fSF\u0019-P\u007f^",
         long.class,
         "\u0019pl\u000bh\u0006\u0015gqFc\u0004YsyG|\u000e\u0014;yUgI\u0012c}KzI2c}Kz",
         void.class,
         "q\u001a\u0007\u0019uQo\u0012\u001dV(Pi\u001e\u0010\u0015uwo\t\u0014\u00196",
         "y\u0000\r;Z>g\b\u0017t8\"`\u0015",
         "\t>\u000fj\ru\u00021\u001e%av\f3\u001cjM",
         "\u0019)?^6\f\u0019)(\u0002:\u0003\u0003b(\u001c:\u0016\u0004\u0013rBc]",
         "\u0016:#L<4\u00183dD;/U2)\u0005e\f5\u0005y{f:>54VfbImeJ\u0019!\u0011/Yo\u00034H\u001aEf\u001d+\t8~o&2\u0002\u0012AB<\u0016!/fT\u000f5C7=Ra3?3?p4\u000e\u000f\u000bK\u0015\u001404<iQ\u0013i!\fUd\r\u000b2\u00074g\u001c\u00104g;F$#\u00160jh1",
         "}B\u0003[.A}B\u0014\u0007\"Ng\t\u0014\u0019\"[`xFBp\u001d",
         "ktT{f~ktC'jqq?C9jdvN\u0013a9",
         "\u0006,v\u0010\"|\b%1\u0018%gE$|Y\nCXx\u001a;#q9q\u00168{p\u0005\u001e!\u0015% \u001ep,1\u001cp'%://\u007f^!\u0013K1]\u0005%<\u0005\u007fG(&:\u000f~% & \u0019%x#\u0004\u0016/%fS|)\u001a\u0001&\b\u0002o-~#\u001a\u001ao7\bcS\b7<\u0019`3=5>.'\\%`+\u0013",
         "T)rc\b6T)e?\u00049Nbe!\u0004,I\u00135~W",
         float.class,
         "\u0015\u0003\ffw\u001a\u001e\f\u001d)\u0010\u0018\u000b\u0007\u001db+",
         "y@>84Iy@)d8Fc\u000b)z8Sdzx%n\u0011",
         ".J\u001a\u0002\u0002:.J\r^\u000e54\u0001\r@\u000e 3pZ\u001aZ",
         "\u0013xVsw@\u0013xA/{O\t3A1{Z\u000eB\u0013j*\u001a",
         "\u0000\\]A^Z\u0000\\J\u001dRU\u001a\u0017J\u0003R@\u001df\u001dZ\u000b\u0004",
         "92\u001eX-L+0\u0011DSH>2\u0016^>WW!\u001cO:C,4\u0018Th-7q\u001fL:\u0015i'\u000fES",
         "e7Vrb\u0012..\u0006uS\u000415\u0015\u0014i^ )R~+Y\"{i",
         "q|X||\u00123`@\u007f\u0006\u001b+rAAg\n-\u001e\u0006|d\u00147zD`|\u0017M \u0007!j\u0011)aX{}v",
         "nj\u00012_@\"/\nbb\u00013-G[XA\":\u00001\u001aF h;a^\u00012mQ#Y\u0003`V\u0005f]\u001192D9\u0007\u0006^",
         "v\u0007\u0015Ho\ri\u0010\u0004\n_\u0003a\u0010\u001fQ310RC\f`f1\u0006ODaYl\u0001OT_",
         ".P\u0006RH\r$\u001d\u0004])f\t\u00148jH_\"\u000fTa\u0014\r3,6\u007f\u0016m\u0014\u000b\r@L\fp,\u000eIX\f\u0014,S[`o<29\u0006Vm\u0004!\u0000PTP\u000fR\u0003\u0007gY\u0003\u000b&AeN\u0014\u00034gqO\u0012<XqmQ\rS\u000bA[Zq/\u000efyr#U8`i_\u0007+\u0019\u0002iD- );M\u0005)]WAU\f+Wi\u0006C\u0004?RV[D\u0004/l",
         "I!VUn)I'\u001dX\u001c&\tW\u0012LxGN\"VXzy\u001e)\u0005Q\u001c{\u0010{\rRx9\fc\u000e(!-BkQ\u0017|*B{o\u0016!x\u001e~\u000bW~\"\t\u0019",
         "[I)EQ\u0010\rL\"Ko\u0013ZV[\u0016\u001e|\r\u0016d\u0017T\u0016O\u0011fEo",
         "X@P3\nE\bK\u0003:l\u001e\t\u0007\t$\u0000,YKWrP{Z\u000bW8\u0007G^E\txlAX\u0007\u0005x\u0006\u0003_\u0005WC",
         "\u0015\u0018 \u0019\u0005hW\u00048\u001a\u007fvD\u0002&\u0012\u0014a`\u001e&{CnK\u00188\u001f\u0001rS\u001bBG\u001dnK\u0000&\u0005\u0001vHz~\u0019\u001dnS\u001e<\u0005\u0005m)",
         "r+~\n3%s+=\b\n67\u007f5Xv01\u0012vC51zb=Ze6K",
         "I\u000bw\u000bK\u0014M\u00141\u00166\nH\u001f1\u0010J\fNrr\u000b\t\r\u0005\u00029\u0012Y\n4",
         "o\u001d\n\u0000)\u0017-\u0001\u0012\u0003S\u0012(2\r\u001a/\u0002SAU]?\u00147\u0000\n\u0007(s",
         "*S]\u001b}\u0000*U\u0016\u0016\u000f\u0012|\u0010\u0018-h\bm\u0006\u0002\u001a\u000fR*R\u0014\u00001\u0002!\u0001\u001df3\fs\t\u001e\u0002q\u0010k\nd[e^cU[\u0006b^skZ[0\u0002v\u000f\u001b\u0004j\u0015\u0011",
         "\u001f\u0003s\u0011R\u0016H\u0004w\u0012 N\u0005\u0017t\u0012\\H\u0003z7\t\u001fIH\n|\u0010ONy",
         "\u0005\u000bH\bO\u001e\u001eNAL3\u0018\u0013\u000f\u0010U_*CJO\u000e\t}C\u0019@@\rB\u001e\u001e@P3@\u0014C\u0002\f\f\u001d\u0013C\u00122\u000e\u0017N\u0001N\rS\u0010N\u0011p\u000fYM\fMOR^M\u001cs\u0015\f\\\fB\u0018\bNQG~",
         "4{Q!l;i6Cy\u001d=2]D<|':\u0006\u0004$\u007f#/bF8g U",
         "~SgkyI<\u000b;e@HkI\u0001n$Zk5e;<K=_'<>\u0019\u0006",
         "\u001c$Tdad\bn\br[q\u000e#\n~7CYe[!j\u0014\u0006a\u0005hg\u007f\u001b#\b#[",
         ".W\u007f\u000fjI5\u0012vK\u0016O8S'Rz}o\u0012}\u0004**hEwG(\u00155BwW\u0016\u0017?\u001f5\u000b)J8\u001f%5+@e]y\nvGeMG\b|\u001a'\u0011xU{\u001a7/z_&Xk\u0010'X&HUJyZg\u0016>W;W,*",
         "WHx*bUI\tc=\u0004\u000bZMr!h9\u0007\b-w\u0004\u000f\u000e\\()u\f\u000e\n~F9\u0004\u0007C,yd\u0003\u0007S\u0012y4\u0014[\\.9|\u0003\b1",
         "\u001bqYR&FKz\n[@\u001dJ6\u0000E,/\u001az^\u001f\u007fx\u00172\u001d\u0019.\n\u001e!PD@",
         "\u0010Q^bX\u0000\u000fFO h\u000e\u0007FT{\u0004<S\n\u0004&hW\bXVf\f\u0015\u0014@U\u001c",
         "\u0016D\u001fq\u001dz\tS\u000e3-t\u0001S\u0015hAFU\u001fK?-,\u0006\u001f\u00071\u0012q\u0001\u001f\u0017\u000fH/\u0003^IdUm\u000e\u0015u",
         "#\u001d~9jH#\u001b54\u0018@q@*?]OdN'D$\u001d!U!zt\u0016r\\GxzDz_#:f\\y%z.(T&\u001a')(D\u0018\u001bz{tA|Z%!c&",
         "X\u0003Sn!LG\u0014B,\u0011BO\u0014Yw}p\u001eV\u0005*/'\u001f\u0002\tb/\u0018B\u0005\tr\u0011",
         "]\u0005)NTNKNn_d[HHuH\bi\u0018\u000b)\u001fU>CTpN\u0003BN])Ad",
         "p\ri\u0006\"eb\u000ff\u001a\\oy\u0014r\u00018i\u001eMh\u0002>~z\u000ft\u001a=\u0004p\ri\u0006\"eb\u000ff\u001a\\",
         "`ca\u0006\u0015 gdwT)+d#qXE\u00194`*\u000e\u0016N0f \u0004\u0010<1fc\u0006)",
         "YDm\u0007L\u001a\u0012]=\u0000}\n\tM\u0014\f\r\u0016`\bo^\u0011\r\u0004I0\u0004\u0006j",
         "mwt?\u007f\u001d/kl<\u0005\u0005+ts]9\u001b3wl9{\u0007+t\u0016",
         "iR\u0003d?.vE\u0012&\u000f ~E\t}c\u0012)\u0004R+3EhAQ s&s\u0004Xd\u000fxy\t\u001b$0%~\t\u000b\u001a2/#KW%o(#[ifc9hV\u0014'~\"x9\f$`4/R\u0011fm\u007f\u0013",
         "\u0003]iP\u0005#\u0003[{_d<\u0010DxT\b\u000eD\u0007%\f[Y\u0002U`\\\u001d&\u0017U~\u000bd",
         "\b\u0013fil\u0013\b\u0005d8R\r\u000f\u0012yn>?]^&7RT\u0000\f{s6\u0016\u001c\u0014x\t",
         "-r2s+^}yazM\u0005|5kd!7.x79M^,vgd)\u001fs,p\u0003",
         "\"\u0004rD\u0002\u0001t\u0001yJ<\u0002#\u001b\u0002\u001c@3'\u0003>\u0017<P$W1D\u0003\r#W!z",
         "pIqFL1k\fx\u000207fM)\u001b\\\u00054\bq@\u0000Rn\u000f&\r\f9sM+F0",
         "\u0011P\u000f$7\u0015\u001cK\txQ\u0011\u0017VW'=#G\u0011\u0006@m\u0016\u0018HM$/\n\u0000K7|3\u0016\u0018PS>/\u000e\u001b*",
         "kB>g\u001b8kDuji*=\u0001{W\u000f=0\u0013afifl@n'T*)K>\u001aU42\u0018}~\u0017(*\u001b\u0007v\ngnDk \u000fl`z:pY$nEgwY4PD:%\u000514\u0005e\u007f\u0012V",
         "K%\\u7qA*\u0012xYzK4C~5H\u001bu\u0013'Y#D*Ac=aX2B\u0019",
         "\nC4\u0017`%H_,\u0014\u001a=Qe1\nw;}H-\u0018\u001a/\t\u0010<\fj}\u000b\u001f.u&#TC,\u0011d?L@V",
         "\\of\u001f\u000fC\fd5\u0016i\u0018\r(?\b\u0005*_eg^i\u0017\u001d+?Q\u0012\u0017\u000b)no",
         "+\u001b?\u007f|;&\u001c7t\u0018n$\u0004\u0017hc} \u001e=c\u0018c*\u0011'j\"n-\u0019,\u000e",
         "|\u0019\u001ao\u0004bq\u001e\u0012d`9e?\u0014r$?w\u0016\u001er`d|\u0018\u0011d\u0004&`\u0000\u0012\u001e^e!\u0016\u0014z\u001f:{\u0001s",
         "_VrOf\fR_+@\u0001\f^rvU}p_OjDsI\bHnG\u0001",
         ",\ndk9C|\u00017b_\u0018}M=|3*/\u0000c'_B K1vc\u0002h\\b\u001b",
         "\u000f\\6Eqj\r\u001fcE\u0001+\u0006HlS}<\u0011'7\u0014}=PMu\u0013\u007fokB3Gpm\u0000_qJ;Q",
         "J^oAyT\u001dYkB\u000b\u0016MU\u007f+6\u0007\u001cU,\u0014k\u0000\u001cE\u0012",
         "j)n\n6Lu>\u007fH\u0006B}>d\u0013jp-\u007f8H<'-(4\u00068\u0018p/4\u0016\u0006",
         "C\u000bd\u0013^J\u0001\u0017|\u0010$U\u0002\u0003}\r^O\u0019\u0006\u0006LN\u001e\rW9\u0011I\u001e\u001di;\u001b\u0014\\AVf\u001c\u0014L\u007fUd\u0013FT\u001b\u0017x\u000bE.",
         "L\u0006{S\u0007\u0010\r\n8_6\u0013L3\"MY\u0016Z\u0003E\u001c\u000bM[\b!]T\u0017Lo",
         "\u000f}\u0014\u00167\u0001\u0010j\u0005T\u0007\u000f\u0018j\u001e\u000fk=H+BT<jH|N\u001a9U\u0015{N\n\u0007",
         "%\u0012\u0003GjI>W\n\u0003\u0016O3\u0016[\u001az}cS\u0004F&*c\u0000\u000b\u000f(\u0015>\u0007\u000b\u001f\u0016\u00174ZIC)J3ZY}+@n\u0018\u0005BvGn\b;@|\u001a,T\u0004\u001d{\u001a<j^Cy[b\u0001C\u0001t\u0010^",
         "\u000e|r`iQ\u0017q1%VJ\u001fp c-]r3')$\u000eMn )40Od}kh\u000f\u0012c}{V",
         "`W<dk-0\\om\rv1\u0010esaDc];,\r-aSisil>\t~\u0014",
         "oN\u0006'L\u0001oHM*>\u00139\rC\u0010C\t8\u0012RZ\u0002Tm\u0006YdR_>\u000f?f\\\r6\f[$@\u00155v\u00020\u000e\u001djI_7\u000e\rTH\u0002eR\b0\t]?Eo",
         "\n\u0002h\u0002As\u001cI/\u0013qf\u001fO4\u0004\u001dTO\u0002kZM\u0003K\neXHqJ\n&Zq",
         "lxh3I4.dp03+,sp-H\u000f1fjQ\u000f22xp5M.*{\no\u000eo<}n.Q5+\u001a",
         "$\u001d\u0014\u001e3N-\u000eYC]Yy\u0019\tB1k)ZT\u001el<%\\\u0004Ya\f+]\u0004H]",
         "\u001d\rz q\n[WnYv\r_Uy5D]\u0012\n&i\u0013Y\u001a\u0004%`aX\u001aG'Y",
         "4\u001a\u001a/lCq\u0018\u0010cV\u001f \u000bA5:-rI\u001emVFvNQ4h\u0016}\u001dXR",
         "_\u007f:p+iQ~:a\u00178\u0012+-ek>\u0014Fn~(?_6%gx8n",
         "Q@nG\u0017s\u0013\\vDm|\nDpL\fq\u0016\"cD\u001c~\u0003Yv@\u0007,m\u001c1\u001a\u0001p\t]n@\u0016\u0017",
         "mo&^\u0012hw%m\u000bs~mr3^\u001arT|3N\u001e\u00144(h_\u0014puw2Hs",
         "EH\u000f`\u0015z\u0005\u0000\u00183x)\u0017\u0004.p\u0002'\u001c\u0017u0\u001a$\u0018\u0002\u0011r\u0006<\u001bx",
         "8\u0006\rX\b<fP\u001dQaj9_\u0003*_9gU\bN\u001ef=Bo",
         "=n=M\\3\u007fr%N&3lj0SFW<fo]\u0018haaoM&",
         "lGkdg3.[sg\u001d6+omo{4P\u001b49q04ZkcfW",
         "|zF\u0014\u0014\u0007stI\\,\u000exwTB@<)5\n\u001f,WwiV_H\u0015kqU%F\fn5YHF\u0002+j4\u0019N\twqP[R\u0011t\u000b",
         "*M\bC\u0011Y>\u0007TU+L8JVYG~o\f\u0007\u0006\u0010)0\bYO\u0017B-JT\u0004+"
      };
      g = var33;
      String[] var34 = new String[118];
      var34[7] = "java/lang/Integer";
      var34[8] = "java/lang/Boolean";
      var34[30] = "java/lang/Long";
      var34[32] = "java/lang/Void";
      var34[42] = "java/lang/Float";
      h = var34;
      FabricLoader var10000 = FabricLoader.getInstance();
      String var26 = "replaymod";
      FabricLoader var25 = var10000;
      m$$HySSV8EgBfjtdUL3D1cvtU7Pe5eAxFfoez3C1ez2Olroz4JW8eWRaR0J7dJLnwK4n81f0pC1Mg6Gm1LNd7M8jFRdGiodFOv7T = var25.isModLoaded(var26);
   }

   private interface MioContract1539 extends BiPredicate<String, String> {
   }

   public static class MioType1538 implements AfterInit {
      private static final String a = "com.replaymod.lib.de.johni0702.minecraft.gui.container";

      @Override
      public void afterInit(MinecraftClient var1, Screen var2, int var3, int var4) {
         ChestSearchBarModule var8 = (ChestSearchBarModule)NativeBridge.module(ChestSearchBarModule.class);
         if (!var8.isToggled()) {
            MioType1537.m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6 = null;
         } else {
            if (MioType1537.m$$HySSV8EgBfjtdUL3D1cvtU7Pe5eAxFfoez3C1ez2Olroz4JW8eWRaR0J7dJLnwK4n81f0pC1Mg6Gm1LNd7M8jFRdGiodFOv7T) {
               Class var9 = var2.getClass();
               String var10000 = var9.getPackageName();
               String var11 = a;
               String var10 = var10000;
               if (var10.startsWith(var11)) {
                  return;
               }
            }

            if (!(var2 instanceof GenericContainerScreen) && !(var2 instanceof ShulkerBoxScreen) && !(var2 instanceof HopperScreen)) {
               MioType1537.m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6 = null;
            } else {
               MinecraftClient var5 = MinecraftClient.getInstance();
               HandledScreen var6 = (HandledScreen)var2;
               MioContract1970 var7 = (MioContract1970)var6;
               TextRenderer var10002 = var5.textRenderer;
               int var10003 = var7.getX() + 77;
               int var10004 = var7.getY() + 4;
               String var12 = "";
               MioType1537.m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6 = new TextFieldWidget(
                  var10002, var10003, var10004, 91, 10, Text.literal(var12)
               );
               String var14 = MioType1537.text;
               TextFieldWidget var13 = MioType1537.m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
               var13.setText(var14);
               boolean var16 = false;
               TextFieldWidget var15 = MioType1537.m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
               var15.setFocused(var16);
               byte var18 = 32;
               TextFieldWidget var17 = MioType1537.m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
               var17.setMaxLength(var18);
               boolean var20 = true;
               TextFieldWidget var19 = MioType1537.m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
               var19.setDrawsBackground(var20);
               TextFieldWidget var26 = MioType1537.m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
               Consumer<String> lambdaLocal22 = var0 -> MioType1537.text = var0;
               TextFieldWidget var21 = var26;
               var21.setChangedListener(lambdaLocal22);
               Screen var23 = var2;
               List var27 = Screens.getButtons(var23);
               TextFieldWidget var25 = MioType1537.m$$tyyJUsFWCb5pHSC7CrUubvFdDJA9uR412oeDbtjjRNYFnSG3O8VL1EroHxBR2UxIwsNoacYYAaNJMzD3fq0n45nE8iZgpRHI6;
               List var24 = var27;
               var24.add(var25);
            }
         }
      }

      private static CrashException a(CrashException var0) {
         return var0;
      }
   }
}
