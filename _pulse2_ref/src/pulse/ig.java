package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import java.util.Set;
import java.util.function.IntSupplier;

public final class ig {
   private static final Map<String, IntSupplier> a;
   private static final Map<String, gu> b;
   private static final Set<String> c;
   private static final Set<String> d;

   private ig() {
   }

   public static native void a();

   public static native void b();

   static native boolean a(gr.g var0);

   static native boolean b(gr.g var0);

   static native boolean a(gr.g var0, String var1);

   static native String c(gr.g var0);

   private static native boolean d(gr.g var0);

   static {
      NativeMethodLookup.lookup(ig.class, 1027);
      compiled$clinit$5e8b4f54();
   }
}
