package pulse;

import aethereal.NativeMethodLookup;

final class ah {
   static final int a = 1;
   static final int b = 2;
   static final int c = 4;
   static final int d = 8;
   static final int e = 16;
   static final int f = 32;

   private ah() {
   }

   static native int a(int var0);

   static native int b(int var0);

   static native int c(int var0);

   static native int d(int var0);

   static {
      NativeMethodLookup.lookup(ah.class, 106);
   }
}
