package pulse;

import aethereal.NativeMethodLookup;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;

public final class sl {
   private static final int a = 8192;
   private static final Int2ObjectMap<String> b;
   private static final Int2ObjectMap<String> c;
   private static final Int2ObjectMap<String> d;

   public static native String a(float var0);

   public static native String b(float var0);

   public static native String c(float var0);

   private sl() {
   }

   static {
      NativeMethodLookup.lookup(sl.class, 1798);
      compiled$clinit$5e8b508f();
   }
}
