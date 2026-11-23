package pulse.utils.net;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class FunTimeDomains {
   private static final String[] a = new String[]{"funtime.su", "funtime.sh", "funtime.me", "funtime.dev"};
   private static final boolean b = false;

   private FunTimeDomains() {
   }

   public static boolean a(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0.toLowerCase().trim();
         int var2 = var1.indexOf(58);
         if (var2 >= 0) {
            var1 = var1.substring(0, var2);
         }

         if (var1.endsWith(".")) {
            var1 = var1.substring(0, var1.length() - 1);
         }

         for (String var6 : a) {
            if (var1.equals(var6) || var1.endsWith("." + var6)) {
               return true;
            }
         }

         return false;
      } else {
         return false;
      }
   }
}
