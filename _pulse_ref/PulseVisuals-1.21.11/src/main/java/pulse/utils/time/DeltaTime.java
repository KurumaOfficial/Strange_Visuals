package pulse.utils.time;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class DeltaTime {
   private static long a;

   public static long a() {
      return System.currentTimeMillis() - a;
   }

   public static void b() {
      a = System.currentTimeMillis();
   }
}
