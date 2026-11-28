package pulse;

import aethereal.NativeMethodLookup;
import java.util.Random;

public final class pz {
   public static final int a = 8;
   public static final int b = 32;
   public static final int c = 18;
   public static final float d = 0.0F;
   public static final float e = 1.0F;
   public static final float f = 2.0F;
   public static final float g = 3.0F;
   private static final int i = 7;
   private static final float j = (float) Math.PI;
   private static final float k = (float) (Math.PI * 2);
   private static final float[][] l;
   private static final int m = 7;
   private static final int n = 2;
   public static final float h = 3.4F;

   private pz() {
   }

   private static native void a(pz.d var0, int var1, float var2, Random var3, pz.a var4);

   public static native void a(pz.c var0, pz.d var1, float var2, Random var3);

   public static native void a(pz.c var0, pz.d var1, int var2, int var3, float var4, Random var5);

   private static native void a(pz.c var0, pz.d var1, int var2, int var3, Random var4);

   private static native void a(pz.c var0, pz.d var1, int var2, float var3, Random var4);

   public static native float a(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8);

   public static native float a(float var0);

   public static native float a(float var0, float var1);

   public static native void a(pz.c var0, pz.d var1, float var2, int var3, Random var4);

   public static native int a(pz.d var0);

   private static native float[] a(float[] var0, float[] var1, int var2, int var3, Random var4);

   private static native int a(float[] var0, int var1, float[] var2, int var3);

   private static native long a(float[] var0, int var1);

   public static native void a(pz.c var0, float var1, float var2, float var3);

   public static native void a(float var0, float var1, float var2, float var3, float var4, pz.b var5);

   public static native void a(pz.c var0, pz.b var1, float var2, float[] var3, float[] var4, pz.e var5);

   private static native int a(float[] var0, int var1, Random var2);

   private static native float a(float[] var0, int var1, int var2);

   private static native float b(float[] var0, int var1);

   private static native float c(float[] var0, int var1);

   private static native float a(float[] var0, int var1, int var2, int var3);

   private static native void a(float[] var0, int var1, float var2, float var3, float[] var4);

   private static native void a(float[] var0, float[] var1);

   static native float b(float var0);

   static native float a(float var0, float var1, float var2);

   static native float c(float var0);

   static native float d(float var0);

   static {
      NativeMethodLookup.lookup(pz.class, 1563);
      compiled$clinit$5e8b5040();
   }

   private static native float[][] buildCube();

   private interface a {
      void accept(float[] var1, float[] var2, float[] var3);
   }

   public static final class b {
      public float a;
      public float b;
      public float c;
      public float d;
      public float e;
      public float f;
      public float g;
      public float h;
      public float i;
      public float j;
      public float k;
      public float l;
      public float m;
      public float n;
      public float o;
   }

   public static final class c {
      private float[] a;
      private int b;
      private int[] c;
      private int d;
      private final float[] e;

      public c() {
         this.compiled$init$68f844ff$1665();
      }

      public native pz.c a();

      public native float[] b();

      public native int c();

      public native float[] d();

      public native void e();

      public native int[] f();

      private native void a(float[] var1, float[] var2, float var3, float var4, float var5, float var6);

      public native void a(float[] var1, float[] var2, float[] var3, float[] var4, float var5, int var6);

      public native void a(float[] var1, float[] var2, float[] var3, float var4, float var5);

      public native void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9);

      static {
         NativeMethodLookup.lookup(pz.c.class, 1560);
      }
   }

   public static final class d {
      final float[] a;
      final int[] b;

      public d(float[] var1, int[] var2) {
         this.compiled$init$68f84500$1666(var1, var2);
      }

      public native int a();

      public native int b();

      public native float c();

      public native float[] a(float var1, float var2, float var3);

      public native float[] a(int var1, Random var2);

      native float a(int var1);

      native float[] a(int var1, int var2);

      static {
         NativeMethodLookup.lookup(pz.d.class, 1561);
      }
   }

   public interface e {
      void draw(int var1, pz.c var2);
   }

   private static final class f {
      float[] a;
      int[] b;
      int c;

      private f() {
         this.compiled$init$68f84502$1667();
      }

      native void a(float[] var1, float[] var2, float[] var3, int var4);

      static {
         NativeMethodLookup.lookup(pz.f.class, 1562);
      }
   }
}
