package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;

public class eg extends df {
   private static final cP a;
   private static final float b = 1.5F;
   private static final float c = 2.5F;
   private final Runnable d;

   public eg(Runnable var1) {
      super(16.0F, 16.0F);
      this.compiled$init$5e8b4ed8$557(var1);
   }

   @Override
   protected native void a(PoseStack var1, ob var2, float var3, float var4, float var5);

   @Override
   public native boolean a_(float var1, float var2, int var3);

   static {
      NativeMethodLookup.lookup(eg.class, 512);
      compiled$clinit$5e8b4ed8();
   }
}
