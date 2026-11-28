package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.Objects;

public class fp extends fz implements fv.a {
   private static final cP z;
   private static final cP A;
   private static final cP B;
   private static final long C = 150L;
   private final qF D;
   private final eJ E;
   private final Z F;
   private Boolean G;
   private boolean H;
   private long I;
   private final kc.a J;

   public fp(qF var1) {
      super(var1);
      this.compiled$init$5e8b4f00$736(var1);
   }

   private native String b();

   private native float d();

   @Override
   public native void c();

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a();

   @Override
   public native boolean a_(int var1, int var2, int var3);

   @Override
   public native boolean a(int var1);

   private native void b(int var1);

   static {
      NativeMethodLookup.lookup(fp.class, 687);
      compiled$clinit$5e8b4f00();
   }

   private class a extends dc {
      private final cP x;

      a() {
         Objects.requireNonNull(fp.this);
         super();
         this.compiled$init$68f393bd$735(fp.this);
      }

      @Override
      public native void c();

      @Override
      public native void c(float var1, float var2);

      @Override
      protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

      @Override
      public native boolean a_(float var1, float var2, int var3);

      static {
         NativeMethodLookup.lookup(fp.a.class, 686);
      }
   }
}
