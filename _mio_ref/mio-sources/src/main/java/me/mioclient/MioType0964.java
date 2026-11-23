package me.mioclient;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import me.mioclient.portable.NativeBridge;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.tooltip.TooltipComponent;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.BundleContentsComponent;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.item.BundleItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.map.MapState;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.BundleItemSelectedC2SPacket;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.ColorHelper;
import net.minecraft.util.math.MathHelper;
import org.apache.commons.lang3.math.Fraction;
import org.joml.Matrix3x2fStack;

public record MioType0964(List a, BundleContentsComponent b, Slot c) implements MioContract1416, TooltipComponent {
   private static TooltipsModule tooltips;
   private static final MioType1456 m$$CxL6njg8d0qbmjHVfZoclbTzNtgOFtaHdf90I5T7QdWqKZIDo77BIJR2E1u7BNyvgO17rlUBGA3CaiyR7NgOyBYEB70C5dAAs = new MioType1456();
   private static final MioType1456 m$$Y12mmCNfQRSrArMk9QrNZKRSrLEQT3BXKzxLzRPKTYK3QYYvCdhbFYmpbwmvoV6HZPGuv16LrziCbaKBR5bnyQjO2GUbkmnHe = new MioType1456();
   private static int protectionSeed = -383768;
   private static final long[] recordAuxiliary_c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public static MioType0964 m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(Slot var0) {
      Slot var8 = var0;
      ItemStack var1 = var8.getStack();
      ComponentType var10 = DataComponentTypes.BUNDLE_CONTENTS;
      ItemStack var9 = var1;
      BundleContentsComponent var2 = (BundleContentsComponent)((ComponentHolder)var9).get(var10);
      if (var2 == null) {
         return null;
      }

      ArrayList var3 = new ArrayList();
      int var4 = 0;
      BundleContentsComponent var11 = var2;
      Iterable var12 = var11.iterate();
      Iterator var5 = var12.iterator();

      while (true) {
         Iterator var13 = var5;
         if (!var13.hasNext()) {
            return new MioType0964(var3, var2, var0);
         }

         ItemStack var6;
         boolean var10000;
         label22: {
            Iterator var14 = var5;
            var6 = (ItemStack)var14.next();
            BundleContentsComponent var15 = var2;
            if (var15.hasSelectedStack()) {
               BundleContentsComponent var16 = var2;
               if (var16.getSelectedStackIndex() == var4) {
                  var10000 = true;
                  break label22;
               }
            }

            var10000 = false;
         }

         boolean var7 = var10000;
         MioType0964.MioType0965 var18 = new MioType0964.MioType0965(var6, var7);
         ArrayList var17 = var3;
         var17.add(var18);
         var4++;
      }
   }

