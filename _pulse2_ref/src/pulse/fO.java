package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiFunction;
import java.util.regex.Pattern;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.HumanoidArm;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.slf4j.Logger;

public class fO {
   private final boolean a;
   private fO.j b;
   private fQ c;
   private long d;
   private fO e;
   private boolean f;
   private boolean g;
   private final fO.f h;
   private final fO.f i;
   private float j;
   private float k;
   private static final boolean l = false;
   private static final Logger m;
   private static final AtomicInteger n;
   private static final float o = 0.28F;
   private static final float p = 0.2F;
   private static final float q = 1.8F;
   private static final float r = 1.0F;
   private static final float s = 0.0F;
   private static final float t = 0.0F;
   private static final String u = "anim_speed_";
   private static final Pattern v;
   private static final float w = 0.5F;
   private static final float x = 5.5F;
   private static final float y = 2.0F;
   private static final float z = 0.6F;
   private static final float A = 1.0F;
   private static final float B = 1.0F;
   private static final float C = 0.18F;
   private static final float D = 0.48F;
   private static final float E = 1.7F;
   private static final String F = "hide_offhand_if_empty";
   private static final String G = "show_offhand_if_empty";
   private static final String H = "start_here_if_off_hand_item";
   private static final String I = "start_if_offhand_item";
   private static final String J = "stop_if_offhand_item";
   private fQ K;
   private final int L;
   private float M;
   private float N;
   private long O;
   private float P;
   private float Q;
   private float R;
   private boolean S;
   private boolean T;
   private fQ U;
   private boolean V;
   private boolean W;
   private long X;
   private float Y;
   private float Z;
   private float aa;
   private float ab;
   private final Map<String, fO.h> ac;
   private fO ad;
   private fO.e ae;
   private HumanoidArm af;
   private fO ag;
   private fO.e ah;
   private HumanoidArm ai;
   private long aj;
   private long ak;
   private long al;
   private long am;
   private final Map<String, fO.h> an;
   private final Map<String, fO.h> ao;
   private final Map<String, fO.h> ap;
   private final Map<String, fO.h> aq;
   private boolean ar;
   private boolean as;
   private float at;
   private float au;
   private Float av;
   private HumanoidArm aw;
   private boolean ax;
   private boolean ay;
   private boolean az;
   private fQ aA;
   private float aB;
   private float aC;
   private float aD;
   private fP<fO.h> aE;
   private HumanoidArm aF;
   private HumanoidArm aG;
   private boolean aH;
   private HumanoidArm aI;
   private boolean aJ;
   private float aK;
   private float aL;
   private boolean aM;
   private boolean aN;
   private float aO;
   private boolean aP;
   private HumanoidArm aQ;
   private float aR;
   private static final float aS = 48.0F;
   private Float aT;
   private fO.c aU;
   private Float aV;
   private Float aW;
   private Float aX;
   private fO.c aY;
   private boolean aZ;
   private boolean ba;
   private float bb;
   private float bc;
   private boolean bd;
   private boolean be;
   private fQ bf;
   private HumanoidArm bg;
   private boolean bh;
   private boolean bi;
   private boolean bj;
   private boolean bk;
   private boolean bl;
   private HumanoidArm bm;
   private int bn;
   private HumanoidArm bo;
   private int bp;
   private HumanoidArm bq;
   private HumanoidArm br;
   private boolean bs;
   private float bt;
   private float bu;
   private float bv;
   private float bw;
   private int bx;
   private boolean by;
   private boolean bz;
   private boolean bA;
   private boolean bB;
   private float bC;
   private float bD;
   private float bE;
   private boolean bF;
   private boolean bG;
   private boolean bH;
   private HumanoidArm bI;
   private fQ bJ;
   private float bK;
   private float bL;
   private float bM;
   private float bN;
   private float bO;
   private HumanoidArm bP;
   private boolean bQ;
   private boolean bR;
   private boolean bS;
   private boolean bT;
   private final Map<String, fO.h> bU;
   private final Map<HumanoidArm, Float> bV;
   private final Map<HumanoidArm, Float> bW;
   private final Map<HumanoidArm, Float> bX;
   private final Map<HumanoidArm, Float> bY;
   private float bZ;
   private float ca;
   private float cb;
   private float cc;
   private float cd;
   private boolean ce;
   private gr.h cf;
   private HumanoidArm cg;
   private String ch;
   private gr.h ci;
   private long cj;

   public fO() {
      this(false);
   }

