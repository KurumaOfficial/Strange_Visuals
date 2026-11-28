package pulse;

import aethereal.NativeMethodLookup;
import java.util.Objects;
import java.util.Random;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

final class pH {
   static final float a = 0.42F;
   static final float b = 0.6F;
   static final float c = 0.78F;
   static final float d = 1.08F;
   static final float e = 1.05F;
   static final float f = 1.6F;
   static final float g = 1.65F;
   static final float h = 2.13F;
   static final float i = 2.25F;
   static final float j = 3.35F;
   static final float k = 3.8F;
   static final float l = 3.92F;
   static final float m = 4.2F;
   static final float n = 4.26F;
   static final float o = 6.0F;
   static final float p = 6.8F;
   private static final float T = (float) (Math.PI / 2);
   static final int q = 24;
   static final float r = 0.0F;
   static final float s = 1.0F;
   static final float t = 2.0F;
   static final float u = 3.0F;
   static final float v = 4.0F;
   static final float w = 5.0F;
   private static final int U = 10;
   private static final float[][] V;
   private static final float W = 1.55F;
   private static final float X = 0.17F;
   private static final float Y = 0.058F;
   private static final float Z = 0.42F;
   private static final float aa = 0.26F;
   private static final float ab = 0.3F;
   private static final float ac = 0.22F;
   private static final float ad = 0.2F;
   private static final int ae = 14;
   private static final int af = 9;
   private static final int ag = 28;
   private static final float ah = 1.12F;
   private static final float ai = 1.22F;
   private static final float aj = 0.7F;
   private static final float ak = 0.68F;
   private static final int[] al;
   private static final float[] am;
   private static final float an = 0.18F;
   private static final float[] ao;
   final float x;
   final float y;
   final float z;
   final Vector3f A;
   final Vector3f B;
   final Vector3f C;
   final Vector3f D;
   final Vector3f E;
   final Vector3f F;
   final Vector3f G;
   final float H;
   final float I;
   final float J;
   final float K;
   final float L;
   final Vector3f M;
   private final Vector3f ap;
   private final Vector3f aq;
   private final Vector3f ar;
   final float[] N;
   private final float as;
   private final float at;
   private final float au;
   private final float av;
   private final float aw;
   private final Vector3f ax;
   private final Vector3f ay;
   private final Quaternionf az;
   private final Quaternionf aA;
   private final Vector3f aB;
   private final Vector3f aC;
   private final Vector3f aD;
   private final Vector3f aE;
   private final Vector3f aF;
   private final Quaternionf aG;
   private final Vector3f aH;
   private final float aI;
   private final float aJ;
   private final pH.a[] aK;
   private final float[] aL;
   private final Vector3f[] aM;
   private float aN;
   final Vector3f O;
   final Quaternionf P;
   float Q;
   final Vector3f R;
   final Vector3f S;
   private final Matrix4f aO;
   private float aP;
   private float aQ;
   private float aR;
   private float aS;
   private float aT;
   private float aU;
   private float aV;
   private final Vector3f aW;
   private final Vector3f aX;
   private float aY;
   private float aZ;
   private float ba;
   private float bb;
   private float bc;
   private float bd;
   private float be;
   private float bf;
   private final float[][] bg;
   private final Vector3f bh;
   private final Vector3f bi;
   private final Vector3f bj;
   private final Vector3f bk;
   private final Vector3f bl;
   private final Vector3f bm;
   private final Vector3f bn;
   private final Vector3f bo;
   private final Vector3f bp;
   private final Vector3f bq;
   private final Vector3f[] br;
   private final Vector3f[] bs;
   private final Vector3f[] bt;
   private final float[] bu;
   private final float[] bv;
   private final float[] bw;
   private final float[] bx;
   private final float[] by;
   private final float[] bz;
   private final float[] bA;
   private final float[] bB;
   private final Vector3f bC;
   private final Vector3f bD;
   private final Vector3f bE;
   private final Vector3f bF;
   private final Vector3f bG;
   private final Matrix3f bH;
   private final Quaternionf bI;
   private final Quaternionf bJ;
   private static final float[] bK;
   private static final float[] bL;
   private static final float[] bM;
   private static final float[] bN;

   pH(Vector3f var1, float var2, float var3, float var4, long var5) {
      this.compiled$init$5e8b500e$1685(var1, var2, var3, var4, var5);
   }

