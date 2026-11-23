package me.mioclient;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.function.Predicate;
import net.minecraft.util.crash.CrashException;

public final class MioType0343 extends MioType0708 {
   public MioType0343(String var1, String... var2) {
      super(var1, var2);
   }

   public MioType0343(String var1, Predicate var2, String... var3) {
      super(var1, var2, var3);
   }

   public String m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(String var1, int var2) {
      Locale var4 = Locale.ROOT;
      String var3 = var1;
      return var3.toLowerCase(var4);
   }

   public String m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(String var1, int var2) {
      Locale var4 = Locale.ROOT;
      String var3 = var1;
      return var3.toLowerCase(var4);
   }

   @Override
   public Collection m$$lGuulQ6vEza3s83gVqtV7SGSP3ZUVakhu5bJzZV1MYjZUegL6HA8dsQ1X5IA6hLsYMF32lRku8AEHhwmDKzo15BLUdynLAONx() {
      return Collections.emptyList();
   }

   @Override
   public void fromJson(JsonElement var1) {
      JsonElement var6 = var1;
      if (var6.isJsonArray()) {
         MioType0343 var7 = this;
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
            JsonElement var13 = var4;
            String var5 = var13.getAsString();
            MioType0343 var14 = this;
            Set var10000 = (Set)var14.getValue();
            String var16 = var5;
            Set var15 = var10000;
            var15.add(var16);
         }
      }
   }

   // $VF: synthetic method
   @Override
   public String m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Object var1) {
      String var10001 = (String)var1;
      int var4 = -121284217;
      String var3 = var10001;
      MioType0343 var2 = this;
      return var2.m$$tcry4FhbV8h8zdFUnfUB8pHVfK3rbo7DD7ZCGLysUSvquukE8ijXwsLwN8qay15ocSjJ5I8ciu86QfZ9fjjQjd2BXuQ4zBby5(var3, var4);
   }

   // $VF: synthetic method
   @Override
   public Object m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(String var1) {
      int var4 = -1975972756;
      String var3 = var1;
      MioType0343 var2 = this;
      return var2.m$$G2Q5oppxTWGsriZhen67wNgyP1l12hK6w1XMw2EyE3pBy1Tm4onrM7ILKcQ5G2hjZ25hHLLhlIUW3zVPHo8i744Y9o72ONdmC(var3, var4);
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
