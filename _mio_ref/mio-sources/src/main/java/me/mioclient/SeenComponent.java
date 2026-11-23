package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.time.Duration;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class SeenComponent extends MioType1309 {
   private final DateTimeFormatter m$$vjGjOOawJ2azVl4VktzZWzv5xaqQZ6OBhtSiwpAYWhNP6LoSXbzH2OeuRSd81IGXFBbKqOpluwMU5IHkC8jb9ltF0nfUh028W;

   public SeenComponent() {
      super(recoveredText$0());
      String var10001 = recoveredText$1();
      Locale var2 = Locale.ENGLISH;
      String var1 = var10001;
      this.m$$vjGjOOawJ2azVl4VktzZWzv5xaqQZ6OBhtSiwpAYWhNP6LoSXbzH2OeuRSd81IGXFBbKqOpluwMU5IHkC8jb9ltF0nfUh028W = DateTimeFormatter.ofPattern(var1, var2);
      String[] var4 = new String[]{recoveredText$2()};
      SeenComponent var3 = this;
      var3.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var4);
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var10001 = recoveredText$3();
      StringArgumentType var3 = StringArgumentType.greedyString();
      String var2 = var10001;
      RequiredArgumentBuilder var8 = MioType0758.argument(var2, var3);
      Command var5 = var1x -> {
         String var10001x = recoveredText$3();
         Class<String> var5x = String.class;
         String var4x = var10001x;
         CommandContext<?> var3x = var1x;
         String var2x = var3x.getArgument(var4x, var5x);
         String var6x = recoveredText$4();
         Text var10000 = Text.of(var6x);
         int var8x = -1963865850;
         SeenComponent var7x = this;
         MessageSignatureData var10 = MioType0941.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(
            var7x, var8x
         );
         Text var9 = var10000;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10);
         var10001x = recoveredText$0();
         int var14 = -1235576935;
         String var13 = var2x;
         String var12 = var10001x;
         SeenComponent var11 = this;
         CompletableFuture var17 = var11.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
            var12, var13, var14
         );
         BiConsumer<JsonObject, Throwable> lambdaLocal16 = (var2xx, var3xx) -> {
            Object var4xx = null;
            if (var3xx != null) {
               Throwable var11x = var3xx;
               var4xx = var11x.getMessage();
            } else {
               try {
                  String var13x = recoveredText$5();
                  JsonObject var12x = var2xx;
                  if (var12x.has(var13x)) {
                     String var15x = recoveredText$5();
                     JsonObject var14x = var2xx;
                     JsonElement var16x = var14x.get(var15x);
                     if (var16x.isJsonNull()) {
                        throw new RuntimeException(recoveredText$7());
                     }

                     String var18x = recoveredText$5();
                     JsonObject var17x = var2xx;
                     JsonElement var19 = var17x.get(var18x);
                     String var5xx = var19.getAsString();
                     String var20 = var5xx;
                     OffsetDateTime var6xx = OffsetDateTime.parse(var20);
                     ZoneOffset var21 = ZoneOffset.UTC;
                     OffsetDateTime var7xx = OffsetDateTime.now(var21);
                     OffsetDateTime var23 = var7xx;
                     OffsetDateTime var22 = var6xx;
                     Duration var8xx = Duration.between(var22, var23);
                     StringBuilder var9x = new StringBuilder(var2x);
                     Duration var24 = var8xx;
                     int var10x = (int)var24.toSeconds();
                     if (var10x == 0) {
                        String var26 = recoveredText$8();
                        StringBuilder var25 = var9x;
                        var25.append(var26);
                     } else {
                        String var28 = recoveredText$9();
                        StringBuilder var27 = var9x;
                        var27.append(var28);
                        Duration var29 = var8xx;
                        int var59 = (int)var29.toSeconds();
                        int var31 = -873912676;
                        int var30 = var59;
                        String var33 = MioType1309.m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(
                           var30, var31
                        );
                        StringBuilder var32 = var9x;
                        var32.append(var33);
                        String var35 = recoveredText$10();
                        StringBuilder var34 = var9x;
                        var34.append(var35);
                        OffsetDateTime var37 = var6xx;
                        DateTimeFormatter var36 = this.m$$vjGjOOawJ2azVl4VktzZWzv5xaqQZ6OBhtSiwpAYWhNP6LoSXbzH2OeuRSd81IGXFBbKqOpluwMU5IHkC8jb9ltF0nfUh028W;
                        String var39 = var36.format(var37);
                        StringBuilder var38 = var9x;
                        var38.append(var39);
                        String var41 = recoveredText$11();
                        StringBuilder var40 = var9x;
                        var40.append(var41);
                     }

                     StringBuilder var42 = var9x;
                     String var43 = var42.toString();
                     Text var58 = Text.of(var43);
                     int var45 = -1963865850;
                     SeenComponent var44 = this;
                     MessageSignatureData var47 = MioType0941.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(
                        var44, var45
                     );
                     Text var46 = var58;
                     MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var46, var47);
                     return;
                  }

                  var4xx = recoveredText$6();
               } catch (Exception var56) {
                  var4xx = var56.getMessage();
               }
            }

            if (var4xx != null) {
               Formatting var49 = Formatting.RED;
               String var50 = new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4xx)
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var49))
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$12());
               Text var10000x = Text.of(var50);
               int var52 = -1963865850;
               SeenComponent var51 = this;
               MessageSignatureData var10001xx = MioType0941.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(
                  var51, var52
               );
               MioType0941.MioEnum0942 var55 = MioType0941.MioEnum0942.MID;
               MessageSignatureData var54 = var10001xx;
               Text var53 = var10000x;
               MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var53, var54, var55);
            }
         };
         CompletableFuture var15 = var17;
         var15.whenComplete(lambdaLocal16);
         return 1;
      };
      RequiredArgumentBuilder var4 = var8;
      ArgumentBuilder var7 = var4.executes(var5);
      LiteralArgumentBuilder var6 = var1;
      var6.then(var7);
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "seen";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "dd MMM yyyy HH:mm:ss";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "lastseen";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "name";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "Fetching data...";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "lastSeen";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "Response data doesn't have a required field: lastSeen.";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "No data for player.";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return " is online right now.";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return " was seen ";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return " ago (";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return ").";
   }

   // $VF: synthetic method
   private static String recoveredText$12() {
      return "\u0001\u0001";
   }
}