   public fO(boolean var1) {
      this.compiled$init$5e8b4edf$802(var1);
   }

   public native void a(gr.h var1);

   public native gr.h a();

   public native gr.h b();

   public native int c();

   public native void a(fQ var1, HumanoidArm var2, float var3, float var4, gr.h var5);

   public native void a(fQ var1, HumanoidArm var2, float var3, float var4, boolean var5, float var6, gr.h var7);

   public native void a(fQ var1);

   public native void a(fQ var1, float var2);

   public native void a(fQ var1, float var2, boolean var3);

   public native void a(fQ var1, float var2, boolean var3, boolean var4);

   public native void b(fQ var1, float var2, boolean var3, boolean var4);

   public native void a(fQ var1, float var2, boolean var3, boolean var4, float var5);

   public native boolean a(fQ var1, float var2, float var3, float var4);

   public native boolean a(fQ var1, float var2, float var3, float var4, float var5);

   public native void a(fQ var1, float var2, boolean var3, float var4);

   public native void a(fQ var1, float var2, boolean var3, float var4, float var5, boolean var6);

   public native void a(fQ var1, float var2, boolean var3, float var4, float var5, boolean var6, HumanoidArm var7);

   public native void b(fQ var1, float var2, boolean var3, float var4, float var5, boolean var6, HumanoidArm var7);

   private native void a(fQ var1, float var2, boolean var3, float var4, float var5, boolean var6, HumanoidArm var7, boolean var8);

   private native fP.e<fO.h> a(fQ var1, float var2, float var3, fO.j var4);

   public native void b(fQ var1, float var2, boolean var3, float var4);

   public native void c(fQ var1, float var2, boolean var3, float var4);

   public native void a(fO var1, fQ var2, float var3, boolean var4, float var5);

   private native void a(fQ var1, float var2, boolean var3, float var4, boolean var5);

   private native fO.h a(
      String var1,
      HumanoidArm var2,
      fQ var3,
      float var4,
      float var5,
      Map<String, fO.h> var6,
      Map<String, fO.h> var7,
      boolean var8,
      boolean var9,
      float var10,
      float var11
   );

   private native fO.h a(
      fS var1,
      String var2,
      float var3,
      float var4,
      fQ var5,
      Map<String, fO.h> var6,
      Map<String, fO.h> var7,
      boolean var8,
      boolean var9,
      float var10,
      float var11
   );

   private native float b(fQ var1, float var2, float var3, float var4);

   public native void b(fQ var1, float var2, boolean var3);

   public native void c(fQ var1, float var2, boolean var3);

   private native void a(fQ var1, float var2, boolean var3, boolean var4, boolean var5);

   public native void a(HumanoidArm var1);

   public native void b(fQ var1);

   public native void a(HumanoidArm var1, fQ var2);

   public native void b(HumanoidArm var1);

   public native void c(HumanoidArm var1);

   public native void d();

   public native void d(HumanoidArm var1);

   public native void e(HumanoidArm var1);

   public native void a(boolean var1);

   public native void a(fQ var1, HumanoidArm var2, float var3);

   public native void a(fQ var1, HumanoidArm var2, float var3, float var4);

   public native void b(boolean var1);

   public native void b(fQ var1, HumanoidArm var2, float var3, float var4);

   public native void a(fQ var1, HumanoidArm var2, float var3, float var4, boolean var5);

   public native void a(fQ var1, HumanoidArm var2, float var3, float var4, boolean var5, float var6);

   public native void e();

   public native void c(boolean var1);

   public native void d(boolean var1);

   public native boolean f();

   public native float a(float var1);

   public native void g();

   private native void K();

   public native void e(boolean var1);

   public native void f(boolean var1);

   public native boolean h();

   public native float b(float var1);

   public native float c(float var1);

   private native boolean L();

   private native float o(float var1);

   private native boolean M();

   public native void f(HumanoidArm var1);

   public native void g(boolean var1);

   public native boolean i();

   public native float d(float var1);

   public native void j();

   public native void h(boolean var1);

   public native void i(boolean var1);

   public native void j(boolean var1);

   public native void k(boolean var1);

   public native void e(float var1);

   public native void f(float var1);

   public native void l(boolean var1);

   public native void a(boolean var1, boolean var2, boolean var3, boolean var4, float var5, fO var6);

   public native boolean k();

   public native float a(HumanoidArm var1, float var2);

   public native void l();

   private native boolean d(HumanoidArm var1, float var2);

   private native void N();

   public native boolean m();

   public native boolean g(float var1);

