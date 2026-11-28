package pulse;

import aethereal.NativeMethodLookup;
import java.nio.file.Path;
import java.util.Map;

final class dX {
   private static final int a = 32;
   private static final Map<String, dX.a> b;
   private static boolean c;

   static native dX.a a(String var0);

   static native void a(String var0, dJ var1);

   private static native Path a();

   private static native void b();

   private static native void c();

   private dX() {
   }

   static {
      NativeMethodLookup.lookup(dX.class, 485);
      compiled$clinit$5e8b4eaa();
   }

   record a() {
      private final int a;
      private final int b;
      private final int c;

      a(int var1, int var2, int var3) {
         this.compiled$init$68f250e7$529(var1, var2, var3);
      }

      native void a(dJ var1);

      static native dX.a b(dJ var0);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native int b();

      public native int c();

      static {
         NativeMethodLookup.lookup(dX.a.class, 484);
      }
   }
}
