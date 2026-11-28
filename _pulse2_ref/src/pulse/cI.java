package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;

public final class cI {
   private static final float a = 960.0F;
   private static final float b = 2800.0F;
   private static final float c = -634.5F;
   private static final float d = 397.5F;
   private static final float e = 2977.0F;
   private static final float f = 0.70710677F;
   private static final float g = 0.4395F;
   private static final float h = 0.5544F;
   private static final float i = 0.5605F;

   public static native float a(float var0);

   public static native void a(ob var0, PoseStack var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, Color var9);

   public static native void b(ob var0, PoseStack var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, Color var9);

   private static native float a(float var0, float var1, float var2, float var3, float var4);

   private cI() {
   }

   static {
      NativeMethodLookup.lookup(cI.class, 343);
   }
}
