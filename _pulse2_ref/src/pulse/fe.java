package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class fe extends dc {
   private static final cP a;
   private static final int[] x;
   private static final int y = 5;
   private static final int z = 64;
   private static Supplier<nl> A;
   private static fd.b B;
   private static boolean C;
   private static boolean D;
   private static final qA E;
   private final da F;
   private final eO G;
   private final da H;
   private final da I;
   private final fd J;
   private final fe.e K;
   private final fe.n L;
   private final de M;
   private final eU N;
   private final fe.f O;
   private final eI P;
   private final Map<nk, fe.g> Q;
   private nk R;
   private List<nk> S;
   private boolean T;
   private boolean U;
   private Runnable V;
   private Consumer<nk> W;

   public fe() {
      super();
      this.compiled$init$5e8b4ef5$686();
   }

   public static native void a(Supplier<nl> var0);

   private static native nl g();

   @Override
   public native void a();

   private native nk j();

   private native void a(nk var1);

   private native void k();

   private native void l();

   private native void m();

   private native void a(nl var1, nk var2);

   private native boolean n();

   private native boolean F();

   private native void b(nk var1);

   private native void G();

   private native void H();

   private native void I();

   private native void a(int var1);

   private native fe.g c(nk var1);

   private native void a(nk var1, int[] var2);

   private native void J();

   private native void K();

   private native void a(boolean var1);

   @Override
   public native void c();

   private native void L();

   private native fe.j d(nk var1);

   public native qA b();

   public native df d();

   public native void a(Runnable var1);

   public native void a(Consumer<nk> var1);

   public native boolean a(double var1);

   public native boolean e();

   @Override
   public native boolean a(char var1, int var2);

   @Override
   public native boolean a_(int var1, int var2, int var3);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   private static native String e(nk var0);

   static {
      NativeMethodLookup.lookup(fe.class, 635);
      compiled$clinit$5e8b4ef5();
   }

   private static class a extends dc {
      private static final cP a;
      private static final cP x;
      private final eH y;
      private final eJ z;
      private final Runnable A;

      a(String var1, String var2, Runnable var3) {
         super();
         this.compiled$init$68f36a72$671(var1, var2, var3);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fe.a.class, 620);
         compiled$clinit$68f36a72();
      }
   }

   private class b implements fd.a {
      private b() {
         Objects.requireNonNull(fe.this);
         super();
      }

      @Override
      public native nk a();

      @Override
      public native fd.b b();

      @Override
      public native int c();

      @Override
      public native boolean d();

      @Override
      public native boolean e();

      @Override
      public native void a(int var1);

      @Override
      public native void a(int[] var1);

      static {
         NativeMethodLookup.lookup(fe.b.class, 621);
      }
   }

   private abstract static class c extends df {
      private final Z a;
      private Boolean b;

      c() {
         this.compiled$init$68f36a74$673();
      }

      abstract boolean a();

      native float b();

      native Color d();

      native void a(PoseStack var1, String var2, float var3, Color var4);

      static native Color a(Color var0);

      static {
         NativeMethodLookup.lookup(fe.c.class, 622);
      }
   }

   private static final class d extends df {
      d() {
         this.compiled$init$68f36a75$674();
      }

      @Override
      public native void c();

      @Override
      public native void c(float var1, float var2);

      static {
         NativeMethodLookup.lookup(fe.d.class, 623);
      }
   }

   private final class e extends fe.c {
      private e() {
         Objects.requireNonNull(fe.this);
         super();
      }

      @Override
      native boolean a();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fe.e.class, 624);
      }
   }

   private static class f extends df {
      private static final double a = 1.2;
      private final String b;
      private final Supplier<Boolean> c;
      private final Z d;
      private boolean e;
      private long f;

      f(String var1, Supplier<Boolean> var2) {
         super(cJ.F, cJ.F);
         this.compiled$init$68f36a77$676(var1, var2);
      }

      @Override
      native void a();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fe.f.class, 625);
      }
   }

   private static final class g {
      final Deque<int[]> a;
      final Deque<int[]> b;

      private g() {
         this.compiled$init$68f36a78$677();
      }

      static {
         NativeMethodLookup.lookup(fe.g.class, 626);
      }
   }

   private static final class h extends fe.c {
      private final String a;
      private final boolean b;

      h(String var1, boolean var2) {
         this.compiled$init$68f36a79$678(var1, var2);
      }

      @Override
      native boolean a();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fe.h.class, 627);
      }
   }

   private class i extends dc {
      private final Z x;
      private Boolean y;

      i() {
         Objects.requireNonNull(fe.this);
         super();
         this.compiled$init$68f36a7a$679(fe.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fe.i.class, 628);
      }
   }

   private class j extends dc {
      private static final cP x;
      private static final cP y;
      private final nk z;
      private final eJ A;
      private final eJ B;
      private final Z C;
      private final Z D;
      private Boolean E;

      j(nk var2, boolean var3) {
         Objects.requireNonNull(fe.this);
         super();
         this.compiled$init$68f36a7b$681(fe.this, var2, var3);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fe.j.class, 630);
         compiled$clinit$68f36a7b();
      }

      private class a extends df {
         private final Z b;
         private Boolean c;

         a() {
            Objects.requireNonNull(j.this);
            super(cJ.eg, cJ.eg);
            this.compiled$init$79c2bc78$680(j.this);
         }

         private native boolean a();

         @Override
         protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

         @Override
         public native boolean a_(float var1, float var2, int var3);

         static {
            NativeMethodLookup.lookup(fe.j.a.class, 629);
         }
      }
   }

   private final class k extends fe.c {
      private final int b;
      private final Color c;

      k(int var2) {
         Objects.requireNonNull(fe.this);
         super();
         this.compiled$init$68f36a7c$682(fe.this, var2);
      }

      @Override
      native boolean a();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fe.k.class, 631);
      }
   }

   private final class l extends df {
      private final nk b;

      l(nk var2) {
         Objects.requireNonNull(fe.this);
         super();
         this.compiled$init$68f36a7d$683(fe.this, var2);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fe.l.class, 632);
      }
   }

   private static final class m extends fe.c {
      private final fd.b a;
      private final String b;

      m(fd.b var1, String var2) {
         this.compiled$init$68f36a7e$684(var1, var2);
      }

      @Override
      native boolean a();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fe.m.class, 633);
      }
   }

   private class n extends da {
      n() {
         Objects.requireNonNull(fe.this);
         super();
         this.compiled$init$68f36a7f$685(fe.this);
      }

      private native eJ a(String var1);

      private native eI a(String var1, Runnable var2);

      @Override
      public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fe.n.class, 634);
      }
   }
}