   native Vector3f a();

   native int b();

   native Vector3f a(int var1);

   static native boolean a(float var0);

   static native boolean b(float var0);

   static native boolean c(float var0);

   static native boolean d(float var0);

   static native float e(float var0);

   static native float f(float var0);

   native float g(float var1);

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

   native Matrix4f a(float var1, Matrix4f var2);

   private native Matrix4f b(float var1, Matrix4f var2);

   native void s(float var1);

   private native void x(float var1);

   private native void y(float var1);

   private native void z(float var1);

   private native float a(Quaternionf var1);

   native void a(float var1, pH.b var2);

   private native void b(float var1, pH.b var2);

   private static native void a(int var0, Vector3f[] var1);

   private static native void a(Vector3f[] var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9);

   private native void a(float var1, float var2, float var3, Vector3f var4);

   private native float a(float var1, float var2);

   private native float b(float var1, float var2);

   private native void a(float var1, float var2, float[] var3);

   private native float A(float var1);

   private native Vector3f a(Vector3f var1, Vector3f var2);

   private native Vector3f b(Vector3f var1, Vector3f var2);

   private native void c(float var1, pH.b var2);

   private native void a(int var1, int var2, int var3, float var4);

   private native void a(int var1, Vector3f var2, float[] var3, float var4);

   private static native void a(int var0, int var1, float[] var2);

   private native void a(float var1, float var2, float var3, pH.b var4);

   private native void a(int var1, int var2, int var3);

   private native void d(float var1, pH.b var2);

   private native void e(float var1, pH.b var2);

   private native void a(pH.a var1, float var2, pH.b var3);

   private native void a(pH.b var1, int var2, Vector3f var3, float[] var4, float var5);

   private native void a(Vector3f var1, Vector3f var2, Vector3f var3);

   private native void b(pH.a var1, float var2, pH.b var3);

   private native void a(pH.b var1, int var2, boolean var3);

   private native void a(int var1, int var2, boolean var3, Vector3f var4, Vector3f var5, Vector3f var6);

   private static native void a(int var0, Vector3f var1, Vector3f var2, Vector3f var3);

   private static native void a(Vector3f var0, Vector3f var1, Vector3f var2, float var3, Vector3f var4);

   private native void a(int var1, Vector3f var2, Vector3f var3, float var4, float var5, float var6, float var7, Vector3f var8, Vector3f var9);

   private native void a(pH.b var1, Vector3f var2);

   private native void a(pH.b var1);

   static native float a(float var0, float var1, float var2);

   static native float b(float var0, float var1, float var2);

   static native float t(float var0);

   static native float u(float var0);

   static native float v(float var0);

   static native float w(float var0);

   static native float a(float var0, float var1, float var2, float var3);

   static native float c(float var0, float var1, float var2);

   private static native float B(float var0);

   private static native float C(float var0);

   private static native float D(float var0);

   private static native float E(float var0);

   private static native float d(float var0, float var1, float var2);

   private static native float e(float var0, float var1, float var2);

   static {
      NativeMethodLookup.lookup(pH.class, 1581);
      compiled$clinit$5e8b500e();
   }

   private static native float[] dieMesh();

   private final class a {
      final int a;
      final Vector3f b;
      final float c;
      final float d;
      final float e;
      final float f;
      final float g;
      final float h;
      final Vector3f i;
      final Vector3f j;
      final Vector3f k;
      final Vector3f l;
      float m;
      float n;
      int o;
      float p;
      final float[] q;
      final Vector3f r;
      final Vector3f s;
      final Vector3f t;
      final Vector3f u;
      final Quaternionf v;
      float w;
      boolean x;

      a(int var2, float[] var3, Random var4) {
         Objects.requireNonNull(pH.this);
         super();
         this.compiled$init$68f7894b$1683(pH.this, var2, var3, var4);
      }

      native void a();

      native float b();

      native void a(int var1, Vector3f var2);

      native void a(float var1);

      private native void a(float var1, Vector3f var2, Vector3f var3);

      static {
         NativeMethodLookup.lookup(pH.a.class, 1579);
      }
   }

   static final class b {
      float[] a;
      int b;

      b() {
         this.compiled$init$68f7894c$1684();
      }

      native void a();

      native int b();

      private native void a(float[] var1);

      static {
         NativeMethodLookup.lookup(pH.b.class, 1580);
      }
   }
}
