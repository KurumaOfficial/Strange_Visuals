package pulse;

import aethereal.NativeMethodLookup;

public final class gQ {
   private static final ThreadLocal<Boolean> a;

   private gQ() {
   }

   public static native void a();

   public static native void b();

   public static native boolean c();

   static {
      NativeMethodLookup.lookup(gQ.class, 877);
      compiled$clinit$5e8b4f00();
   }
}
