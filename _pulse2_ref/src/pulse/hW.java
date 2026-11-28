package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.slf4j.Logger;

public class hW {
   private static final hW C;
   private static final Logger D;
   private static final boolean E = false;
   public static boolean a;
   public static float b;
   private static final boolean F = false;
   private static final float G = 1.6F;
   private static final float H = 1.5F;
   private static final float I = 0.3F;
   public static float c;
   public static float d;
   public static float e;
   public static float f;
   public static float g;
   public static float h;
   public static float i;
   public static float j;
   public static float k;
   public static float l;
   public static float m;
   public static float n;
   public static float o;
   private static final float J = 0.016666668F;
   private static final float K = 0.008333334F;
   private static final float L = 1.0E-4F;
   public static float p;
   public static float q;
   public static float r;
   public static float s;
   public static float t;
   public static float u;
   public static float v;
   public static float w;
   public static float x;
   public static float y;
   public static float z;
   public static float A;
   public static float B;
   private static final float M = 3.3F;
   private static final float N = 0.0F;
   private static final float O = 1.0F;
   private static final float P = 0.55F;
   private static final float Q = 0.0078F;
   private static final float R = 0.35F;
   private static final float S = 0.35F;
   private static final float T = 0.8F;
   private static final float U = 0.07F;
   private static final float V = 0.35F;
   private static final float W = 1.6F;
   private static final float X = 6.63F;
   private static final float Y = 9.69F;
   private static final float Z = 0.135F;
   private static final float aa = 0.06F;
   private static final float ab = 0.0375F;
   private static final float ac = 0.015F;
   private static final float ad = 0.0525F;
   private static final float ae = 0.0225F;
   private static final float af = 3.6F;
   private static final float ag = 1.56F;
   private static final float ah = 0.28F;
   private static final float ai = 0.045F;
   private static final float aj = 0.03F;
   private static final float ak;
   private static final float al = 0.12F;
   private static final float am = 1.28F;
   private static final float an = 0.35F;
   private static final float ao = 0.6F;
   private static final float ap = 5.31F;
   private static final float aq = 8.13F;
   private static final float ar = 0.085F;
   private static final float as = 0.035F;
   private static final float at = 0.03F;
   private static final float au = 0.012F;
   private static final float av = 0.038F;
   private static final float aw = 0.016F;
   private static final float ax = 1.85F;
   private static final float ay = 0.11F;
   private static final float az = 0.06F;
   private static final float aA = 0.022F;
   private static final float aB = 0.018F;
   private static final float aC = 1.22F;
   private static final float aD = 0.16F;
   private static final float aE = 0.2F;
   private static final float aF = -5.4F;
   private static final float aG = -8.8F;
   private static final float aH = 1.17F;
   private static final float aI = 0.68F;
   private static final float aJ = 0.14F;
   private static final float aK = 0.1F;
   private static final float aL = 0.52F;
   private static final float aM = 0.24F;
   private static final float aN = 0.55F;
   private static final float aO = 1.75F;
   private static final float aP = 0.16F;
   private static final float aQ = 0.85F;
   private static final float aR = 1.12F;
   private static final float aS = 35.0F;
   private static final float aT = 0.0F;
   private static final float aU = 5.8F;
   private static final float aV = -0.55F;
   private static final float aW = 0.0F;
   private static final float aX = 1.15F;
   private static final float aY = 0.12F;
   private static final float aZ = 0.012F;
   private static final float ba = 0.26F;
   private static final float bb = 2.25F;
   private static final float bc = 0.0F;
   private static final float bd = 0.08F;
   private static final float be = 4.6400003F;
   private static final float bf = 3.168F;
   private static final float bg = 0.6F;
   private static final float bh;
   private static final float bi = -0.09F;
   private static final float bj = 0.03F;
   private static final String bk = "sync_walk_arms";
   private static final float bl = 0.7F;
   private static final float bm = 0.75F;
   private static final float bn = 0.38F;
   private static final float bo = 1.35F;
   private static final float bp = 1.12F;
   private float bq;
   private float br;
   private float bs;
   private float bt;
   private float bu;
   private float bv;
   private boolean bw;
   private int bx;
   private float by;
   private double bz;
   private boolean bA;
   private float bB;
   private long bC;
   private float bD;
   private float bE;
   private float bF;
   private float bG;
   private float bH;
   private HumanoidArm bI;
   private float bJ;
   private float bK;
   private HumanoidArm bL;
   private final float[] bM;
   private final float[] bN;
   private final float[] bO;
   private boolean bP;
   private int bQ;
   private float bR;
   private double bS;
   private boolean bT;
   private boolean bU;
   private static final float bV = 0.05F;
   private float bW;
   private float bX;
   private float bY;
   private float bZ;
   private float ca;
   private float cb;
   private float cc;
   private float cd;
   private float ce;
   private float cf;
   private float cg;
   private float ch;
   private float ci;
   private float cj;
   private float ck;
   private float cl;
   private float cm;
   private float cn;
   private float co;
   private float cp;
   private float cq;
   private float cr;
   private float cs;
   private float ct;
   private float cu;
   private float cv;
   private float cw;
   private float cx;
   private float cy;
   private final RandomSource cz;
   private final hW.b cA;
   private boolean cB;
   private float cC;
   private float cD;
   private float cE;
   private float cF;
   private final float[] cG;
   private final float[] cH;
   private final float[] cI;
   private final float[] cJ;
   private final float[] cK;
   private final float[] cL;
   private float cM;
   private float cN;
   private float cO;
   private float cP;
   private float cQ;
   private final float[] cR;
   private final float[] cS;
   private final float[] cT;
   private final float[] cU;
   private final float[] cV;
   private float cW;
   private boolean cX;
   private float cY;
   private float cZ;
   private float da;
   private float db;
   private float dc;
   private float dd;
   private float de;
   private float df;
   private String dg;
   private hW.a dh;
   private hW.a di;
   private final hW.a dj;
   private String dk;
   private static final double dl = 0.1;
   private static final double dm = 0.1;
   private static final int dn = 1;
   private static final float do = 0.05F;
   private static final float dp = 3.0F;
   private static final float dq = 0.08F;
   private float dr;

