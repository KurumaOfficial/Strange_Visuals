package pulse;

import aethereal.NativeMethodLookup;

public final class od {
   private static long a;

   private od() {
   }

   public static native long a();

   public static native void b();

   static {
      NativeMethodLookup.lookup(od.class, 1467);
   }
}
