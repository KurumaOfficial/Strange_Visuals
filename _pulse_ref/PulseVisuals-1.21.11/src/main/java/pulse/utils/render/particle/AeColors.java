package pulse.utils.render.particle;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
final class AeColors {
   private AeColors() {
   }

   static int a(int var0) {
      return var0 >>> 24 & 0xFF;
   }

   static int b(int var0) {
      return var0 >> 16 & 0xFF;
   }

   static int c(int var0) {
      return var0 >> 8 & 0xFF;
   }

   static int d(int var0) {
      return var0 & 0xFF;
   }

   static int a(int var0, int var1) {
      int var2 = Math.max(0, Math.min(255, var1));
      return var2 << 24 | var0 & 16777215;
   }

   static int a(int var0, float var1) {
      float var2 = b(var0) / 255.0F;
      float var3 = c(var0) / 255.0F;
      float var4 = d(var0) / 255.0F;
      float[] var5 = Color.RGBtoHSB((int)(var2 * 255.0F), (int)(var3 * 255.0F), (int)(var4 * 255.0F), null);
      var5[1] = Math.max(0.0F, Math.min(1.0F, var5[1] + var1));
      int var6 = Color.HSBtoRGB(var5[0], var5[1], var5[2]);
      return var0 & 0xFF000000 | var6 & 16777215;
   }
}
