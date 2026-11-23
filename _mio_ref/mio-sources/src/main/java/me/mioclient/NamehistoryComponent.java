package me.mioclient;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.annotations.SerializedName;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.awt.Desktop;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpRequest.Builder;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

public final class NamehistoryComponent extends MioType0758 {
   private String m$$lqMQkpOJePlf0jJQeNqSsa5OjP4BOtG2kx4ah5r8OXPtZwJACdgDxWq3amagjZhomxfRMV15kEBXVazyCGCNQvziUC0pDADXi = recoveredText$1();
   private String m$$hQUbYtrYprNqGLnSSrRqPTAesNrFi54zf5bD7NmzCEafolqVj0bDKV5e3ZZAPMYri5LRrUAtjvFYOMl5ZX1je7Hf1RV0PHOVJ = recoveredText$2();
   private CompletableFuture m$$yPsYai4PNIFzTGL0t2a4loamcRLQBwacPJZ5LU5BXiPJET78vWC0IuzALVuPys7AFHkMXAbwtUdzpOxUealG9NW9kxQZtxXKC;

   public NamehistoryComponent() {
      super(recoveredText$0());
      this.m$$lqMQkpOJePlf0jJQeNqSsa5OjP4BOtG2kx4ah5r8OXPtZwJACdgDxWq3amagjZhomxfRMV15kEBXVazyCGCNQvziUC0pDADXi = recoveredText$1();
      this.m$$hQUbYtrYprNqGLnSSrRqPTAesNrFi54zf5bD7NmzCEafolqVj0bDKV5e3ZZAPMYri5LRrUAtjvFYOMl5ZX1je7Hf1RV0PHOVJ = recoveredText$2();
   }

