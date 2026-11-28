package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public final class su {
   private static final String a = "qwertyuiop[]asdfghjkl;'zxcvbnm,.`QWERTYUIOP{}ASDFGHJKL:\"ZXCVBNM<>~";
   private static final String b = "йцукенгшщзхъфывапролджэячсмитьбюёЙЦУКЕНГШЩЗХЪФЫВАПРОЛДЖЭЯЧСМИТЬБЮЁ";
   private static final String c = "іїєІЇЄ";
   private static final String d = "s]'S}\"";
   private static final String e = "абвгдежзийклмнопрстуфхцчшщъыьэюяёіїєґ";
   private static final String[] f;
   private static final Map<String, su.h> g;
   private static final int h = 8192;
   private static volatile su.e i;
   private static final double j = 0.3;
   private static final double k = 0.75;

   private su() {
   }

   static native String a(String var0);

   static native String b(String var0);

   private static native boolean b(char var0);

   private static native boolean h(String var0);

   private static native boolean i(String var0);

   static native String c(String var0);

   static native char a(char var0);

   static native List<String> d(String var0);

   private static native void a(StringBuilder var0, List<String> var1);

   private static native String j(String var0);

   private static native boolean k(String var0);

   private static native boolean c(char var0);

   static native String e(String var0);

   private static native int a(StringBuilder var0, String var1);

   public static native su.h f(String var0);

   public static native su.e g(String var0);

   public static native boolean a(String var0, String... var1);

   private static native su.i[] l(String var0);

   private static native void a(List<su.i> var0, su.c var1, double var2, String var4);

   private static native int a(int var0);

   static native double a(su.i var0, su.h var1, boolean var2, boolean var3);

   private static native double b(su.i var0, su.h var1, boolean var2, boolean var3);

   private static native double a(String var0, String var1, String var2, su.h var3, boolean var4, boolean var5, boolean var6);

   private static native boolean a(su.h var0, String var1);

   private static native int a(su.h var0, String var1, int var2);

   private static native boolean b(String var0, String[] var1);

   private static native boolean a(String var0, int var1, String[] var2, int var3, int var4, byte[][] var5);

   private static native int a(String var0, su.h var1, int var2);

   private static native int b(String var0, su.h var1, int var2);

   private static native int a(String var0, su.h var1, int var2, int var3);

   private static native double a(String var0, su.h var1);

   public static native <T> List<su.f<T>> a(su.e var0, Iterable<T> var1, Function<T, su.b[]> var2);

   public static native String a(String var0, String var1);

   static {
      NativeMethodLookup.lookup(su.class, 1820);
      compiled$clinit$5e8b5098();
   }

   private static final class a {
      double a;
      su.b b;
      su.i c;

      native void a(su.i[] var1, su.b[] var2);

      native boolean a();

      native boolean b();

      static {
         NativeMethodLookup.lookup(su.a.class, 1811);
      }
   }

   public static final class b {
      final su.h a;
      final double b;
      final boolean c;
      final String d;

      public b(String var1, double var2, boolean var4, String var5) {
         this.compiled$init$68f98f56$1941(var1, var2, var4, var5);
      }

      b(su.h var1) {
         this.compiled$init$68f98f56$1942(var1);
      }

      public native String a();

      static {
         NativeMethodLookup.lookup(su.b.class, 1812);
      }
   }

   private static enum c {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(su.c.class, 1813);
         compiled$clinit$68f98f57();
      }
   }

   public record d() {
      private final double b;
      private final su.b c;
      private final boolean d;
      private final boolean e;
      private final double f;
      static final su.d a;

      public d(double var1, su.b var3, boolean var4, boolean var5, double var6) {
         this.compiled$init$68f98f58$1944(var1, var3, var4, var5, var6);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native double a();

      public native su.b b();

      public native boolean c();

      public native boolean d();

      public native double e();

      static {
         NativeMethodLookup.lookup(su.d.class, 1814);
         compiled$clinit$68f98f58();
      }
   }

   public static final class e {
      private final String a;
      private final su.i[] b;
      private final su.i[][] c;

      e(String var1) {
         this.compiled$init$68f98f59$1945(var1);
      }

      public native String a();

      public native boolean b();

      public native boolean a(String... var1);

      public native boolean a(su.h var1);

      public native double b(String... var1);

      public native su.d a(su.b[] var1);

      static {
         NativeMethodLookup.lookup(su.e.class, 1815);
      }
   }

   public record f<T>() {
      private final T a;
      private final double b;
      private final su.d c;

      public f(T var1, double var2, su.d var4) {
         this.compiled$init$68f98f5a$1946(var1, var2, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native T a();

      public native double b();

      public native su.d c();

      static {
         NativeMethodLookup.lookup(su.f.class, 1816);
      }
   }

   private static final class g {
      private final StringBuilder a;
      private int b;

      g(int var1) {
         this.compiled$init$68f98f5b$1947(var1);
      }

      native void a(char var1, int var2, int var3);

      @Override
      public native String toString();

      static {
         NativeMethodLookup.lookup(su.g.class, 1817);
      }
   }

   public static final class h {
      final String[] a;
      final String b;
      final int[] c;
      final boolean[] d;
      final String e;
      final int[] f;
      final int[] g;

      h(String var1) {
         this.compiled$init$68f98f5c$1948(var1);
      }

      native boolean a();

      static {
         NativeMethodLookup.lookup(su.h.class, 1818);
      }
   }

   private static final class i {
      final su.c a;
      final double b;
      final String[] c;
      final String[] d;
      final String[] e;
      final String f;
      final String g;

      i(su.c var1, double var2, List<String> var4) {
         this.compiled$init$68f98f5d$1949(var1, var2, var4);
      }

      static {
         NativeMethodLookup.lookup(su.i.class, 1819);
      }
   }
}
