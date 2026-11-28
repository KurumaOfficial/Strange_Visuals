package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.textures.GpuTexture;
import java.util.List;

public final class oi {
   private static final int a = 2;
   private static final int b = 5;
   private static final long c = 4000000L;
   private static final int d = 32;
   private static final int e = 8;
   private static final int f = 32;
   private static final oi.a[] g;
   private static final float[] h;
   private static boolean i;
   private static boolean j;
   private static boolean k;
   private static boolean l;
   private static long m;
   private static int n;
   private static float o;
   private static int p;
   private static int q;
   private static boolean r;
   private static float s;
   private static boolean t;
   private static int u;
   private static float v;
   private static int w;
   private static final List<oi.b> x;
   private static List<oi.b> y;
   private static List<oi.b> z;

   public static native void a(boolean var0);

   public static native void a();

   public static native void b();

   public static native int a(float var0, float var1, float var2, float var3, float var4);

   private static native void a(float var0);

   private static native int a(oU var0, int var1, int var2, float var3, int var4, int var5, oi.b var6);

   private static native int a(oU var0, int var1, boolean var2, int var3, float var4, int var5, int var6, int var7, int var8, oi.b var9, boolean var10);

   public static native void c();

   private static native boolean a(oi.b var0);

   private static native void a(List<oi.b> var0, oi.b var1);

   private static native int a(int var0, float var1);

   private static native boolean a(oU var0, int var1, int var2, float var3, int var4, int var5, List<oi.b> var6);

   private static native void a(int var0, oi.a var1, int var2, List<oi.b> var3);

   private static native void a(float var0, float var1, float var2, float var3);

   private static native void a(int var0, float var1, float var2, float var3, float var4);

   private static native pb a(String var0);

   private static native void d();

   private oi() {
   }

   static {
      NativeMethodLookup.lookup(oi.class, 1474);
      compiled$clinit$5e8b5010();
   }

   private static final class a {
      final oN a;
      GpuTexture b;
      int c;
      int d;
      int e;
      int f;

      a(int var1) {
         this.compiled$init$68f790cd$1572(var1);
      }

      native boolean a(int var1, int var2);

      native void a();

      static {
         NativeMethodLookup.lookup(oi.a.class, 1472);
      }
   }

   private record b() {
      private final int a;
      private final int b;
      private final int c;
      private final int d;

      private b(int var1, int var2, int var3, int var4) {
         this.compiled$init$68f790ce$1573(var1, var2, var3, var4);
      }

      native int a();

      native int b();

      native boolean a(oi.b var1);

      native oi.b a(int var1, int var2, int var3);

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native int c();

      public native int d();

      public native int e();

      public native int f();

      static {
         NativeMethodLookup.lookup(oi.b.class, 1473);
      }
   }
}