   public hW() {
      this.compiled$init$5e8b4f25$1098();
   }

   public static native hW a();

   public native void a(HumanoidArm var1);

   public native void b(HumanoidArm var1);

   public native void c(HumanoidArm var1);

   public native void a(Minecraft var1);

   public native void a(LocalPlayer var1, float var2);

   public native void a(LocalPlayer var1);

   private native hW.a b(float var1);

   private native void a(hW.a var1);

   private native void b(LocalPlayer var1, float var2);

   private native void v();

   public native boolean b();

   public native boolean c();

   public native float d();

   public native void a(Matrix4f var1, float var2, HumanoidArm var3);

   public native void a(Matrix4f var1, float var2, HumanoidArm var3, float var4);

   private native void a(Matrix4f var1, HumanoidArm var2, boolean var3, float var4);

   private native void a(Matrix4f var1, HumanoidArm var2);

   private native void b(Matrix4f var1, HumanoidArm var2);

   private native float b(LocalPlayer var1);

   private native float c(LocalPlayer var1);

   private native boolean d(LocalPlayer var1);

   public native boolean e();

   public native float f();

   public native boolean g();

   public native float h();

   private native void a(String var1, LocalPlayer var2, float var3, boolean var4, boolean var5, float var6);

   private native void c(LocalPlayer var1, float var2);

   private native void a(HumanoidArm var1, float var2);

   private static native boolean a(String var0, String var1);

   private static native float a(float var0, float var1, float var2);

   private static native String a(fQ var0);

   private native void a(Matrix4f var1, hW.c var2);

   public native void b(Matrix4f var1, float var2, HumanoidArm var3);

   public native void b(Matrix4f var1, float var2, HumanoidArm var3, float var4);

   public native void c(Matrix4f var1, float var2, HumanoidArm var3);

   private native void a(Matrix4f var1, HumanoidArm var2, float var3, boolean var4);

   public native void a(Matrix4f var1, float var2);

   public native void b(Matrix4f var1, float var2);

   private static native float a(float var0, float var1);

   private native void b(float var1, float var2);

   public native float i();

   public native float j();

   public native float k();

   public native void d(Matrix4f var1, float var2, HumanoidArm var3);

   public native float l();

   public native float m();

   public native float n();

   public native float o();

   public native float p();

   public native float d(HumanoidArm var1);

