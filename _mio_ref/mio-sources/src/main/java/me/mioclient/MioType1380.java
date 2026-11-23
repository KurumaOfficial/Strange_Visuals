package me.mioclient;

import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.util.crash.CrashException;

public final class MioType1380 {
   private MioType1380() {
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(JsonObject var0, String... var1) {
      for (String var5 : var1) {
         String var7 = var5;
         JsonObject var6 = var0;
         if (!var6.has(var7)) {
            return false;
         }
      }

      return true;
   }

   public static boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(JsonObject var0) {
      JsonObject var3 = var0;
      Set var4 = var3.entrySet();
      Iterator var1 = var4.iterator();

      JsonObject var9;
      do {
         Iterator var5 = var1;
         if (!var5.hasNext()) {
            return true;
         }

         Iterator var6 = var1;
         Entry var2 = (Entry)var6.next();
         Entry var7 = var2;
         if (!(var7.getValue() instanceof JsonObject)) {
            break;
         }

         Entry var8 = var2;
         var9 = (JsonObject)var8.getValue();
      } while (m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var9));

      return false;
   }

   public static void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(JsonObject var0, String... var1) {
      for (String var5 : var1) {
         String var7 = var5;
         JsonObject var6 = var0;
         var6.remove(var7);
      }
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }
}