   public native boolean b(HumanoidArm var1, float var2);

   public native fO.b c(HumanoidArm var1, float var2);

   private native boolean b(fQ var1, HumanoidArm var2);

   public native void a(Float var1, Float var2);

   public native void h(float var1);

   public native void n();

   public native void a(fO.c var1);

   public native void i(float var1);

   public native void j(float var1);

   public native void k(float var1);

   public native void l(float var1);

   public native void o();

   public native void p();

   public native boolean c(fQ var1);

   public native boolean q();

   public native boolean r();

   public native boolean s();

   public native boolean t();

   public native fQ u();

   public native boolean a(fQ var1, HumanoidArm var2);

   public native float v();

   public native float w();

   public native long x();

   public native float y();

   public native fQ z();

   public native float A();

   public native HumanoidArm B();

   public native float a(float var1, HumanoidArm var2);

   public native float b(float var1, HumanoidArm var2);

   public native float c(float var1, HumanoidArm var2);

   public native void C();

   private native boolean O();

   private native void P();

   private native boolean g(HumanoidArm var1);

   private native float a(float var1, HumanoidArm var2, float var3, boolean var4);

   private native float a(HumanoidArm var1, boolean var2);

   private native void Q();

   private native float a(fO.h var1);

   private native boolean g(float var1, HumanoidArm var2);

   private native float p(float var1);

   private native boolean a(fQ var1, HumanoidArm var2, float var3, HumanoidArm var4);

   private native boolean b(HumanoidArm var1, boolean var2);

   public native boolean d(float var1, HumanoidArm var2);

   public native float e(float var1, HumanoidArm var2);

   public native void D();

   public native void E();

   public native void m(float var1);

   public native void f(float var1, HumanoidArm var2);

   private native void h(HumanoidArm var1);

   public native void F();

   public native void G();

   public native void a(float var1, float var2);

   public native boolean H();

   public native boolean n(float var1);

   private native boolean q(float var1);

   private native HumanoidArm h(float var1, HumanoidArm var2);

   private native boolean R();

   private native HumanoidArm S();

   private native boolean i(HumanoidArm var1);

   private native float b(fQ var1, float var2, float var3, float var4, float var5);

   private native float b(float var1, float var2);

   private native float a(fQ var1, float var2, float var3);

   private native boolean d(fQ var1);

   private native boolean e(fQ var1);

   private native boolean f(fQ var1);

   private native boolean g(fQ var1);

   private native boolean h(fQ var1);

   private native float b(fQ var1, float var2);

   public native void I();

   public native void a(Map<String, ModelPart> var1, float var2);

   public native fO.d a(fQ var1, String var2, float var3);

   public native fO.d b(fQ var1, String var2, float var3);

   public native void a(Map<String, ModelPart> var1, float var2, boolean var3);

   private native void T();

   private native HumanoidArm U();

   private native void j(HumanoidArm var1);

   private native void c(HumanoidArm var1, boolean var2);

   private native void a(Map<String, fO.h> var1, HumanoidArm var2);

   private native void b(HumanoidArm var1, fQ var2);

   private native void b(Map<String, fO.h> var1, HumanoidArm var2);

   private native void a(Map<String, fO.h> var1, HumanoidArm var2, boolean var3);

   private native void a(Map<String, fO.h> var1, fQ var2);

   private native void a(Map<String, fO.h> var1, HumanoidArm var2, fQ var3);

   private native void a(Map<String, fO.h> var1, HumanoidArm var2, fQ var3, boolean var4);

   private native boolean a(String var1);

   private native boolean V();

   private native void a(String var1, String var2);

   private native boolean W();

   private native String i(fQ var1);

   private native HumanoidArm X();

   private native Matrix4f a(fS var1, float var2);

   private native Matrix4f a(fT var1);

   private native fO.h a(fS var1, float var2, fQ var3);

   private native fO.h a(fS var1, float var2, float var3, fQ var4);

   private static native String a(Vector3f var0);

   private static native String a(Quaternionf var0);

   private static native String r(float var0);

   private native fT a(TreeMap<Float, fT> var1, float var2);

   private native fT b(TreeMap<Float, fT> var1, float var2);

   private native fT c(TreeMap<Float, fT> var1, float var2);

   private native fT d(TreeMap<Float, fT> var1, float var2);

   private native fT e(TreeMap<Float, fT> var1, float var2);

   private native fT f(TreeMap<Float, fT> var1, float var2);

