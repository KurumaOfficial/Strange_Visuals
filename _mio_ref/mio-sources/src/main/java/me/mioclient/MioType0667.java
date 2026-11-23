package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.authlib.GameProfile;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.crash.CrashException;

public final class MioType0667 implements MioContract1416, MioContract1450 {
   private final Map m$$fdIYQaBf9VykujTjPO5DWGLdpvBKEZnVGaG6DWp4elRalUV3pduqNk0WT3QohOyJO4mLO92bCseFoYi7yLH5k0zSbu8pFL6K6 = new HashMap();
   private final Map m$$LTNuc1vANUl6HQuEJ2E6Z9c1FaMi8ydmG32D6TjkaIopWZqMQ8nQn2ui2pjHISUzv8TKRCpOhVvsz94XIKAhr05gvgM2kren3 = new HashMap();

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Module var1, String var2) {
      Map var10000 = this.m$$fdIYQaBf9VykujTjPO5DWGLdpvBKEZnVGaG6DWp4elRalUV3pduqNk0WT3QohOyJO4mLO92bCseFoYi7yLH5k0zSbu8pFL6K6;
      BiFunction<Module, String, String> lambdaLocal5 = (var1x, var2x) -> var2;
      Module var4 = var1;
      Map var3 = var10000;
      var3.compute(var4, lambdaLocal5);
   }

   public void m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(String var1, String var2) {
      Map var10000 = this.m$$LTNuc1vANUl6HQuEJ2E6Z9c1FaMi8ydmG32D6TjkaIopWZqMQ8nQn2ui2pjHISUzv8TKRCpOhVvsz94XIKAhr05gvgM2kren3;
      BiFunction<String, String, String> lambdaLocal5 = (var1x, var2x) -> var2;
      String var4 = var1;
      Map var3 = var10000;
      var3.compute(var4, lambdaLocal5);
   }

   public void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Module var1, int var2) {
      Module var4 = var1;
      Map var3 = this.m$$fdIYQaBf9VykujTjPO5DWGLdpvBKEZnVGaG6DWp4elRalUV3pduqNk0WT3QohOyJO4mLO92bCseFoYi7yLH5k0zSbu8pFL6K6;
      var3.remove(var4);
   }

   public void m$$CSotx3zmAXl53jao2xJDOdTrv1l2LAwvDE1FT2oGf9MLHJVgelkvPBJ0Phas78DF79iKTGfHLEZYTuAHXIQwGR1xVKa0rGUgc(String var1, int var2) {
      String var4 = var1;
      Map var3 = this.m$$LTNuc1vANUl6HQuEJ2E6Z9c1FaMi8ydmG32D6TjkaIopWZqMQ8nQn2ui2pjHISUzv8TKRCpOhVvsz94XIKAhr05gvgM2kren3;
      var3.remove(var4);
   }

   public String m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Module var1, int var2) {
      Map var10000 = this.m$$fdIYQaBf9VykujTjPO5DWGLdpvBKEZnVGaG6DWp4elRalUV3pduqNk0WT3QohOyJO4mLO92bCseFoYi7yLH5k0zSbu8pFL6K6;
      Module var3 = var1;
      String var6 = var3.getName();
      Module var5 = var1;
      Map var4 = var10000;
      return ((java.lang.String) (java.lang.Object) (var4.getOrDefault(var5, var6)));
   }

   public String m$$r4f1WMZrMCEtedQhQwFX5nqZIOopjnBxlowSeS3ulIZf8NiddkuStflH1gQCrIrXOy0M3HclGh3XGUxHqCQnWPudgZydWZSrl(String var1, int var2) {
      String var5 = var1;
      String var4 = var1;
      Map var3 = this.m$$LTNuc1vANUl6HQuEJ2E6Z9c1FaMi8ydmG32D6TjkaIopWZqMQ8nQn2ui2pjHISUzv8TKRCpOhVvsz94XIKAhr05gvgM2kren3;
      return ((java.lang.String) (java.lang.Object) (var3.getOrDefault(var4, var5)));
   }

   public String m$$hlOynddXZK5UZo35J1ysmw1r8xVG8meV5Mv2VRJBZDHO0LYVC4f2v18aQfe73bZna0E3GOopwD1ZQpUqcEE5FeyjhltyHsMO6(PlayerEntity var1, int var2) {
      PlayerEntity var3 = var1;
      GameProfile var4 = var3.getGameProfile();
      String var10001 = var4.name();
      int var7 = (int)(1207951312L ^ var2 >>> 8);
      String var6 = var10001;
      MioType0667 var5 = this;
      return var5.m$$r4f1WMZrMCEtedQhQwFX5nqZIOopjnBxlowSeS3ulIZf8NiddkuStflH1gQCrIrXOy0M3HclGh3XGUxHqCQnWPudgZydWZSrl(var6, var7);
   }

   @Override
   public JsonElement toJson() {
      JsonObject var1 = new JsonObject();
      JsonObject var2 = new JsonObject();
      JsonObject var3 = new JsonObject();
      Map var10000 = this.m$$fdIYQaBf9VykujTjPO5DWGLdpvBKEZnVGaG6DWp4elRalUV3pduqNk0WT3QohOyJO4mLO92bCseFoYi7yLH5k0zSbu8pFL6K6;
      BiConsumer<Module, String> lambdaLocal5 = (var1x, var2x) -> {
         Module var3x = var1x;
         String var10001x = var3x.getName();
         String var6 = var2x;
         String var5x = var10001x;
         JsonObject var4x = var2;
         var4x.addProperty(var5x, var6);
      };
      Map var4 = var10000;
      var4.forEach(lambdaLocal5);
      var10000 = this.m$$LTNuc1vANUl6HQuEJ2E6Z9c1FaMi8ydmG32D6TjkaIopWZqMQ8nQn2ui2pjHISUzv8TKRCpOhVvsz94XIKAhr05gvgM2kren3;
      BiConsumer<String, String> lambdaLocal8 = var3::addProperty;
      Map var7 = var10000;
      var7.forEach(lambdaLocal8);
      String var10001 = recoveredText$0();
      JsonObject var11 = var2;
      String var10 = var10001;
      JsonObject var9 = var1;
      var9.add(var10, var11);
      var10001 = recoveredText$1();
      JsonObject var14 = var3;
      String var13 = var10001;
      JsonObject var12 = var1;
      var12.add(var13, var14);
      return var1;
   }

   @Override
   public void fromJson(JsonElement var1) {
      JsonElement var3 = var1;
      JsonObject var2 = var3.getAsJsonObject();
      String var5 = recoveredText$0();
      JsonObject var4 = var2;
      if (var4.has(var5)) {
         String var7 = recoveredText$0();
         JsonObject var6 = var2;
         JsonObject var8 = var6.getAsJsonObject(var7);
         Map var10000 = var8.asMap();
         BiConsumer<String, JsonElement> lambdaLocal10 = (var1x, var2x) -> {
            ModuleManager var10000x = MioClient.m$$jGwXBdHl4gLNXMUb90RBTous4z7OlksYscG5OL7cbsED5Y0CuAC67xqyJSAmVW5kWR0SarvvriQE8w5fw2s70TRSk8i7N30zf;
            Predicate<Module> lambdaLocal4 = var1xx -> {
               Module var2xx = var1xx;
               String var10000xx = var2xx.getName();
               String var4x = var1x;
               String var3xx = var10000xx;
               return var3xx.equalsIgnoreCase(var4x);
            };
            ModuleManager var3x = var10000x;
            Optional var7x = var3x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(lambdaLocal4);
            Consumer<Module> lambdaLocal6 = var2xx -> {
               JsonElement var3xx = var2x;
               String var6x = var3xx.getAsString();
               Module var5xx = var2xx;
               MioType0667 var4x = this;
               var4x.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var5xx, var6x);
            };
            Optional var5x = var7x;
            var5x.ifPresent(lambdaLocal6);
         };
         Map var9 = var10000;
         var9.forEach(lambdaLocal10);
      }

      String var12 = recoveredText$1();
      JsonObject var11 = var2;
      if (var11.has(var12)) {
         String var14 = recoveredText$1();
         JsonObject var13 = var2;
         JsonObject var15 = var13.getAsJsonObject(var14);
         Map var18 = var15.asMap();
         BiConsumer<String, JsonElement> lambdaLocal17 = (var1x, var2x) -> {
            JsonElement var3x = var2x;
            String var6x = var3x.getAsString();
            String var5x = var1x;
            MioType0667 var4x = this;
            var4x.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var5x, var6x);
         };
         Map var16 = var18;
         var16.forEach(lambdaLocal17);
      }
   }

   @Override
   public String getConfigName() {
      return recoveredText$2();
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "module";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "players";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "aliases.json";
   }
}
