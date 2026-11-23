package me.mioclient;

import com.google.common.base.Converter;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public final class MioType1321 extends Converter {
   private final Class m$$hBlARq16DfABd9ZSlDrZ0c9f6sMzjdWyDkkngtbULtUuQPpzqnyHZQs6Mko3Khe8BfnCPIpEZsFgV8qRR59VIJC9qaYCqMAPh;

   public MioType1321(Class var1) {
      this.m$$hBlARq16DfABd9ZSlDrZ0c9f6sMzjdWyDkkngtbULtUuQPpzqnyHZQs6Mko3Khe8BfnCPIpEZsFgV8qRR59VIJC9qaYCqMAPh = var1;
   }

   public static int m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Enum var0) {
      int var1 = 0;

      while (true) {
         Enum var3 = var0;
         Class var4 = var3.getDeclaringClass();
         if (var1 >= ((Enum[])var4.getEnumConstants()).length) {
            return -1;
         }

         Enum var5 = var0;
         Class var6 = var5.getDeclaringClass();
         Enum var2 = ((Enum[])var6.getEnumConstants())[var1];
         int var8 = 1387100127;
         Enum var7 = var2;
         if (!MioType0208.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var7, var8)) {
            Enum var9 = var2;
            String var10000 = var9.name();
            Enum var10 = var0;
            String var12 = var10.name();
            String var11 = var10000;
            if (var11.equalsIgnoreCase(var12)) {
               return var1;
            }
         }

         var1++;
      }
   }

   public static Enum m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Enum var0) {
      Enum var4 = var0;
      int var1 = m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var4);
      int var2 = 0;

      while (true) {
         Enum var5 = var0;
         Class var6 = var5.getDeclaringClass();
         if (var2 >= var6.getEnumConstants().length) {
            Enum var11 = var0;
            Class var12 = var11.getDeclaringClass();
            return (Enum)var12.getEnumConstants()[0];
         }

         Enum var7 = var0;
         Class var8 = var7.getDeclaringClass();
         Enum var3 = (Enum)var8.getEnumConstants()[var2];
         int var10 = 1387100127;
         Enum var9 = var3;
         if (!MioType0208.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var9, var10) && var2 > var1) {
            return var3;
         }

         var2++;
      }
   }

   public static String m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(Enum var0, int var1) {
      if (var0 instanceof MioContract1193 var2) {
         MioContract1193 var3 = var2;
         return var3.getName();
      } else {
         throw new IllegalArgumentException();
      }
   }

   public JsonElement m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(Enum var1, int var2) {
      if (var1 instanceof MioContract1193 var3) {
         MioContract1193 var4 = var3;
         return new JsonPrimitive(var4.getName());
      } else {
         throw new IllegalArgumentException();
      }
   }

   public Enum m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(JsonElement var1) {
      Class var7 = this.m$$hBlARq16DfABd9ZSlDrZ0c9f6sMzjdWyDkkngtbULtUuQPpzqnyHZQs6Mko3Khe8BfnCPIpEZsFgV8qRR59VIJC9qaYCqMAPh;

      for (Enum var5 : (Enum[])var7.getEnumConstants()) {
         Enum var8 = var5;
         if (!MioContract1193.m$$f5HvyT5wJfh1yiTAqaqN8uMDcpQKFdD5W6Jucu3DX76q6SsUjNNjTKBiIP3hmF2IRSq40C0HSgWiDTlvE6HbWsjkpvjJVc9ji(var8)) {
            throw new IllegalArgumentException();
         }

         int var10 = 1387100127;
         Enum var9 = var5;
         if (!MioType0208.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var9, var10)
            && var5 instanceof MioContract1193 var6) {
            JsonElement var11 = var1;
            String var10000 = var11.getAsString();
            MioContract1193 var12 = var6;
            String var14 = var12.getName();
            String var13 = var10000;
            if (var13.equalsIgnoreCase(var14)) {
               return var5;
            }
         }
      }

      Class var15 = this.m$$hBlARq16DfABd9ZSlDrZ0c9f6sMzjdWyDkkngtbULtUuQPpzqnyHZQs6Mko3Khe8BfnCPIpEZsFgV8qRR59VIJC9qaYCqMAPh;
      return ((Enum[])var15.getEnumConstants())[0];
   }

   // $VF: synthetic method
   @Override
   public Object doBackward(Object var1) {
      JsonElement var3 = (JsonElement)var1;
      MioType1321 var2 = this;
      return var2.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3);
   }

   // $VF: synthetic method
   @Override
   public Object doForward(Object var1) {
      Enum var10001 = (Enum)var1;
      int var4 = -2097333215;
      Enum var3 = var10001;
      MioType1321 var2 = this;
      return var2.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var3, var4);
   }

   private static IllegalArgumentException a(IllegalArgumentException var0) {
      return var0;
   }
}
