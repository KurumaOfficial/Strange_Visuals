package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.regex.Pattern;

public final class r {
   static final int a = 64;
   public static final int b = 200;
   public static final int c = 16;
   static final int d = 4096;
   private static final Pattern e;
   private static final Pattern f;
   private static final Pattern g;

   public static native r.b a(String var0);

   static native void b(String var0);

   static native r.h a(String var0, r.b var1);

   public static native String a(String var0, r.b var1, String var2);

   static native String a(r.h var0, String var1);

   static native String b(r.h var0, String var1);

   public static native String a(String var0, r.b var1, String var2, String var3);

   static native String a(r.h var0, String var1, String var2);

   static native String b(r.h var0, String var1, String var2);

   private static native boolean b(String var0, r.b var1);

   private static native String a(r.a var0, String var1, r.b var2);

   private static native String a(String var0, char var1, r.b var2);

   private static native String a(String var0, char var1);

   private static native r.e c(String var0);

   private static native String a(String var0, String var1);

   private static native r.a a(String var0, int var1, int var2, boolean var3, String var4, boolean var5);

   private static native int a(String var0, int var1, char var2);

   private static native List<String> d(String var0);

   private static native boolean a(List<String> var0);

   private static native int a(String var0, int var1);

   private static native void a(r.h var0, boolean var1);

   private static native int a(String var0, boolean var1);

   private static native List<String> e(String var0);

   private static native void a(r.h var0);

   private static native void b(r.h var0);

   private static native int b(String var0, int var1);

   private static native int c(String var0, int var1);

   private r() {
   }

   static {
      NativeMethodLookup.lookup(r.class, 42);
      compiled$clinit$72889f7c();
   }

   record a() {
      private final String a;
      private final int b;
      private final int c;
      private final r.e d;
      private final char e;
      private final int f;
      private final int g;
      private final boolean h;

      a(String var1, int var2, int var3, r.e var4, char var5, int var6, int var7, boolean var8) {
         this.compiled$init$72deb539$35(var1, var2, var3, var4, var5, var6, var7, var8);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native int b();

      public native int c();

      public native r.e d();

      public native char e();

      public native int f();

      public native int g();

      public native boolean h();

      static {
         NativeMethodLookup.lookup(r.a.class, 34);
      }
   }

   public static enum b {
      a,
      b,
      c,
      d,
      e;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(r.b.class, 35);
         compiled$clinit$72deb53a();
      }
   }

   record c() {
      private final int a;
      private final int b;
      private final r.e c;
      private final char d;

      c(int var1, int var2, r.e var3, char var4) {
         this.compiled$init$72deb53b$37(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native int b();

      public native r.e c();

      public native char d();

      static {
         NativeMethodLookup.lookup(r.c.class, 36);
      }
   }

   static final class d {
      private static final String a = "файл не разобрался как JSON";
      private static final Pattern b;
      private final String c;
      private final List<r.a> d;
      private int e;

      d(String var1, List<r.a> var2) {
         this.compiled$init$72deb53c$38(var1, var2);
      }

      native void a();

      private native void a(String var1, boolean var2, int var3, int var4, int var5);

      private native void a(String var1, boolean var2, int var3);

      private native void b(String var1, boolean var2, int var3);

      private native void a(char var1);

      private native void b(char var1);

      private native String b();

      private native void c();

      private native void d();

      static {
         NativeMethodLookup.lookup(r.d.class, 37);
         compiled$clinit$72deb53c();
      }
   }

   static enum e {
      a,
      b,
      c,
      d,
      e,
      f;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(r.e.class, 38);
         compiled$clinit$72deb53d();
      }
   }

   record f() {
      private final int a;
      private final int b;
      private final r.g c;
      private final boolean d;

      f(int var1, int var2, r.g var3, boolean var4) {
         this.compiled$init$72deb53e$40(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native int b();

      public native r.g c();

      public native boolean d();

      static {
         NativeMethodLookup.lookup(r.f.class, 39);
      }
   }

   static enum g {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(r.g.class, 40);
         compiled$clinit$72deb53f();
      }
   }

   static final class h {
      final String a;
      final r.b b;
      final List<r.a> c;
      final List<r.f> d;

      h(String var1, r.b var2) {
         this.compiled$init$72deb540$42(var1, var2);
      }

      native r.a a(String var1);

      static {
         NativeMethodLookup.lookup(r.h.class, 41);
      }
   }
}
