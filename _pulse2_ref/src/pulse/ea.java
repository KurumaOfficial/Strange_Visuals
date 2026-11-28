package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.wmedia.lyrics.Lyrics;
import java.awt.Color;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BooleanSupplier;

final class ea extends da {
   static final float a = 128.0F;
   static final float x = 300.0F;
   private static final float y = 40.0F;
   private static final float z = 8.0F;
   private static final float A = 7.0F;
   private static final float B = 16.0F;
   private static final float C = 8.0F;
   private static final int D = 16;
   private static final float E = 7.0F;
   private static final float F = 20.0F;
   private static final float G = 1.0F;
   private static final float H = 3.0F;
   private static final float I = 0.35F;
   private static final long J = 150L;
   private static final long K = 4000L;
   private static final float L = 3.0F;
   private static final float M = 0.05F;
   private static final cP N;
   private static final cP O;
   private static final cP P;
   private static final cP Q;
   private final iT R;
   private final eJ S;
   private final eJ T;
   private final dc U;
   private final eJ V;
   private final ea.h W;
   private final eJ X;
   private final eJ Y;
   private final eJ Z;
   private final ea.g aa;
   private final ea.e ab;
   private static final ea.d ac;
   private static final ea.d ad;
   private static final ea.d ae;
   private static final ea.d af;
   private static final ea.d ag;
   private static final long ah = 300L;
   private final Z ai;
   private String aj;
   private iX ak;
   private iU al;
   private Color am;

   ea() {
      super();
      this.compiled$init$5e8b4ed2$551();
   }

   private native dc e();

   private native da g();

   @Override
   public native void c();

   private native void h();

   private native ea.d a(boolean var1);

   private native boolean i();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(float var1, float var2, double var3);

   @Override
   native void a();

   private static native float j();

   private static native float k();

   private static native String e(float var0);

   private native void a(PoseStack var1, ob var2, float var3, float var4, float var5, float var6, float var7, boolean var8, float var9, float var10);

   private static native List<String> a(String var0, ou var1, float var2);

   static {
      NativeMethodLookup.lookup(ea.class, 506);
      compiled$clinit$5e8b4ed2();
   }

   private final class a extends df {
      a() {
         Objects.requireNonNull(ea.this);
         super(7.0F, 7.0F);
         this.compiled$init$68f2e70f$538(ea.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(ea.a.class, 493);
      }
   }

   private final class b extends df {
      private final Z b;
      private final Z c;
      private int d;
      private Boolean e;

      b() {
         Objects.requireNonNull(ea.this);
         super(40.0F, 40.0F);
         this.compiled$init$68f2e710$539(ea.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(ea.b.class, 494);
      }
   }

   private record c() {
      private final String a;
      private final int b;
      private final float c;
      private final float d;

      private c(String var1, int var2, float var3, float var4) {
         this.compiled$init$68f2e711$540(var1, var2, var3, var4);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String a();

      public native int b();

      public native float c();

      public native float d();

      static {
         NativeMethodLookup.lookup(ea.c.class, 495);
      }
   }

   private static final class d {
      final String a;
      final Lyrics b;
      final String c;
      final String d;
      final boolean e;
      List<ea.c> f;
      float g;
      float h;
      float i;
      int j;

      private d(String var1, Lyrics var2, String var3, String var4, boolean var5) {
         this.compiled$init$68f2e712$541(var1, var2, var3, var4, var5);
      }

      static native ea.d a(String var0, String var1, String var2, boolean var3);

      static native ea.d a(Lyrics var0);

      native boolean a();

      native boolean a(ea.d var1);

      static {
         NativeMethodLookup.lookup(ea.d.class, 496);
      }
   }

   private final class e extends df {
      private static final double b = 0.3;
      private static final float c = 6.0F;
      private static final float d = 8.0F;
      private final Z e;
      private ea.d f;
      private ea.d g;
      private final Z h;
      private float x;
      private long y;
      private boolean z;
      private boolean A;
      private float B;
      private float C;
      private int D;
      private int E;
      private final Z F;
      private final Map<Integer, Z> G;

      e() {
         Objects.requireNonNull(ea.this);
         super();
         this.compiled$init$68f2e713$542(ea.this);
      }

      native ea.d a(Lyrics var1);

      native void a(ea.d var1);

      private native ou a();

      private native float b();

      private native float d();

      private native boolean e();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      private native void a(PoseStack var1, ob var2, ea.d var3, boolean var4, float var5, float var6, float var7);

      private native void a(PoseStack var1, ea.d var2, boolean var3, float var4, float var5, float var6);

      private native void a(PoseStack var1, ea.d var2, float var3, float var4);

      private native void b(Lyrics var1);

      private native void b(ea.d var1);

      private native void f();

      @Override
      public native boolean a_(float var1, float var2, int var3);

      @Override
      public native boolean b_(float var1, float var2, int var3);

      @Override
      public native boolean a_(float var1, float var2, double var3);

      static {
         NativeMethodLookup.lookup(ea.e.class, 497);
      }
   }

   private abstract class f extends dc {
      private final boolean a;
      private final BooleanSupplier y;
      private final Runnable z;
      private final Z A;
      private String B;
      private float C;
      private int D;
      private String E;
      private float F;
      private int G;

      f(boolean var2, BooleanSupplier var3, Runnable var4) {
         Objects.requireNonNull(ea.this);
         super();
         this.compiled$init$68f2e714$543(ea.this, var2, var3, var4);
      }

      abstract String a();

      abstract float b();

      native int d();

      @Override
      public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(ea.f.class, 498);
      }
   }

   private final class g extends dc {
      private String x;

      g() {
         Objects.requireNonNull(ea.this);
         super();
         this.compiled$init$68f2e715$546(ea.this);
      }

      native void a(List<iW> var1);

      private native boolean a(String var1);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(ea.g.class, 501);
      }

      private final class a extends dc {
         private final String x;
         private final eJ y;
         private final Z z;
         private Boolean A;

         a(String var2, String var3) {
            Objects.requireNonNull(g.this);
            super();
            this.compiled$init$77d57a92$545(g.this, var2, var3);
         }

         @Override
         protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

         @Override
         public native boolean a_(float var1, float var2, int var3);

         static {
            NativeMethodLookup.lookup(ea.g.a.class, 500);
         }
      }
   }

   private final class h extends df {
      private final Z b;
      private float c;
      private boolean d;
      private float e;

      h() {
         Objects.requireNonNull(ea.this);
         super();
         this.compiled$init$68f2e716$547(ea.this);
      }

      native boolean a();

      native float b();

      @Override
      public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      native float a(float var1);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      @Override
      public native boolean b_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(ea.h.class, 502);
      }
   }

   private final class i extends df {
      i() {
         Objects.requireNonNull(ea.this);
         super();
         this.compiled$init$68f2e717$548(ea.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(ea.i.class, 503);
      }
   }

   private final class j extends df {
      j() {
         Objects.requireNonNull(ea.this);
         super(7.0F, 7.0F);
         this.compiled$init$68f2e718$549(ea.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(ea.j.class, 504);
      }
   }

   private final class k extends df {
      private final Z b;
      private float c;
      private boolean d;

      k() {
         Objects.requireNonNull(ea.this);
         super();
         this.compiled$init$68f2e719$550(ea.this);
      }

      private native float a();

      @Override
      public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      private native float a(float var1);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      @Override
      public native boolean b_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(ea.k.class, 505);
      }
   }
}
