package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.util.Objects;

public class eL extends dc {
   private static final cP a;
   private static final cP x;
   private static final cP y;
   private static final long z = 2500L;
   private static final float A = 0.08627451F;
   private static final float B = 0.3529412F;
   private final kA C;
   private final eJ D;
   private final eW E;
   private final eL.a F;
   private final Z G;
   private Boolean H;
   private long I;
   private Runnable J;
   private Runnable K;
   private static float L;
   private static float M;
   private boolean N;

   public eL(kA var1) {
      super();
      this.compiled$init$5e8b4ebd$619(var1);
   }

   public native kA a();

   public native boolean b();

   public native void d();

   public native df e();

   public native void a(boolean var1);

   public native eL a(Runnable var1);

   public native eL b(Runnable var1);

   private native void h();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   static native void b(float var0, float var1);

   static native void g();

   private native boolean i();

   @Override
   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   private native void a(PoseStack var1, ob var2);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(eL.class, 571);
      compiled$clinit$5e8b4ebd();
   }

   private class a extends df {
      private static final cP b;

      a() {
         Objects.requireNonNull(eL.this);
         super(cJ.F, cJ.F);
         this.compiled$init$68f2983a$618(eL.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      private native Color a(Color var1, Color var2, float var3);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(eL.a.class, 570);
         compiled$clinit$68f2983a();
      }
   }
}