   private native Vector3f a(fT var1, fT var2, fT var3, fT var4, float var5, float var6, Vector3f var7, BiFunction<fT, Float, Vector3f> var8);

   private native Quaternionf a(TreeMap<Float, fT> var1, fT var2, fT var3, float var4, float var5, fQ var6);

   private native Quaternionf a(TreeMap<Float, fT> var1, fT var2, fT var3, float var4, float var5);

   private native Vector3f b(TreeMap<Float, fT> var1, fT var2, fT var3, float var4, float var5);

   private native Quaternionf c(TreeMap<Float, fT> var1, fT var2, fT var3, float var4, float var5);

   private native Vector3f d(TreeMap<Float, fT> var1, fT var2, fT var3, float var4, float var5);

   private native Quaternionf e(TreeMap<Float, fT> var1, fT var2, fT var3, float var4, float var5);

   private native Vector3f a(fT var1, boolean var2, float var3);

   private static native String b(String var0);

   private static native boolean a(fT var0, fT var1);

   private static native boolean a(Vector3f var0, Vector3f var1);

   private static native Vector3f a(fT var0, float var1);

   private static native float a(float var0, float var1, float var2, float var3, float var4);

   private static native float a(float var0, float var1, float var2);

   private native boolean Y();

   private native boolean j(fQ var1);

   private native void c(fQ var1, float var2);

   private native fO.h a(fO.h var1, fO.h var2, fO.h var3);

   private native fO.h a(fO.h var1, fO.h var2, fO.h var3, float var4);

   private native Matrix4f a(fO.g var1, fO.h var2, fO.h var3, fO.h var4, float var5);

   private native Matrix4f a(fO.g var1, fO.h var2, fO.h var3, float var4, boolean var5);

   private native Matrix4f a(fO.g var1, fO.h var2);

   private static native Matrix4f a(Matrix4f var0, Matrix4f var1, float var2);

   private native Matrix4f b(fO.h var1);

   private native fO.h a(fO.h var1, fO.h var2, float var3);

   private static native float c(float var0, float var1);

   private native fO.h a(String var1, float var2);

   private native fO.h b(String var1, float var2);

   private native fO.h a(fO.d var1);

   private native fO.h a(String var1, fO.h var2, float var3);

   private native fO.h a(fO.h var1, float var2);

   private native fO.h b(fO.h var1, float var2);

   private native Quaternionf a(Vector3f var1, fQ var2, float var3);

   private static native Quaternionf b(Vector3f var0);

   private static native Quaternionf a(Quaternionf var0, Quaternionf var1, Quaternionf var2, Quaternionf var3, float var4);

   private static native Quaternionf a(Quaternionf var0, Quaternionf var1, Quaternionf var2);

   private static native Quaternionf b(Quaternionf var0);

   private static native Quaternionf c(Quaternionf var0);

   private native fO.h c(fO.h var1, float var2);

   private native fO.h b(fO.h var1, fO.h var2, float var3);

   private static native float b(float var0, float var1, float var2);

   private native fO.h b(fO.h var1, fO.h var2, fO.h var3);

   private native fO.h a(String var1, fO.h var2, fO.h var3, fO.h var4, float var5);

   private native boolean c(String var1);

   private native float d(fQ var1, float var2);

   private native float s(float var1);

   private native Matrix4f a(fO.h var1, boolean var2);

   private native void a(Map<String, ModelPart> var1);

   private native void b(Map<String, ModelPart> var1);

   private native void c(Map<String, ModelPart> var1, HumanoidArm var2);

   private native Map<String, fO.g> c(Map<String, ModelPart> var1);

   private native void a(ModelPart var1, fO.g var2, fO.h var3, String var4);

   private native Matrix4f b(fO.g var1, fO.h var2);

   private native Matrix4f c(fO.g var1, fO.h var2);

   private static native Matrix4f a(fO.g var0);

   private native void a(ModelPart var1, fO.g var2, fO.h var3);

   private native void b(ModelPart var1, fO.g var2, fO.h var3);

   private static native boolean d(String var0);

   public native HumanoidArm J();

   private native void a(ModelPart var1);

   private native void Z();

   private native void t(float var1);

   private native float e(HumanoidArm var1, float var2);

   private native float u(float var1);

   private native void v(float var1);

   private native void aa();

   private native boolean w(float var1);

   private native boolean x(float var1);

   private native boolean a(LocalPlayer var1, HumanoidArm var2);

   private native boolean i(float var1, HumanoidArm var2);

   private native void ab();

