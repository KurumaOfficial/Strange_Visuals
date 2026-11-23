package pulse.utils.render;

import java.awt.Color;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class ColorUtils {
   public static Color a(Color var0, Color var1, float var2) {
      int var3 = (int)(var0.getRed() + (var1.getRed() - var0.getRed()) * var2);
      int var4 = (int)(var0.getGreen() + (var1.getGreen() - var0.getGreen()) * var2);
      int var5 = (int)(var0.getBlue() + (var1.getBlue() - var0.getBlue()) * var2);
      int var6 = (int)(var0.getAlpha() + (var1.getAlpha() - var0.getAlpha()) * var2);
      return new Color(Math.max(0, Math.min(255, var3)), Math.max(0, Math.min(255, var4)), Math.max(0, Math.min(255, var5)), Math.max(0, Math.min(255, var6)));
   }

   public static int a(int var0) {
      return (var0 >> 24 & 0xFF) == 0 ? var0 | 0xFF000000 : var0;
   }

   public static int a(int var0, int var1) {
      return var0 & 16777215 | Math.max(0, Math.min(255, var1)) << 24;
   }

   public static Color a(Color var0, int var1) {
      return new Color(var0.getRed(), var0.getGreen(), var0.getBlue(), Math.max(0, Math.min(255, var1)));
   }

   public static int a(int var0, int var1, int var2, int var3) {
      return (var3 & 0xFF) << 24 | (var0 & 0xFF) << 16 | (var1 & 0xFF) << 8 | var2 & 0xFF;
   }

   public static int a(int var0, int var1, int var2) {
      return 0xFF000000 | (var0 & 0xFF) << 16 | (var1 & 0xFF) << 8 | var2 & 0xFF;
   }

   @Generated
   private ColorUtils() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
