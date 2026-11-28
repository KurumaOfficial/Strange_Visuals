package pulse;

import aethereal.NativeMethodLookup;
import java.util.Random;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

final class pI {
   static final float a = 1.9F;
   static final float b = 4.2F;
   static final float c = 10.9F;
   static final int d = 13;
   static final int e = 0;
   static final int f = 1;
   static final int g = 2;
   static final int h = 3;
   static final int i = 4;
   static final int j = 5;
   static final int k = 6;
   static final int l = 0;
   static final int m = 1;
   static final int n = 2;
   static final int o = 3;
   static final int p = 4;
   static final int q = 8;
   static final int r = 12;
   static final float s = 0.8F;
   static final float t = -1.1F;
   static final float u = 1.72F;
   private static final float F = 0.0F;
   private static final float G = -0.05F;
   private static final float H = 0.12F;
   private static final float I = 1.25F;
   private static final float J = 0.62F;
   private static final float K = -0.95F;
   private static final float L = -1.45F;
   private static final float M = -1.79F;
   private static final float N = 0.39F;
   private static final float O = 0.075F;
   static final float[] v;
   static final float[] w;
   private static final float[] P;
   private static final float Q = 18.0F;
   private static final int R = 256;
   private static final float S = 60.0F;
   static final float x = 1.45F;
   static final float y = 2.8F;
   static final int z = 8;
   static final Vector3f A;
   final Vector3f B;
   final Vector3f C;
   final Vector3f D;
   final Vector3f E;
   private final float[] T;
   private final float[] U;
   private final Vector3f V;
   private final Vector3f W;
   private final Vector3f X;
   private final Vector3f Y;
   private final Vector3f Z;
   private final float[] aa;
   private final float ab;
   private final float ac;
   private final Matrix4f ad;
   private final Quaternionf ae;
   private final float[][] af;
   private final float[] ag;
   private final int ah;
   private final Vector3f ai;
   private final Vector3f aj;
   private final Vector3f ak;
   private final Vector3f al;
   private final Vector3f am;
   private final Vector3f an;
   private final Quaternionf ao;
   private final Quaternionf ap;
   private final Matrix4f aq;

   pI(Vector3f var1, float var2, float var3, long var4, pI.b var6) {
      this.compiled$init$5e8b500f$1687(var1, var2, var3, var4, var6);
   }

   static native float a(float var0, float var1, float var2);

   static native float a(float var0);

   static native float b(float var0);

   static native float c(float var0);

   private static native float b(float var0, float var1);

   static native float a(float var0, float var1);

   static native float d(float var0);

   static native float e(float var0);

   static native float f(float var0);

   static native float g(float var0);

   static native float h(float var0);

   static native float i(float var0);

   static native float j(float var0);

   static native float k(float var0);

   static native float l(float var0);

   static native float m(float var0);

   static native float n(float var0);

   static native float o(float var0);

   static native float p(float var0);

   static native float q(float var0);

   static native float r(float var0);

   native Vector3f a(int var1, Vector3f var2);

   native void a(float var1, Vector3f var2, pI.d var3);

   native void a(float var1, pI.d var2);

   private native Vector3f a(float var1, Vector3f var2);

   private native Vector3f b(float var1, Vector3f var2);

   native Matrix4f a(float var1, Matrix4f var2);

   native Vector3f a(float var1, float var2, float var3, float var4, Vector3f var5);

   native void a(float var1, float[] var2);

   native Vector3f a(int var1, float var2, Vector3f var3);

   private native Matrix4f a(int var1, float var2, Matrix4f var3);

   private static native float t(float var0);

   native int a();

   native float a(int var1);

   native int b(int var1);

   native float c(int var1);

   private native float[] a(int var1, Random var2, pI.b var3, Vector3f var4, float[] var5, int[] var6);

   private static native float[] a(float[] var0, int var1);

   static native float s(float var0);

   private static native Vector3f a(float var0, float var1, Vector3f var2);

   private static native float c(float var0, float var1);

   private static native Vector3f a(float var0, float var1, float var2, boolean var3, Vector3f var4);

   private static native void a(pI.a var0, pI.c var1, float[] var2, float[] var3, int var4);

   private static native float a(float var0, float var1, float var2, float var3);

   private static native float[] a(float var0, float var1, int var2);

   private static native int a(int var0, float var1, float var2, float var3);

   private static native void a(pI.a var0, float var1);

   private static native void a(pI.a var0, int var1, Random var2);

   static {
      NativeMethodLookup.lookup(pI.class, 1583);
      compiled$clinit$5e8b500f();
   }

   private static native float[] cosineRange(int var0);

   static final class a {
      private float[] a;
      private int b;

      a() {
         this.compiled$init$68f78d0c$1686();
      }

      native void a(Vector3f var1, Vector3f var2, Vector3f var3, Vector3f var4, Vector3f var5, Vector3f var6, int var7);

      native void a(Vector3f var1, Vector3f var2, Vector3f var3, Vector3f var4, int var5);

      private native void a(Vector3f var1, Vector3f var2, int var3, int var4, float var5);

      native float[] a();

      static {
         NativeMethodLookup.lookup(pI.a.class, 1582);
      }
   }

   interface b {
      float at(float var1, float var2);
   }

   private interface c {
      Vector3f at(float var1, float var2, Vector3f var3);
   }

   interface d {
      void a(String var1, float var2);

      void a(String var1, float var2, float var3, float var4);

      void a(String var1, float var2, float var3, float var4, float var5);

      void a(String var1, float[] var2);
   }
}
