package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;

public class eY extends da {
   private final Z a;
   private boolean x;
   private final de y;
   private final eU z;
   private boolean A;
   private Runnable B;

   public eY() {
      super();
      this.compiled$init$5e8b4eca$648();
   }

   public native boolean a();

   public native boolean b();

   public native void d();

   public native void e();

   public native void g();

   public native float h();

   private native void i();

   @Override
   public native void c();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native void c(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a(char var1, int var2);

   @Override
   public native boolean a_(int var1, int var2, int var3);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(eY.class, 597);
   }

   private class a extends dc {
      private static final cP a;
      private static final cP x;
      private final eH y;
      private final eJ z;
      private final Runnable A;
      private final boolean B;

      a(String var2, String var3, boolean var4, Runnable var5) {
         Objects.requireNonNull(eY.this);
         super();
         this.compiled$init$68f2c907$646(eY.this, var2, var3, var4, var5);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(eY.a.class, 595);
         compiled$clinit$68f2c907();
      }
   }

   private class b extends dc {
      b() {
         Objects.requireNonNull(eY.this);
         super();
         this.compiled$init$68f2c908$647(eY.this);
      }

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(eY.b.class, 596);
      }
   }
}
