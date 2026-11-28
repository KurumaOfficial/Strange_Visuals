package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.List;
import java.util.Objects;

final class ai extends da {
   private static final float a = 8.0F;
   private static final float x = 6.0F;
   private static final float y = 20.0F;
   private static final float z = 6.0F;
   private static final int A = 16;
   private static final float B = 2.0F;
   private static final cP C;
   private static final cP D;
   private static final cP E;
   private static final cP F;
   private static final cP G;
   private static final cP H;
   private static final cP I;
   private final aj J;
   private final ai.h K;
   private final dc L;
   private final eI M;
   private final eI N;
   private final eI O;
   private final eI P;
   private final en Q;
   private final ai.d R;
   private final ai.f S;
   private final ai.b T;
   private final ai.c U;
   private final eI V;
   private boolean W;
   private boolean X;

   ai(ak var1) {
      super();
      this.compiled$init$5e8b4e5e$123(var1);
   }

   private native eI b(String var1);

   private static native eI c(String var0);

   private static native int g();

   private native boolean h();

   native boolean a();

   private native boolean i();

   native void a(ak var1);

   native void a(String var1);

   native void a(float var1, float var2);

   native void a(boolean var1);

   native void b();

   @Override
   native boolean b(float var1, float var2);

   @Override
   public native void c();

   private native void j();

   private static native String d(String var0);

   private static native void e(String var0);

   private native void k();

   native boolean d();

   native boolean e();

   @Override
   public native void c(float var1, float var2);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   native void a(PoseStack var1, ob var2, float var3, float var4);

   native boolean a(float var1, float var2, int var3);

   native void b(float var1, float var2, int var3);

   native boolean a(float var1, float var2, double var3);

   native boolean a(int var1);

   static {
      NativeMethodLookup.lookup(ai.class, 118);
      compiled$clinit$5e8b4e5e();
   }

   private final class a extends da {
      a() {
         Objects.requireNonNull(ai.this);
         super();
         this.compiled$init$68f1339b$114(ai.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(ai.a.class, 109);
      }
   }

   private final class b extends da {
      private final eJ x;
      private final eT y;
      private final en z;
      private final dc A;
      private final ek B;
      private final ek C;
      private aj.c D;

      b() {
         Objects.requireNonNull(ai.this);
         super();
         this.compiled$init$68f1339c$115(ai.this);
      }

      native void a(aj.c var1);

      native void a(boolean var1);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(ai.b.class, 110);
      }
   }

   private final class c extends df {
      private static final float b = 16.0F;
      private static final float c = 4.5F;
      private static final float d = 6.0F;
      private static final float e = 2.0F;
      private static final float f = 80.0F;
      private static final cP g;
      private final List<ai.c.a> h;
      private boolean x;
      private int y;

      private c() {
         Objects.requireNonNull(ai.this);
         super();
         this.compiled$init$68f1339d$117(ai.this);
      }

      native boolean a();

      native int b();

      native void d();

      native void a(aj.b var1);

      private native void e();

      private native ai.c.a a(String var1, boolean var2, String var3);

      private native void a(String var1);

      private native ai.c.a b(float var1, float var2);

      @Override
      public native boolean a_(float var1, float var2);

      @Override
      public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(ai.c.class, 112);
         compiled$clinit$68f1339d();
      }

      private record a() {
         private final String a;
         private final boolean b;
         private final Runnable c;

         private a(String var1, boolean var2, Runnable var3) {
            this.compiled$init$7172c51a$116(var1, var2, var3);
         }

         @Override
         public final native String toString();

         @Override
         public final native int hashCode();

         @Override
         public final native boolean equals(Object var1);

         public native String a();

         public native boolean b();

         public native Runnable c();

         static {
            NativeMethodLookup.lookup(ai.c.a.class, 111);
         }
      }
   }

   private final class d extends df implements ds.a {
      private static final long b = 500L;
      private static final int c = 8;
      private final ai.a d;
      private final List<Integer> e;
      private final List<Integer> f;
      private int g;
      private boolean h;
      private boolean x;
      private int y;
      private int z;
      private int A;
      private int B;
      private int C;
      private long D;
      private int E;
      private char F;
      private int G;

      d() {
         Objects.requireNonNull(ai.this);
         super();
         this.compiled$init$68f1339e$118(ai.this);
      }

      @Override
      public native void c(float var1, float var2);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      private native void e();

      private native int a(float var1);

      private native int b(float var1);

      private native int h();

      @Override
      public native boolean a_(float var1, float var2, int var3);

      native void a(int var1);

      native boolean a(float var1, float var2, double var3);

      @Override
      native void a();

      native void b();

      private native void i();

      @Override
      public native boolean a(int var1, int var2);

      @Override
      public native boolean a(int var1, int var2, int var3);

      @Override
      public native void b(int var1, int var2, int var3);

      @Override
      public native boolean a(char var1);

      @Override
      public native boolean d();

      static {
         NativeMethodLookup.lookup(ai.d.class, 113);
      }
   }

   private static final class e extends df {
      private float a;

      e() {
         this.compiled$init$68f1339f$119();
      }

      native void a(float var1);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(ai.e.class, 114);
      }
   }

   private final class f extends da {
      private final da x;
      private final eJ y;
      private final eT z;
      private final ai.e A;
      private final ek B;
      private final ek C;

      f() {
         Objects.requireNonNull(ai.this);
         super();
         this.compiled$init$68f133a0$120(ai.this);
      }

      private native void a();

      @Override
      public native void c();

      private static native String a(long var0);

      static {
         NativeMethodLookup.lookup(ai.f.class, 115);
      }
   }

   private final class g extends df {
      private static final float c = 14.0F;
      final aj.g a;
      private final eI d;

      g(aj.g var2) {
         Objects.requireNonNull(ai.this);
         super();
         this.compiled$init$68f133a1$121(ai.this, var2);
      }

      @Override
      public native void c(float var1, float var2);

      private native String a();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(ai.g.class, 116);
      }
   }

   private final class h extends df {
      private static final float b = 200.0F;
      private final eI c;
      private final List<ai.g> d;

      h() {
         Objects.requireNonNull(ai.this);
         super();
         this.compiled$init$68f133a2$122(ai.this);
      }

      private native void a();

      @Override
      public native void c();

      @Override
      public native void c(float var1, float var2);

      static {
         NativeMethodLookup.lookup(ai.h.class, 117);
      }
   }
}
