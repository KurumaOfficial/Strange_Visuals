package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;

public final class fR {
   private final fR.d a;

   private fR(fR.d var1) {
      this.compiled$init$5e8b4ee2$817(var1);
   }

   public static native fR a(String var0);

   public native double a(double var1);

   public static native fR a(fR var0);

   static {
      NativeMethodLookup.lookup(fR.class, 764);
   }

   private record a() implements fR.d {
      private final char a;
      private final fR.d b;
      private final fR.d c;

      private a(char var1, fR.d var2, fR.d var3) {
         this.compiled$init$68f3231f$811(var1, var2, var3);
      }

      @Override
      public native double eval(double var1);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native char a();

      public native fR.d b();

      public native fR.d c();

      static {
         NativeMethodLookup.lookup(fR.a.class, 758);
      }
   }

   private record b() implements fR.d {
      private final double a;

      private b(double var1) {
         this.compiled$init$68f32320$812(var1);
      }

      @Override
      public native double eval(double var1);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native double a();

      static {
         NativeMethodLookup.lookup(fR.b.class, 759);
      }
   }

   private record c() implements fR.d {
      private final String a;
      private final List<fR.d> b;

      private c(String var1, List<fR.d> var2) {
         this.compiled$init$68f32321$813(var1, var2);
      }

      @Override
      public native double eval(double var1);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native List<fR.d> b();

      static {
         NativeMethodLookup.lookup(fR.c.class, 760);
      }
   }

   private interface d {
      double eval(double var1);
   }

   private static final class e {
      private final String a;
      private int b;

      private e(String var1) {
         this.compiled$init$68f32323$814(var1);
      }

      private native fR.d a();

      private native fR.d b();

      private native fR.d c();

      private native fR.d d();

      private native fR.d e();

      private native String a(String var1);

      private native boolean f();

      private native double g();

      private native String h();

      private native void i();

      private native boolean a(char var1);

      private native boolean b(char var1);

      private native void c(char var1);

      static {
         NativeMethodLookup.lookup(fR.e.class, 761);
      }
   }

   private record f() implements fR.d {
      private final char a;
      private final fR.d b;

      private f(char var1, fR.d var2) {
         this.compiled$init$68f32324$815(var1, var2);
      }

      @Override
      public native double eval(double var1);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native char a();

      public native fR.d b();

      static {
         NativeMethodLookup.lookup(fR.f.class, 762);
      }
   }

   private static enum g implements fR.d {
      a;

      @Override
      public native double eval(double var1);

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(fR.g.class, 763);
         compiled$clinit$68f32325();
      }
   }
}
