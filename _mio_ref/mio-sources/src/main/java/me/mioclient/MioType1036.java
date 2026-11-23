package me.mioclient;

import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.util.crash.CrashException;

public class MioType1036 extends MioType1773 {
   public MioType1036() {
      super(new ObjectArrayList());
   }

   public MioContract1193 m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Class var1) {
      Predicate<MioContract1193> lambdaLocal3 = var1x -> var1x.getClass().equals(var1);
      MioType1036 var2 = this;
      return (MioContract1193)var2.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(lambdaLocal3);
   }

   public boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(MioContract1193 var1) {
      if (var1 == null) {
         return false;
      }

      List var4 = (List)this.m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc;
      Iterator var2 = var4.iterator();

      while (true) {
         Iterator var5 = var2;
         if (!var5.hasNext()) {
            List var12 = (List)this.m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc;
            MioContract1193 var11 = var1;
            List var10 = var12;
            var10.add(var11);
            return true;
         }

         Iterator var6 = var2;
         MioContract1193 var3 = (MioContract1193)var6.next();
         if (var3 != null) {
            MioContract1193 var7 = var3;
            if (var7.getName() != null) {
               MioContract1193 var8 = var3;
               String var10000 = var8.getName();
               MioContract1193 var9 = var1;
               if (var10000.equals(var9.getName())) {
                  return false;
               }
            }
         }
      }
   }

   public boolean m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(MioContract1193 var1) {
      if (var1 == null) {
         return false;
      }

      List var10000 = (List)this.m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc;
      MioContract1193 var3 = var1;
      List var2 = var10000;
      var2.remove(var3);
      return true;
   }

   // $VF: synthetic method
   @Override
   public boolean unregister(Object var1) {
      MioContract1193 var3 = (MioContract1193)var1;
      MioType1036 var2 = this;
      return var2.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var3);
   }

   // $VF: synthetic method
   @Override
   public boolean register(Object var1) {
      MioContract1193 var3 = (MioContract1193)var1;
      MioType1036 var2 = this;
      return var2.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var3);
   }

   private static CrashException b(CrashException var0) {
      return var0;
   }
}
