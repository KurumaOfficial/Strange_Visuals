package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.function.BiConsumer;

public class fb extends da implements jY {
   private static final String a = "https://127.0.0.1/workshop?type=configs";
   private static final DateTimeFormatter x;
   private static final long y = 500L;
   private final de z;
   private final eU A;
   private final dc B;
   private final eO C;
   private final da D;
   private final fb.c E;
   private final ex F;
   private final fb.c G;
   private final ex H;
   private final da I;
   private boolean J;
   private boolean K;
   private List<aI> L;
   private List<aI> M;
   private List<aI> N;
   private List<aI> O;
   private long P;
   private aI Q;
   private static String R;
   private static long S;
   private BiConsumer<aI, df> T;
   private Runnable U;
   private Runnable V;

   public fb() {
      super();
      this.compiled$init$5e8b4ef2$665();
   }

   private native eI a(String var1, Runnable var2);

   public native void a(BiConsumer<aI, df> var1);

   public native void a(Runnable var1);

   public native void b(Runnable var1);

   public native String[] a();

   public native int b();

   public native void a(int var1);

   public native boolean d();

   public native void a(aI var1);

   public static native String e();

   private native void j();

   private native void k();

   private native void a(List<aI> var1);

   private static native LocalDateTime a(long var0);

   private native void l();

   public native void b(aI var1);

   public native void c(aI var1);

   public native void a(aI var1, String var2);

   static native boolean d(aI var0);

   public static native void e(aI var0);

   @Override
   public native void c();

   private native void m();

   private static native boolean a(List<aI> var0, aI var1);

   private native void a(df var1, List<aI> var2, boolean var3);

   private static native fb.b a(df var0, aI var1);

   private static native int b(df var0, aI var1);

   @Override
   public native boolean a(char var1, int var2);

   @Override
   public native boolean a_(int var1, int var2, int var3);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   @Override
   public native boolean a_(float var1, float var2, double var3);

   public native boolean a(double var1);

   static native Color a(String var0);

   static {
      NativeMethodLookup.lookup(fb.class, 614);
      compiled$clinit$5e8b4ef2();
   }

   private class a extends dc {
      private static final cP a;
      private static final cP x;
      private final eH y;
      private final eJ z;
      private final Runnable A;
      private final boolean B;

      a(String var2, String var3, boolean var4, Runnable var5) {
         Objects.requireNonNull(fb.this);
         super();
         this.compiled$init$68f35f2f$659(fb.this, var2, var3, var4, var5);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fb.a.class, 608);
         compiled$clinit$68f35f2f();
      }
   }

   private class b extends dc implements ex.a, ex.b {
      private static final cP x;
      private static final cP y;
      private final eJ z;
      private final eJ A;
      private final fb.b.a B;
      private final fb.b.a C;
      private final fb.b.b D;
      private final Z E;
      private final Z F;
      private final Z G;
      private final Z H;
      private Boolean I;
      private boolean J;
      private boolean K;
      private aI L;

      b(aI var2, boolean var3) {
         Objects.requireNonNull(fb.this);
         super();
         this.compiled$init$68f35f30$662(fb.this, var2, var3);
      }

      native void a(aI var1);

      native void b();

      @Override
      public native boolean a();

      native boolean d();

      native float e();

      private native boolean g();

      private native boolean h();

      @Override
      public native void a(float var1, float var2, float var3, float var4);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fb.b.class, 611);
         compiled$clinit$68f35f30();
      }

      private class a extends dc {
         private final eJ x;
         private final Color y;
         private boolean z;

         a(Color var2) {
            Objects.requireNonNull(b.this);
            super();
            this.compiled$init$799857ed$660(b.this, var2);
         }

         native void a(String var1, boolean var2);

         @Override
         protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

         static {
            NativeMethodLookup.lookup(fb.b.a.class, 609);
         }
      }

      private class b extends df {
         private final Z b;
         private Boolean c;

         b() {
            Objects.requireNonNull(b.this);
            super(cJ.eg, cJ.eg);
            this.compiled$init$799857ee$661(b.this);
         }

         @Override
         protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

         @Override
         public native boolean a_(float var1, float var2, int var3);

         static {
            NativeMethodLookup.lookup(fb.b.b.class, 610);
         }
      }
   }

   private static class c extends dc {
      private final eJ a;

      c(String var1, String var2) {
         super();
         this.compiled$init$68f35f31$663(var1, var2);
      }

      native void a(int var1);

      static {
         NativeMethodLookup.lookup(fb.c.class, 612);
      }
   }

   private class d extends dc {
      private final Z x;
      private Boolean y;

      d(eU var2) {
         Objects.requireNonNull(fb.this);
         super();
         this.compiled$init$68f35f32$664(fb.this, var2);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fb.d.class, 613);
      }
   }
}
