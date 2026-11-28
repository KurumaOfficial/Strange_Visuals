package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;

public final class cC {
   private static final cC a;
   private static final double b = 0.2;
   private static final double c = 0.15;
   private final Z d;
   private boolean e;

   private cC() {
      this.compiled$init$5e8b4e76$384();
   }

   public static native cC a();

   public native void b();

   public native void c();

   public native boolean d();

   public native float e();

   public native void a(PoseStack var1);

   private static native float a(float var0);

   static {
      NativeMethodLookup.lookup(cC.class, 337);
      compiled$clinit$5e8b4e76();
   }
}
