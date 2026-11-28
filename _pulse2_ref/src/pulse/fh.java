package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiConsumer;

public class fh extends da implements jY {
   private static final long a = 250L;
   private static final long x = 2500L;
   private static final float y = 0.08627451F;
   private static final float z = 0.3529412F;
   private final eO A;
   private final ex B;
   private final da C;
   private final eJ D;
   private final eT E;
   private final fk F;
   private final List<fh.c> G;
   private fh.c H;
   private List<aK> I;
   private long J;
   private List<String> K;
   private List<aK> L;
   private aK M;
   private BiConsumer<aK, df> N;
   private Runnable O;
   private Runnable P;
   private Runnable Q;
   private final Set<String> R;
   private String S;
   private boolean T;

   public fh() {
      super();
      this.compiled$init$5e8b4ef8$698();
   }

   public native void a(BiConsumer<aK, df> var1);

   public native void a(Runnable var1);

   public native void b(Runnable var1);

   public native void c(Runnable var1);

   public native eP.d a();

   public native void b();

   private native List<aK> h();

   private static native boolean a(aK var0, List<fh.d> var1);

   private native List<aK> b(String var1);

   private native void i(aK var1);

   private native void a(fh.c var1);

   @Override
   public native void c(float var1, float var2);

   private native void i();

   public native String[] d();

   public native int e();

   public native void a(int var1);

   public native fh.c g();

   public native void a(aK var1);

   private native void j();

   private native List<aK> k();

   private static native List<aK> b(fh.c var0);

   static native String b(aK var0);

   public static native String c(aK var0);

   public static native boolean d(aK var0);

   public static native void e(aK var0);

   @Override
   public native void c();

   @Override
   public native boolean a_(float var1, float var2, double var3);

   public native boolean a(double var1);

   private native void l();

   private static native boolean b(List<aK> var0, aK var1);

   private static native String k(aK var0);

   private static native List<String> a(List<aK> var0);

   private native void b(List<aK> var1);

   private native fh.a c(String var1);

   private static native String l(aK var0);

   private static native Color m(aK var0);

   public static native Color f(aK var0);

   public static native String g(aK var0);

   static {
      NativeMethodLookup.lookup(fh.class, 648);
   }

   private class a extends dc implements ex.a, ex.b {
      private static final cP x;
      private static final cP y;
      private final eJ z;
      private final eJ A;
      private final fh.a.c B;
      private final fh.a.b C;
      private final fh.a.a D;
      private final fh.a.a E;
      private final Z F;
      private Boolean G;
      private boolean H;
      private long I;
      private aK J;
      private String K;

      a(aK var2) {
         Objects.requireNonNull(fh.this);
         super();
         this.compiled$init$68f375b5$694(fh.this, var2);
      }

      native void a(aK var1);

      native void b();

      @Override
      public native boolean a();

      native boolean d();

      native float e();

      private native boolean h();

      native void g();

      @Override
      public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native void a(float var1, float var2, float var3, float var4);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fh.a.class, 644);
         compiled$clinit$68f375b5();
      }

      private class a extends df {
         private boolean b;

         a() {
            Objects.requireNonNull(a.this);
            super(cJ.F, cJ.F);
            this.compiled$init$79ece132$691(a.this);
         }

         native void a(boolean var1);

         private native boolean a();

         @Override
         protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

         @Override
         public native boolean a_(float var1, float var2, int var3);

         static {
            NativeMethodLookup.lookup(fh.a.a.class, 641);
         }
      }

      private class b extends dc {
         private final eJ x;
         private Color y;

         b() {
            Objects.requireNonNull(a.this);
            super();
            this.compiled$init$79ece133$692(a.this);
         }

         native void a(aK var1);

         @Override
         protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

         static {
            NativeMethodLookup.lookup(fh.a.b.class, 642);
         }
      }

      private class c extends dc {
         private final eJ x;

         c() {
            Objects.requireNonNull(a.this);
            super();
            this.compiled$init$79ece134$693(a.this);
         }

         native void a(String var1);

         @Override
         protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

         static {
            NativeMethodLookup.lookup(fh.a.c.class, 643);
         }
      }
   }

   private class b implements eP.d {
      private b() {
         Objects.requireNonNull(fh.this);
         super();
      }

      @Override
      public native String a();

      @Override
      public native String b();

      @Override
      public native List<df> a(String var1, Runnable var2);

      @Override
      public native String a(String var1);

      @Override
      public native void b(String var1);

      static {
         NativeMethodLookup.lookup(fh.b.class, 645);
      }
   }

   public static enum c {
      a,
      b,
      c,
      d,
      e,
      f;

      private final String g;

      private c(String var3) {
         this.compiled$init$68f375b7$696(var1, var2, var3);
      }

      public native String a();

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(fh.c.class, 646);
         compiled$clinit$68f375b7();
      }
   }

   private record d() {
      private final String a;
      private final su.e b;

      private d(String var1, su.e var2) {
         this.compiled$init$68f375b8$697(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native su.e b();

      static {
         NativeMethodLookup.lookup(fh.d.class, 647);
      }
   }
}
