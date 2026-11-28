package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;

public class ew extends da implements fv.a {
   private static final long a = 700L;
   private static final float x = 0.35F;
   private static final cP y;
   private static final cP z;
   private static final cP A;
   private final Z B;
   private final Z C;
   private Boolean D;
   private boolean E;
   private long F;
   private eL G;
   private kA H;
   private final eJ I;
   private final eT J;
   private final eJ K;
   private final ew.b L;
   private final kc.a M;

   public ew() {
      super();
      this.compiled$init$5e8b4ee8$587();
   }

   public native eL a();

   public native boolean b();

   public native boolean d();

   public native float e();

   public native void a(eL var1);

   public native void g();

   private native boolean h();

   private native float i();

   private native void b(int var1);

   private native void j();

   private native String k();

   @Override
   public native void c();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(int var1, int var2, int var3);

   @Override
   public native boolean a(char var1, int var2);

   @Override
   public native boolean a(int var1);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(ew.class, 540);
      compiled$clinit$5e8b4ee8();
   }

   private class a extends dc {
      a() {
         Objects.requireNonNull(ew.this);
         super();
         this.compiled$init$68f339a5$585(ew.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      private native void a(PoseStack var1, ob var2);

      static {
         NativeMethodLookup.lookup(ew.a.class, 538);
      }
   }

   private class b extends df {
      b() {
         Objects.requireNonNull(ew.this);
         super(cJ.dI / 2.0F, cJ.dI / 2.0F);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(ew.b.class, 539);
      }
   }
}
