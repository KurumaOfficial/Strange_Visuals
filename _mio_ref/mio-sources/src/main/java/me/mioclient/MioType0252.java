package me.mioclient;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.List;
import me.mioclient.portable.NativeBridge;

public final class MioType0252 extends MioType1036 implements MioContract1416, MioContract1450 {
   private static StashFinderModule m$$J4gxeMuvEE9P5mdPptmgDYcdy8OlXlWq5qMMtslfv7FndYAfWrKI6htdsvIr8lbopo7VwRnzYN5XOT6cpbV7RIfS0S4Hxd3Mj;

   public MioType0252() {
      MioType0252 var2 = this;
      MioType0280 var1 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var1.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var2);
   }

   @Override
   public JsonElement toJson() {
      MioType0042 var5 = ((StashFinderModule)NativeBridge.module(StashFinderModule.class)).m$$zGUFhzvlrmDCNCa9pr4X9OhAq6i6J34vvKAaSQLObQkQJYn4SkwNq0UmUeKG1ggb2UOUEuryVrsxrWw8EqhMP14srgkw5BTbi;
      Boolean var6 = (Boolean)var5.getValue();
      if (!var6) {
         return new JsonObject();
      }

      JsonArray var1 = new JsonArray();
      JsonObject var2 = new JsonObject();
      MioType0252 var7 = MioClient.m$$fPo6SKP3FkILJ0ZlBBmTEXAoPRrspcc8CE2GI8kFErPGV9VvyBbX3HAV6REcTBTLJdcnV1RbDJKpYejCtkhzY4BJMzdiEVmhU;
      List var8 = (List)var7.getRegistry();
      Iterator var3 = var8.iterator();

      while (true) {
         Iterator var9 = var3;
         if (!var9.hasNext()) {
            String var10001 = recoveredText$0();
            JsonArray var17 = var1;
            String var16 = var10001;
            JsonObject var15 = var2;
            var15.add(var16, var17);
            return var2;
         }

         Iterator var10 = var3;
         MioType0293 var4 = (MioType0293)var10.next();
         MioType0293 var12 = var4;
         Gson var11 = m$$alwY0cYFW7o7cqJ0ucx8W7AcECrcLnFT7IFBrFkoHtNtUrGeNTnz3Ep7kXKbKyFNo94lQAQUdnH9z6kDRwEnP1fWcFN9nnnRR;
         JsonElement var14 = var11.toJsonTree(var12);
         JsonArray var13 = var1;
         var13.add(var14);
      }
   }

   @Override
   public void fromJson(JsonElement var1) {
      JsonElement var6 = var1;
      if (var6.isJsonObject()) {
         JsonElement var7 = var1;
         JsonObject var10000 = var7.getAsJsonObject();
         String var9 = recoveredText$0();
         JsonObject var8 = var10000;
         if (var8.has(var9)) {
            JsonElement var10 = var1;
            var10000 = var10.getAsJsonObject();
            String var12 = recoveredText$0();
            JsonObject var11 = var10000;
            JsonArray var2 = var11.getAsJsonArray(var12);
            JsonArray var13 = var2;
            Iterator var3 = var13.iterator();

            while (true) {
               Iterator var14 = var3;
               if (!var14.hasNext()) {
                  return;
               }

               Iterator var15 = var3;
               JsonElement var4 = (JsonElement)var15.next();

               try {
                  List var23 = (List)this.m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc;
                  Class<MioType0293> var18 = MioType0293.class;
                  JsonElement var17 = var4;
                  Gson var16 = m$$alwY0cYFW7o7cqJ0ucx8W7AcECrcLnFT7IFBrFkoHtNtUrGeNTnz3Ep7kXKbKyFNo94lQAQUdnH9z6kDRwEnP1fWcFN9nnnRR;
                  MioType0293 var20 = var16.fromJson(var17, var18);
                  List var19 = var23;
                  var19.add(var20);
               } catch (Exception var21) {
               }
            }
         }
      }
   }

   @Override
   public String getConfigName() {
      return recoveredText$1();
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "stashes";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "stashfinder.json";
   }
}
