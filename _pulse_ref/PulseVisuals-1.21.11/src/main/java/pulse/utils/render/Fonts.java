package pulse.utils.render;

import java.awt.Font;
import java.awt.FontFormatException;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import pulse.utils.render.font.FontRenderer;

@Environment(EnvType.CLIENT)
public class Fonts {
   public static final FontRenderer[] a = new FontRenderer[65];
   public static final FontRenderer[] b;
   public static final FontRenderer[] c;
   public static final FontRenderer[] d;
   private static final Map<String, Font> f = new HashMap<>();

   private static FontRenderer a(float var0, String var1) {
      return new FontRenderer(a(var1), var0 / 2.0F);
   }

   private static Font a(String var0) {
      Font var1 = f.get(var0);
      if (var1 != null) {
         return var1;
      } else {
         try {
            Font var3;
            try (InputStream var2 = Fonts.class.getResourceAsStream("/assets/pulse/font/".concat(var0))) {
               assert var2 != null;

               var1 = Font.createFont(0, var2);
               f.put(var0, var1);
               var3 = var1;
            }

            return var3;
         } catch (FontFormatException | IOException var7) {
            throw new RuntimeException(var7);
         }
      }
   }

   static {
      for (int var0 = 6; var0 < 65; var0++) {
         a[var0] = a(var0, "SFPRODISPLAYREGULAR.ttf");
      }

      b = new FontRenderer[65];

      for (int var1 = 6; var1 < 65; var1++) {
         b[var1] = a(var1, "SFProDisplay-Medium-test.ttf");
      }

      c = new FontRenderer[65];

      for (int var2 = 6; var2 < 65; var2++) {
         c[var2] = a(var2, "icons.ttf");
      }

      d = new FontRenderer[65];

      for (int var3 = 6; var3 < 65; var3++) {
         d[var3] = a(var3, "pulse_icons.ttf");
      }
   }
}
