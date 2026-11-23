package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class PlaytimeComponent extends MioType1309 {
   public PlaytimeComponent() {
      super(recoveredText$0());
      String[] var2 = new String[]{recoveredText$1()};
      PlaytimeComponent var1 = this;
      var1.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var2);
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var10001 = recoveredText$2();
      StringArgumentType var3 = StringArgumentType.greedyString();
      String var2 = var10001;
      RequiredArgumentBuilder var8 = MioType0758.argument(var2, var3);
      Command var5 = var1x -> {
         String var10001x = recoveredText$2();
         Class<String> var5x = String.class;
         String var4x = var10001x;
         CommandContext<?> var3x = var1x;
         String var2x = var3x.getArgument(var4x, var5x);
         String var6x = recoveredText$3();
         Text var10000 = Text.of(var6x);
         int var8x = -1963865850;
         PlaytimeComponent var7x = this;
         MessageSignatureData var10 = MioType0941.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(
            var7x, var8x
         );
         Text var9 = var10000;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9, var10);
         var10001x = recoveredText$0();
         int var14 = -1235576935;
         String var13 = var2x;
         String var12 = var10001x;
         PlaytimeComponent var11 = this;
         CompletableFuture var17 = var11.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
            var12, var13, var14
         );
         BiConsumer<JsonObject, Throwable> lambdaLocal16 = (var2xx, var3xx) -> {
            Object var4xx = null;
            if (var3xx != null) {
               Throwable var7xx = var3xx;
               var4xx = var7xx.getMessage();
            } else {
               try {
                  String var9x = recoveredText$4();
                  JsonObject var8xx = var2xx;
                  if (var8xx.has(var9x)) {
                     String var11x = recoveredText$4();
                     JsonObject var10x = var2xx;
                     JsonElement var12x = var10x.get(var11x);
                     if (var12x.isJsonNull()) {
                        throw new RuntimeException(recoveredText$6());
                     }

                     String var14x = recoveredText$4();
                     JsonObject var13x = var2xx;
                     JsonElement var15x = var13x.get(var14x);
                     int var5xx = var15x.getAsInt();
                     StringBuilder var6xx = new StringBuilder(var2x);
                     String var17x = recoveredText$7();
                     StringBuilder var16x = var6xx;
                     var16x.append(var17x);
                     int var19 = -873912676;
                     int var18x = var5xx;
                     String var21 = MioType1309.m$$AP31BFhbR8NE0cnWyhn3u9tLWcLlbRdl5hK6zNnldx4TCobr56KoxdnkHMNRnu85qgJ5cK7P50qS7JCp8AoARsXtmCe47l8VX(
                        var18x, var19
                     );
                     StringBuilder var20 = var6xx;
                     var20.append(var21);
                     String var23 = ".";
                     StringBuilder var22 = var6xx;
                     var22.append(var23);
                     StringBuilder var24 = var6xx;
                     String var25 = var24.toString();
                     Text var40 = Text.of(var25);
                     int var27 = -1963865850;
                     PlaytimeComponent var26 = this;
                     MessageSignatureData var29 = MioType0941.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(
                        var26, var27
                     );
                     Text var28 = var40;
                     MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var28, var29);
                     return;
                  }

                  var4xx = recoveredText$5();
               } catch (Exception var38) {
                  var4xx = var38.getMessage();
               }
            }

            if (var4xx != null) {
               Formatting var31 = Formatting.RED;
               String var32 = new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4xx)
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var31))
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$8());
               Text var10000x = Text.of(var32);
               int var34 = -1963865850;
               PlaytimeComponent var33 = this;
               MessageSignatureData var10001xx = MioType0941.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(
                  var33, var34
               );
               MioType0941.MioEnum0942 var37 = MioType0941.MioEnum0942.MID;
               MessageSignatureData var36 = var10001xx;
               Text var35 = var10000x;
               MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var35, var36, var37);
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
      return "playtime";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "pt";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "name";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "Fetching data...";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "playtimeSeconds";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "Response data doesn't have a required field: playtimeSeconds.";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "No data for player.";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return " has played for ";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "\u0001\u0001";
   }
}
