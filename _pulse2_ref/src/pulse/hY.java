package pulse;

import aethereal.NativeMethodLookup;

public final class hY {
   private hY() {
   }

   public static native hY.c a(hY.a var0);

   static {
      NativeMethodLookup.lookup(hY.class, 1017);
   }

   public record a() {
      private final boolean a;
      private final boolean b;
      private final boolean c;
      private final boolean d;
      private final boolean e;
      private final boolean f;
      private final boolean g;
      private final boolean h;
      private final boolean i;

      public a(boolean var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, boolean var9) {
         this.compiled$init$68f42624$1100(var1, var2, var3, var4, var5, var6, var7, var8, var9);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native boolean a();

      public native boolean b();

      public native boolean c();

      public native boolean d();

      public native boolean e();

      public native boolean f();

      public native boolean g();

      public native boolean h();

      public native boolean i();

      static {
         NativeMethodLookup.lookup(hY.a.class, 1014);
      }
   }

   public static enum b {
      a,
      b,
      c,
      d,
      e,
      f;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(hY.b.class, 1015);
         compiled$clinit$68f42625();
      }
   }

   public record c() {
      private final hY.b a;
      private final boolean b;
      private final boolean c;

      public c(hY.b var1, boolean var2, boolean var3) {
         this.compiled$init$68f42626$1102(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native hY.b a();

      public native boolean b();

      public native boolean c();

      static {
         NativeMethodLookup.lookup(hY.c.class, 1016);
      }
   }
}