   @Override
   public void exec(LiteralArgumentBuilder var1) {
      String var10001 = recoveredText$3();
      MioType1679 var3 = new MioType1679();
      String var2 = var10001;
      RequiredArgumentBuilder var17 = MioType0758.argument(var2, var3);
      Command var5 = var1x -> {
         if (this.m$$yPsYai4PNIFzTGL0t2a4loamcRLQBwacPJZ5LU5BXiPJET78vWC0IuzALVuPys7AFHkMXAbwtUdzpOxUealG9NW9kxQZtxXKC != null) {
            CompletableFuture var3x = this.m$$yPsYai4PNIFzTGL0t2a4loamcRLQBwacPJZ5LU5BXiPJET78vWC0IuzALVuPys7AFHkMXAbwtUdzpOxUealG9NW9kxQZtxXKC;
            if (!var3x.isDone()) {
               CompletableFuture var4x = this.m$$yPsYai4PNIFzTGL0t2a4loamcRLQBwacPJZ5LU5BXiPJET78vWC0IuzALVuPys7AFHkMXAbwtUdzpOxUealG9NW9kxQZtxXKC;
               if (!var4x.isCompletedExceptionally()) {
                  return 1;
               }
            }
         }

         String var10001x = recoveredText$3();
         Class<String> var7x = String.class;
         String var6x = var10001x;
         CommandContext<?> var5x = var1x;
         String var2x = var5x.getArgument(var6x, var7x);
         short var10000 = 667;
         int var10x = -194326810;
         String var9x = var2x;
         NamehistoryComponent var8x = this;
         this.m$$yPsYai4PNIFzTGL0t2a4loamcRLQBwacPJZ5LU5BXiPJET78vWC0IuzALVuPys7AFHkMXAbwtUdzpOxUealG9NW9kxQZtxXKC = var8x.m$$6D2cpufuyZd8bq3MdYyEeEUPfz5UkdGF1EEKNltk96gQaoz9FoZ8oKHdn0HKp2dPssoEtxkhJf9qDbBfrB3TJpYw0aJaRlY3f(
            var9x, var10x
         );
         short var27 = -25619;
         CompletableFuture var10002x = this.m$$yPsYai4PNIFzTGL0t2a4loamcRLQBwacPJZ5LU5BXiPJET78vWC0IuzALVuPys7AFHkMXAbwtUdzpOxUealG9NW9kxQZtxXKC;
         Consumer<List> lambdaLocal12 = var1xx -> {
            MioType0530 var10000x = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
            Runnable var10001xx = () -> {
               List var3xxx = var1xx;
               NamehistoryComponent var2xxx = this;
               var2xxx.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var3xxx);
            };
            byte var4xx = 0;
            Runnable var3xx = var10001xx;
            MioType0530 var2xx = var10000x;
            var2xx.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3xx, var4xx);
         };
         CompletableFuture var11x = var10002x;
         var11x.thenAccept(lambdaLocal12);
         var10002x = this.m$$yPsYai4PNIFzTGL0t2a4loamcRLQBwacPJZ5LU5BXiPJET78vWC0IuzALVuPys7AFHkMXAbwtUdzpOxUealG9NW9kxQZtxXKC;
         Function<Throwable, List> lambdaLocal14 = var1xx -> {
            MioType0530 var10000x = MioClient.m$$wm2KtjPcY83WPUGuNUoJYQOpnn23PyHIASZXgc5ly5wGDki9NPoAVmXAra91PqfoIujYV9bQrWCNslHVZEnDgpfllCY9lKdCq;
            Runnable var10001xx = () -> {
               Throwable var3xxx = var1xx;
               NamehistoryComponent var2xxx = this;
               var2xxx.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3xxx);
            };
            byte var4xx = 0;
            Runnable var3xx = var10001xx;
            MioType0530 var2xx = var10000x;
            var2xx.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3xx, var4xx);
            return null;
         };
         CompletableFuture var13x = var10002x;
         var13x.exceptionally(lambdaLocal14);
         String var15x = recoveredText$11();
         MutableText var25 = Text.literal(var15x);
         int var18x = 748611929;
         String var17x = var2x;
         NamehistoryComponent var16x = this;
         MutableText var20 = var16x.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var17x, var18x);
         MutableText var19x = var25;
         MutableText var26 = var19x.append((Text)var20);
         int var22 = -627233106;
         byte var21 = -3;
         MessageSignatureData var24 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
            var21, var22
         );
         MutableText var23 = var26;
         MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var23, var24);
         return 1;
      };
      RequiredArgumentBuilder var4 = var17;
      ArgumentBuilder var7 = var4.executes(var5);
      LiteralArgumentBuilder var6 = var1;
      var6.then(var7);
      String var8 = recoveredText$4();
      LiteralArgumentBuilder var18 = MioType0758.literal(var8);
      String var10002 = recoveredText$3();
      MioType1679 var10 = new MioType1679();
      String var9 = var10002;
      RequiredArgumentBuilder var19 = MioType0758.argument(var9, var10);
      Command var12 = var0 -> {
         try {
            Desktop var10000 = Desktop.getDesktop();
            String var10004 = recoveredText$3();
            Class<String> var4x = String.class;
            String var3x = var10004;
            CommandContext<?> var2x = var0;
            URL var5x = new URL(
               new MioType1511()
                  .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var2x.getArgument(var3x, var4x))
                  .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$10())
            );
            URI var7x = var5x.toURI();
            Desktop var6x = var10000;
            var6x.browse(var7x);
         } catch (Throwable var8x) {
         }

         return 1;
      };
      RequiredArgumentBuilder var11 = var19;
      ArgumentBuilder var14 = var11.executes(var12);
      LiteralArgumentBuilder var13 = var18;
      ArgumentBuilder var16 = var13.then(var14);
      LiteralArgumentBuilder var15 = var1;
      var15.then(var16);
   }

   private CompletableFuture m$$6D2cpufuyZd8bq3MdYyEeEUPfz5UkdGF1EEKNltk96gQaoz9FoZ8oKHdn0HKp2dPssoEtxkhJf9qDbBfrB3TJpYw0aJaRlY3f(String var1, int var2) {
      Supplier<List> var10000 = () -> {
         String var10000x = new MioType1511()
            .m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var1)
            .m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(recoveredText$7());
         int var6 = -1758344246;
         String var5 = var10000x;
         Builder var7 = MioType1779.m$$at9566VMQjxptDHYYBk1e1hM3W9LzJ3OqTnqvb6PjyhMy6cJCknqHmfHJGLq7Ubn6NoxxWFPl2huKvmesyXkuMyyfGZjsUcDZ(var5, var6);
         HttpRequest var8 = var7.build();
         HttpResponse var9 = MioType1779.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var8);
         String var2x = (String)var9.body();
         String var10 = var2x;
         JsonElement var3x = JsonParser.parseString(var10);
         JsonElement var11 = var3x;
         if (var11.isJsonObject()) {
            JsonElement var12 = var3x;
            JsonObject var29 = var12.getAsJsonObject();
            String var14 = recoveredText$8();
            JsonObject var13 = var29;
            if (var13.has(var14)) {
               JsonElement var15 = var3x;
               JsonObject var30 = var15.getAsJsonObject();
               String var17 = recoveredText$8();
               JsonObject var16 = var30;
               JsonElement var18 = var16.get(var17);
               String var4x = var18.getAsString();
               String var10001 = recoveredText$2();
               Object[] var20 = new Object[]{var4x};
               String var19 = var10001;
               var10001 = var19.formatted(var20);
               int var22 = -1758344246;
               String var21 = var10001;
               Builder var23 = MioType1779.m$$at9566VMQjxptDHYYBk1e1hM3W9LzJ3OqTnqvb6PjyhMy6cJCknqHmfHJGLq7Ubn6NoxxWFPl2huKvmesyXkuMyyfGZjsUcDZ(var21, var22);
               HttpRequest var24 = var23.build();
               HttpResponse var25 = MioType1779.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var24);
               var10001 = (String)var25.body();
               int var28 = -2474750;
               String var27 = var10001;
               NamehistoryComponent var26 = this;
               return var26.m$$cu58nUKM9VceGQB7nT6dSEOjV66ky9rBp3zsl8fIqose9C6Cjd9CGefjvyWLeZIjSWTGv91uX9C9kv51Q3C1tU1WAkPuDt8oB(var27, var28);
            }
         }

         throw new RuntimeException(recoveredText$9());
      };
      ExecutorService var4 = m$$VoHX02lE1NSjuQX7j7w34yJEFLq3cBitL2St6F5J24krGNPGuFebZulLJyxHwJPLhTv5LWAJ1FXjMWcHY8rkDY4XECDkNebsB;
      Supplier<List> lambdaLocal3 = var10000;
      return CompletableFuture.supplyAsync(lambdaLocal3, var4);
   }

   private List m$$cu58nUKM9VceGQB7nT6dSEOjV66ky9rBp3zsl8fIqose9C6Cjd9CGefjvyWLeZIjSWTGv91uX9C9kv51Q3C1tU1WAkPuDt8oB(String var1, int var2) {
      String var4 = var1;
      JsonElement var3 = JsonParser.parseString(var4);
      JsonElement var5 = var3;
      if (!var5.isJsonArray()) {
         return null;
      }

      JsonElement var6 = var3;
      JsonArray var7 = var6.getAsJsonArray();
      List var8 = var7.asList();
      Stream var10000 = var8.stream();
      Function<JsonElement, NamehistoryComponent.MioType1519> lambdaLocal10 = var0 -> {
         Class<NamehistoryComponent.MioType1519> var3x = NamehistoryComponent.MioType1519.class;
         JsonElement var2x = var0;
         Gson var1x = m$$alwY0cYFW7o7cqJ0ucx8W7AcECrcLnFT7IFBrFkoHtNtUrGeNTnz3Ep7kXKbKyFNo94lQAQUdnH9z6kDRwEnP1fWcFN9nnnRR;
         return var1x.fromJson(var2x, var3x);
      };
      Stream var9 = var10000;
      var10000 = var9.map(lambdaLocal10);
      Collector var12 = Collectors.toList();
      Stream var11 = var10000;
      return ((java.util.List) (java.lang.Object) (var11.collect(var12)));
   }

   private void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(List var1) {
      if (var1 != null) {
         try {
            MutableText var2 = Text.empty();
            List var6 = var1;
            NamehistoryComponent.MioType1519 var7 = (NamehistoryComponent.MioType1519)var6.getLast();
            String var10002 = var7.username();
            int var10 = 748611929;
            String var9 = var10002;
            NamehistoryComponent var8 = this;
            MutableText var12 = var8.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var9, var10);
            MutableText var11 = var2;
            var11.append((Text)var12);
            String var14 = recoveredText$5();
            MutableText var13 = var2;
            var13.append(var14);
            StringBuilder var3 = new StringBuilder();
            int var4 = 0;

            while (true) {
               List var15 = var1;
               if (var4 >= var15.size()) {
                  StringBuilder var28 = var3;
                  String var30 = var28.toString();
                  MutableText var29 = var2;
                  var29.append(var30);
                  int var32 = -627233106;
                  byte var31 = -3;
                  MessageSignatureData var34 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
                     var31, var32
                  );
                  MutableText var33 = var2;
                  MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var33, var34);
                  break;
               }

               int var17 = var4;
               List var16 = var1;
               NamehistoryComponent.MioType1519 var5 = (NamehistoryComponent.MioType1519)var16.get(var17);
               String var10001 = recoveredText$6();
               Object[] var37 = new Object[3];
               int var18 = var4 + 1;
               var37[0] = var18;
               NamehistoryComponent.MioType1519 var19 = var5;
               var37[1] = var19.username();
               NamehistoryComponent.MioType1519 var20 = var5;
               var37[2] = var20.m$$XRP6m0vqUtNKuIuOQ74faekzAAiy3uBJ7FIJKaXgDF4M2xh2ootx9qpqLrJiJpmoCVBZ11U2BnBGlPOjJBxzqI9xxfllk0sCG();
               Object[] var22 = var37;
               String var21 = var10001;
               String var24 = var21.formatted(var22);
               StringBuilder var23 = var3;
               var23.append(var24);
               List var25 = var1;
               if (var4 != var25.size() - 1) {
                  char var27 = '\n';
                  StringBuilder var26 = var3;
                  var26.append(var27);
               }

               var4++;
            }
         } catch (Exception var36) {
            var36.printStackTrace();
         }
      }
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Throwable var1) {
      Throwable var2 = var1;
      Throwable var3 = var2.getCause();
      String var4 = var3.getMessage();
      MutableText var10000 = Text.literal(var4);
      int var6 = -627233106;
      byte var5 = -3;
      MessageSignatureData var10001 = MioType0941.m$$XxPaEFHI7lflRsJedq9vMNNTxnJfMkkIm5mKn177LND7R9G9MQRNU5xeQ1KUwgD4RtJWDyhPvH1bRW1CKsCn6waxhkczoANjr(
         var5, var6
      );
      MioType0941.MioEnum0942 var9 = MioType0941.MioEnum0942.HIGH;
      MessageSignatureData var8 = var10001;
      MutableText var7 = var10000;
      MioType0941.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Text)var7, var8, var9);
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "namehistory";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "https://api.minecraftservices.com/minecraft/profile/lookup/name/";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "https://laby.net/api/user/%s/get-names";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "name";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "open";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "'s Name History: \n";
   }

   // $VF: synthetic method
   private static String recoveredText$6() {
      return "%d. %s (%s)";
   }

   // $VF: synthetic method
   private static String recoveredText$7() {
      return "https://api.minecraftservices.com/minecraft/profile/lookup/name/\u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$8() {
      return "id";
   }

   // $VF: synthetic method
   private static String recoveredText$9() {
      return "Player not found";
   }

   // $VF: synthetic method
   private static String recoveredText$10() {
      return "https://namemc.com/profile/\u0001";
   }

   // $VF: synthetic method
   private static String recoveredText$11() {
      return "Loading name history for ";
   }

   private record MioType1519(String a, @SerializedName("changed_at") String b, @SerializedName("hidden") boolean c) {
      private static final SimpleDateFormat m$$uDBdY09SLTCwxn9gEqY8mleW7Tk6063rv2C1UrAcFdaodG6Y8mgDNOOq87ZT7Oil35ZewsT8ILGGyE7uB2PdQ6fnwQbPZfTMk = new SimpleDateFormat(
         "d MMM yyyy HH:mm:ss"
      );
      private static int protectionSeed = 1395103766;
      private static final String[] recordAuxiliary_a;
      private static final String[] recordAuxiliary_b;
      private static final Object[] recordAuxiliary_c;
      private static final String[] d;

      public String m$$XRP6m0vqUtNKuIuOQ74faekzAAiy3uBJ7FIJKaXgDF4M2xh2ootx9qpqLrJiJpmoCVBZ11U2BnBGlPOjJBxzqI9xxfllk0sCG() {
         if (this.b == null) {
            return recoveredText$0();
         }

         String var10000 = this.b;
         String var4 = recoveredText$1();
         String var3 = var10000;
         String var1 = var3.split(var4)[0];

         try {
            String var5 = var1;
            LocalDateTime var2 = LocalDateTime.parse(var5);
            SimpleDateFormat var13 = m$$uDBdY09SLTCwxn9gEqY8mleW7Tk6063rv2C1UrAcFdaodG6Y8mgDNOOq87ZT7Oil35ZewsT8ILGGyE7uB2PdQ6fnwQbPZfTMk;
            ZoneId var7 = ZoneId.systemDefault();
            LocalDateTime var6 = var2;
            ZonedDateTime var8 = var6.atZone(var7);
            Instant var9 = var8.toInstant();
            Date var11 = Date.from(var9);
            SimpleDateFormat var10 = var13;
            return var10.format(var11);
         } catch (Exception var12) {
            return var1;
         }
      }

      public String username() {
         return this.c ? recoveredText$2() : this.a;
      }

      private static Exception a(Exception var0) {
         return var0;
      }

      private static void recordAuxiliaryMethod_a() {
         recordAuxiliary_c[0] = ";(\u0010zf\u00028$\u00035\u0004\u00192(\n_)\u00024\u001d\u000fv-";
         recordAuxiliary_c[1] = "\u0002F49%~\u0001J'vQe\u0006B\u000b<";
         recordAuxiliary_c[2] = "\u001d>\u0014IGH\u001e2\u0007\u00063S\u0019:\u0006l\bH\u0012\u000b\u000bE\f";
         recordAuxiliary_c[3] = "\u0019_#[@\r\u001aS0\u0014'\u0017\u0000J4T\u001a";
         recordAuxiliary_c[4] = "\u0012L\u0002BnD\u0019C\u0013\r\u0013\\\nD\u001aD";
         recordAuxiliary_c[5] = "\u0014d#5g?aD(:vp\u001c\\;=\u007f9t";
         recordAuxiliary_c[6] = "4%9.\u001c\u0006;<;aa\u001b34#*v\u0013*!\t @\u001f?0";
         recordAuxiliary_c[7] = "\"b*\u00183D<j0WYP<f";
         recordAuxiliary_c[8] = "-iW}*.&fF2G*&zryu7\"fBy";
         recordAuxiliary_c[9] = "gz+5%\u0007isl=\"\u001c$r!|\t+}Z`4\u0007^Er@k /e{T>\u0002P<Xa359x(r,y\u0006hlm\u000e\u0005-Dyc\u001f\u000e'H(p2\u000e'R[b2-;y~Q\u001f\r?Ohl`\u0001![}n\u0019\u0006_8xm\u000ez1~OO4+\u000e>J2\u0015\u0000\r^&@\u0015\r";
         recordAuxiliary_c[10] = long.class;
         d[10] = "java/lang/Long";
         recordAuxiliary_c[11] = int.class;
         d[11] = "java/lang/Integer";
         recordAuxiliary_c[12] = "M\u000bXW\u001a/F\u0004I\u0018{!M\u000fMB";
         recordAuxiliary_c[13] = "[Hp;\\zRId]\fld\u0016g0enR\tn4\u001ahX\u0016\u0001d\u0005q\u0006Kmm\u0006zGq";
         recordAuxiliary_c[14] = "!\u0017\u001b[\\J(\u0014\u0010\u001afZ\u007f6\u001c\u0010\u001aO~\u000bzQ\u0000Kd\u0014\u000b\rYT#w";
         recordAuxiliary_c[15] = "\tlAeCI\tl]l?PJ4Pr?\u0010\u000e Zr]\u0010\u000e<S\u000e\u0003\u0010N-Qb\u0000HI`1";
         recordAuxiliary_c[16] = "7\u0018RU\u0018F3\u001e\nSjHl\u0003\u000bD\u0016&6\u0015^A\u0016W{\u001b\r\\j\u001d7\t\u0005Q\b\u001d7\u0015\f-";
         recordAuxiliary_c[17] = "\\aP\f=LU`Dj|OK#Lj:\u001eV7Y\u0006gC\ri!\u0007=WWaK\u000e<C1";
         recordAuxiliary_c[18] = "\u0019G\u001d\\8VTINADI^LH0~AIWNA\"\u0018V\u0010-\r(\u0017HW\\@&DU+";
         recordAuxiliary_c[19] = "V9&f,\u0007P39\t>\tS!3l\t\u0015F4#m9xV9&f,\u0007P39\t";
         recordAuxiliary_c[20] = "4\u0011@+\u0006gmW\u0001,v\u000fN\u0012o\u0006\u00176e\t\u0003\rKdt*a\u0013I\u0004S\rZ,\u0013e7*Y%\u0007eS*\u00047?\u0006{4nj\t\u0004C'W<\u000b9HTTk80D\rq-:'S\u0005c\u000b.&U:\u000f\u001d28JU\\-\u000436)Y\n&\u001bdSo\f66@-Nn6-j&~WI32\u000fT1M<:\u0018>h\u0011lj\u0006S9L-aj";
      }

      // $VF: synthetic method
      private static String recoveredText$0() {
         return "first name";
      }

      // $VF: synthetic method
      private static String recoveredText$1() {
         return "\\+";
      }

      // $VF: synthetic method
      private static String recoveredText$2() {
         return "HIDDEN";
      }

      static {
         String[] var17 = new String[]{
            "\u00ab\u0018",
            "$\u00f8!v\u008d\n,\u001c\u00aa\u00ac#\u008b\b\n-Q_\u0099\u00e5",
            "\u008bO\u00a9\u00de}\u00e6;\u0099\u00a9\u001b",
            "2\u0015C\u0086\u00e1R"
         };
         recordAuxiliary_a = var17;
         String[] var18 = new String[4];
         recordAuxiliary_b = var18;
         Object[] var19 = new Object[]{
            ";(\u0010zf\u00028$\u00035\u0004\u00192(\n_)\u00024\u001d\u000fv-",
            "\u0002F49%~\u0001J'vQe\u0006B\u000b<",
            "\u001d>\u0014IGH\u001e2\u0007\u00063S\u0019:\u0006l\bH\u0012\u000b\u000bE\f",
            "\u0019_#[@\r\u001aS0\u0014'\u0017\u0000J4T\u001a",
            "\u0012L\u0002BnD\u0019C\u0013\r\u0013\\\nD\u001aD",
            "\u0014d#5g?aD(:vp\u001c\\;=\u007f9t",
            "4%9.\u001c\u0006;<;aa\u001b34#*v\u0013*!\t @\u001f?0",
            "\"b*\u00183D<j0WYP<f",
            "-iW}*.&fF2G*&zryu7\"fBy",
            "gz+5%\u0007isl=\"\u001c$r!|\t+}Z`4\u0007^Er@k /e{T>\u0002P<Xa359x(r,y\u0006hlm\u000e\u0005-Dyc\u001f\u000e'H(p2\u000e'R[b2-;y~Q\u001f\r?Ohl`\u0001![}n\u0019\u0006_8xm\u000ez1~OO4+\u000e>J2\u0015\u0000\r^&@\u0015\r",
            long.class,
            int.class,
            "M\u000bXW\u001a/F\u0004I\u0018{!M\u000fMB",
            "[Hp;\\zRId]\fld\u0016g0enR\tn4\u001ahX\u0016\u0001d\u0005q\u0006Kmm\u0006zGq",
            "!\u0017\u001b[\\J(\u0014\u0010\u001afZ\u007f6\u001c\u0010\u001aO~\u000bzQ\u0000Kd\u0014\u000b\rYT#w",
            "\tlAeCI\tl]l?PJ4Pr?\u0010\u000e Zr]\u0010\u000e<S\u000e\u0003\u0010N-Qb\u0000HI`1",
            "7\u0018RU\u0018F3\u001e\nSjHl\u0003\u000bD\u0016&6\u0015^A\u0016W{\u001b\r\\j\u001d7\t\u0005Q\b\u001d7\u0015\f-",
            "\\aP\f=LU`Dj|OK#Lj:\u001eV7Y\u0006gC\ri!\u0007=WWaK\u000e<C1",
            "\u0019G\u001d\\8VTINADI^LH0~AIWNA\"\u0018V\u0010-\r(\u0017HW\\@&DU+",
            "V9&f,\u0007P39\t>\tS!3l\t\u0015F4#m9xV9&f,\u0007P39\t",
            "4\u0011@+\u0006gmW\u0001,v\u000fN\u0012o\u0006\u00176e\t\u0003\rKdt*a\u0013I\u0004S\rZ,\u0013e7*Y%\u0007eS*\u00047?\u0006{4nj\t\u0004C'W<\u000b9HTTk80D\rq-:'S\u0005c\u000b.&U:\u000f\u001d28JU\\-\u000436)Y\n&\u001bdSo\f66@-Nn6-j&~WI32\u000fT1M<:\u0018>h\u0011lj\u0006S9L-aj"
         };
         recordAuxiliary_c = var19;
         String[] var20 = new String[21];
         var20[10] = "java/lang/Long";
         var20[11] = "java/lang/Integer";
         d = var20;
      }
   }
}