   public native float e(HumanoidArm var1);

   public native float q();

   public native float r();

   public native void f(HumanoidArm var1);

   private native float g(HumanoidArm var1);

   private native float h(HumanoidArm var1);

   private native void c(float var1);

   private static native boolean e(LocalPlayer var0);

   private native boolean f(LocalPlayer var1);

   private native float b(HumanoidArm var1, float var2);

   private native boolean b(fQ var1);

   private native boolean c(fQ var1);

   private native boolean d(fQ var1);

   private native boolean e(fQ var1);

   private native boolean f(fQ var1);

   private native boolean d(LocalPlayer var1, float var2);

   private native boolean g(LocalPlayer var1);

   private native hW.c a(HumanoidArm var1, boolean var2);

   private native boolean w();

   private native float x();

   private native void y();

   private static native boolean a(String var0);

   private static native String g(fQ var0);

   public native float s();

   public native float t();

   private native float a(boolean var1);

   public native gr.h u();

   public native float a(float var1);

   private static native gr.h z();

   private static native gr.h A();

   public native float a(float var1, HumanoidArm var2);

   private static native gr.h a(fQ var0, HumanoidArm var1);

   private static native gr.h a(List<gr.g> var0, String var1);

   private static native boolean a(gr.g var0, String var1);

   private static native boolean b(String var0, String var1);

   private native boolean h(LocalPlayer var1);

   private native boolean i(LocalPlayer var1);

   private native boolean h(fQ var1);

   private native hW.c b(HumanoidArm var1, boolean var2);

   private static native boolean i(HumanoidArm var0);

   private static native boolean a(ItemStack var0, boolean var1);

   private static native ItemStack a(LocalPlayer var0, HumanoidArm var1);

   private static native float d(float var0);

   private static native float e(float var0);

   static {
      NativeMethodLookup.lookup(hW.class, 1012);
      compiled$clinit$5e8b4f25();
   }

   private static final class a {
      float a;
      float b;
      float c;
      float d;
      float e;
      float f;
      float g;
      float h;
      float i;
      float j;
      float k;
      float l;
      float m;
      float n;
      float o;
      float p;
      float q;
      float r;
      float s;
      float t;
      float u;
      float v;
      float w;
      float x;
      float y;
      float z;
      float A;
      float B;
      float C;
      float D;
      float E;
      float F;
      float G;
      float H;
      float I;
      float J;
      float K;
      float L;
      float M;
      float N;
      float O;
      float P;
      float[] Q;
      float[] R;
      float[] S;
      float[] T;
      float[] U;
      float[] V;
      float[] W;
      float[] X;
      float[] Y;
      float[] Z;
      float[] aa;
      boolean ab;
      boolean ac;
      boolean ad;
      HumanoidArm ae;
      HumanoidArm af;

      private a() {
      }

      static native hW.a a();

      private a(hW var1) {
         this.compiled$init$68f41ea2$1095(var1);
      }

      static native hW.a a(hW var0);

      static native void a(hW.a var0, hW.a var1, float var2, hW.a var3);

      private static native void a(float var0, float[] var1, float[] var2, float[] var3);

      native void b(hW var1);

      private static native void a(float[] var0, float[] var1);

      static {
         NativeMethodLookup.lookup(hW.a.class, 1009);
      }
   }

   private static final class b {
      private static final float a = -0.12F;
      private static final float b = 22.0F;
      private static final float c = 22.0F;
      private static final float d = 14.0F;
      private static final float e = -0.4F;
      private static final float f = 1.0F;
      private float g;
      private float h;
      private boolean i;

      native void a(boolean var1);

      native void a(float var1);

      native float a();

      static {
         NativeMethodLookup.lookup(hW.b.class, 1010);
      }
   }

   private static final class c {
      final float a;
      final float b;
      final float c;
      final float d;
      final float e;
      final float f;

      private c(float var1, float var2, float var3, float var4, float var5, float var6) {
         this.compiled$init$68f41ea4$1097(var1, var2, var3, var4, var5, var6);
      }

      static native hW.c a();

      native boolean b();

      native hW.c a(float var1);

      static native hW.c a(hW.c var0, hW.c var1, float var2);

      static {
         NativeMethodLookup.lookup(hW.c.class, 1011);
      }
   }
}
