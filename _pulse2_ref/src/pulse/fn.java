package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public class fn extends dc {
   public static final Color[] a;
   private static final int x = 6;
   private final de y;
   private final eU z;
   private final fn.c A;
   private final fl B;
   private final da C;
   private final da D;
   private aR E;
   private int F;
   private boolean G;
   private boolean H;

   public fn() {
      super();
      this.compiled$init$5e8b4efe$730();
   }

   private native void a(List<aR> var1, boolean var2);

   private native fn.d c(aR var1);

   private native void h();

   private native void i();

   private native void d(aR var1);

   private native List<aR> j();

   static native String a(aR var0);

   private native void k();

   @Override
   public native void c();

   @Override
   public native boolean a(char var1, int var2);

   @Override
   public native boolean a_(int var1, int var2, int var3);

   public native boolean a(double var1);

   public native boolean a();

   public native df b();

   public native void a(Consumer<aR> var1);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static native String b(aR var0);

   static {
      NativeMethodLookup.lookup(fn.class, 681);
      compiled$clinit$5e8b4efe();
   }

   private class a extends dc {
      private static final cP x;
      private final eH y;
      private final eJ z;

      a() {
         Objects.requireNonNull(fn.this);
         super();
         this.compiled$init$68f38c3b$725(fn.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fn.a.class, 676);
         compiled$clinit$68f38c3b();
      }
   }

   private abstract static class b extends dc {
      private final Z a;
      private boolean x;
      private float y;

      b(boolean var1) {
         super();
         this.compiled$init$68f38c3c$726(var1);
      }

      @Override
      native void a();

      native boolean b();

      native boolean d();

      protected native float e();

      protected native float g();

      @Override
      public native void c();

      @Override
      public native void c(float var1, float var2);

      static {
         NativeMethodLookup.lookup(fn.b.class, 677);
      }
   }

   private class c extends da {
      private final Z a;
      private float x;
      private float y;
      private static final float z = 3.0F;
      private boolean A;
      private boolean B;
      private float C;
      private float D;
      private float E;
      private int F;
      private boolean G;
      private final Z[] H;
      private final boolean[] I;
      private boolean J;
      private long K;

      c() {
         Objects.requireNonNull(fn.this);
         super();
         this.compiled$init$68f38c3d$727(fn.this);
      }

      native void a(int var1, boolean var2);

      private native float a();

      private native float b();

      @Override
      public native void c(float var1, float var2);

      @Override
      public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      private native void a(PoseStack var1, ob var2, float var3, float var4);

      @Override
      protected native void b(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, double var3);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      @Override
      public native boolean b_(float var1, float var2, int var3);

      native boolean a(double var1);

      static {
         NativeMethodLookup.lookup(fn.c.class, 678);
      }
   }

   private class d extends fn.b {
      private static final cP x;
      private static final cP y;
      private final aR z;
      private final eH A;
      private final eJ B;
      private eJ C;
      private final Z D;
      private Boolean E;

      d(aR var2, boolean var3) {
         Objects.requireNonNull(fn.this);
         super(var3);
         this.compiled$init$68f38c3e$728(fn.this, var2, var3);
      }

      native aR h();

      private native boolean i();

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      private native Color a(Color var1, float var2);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fn.d.class, 679);
         compiled$clinit$68f38c3e();
      }
   }

   private class e extends dc {
      private final Z x;
      private Boolean y;

      e() {
         Objects.requireNonNull(fn.this);
         super();
         this.compiled$init$68f38c3f$729(fn.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fn.e.class, 680);
      }
   }
}
