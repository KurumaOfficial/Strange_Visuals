package pulse;

import aethereal.NativeMethodLookup;

final class W {
   private static final byte[] a;
   private static final long b = 10L;

   private W() {
   }

   static native boolean a(String var0);

   static native String b(String var0);

   static native String c(String var0);

   private static native String a(String var0, String var1);

   static {
      NativeMethodLookup.lookup(W.class, 90);
      compiled$clinit$72889f61();
   }
}
