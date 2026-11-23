package me.mioclient;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;

public final class MioType0640 extends MioType1773 implements MioContract1416, MioContract1450 {
   public MioType0640() {
      super(new ArrayList());
      MioType0640 var2 = this;
      MioType0280 var1 = m$$NnJBaFbKIvOORldyg6U5uviIsNMULYMof4XgFnWUWgP2rdBj86XQZLb0CfuLL964jJWJKboN46anM5BsWEf0lUwt6L3kH900Z;
      var1.m$$3dwmyZLRgpJyR6TSOk99I72FFYdR1FnVJgZqB6zWNuFwETpDehEFkj9s1wtb7pvWuG0fTJLyXMwEy2wTrxnZbi0XYhWyI5EG5(var2);
   }

   public List getVisible(int var1) {
      MioType0640 var3 = this;
      if (var3.m$$JUxd2Fzq4xuwQMBzsGVmPKjMQC8Yc08HflN88hCwKrhZdPOPUBkL3l5uR7rAjOsNr1VLxahMt08COIM0AYZ56XsKl5acBfW0L()) {
         return Collections.emptyList();
      }

      ClientPlayNetworkHandler var4 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
      String var10000;
      if (var4.getServerInfo() == null) {
         var10000 = recoveredText$0();
      } else {
         ClientPlayNetworkHandler var5 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player.networkHandler;
         var10000 = var5.getServerInfo().address;
      }

      String var2 = var10000;
      List var6 = (List)this.m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc;
      Stream var13 = var6.stream();
      Predicate<MioType0167> lambdaLocal8 = var1x -> {
         int var3x = 919828054;
         MioType0167 var2x = var1x;
         if (var2x.m$$Ugi2PVgVWeM7I8E5xqQi47huutx4OVJBwx3sBKfnIGSRipC2EEiTXnPAzSvhYs1Xxvqj3wXBuzEV3ac1zKvvIyvt7I3cIQUk5(var3x) != null) {
            int var5x = 919828054;
            MioType0167 var4x = var1x;
            String var7x = var4x.m$$Ugi2PVgVWeM7I8E5xqQi47huutx4OVJBwx3sBKfnIGSRipC2EEiTXnPAzSvhYs1Xxvqj3wXBuzEV3ac1zKvvIyvt7I3cIQUk5(var5x);
            String var6x = var2;
            if (var6x.equalsIgnoreCase(var7x)) {
               return true;
            }
         }

         return false;
      };
      Stream var7 = var13;
      Stream var14 = var7.filter(lambdaLocal8);
      Function<MioType0167, Double> lambdaLocal9 = var0 -> {
         ClientPlayerEntity var10000x = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         int var2x = -1064693266;
         MioType0167 var1x = var0;
         double var10001 = var1x.m$$lNLeWxPpEQT00C6QWFxWHZ3sKrYZSx68m9XJJI3zBrJvbhAUXSMmMEeqHdTL1enaVropo9VkpEsYBMEUhRmg5ph1PgRhEQHms(var2x);
         int var4x = -1842899139;
         MioType0167 var3x = var0;
         double var10002 = var3x.m$$dJLXYvwXoFs89bKyUwJIsHObr4gLGOr3AAnKkczY44AcQQxnrjjMpAjxEyaCwtI60W4u0F5J12qCfSbaBmsuSpst9V5sJGmgb(var4x);
         int var6x = 1999792441;
         MioType0167 var5x = var0;
         double var12x = var5x.m$$CoLILBTY9x5bB6YCRuPPTgbUUlavQ1kABmQbaMzDYYaRqguUf5YfnKFxAOLgOU04FAwf7j4Xkp1lyTs95yGMr0kS4PqUqudgj(var6x);
         double var10x = var10002;
         double var8x = var10001;
         ClientPlayerEntity var7x = var10000x;
         double var14x = ((Entity)var7x).squaredDistanceTo(var8x, var10x, var12x);
         return var14x;
      };
      Comparator var11 = Comparator.comparing(lambdaLocal9);
      Stream var10 = var14;
      Stream var12 = var10.sorted(var11);
      return var12.toList();
   }

   @Override
   public JsonElement toJson() {
      JsonArray var1 = new JsonArray();
      JsonObject var2 = new JsonObject();
      List var5 = (List)this.m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc;
      Iterator var3 = var5.iterator();

      while (true) {
         Iterator var6 = var3;
         if (!var6.hasNext()) {
            String var10001 = recoveredText$1();
            JsonArray var14 = var1;
            String var13 = var10001;
            JsonObject var12 = var2;
            var12.add(var13, var14);
            return var2;
         }

         Iterator var7 = var3;
         MioType0167 var4 = (MioType0167)var7.next();
         MioType0167 var9 = var4;
         Gson var8 = m$$alwY0cYFW7o7cqJ0ucx8W7AcECrcLnFT7IFBrFkoHtNtUrGeNTnz3Ep7kXKbKyFNo94lQAQUdnH9z6kDRwEnP1fWcFN9nnnRR;
         JsonElement var11 = var8.toJsonTree(var9);
         JsonArray var10 = var1;
         var10.add(var11);
      }
   }

