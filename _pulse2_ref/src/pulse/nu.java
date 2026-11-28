package pulse;

import aethereal.NativeMethodLookup;
import java.util.Collection;
import java.util.Map;
import net.minecraft.client.multiplayer.PlayerInfo;

public final class nu {
   private static final int a = 2048;
   private static final String b;
   private static final Map<String, String> c;
   private static PlayerInfo[] d;
   private static String[] e;
   private static int f;
   private static boolean g;
   private static Collection<PlayerInfo> h;
   private static long i;

   private nu() {
   }

   public static native String a(String var0);

   public static native boolean a();

   private static native void a(Collection<PlayerInfo> var0);

   private static native void b(Collection<PlayerInfo> var0);

   static {
      NativeMethodLookup.lookup(nu.class, 1424);
      compiled$clinit$5e8b4ffd();
   }
}
