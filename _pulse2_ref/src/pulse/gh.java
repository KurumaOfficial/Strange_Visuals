package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.world.entity.player.Player;

public final class gh {
   private static final String a = "crawl";
   private static boolean b;
   private static boolean c;

   private gh() {
   }

   public static native boolean a();

   public static native boolean a(Player var0);

   static {
      NativeMethodLookup.lookup(gh.class, 806);
   }
}
