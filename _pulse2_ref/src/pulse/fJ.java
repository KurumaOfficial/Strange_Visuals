package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;

final class fJ {
   private boolean a;
   private Object b;
   private long c;
   private float d;

   native fJ.b a(Object var1, long var2, float var4, float var5, float var6);

   native void a();

   static {
      NativeMethodLookup.lookup(fJ.class, 728);
   }

   record a() {
      private final float a;
      private final float b;
      private final boolean c;

      a(float var1, float var2, boolean var3) {
         this.compiled$init$68f30517$774(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native float a();

      public native float b();

      public native boolean c();

      static {
         NativeMethodLookup.lookup(fJ.a.class, 726);
      }
   }

   record b() {
      private final boolean a;
      private final List<fJ.a> b;

      b(boolean var1, List<fJ.a> var2) {
         this.compiled$init$68f30518$775(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native boolean a();

      public native List<fJ.a> b();

      static {
         NativeMethodLookup.lookup(fJ.b.class, 727);
      }
   }
}
