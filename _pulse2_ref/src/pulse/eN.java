package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;

public class eN extends da implements jY {
   private static final String a = "https://127.0.0.1/shop";
   private final Z x;
   private boolean y;
   private Runnable z;
   private Runnable A;
   private final eJ B;
   private final eJ C;
   private final da D;
   private final eJ E;
   private final eJ F;
   private final eJ G;
   private float H;

   public eN() {
      super();
      this.compiled$init$5e8b4ebf$625();
   }

   public native eN a(Runnable var1);

   public native eN b(Runnable var1);

   @Override
   public native void c(float var1, float var2);

   public native boolean a();

   public native void b();

   public native void d();

   public native void e();

   public native float g();

   @Override
   public native void c();

   private native void a(so var1);

   private static native String a(long var0);

   private native String b(so var1);

   private native String c(so var1);

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(int var1, int var2, int var3);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(eN.class, 577);
   }

   private class a extends dc {
      private static final cP x;
      private static final cP y;
      private final eH z;
      private final eJ A;
      private final Runnable B;

      a(String var2, String var3, Runnable var4) {
         Objects.requireNonNull(eN.this);
         super();
         this.compiled$init$68f29fbc$621(eN.this, var2, var3, var4);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(eN.a.class, 573);
         compiled$clinit$68f29fbc();
      }
   }

   private class b extends dc {
      b() {
         Objects.requireNonNull(eN.this);
         super();
         this.compiled$init$68f29fbd$622(eN.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(eN.b.class, 574);
      }
   }

   private class c extends df {
      c() {
         Objects.requireNonNull(eN.this);
         super(0.0F, cJ.aE);
         this.compiled$init$68f29fbe$623(eN.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(eN.c.class, 575);
      }
   }

   private class d extends da {
      private final eN.c x;

      d() {
         Objects.requireNonNull(eN.this);
         super();
         this.compiled$init$68f29fbf$624(eN.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      static {
         NativeMethodLookup.lookup(eN.d.class, 576);
      }
   }
}
