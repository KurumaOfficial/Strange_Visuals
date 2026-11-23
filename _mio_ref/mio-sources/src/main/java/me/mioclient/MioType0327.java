package me.mioclient;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.DefaultedList;

public final class MioType0327 extends MioType1036 implements MioContract1416, MioContract1450 {
   private String m$$NLML0WTrKF4nOfdOHCHVW8aEY5OAJsb3q03Vg15BEAHhZ8RkmHzC1o24sw0o8CNwWngXJICzFXXgSH15bD5FUXxI7Hx72pK4g;
   private static int protectionSeed = 1209393388;
   private static final String[] c;
   private static final String[] d;
   private static final long[] e;
   private static final Integer[] f;
   private static final Object[] g;
   private static final String[] h;

   @Override
   public JsonElement toJson() {
      JsonObject var1 = new JsonObject();
      if (this.m$$NLML0WTrKF4nOfdOHCHVW8aEY5OAJsb3q03Vg15BEAHhZ8RkmHzC1o24sw0o8CNwWngXJICzFXXgSH15bD5FUXxI7Hx72pK4g != null) {
         String var10001 = recoveredText$0();
         String var7 = this.m$$NLML0WTrKF4nOfdOHCHVW8aEY5OAJsb3q03Vg15BEAHhZ8RkmHzC1o24sw0o8CNwWngXJICzFXXgSH15bD5FUXxI7Hx72pK4g;
         String var6 = var10001;
         JsonObject var5 = var1;
         var5.addProperty(var6, var7);
      }

      MioType0327 var8 = this;
      List var9 = (List)var8.getRegistry();
      Iterator var2 = var9.iterator();

      while (true) {
         Iterator var10 = var2;
         if (!var10.hasNext()) {
            return var1;
         }

         Iterator var11 = var2;
         MioType1128 var3 = (MioType1128)var11.next();
         JsonArray var4 = new JsonArray();
         int var13 = -968382808;
         MioType1128 var12 = var3;
         Map var10000 = var12.m$$u6pcczs28HtZlKofrrYOJMxES7UZPnagNIQT6lhS5UihnJm98nbc4CBhK4GY0rXJhKbyx4dAHQZhpVk9y8GO6YdUNkPXc1Ckx(var13);
         BiConsumer<Integer, MioType1128.MioType1129> lambdaLocal15 = (var1x, var2x) -> {
            JsonObject var3x = new JsonObject();
            MioType1128.MioType1129 var6x = var2x;
            int var7x = var6x.a();
            Item var4x = Item.byRawId(var7x);
            Item var9x = var4x;
            DefaultedRegistry var8x = Registries.ITEM;
            Optional var10000x = ((Registry)var8x).getKey(var9x);
            Consumer<RegistryKey> lambdaLocal11 = var1xx -> {
               String var10001xx = recoveredText$3();
               RegistryKey var2xx = var1xx;
               Identifier var3xx = var2xx.getValue();
               String var6xx = var3xx.toString();
               String var5xx = var10001xx;
               JsonObject var4xx = var3x;
               var4xx.addProperty(var5xx, var6xx);
            };
            Optional var10x = var10000x;
            var10x.ifPresent(lambdaLocal11);
            MioType1128.MioType1129 var12x = var2x;
            if (var12x.b() != null) {
               String var10001x = recoveredText$4();
               MioType1128.MioType1129 var13x = var2x;
               String var16x = var13x.b();
               String var15x = var10001x;
               JsonObject var14x = var3x;
               var14x.addProperty(var15x, var16x);
            }

            JsonObject var5x = new JsonObject();
            String var25 = recoveredText$1();
            Integer var19x = var1x;
            String var18x = var25;
            JsonObject var17x = var5x;
            var17x.addProperty(var18x, var19x);
            var25 = recoveredText$2();
            JsonObject var22 = var3x;
            String var21 = var25;
            JsonObject var20x = var5x;
            var20x.add(var21, var22);
            JsonObject var24 = var5x;
            JsonArray var23 = var4;
            var23.add(var24);
         };
         Map var14 = var10000;
         var14.forEach(lambdaLocal15);
         MioType1128 var16 = var3;
         String var20 = var16.getName();
         JsonArray var19 = var4;
         String var18 = var20;
         JsonObject var17 = var1;
         var17.add(var18, var19);
      }
   }