   @Override
   public void fromJson(JsonElement var1) {
      JsonElement var6 = var1;
      if (var6.isJsonObject()) {
         JsonElement var7 = var1;
         JsonObject var10000 = var7.getAsJsonObject();
         String var9 = recoveredText$1();
         JsonObject var8 = var10000;
         if (var8.has(var9)) {
            JsonElement var10 = var1;
            var10000 = var10.getAsJsonObject();
            String var12 = recoveredText$1();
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
                  List var24 = (List)this.m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc;
                  Class<MioType0167> var18 = MioType0167.class;
                  JsonElement var17 = var4;
                  Gson var16 = m$$alwY0cYFW7o7cqJ0ucx8W7AcECrcLnFT7IFBrFkoHtNtUrGeNTnz3Ep7kXKbKyFNo94lQAQUdnH9z6kDRwEnP1fWcFN9nnnRR;
                  MioType0167 var20 = var16.fromJson(var17, var18);
                  List var19 = var24;
                  var19.add(var20);
               } catch (Exception var22) {
                  var22.printStackTrace();
               }
            }
         }
      }
   }

   @Override
   public String getConfigName() {
      return recoveredText$2();
   }

   public boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioType0167 var1) {
      MioType0640 var4 = this;
      List var5 = (List)var4.getRegistry();
      Iterator var2 = var5.iterator();

      while (true) {
         Iterator var6 = var2;
         if (!var6.hasNext()) {
            MioType0640 var18 = this;
            List var22 = (List)var18.getRegistry();
            MioType0167 var20 = var1;
            List var19 = var22;
            return var19.add(var20);
         }

         Iterator var7 = var2;
         MioType0167 var3 = (MioType0167)var7.next();
         MioType0167 var8 = var3;
         String var10000 = var8.getName();
         MioType0167 var9 = var1;
         String var11 = var9.getName();
         String var10 = var10000;
         if (var10.equalsIgnoreCase(var11)) {
            int var13 = 919828054;
            MioType0167 var12 = var3;
            var10000 = var12.m$$Ugi2PVgVWeM7I8E5xqQi47huutx4OVJBwx3sBKfnIGSRipC2EEiTXnPAzSvhYs1Xxvqj3wXBuzEV3ac1zKvvIyvt7I3cIQUk5(var13);
            int var15 = 919828054;
            MioType0167 var14 = var1;
            String var17 = var14.m$$Ugi2PVgVWeM7I8E5xqQi47huutx4OVJBwx3sBKfnIGSRipC2EEiTXnPAzSvhYs1Xxvqj3wXBuzEV3ac1zKvvIyvt7I3cIQUk5(var15);
            String var16 = var10000;
            if (var16.equalsIgnoreCase(var17)) {
               return false;
            }
         }
      }
   }

   public boolean m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(MioType0167 var1, int var2) {
      MioType0640 var3 = this;
      List var10000 = (List)var3.getRegistry();
      Predicate<MioType0167> lambdaLocal5 = var1x -> {
         if (var1x != null && var1 != null) {
            MioType0167 var2x = var1x;
            String var10000x = var2x.getName();
            MioType0167 var3x = var1;
            String var5x = var3x.getName();
            String var4x = var10000x;
            if (var4x.equalsIgnoreCase(var5x)) {
               int var7 = 919828054;
               MioType0167 var6 = var1x;
               var10000x = var6.m$$Ugi2PVgVWeM7I8E5xqQi47huutx4OVJBwx3sBKfnIGSRipC2EEiTXnPAzSvhYs1Xxvqj3wXBuzEV3ac1zKvvIyvt7I3cIQUk5(var7);
               MioType0167 var8 = var1;
               String var10 = var8.getName();
               String var9 = var10000x;
               if (var9.equalsIgnoreCase(var10)) {
                  return true;
               }
            }
         }

         return false;
      };
      List var4 = var10000;
      return var4.removeIf(lambdaLocal5);
   }

   // $VF: synthetic method
   @Override
   public boolean unregister(Object var1) {
      MioType0167 var10001 = (MioType0167)var1;
      int var4 = 1394075470;
      MioType0167 var3 = var10001;
      MioType0640 var2 = this;
      return var2.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var3, var4);
   }

   // $VF: synthetic method
   @Override
   public boolean register(Object var1) {
      MioType0167 var3 = (MioType0167)var1;
      MioType0640 var2 = this;
      return var2.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3);
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   // $VF: synthetic method
   private static String recoveredText$0() {
      return "singleplayer";
   }

   // $VF: synthetic method
   private static String recoveredText$1() {
      return "waypoints";
   }

   // $VF: synthetic method
   private static String recoveredText$2() {
      return "waypoints.json";
   }
}
