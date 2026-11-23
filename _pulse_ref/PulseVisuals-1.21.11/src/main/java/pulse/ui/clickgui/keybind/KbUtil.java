package pulse.ui.clickgui.keybind;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.joml.Quaternionf;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.utils.input.MouseUtil;
import pulse.utils.render.ScaleUtils;
import pulse.utils.render.TextureRegistry;

@Environment(EnvType.CLIENT)
public final class KbUtil {
   private static final float c = 5.0F;
   private static final float d = 9.0F;
   public static final float a = 12.0F;
   public static final float b = 6.0F;

   private KbUtil() {
   }

   public static float a(FontRenderer var0, String var1) {
      return var0.b(var1) / 2.0F;
   }

   public static float a(FontRenderer var0) {
      return var0.b("A") / 2.0F;
   }

   public static Color a(Color var0, float var1) {
      int var2 = Math.max(0, Math.min(255, Math.round(var1 * 255.0F)));
      return new Color(var0.getRed(), var0.getGreen(), var0.getBlue(), var2);
   }

   public static Color a(Color var0, int var1) {
      var1 = Math.max(0, Math.min(255, var1));
      return new Color(var0.getRed(), var0.getGreen(), var0.getBlue(), var1);
   }

   public static Color a(Color var0, Color var1, float var2) {
      var2 = Math.max(0.0F, Math.min(1.0F, var2));
      int var3 = Math.round(var0.getRed() + (var1.getRed() - var0.getRed()) * var2);
      int var4 = Math.round(var0.getGreen() + (var1.getGreen() - var0.getGreen()) * var2);
      int var5 = Math.round(var0.getBlue() + (var1.getBlue() - var0.getBlue()) * var2);
      int var6 = Math.round(var0.getAlpha() + (var1.getAlpha() - var0.getAlpha()) * var2);
      return new Color(var3, var4, var5, var6);
   }

   public static Color b(Color var0, float var1) {
      return a(var0, var0.getAlpha() / 255.0F * var1);
   }

   public static boolean a(double var0, double var2, float var4, float var5, float var6, float var7) {
      return var0 >= var4 && var2 >= var5 && var0 <= var4 + var6 && var2 <= var5 + var7;
   }

   public static void a() {
      MouseUtil.h();
   }

   public static void b() {
      MouseUtil.i();
   }

   public static void a(boolean var0) {
      if (var0) {
         MouseUtil.g();
      }
   }

   public static float a(float var0, float var1, float var2) {
      return var0 + (var1 - var0) * var2;
   }

   public static String a(FontRenderer var0, String var1, float var2) {
      if (var1 != null && !var1.isEmpty() && !(var2 <= 0.0F)) {
         if (var0.a(var1) <= var2) {
            return var1;
         } else {
            int var3 = 0;
            int var4 = var1.length();

            while (var3 < var4) {
               int var5 = var3 + var4 + 1 >>> 1;
               if (var0.a(var1.substring(0, var5)) <= var2) {
                  var3 = var5;
               } else {
                  var4 = var5 - 1;
               }
            }

            return var1.substring(0, var3);
         }
      } else {
         return "";
      }
   }

   public static String b(FontRenderer var0, String var1, float var2) {
      if (var1 != null && !var1.isEmpty()) {
         if (var0.a(var1) <= var2) {
            return var1;
         } else {
            String var3 = "...";
            float var4 = var0.a(var3);
            return var4 > var2 ? a(var0, var3, var2) : a(var0, var1, var2 - var4) + var3;
         }
      } else {
         return "";
      }
   }

   public static List<String> c(FontRenderer var0, String var1, float var2) {
      ArrayList<String> var3 = new ArrayList<>();
      if (var1 != null && !var1.isEmpty()) {
         String[] var4 = var1.split(" ");
         StringBuilder var5 = new StringBuilder();

         for (String var9 : var4) {
            String var10 = var5.length() == 0 ? var9 : var5 + " " + var9;
            if (!(var0.a(var10) <= var2) && var5.length() != 0) {
               var3.add(var5.toString());
               var5.setLength(0);
               var5.append(var9);
            } else {
               var5.setLength(0);
               var5.append(var10);
            }
         }

         if (var5.length() > 0) {
            var3.add(var5.toString());
         }

         return var3;
      } else {
         return var3;
      }
   }

