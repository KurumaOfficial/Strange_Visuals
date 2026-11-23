package pulse.utils.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class ArmorRenderState {
   private static boolean a = false;

   public static void a(boolean var0) {
      a = var0;
   }

   public static boolean a() {
      return a;
   }

   public static void b() {
      a = false;
   }
}
