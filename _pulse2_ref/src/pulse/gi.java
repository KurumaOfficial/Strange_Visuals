package pulse;

import aethereal.NativeMethodLookup;
import java.util.EnumSet;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.level.block.Block;

public final class gi {
   private static final String[] a;
   private static final String[] b;
   private static final String[] c;
   private static final String[] d;
   private static final String[] e;
   private static final EnumSet<gi.a> f;
   private static boolean g;

   private gi() {
   }

   public static native void a(ResourceManager var0);

   public static native boolean a(gi.a var0);

   public static native gi.a a(Block var0);

   private static native boolean a();

   private static native boolean b();

   private static native boolean c();

   private static native boolean d();

   private static native boolean a(String[] var0);

   private static native void a(ResourceManager var0, String var1, boolean var2);

   private static native boolean a(String var0, boolean var1);

   private static native void a(String var0);

   private static native boolean a(String var0, String... var1);

   private static native String b(String var0);

   private static native String c(String var0);

   static {
      NativeMethodLookup.lookup(gi.class, 808);
      compiled$clinit$5e8b4f18();
   }

   public static enum a {
      a,
      b,
      c,
      d,
      e;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(gi.a.class, 807);
         compiled$clinit$68f3edd5();
      }
   }
}
