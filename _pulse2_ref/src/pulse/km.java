package pulse;

import aethereal.NativeMethodLookup;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

public final class km {
   public static final int a = 64;
   public static final int b = 512;
   private static final int f = 4;
   public static final long c = 60000L;
   public static final long d = 600000L;
   public static final String e = "UNKNOWN_TYPE";
   private final ArrayDeque<km.d> g;
   private final Map<km.a, LongOpenHashSet> h;
   private final Set<km.f> i;

   public km() {
      this.compiled$init$5e8b4f98$1301();
   }

   public static native boolean a(int var0, String var1);

   public static native int a(int var0);

   public static native long a(km.b var0);

   public native boolean a(km.a var1, km.b var2);

   public native boolean a(km.a var1, int var2, int var3);

   public native boolean a(km.a var1, km.e var2);

   public native boolean b(km.a var1, km.b var2);

   private native void a(km.d var1);

   public native int a(km.a var1);

   public native void a(List<km.d> var1);

   public native void b(List<km.d> var1);

   private native void b(km.d var1);

   public native boolean a();

   public native int b();

   public native List<km.d> b(int var1);

   public native void c(List<km.d> var1);

   public native void b(km.a var1);

   public native void c(km.a var1);

   public native void c();

   public static native km.c a(JSONObject var0);

   public static native long a(JSONObject var0, int var1);

   public static native JSONObject a(km.a var0, List<km.d> var1);

   static {
      NativeMethodLookup.lookup(km.class, 1215);
   }

   public record a() {
      private final int a;
      private final long b;

      public a(int var1, long var2) {
         this.compiled$init$68f5ce55$1293(var1, var2);
      }

      public native boolean a();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int b();

      public native long c();

      static {
         NativeMethodLookup.lookup(km.a.class, 1209);
      }
   }

   public record b() {
      private final int a;
      private final int b;
      private final int c;
      private final String d;
      private final int e;
      private final int f;

      public b(int var1, int var2, int var3, String var4, int var5, int var6) {
         this.compiled$init$68f5ce56$1294(var1, var2, var3, var4, var5, var6);
      }

      public static native km.b a(int var0, int var1, int var2, String var3, int var4, int var5);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int a();

      public native int b();

      public native int c();

      public native String d();

      public native int e();

      public native int f();

      static {
         NativeMethodLookup.lookup(km.b.class, 1210);
      }
   }

   public static enum c {
      a,
      b,
      c,
      d,
      e;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(km.c.class, 1211);
         compiled$clinit$68f5ce57();
      }
   }

   public record d() {
      private final km.a a;
      private final km.b b;
      private final km.e c;

      public d(km.a var1, km.b var2) {
         this(var1, var2, null);
      }

      public d(km.a var1, km.e var2) {
         this(var1, null, var2);
      }

      public d(km.a var1, km.b var2, km.e var3) {
         this.compiled$init$68f5ce58$1298(var1, var2, var3);
      }

      native long a();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native km.a b();

      public native km.b c();

      public native km.e d();

      static {
         NativeMethodLookup.lookup(km.d.class, 1212);
      }
   }

   public record e() {
      private final int a;
      private final int b;
      private final Map<String, Integer> c;

      public e(int var1, int var2, Map<String, Integer> var3) {
         this.compiled$init$68f5ce59$1299(var1, var2, var3);
      }

      public static native km.e a(int var0, int var1, String[] var2);

      public native long a();

      public native boolean b();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int c();

      public native int d();

      public native Map<String, Integer> e();

      static {
         NativeMethodLookup.lookup(km.e.class, 1213);
      }
   }

   private record f() {
      private final km.a a;
      private final long b;

      private f(km.a var1, long var2) {
         this.compiled$init$68f5ce5a$1300(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native km.a a();

      public native long b();

      static {
         NativeMethodLookup.lookup(km.f.class, 1214);
      }
   }
}
