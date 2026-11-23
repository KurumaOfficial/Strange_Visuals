package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class QueueComponent extends MioType1309 {
   public QueueComponent() {
      super(recoveredText$0());
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      Command var3 = var1x -> {
         String var2x = recoveredText$1();
         Text var10000 = Text.of(var2x);
         int var4 = -1963865850;
         QueueComponent var3x = this;
         MessageSignatureData var6 = MioType0941.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(
            var3x, var4
         );
         Text var5 = var10000;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5, var6);
         String var10001 = recoveredText$0();
         int var10 = -1235576935;
         Object var9 = null;
         String var8 = var10001;
         QueueComponent var7 = this;
         CompletableFuture var13 = var7.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
            var8, (String)var9, var10
         );
         BiConsumer<JsonObject, Throwable> lambdaLocal12 = (var1xx, var2xx) -> {
            Object var3xx = null;
            if (var2xx != null) {
               Throwable var7x = var2xx;
               var3xx = var7x.getMessage();
            } else {
               try {
                  int var4x = -1337;
                  int var5x = -1337;
                  String var9x = recoveredText$2();
                  JsonObject var8x = var1xx;
                  if (var8x.has(var9x)) {
                     String var11x = recoveredText$2();
                     JsonObject var10x = var1xx;
                     JsonElement var12x = var10x.get(var11x);
                     var4x = var12x.getAsInt();
                  }

                  String var14 = recoveredText$3();
                  JsonObject var13x = var1xx;
                  if (var13x.has(var14)) {
                     String var16 = recoveredText$3();
                     JsonObject var15 = var1xx;
                     JsonElement var17 = var15.get(var16);
                     var5x = var17.getAsInt();
                  }

                  StringBuilder var6x = new StringBuilder();
                  if (var5x != -1337) {
                     String var47 = recoveredText$4();
                     Object[] var10002 = new Object[1];
                     int var18 = var5x;
                     var10002[0] = var18;
                     Object[] var20 = var10002;
                     String var19 = var47;
                     String var22 = var19.formatted(var20);
                     StringBuilder var21 = var6x;
                     var21.append(var22);
                  }

                  if (var5x != -1337 && var4x != -1337) {
                     String var24 = recoveredText$5();
                     StringBuilder var23 = var6x;
                     var23.append(var24);
                  }

                  if (var4x != -1337) {
                     String var48 = recoveredText$6();
                     Object[] var49 = new Object[1];
                     int var25 = var4x;
                     var49[0] = var25;
                     Object[] var27 = var49;
                     String var26 = var48;
                     String var29 = var26.formatted(var27);
                     StringBuilder var28 = var6x;
                     var28.append(var29);
                  }

                  StringBuilder var30 = var6x;
                  String var31 = var30.toString();
                  Text var46 = Text.of(var31);
                  int var33 = -1963865850;
                  QueueComponent var32 = this;
                  MessageSignatureData var35 = MioType0941.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(
                     var32, var33
                  );
                  Text var34 = var46;
                  MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var34, var35);
                  return;
               } catch (Exception var44) {
                  var3xx = var44.getMessage();
               }
            }

            if (var3xx != null) {
               Formatting var37 = Formatting.RED;
               String var38 = new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3xx)
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String.valueOf(var37))
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$7());
               Text var10000x = Text.of(var38);
               int var40 = -1963865850;
               QueueComponent var39 = this;
               MessageSignatureData var10001x = MioType0941.m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(
                  var39, var40
               );
               MioType0941.MioEnum0942 var43 = MioType0941.MioEnum0942.MID;
               MessageSignatureData var42 = var10001x;
               Text var41 = var10000x;
               MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var41, var42, var43);
            }
         };
         CompletableFuture var11 = var13;
         var11.whenComplete(lambdaLocal12);
         return 1;
      };
      LiteralArgumentBuilder var2 = var1;
      var2.executes(var3);
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "queue";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "Fetching data...";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "prio";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "regular";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "%d in normal queue";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return ", ";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "%d in priority queue";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "\u0001\u0001";
   }
}