   public static float a(MatrixStack var0, Render var1, FontRenderer var2, String var3, float var4, float var5, float var6, float var7, Color var8) {
      List<String> var9 = c(var2, var3, var6);
      float var10 = a(var2);
      float var11 = var5;

      for (String var13 : var9) {
         var2.a(var13, var4, var11, var8, var0);
         var11 += var10 + var7;
      }

      return var9.isEmpty() ? 0.0F : var9.size() * var10 + (var9.size() - 1) * var7;
   }

   public static float a(FontRenderer var0, String var1, float var2, float var3) {
      var var4 = c(var0, var1, var2);
      if (var4.isEmpty()) {
         return 0.0F;
      } else {
         float var5 = a(var0);
         return var4.size() * var5 + (var4.size() - 1) * var3;
      }
   }

   public static void a(
      MatrixStack var0,
      Render var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      Color var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11
   ) {
      var1.a(var2, var3, var4, var5, var6, var7, var0);
      if (var8) {
         var1.a(var2, var3, var6, var6, 0.0F, var7, var0);
      }

      if (var9) {
         var1.a(var2 + var4 - var6, var3, var6, var6, 0.0F, var7, var0);
      }

      if (var10) {
         var1.a(var2, var3 + var5 - var6, var6, var6, 0.0F, var7, var0);
      }

      if (var11) {
         var1.a(var2 + var4 - var6, var3 + var5 - var6, var6, var6, 0.0F, var7, var0);
      }
   }

   private static float[] a(float var0, float var1, float var2, float var3, float var4, float var5) {
      return a(var0, var1, var2, var3, var4, var5, new float[2]);
   }

