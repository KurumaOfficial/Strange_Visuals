package me.mioclient;

import java.util.function.Function;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.text.StringVisitable;
import net.minecraft.text.Text;
import net.minecraft.util.crash.CrashException;

public enum MioEnum1351 {
   CENTER(var0 -> {
      Float var1 = var0;
      float var2 = -var1 * 0.5F;
      return var2;
   }),
   LEFT(var0 -> {
      float var1 = 0.0F;
      return var1;
   }),
   RIGHT(var0 -> {
      Float var1 = var0;
      float var2 = -var1;
      return var2;
   });

   private final Function<Float, Float> m$$vJeelc3LDzuX6Getdb8pRBy5KFcSnGbWGwVZrUnLjOLToFqzh5aqvh75LHTnvdHslZhr9hjRD17y4ck6FP8qzi9VtqOTMCEfd;

   MioEnum1351(Function<Float, Float> var3) {
      this.m$$vJeelc3LDzuX6Getdb8pRBy5KFcSnGbWGwVZrUnLjOLToFqzh5aqvh75LHTnvdHslZhr9hjRD17y4ck6FP8qzi9VtqOTMCEfd = var3;
   }

   public float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(String var1, boolean var2) {
      if (this == LEFT) {
         return 0.0F;
      }

      Function var10000 = this.m$$vJeelc3LDzuX6Getdb8pRBy5KFcSnGbWGwVZrUnLjOLToFqzh5aqvh75LHTnvdHslZhr9hjRD17y4ck6FP8qzi9VtqOTMCEfd;
      float var10001;
      if (var2) {
         String var4 = var1;
         TextRenderer var3 = MinecraftClient.getInstance().textRenderer;
         var10001 = var3.getWidth(var4);
      } else {
         var10001 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$EVGRH5GeUu0dnn2JSOswVetBWXJrNysxKwDykQEbsWSEoRB7Lc2M43tsnxMpDTUe79GV1BukL1IUp5o4SAEzwcfsaK8V5CAKl(var1);
      }

      float var5 = var10001;
      Float var7 = var5;
      Function var6 = var10000;
      Float var8 = (Float)var6.apply(var7);
      return var8;
   }

   public float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Text var1, boolean var2) {
      if (this == LEFT) {
         return 0.0F;
      }

      Function var10000 = this.m$$vJeelc3LDzuX6Getdb8pRBy5KFcSnGbWGwVZrUnLjOLToFqzh5aqvh75LHTnvdHslZhr9hjRD17y4ck6FP8qzi9VtqOTMCEfd;
      float var10001;
      if (var2) {
         Text var4 = var1;
         TextRenderer var3 = MinecraftClient.getInstance().textRenderer;
         var10001 = var3.getWidth((StringVisitable)var4);
      } else {
         var10001 = MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
            .m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var1);
      }

      float var5 = var10001;
      Float var7 = var5;
      Function var6 = var10000;
      Float var8 = (Float)var6.apply(var7);
      return var8;
   }

   public float m$$mKQipGVbNY9l5MVidAlDYbkqeZ9b0rOzB9QhAhmInAGLzu45r8kLfOjfjzjTftASYtFu9nfij13KL4FFRcQwi5HiS9pVdXi3y(String var1) {
      boolean var4 = !MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
         .m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe();
      String var3 = var1;
      MioEnum1351 var2 = this;
      return var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
   }

   public float m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Text var1) {
      boolean var4 = !MioType0674.m$$8aAcznEdF7VsxT1idEV4kxLkLV9KrSYWoAP1VQKuKuVw26m3qDKfe0Yxj8kLjhVJyMcZBcUBmO1AC8lln55Yk9EhRphB661Td
         .m$$QazjWkabJVW0Yar749gUE7JnbYToEBEjYceAQ8yu3HSoyI6U3kpxd7LGOvXEIOeCSgEUjxNcBqojdwp6ghHGaec01sQL5HWUe();
      Text var3 = var1;
      MioEnum1351 var2 = this;
      return var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3, var4);
   }

   // $VF: synthetic method
   private static MioEnum1351[] m$$KZr3HDpF6arUnRLadj8EliDG8Wy9WPvRVp11gblqi4cAMSJpjsmA3rlMwtYuWeYYwVtMeqTc9ec344m8QsYiejMOceOorV8zW() {
      return new MioEnum1351[]{CENTER, LEFT, RIGHT};
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
