package me.mioclient;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.Collection;
import java.util.Iterator;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry.Reference;
import net.minecraft.util.Identifier;
import net.minecraft.util.crash.CrashException;

public final class MioType1310 extends MioType0708 {
   private final Registry m$$Wa4RITJ5efRw1YRV29NOaY9YF3Yn8NnHwiX5lkmygWxm0ZX6IyElZSzCqu1FRfKP6JBDf0WPIF7R6M8yKEUfCPyrHqwbs9UqQ;

   @SafeVarargs
   public MioType1310(String var1, Registry var2, Object... var3) {
      super(var1, var3);
      this.m$$Wa4RITJ5efRw1YRV29NOaY9YF3Yn8NnHwiX5lkmygWxm0ZX6IyElZSzCqu1FRfKP6JBDf0WPIF7R6M8yKEUfCPyrHqwbs9UqQ = var2;
   }

   @SafeVarargs
   public MioType1310(String var1, Registry var2, Predicate var3, Object... var4) {
      super(var1, var3, var4);
      this.m$$Wa4RITJ5efRw1YRV29NOaY9YF3Yn8NnHwiX5lkmygWxm0ZX6IyElZSzCqu1FRfKP6JBDf0WPIF7R6M8yKEUfCPyrHqwbs9UqQ = var2;
   }

   @Override
   public Object m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(String var1) {
      Registry var10000 = this.m$$Wa4RITJ5efRw1YRV29NOaY9YF3Yn8NnHwiX5lkmygWxm0ZX6IyElZSzCqu1FRfKP6JBDf0WPIF7R6M8yKEUfCPyrHqwbs9UqQ;
      String var2 = var1;
      Identifier var4 = Identifier.of(var2);
      Registry var3 = var10000;
      Optional var9 = var3.getEntry(var4);
      Function<Reference, Object> lambdaLocal6 = Reference::value;
      Optional var5 = var9;
      Optional var10 = var5.map(lambdaLocal6);
      Object var8 = null;
      Optional var7 = var10;
      return var7.orElse(var8);
   }

   @Override
   public String m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Object var1) {
      Object var4 = var1;
      Registry var3 = this.m$$Wa4RITJ5efRw1YRV29NOaY9YF3Yn8NnHwiX5lkmygWxm0ZX6IyElZSzCqu1FRfKP6JBDf0WPIF7R6M8yKEUfCPyrHqwbs9UqQ;
      Identifier var2 = var3.getId(var4);
      if (var2 == null) {
         return null;
      }

      Identifier var5 = var2;
      return var5.toShortTranslationKey();
   }

   @Override
   public Collection m$$lGuulQ6vEza3s83gVqtV7SGSP3ZUVakhu5bJzZV1MYjZUegL6HA8dsQ1X5IA6hLsYMF32lRku8AEHhwmDKzo15BLUdynLAONx() {
      Registry var1 = this.m$$Wa4RITJ5efRw1YRV29NOaY9YF3Yn8NnHwiX5lkmygWxm0ZX6IyElZSzCqu1FRfKP6JBDf0WPIF7R6M8yKEUfCPyrHqwbs9UqQ;
      Stream var2 = var1.stream();
      return var2.toList();
   }

   @Override
   public void fromJson(JsonElement var1) {
      JsonElement var6 = var1;
      if (var6.isJsonArray()) {
         MioType1310 var7 = this;
         Set var8 = (Set)var7.getValue();
         var8.clear();
         JsonElement var9 = var1;
         JsonArray var2 = var9.getAsJsonArray();
         JsonArray var10 = var2;
         Iterator var3 = var10.iterator();

         while (true) {
            Iterator var11 = var3;
            if (!var11.hasNext()) {
               return;
            }

            Iterator var12 = var3;
            JsonElement var4 = (JsonElement)var12.next();
            Registry var10000 = this.m$$Wa4RITJ5efRw1YRV29NOaY9YF3Yn8NnHwiX5lkmygWxm0ZX6IyElZSzCqu1FRfKP6JBDf0WPIF7R6M8yKEUfCPyrHqwbs9UqQ;
            JsonElement var13 = var4;
            String var14 = var13.getAsString();
            Identifier var16 = Identifier.of(var14);
            Registry var15 = var10000;
            Object var5 = var15.get(var16);
            MioType1310 var17 = this;
            Set var20 = (Set)var17.getValue();
            Object var19 = var5;
            Set var18 = var20;
            var18.add(var19);
         }
      }
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Consumer var1) {
      MioType1310 var2 = this;
      Set var4 = (Set)var2.getValue();
      Consumer var3 = var1;
      var3.accept(var4);
      int var6 = 199708397;
      MioType1310 var5 = this;
      var5.m$$6D2cpufuyZd8bq3MdYyEeEUPfz5UkdGF1EEKNltk96gQaoz9FoZ8oKHdn0HKp2dPssoEtxkhJf9qDbBfrB3TJpYw0aJaRlY3f(var6);
   }

   public Registry m$$qE0nSiuMdqcf0xqOF3ahyEacR5e5m286HJqLEnyahSoeg1CK0PY8yUIG0S8mJMWDHX3elT8LaZnU0KC96PCWr7nwncjoq7sLu(int var1) {
      return this.m$$Wa4RITJ5efRw1YRV29NOaY9YF3Yn8NnHwiX5lkmygWxm0ZX6IyElZSzCqu1FRfKP6JBDf0WPIF7R6M8yKEUfCPyrHqwbs9UqQ;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