   private static float[] a(float var0, float var1, float var2, float var3, float var4, float var5, float[] var6) {
      float var7 = Math.max(0.0F, var2 - 2.0F * var4);
      float var8 = Math.max(0.0F, var3 - 2.0F * var4);
      float var9 = (float)(1.570796328658103 * var4);
      float var10 = 2.0F * var7 + 2.0F * var8 + 4.0F * var9;
      var5 = (var5 % var10 + var10) % var10;
      if (var5 <= var7) {
         var6[0] = var0 + var4 + var5;
         var6[1] = var1;
         return var6;
      } else {
         var5 -= var7;
         if (var5 <= var9) {
            double var23 = Math.toRadians(-90.0F + var5 / var9 * 90.0F);
            var6[0] = var0 + var2 - var4 + var4 * (float)Math.cos(var23);
            var6[1] = var1 + var4 + var4 * (float)Math.sin(var23);
            return var6;
         } else {
            var5 -= var9;
            if (var5 <= var8) {
               var6[0] = var0 + var2;
               var6[1] = var1 + var4 + var5;
               return var6;
            } else {
               var5 -= var8;
               if (var5 <= var9) {
                  double var22 = Math.toRadians(var5 / var9 * 90.0F);
                  var6[0] = var0 + var2 - var4 + var4 * (float)Math.cos(var22);
                  var6[1] = var1 + var3 - var4 + var4 * (float)Math.sin(var22);
                  return var6;
               } else {
                  var5 -= var9;
                  if (var5 <= var7) {
                     var6[0] = var0 + var2 - var4 - var5;
                     var6[1] = var1 + var3;
                     return var6;
                  } else {
                     var5 -= var7;
                     if (var5 <= var9) {
                        double var21 = Math.toRadians(90.0F + var5 / var9 * 90.0F);
                        var6[0] = var0 + var4 + var4 * (float)Math.cos(var21);
                        var6[1] = var1 + var3 - var4 + var4 * (float)Math.sin(var21);
                        return var6;
                     } else {
                        var5 -= var9;
                        if (var5 <= var8) {
                           var6[0] = var0;
                           var6[1] = var1 + var3 - var4 - var5;
                           return var6;
                        } else {
                           var5 -= var8;
                           double var11 = Math.toRadians(180.0F + var5 / var9 * 90.0F);
                           var6[0] = var0 + var4 + var4 * (float)Math.cos(var11);
                           var6[1] = var1 + var4 + var4 * (float)Math.sin(var11);
                           return var6;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static float b(float var0, float var1, float var2) {
      float var3 = Math.max(0.0F, var0 - 2.0F * var2);
      float var4 = Math.max(0.0F, var1 - 2.0F * var2);
      float var5 = (float)(1.570796328658103 * var2);
      return 2.0F * var3 + 2.0F * var4 + 4.0F * var5;
   }

   public static void a(MatrixStack var0, Render var1, float var2, float var3, float var4, float var5, float var6, float var7, Color var8, float var9) {
      float var10 = var6 / Math.max(1.0F, ScaleUtils.d());
      float var11 = Math.min(var10, Math.min(var4, var5) / 2.0F);
      float var12 = b(var4, var5, var11);
      if (!(var12 <= 0.0F)) {
         float var13 = var7 * var12;
         float var14 = var12 * 0.85F;
         float var15 = 1.5F;
         float var16 = 2.0F;
         float[] var17 = new float[2];

         for (float var18 = 0.0F; var18 <= var14; var18 += var16) {
            float var19 = var18 / var14;
            float var20 = (1.0F - var19) * var9;
            a(var2, var3, var4, var5, var11, var13 - var18, var17);
            var1.a(var17[0] - var15 / 2.0F, var17[1] - var15 / 2.0F, var15, var15, 0.0F, a(var8, var20), var0);
         }
      }
   }

   public static void a(MatrixStack var0, Render var1, float var2, float var3, float var4, float var5, KbUtil.ArrowDir var6, Color var7) {
      Identifier var8 = TextureRegistry.a("kb_arrow");
      float var9;
      float var10;
      float var11;
      if (var6 == KbUtil.ArrowDir.a) {
         var9 = var2 + var4 / 2.0F;
         var10 = var3 - 2.5F + 0.5F;
         var11 = -90.0F;
      } else {
         var9 = var2 - 2.5F + 0.5F;
         var10 = var3 + var5 / 2.0F;
         var11 = 180.0F;
      }

      var0.push();
      var0.translate(var9, var10, 0.0F);
      var0.multiply(new Quaternionf().rotationZ((float)Math.toRadians(var11)));
      var0.translate(-var9, -var10, 0.0F);
      var1.a(var8, var9 - 2.5F, var10 - 4.5F, 5.0F, 9.0F, var7, var0);
      var0.pop();
   }

   public static float c() {
      return 4.0F;
   }

   public static void a(MatrixStack var0, float var1, float var2, float var3, Color var4) {
      FontRenderer var5 = Fonts.d[64];
      float var6 = var5.a("\ue92b");
      float var7 = a(var5, "\ue92b");
      float var8 = var3 / var7;
      var0.push();
      var0.translate(var1, var2, 0.0F);
      var0.multiply(new Quaternionf().rotationZ((float)Math.toRadians(45.0)));
      var0.scale(var8, var8, 1.0F);
      var0.translate(-var1, -var2, 0.0F);
      var5.a("\ue92b", var1 - var6 / 2.0F, var2 - var7 / 2.0F, var4, var0);
      var0.pop();
   }

   public static float b(FontRenderer var0, String var1) {
      return var0.a(var1) + 12.0F;
   }

   public static float a(MatrixStack var0, Render var1, float var2, float var3, FontRenderer var4, String var5, Color var6, Color var7, float var8) {
      float var9 = b(var4, var5);
      var1.a(var2, var3, var9, 12.0F, 8.0F, a(var6, var8), var0);
      float var10 = a(var4, var5);
      var4.b(var5, var2 + var9 / 2.0F, var3 + (12.0F - var10) / 2.0F, a(var7, var8), var0);
      return var9;
   }

   @Environment(EnvType.CLIENT)
   public static enum ArrowDir {
      a,
      b;

      private static KbUtil.ArrowDir[] a() {
         return new KbUtil.ArrowDir[]{a, b};
      }
   }
}
