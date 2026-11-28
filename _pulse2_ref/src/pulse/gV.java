package pulse;

import aethereal.NativeMethodLookup;

public final class gV {
   private static final ThreadLocal<Boolean> a;

   private gV() {
   }

   public static native void a();

   public static native void b();

   public static native boolean c();

   static {
      NativeMethodLookup.lookup(gV.class, 884);
      compiled$clinit$5e8b4f05();
   }
}
