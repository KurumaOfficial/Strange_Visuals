package pulse;

import aethereal.NativeMethodLookup;
import java.awt.Font;
import java.util.Map;

final class ot {
   private static final String[] a;
   private static final String[] b;
   private static final float c = 0.85F;
   private static final String d;
   private static final Map<Float, Font> e;
   private static volatile String[] f;
   private static final Map<Integer, String> g;
   private static final Map<String, Font> h;

   private ot() {
   }

   static native Font a(float var0);

   static native Font a(int var0, float var1);

   private static native String c(int var0);

   private static native String[] a();

   static native boolean a(int var0);

   static native boolean a(String var0, int var1);

   static native boolean b(int var0);

   static {
      NativeMethodLookup.lookup(ot.class, 1487);
      compiled$clinit$5e8b501b();
   }

   private static native String pick();
}