   @Override
   public void fromJson(JsonElement var1) {
      JsonElement var15 = var1;
      if (var15.isJsonObject()) {
         JsonElement var16 = var1;
         JsonObject var2 = var16.getAsJsonObject();
         String var18 = recoveredText$0();
         JsonObject var17 = var2;
         if (var17.has(var18)) {
            String var20 = recoveredText$0();
            JsonObject var19 = var2;
            JsonElement var21 = var19.get(var20);
            String var10001 = var21.getAsString();
            int var24 = 925213440;
            String var23 = var10001;
            MioType0327 var22 = this;
            var22.m$$KZr3HDpF6arUnRLadj8EliDG8Wy9WPvRVp11gblqi4cAMSJpjsmA3rlMwtYuWeYYwVtMeqTc9ec344m8QsYiejMOceOorV8zW(var23, var24);
         }

         JsonObject var25 = var2;
         Set var26 = var25.entrySet();
         Iterator var3 = var26.iterator();

         while (true) {
            Iterator var27 = var3;
            if (!var27.hasNext()) {
               return;
            }

            Iterator var28 = var3;
            Entry var4 = (Entry)var28.next();
            Entry var29 = var4;
            JsonElement var30 = (JsonElement)var29.getValue();
            if (var30.isJsonArray()) {
               Entry var31 = var4;
               MioType1128 var5 = new MioType1128((String)var31.getKey());
               Entry var32 = var4;
               JsonElement var33 = (JsonElement)var32.getValue();
               JsonArray var34 = var33.getAsJsonArray();
               Iterator var6 = var34.iterator();

               while (true) {
                  Iterator var35 = var6;
                  if (!var35.hasNext()) {
                     MioType1128 var76 = var5;
                     MioType0327 var75 = this;
                     var75.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var76);
                     break;
                  }

                  Iterator var36 = var6;
                  JsonElement var7 = (JsonElement)var36.next();
                  JsonElement var37 = var7;
                  if (var37.isJsonObject()) {
                     JsonElement var38 = var7;
                     JsonObject var8 = var38.getAsJsonObject();
                     String var40 = recoveredText$1();
                     JsonObject var39 = var8;
                     if (var39.has(var40)) {
                        String var42 = recoveredText$2();
                        JsonObject var41 = var8;
                        if (var41.has(var42)) {
                           MioType1128.MioType1129 var9 = null;
                           String var44 = recoveredText$2();
                           JsonObject var43 = var8;
                           if (var43.get(var44) instanceof JsonObject var10) {
                              String var46 = recoveredText$3();
                              JsonObject var45 = var10;
                              if (var45.has(var46)) {
                                 int var79;
                                 try {
                                    String var48 = recoveredText$3();
                                    JsonObject var47 = var10;
                                    JsonElement var49 = var47.get(var48);
                                    var79 = var49.getAsInt();
                                 } catch (NumberFormatException var77) {
                                    String var51 = recoveredText$3();
                                    JsonObject var50 = var10;
                                    JsonElement var52 = var50.get(var51);
                                    String var13 = var52.getAsString();
                                    DefaultedRegistry var10000 = Registries.ITEM;
                                    String var53 = var13;
                                    Identifier var55 = Identifier.of(var53);
                                    DefaultedRegistry var54 = var10000;
                                    Item var14 = (Item)var54.get(var55);
                                    Item var56 = var14;
                                    var79 = Item.getRawId(var56);
                                 }

                                 String var12 = null;
                                 String var58 = recoveredText$4();
                                 JsonObject var57 = var10;
                                 if (var57.has(var58)) {
                                    String var60 = recoveredText$4();
                                    JsonObject var59 = var10;
                                    JsonElement var61 = var59.get(var60);
                                    var12 = var61.getAsString();
                                 }

                                 var9 = new MioType1128.MioType1129(var79, var12);
                              }
                           }

                           String var63 = recoveredText$2();
                           JsonObject var62 = var8;
                           if (var62.get(var63) instanceof JsonPrimitive var78) {
                              JsonPrimitive var64 = var78;
                              if (var64.isNumber()) {
                                 JsonPrimitive var65 = var78;
                                 var9 = new MioType1128.MioType1129(var65.getAsInt(), null);
                              }
                           }

                           if (var9 != null) {
                              int var67 = -968382808;
                              MioType1128 var66 = var5;
                              Map var81 = var66.m$$u6pcczs28HtZlKofrrYOJMxES7UZPnagNIQT6lhS5UihnJm98nbc4CBhK4GY0rXJhKbyx4dAHQZhpVk9y8GO6YdUNkPXc1Ckx(var67);
                              String var69 = recoveredText$1();
                              JsonObject var68 = var8;
                              JsonElement var70 = var68.get(var69);
                              int var71 = var70.getAsInt();
                              Integer var82 = var71;
                              MioType1128.MioType1129 var74 = var9;
                              Integer var73 = var82;
                              Map var72 = var81;
                              var72.put(var73, var74);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public String getConfigName() {
      return recoveredText$5();
   }

   public MioType1128 m$$VqkLMYxPANuqXlFEl9puS7SI2xd73fkxWdYVzd7SXuJonGle8e6wAc8RRnNsba0ajkXyS0lIDzjrQxy7rojSlRdyj30d0XUuo(int var1) {
      if (this.m$$NLML0WTrKF4nOfdOHCHVW8aEY5OAJsb3q03Vg15BEAHhZ8RkmHzC1o24sw0o8CNwWngXJICzFXXgSH15bD5FUXxI7Hx72pK4g == null) {
         return null;
      }

      Predicate<MioType1128> lambdaLocal3 = var1x -> {
         MioType1128 var2x = var1x;
         String var10000x = var2x.getName();
         String var4x = this.m$$NLML0WTrKF4nOfdOHCHVW8aEY5OAJsb3q03Vg15BEAHhZ8RkmHzC1o24sw0o8CNwWngXJICzFXXgSH15bD5FUXxI7Hx72pK4g;
         String var3x = var10000x;
         return var3x.equalsIgnoreCase(var4x);
      };
      MioType0327 var2 = this;
      Optional var10000 = var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal3);
      Object var5 = null;
      Optional var4 = var10000;
      return (MioType1128)var4.orElse(var5);
   }

   public void m$$KZr3HDpF6arUnRLadj8EliDG8Wy9WPvRVp11gblqi4cAMSJpjsmA3rlMwtYuWeYYwVtMeqTc9ec344m8QsYiejMOceOorV8zW(String var1, int var2) {
      this.m$$NLML0WTrKF4nOfdOHCHVW8aEY5OAJsb3q03Vg15BEAHhZ8RkmHzC1o24sw0o8CNwWngXJICzFXXgSH15bD5FUXxI7Hx72pK4g = var1;
   }

   public void m$$ZaZccgCA21KGOaD41lFWCaT8L0S80EWIqcBgYi7KocFID0y57fwfpa7lLPFOy8EHhCOM9fSV7pyn61qmuPOqvfjZ9fnSgsKTn(String var1, int var2) {
      MioType0327 var7 = this;
      List var10000 = (List)var7.getRegistry();
      Predicate<MioType1128> lambdaLocal9 = var1x -> {
         MioType1128 var2x = var1x;
         String var10000x = var2x.getName();
         String var4x = var1;
         String var3x = var10000x;
         return var3x.equalsIgnoreCase(var4x);
      };
      List var8 = var10000;
      var8.removeIf(lambdaLocal9);
      MioType1128 var3 = new MioType1128(var1);
      int var4 = 0;
      ClientPlayerEntity var10 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      PlayerInventory var11 = ((PlayerEntity)var10).getInventory();
      DefaultedList var12 = var11.getMainStacks();
      Iterator var5 = ((AbstractList)var12).iterator();

      while (true) {
         Iterator var13 = var5;
         if (!var13.hasNext()) {
            MioType0327 var25 = this;
            var10000 = (List)var25.getRegistry();
            MioType1128 var27 = var3;
            List var26 = var10000;
            var26.add(var27);
            int var28 = -1792452192;
            int var10002 = (Integer.reverseBytes(var28) ^ var2 - 37) + 43 << 16;
            int var29 = -1792452192;
            int var30 = (var10002 | (Integer.reverseBytes(var29) ^ var2 - 37) + 43 >>> 16) ^ 1209393429;
            int var33 = Integer.reverse(var30) - 37;
            String var32 = var1;
            MioType0327 var31 = this;
            var31.m$$KZr3HDpF6arUnRLadj8EliDG8Wy9WPvRVp11gblqi4cAMSJpjsmA3rlMwtYuWeYYwVtMeqTc9ec344m8QsYiejMOceOorV8zW(var32, var33);
            return;
         }

         Iterator var14 = var5;
         ItemStack var6 = (ItemStack)var14.next();
         int var16 = ((1528797815 - (protectionSeed ^ var2) ^ var2 + 31) >>> 13 | (1528797815 - (protectionSeed ^ var2) ^ var2 + 31) << 19) ^ 1209393405;
         MioType1128 var15 = var3;
         Map var34 = var15.m$$u6pcczs28HtZlKofrrYOJMxES7UZPnagNIQT6lhS5UihnJm98nbc4CBhK4GY0rXJhKbyx4dAHQZhpVk9y8GO6YdUNkPXc1Ckx(var16);
         int var17 = var4;
         Integer var10001 = var17;
         ItemStack var18 = var6;
         Item var19 = var18.getItem();
         int var10004 = Item.getRawId(var19);
         int var21 = (-535399543 - (protectionSeed & ~var2) ^ ~var2) - (protectionSeed & var2);
         ItemStack var20 = var6;
         MioType1128.MioType1129 var24 = new MioType1128.MioType1129(
            var10004, m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(var20, var21)
         );
         Integer var23 = var10001;
         Map var22 = var34;
         var22.put(var23, var24);
         var4++;
      }
   }

   public static String m$$waYbNNwm92SjuoS3ODpNIge20CKqghvrxxGnWtqF2q4MLZ5gXYqeN9at0UCtbH2vufq9tKhpwnS5HYoSou83tgm1mrqmuP5lJ(ItemStack var0, int var1) {
      ComponentType var5 = DataComponentTypes.POTION_CONTENTS;
      ItemStack var4 = var0;
      PotionContentsComponent var2 = (PotionContentsComponent)((ComponentHolder)var4).get(var5);
      if (var2 != null) {
         ArrayList var3 = new ArrayList();
         Consumer<StatusEffectInstance> var10001 = var1x -> {
            StatusEffectInstance var2x = var1x;
            String var10001x = var2x.getTranslationKey();
            StatusEffectInstance var3x = var1x;
            String var5x = new MioType1511()
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3x.getAmplifier() + 1)
               .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var10001x)
               .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$6());
            List var4x = var3;
            var4x.add(var5x);
         };
         int var6 = ((2103885254 + (protectionSeed ^ var1) ^ 21) >>> 10 | (2103885254 + (protectionSeed ^ var1) ^ 21) << 22) - (var1 << 14) ^ 9448385;
         float var9 = Float.intBitsToFloat(var6);
         Consumer<StatusEffectInstance> lambdaLocal8 = var10001;
         PotionContentsComponent var7 = var2;
         var7.forEachEffect(lambdaLocal8, var9);
         Function<String, String> lambdaLocal10 = var0x -> var0x;
         Comparator var12 = Comparator.comparing(lambdaLocal10);
         ArrayList var11 = var3;
         var11.sort(var12);
         ArrayList var14 = var3;
         String var13 = "";
         return String.join(var13, var14);
      } else {
         return null;
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   static {
      String[] var0 = new String[]{
         "=\u008d\u0086&",
         "Vv\u00b8[",
         "\u0015M>\u0085",
         "\u00eb\u009d\\$",
         "\u0093\u00fbR",
         "\u0010x\u007f\u00a6\u00b6\u0086k",
         "\u008c\u00a0\u00ec\u00bd\u00c4\u00e5%",
         "\u008es\u00a3Y\u00a0\\\u008c\u00c3\u00e2",
         "\u00c0\u00a5j!",
         "0\u00ae",
         "\u00df\u0095g\u009e",
         "\u0082v"
      };
      c = var0;
      String[] var1 = new String[12];
      d = var1;
      long[] var2 = new long[]{
         -5208251510646018841L,
         2639302428091996843L,
         -60008885513545381L,
         3848018457021405592L,
         359869917881660002L,
         7431344681786606588L,
         3669058356932692697L,
         -7560647902937734380L,
         -4532874048119441926L,
         -5689027950508092010L,
         460583315900153169L,
         2628345482621324998L,
         -7001351436304546924L,
         9174269906951437661L,
         -6716166256963222889L,
         446747732951723803L,
         8375984186185303926L,
         -1412571261280927513L,
         -8236128564473994189L,
         -6360727464160196535L,
         1338077196831312867L,
         -5370049267024837041L,
         -8854203389591533702L,
         5260867561630410418L,
         -3716425477592742544L,
         -2939427192864730675L,
         -6376104483967597329L,
         5133453537037695306L,
         -587582386466649964L,
         5427799262536559099L,
         3887853956227819373L,
         4414212824208336952L,
         -3512693290807774436L,
         5984022473236559544L,
         -2528120599773619433L
      };
      e = var2;
      Integer[] var3 = new Integer[35];
      f = var3;
      Object[] var4 = new Object[]{
         "H>\u001eK\u0003XF7YC\u0004C\u000b6\u0014\u0002\u0010vS\u000fZ\u0017ZNb(r^^QN\bcr9AI(@u\"QP0J`\u0019{n3\u0001S\u0019D@nFD\u000bqR\u0015[a\u0001{Lbbe=cJ\u000f\u007fU-_P\u0019\bQ:@b\u0012\u0001G<P\u0017.dj2AK*TTR}\u00159i_^\u000f\u001d\u001crW0",
         "d\u0016\u0007\u001c0\u0006z\u001e\u001dSx\u0006`\u0014\u0005\u0014q\u001d '\u0003\u0018z\u001am\u0016\u0005\u0018",
         "\u0017!p|%\u0007\t)j3D\u0002\t)isj\u001e",
         "l,)-{\u007fg#8b\u001aql(<8",
         "3\u001c\u0005\u001dzx-\u0014\u001fR\u001dy<\u000f\u0012\b;\u007f",
         "x:?\rz\u000bf2%B\u0017\u0011~7,\u000f \u0017}5",
         "9\u0007\u0003\u0007K\u00055\u000f\u0002L\u0002\r)\u0007\u0000\u0007f\u00195\u0006!KF\u000f9\u001c",
         "\u001bk\u0003Gx%\u0010d\u0012\b\u0005=\u0003c\u001bA",
         "\u000b@ K:8\u0007H!\u0000s0\u001b@#K\u0017$\u0007A\b\t8:\rA9",
         void.class,
         ")_c\f3\u000b7WyCP\u001f3",
         "HyEc(vVq_,`vL{Gkim\fZZAimQm^gt",
         boolean.class,
         "\u007f\u000ej\u0001[kq\u0007-\t\\p<\u0006`HWBx\u001d#\u001eYWx\u001b\u0010Z\u0001fe\u001a\u0013\u0014\u0004CX\u001cs$\u0007rh\u001e3\u0005wmD\u000f>5`OE\u001a--[tj;<\u0016\u007fBv:\f4^c+:++jw^-\u0001\u0014~o`\n\b\u0015{^y$#$`uG\f|8`I%?&Xwj! '%\u0007",
         "44bB\u001c8*<x\r~$-!",
         int.class,
         "r)Fe3\ny&W*S\u0013u*Uv",
         ">E>BfZ M$\r.Z:G<J'Azg'M;Z9A:",
         "\rK\n(\nk\rK\u001dt\u0006d\u0017\u0000\u001dj\u0006q\u0010qI?U0",
         "\u0015\rxk\u0017S\u001b\u0004?c\u0010HV\u0005r\"\u001bz\u0012\u001e1t\u0015o\u0012\u0018\u00020M^\u000f\u0019\u0001~H{2\u001faNKJ\u0002\u001d!o;U.\f,_,w/\u0019?G\u0017L\u00008.|3z\u001c9\u001e^\u0012[A99A&O4.\u0013~2W\n\t\u001a\u007f7f\u0013'1N,M-\u000fnR,qO<42;RK#5OK\u0018\u0015LrR6e\u001b2ch*R\u0011\u0000=g\u0016U\r.\u000fW\u0013x\n<02\u001bIJ,\u0015W\nx\u0016\u00187v\t};\u000f\u001bwMU\f\u001d\f6\u000b\r\u000f\u000b\f?)Q5+\u000fLNo\f_#o)^\u001d'\u0005\u007f/d):;H\u001dW\"\u001b\u001bi/H+\u000e uI\u000b6*?K",
         "\u0011Upg\u001e\t\u001d]q,W\u0001\u0001Usg3\u0015\u001dT\\;\u000b\u0007\u000b",
         "\u00177M9\rx\u00177Ze\u0001w\r|Z{\u0001b\n\r\b Y#",
         "(z\u0011[%\f(z\u0006\u0007)\u000321\u0006\u0019)\u00165@PFzT",
         "/\u0001\u0014fS\f/\u0001\u0003:_\u00035J\u0003$_\u00162;Rq\bU",
         "\u0004U+`\u007f2\u000fZ:/\u00180\u001aQ:d#",
         "\"QZ\u000bDd\"QMWHk8\u001aMIH~?k\u001f\u0013\u001f<",
         "\u0001(\u0018>\u00045\u0001(\u000fb\b:\u001bc\u000f|\b/\u001c\u0012^#^m",
         "u\tv\u0011pqu\taM|~oBaS|kh35\u000b+",
         "\u0006pc:Wj\by$2PqExis|h;x=\u0003\bG\" \u0002\u001azm[O\u0018\u0013\u007fP\u0007R#\u0013}s<{ \u001fjM\u0007M!#[S-T~\u0019Xg,L\n\u0019O]\u001dQ\u001c\u0006z\\\u0012o\u0007\u001bmk3Q|`\u000641F#\u0016O\\RC(\"WR!~)oPh; #2{m\u000eS%0t",
         "BO\u0018\u0000wmBO\u000f\\{bX\u0004\u000fB{w_u]\u0019#=",
         "&\u0006+\u00129O(\u000fl\u001a>Te\u000e![\u0015c<&`\u0013\u001b\u0016\u0004\u000e@L<g$\u0007T\u0019\u001e\u0018}$a\u0014)q9Tr\u000beN)\u0010m)\u0019e\u0005\u0005c8\u0012o\tTp\u0015\u0012o\u0013'b\u00151s8\u0002Q8\u0011w\u000e\u0014lG\u001di\u001a\u0001n>\u001a\u0017y\u0004m)fy?3O\u00137F\u007f622\u001cE\u001fZ@2\u0011",
         long.class,
         "UE\u0012[\u007f\u001bKM\b\u0014\u001c\u000fO\u0000!T%\u001cF",
         "8\u0015Y\u0007\u0011~&\u001dCHln&",
         "3jfR+^=c!Z,Epbl\u001b#Eg:~\t\u0014|\u000fe0O6u\u0016V\u0011})\u0000;> rqfgC2uq~/[&N4Sh_\"F*|'9+u\u0001Z0~\u0000R$y\u0014H\u0004Nud<a~q-I&X\u000eo.\u00036z\u0003I/T-v\u0010T7|'v.x\u0018[-Z+{\u0018",
         "Q\u007f7b2x_vpj5c\u0012w=+<@pHkz\u0012ArB,K?FL}SW\u000f\"J^J\\jAQCnm6_lMiknEupiy\u0019[\u007fcn~\u001fyr.nb1pPL\\a\"XJYL\u007fk{ijcb\u0011e\u000e\u007fIE\b@IQ |#TH#v[\u0019!In_V)",
         "g\u0012+Iqmk\u001a*\u00028ew\u0012(I\\qk\u0013\u0016\u0015\u007fom\t/\u0011s",
         "9\u001b\tVM[9\u001b\u001e\nAT#P\u001e\u0014AA$!L@\u0014\u0006",
         float.class,
         "\u001dPs&0O\u0016_biXO\u0018Pq",
         "wM)rQ\\iE3=<Fp\\>a\u001e]r^",
         "6IY@\u0012\u001b(AC\u000fZ\u001b2K[HS\u0000rnZO_\u001a5GA",
         "dV}Y]\u0017dVj\u0005Q\u0018~\u001dj\u001bQ\ryl0D\u0003O",
         "\u0014\u000fR6'\u001d\u001f\u0000CyJ\u0019\u001f\u001cw2x\u0004\u001b\u0000G2",
         "kxy*|\u0011`whe\u001b\tdkn)>\u0018",
         "W\u001cZB\u0004\u0016W\u001cM\u001e\b\u0019MWM\u0000\b\fJ&\u001f^PL",
         "\u0015\u0006\u007fu;@H\u0002kqJ\u001eB9xs1\u0012J\u001d\u0002u%\u001a\\\u001apwpGQa<x6\u0016]\fmx-F,",
         "t\u0007\u001fZ\u001a~,R\tW%q\"O\u001b3\u001f}t\\\t\b\u0018'4\u0004g",
         ")\u0015\\&rfp@\u0001%\u001fi,F=su;#D\u0006t/{{*\r.&`*O\\/`<@",
         "s\r+s\"\u0002lI*wD\roK\u001at8\u0017UP\u001eq#\u0005u79p'\to^5u5\u001e\tN6+/\\fW)yxl",
         "9f&\r\n\u0004:}z[z\t\u007f@aV\u001c/n`wZ\u0006h4e#Q\u0010\rede\rz",
         "\u0002:&Ek\u001d\u00056\"A\u000e/%0\u0014ho\u0016\u000e+xc3D\u001f\b\u001a}1$8/!BkE\\\b\"K\u007fE8\b\u007fYG&\u0010\u0016\u0015\u0004q$(\u0005,Rs\u0019#v/\u0005@\u0010//\nCB\u00078'\u0018eV\u0006>\u0018tsJ\u0018!w'C|\u0013]\u000b\"d^;\u000fq\u0014bN\u0016+\u000f5\u0000N\r\u0001\u0004\u00059k@\f6,\u00041\u0014\u00019EPk\u001e\u0004.,\\n\f\u0013H",
         "5lsv\u000f==jfcl;;\u007fbz\u0000\tk3<,P^*b8#Q=o;svld<8asWcfx9\u001d",
         "(_\u0007L\u000fLrV\u0004\u0014aD5]\u0019A\u001dB30X\u0010\u0019LvY\u0000E\u000fAI",
         "$kQ\nB_'p\r\\2\\ts$MpH~i$LHZh\u000f\u0000YI\nz7\rX\u000fV\u0019",
         "\u0017\u0018)}\u001a\u0012NMt~w\u0015\u0002J2{\u000b\u0013\u0004's*\u000f\u001dAN+\u007f\u0019\u0010~",
         "7A:~MFo@(.r\u0013gW\u000fe\u0015\u0002fA+nrGdA%uK@bJ<\u001fO\u0015qI=&H\u0013zPW!\u0014\u0006bJ:p\u0014\u001d2;",
         "\u0018p\u001fNRxKfF\u0013(~\u001eh\u0018\u0012DLM/EN\u0015\u001b\u001c\u007f\n\u0010XzL*\u0014\u0013(!\u0019/\u001b\u001b\u0013&CoCu",
         "$1sO#r|0a\u001f\u001c.q0\u001e\u0013s4j!'\u0014u?sK.I%.r.\u007fHcr\u0018",
         "\u0013hj\bX\u0017J=7\u000b5\n\u001d-wgO\u000b\u000b9s\u0000UN\u0017/\u000bYS\r\u0013&f\bS\u0016CW",
         "2o)QN+%c{H2-'otD^\u001fw,(\u001b\bH!|qSI:#),^21,-\u007f\u0013](3\u007f(#\f.6zeN].-*\u0014",
         "WiiRO@\u000fh{\u0002p\u0015\u0007\u007f\\I\u0017\u0004\u0006ixBpA\u0004ivYIF\u0002bo3\u001a\u0012\u0019k`W\n\u001e\u0006#\u0004\r\u0016\u0000\u0002bi\\\u0016\u001bR\u0013",
         "?P4-\u001b}o\u0005*.ky=G&/\u0007Kn\u0003xuW\u001cmT<:\u0001%jR7#ks;I#8\n#nW H",
         "L\u0015@ya\u0001F\u0017\u0010l\u0011Y\u0007\u0003p\\@Wy\u0012J@w]KLE|pAe~uy]FwA\u0010ql\u0006gdu`]ZSFTcXwDjU'p@V}\u0014a(C@}\u001dCty`~n$J@\u0014RMC{Qlt]EAeqJjwrnPjKEmgEQW#.zaNi\u001cvY\u001bS\u0010&cBUD,,v\u0005KEI}wC\u0017/",
         "t#\u0019&\u0018\u0016w8Eph\u0015$;la)\u001c5GL\u007f\u000b\u001f/.@z\u0019\bI",
         "3f\u0002wq\u0019r5S`\u0018Jk-\u007fbsD\fg\u000el#@nmSe\"$21NbiIc1U2\u0018",
         "2.k\u001f~dj{}\u0012Am`mU\u001b1q\t&tO!glwu\t}\r",
         "SO\u0013?bqPB\u0015;\\fP\u000fJc0T\u0002C\u00159\\jX\u0010Ob5f]\u0002X\u00042?\u0004H\u0014v12\u0002L*",
         "pwUN+\u0010x`@]I\u0019,nhJ,\u001bA/AY;\u001cx(GR\"v",
         "\u0006O\u001b:\u001bb\u0005TGlko@i\\a\rGAQNwk>\\\u0012Gl\u000eo]T\u001b\u0006",
         "\u0017\\p2|*\u000fF?6\u001dp\u0004Jo2qBT\u000b?k\u001d(\u0006L}?$/\u0000GdU",
         "T]x;iN\\[m.\nHZNi7fz\b\u00031a\nC\u000b\u000b2nx@\u0006\r6P",
         "\u0015\f6Nlw\u0016\u00010JR`\u0016Lo\u0012>RD\u0000?MRkG\t4K hJ\u000f0u;`\u0018Ui\u001c7e\nB\u000f",
         "\u0011r\\\br\f\u00067Z\b\u0018\u001e\u0017iM\u0017_\u000e~dU\u0019}\u0006\u0017hP\u000bj`\u0011r\\\br\f\u00067Z\b\u0018",
         "jWh;U\u00063\u0002588\u001an\rn*U!mhw*\u0004\u00192\u0004fj\u0005`3\u000f04R\u0005b\u000evh8",
         ".I\fOI\u007fsM\u0018K8'mc\u0015_U@-DJGV{*\u001e\n\u001f8z}\u0015\u0012J\u0003}'UJ$",
         "Y,05\nr\n:ihpt_47i\u001cF\byn7K\u0011\b\"lm\u001e*\u000fx,5p(U5<\u007fOuQ!8\u000e",
         "x(9p\u001df\u007f.2iw2<:*f\f\u001e*!$x\u001a\u0014,<.\u0002J0?5);M64,C2\u0010f%-&c\u0011 yG",
         "g\u0000\u001b\bC\u000b?\u0001\tX|^7\u0016vT\u0013M)\u0010OS\u0015F0zK\r@\u000b+\u0016H\u0016\u001c][D\u0010\u0015\u0015F6\u0015\u0010\u000eE7",
         "VIt\u000e\u001fW\r\u001c?X#\u000eZ\r/XO<\tNr\u0004\u0018kV\u001e+[M\u0002\f\u0017(\u0003#",
         "bx\u0014pU2#+Eg<w 5$6V4>'\u001f1\ftfI\u001ef\u0007l3r\u0019<G4]sN7_aft\u0014w\u0007\u000f",
         "MX\u0016pp~Z\u001d\u0010p\u001ahOY\u0017xa\u007f\"N\u001fa\u007ftKB\u001ash\u0012KB\u0019g|{GG\u000bp\u001a",
         "D\u0013\u001aZB5\u001c\u0012\b\n}f\u0015\u0015w\u0006\u0012s\n\u0003N\u0001\u0014x\u0013iJ_A5\b\u0005ID\u001dcx",
         "\u0005qOm9L[r\u0004lPL\rl5~!#ZzMp>\u0018] \r(P",
         "`|g\u0013\u0004lh~:\u0017jll~=\u0017\u0006^:;`LZ\t`:fAV5;o-\u0017j",
         "ShI\u0018V)[\u007f\\\u000b4*N!OKL$\t\u007fIO\u0004\u000f\u001e_V6S!\u0018wc2v\n\u0012@iJi\u001d:k[\u001ar\u000e;Q\f\u0011T\u0014_PS\u0015R\r\u0007<\u0002\u0013^$^Fx\u0015ws-\\\n\u000fd\r\u0002NX\u0004Ds\u000eDr,f/\u001aSQDE\u007f-J\f$X\u0012$nj%_v)nBu]*\u0001hT\u001cQ/\u0013\u007f2J\u0005\u007f\u001ed\u000f\u000bV.\t\r",
         "\fj?\u0001@g\\?!\u00020z\u0004Z1\u001eQ`\f\u0001p\u000bJt\t8w\rAmc",
         "y9~K<Tz\"\"\u001dLW)!\u000b\f\u000eC#;\u0005\u001d.U/!BK6U%b~\u00137Gu]",
         "?\u0011C>2u(TE>Xc=\u0010B6#t\u001a\u001fS!#\u00199\u000bL)>p5\u000e^>Xp5\rJ*1|0\u001f]L",
         "\u001c}qSK:O-v1Ri_NJ`\\\u0017NtVWV%\u0010{jPJ\u000b\"Ko}M\u0019\u001d.gL\r\t8Kv}Q=\u001ajux|*6k1PK8!*w\bH.!#UTr\u000e\"P2jKz\u000esU[Z\u0002(cSan\u001f\u0016TaRe>6uSMl+\ri5\u000eq\u000f\u0012W\nOIy\n#f^\txs+mL\\4LviXXE",
         "8h,\b,\u000e;sp^\\\rhpYO\u0007\u001e\u007fmv[\\_jvb^eXl}{4",
         "\u0012\u001aWF\u000f5\u001a\u0010IOre\u000b\u0006AC\u000ec\rk\u0000\u0012\nmH\u0002XG\u001c`w",
         "W==YF\u0001\u0004m:;U\u0013D\b+T[\u0005D(7;\u0006E\b16@G\u0001\u0001kF",
         "\u0005ivm\ts\u001b`x2c.\u0006q'h\u000f\u001cQ<~0\\K\u0004f5j\u0013*T3+ic",
         "M\u0016>'n7\u0015\u0017,wQf\u0017\u0010)7\nf\rl67=g\f]>=#nq",
         "\u0010Mq\u000b*%\n\bm\u001dR)\rRx\f(#\fX\u0000\u0019i.\u0010X{\u0004(\u007f\u00127z\u001f#,\u0012P`Z?:j",
         "sy\u001dN\u0012WveG\u0012r\u000fp\\[\u001a\u0018\u0003q\u001a\u0016\u0018K\u000ea\u007fG\u0019\rR\u000b",
         "h#\u001dZ\u0004\u0001m?G\u0006dW}<o\u0010%^l@O\u000e\u0007]v)C\u000b\u0015J\u0010",
         "\u0002WZ|2Y\u0005QQeX\u0002XYF\u000e$\u0012\u0007@J1c\u0003[W p`\u0001@\u0000Bta\u0019D8\u001da\"\u0012U\u0001\u001ag)\u000b?",
         "Q=mv`?P<w:\u00041\u0011saw`1V\u000em3A\bm\u0005jwn.deCeb\u0019z\u0019\u007fm^\u000fs\u0000~Lx\u001b\f s{};\u0007#l6?nA?*5jnG`n`4-}?Lqd\rw%nN~\u0010M\u0002Mmd;L\u001aJ;V\u0006f\u0010pzJ?e\u001b)O]>m%c\u000b9;G-y2>=L4\u0013",
         ")'v;)\u0010w$=:@\u0010!:\u0011,$\u0002!Fu/{\u001c\"}ru;DL",
         "pHqb\fmhR>fm7c^nb\u0001\u00053\u001f15m;kAkc\u00047nS|\u0005",
         "CY47*\u0015NXrkIDBZO3-\u0011\u0012F#06MD6qh5D_[ h.\u0014.",
         ")wf,bG(v|`\u0006Ii9y+zq\u001aI]n[w\tIA3o\u001c\nda\u001cXW\fV]4tU\u007f.W17s\"Q)\r_U&o!?6O\u0002)\u007f\u0016}\u0012<py\u0014xU'xW\u001eZE)oR/\u007fr\bQ_j|M\nvX\u0001Kf%Ni\u0017an|jU\u001f8Q;rfQoI&p~8cL4g\u0018",
         "P\\\u0003\"QsY\u0006\u0000.>w\u001fH\u007f\u0019D)s(D\u0005\u0000{I9Z\u0011z{_\u0006\f\u0006Zs\u007f+\f\u0014O#l<B\u0011`j\n]S!ZkRXW\u0002{Iq\u001c^0[[\b\u001eX\u000eAnb\u0019c&oCL:@\u000eSko\u000f\r&U)\u000fXY{gib\u0005Q){UX\t{,DL\u0003\u0016cK\u0003}I\u0016Vr\u0004{B\u000f<\"[qV\u0002U.^cAd\u0002-B{B\tS-Y+3",
         "}H*;rnt\u0012)7\u001dj2\\j;LeX6j7,5E\u0012h5F4Y<m\u0014\\`sJ-\u0019^vq\u0010k(m\u007fQ\u0016J.dA$\t)\u0017Y]#\u001fE\u0003dbXA|.%RU\f\u007f\u0012'qc\u001elcaL~\bj4F2^!r\tzr.Ki=x6{\nl7`W#\u0014WR~`o\u001bv1vfz\u000e\u0015;xl{\u0016|7}~lp(=g}tI/;ld\u001e",
         "BH<2#\u0003OIzn@ZSJ=b<\\U'|38R\u0010N$f._/"
      };
      g = var4;
      String[] var5 = new String[107];
      var5[9] = "java/lang/Void";
      var5[12] = "java/lang/Boolean";
      var5[15] = "java/lang/Integer";
      var5[31] = "java/lang/Long";
      var5[38] = "java/lang/Float";
      h = var5;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "current";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "slot";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "item";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "id";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "data";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "kits.json";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "\u0001 \u0001";
   }
}
