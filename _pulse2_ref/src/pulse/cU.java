package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;

public final class cU extends df {
   private static final double a = 0.28;
   private static final double b = 0.5;
   private static final double c = 0.18;
   private static final ab d;
   private static final float e = 0.16F;
   private final l f;
   private final Z g;
   private final Z h;
   private final Z x;
   private final Z y;
   private final dc z;
   private final eJ A;
   private final cU.a B;
   private final cU.a C;
   private final cU.a D;
   private final cU.a E;
   private final cT F;
   private final cR G;
   private final cZ H;
   private Consumer<kA> I;
   private Consumer<List<kA>> J;
   private Supplier<g> K;
   private boolean L;
   private boolean M;
   private boolean N;
   private boolean O;
   private boolean P;
   private boolean Q;
   private boolean R;
   private float S;
   private float T;
   private float U;
   private float V;
   private float W;
   private float X;
   private float Y;

   public cU() {
      this.compiled$init$5e8b4e88$419();
   }

   public native void a(Consumer<kA> var1);

   public native void b(Consumer<List<kA>> var1);

   public native void a(Supplier<g> var1);

   public native void a(cU var1);

   @Override
   public native void a();

   public native void b();

   public native void d();

   public native boolean e();

   private native void e(boolean var1);

   public native void a(boolean var1);

   public native boolean f();

   private native boolean F();

   private native boolean G();

   public static native float g();

   public native float h();

   public native boolean i();

   public native boolean j();

   public native boolean k();

   public native float l();

   public native boolean m();

   public native boolean n();

   private static native double a(double var0);

   private static native float b(float var0, float var1, float var2);

   static native float a(float var0, float var1, float var2);

   private static native float b(double var0);

   public static native boolean a(float var0);

   public native void b(float var1, float var2);

   private static native float b(float var0);

   @Override
   public native void c();

   private native void H();

   private native void a(String var1);

   private native void I();

   private native void J();

   private native void K();

   private native void L();

   private native void a(ob var1, PoseStack var2, float var3, float var4, float var5, float var6, float var7, Runnable var8);

   @Override
   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   private native void d(PoseStack var1, ob var2, float var3, float var4, float var5);

   private native void a(PoseStack var1, ob var2, float var3, float var4, float var5, boolean var6);

   private native void a(PoseStack var1, ob var2, float var3, float var4, Color var5);

   private static native void a(PoseStack var0, ob var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, Color var10);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   private native boolean M();

   @Override
   public native boolean b_(float var1, float var2, int var3);

   @Override
   public native boolean a_(float var1, float var2, double var3);

   @Override
   public native boolean a_(int var1, int var2, int var3);

   @Override
   public native boolean a(char var1, int var2);

   static {
      NativeMethodLookup.lookup(cU.class, 371);
      compiled$clinit$5e8b4e88();
   }

   private static final class a extends df {
      private final String a;
      private final cU.c b;
      private Runnable c;
      private float d;
      private boolean e;

      a(String var1, cU.c var2) {
         super(cJ.eK, cJ.eK);
         this.compiled$init$68f1d145$417(var1, var2);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(cU.a.class, 369);
      }
   }

   private final class b implements cQ.a {
      private b() {
         Objects.requireNonNull(cU.this);
         super();
      }

      @Override
      public native void a(i var1);

      @Override
      public native void b(i var1);

      @Override
      public native void c(i var1);

      @Override
      public native void a(e var1);

      static {
         NativeMethodLookup.lookup(cU.b.class, 370);
      }
   }

   @FunctionalInterface
   private interface c {
      void draw(PoseStack var1, ob var2, float var3, float var4, Color var5);
   }
}
