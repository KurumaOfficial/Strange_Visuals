package me.mioclient;

import java.util.Collection;
import java.util.Iterator;
import java.util.Optional;
import java.util.function.Predicate;
import net.minecraft.util.crash.CrashException;

public abstract class MioType1773 implements MioContract0457 {
   protected final Collection m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc;

   protected MioType1773(Collection var1) {
      this.m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc = var1;
   }

   public Optional m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Predicate var1) {
      Collection var4 = this.m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc;
      Iterator var2 = var4.iterator();

      Object var3;
      Predicate var7;
      Object var8;
      do {
         Iterator var5 = var2;
         if (!var5.hasNext()) {
            return Optional.empty();
         }

         Iterator var6 = var2;
         var3 = var6.next();
         var8 = var3;
         var7 = var1;
      } while (!var7.test(var8));

      Object var9 = var3;
      return Optional.of(var9);
   }

   public Object m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Predicate var1) {
      Collection var4 = this.m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc;
      Iterator var2 = var4.iterator();

      Object var3;
      Predicate var7;
      Object var8;
      do {
         Iterator var5 = var2;
         if (!var5.hasNext()) {
            return null;
         }

         Iterator var6 = var2;
         var3 = var6.next();
         var8 = var3;
         var7 = var1;
      } while (!var7.test(var8));

      return var3;
   }

   @Override
   public Collection getRegistry() {
      return this.m$$opLjay2jCOjhnIW0BQoTya8UaWqJQLWKDJr0VeaP3HqkHTFsuYXyKoV9rAyQnF2btoxj3AboEkCvVsibbXNB8SIhoGkHrm9hc;
   }

   private static CrashException c(CrashException var0) {
      return var0;
   }
}
