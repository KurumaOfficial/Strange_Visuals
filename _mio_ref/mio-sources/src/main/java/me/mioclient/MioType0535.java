package me.mioclient;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.Objects;
import java.util.function.Predicate;

public final class MioType0535 extends MioType0042 implements MioContract0114 {
   private String m$$kGdFiGiUcaCBRCu3sVXCiNcBSLNoCmLS5TIyDMz01pah5QKpnrKdxmFeh4jFBwiu2ngVCBDvyH33Uq8tb4HCdw1wVgr17j04D = "";

   public MioType0535(String var1, Number var2, Number var3, Number var4, Predicate var5) {
      super(var1, var2, var3, var4, var5);
   }

   public MioType0535(String var1, Number var2, Number var3, Number var4) {
      super(var1, var2, var3, var4);
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Number var1) {
      Number var3 = var1;
      MioType0535 var2 = this;
      super.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(
         var2.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3)
      );
   }

   public MioType0535 m$$gRFTddA3gWAhA98JMQUTJAomhplygA8AwP0xVWoKoR4y1rr6BbRwKcsun2lWvv1jZY0i1yBpCCJ3hsGsHCUpETWK83P3cu2EA(String var1) {
      this.m$$kGdFiGiUcaCBRCu3sVXCiNcBSLNoCmLS5TIyDMz01pah5QKpnrKdxmFeh4jFBwiu2ngVCBDvyH33Uq8tb4HCdw1wVgr17j04D = var1;
      return this;
   }

   public String m$$qvud4YhTUfxjyJyZl0Iz4fxCMIerBhPH4jQGIf3zfM5WY2JYtRnmHTmoevZgrwA7VjVcFXjlNAL7Q7LyGBWYGwbxallUyAUMU(int var1) {
      return this.m$$kGdFiGiUcaCBRCu3sVXCiNcBSLNoCmLS5TIyDMz01pah5QKpnrKdxmFeh4jFBwiu2ngVCBDvyH33Uq8tb4HCdw1wVgr17j04D;
   }

   private Number m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Number var1) {
      MioType0535 var2 = this;
      if (var2.getValue() instanceof Double) {
         Number var3 = var1;
         double var4 = var3.doubleValue();
         return var4;
      } else {
         MioType0535 var6 = this;
         if (var6.getValue() instanceof Integer) {
            Number var7 = var1;
            int var8 = var7.intValue();
            return var8;
         } else {
            MioType0535 var9 = this;
            if (var9.getValue() instanceof Float) {
               Number var10 = var1;
               float var11 = var10.floatValue();
               return var11;
            } else {
               Number var12 = var1;
               long var13 = var12.longValue();
               return var13;
            }
         }
      }
   }

   @Override
   public boolean m$$9hQyImnW61sgFvlF3UoND4lxq9doW2lNgv1eVkyfTytjZfKO7REkirWj4raIbdd6Tz1ZitvOsgUVvbn7GP8ePUrYWjTpSiF8k(String var1) {
      try {
         MioType0535 var3 = this;
         Number var4 = (Number)var3.getValue();
         double var5 = var4.doubleValue();
         Double var10000 = var5;
         String var7 = var1;
         double var8 = Double.parseDouble(var7);
         return Objects.equals(var10000, var8);
      } catch (NumberFormatException var10) {
         return false;
      }
   }

   @Override
   public void m$$yaJrP0HMYWOnWyZWnOxH9xZfYlXr9aEETd2aVr28erq3CAHeMNnjWaVxThwpaO52hYGFWIZE6ORpO0OxOz7P4OyT6fSz75awW(String var1) {
      MioType0535 var2 = this;
      if (var2.getValue() instanceof Double) {
         String var3 = var1;
         double var4 = Double.parseDouble(var3);
         Double var7 = var4;
         MioType0535 var6 = this;
         var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7);
      } else {
         MioType0535 var8 = this;
         if (var8.getValue() instanceof Integer) {
            String var9 = var1;
            int var10 = Integer.parseInt(var9);
            Integer var12 = var10;
            MioType0535 var11 = this;
            var11.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12);
         } else {
            MioType0535 var13 = this;
            if (var13.getValue() instanceof Float) {
               String var14 = var1;
               float var15 = Float.parseFloat(var14);
               Float var17 = var15;
               MioType0535 var16 = this;
               var16.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var17);
            }
         }
      }
   }

   @Override
   public void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(String var1) {
      MioContract0114.super.m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(var1);
   }

   @Override
   public JsonElement toJson() {
      MioType0535 var1 = this;
      return new JsonPrimitive((Number)var1.getValue());
   }

   @Override
   public void fromJson(JsonElement var1) {
      MioType0535 var2 = this;
      if (var2.getValue() instanceof Double) {
         JsonElement var3 = var1;
         double var4 = var3.getAsDouble();
         Double var7 = var4;
         MioType0535 var6 = this;
         var6.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var7);
      } else {
         MioType0535 var8 = this;
         if (var8.getValue() instanceof Integer) {
            JsonElement var9 = var1;
            int var10 = var9.getAsInt();
            Integer var12 = var10;
            MioType0535 var11 = this;
            var11.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var12);
         } else {
            MioType0535 var13 = this;
            if (var13.getValue() instanceof Float) {
               JsonElement var14 = var1;
               float var15 = var14.getAsFloat();
               Float var17 = var15;
               MioType0535 var16 = this;
               var16.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var17);
            }
         }
      }
   }

   // $VF: synthetic method
   @Override
   public void m$$fMDp66lxyQTdOVnxFXrkqL3yXjIQQaKol7MkDa4E7T51gTPU2CTANmEqi5kT3FCy6LGeINjx70jEMsrcVTAF41Oz00u7ANDoT(Object var1) {
      Number var3 = (Number)var1;
      MioType0535 var2 = this;
      var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3);
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }
}
