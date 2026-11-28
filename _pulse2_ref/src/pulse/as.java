package pulse;

import aethereal.NativeMethodLookup;

final class as {
   private static final String a = "/auth/game";
   private static final int b = 4;
   private static final String c = "ticket=";

   private as() {
   }

   static native boolean a(String var0);

   static native boolean b(String var0);

   static native String c(String var0);

   static {
      NativeMethodLookup.lookup(as.class, 145);
   }
}
