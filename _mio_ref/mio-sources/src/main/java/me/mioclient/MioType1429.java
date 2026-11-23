package me.mioclient;

import com.google.common.base.Converter;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.awt.Color;
import org.jetbrains.annotations.NotNull;

public final class MioType1429 extends Converter {
   @NotNull
   public JsonElement m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Color var1, int var2) {
      JsonArray var3 = new JsonArray();
      Color var4 = var1;
      int var5 = var4.getRed();
      Integer var7 = var5;
      JsonArray var6 = var3;
      var6.add(var7);
      Color var8 = var1;
      int var9 = var8.getGreen();
      Integer var11 = var9;
      JsonArray var10 = var3;
      var10.add(var11);
      Color var12 = var1;
      int var13 = var12.getBlue();
      Integer var15 = var13;
      JsonArray var14 = var3;
      var14.add(var15);
      Color var16 = var1;
      int var17 = var16.getAlpha();
      Integer var19 = var17;
      JsonArray var18 = var3;
      var18.add(var19);
      return var3;
   }

   @NotNull
   public Color m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(JsonElement var1) {
      JsonElement var3 = var1;
      if (var3.isJsonArray()) {
         JsonElement var4 = var1;
         JsonArray var5 = var4.getAsJsonArray();
         if (var5.size() >= 4) {
            JsonElement var6 = var1;
            JsonArray var2 = var6.getAsJsonArray();
            byte var8 = 0;
            JsonArray var7 = var2;
            JsonElement var9 = var7.get(var8);
            int var10002 = var9.getAsInt();
            byte var11 = 1;
            JsonArray var10 = var2;
            JsonElement var12 = var10.get(var11);
            int var10003 = var12.getAsInt();
            byte var14 = 2;
            JsonArray var13 = var2;
            JsonElement var15 = var13.get(var14);
            int var10004 = var15.getAsInt();
            byte var17 = 3;
            JsonArray var16 = var2;
            JsonElement var18 = var16.get(var17);
            return new Color(var10002, var10003, var10004, var18.getAsInt());
         }
      }

      throw new IllegalArgumentException();
   }

   // $VF: synthetic method
   @NotNull
   @Override
   public Object doBackward(Object var1) {
      JsonElement var3 = (JsonElement)var1;
      MioType1429 var2 = this;
      return var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3);
   }

   // $VF: synthetic method
   @NotNull
   @Override
   public Object doForward(Object var1) {
      Color var10001 = (Color)var1;
      int var4 = -520776854;
      Color var3 = var10001;
      MioType1429 var2 = this;
      return var2.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var3, var4);
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }
}