   public void drawItems(TextRenderer var1, int var2, int var3, int var4, int var5, DrawContext var6) {
      int var7 = MioType0729.m$$3CxQki7mgslBCGGFkUlnV5hcTncIUMA1lhTXzKgNt5VmpjfmAdMAaQaoMHzF0NnFhinP4BRS7SnW6KBaG2tyPqALy1hZqMCII;
      int var8 = MioType0729.m$$beiksKQfV4NTPhDP1NQppD53sRC1yyOnh1ZB8MRSvsJpgNgMy4q1sLOn4pdyBvOOsu7bGIkcmkm6kZxKQsoiRZ0obY80qKe8r;
      TextRenderer var24 = var1;
      MioType0964 var23 = this;
      int var10000 = (var4 - var23.getWidth(var24))
         / (
            ((int)(b(4903, 2533178616588590103L) - (protectionSeed & 65535)) & 65535) << 16
               | (int)((protectionSeed >>> 16 & 65535) - b(21980, 8339865733842311913L)) & 65535
         );
      byte var26 = 0;
      int var25 = var10000;
      int var9 = Math.max(var25, var26);
      var2 += var9;
      int var10 = 0;
      int var11 = 0;
      int var12 = 0;
      int var13 = ((int)(b(10027, 2519370334481606687L) - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
         | (int)(b(21244, 4291097123178290627L) - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535;
      List var27 = this.a;
      if (var27.size()
         > (
            ((int)(b(10027, 2519370334481606687L) - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
               | (int)(b(28486, 6030157379378028656L) - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535
         )) {
         var13 = ((-275964526 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (-275964526 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21)
            ^ protectionSeed >>> 16;
      }

      ItemStack var14 = null;
      List var28 = this.a;
      Iterator var15 = var28.iterator();

      while (true) {
         Iterator var29 = var15;
         if (!var29.hasNext()) {
            int var140 = var13
                  * (
                     ((-544703543 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (-544703543 ^ protectionSeed ^ protectionSeed << 1) << 29)
                        ^ protectionSeed
                        ^ protectionSeed >>> 1
                  )
               - (-1110127794 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed);
            List var93 = this.a;
            double var94 = (float)var93.size() / var13;
            double var156 = Math.ceil(var94);
            long var96 = b(29704, 6988124639761480502L);
            var156 *= Double.longBitsToDouble(var96);
            long var98 = b(30290, 2591051519585368417L);
            int var141 = var3 + (int)(var156 + Double.longBitsToDouble(var98));
            BundleContentsComponent var100 = this.b;
            Fraction var150 = var100.getOccupancy();
            int var102 = var140;
            Fraction var101 = var150;
            int var142 = MathHelper.multiplyFraction(var101, var102);
            MioType1456 var151 = m$$CxL6njg8d0qbmjHVfZoclbTzNtgOFtaHdf90I5T7QdWqKZIDo77BIJR2E1u7BNyvgO17rlUBGA3CaiyR7NgOyBYEB70C5dAAs;
            float var158 = var142;
            long var105 = b(16841, 2288595973562207983L);
            float var104 = var158;
            MioType1456 var103 = var151;
            var103.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var104, var105);
            int var108 = (-87766316 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535);
            MioType1456 var107 = m$$CxL6njg8d0qbmjHVfZoclbTzNtgOFtaHdf90I5T7QdWqKZIDo77BIJR2E1u7BNyvgO17rlUBGA3CaiyR7NgOyBYEB70C5dAAs;
            int var143 = (int)var107.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(var108);
            MioType1456 var152 = m$$Y12mmCNfQRSrArMk9QrNZKRSrLEQT3BXKzxLzRPKTYK3QYYvCdhbFYmpbwmvoV6HZPGuv16LrziCbaKBR5bnyQjO2GUbkmnHe;
            boolean var159 = var142 != 0;
            long var111 = b(5188, 2553660022478297983L);
            boolean var110 = var159;
            MioType1456 var109 = var152;
            var109.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var110, var111);
            int var114 = 1192727776 ^ protectionSeed;
            MioType1456 var113 = m$$Y12mmCNfQRSrArMk9QrNZKRSrLEQT3BXKzxLzRPKTYK3QYYvCdhbFYmpbwmvoV6HZPGuv16LrziCbaKBR5bnyQjO2GUbkmnHe;
            float var153 = var113.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2(var114);
            Slot var115 = this.c;
            ItemStack var116 = var115.getStack();
            int var118 = var116.getItemBarColor();
            float var117 = var153;
            int var144 = ColorHelper.withAlpha(var117, var118);
            int var160 = var2
               + (
                  ((-544703671 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (-544703671 ^ protectionSeed ^ protectionSeed << 1) << 29)
                     ^ protectionSeed
                     ^ protectionSeed >>> 1
               );
            int var164 = var141
               + (
                  ((int)(b(10027, 2519370334481606687L) - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535) << 16
                     | (int)(b(30870, 5942262182401914798L) - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535
               );
            int var168 = var2 + (-770639583 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1) + var140;
            int var170 = var141 + ((~((50322 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (48604 ^ protectionSeed >>> 16 & 65535) & 65535);
            Color var172 = new Color(var144, true);
            int var119 = ((-2013152709 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-2013152709 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
               ^ protectionSeed << 8;
            Color var120 = MioType1030.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
               var172, Float.intBitsToFloat(var119)
            );
            int var126 = var120.hashCode();
            int var125 = var170;
            int var124 = var168;
            int var123 = var164;
            int var122 = var160;
            DrawContext var121 = var6;
            var121.fill(var122, var123, var124, var125, var126);
            int var161 = var2 + (-1110129520 ^ protectionSeed);
            var168 = var2
               + (
                  ((1413455929 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13 | (1413455929 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19)
                     ^ protectionSeed >>> 8
               )
               + var143;
            var170 = var141 + ((~(-15840 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535));
            int var132 = var144;
            int var131 = var170;
            int var130 = var168;
            int var129 = var141;
            int var128 = var161;
            DrawContext var127 = var6;
            var127.fill(var128, var129, var130, var131, var132);
            if (var14 != null) {
               ItemStack var133 = var14;
               if (!var133.isEmpty()) {
                  int var138 = var8;
                  int var137 = var7;
                  ItemStack var136 = var14;
                  TextRenderer var135 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.textRenderer;
                  DrawContext var134 = var6;
                  var134.drawItemTooltip(var135, var136, var137, var138);
               }
            }

            return;
         }

         Iterator var30 = var15;
         MioType0964.MioType0965 var16 = (MioType0964.MioType0965)var30.next();
         int var17 = var2 + ((~((50322 ^ protectionSeed & 65535) & 65535) + 1 & 65535) << 16 | (48576 ^ protectionSeed >>> 16 & 65535) & 65535) * var10;
         int var18 = var3
            + (
                  ((int)(b(3044, 7545368956617376989L) - (protectionSeed & 65535)) & 65535) << 16
                     | (int)((protectionSeed >>> 16 & 65535) - b(6933, 9104621898909144104L)) & 65535
               )
               * var11;
         if (var7 >= var17
            && var7 <= var17 + (-1110127809 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed)
            && var8 >= var18
            && var8
               <= var18
                  + (
                     (
                           (-275991150 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11
                              | (-275991150 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21
                        )
                        ^ protectionSeed >>> 16
                  )) {
            MioType0964.MioType0965 var31 = var16;
            var14 = var31.a();
            BundleContentsComponent var32 = this.b;
            if (var32.getSelectedStackIndex() != var12) {
               Slot var33 = this.c;
               ItemStack var145 = var33.getStack();
               int var35 = var12;
               ItemStack var34 = var145;
               BundleItem.setSelectedStackIndex(var34, var35);
               BundleItemSelectedC2SPacket var36 = new BundleItemSelectedC2SPacket(this.c.id, var12);
               MioType1000.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ((Packet)var36);
            }
         }

         MioType0964.MioType0965 var37 = var16;
         ItemStack var146 = var37.a();
         ComponentType var10001 = DataComponentTypes.MAP_ID;
         MapIdComponent var40 = new MapIdComponent(-1);
         ComponentType var39 = var10001;
         ItemStack var38 = var146;
         MapIdComponent var41 = (MapIdComponent)((ComponentHolder)var38).getOrDefault(var39, var40);
         int var19 = var41.id();
         MioType1154 var147 = MioClient.m$$Zv7VVOu7Z9taIjKm8ehZa4ChxWDdSz140aCFUSxCGI0AwuXjcGHsJYCDVP6N3HiX4HzQ25nQWObwLDgtN6WpDWWkJyGDSJqgD;
         MioType0964.MioType0965 var42 = var16;
         ItemStack var154 = var42.a();
         int var45 = var19;
         ItemStack var44 = var154;
         MioType1154 var43 = var147;
         MapState var20 = var43.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var44, var45);
         MioType0042 var46 = ((TooltipsModule)NativeBridge.module(TooltipsModule.class)).m$$3jnYuQNjTLfLiG9nrfmG48NRrnY9NfoRJUO5KztruLu1oaULfuDEZ5qo8kMJrBY4LO57VGzEYGJvE6kxMz3qb5EotX1P9yiO2;
         Boolean var47 = (Boolean)var46.getValue();
         if (var47 && var19 != -1 && var20 != null) {
            float var165 = var17 + 1;
            float var52 = var18 + 1;
            float var51 = var165;
            int var50 = var19;
            MapState var49 = var20;
            DrawContext var48 = var6;
            MioType1031.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var48, var49, var50, var51, var52);
            int var53 = ((-544706087 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (-544706087 ^ protectionSeed ^ protectionSeed << 1) << 29)
               ^ protectionSeed
               ^ protectionSeed >>> 1;
            if (!MioType1213.m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(var53)) {
               MioType0964.MioType0965 var54 = var16;
               ItemStack var163 = var54.a();
               int var166 = var17 + 1;
               int var59 = var18 + 1;
               int var58 = var166;
               ItemStack var57 = var163;
               TextRenderer var56 = var1;
               DrawContext var55 = var6;
               var55.drawStackOverlay(var56, var57, var58, var59);
            }
         } else {
            MioType0964.MioType0965 var60 = var16;
            ItemStack var155 = var60.a();
            int var10002 = var17 + ((~(-15828 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535));
            int var64 = var18
               + (
                  (146 ^ protectionSeed & 0xFF) << 24
                     | (196 ^ protectionSeed >>> 8 & 0xFF) << 16
                     | (212 ^ protectionSeed >>> 16 & 0xFF) << 8
                     | 191 ^ protectionSeed >>> 24 & 0xFF
               );
            int var63 = var10002;
            ItemStack var62 = var155;
            DrawContext var61 = var6;
            var61.drawItem(var62, var63, var64);
            MioType0964.MioType0965 var65 = var16;
            ItemStack var162 = var65.a();
            int var10003 = var17 + (-1110129520 ^ protectionSeed);
            int var70 = var18 + ((-1109605230 ^ protectionSeed) >>> (protectionSeed & 31) | (-1109605230 ^ protectionSeed) << 32 - (protectionSeed & 31));
            int var69 = var10003;
            ItemStack var68 = var162;
            TextRenderer var67 = var1;
            DrawContext var66 = var6;
            var66.drawStackOverlay(var67, var68, var69, var70);
         }

         MioType0964.MioType0965 var71 = var16;
         if (var71.b()) {
            float var148 = (float)(System.currentTimeMillis() % b(721, 2744132351967710691L));
            int var72 = ((-1124694748 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-1124694748 ^ protectionSeed) - (protectionSeed & 65535) >>> 25)
               ^ protectionSeed << 8;
            float var21 = var148 / Float.intBitsToFloat(var72);
            int var73 = -2108373870 ^ protectionSeed;
            if (var21 >= Float.intBitsToFloat(var73)) {
               int var74 = (~(-1073757658 - (~protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535) - (protectionSeed & 65535);
               var21 = Float.intBitsToFloat(var74) - var21;
            }

            Color var75;
            Color var22 = MioType1030.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var75 = Color.red, var75.darker(), var21
            );
            DrawContext var76 = var6;
            var76.createNewRootLayer();
            DrawContext var77 = var6;
            Matrix3x2fStack var78 = var77.getMatrices();
            var78.pushMatrix();
            DrawContext var79 = var6;
            Matrix3x2fStack var149 = var79.getMatrices();
            float var82 = 0.0F;
            float var81 = 0.0F;
            Matrix3x2fStack var80 = var149;
            var80.translate(var81, var82);
            int var167 = var17 + ((31045 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535));
            int var10004 = var18 + 1;
            Color var83 = var22;
            int var10005 = var83.hashCode();
            boolean var90 = true;
            int var89 = var10005;
            int var88 = var10004;
            int var87 = var167;
            String var86 = "x";
            TextRenderer var85 = var1;
            DrawContext var84 = var6;
            var84.drawText(var85, var86, var87, var88, var89, var90);
            DrawContext var91 = var6;
            Matrix3x2fStack var92 = var91.getMatrices();
            var92.popMatrix();
         }

         var12++;
         if (++var10 == var13) {
            var10 = 0;
            var11++;
         }
      }
   }

   public int getHeight(TextRenderer var1) {
      int var2 = -1110127787 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed;
      List var3 = this.a;
      if (var3.size() > ((-1114323822 ^ protectionSeed) >>> (protectionSeed & 31) | (-1114323822 ^ protectionSeed) << 32 - (protectionSeed & 31))) {
         var2 = (31048 ^ protectionSeed & 65535) - (protectionSeed >> 16 & 65535);
      }

      List var4 = this.a;
      double var5 = (float)var4.size() / var2;
      double var10000 = Math.ceil(var5);
      long var7 = b(20200, 3135288892221981145L);
      return (int)(var10000 * Double.longBitsToDouble(var7))
         + (
            (146 ^ protectionSeed & 0xFF) << 24
               | (196 ^ protectionSeed >>> 8 & 0xFF) << 16
               | (212 ^ protectionSeed >>> 16 & 0xFF) << 8
               | 191 ^ protectionSeed >>> 24 & 0xFF
         )
         + (
            ((-544703687 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (-544703687 ^ protectionSeed ^ protectionSeed << 1) << 29)
               ^ protectionSeed
               ^ protectionSeed >>> 1
         );
   }

   public int getWidth(TextRenderer var1) {
      int var2 = ((int)(b(10845, 6768607318364611943L) - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535) << 16
         | (int)(b(27011, 6952173366922258100L) - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535;
      List var3 = this.a;
      if (var3.size() > (-1110127808 - (protectionSeed & 65535) + (protectionSeed >>> 16 & 65535) ^ protectionSeed)) {
         var2 = ((-544703655 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (-544703655 ^ protectionSeed ^ protectionSeed << 1) << 29)
            ^ protectionSeed
            ^ protectionSeed >>> 1;
      }

      return var2 * (-770639567 ^ protectionSeed << 2 ^ protectionSeed >>> 1 ^ protectionSeed << 1)
         + ((48596 ^ protectionSeed >>> 16 & 65535) << 16 | 50324 - (protectionSeed & 65535) & 65535);
   }

   public List m$$SvYCGafw5WDWwOyD7D1773cW1X7jAoxzvFE5UZoxALv5na5YPJmyntJMAG6uvlPdYZd8DJlLNk6iibG5ONw9YNzIvUcA14ozm(int var1) {
      return this.a;
   }

   public BundleContentsComponent m$$Rqg2XeAtkPqJQS2Bu8eMJibNLtX1qAmxwRYFQPTXY6m4ApaDcGUueljSW9qJrDRpPPC0Rio88MeCWgPukm6cvC5MWZQWoATE6(int var1) {
      return this.b;
   }

   public Slot m$$bMOZm6MJakx4ANQldgVqHvaCtIn4hMFpTA7YQm7cObVr9wMBN6kA14gqkpYrAgpNTULuOjQnFP3mYmXmLDumNyEqoX8TY38SU(int var1) {
      return this.c;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static long b(int var0, long var1) {
      int var3 = (var0 ^ (int)var1 ^ 20278) & 32767;
      if (f[var3] == null) {
         f[var3] = e[var3] ^ var1;
      }

      return f[var3];
   }

   private static void recordAuxiliaryMethod_a() {
      g[0] = "-\u0001\u0015\u0016VZ#\bR\u001eQAn\t\u001f_zv7!^\u0017t\u0003\u000f\t~HSr/\u0000j\u001dq\rv#_\u0010Fd2SL\u000f\n[\"\u0017S-vp\u000e\u0002]<}z\u0002SN\u0011}z\u0018 \\\u0011^f3\u0005o<~b\u0005\u0013RCr|\u0011\u0006P:u\u0002r\u0003S-\tl44q\u0017XSt1\f6sP\u0014]~6~";
      g[1] = long.class;
      h[1] = "java/lang/Long";
      g[2] = int.class;
      h[2] = "java/lang/Integer";
      g[3] = "|(b!AQr!%)FJ? hhXLA$~8`}!\b\u0015\u001dDTW\u0007}zf\u000b{y\t:|sk\u0001\u007f\"lHF<uxO_k:(9\u0018Xw\t\u0003<_X#\u000f\u001c)MDv74\bYHT}'\u000e\u007f\u0007V\u0019u\u007f\u001c\fR\u001f~*F\rt!\u000f\u0007l\nf\u001b~\nFHR+y\u0006\u001b";
      g[4] = float.class;
      h[4] = "java/lang/Float";
      g[5] = void.class;
      h[5] = "java/lang/Void";
      g[6] = "x\u001dF\u000b}1x\u001dQWq>bVQIq+e'\u0003\u0012)a";
      g[7] = "~,=aDH~,*=HGdg*#HRc\u0016|z\u001a\u0016";
      g[8] = "\u0015-\u001086i\u001e\"\u0001wK|\f8\u00034";
      g[9] = "{\u007fyTk\n{\u007fn\bg\u0005a4n\u0016g\u0010fE4B2[";
      g[10] = "K3\u0019\u001c\u001czU;\u0003S{{D \u000e\t]}";
      g[11] = "Wg0\u001bx\u001f\\h!T\u0019\u0011Wc%\u000e";
      g[12] = "]XX\u0013wWCPB\\\u0015KDM";
      g[13] = "DT\u00003f{FJIPm`YO\u001f.t&Mu\u0013|o\u007f";
      g[14] = "\"b\u007f+v~)mnd\u001e~'b}";
      g[15] = "zRK@x\fzR\\\u001ct\u0003`\u0019\\\u0002t\u0016gh\f]'";
      g[16] = "\u0004uw\u000e 4\u0004u`R,;\u001e>`L,.\u0019O0\u0012z";
      g[17] = "T)\n~E\u001a_&\u001b18\u0002L!\u0012x";
      g[18] = boolean.class;
      h[18] = "java/lang/Boolean";
      g[19] = "C}J\u0006\u0011\rMt\r\u000e\u0016\u0016\u0000u@O \u0016g(4X6T^L6\u0000O+JK)\u000f4T\u001a)\u000f90\u0006Kn7\u0005\u00177YZ\\!\u001e Xj\t\u0003\u0001\u0012V!\u001e\"\b7LM\u000b:+-\\!42\u0012,op./!-x_P 2U\u0019w1\u00022/\\P\f\\<\u0000yAV\u0019\b$a*)\u001e\u0014FC<@?0;MBQ\u0005,\fGp\u000f\n\u0010\u000b[^=:\u0015&\\L\u0002_\u001d\u0017\u001c\\':\f&@h\u0005\u001b\u000f#m\u007f)\u001aK\u000bZm>[\rSY{>R/\u000fc[=!H1Z/\u0011\u0002/\u0000KW7\u0012):\u007fJ\t%\u001b\ttk)\u0004)\u0016}~\u0012\u0018OU`Z\r&";
      g[20] = "\u001b\u001b>s \u001f\u0006\u000efQa\u0012\u001e\b";
      g[21] = "i>pBH&i>g\u001eD)sug\u0000D<t\u00047Y\u0016}";
      g[22] = "> %Ye\"01*\u0012*1>?/\u0018j!\u007f>#\u0019ca\u007f?#\u0003l|\u0017 #\u0014p;><";
      g[23] = "\u0003Q>=?g\b^/r\\j\u001dX";
      g[24] = double.class;
      h[24] = "java/lang/Double";
      g[25] = "m\u0005n)O|m\u0005yuCswNykCfp?#4\u0011$";
      g[26] = "\b2s@\u0016\n\b2d\u001c\u001a\u0005\u0012yd\u0002\u001a\u0010\u0015\b>\\LU";
      g[27] = "nG<Iq#`N{Av8-O6\u0000~\u000eBZ%nh\t:Z^Cq?elcIp\u001c`Ww^_\u0001GiGTS\u000fbaWPO<QJevy!HgAuN\u0001vguSPyqo~Av9G\u0015eJ{-dN&\u0015V>bSvwv\u000fmIbR \u007f4Dfn`#GLkUk";
      g[28] = "OJRX\u0016^OJE\u0004\u001aQU\u0001E\u001a\u001aDRp\u0014D";
      g[29] = ",\u000b/\u0013^T\"\u0002h\u001bYOo\u0003%ZoO\b^QMy\r1:S\u0015\u0000r%=L\u001a{\ru_j,\u007f_$\u0018R\u0010Xn6,94Qy7\u001cl\u0016NK9W{7Gn#;n/dt3WQ']u\u0000\u0006K:nt\u0017)55}\fv\u0001T\u0017}v3&iIsY\u001673\fG}\u000e\\L\u000b[";
      g[30] = "p:\f+AZ~3K#FA32\u0006b\u0018bS\u0005V\u001c\u001bTX5\u001b1\u001b\f/mJ-dOw/v\b~Z.\u001aj\u0001`Eo8Q\b[\\d\u0012n%AxG/I3r[%7\u00125\u001c]Y3\u0010\u0017I`i\u000bdri^R<F6n\u0007G\fz\u0003peT\u0007\u001b\u0000a~Rg\u0014!YMp0E\u000fL";
      g[31] = "&\u001d:|pv&\u001d- |y<V->|l;'\u007fe.*";
      g[32] = "f[\u0005pk(mT\u0014?\u0007+cV\u0016p+";
      g[33] = "\u0010.+E\u0012'\u00120b&\u0019<\r54X\u0000z\u0019";
      g[34] = "2m\n.1l<dM&6wqe\u0000g0A3Iv2i5\u001bne\u0001<:\u0005[H\u0007*Yok\u001d%np\u0012rN'\u000fz\u001bcO-?w=]h7\rv\u000eXT9)m&@~\u0012+5\u0012cKp\u0013k:0f%6@\u000fAT\u0006\u0002p\u0019or{)Q\r=\u001d\u0015\u0011I\u001c1U\"\u0001@.Ee\u00130";
      g[35] = "\u001b\u0018\u0011@v5\u0015\u0011VHq.X\u0010\u001b\tE\u0002>.j^mo:1M\u001bE6'/Q\u001aJ\u001e,<I\u001ei2,\u0004~^/\u001d<I{TX9\u0010\nxT{\n\u00031\u0007wN\u0000,3\u0007k,\fN4o\u001e,\u0018\f\u000b\u0006F\\\u00021)nN-\u0000\u00043gD|*\u000f'xI{-;\r^\\u*8;S@F";
      g[36] = "6=a/\u0010a6=vs\u001cn,vvm\u001c{+\u0007'4D>";
      g[37] = "t\u001cSZ&-z\u0015\u0014R!67\u0014Y\u0013./p\u0001,e\u0017\u0018.O$P=+_5\r^!0j\t\bR.0H1Ky<8v;H\u007f\u001d\u0017n\f\u0011\u0006\f$c\rD\u0006\u00061a\u0010\u0013m5#o\u0018\u001ee$\u0004[\r\u0019x$\u0006* \u001ev:\u0007}N\bs=2T7Hn\u001e\u0000, <`'2x\t6@#";
      g[38] = "W\u001dHcUOW\u001d_?Y@MV_!YUJ'\u0005\u007f\b\u001f";
      g[39] = "-)\\\u001bbz&&MT\by2*F\u001f";
      g[40] = "\u0007\u007fnK\u001cw\fp\u007f\u0004{o\blyH^~";
      g[41] = "AEm#\u0001*@\u001bnu9+\u0001Zf!_< Ay!|!\u0018D}799AZ|/]<\u0005\u0010\u001c";
      g[42] = "JeEE\u0000I\u001dw\u0013\u0004aV\u0019`\u0015X\rdK%N\u0003_3Nn\f@\u001dQDn\u0014\u0006a\n\u001a`\u0012C\u0005M\u0010'\u000f?X]\b{\t[\u001fWOfu";
      g[43] = "\n&p\u0014_IR:h\u001eoEX6f\u007f_\u001d\u0005'v\u0002QAO!\u001a";
      g[44] = "\b+(Q\u0016]]to\u0017&FT VZ\u0018\u001fY +TDU_L=\u001bMD\u0006);\u0005\\\u00178";
      g[45] = "$!{WsA.v=K\u0003Z+1LN\u007f@\u0011*HKdR1M?A\u007f\\1)xK8AMwtV|G/}tN:;";
      g[46] = ",7j\u0001aF+?n\u0001\u000bL(/0\u0016g~xjlJ0)/m`\nl@{+!\r\u000bC8<m\u0013uF%-0q2G94,\u0015uM~)PHeU\"/4\u000fo\u0012?Si\u001fwN97.\u00150SE8!\u001a`\u0017 >?\u000b3)~5?\u001emE9=h\u0016\u000b";
      g[47] = "(\u001a\bGj* YX\u0011\u0018)hKwm#\u000f\u0000\u0017j\u0011V+\b\u0001xjSt?\b_M&'$\u0001jE]t\u0003\u0007]Y|6?-nA$,>\u0019so!\u0001\u001c)dWq\"!#\nR~\u0012\u0014%\u0005\u0012\",-X\u000fv#u\u007f\u0003QQQt\u0004\u0018i{(\u0000\u00047D\u001aQ\r\u0001^igf\b\u0002\u0017j+$7\u007f\u0015TT\u007f69\u000b4";
      g[48] = "C6ux\u007f@Od.\u0005Te\\XGdmNG4L8?_dVR:_xCmm`>\u001cdndt>xd3vL]PzY+z_hi`}xbc\u001ac*KkoCFlI|xKTJ]}~t8\\Aca\u001bklwh\u001dgnKU@O\u001dXMEmkcy/EvAhI\u0016|;[Djry\u007f\u0011$0xya]@wr>|!";
      g[49] = "\u0006H*b\u001e~]Il|~dWOqw\u0012V\u0007\u0003/!B\u0001Z\\qpB>\u0003S`z~1\u0004\u0003p|\u0003?XIv\u0010";
      g[50] = ".-ac\u00163%dac|8.!sb\u0010\n~l.<A]-#c}B?8$ug|d-!ty\u0018#'fi\u0005E3?:oa\u00029x'\u0013";
      g[51] = "Q\u007fi)`g\u001b~3<\u0004eV-#)xcP@f no\u001a*><ve*";
      g[52] = "a\u001a\u0014MQq?\u0016\u0012P#uc\u0019\u00110Lnr\u0002\u0018Z\u001bf`\u001eu_Sbt\u0015\u001f\b[phx";
      g[53] = "\u000f#/ym4T\"ig\r.^$tla\u001c\u000eh*:0KS7tk1t\n8ea\r{\rhugpuQ\"s\u000b=u\u00039xv3)I?\u0014";
      g[54] = "H\u0001SH|tC\u000fR\\Es\u0006A\u0014R\"jf5+Q\u0007NP0(}\u007f+s7\u0011J\u001bgs\u0001\u0011b\u001ay@\u00012a;*F'\u000fj\u000fFQ\rUr=}E#\u0001G9hh\r\u000bZxll\u0011S\u00188,V5T|=[R\u0016Tl\u0001m@\u0011\u000bN+\\n\u00043\u0019\u0000G\u0017R\u0003X(x[ <#ym\u0011\u001f\u000e\\\"lW\u0001n\u001a+jM\u0011\n]!-Pm\fBuq\u0017S\u0000A)|*";
      g[55] = "1W \rYPd\bgKiC}]$_\u0015E{0aV\u0003I1Z9J\u001bC\u0001";
      g[56] = "$!.\u0005W\u0006&=jX<\u0001*10\u0006P3|wn_\u0000d-s`\u001a[\ry5!\u001d<])17\u001dX\u001a#v*a";
      g[57] = "C\fJO,\u000fKO\u001a\u0019^\f\u0003]FR\u0015-W\u0015\nDc w\u0017$b.2R-;\\\u001b\u0017\u0016JL}b-\u00163&f4\u0005\u0011\u0003GE\u001e;\u001658R5TN\u001e)N\u0007/\u00143IM!U}\u000f6n\u0019\u0011`0\u0012i\u0011\u000eo4ME;\u0014w\u0001\u0011y4Qn\u0012,\u0013\u0002\u0018J\u0013?Xe\rs-\u000e#5\u0018D\u001aHF3\u0006UIv";
      g[58] = "]\u007fT{\b\"\u0001b\u0001md}Sqgy\u0000oS\r\t.TsRp\u0007r\u001eu>";
      g[59] = "\u0016\u0001\u0015\u001c*d\u0011\t\u0011\u001c@n\u0012\u0019O\u000b,\\EX\u0015]|\u000bF\u000bS\u000b<o\u0001\u0001\u0014\u0016@2\u0011\u0019H\u0010$u\u001b^Ulye\u0003\u0002S\b>oD\u001f/U.w\u0018\u0019K\u0012$0\u0005e\u0016\u0002<l\u0003\u0001Q\b{q\u007f^I\u0003/m\u0013\u0019AT'\u000b";
      g[60] = "\u0003tq\u000b}z\u001as>\u001d\u001cpH?t\u0007{i(KK\u0004^M\u001eNH(&(=Iq\u001fBd=\u007fq7Cz\u000e\u007fR4b)\bYo?VE\u001fs5'd~\u000b]a\u0012`k&sk\u000f!o\"o3Ma/\u0018K4)dX\u001ch49Xn\u000eok\u001br_ zSLYDY,c\rq{\u0015^\\vd\u007f\u001bbs\u000b{-\u0005l\u000eMzz\u000bub\nr-\u0003\u0013";
      g[61] = "MRn\u0002T~\u0017SsS)bALv]EP\u0012\t(\u0004\u0018\u0007GA}Q\u0017bA_l\u0002)";
      g[62] = "|'\u001e\u001bN\u007f{/\u001a\u001b$ux?D\fHG(z\u0018Q\u001b\u0010)8\u001f\u0019Dor9Y\u0007$){?C\u0017@nqx^k\u001d~i$X\u000fZt.9$PB\u007fz%H\u0017J(rC";
      g[63] = "*ZwP%\u0000tVqMW\n,H\u0016\u00149\u0013\"DrS3T?8/C+\b9\\hIl\u0015E\u0001xQ0\u0013!Fr\u0016-o";
      g[64] = "\u0006oBl5Y^sZf\u0005SPtnjuO9dYln\r\\bG}=3";
      g[65] = "(x,gsyo-#9Ow5%r\u001c.o)\u001fz\u001a(n8'pV6.(#~23jbCr&3i?)%.!uR";
      g[66] = "\u0012<|'\\\u0006\u00154x'6\f\u0016$&0Z>Da~k\u0006i@>)8P\u0005\u00076~06";
      g[67] = ":3\fqR\u001eq<\u001b5#\u0010,\u007f:\rr\u001eRn\u0000\u0011E\u0014`0\u000f-B\bN\u0002?(o\u000f\\=Z ^OL\u0018?1o\u0013x:\u001e2j>o\u0016\u001fvB\t}\u0001^0\u001a\nk\u0001W\u0012F0K\u0002$ux\t?.\u0007\u0012I\u0018G\b\u0017\u0014s,Z6 &@'{\u0016\u0001\u0014_.n-\u001dr\u001c3J2#M\u0019\u0007y,\u001a/\u0013\u0007ajf4\u001e\u000f`0\u00021ZE\u0000h\u0000\"L\u0013l/\buDu";
      g[68] = "\u001ex%\"\u0012OEyc<rUO\u007f~7\u001eg\u0019:#`J0\u001bmb7\u000eT\\g%*r";
      g[69] = "'K=LZz*FcFarw\u000b:G\r@$Nd\u001b^\u0017&\faR\u0001h}\r'La.t\u000b=\\\u0005i~L  Zqu\u0018<L\u001dy\"\u0010Z";
      g[70] = "\u0007\u007fK/v\u0017R \fiF\u001eVjX\u0014\u007f\u000bK\u007fIp8\u0001\fb5";
      g[71] = "\u00139B\u001cd\u001a\u001d;\u0015\\\u0015\\E%nHi^C-+\u0010qM\u001f,\u0015\u001es\u001a_]";
      g[72] = "v\bv8_Px\n!x.\u0016:\u0017\u007f@G\u0012=\ro\u0005\u001f\n.Qn;\u0011\by\u0011\u001f";
      g[73] = "m=\u001f\"Pd7<\u0002s-xa#\u0007}AJ1`[ \u0014\u001dw`WsI~=a\rf-";
      g[74] = "fi`\u001d@\u0019-fwY1\u0017p%w\u001dJM<Cp^w2$0j\u007fp5\u0006OZGl?\u00025`\u001cj\n\u0005smdj\u0012\u0007EN[Q\u0014,YFN`M7LU}\t\r7J1|u*\u0015nrgL\r riyh?\u0016VRJ}\u0003epLC]\u0013-j{EO\u0000\u0013Cnc\u0000\u0010\u000eS0!\b\u001c nvEO\u0016gs\n\u001bC\u000b#uh\u0011C\u0013e\t";
      g[75] = "\u0018u6VQ\u0019\u0004|dU!I\u001c?=rFE\u0018DdW]N\t #]\u001aSu";
      g[76] = "h.B\u001bG:#!U_64~btgg:\u0000sN{P02-AGW,\u001c\u001fqBz+\u000e \u0014JKk\u001e\u0005q[z7*'PX\u007f\u001a=\u000bQ\u001cW-/\u001c\u0010Z\u000f.9\u001c\u0019xS\u0014\u0019\u001fj\u001fm-m3Ix\\<\u0015\u0015Y~f\b\b+nLU\u0003)\u000bO~J\n<0S\u0018\t\u0017\u0018/m'] 9%\u0016B[>(v(^\u000b+2-L[OaRuNHY7>2F\u001fQQ";
      g[77] = "c fs^\\8! m>F2'=fRt`jc9>H.06?[N0!e\u0001";
      g[78] = "Qy%1+W\u000bx8`VK]g=n:y\r$a3f.^e-qhLKb;kV";
      g[79] = "D1e\u0013Dh\u001e0xB9tH/}LUF\u001bj#\u0015\t\u0011\u001c=aLEu[7&Q9";
      g[80] = "y3p\rc{~;t\r\tq}+*\u001aeC-nvA9\u0014!3#@x*/1t\u0000\t";
      g[81] = "Z,I[c6P-BS\u00015S,RSm\u0007\u0001n\r\u000b\u0001lEk@T~7D-^4";
      g[82] = "ShBu4.\n~BlE$QwJx,(hyJh(N]aE~{+[\u007fT-E";
      g[83] = "[)s]QNU+$\u001d \f\u0010$|\u001bD\u0019\u0016 \u001aZR\t\u00151xPR\u0011SM \u0012Y\u000f\u0016/*\u0012AIj(h\u0012@NT2 \u0005]p";
      g[84] = "!+A$cXxn\u00139\u0018\u0000j;C\u000fV9*{enw:\u000fwed('\u0003Nq\tZ,!rL-|\u0014)^\u001c\u001cg=~gr\n\u007f&!M\u0010$!\u001f<)f?B\u001a\u0005|W(~_\"HR+!\u0007\u0014F\u00144!\u0014\fog\u001eZ^&lc.X.\u001boa\tG&v,tns\u0018|ZeU!\u000b:pP1f\u0001}m,>i\u000e-)I8w\u001f~\u0017";
      g[85] = "\u001bW=C\\v\u001c_9C6|\u001fOgTZNO\n;\b\u000f\u0019\u0018\r7HQpLKvO6%\t\buSI~\bNk3\u000fw\u000eT{WH}II\u0007\nXe\u0015OcMR\"\b3<UYv\u0014_{]\u000e~r";
      g[86] = ",[~3-25\r%k_:x\u0011CK\u000e4\u0006\u0000yW9>4^vk>\"\u001alFn\u0013%\bS#f\"e\u0018vFw\u00139,Tgt\u0016\u0014;xf0>#)o'vf ?o.T:\u001a\u001fl]3\u0004#k@~T52\u0013fnR\u000f\u0006\u000eXY`<\r/xxR#\u0004:Cd4`\u0019\u001e\\Z\u000b6;nMud13jM\u001fi>o3\u0000!e=3>=&e#8(Yaod%T\u0007mr #6\rmjf_nOft#=dO~2_d2Rpm3#:\u0005x\u000b";
      g[87] = "i\nECM{n\u0002AC'qm\u0012\u001fTKC=WC\u000f\u0019\u0014jPOH@}>\u0016\u000eO'({U\rSXsz\u0013\u00133\u001ez|\t\u0003WYp;\u0014\u007f\nIhg\u0012\u001bMC/znDUH{f\u0002\u0003]\u001fs\u0000";
      g[88] = "\u0014T;q_\u0013R\r<a\"G\nV}M\u0018\u0017T\u000e\u0005#LP\nOadF\u0017\u00173";
      g[89] = "@{q=\u0016k\\r#>f7D0y?\u001c[@{q=\u0016k\\r#>f";
   }

   static {
      long[] var18 = new long[]{
         -1566181850074412379L,
         1438892373202781141L,
         -1889831104472817369L,
         7070627875268153747L,
         3807831119365953093L,
         4861627496357112442L,
         -350928651512017464L,
         -2716030801578434666L,
         6451446560287990574L,
         -5790762098305782923L,
         6887999322805381826L,
         2328552709265560290L,
         5665348524348942059L,
         -6880853823809985181L,
         3978728446042235981L,
         -5734508731191673643L,
         2086346835177203640L,
         -2917320817155500707L,
         6821025276469865808L,
         -7611474432997815816L,
         1508095955084081094L,
         -7824219258742584363L,
         -3442485029100865518L,
         7887420973654694615L,
         4946356396026902396L,
         5442034134019421674L,
         2547406287269203353L,
         -8574730133031856029L,
         -7474604696786511770L,
         -1844038051979968356L,
         8944997691233670599L,
         -2256284705792078090L,
         -1634168738119773021L,
         -7625260886799022348L,
         -5853892541726706081L,
         -6261113158671062435L,
         3972375786149076976L,
         832443182967088880L,
         7900738841339510423L,
         1315871663819949884L,
         -590486443359079964L,
         -4779480517400663807L,
         -8545329261571767841L,
         -1819743553757203103L,
         406900677848454634L,
         -2066391773022074262L,
         4034986307203574155L,
         8273652058152529211L,
         8145371934846894599L,
         7503721563552758758L,
         7753933627413521359L,
         -703555360396707267L,
         -6840358966147997087L,
         275052892169372053L,
         -2302180072528655544L,
         -2091050072506957552L,
         3129227433658847706L,
         8358785383446638110L,
         -5008046281443881408L,
         6343079512980252099L,
         -2849070268848344705L,
         -5166151273150211814L,
         1744953310961377571L,
         5775006318064253041L,
         -5538385462986305612L,
         3089544654581982221L,
         -197091977220600825L,
         3786447082274471166L,
         -1882660645279286362L,
         -4259638974442814994L,
         4639811889412319589L,
         -540846884719220898L,
         -8443073907106895573L,
         4960069062907506749L,
         -4373118446419666324L,
         -6450255418885544477L,
         -5772247781727968110L,
         -725170026841278669L,
         8422369977791467517L,
         231336115185450286L,
         -8586402933389196773L,
         4531636404846812644L,
         6972398530977580774L,
         -3278801838675693334L,
         8421162005287592218L,
         7030812729577327669L,
         1256075539079815053L,
         3625790730562936877L
      };
      recordAuxiliary_c = var18;
      Integer[] var19 = new Integer[88];
      d = var19;
      long[] var20 = new long[]{
         6030157379377996326L,
         6952173366922224863L,
         2519370334481640057L,
         8339865733842282299L,
         2744132351967709747L,
         7202737538012756321L,
         2533178616588540037L,
         7761611609438323161L,
         2364053722358823734L,
         -4291097123178290044L,
         6016012951612244334L,
         9104621898909116904L,
         6768607318364579585L,
         2553660022478297989L,
         -5942262182401913110L,
         7545368956617392207L,
         2288595973562207865L
      };
      e = var20;
      Long[] var21 = new Long[17];
      f = var21;
      Object[] var22 = new Object[]{
         "-\u0001\u0015\u0016VZ#\bR\u001eQAn\t\u001f_zv7!^\u0017t\u0003\u000f\t~HSr/\u0000j\u001dq\rv#_\u0010Fd2SL\u000f\n[\"\u0017S-vp\u000e\u0002]<}z\u0002SN\u0011}z\u0018 \\\u0011^f3\u0005o<~b\u0005\u0013RCr|\u0011\u0006P:u\u0002r\u0003S-\tl44q\u0017XSt1\f6sP\u0014]~6~",
         long.class,
         int.class,
         "|(b!AQr!%)FJ? hhXLA$~8`}!\b\u0015\u001dDTW\u0007}zf\u000b{y\t:|sk\u0001\u007f\"lHF<uxO_k:(9\u0018Xw\t\u0003<_X#\u000f\u001c)MDv74\bYHT}'\u000e\u007f\u0007V\u0019u\u007f\u001c\fR\u001f~*F\rt!\u000f\u0007l\nf\u001b~\nFHR+y\u0006\u001b",
         float.class,
         void.class,
         "x\u001dF\u000b}1x\u001dQWq>bVQIq+e'\u0003\u0012)a",
         "~,=aDH~,*=HGdg*#HRc\u0016|z\u001a\u0016",
         "\u0015-\u001086i\u001e\"\u0001wK|\f8\u00034",
         "{\u007fyTk\n{\u007fn\bg\u0005a4n\u0016g\u0010fE4B2[",
         "K3\u0019\u001c\u001czU;\u0003S{{D \u000e\t]}",
         "Wg0\u001bx\u001f\\h!T\u0019\u0011Wc%\u000e",
         "]XX\u0013wWCPB\\\u0015KDM",
         "DT\u00003f{FJIPm`YO\u001f.t&Mu\u0013|o\u007f",
         "\"b\u007f+v~)mnd\u001e~'b}",
         "zRK@x\fzR\\\u001ct\u0003`\u0019\\\u0002t\u0016gh\f]'",
         "\u0004uw\u000e 4\u0004u`R,;\u001e>`L,.\u0019O0\u0012z",
         "T)\n~E\u001a_&\u001b18\u0002L!\u0012x",
         boolean.class,
         "C}J\u0006\u0011\rMt\r\u000e\u0016\u0016\u0000u@O \u0016g(4X6T^L6\u0000O+JK)\u000f4T\u001a)\u000f90\u0006Kn7\u0005\u00177YZ\\!\u001e Xj\t\u0003\u0001\u0012V!\u001e\"\b7LM\u000b:+-\\!42\u0012,op./!-x_P 2U\u0019w1\u00022/\\P\f\\<\u0000yAV\u0019\b$a*)\u001e\u0014FC<@?0;MBQ\u0005,\fGp\u000f\n\u0010\u000b[^=:\u0015&\\L\u0002_\u001d\u0017\u001c\\':\f&@h\u0005\u001b\u000f#m\u007f)\u001aK\u000bZm>[\rSY{>R/\u000fc[=!H1Z/\u0011\u0002/\u0000KW7\u0012):\u007fJ\t%\u001b\ttk)\u0004)\u0016}~\u0012\u0018OU`Z\r&",
         "\u001b\u001b>s \u001f\u0006\u000efQa\u0012\u001e\b",
         "i>pBH&i>g\u001eD)sug\u0000D<t\u00047Y\u0016}",
         "> %Ye\"01*\u0012*1>?/\u0018j!\u007f>#\u0019ca\u007f?#\u0003l|\u0017 #\u0014p;><",
         "\u0003Q>=?g\b^/r\\j\u001dX",
         double.class,
         "m\u0005n)O|m\u0005yuCswNykCfp?#4\u0011$",
         "\b2s@\u0016\n\b2d\u001c\u001a\u0005\u0012yd\u0002\u001a\u0010\u0015\b>\\LU",
         "nG<Iq#`N{Av8-O6\u0000~\u000eBZ%nh\t:Z^Cq?elcIp\u001c`Ww^_\u0001GiGTS\u000fbaWPO<QJevy!HgAuN\u0001vguSPyqo~Av9G\u0015eJ{-dN&\u0015V>bSvwv\u000fmIbR \u007f4Dfn`#GLkUk",
         "OJRX\u0016^OJE\u0004\u001aQU\u0001E\u001a\u001aDRp\u0014D",
         ",\u000b/\u0013^T\"\u0002h\u001bYOo\u0003%ZoO\b^QMy\r1:S\u0015\u0000r%=L\u001a{\ru_j,\u007f_$\u0018R\u0010Xn6,94Qy7\u001cl\u0016NK9W{7Gn#;n/dt3WQ']u\u0000\u0006K:nt\u0017)55}\fv\u0001T\u0017}v3&iIsY\u001673\fG}\u000e\\L\u000b[",
         "p:\f+AZ~3K#FA32\u0006b\u0018bS\u0005V\u001c\u001bTX5\u001b1\u001b\f/mJ-dOw/v\b~Z.\u001aj\u0001`Eo8Q\b[\\d\u0012n%AxG/I3r[%7\u00125\u001c]Y3\u0010\u0017I`i\u000bdri^R<F6n\u0007G\fz\u0003peT\u0007\u001b\u0000a~Rg\u0014!YMp0E\u000fL",
         "&\u001d:|pv&\u001d- |y<V->|l;'\u007fe.*",
         "f[\u0005pk(mT\u0014?\u0007+cV\u0016p+",
         "\u0010.+E\u0012'\u00120b&\u0019<\r54X\u0000z\u0019",
         "2m\n.1l<dM&6wqe\u0000g0A3Iv2i5\u001bne\u0001<:\u0005[H\u0007*Yok\u001d%np\u0012rN'\u000fz\u001bcO-?w=]h7\rv\u000eXT9)m&@~\u0012+5\u0012cKp\u0013k:0f%6@\u000fAT\u0006\u0002p\u0019or{)Q\r=\u001d\u0015\u0011I\u001c1U\"\u0001@.Ee\u00130",
         "\u001b\u0018\u0011@v5\u0015\u0011VHq.X\u0010\u001b\tE\u0002>.j^mo:1M\u001bE6'/Q\u001aJ\u001e,<I\u001ei2,\u0004~^/\u001d<I{TX9\u0010\nxT{\n\u00031\u0007wN\u0000,3\u0007k,\fN4o\u001e,\u0018\f\u000b\u0006F\\\u00021)nN-\u0000\u00043gD|*\u000f'xI{-;\r^\\u*8;S@F",
         "6=a/\u0010a6=vs\u001cn,vvm\u001c{+\u0007'4D>",
         "t\u001cSZ&-z\u0015\u0014R!67\u0014Y\u0013./p\u0001,e\u0017\u0018.O$P=+_5\r^!0j\t\bR.0H1Ky<8v;H\u007f\u001d\u0017n\f\u0011\u0006\f$c\rD\u0006\u00061a\u0010\u0013m5#o\u0018\u001ee$\u0004[\r\u0019x$\u0006* \u001ev:\u0007}N\bs=2T7Hn\u001e\u0000, <`'2x\t6@#",
         "W\u001dHcUOW\u001d_?Y@MV_!YUJ'\u0005\u007f\b\u001f",
         "-)\\\u001bbz&&MT\by2*F\u001f",
         "\u0007\u007fnK\u001cw\fp\u007f\u0004{o\blyH^~",
         "AEm#\u0001*@\u001bnu9+\u0001Zf!_< Ay!|!\u0018D}799AZ|/]<\u0005\u0010\u001c",
         "JeEE\u0000I\u001dw\u0013\u0004aV\u0019`\u0015X\rdK%N\u0003_3Nn\f@\u001dQDn\u0014\u0006a\n\u001a`\u0012C\u0005M\u0010'\u000f?X]\b{\t[\u001fWOfu",
         "\n&p\u0014_IR:h\u001eoEX6f\u007f_\u001d\u0005'v\u0002QAO!\u001a",
         "\b+(Q\u0016]]to\u0017&FT VZ\u0018\u001fY +TDU_L=\u001bMD\u0006);\u0005\\\u00178",
         "$!{WsA.v=K\u0003Z+1LN\u007f@\u0011*HKdR1M?A\u007f\\1)xK8AMwtV|G/}tN:;",
         ",7j\u0001aF+?n\u0001\u000bL(/0\u0016g~xjlJ0)/m`\nl@{+!\r\u000bC8<m\u0013uF%-0q2G94,\u0015uM~)PHeU\"/4\u000fo\u0012?Si\u001fwN97.\u00150SE8!\u001a`\u0017 >?\u000b3)~5?\u001emE9=h\u0016\u000b",
         "(\u001a\bGj* YX\u0011\u0018)hKwm#\u000f\u0000\u0017j\u0011V+\b\u0001xjSt?\b_M&'$\u0001jE]t\u0003\u0007]Y|6?-nA$,>\u0019so!\u0001\u001c)dWq\"!#\nR~\u0012\u0014%\u0005\u0012\",-X\u000fv#u\u007f\u0003QQQt\u0004\u0018i{(\u0000\u00047D\u001aQ\r\u0001^igf\b\u0002\u0017j+$7\u007f\u0015TT\u007f69\u000b4",
         "C6ux\u007f@Od.\u0005Te\\XGdmNG4L8?_dVR:_xCmm`>\u001cdndt>xd3vL]PzY+z_hi`}xbc\u001ac*KkoCFlI|xKTJ]}~t8\\Aca\u001bklwh\u001dgnKU@O\u001dXMEmkcy/EvAhI\u0016|;[Djry\u007f\u0011$0xya]@wr>|!",
         "\u0006H*b\u001e~]Il|~dWOqw\u0012V\u0007\u0003/!B\u0001Z\\qpB>\u0003S`z~1\u0004\u0003p|\u0003?XIv\u0010",
         ".-ac\u00163%dac|8.!sb\u0010\n~l.<A]-#c}B?8$ug|d-!ty\u0018#'fi\u0005E3?:oa\u00029x'\u0013",
         "Q\u007fi)`g\u001b~3<\u0004eV-#)xcP@f no\u001a*><ve*",
         "a\u001a\u0014MQq?\u0016\u0012P#uc\u0019\u00110Lnr\u0002\u0018Z\u001bf`\u001eu_Sbt\u0015\u001f\b[phx",
         "\u000f#/ym4T\"ig\r.^$tla\u001c\u000eh*:0KS7tk1t\n8ea\r{\rhugpuQ\"s\u000b=u\u00039xv3)I?\u0014",
         "H\u0001SH|tC\u000fR\\Es\u0006A\u0014R\"jf5+Q\u0007NP0(}\u007f+s7\u0011J\u001bgs\u0001\u0011b\u001ay@\u00012a;*F'\u000fj\u000fFQ\rUr=}E#\u0001G9hh\r\u000bZxll\u0011S\u00188,V5T|=[R\u0016Tl\u0001m@\u0011\u000bN+\\n\u00043\u0019\u0000G\u0017R\u0003X(x[ <#ym\u0011\u001f\u000e\\\"lW\u0001n\u001a+jM\u0011\n]!-Pm\fBuq\u0017S\u0000A)|*",
         "1W \rYPd\bgKiC}]$_\u0015E{0aV\u0003I1Z9J\u001bC\u0001",
         "$!.\u0005W\u0006&=jX<\u0001*10\u0006P3|wn_\u0000d-s`\u001a[\ry5!\u001d<])17\u001dX\u001a#v*a",
         "C\fJO,\u000fKO\u001a\u0019^\f\u0003]FR\u0015-W\u0015\nDc w\u0017$b.2R-;\\\u001b\u0017\u0016JL}b-\u00163&f4\u0005\u0011\u0003GE\u001e;\u001658R5TN\u001e)N\u0007/\u00143IM!U}\u000f6n\u0019\u0011`0\u0012i\u0011\u000eo4ME;\u0014w\u0001\u0011y4Qn\u0012,\u0013\u0002\u0018J\u0013?Xe\rs-\u000e#5\u0018D\u001aHF3\u0006UIv",
         "]\u007fT{\b\"\u0001b\u0001md}Sqgy\u0000oS\r\t.TsRp\u0007r\u001eu>",
         "\u0016\u0001\u0015\u001c*d\u0011\t\u0011\u001c@n\u0012\u0019O\u000b,\\EX\u0015]|\u000bF\u000bS\u000b<o\u0001\u0001\u0014\u0016@2\u0011\u0019H\u0010$u\u001b^Ulye\u0003\u0002S\b>oD\u001f/U.w\u0018\u0019K\u0012$0\u0005e\u0016\u0002<l\u0003\u0001Q\b{q\u007f^I\u0003/m\u0013\u0019AT'\u000b",
         "\u0003tq\u000b}z\u001as>\u001d\u001cpH?t\u0007{i(KK\u0004^M\u001eNH(&(=Iq\u001fBd=\u007fq7Cz\u000e\u007fR4b)\bYo?VE\u001fs5'd~\u000b]a\u0012`k&sk\u000f!o\"o3Ma/\u0018K4)dX\u001ch49Xn\u000eok\u001br_ zSLYDY,c\rq{\u0015^\\vd\u007f\u001bbs\u000b{-\u0005l\u000eMzz\u000bub\nr-\u0003\u0013",
         "MRn\u0002T~\u0017SsS)bALv]EP\u0012\t(\u0004\u0018\u0007GA}Q\u0017bA_l\u0002)",
         "|'\u001e\u001bN\u007f{/\u001a\u001b$ux?D\fHG(z\u0018Q\u001b\u0010)8\u001f\u0019Dor9Y\u0007$){?C\u0017@nqx^k\u001d~i$X\u000fZt.9$PB\u007fz%H\u0017J(rC",
         "*ZwP%\u0000tVqMW\n,H\u0016\u00149\u0013\"DrS3T?8/C+\b9\\hIl\u0015E\u0001xQ0\u0013!Fr\u0016-o",
         "\u0006oBl5Y^sZf\u0005SPtnjuO9dYln\r\\bG}=3",
         "(x,gsyo-#9Ow5%r\u001c.o)\u001fz\u001a(n8'pV6.(#~23jbCr&3i?)%.!uR",
         "\u0012<|'\\\u0006\u00154x'6\f\u0016$&0Z>Da~k\u0006i@>)8P\u0005\u00076~06",
         ":3\fqR\u001eq<\u001b5#\u0010,\u007f:\rr\u001eRn\u0000\u0011E\u0014`0\u000f-B\bN\u0002?(o\u000f\\=Z ^OL\u0018?1o\u0013x:\u001e2j>o\u0016\u001fvB\t}\u0001^0\u001a\nk\u0001W\u0012F0K\u0002$ux\t?.\u0007\u0012I\u0018G\b\u0017\u0014s,Z6 &@'{\u0016\u0001\u0014_.n-\u001dr\u001c3J2#M\u0019\u0007y,\u001a/\u0013\u0007ajf4\u001e\u000f`0\u00021ZE\u0000h\u0000\"L\u0013l/\buDu",
         "\u001ex%\"\u0012OEyc<rUO\u007f~7\u001eg\u0019:#`J0\u001bmb7\u000eT\\g%*r",
         "'K=LZz*FcFarw\u000b:G\r@$Nd\u001b^\u0017&\faR\u0001h}\r'La.t\u000b=\\\u0005i~L  Zqu\u0018<L\u001dy\"\u0010Z",
         "\u0007\u007fK/v\u0017R \fiF\u001eVjX\u0014\u007f\u000bK\u007fIp8\u0001\fb5",
         "\u00139B\u001cd\u001a\u001d;\u0015\\\u0015\\E%nHi^C-+\u0010qM\u001f,\u0015\u001es\u001a_]",
         "v\bv8_Px\n!x.\u0016:\u0017\u007f@G\u0012=\ro\u0005\u001f\n.Qn;\u0011\by\u0011\u001f",
         "m=\u001f\"Pd7<\u0002s-xa#\u0007}AJ1`[ \u0014\u001dw`WsI~=a\rf-",
         "fi`\u001d@\u0019-fwY1\u0017p%w\u001dJM<Cp^w2$0j\u007fp5\u0006OZGl?\u00025`\u001cj\n\u0005smdj\u0012\u0007EN[Q\u0014,YFN`M7LU}\t\r7J1|u*\u0015nrgL\r riyh?\u0016VRJ}\u0003epLC]\u0013-j{EO\u0000\u0013Cnc\u0000\u0010\u000eS0!\b\u001c nvEO\u0016gs\n\u001bC\u000b#uh\u0011C\u0013e\t",
         "\u0018u6VQ\u0019\u0004|dU!I\u001c?=rFE\u0018DdW]N\t #]\u001aSu",
         "h.B\u001bG:#!U_64~btgg:\u0000sN{P02-AGW,\u001c\u001fqBz+\u000e \u0014JKk\u001e\u0005q[z7*'PX\u007f\u001a=\u000bQ\u001cW-/\u001c\u0010Z\u000f.9\u001c\u0019xS\u0014\u0019\u001fj\u001fm-m3Ix\\<\u0015\u0015Y~f\b\b+nLU\u0003)\u000bO~J\n<0S\u0018\t\u0017\u0018/m'] 9%\u0016B[>(v(^\u000b+2-L[OaRuNHY7>2F\u001fQQ",
         "c fs^\\8! m>F2'=fRt`jc9>H.06?[N0!e\u0001",
         "Qy%1+W\u000bx8`VK]g=n:y\r$a3f.^e-qhLKb;kV",
         "D1e\u0013Dh\u001e0xB9tH/}LUF\u001bj#\u0015\t\u0011\u001c=aLEu[7&Q9",
         "y3p\rc{~;t\r\tq}+*\u001aeC-nvA9\u0014!3#@x*/1t\u0000\t",
         "Z,I[c6P-BS\u00015S,RSm\u0007\u0001n\r\u000b\u0001lEk@T~7D-^4",
         "ShBu4.\n~BlE$QwJx,(hyJh(N]aE~{+[\u007fT-E",
         "[)s]QNU+$\u001d \f\u0010$|\u001bD\u0019\u0016 \u001aZR\t\u00151xPR\u0011SM \u0012Y\u000f\u0016/*\u0012AIj(h\u0012@NT2 \u0005]p",
         "!+A$cXxn\u00139\u0018\u0000j;C\u000fV9*{enw:\u000fwed('\u0003Nq\tZ,!rL-|\u0014)^\u001c\u001cg=~gr\n\u007f&!M\u0010$!\u001f<)f?B\u001a\u0005|W(~_\"HR+!\u0007\u0014F\u00144!\u0014\fog\u001eZ^&lc.X.\u001boa\tG&v,tns\u0018|ZeU!\u000b:pP1f\u0001}m,>i\u000e-)I8w\u001f~\u0017",
         "\u001bW=C\\v\u001c_9C6|\u001fOgTZNO\n;\b\u000f\u0019\u0018\r7HQpLKvO6%\t\buSI~\bNk3\u000fw\u000eT{WH}II\u0007\nXe\u0015OcMR\"\b3<UYv\u0014_{]\u000e~r",
         ",[~3-25\r%k_:x\u0011CK\u000e4\u0006\u0000yW9>4^vk>\"\u001alFn\u0013%\bS#f\"e\u0018vFw\u00139,Tgt\u0016\u0014;xf0>#)o'vf ?o.T:\u001a\u001fl]3\u0004#k@~T52\u0013fnR\u000f\u0006\u000eXY`<\r/xxR#\u0004:Cd4`\u0019\u001e\\Z\u000b6;nMud13jM\u001fi>o3\u0000!e=3>=&e#8(Yaod%T\u0007mr #6\rmjf_nOft#=dO~2_d2Rpm3#:\u0005x\u000b",
         "i\nECM{n\u0002AC'qm\u0012\u001fTKC=WC\u000f\u0019\u0014jPOH@}>\u0016\u000eO'({U\rSXsz\u0013\u00133\u001ez|\t\u0003WYp;\u0014\u007f\nIhg\u0012\u001bMC/znDUH{f\u0002\u0003]\u001fs\u0000",
         "\u0014T;q_\u0013R\r<a\"G\nV}M\u0018\u0017T\u000e\u0005#LP\nOadF\u0017\u00173",
         "@{q=\u0016k\\r#>f7D0y?\u001c[@{q=\u0016k\\r#>f"
      };
      g = var22;
      String[] var23 = new String[90];
      var23[1] = "java/lang/Long";
      var23[2] = "java/lang/Integer";
      var23[4] = "java/lang/Float";
      var23[5] = "java/lang/Void";
      var23[18] = "java/lang/Boolean";
      var23[24] = "java/lang/Double";
      h = var23;
      long var16 = b(29929, 3370449101416086485L);
      protectionSeed = NativeRuntime.ZLpYYicgk5R51vHWL7QQolsm05Hozy0QH2hASyVX5wQAEaculJ6b4FeFoGrDrQgUTPsWX9BLmH7jrzf4KoUXNf1YSHcBOx1HxhDH(var16);
   }

   record MioType0965(ItemStack a, boolean b) {
   }
}