   private native ht.f b(LocalPlayer var1, HumanoidArm var2);

   private native float k(HumanoidArm var1);

   private native float l(HumanoidArm var1);

   private native void f(HumanoidArm var1, float var2);

   private native void g(HumanoidArm var1, float var2);

   private native boolean a(String var1, HumanoidArm var2);

   private native boolean e(String var1);

   private native HumanoidArm f(String var1);

   private native boolean g(String var1);

   private native boolean h(String var1);

   private native String i(String var1);

   private native boolean y(float var1);

   private native boolean z(float var1);

   private native boolean e(fQ var1, float var2);

   private native boolean f(fQ var1, float var2);

   private native float g(fQ var1, float var2);

   private native float k(fQ var1);

   private native float l(fQ var1);

   static {
      NativeMethodLookup.lookup(fO.class, 749);
      compiled$clinit$5e8b4edf();
   }

   public static enum a {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(fO.a.class, 740);
         compiled$clinit$68f317dc();
      }
   }

   public record b() {
      private final fO.a a;
      private final boolean b;
      private final boolean c;
      private static final fO.b d;

      public b(fO.a var1, boolean var2, boolean var3) {
         this.compiled$init$68f317dd$790(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native fO.a a();

      public native boolean b();

      public native boolean c();

      static {
         NativeMethodLookup.lookup(fO.b.class, 741);
         compiled$clinit$68f317dd();
      }
   }

   public static enum c {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(fO.c.class, 742);
         compiled$clinit$68f317de();
      }
   }

   public record d() {
      private final Vector3f a;
      private final Vector3f b;
      private final Vector3f c;
      private final Matrix4f d;

      public d(Vector3f var1, Vector3f var2, Vector3f var3, Matrix4f var4) {
         this.compiled$init$68f317df$792(var1, var2, var3, var4);
      }

      public d(Vector3f var1, Vector3f var2, Vector3f var3) {
         this(var1, var2, var3, null);
      }

      public native boolean a();

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Vector3f b();

      public native Vector3f c();

      public native Vector3f d();

      public native Matrix4f e();

      static {
         NativeMethodLookup.lookup(fO.d.class, 743);
      }
   }

   public interface e {
      boolean a();

      fO.d a(String var1, float var2);

      default boolean b() {
         return false;
      }
   }

   private static final class f {
      float a;
      float b;
      float c;
      float d;
      float e;
      float f;

      private f() {
         this.compiled$init$68f317e1$794();
      }

      native void a(float var1);

      native void a(float var1, float var2);

      native void b(float var1);

      native float c(float var1);

      static {
         NativeMethodLookup.lookup(fO.f.class, 744);
      }
   }

   private static class g {
      final float a;
      final float b;
      final float c;
      final float d;
      final float e;
      final float f;
      final float g;
      final float h;
      final float i;

      private g(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
         this.compiled$init$68f317e2$795(var1, var2, var3, var4, var5, var6, var7, var8, var9);
      }

      private static native fO.g a(ModelPart var0);

      private static native fO.g a();

      static {
         NativeMethodLookup.lookup(fO.g.class, 745);
      }
   }

   private static class h {
      final Vector3f a;
      final Quaternionf b;
      final Vector3f c;
      final Vector3f d;
      final fO.i e;
      final float f;

      private h(Vector3f var1, Quaternionf var2, Vector3f var3, Vector3f var4) {
         this(var1, var2, var3, var4, null);
      }

      private h(Vector3f var1, Quaternionf var2, Vector3f var3, Vector3f var4, fO.i var5) {
         this(var1, var2, var3, var4, var5, 0.0F);
      }

      private h(Vector3f var1, Quaternionf var2, Vector3f var3, Vector3f var4, fO.i var5, float var6) {
         this.compiled$init$68f317e3$798(var1, var2, var3, var4, var5, var6);
      }

      private static native fO.h a();

      static {
         NativeMethodLookup.lookup(fO.h.class, 746);
      }
   }

   private record i() {
      private final fO.h a;
      private final fO.h b;
      private final float c;

      private i(fO.h var1, fO.h var2, float var3) {
         this.compiled$init$68f317e4$799(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native fO.h a();

      public native fO.h b();

      public native float c();

      static {
         NativeMethodLookup.lookup(fO.i.class, 747);
      }
   }

   private static final class j {
      boolean a;

      j(boolean var1) {
         this.compiled$init$68f317e5$800(var1);
      }

      static {
         NativeMethodLookup.lookup(fO.j.class, 748);
      }
   }
}
