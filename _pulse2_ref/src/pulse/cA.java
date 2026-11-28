package pulse;

import aethereal.NativeMethodLookup;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

final class cA {
   final int a;
   final int b;
   final List<cA.a> c;

   native boolean a();

   private cA(int var1, int var2, List<cA.a> var3) {
      this.compiled$init$5e8b4e74$381(var1, var2, var3);
   }

   static native cA a(Path var0) throws IOException;

   static native cA a(byte[] var0) throws IOException;

   private static native boolean a(byte[] var0, int var1, String var2);

   private static native int a(byte[] var0, int var1);

   private static native int b(byte[] var0, int var1);

   static {
      NativeMethodLookup.lookup(cA.class, 334);
   }

   record a() {
      private final int a;
      private final int b;
      private final int c;
      private final int d;
      private final int e;
      private final boolean f;
      private final boolean g;

      a(int var1, int var2, int var3, int var4, int var5, boolean var6, boolean var7) {
         this.compiled$init$68f18631$380(var1, var2, var3, var4, var5, var6, var7);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native int b();

      public native int c();

      public native int d();

      public native int e();

      public native boolean f();

      public native boolean g();

      static {
         NativeMethodLookup.lookup(cA.a.class, 333);
      }
   }
}
