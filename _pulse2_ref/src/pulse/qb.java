package pulse;

import aethereal.NativeMethodLookup;
import java.nio.FloatBuffer;
import java.util.List;
import java.util.Map;

public final class qb {
   public static final int a = 16;
   public static final int b = 64;
   public static final int c = 1024;
   public static final float d = 150.0F;
   private static final int e = 8;
   private static final double f = 3.0;
   private static final int g = 48;
   private static final float h = 0.06F;
   private static final float i = 0.75F;
   private static final double j = 1.0;
   private static final double k = 2.0;
   private final FloatBuffer l;
   private final FloatBuffer m;
   private final List<int[]> n;
   private boolean o;
   private boolean p;
   private boolean q;
   private boolean r;
   private int s;
   private int t;
   private final Map<Integer, qb.c> u;
   private double v;
   private int w;

   public qb() {
      this.compiled$init$5e8b5047$1726();
   }

   private static native FloatBuffer a(int var0);

   public native void a(float var1, float var2);

   public native float a();

   public native int b();

   public native int c();

   public static native float a(float var0);

   public native void a(double var1, double var3);

   public native void a(
      int var1, double var2, double var4, double var6, float var8, float var9, float var10, boolean var11, boolean var12, qb.a var13, qc.a var14
   );

   public native void d();

   public native void e();

   public native void a(qb.b var1);

   public native void f();

   public native boolean g();

   private native void a(double var1, double var3, double var5, float var7, int var8, boolean var9, qb.a var10, qc.a var11);

   private static native double[] a(
      double var0, double var2, double var4, double var6, double var8, double var10, double var12, int var14, boolean var15, qb.a var16, qc.a var17
   );

   private native void a(double var1, double var3, double var5, double var7, double var9, double var11, qb.a var13);

   private native void a(int var1, int var2, int var3, int var4, float var5);

   private native void a(int var1, int var2, int var3, int var4);

   private native void b(int var1, int var2, int var3, int var4);

   private native void h();

   private native void a(int var1, int var2);

   private native void b(int var1, int var2);

   private static native float b(float var0);

   static {
      NativeMethodLookup.lookup(qb.class, 1621);
   }

   public static final class a {
      final float[] a;
      final float[] b;
      final float[] c;
      final float d;
      final float e;
      final float f;
      final boolean g;

      private a(float[] var1, float[] var2, float[] var3, float var4, float var5, float var6, boolean var7) {
         this.compiled$init$68f85f44$1724(var1, var2, var3, var4, var5, var6, var7);
      }

      public static native qb.a a(float var0, float var1, float var2);

      public static native qb.a a(float var0, float var1);

      static {
         NativeMethodLookup.lookup(qb.a.class, 1619);
      }
   }

   public interface b {
      void a(int var1, int var2, int var3, int var4, FloatBuffer var5);

      void a(FloatBuffer var1);
   }

   private static final class c {
      double a;
      double b;
      double c;
      float d;
      float e;
      float f;
      boolean g;
      int h;

      native void a(double var1, double var3, double var5, float var7, float var8, float var9);

      static {
         NativeMethodLookup.lookup(qb.c.class, 1620);
      }
   }
}
