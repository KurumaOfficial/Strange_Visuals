package pulse;

import aethereal.NativeMethodLookup;

public final class ri {
   public static final long a = 5000L;
   public static final long b = 500L;
   public static final long c = 7000L;

   private ri() {
   }

   public static native boolean a(rj.a var0, long var1);

   public static native rj.a a(rj.a var0, ri.a var1, boolean var2, long var3);

   static native rj.a a(ri.a var0, long var1);

   static {
      NativeMethodLookup.lookup(ri.class, 1713);
   }

   public record a() {
      private final Float a;
      private final float b;
      private final float c;
      private final float d;

      public a(Float var1, float var2, float var3, float var4) {
         this.compiled$init$68f8edea$1842(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Float a();

      public native float b();

      public native float c();

      public native float d();

      static {
         NativeMethodLookup.lookup(ri.a.class, 1712);
      }
   }
}
