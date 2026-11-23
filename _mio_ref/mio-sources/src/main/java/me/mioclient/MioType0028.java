package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Base64.Decoder;
import java.util.Base64.Encoder;
import java.util.function.Predicate;

public final class MioType0028 {
   public String m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(Module var1, int var2) {
      Module var4 = var1;
      JsonElement var5 = var4.toJson();
      JsonObject var3 = var5.getAsJsonObject();
      String var7 = recoveredText$0();
      JsonObject var6 = var3;
      var6.remove(var7);
      String var9 = recoveredText$1();
      JsonObject var8 = var3;
      var8.remove(var9);
      String var11 = recoveredText$2();
      JsonObject var10 = var3;
      var10.remove(var11);
      String var13 = recoveredText$3();
      JsonObject var12 = var3;
      var12.remove(var13);
      String var15 = recoveredText$4();
      JsonObject var14 = var3;
      var14.remove(var15);
      Module var16 = var1;
      String var19 = var16.getConfigName();
      String var18 = "m";
      JsonObject var17 = var3;
      var17.addProperty(var18, var19);
      Encoder var10000 = Base64.getEncoder();
      JsonObject var20 = var3;
      String var10001 = var20.toString();
      Charset var22 = StandardCharsets.UTF_8;
      String var21 = var10001;
      byte[] var24 = var21.getBytes(var22);
      Encoder var23 = var10000;
      return var23.encodeToString(var24);
   }

   public MioType0028.MioType0029 m$$4mne53XE4ldQIbUHAYJgLDiRBDf1a891hgL7G0XHIoTiyNZ2EYsRbxSayiGK2oVW3kMBBQMZm0WzHFxP0lCh2Haq8WwFbCuEw(String var1, int var2) {
      String var8 = var1;
      String var10000 = var8.trim();
      String var11 = "";
      String var10 = "\n";
      String var9 = var10000;
      var1 = var9.replace(var10, var11);
      Decoder var10002 = Base64.getDecoder();
      String var13 = var1;
      Decoder var12 = var10002;
      String var3 = new String(var12.decode(var13));
      String var14 = var3;
      JsonElement var4 = JsonParser.parseString(var14);
      JsonElement var15 = var4;
      if (!var15.isJsonObject()) {
         throw new IllegalArgumentException();
      } else {
         JsonElement var16 = var4;
         JsonObject var5 = var16.getAsJsonObject();
         JsonObject var18 = var5;
         MioType0028 var17 = this;
         String var6 = var17.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var18);
         ModuleManager var22 = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
         Predicate<Module> lambdaLocal20 = var1x -> {
            Module var2x = var1x;
            return var2x.getConfigName().equals(var6);
         };
         ModuleManager var19 = var22;
         Module var7 = (Module)var19.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(lambdaLocal20);
         if (var7 == null) {
            throw new IllegalArgumentException();
         } else {
            return new MioType0028.MioType0029(var7, var5);
         }
      }
   }

   private String m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(JsonObject var1) {
      String var3 = "m";
      JsonObject var2 = var1;
      if (var2.has(var3)) {
         String var5 = "m";
         JsonObject var4 = var1;
         JsonElement var6 = var4.get(var5);
         return var6.getAsString();
      } else {
         String var8 = recoveredText$5();
         JsonObject var7 = var1;
         if (var7.has(var8)) {
            String var10 = recoveredText$5();
            JsonObject var9 = var1;
            JsonElement var11 = var9.get(var10);
            return var11.getAsString();
         } else {
            throw new IllegalArgumentException();
         }
      }
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "key";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "state";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "mouse";
   }

   // $VF: synthetic method
   private static String recoveredText$3() {
      return "enabled";
   }

   // $VF: synthetic method
   private static String recoveredText$4() {
      return "drawn";
   }

   // $VF: synthetic method
   private static String recoveredText$5() {
      return "module";
   }

   public record MioType0029(Module a, JsonObject b) {
   }
}
