package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;

final class ss {
   private static final Map<String, String[]> a;

   private ss() {
   }

   static native String[] a(String var0);

   private static native void a(String var0, String... var1);

   static {
      NativeMethodLookup.lookup(ss.class, 1806);
      compiled$clinit$5e8b5096();
   }
}
