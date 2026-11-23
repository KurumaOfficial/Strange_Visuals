package pulse.ui.clickgui.keybind;

import java.awt.Color;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import pulse.ui.clickgui.keybind.overlay.KeyOverlay;
import pulse.core.input.KeyNames;
import pulse.core.input.KeybindManager;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.utils.render.TextureRegistry;

@Environment(EnvType.CLIENT)
public class MouseElement {
   public static final float a = 128.0F;
   public static final float b = 152.0F;
   private static final float c = 16.0F;
   private final KeybindManagerScreen d;
   private final List<MouseElement.Zone> e = new ArrayList<>();
   private final Identifier f;

   public MouseElement(KeybindManagerScreen var1) {
      this.d = var1;
      this.f = TextureRegistry.a("kb_mouse_8");
      this.e.add(new MouseElement.Zone("kb_mouse_1", 1450, 114.08F, 48.03F, 73.0F, 117.0F, 145.0F, 106.0F));
      this.e.add(new MouseElement.Zone("kb_mouse_2", 1451, 198.04F, 48.03F, 73.0F, 117.0F, 239.0F, 106.0F));
      this.e.add(new MouseElement.Zone("kb_mouse_3", 1452, 181.04F, 84.14F, 22.0F, 48.0F, 192.0F, 107.0F));
      this.e.add(new MouseElement.Zone("kb_mouse_4", 1453, 92.96F, 210.0F, 39.0F, 88.0F, 111.0F, 255.0F));
      this.e.add(new MouseElement.Zone("kb_mouse_5", 1454, 110.34F, 153.5F, 31.0F, 82.0F, 124.0F, 193.0F));
      this.e.add(new MouseElement.Zone("kb_mouse_6", 1455, 252.5F, 210.0F, 39.0F, 88.0F, 271.0F, 255.0F));
      this.e.add(new MouseElement.Zone("kb_mouse_7", 1456, 242.79F, 153.5F, 31.0F, 82.0F, 259.0F, 193.0F));
   }

   private static float a(float var0, float var1) {
      return var0 + (var1 - 64.0F) / 2.0F;
   }

   private static float b(float var0, float var1) {
      return var0 + (var1 - 32.0F) / 2.0F;
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6, float var7, boolean var8) {
      var2.a(var3, var4, 128.0F, 152.0F, 16.0F, KbUtil.a(KbColors.a, var7), var1);
      var2.a(this.f, (int)a(var3, 134.83F), (int)b(var4, 141.55F), 57.5F, 89.5F, KbUtil.a(KbColors.b, var7), var1);
      MouseElement.Zone var9 = var8 ? this.a(var3, var4, (double)var5, (double)var6) : null;
      KbUtil.a(var9 != null);

      for (MouseElement.Zone var11 : this.e) {
         float var12 = a(var3, var11.c);
         float var13 = b(var4, var11.d);
         float var14 = var11.e / 2.0F;
         float var15 = var11.f / 2.0F;
         boolean var16 = KeybindManager.a().b(var11.b);
         float var17 = var11.i.a(var11 == var9);
         Color var18 = var16 ? KbColors.d : KbUtil.a(KbColors.b, KbColors.c, var17);
         Identifier var19 = TextureRegistry.a(var11.a);
         var2.a(var19, (int)var12, (int)var13, var14, var15, KbUtil.a(var18, var7), var1);
      }

      FontRenderer var20 = Fonts.b[12];

      for (MouseElement.Zone var22 : this.e) {
         boolean var23 = KeybindManager.a().b(var22.b);
         float var24 = Math.max(var23 ? 1.0F : 0.0F, var22.i.a());
         Color var25 = KbUtil.a(KbColors.e, KbColors.f, var24);
         float var26 = a(var3, var22.g);
         float var27 = b(var4, var22.h);
         float var28 = KbUtil.a(var20, var22.a());
         var20.b(var22.a(), var26, var27 - var28 / 2.0F, KbUtil.a(var25, var7), var1);
      }
   }

   public float[] a(float var1, float var2, int var3) {
      for (MouseElement.Zone var5 : this.e) {
         if (var5.b == var3) {
            float var6 = a(var1, var5.c);
            float var7 = b(var2, var5.d);
            return new float[]{var6 + var5.e / 2.0F / 2.0F, var7 + var5.f / 2.0F};
         }
      }

      return null;
   }

   public boolean a(float var1, float var2, int var3, int var4) {
      MouseElement.Zone var5 = this.a(var1, var2, (double)var3, (double)var4);
      if (var5 == null) {
         return false;
      } else {
         float var6 = a(var1, var5.c);
         float var7 = b(var2, var5.d);
         float var8 = var5.e / 2.0F;
         float var9 = var5.f / 2.0F;
         this.d.a(new KeyOverlay(this.d, var5.b, var6 + var8 / 2.0F, var7 + var9));
         return true;
      }
   }

   private MouseElement.Zone a(float var1, float var2, double var3, double var5) {
      for (int var7 = this.e.size() - 1; var7 >= 0; var7--) {
         MouseElement.Zone var8 = this.e.get(var7);
         if (this.a(var8, var1, var2, var3, var5)) {
            return var8;
         }
      }

      return null;
   }

   private boolean a(MouseElement.Zone var1, float var2, float var3, double var4, double var6) {
      float var8 = a(var2, var1.c);
      float var9 = b(var3, var1.d);
      float var10 = var1.e / 2.0F;
      float var11 = var1.f / 2.0F;
      if (!(var4 < var8) && !(var6 < var9) && !(var4 > var8 + var10) && !(var6 > var9 + var11)) {
         this.a(var1);
         if (var1.k == null) {
            return true;
         } else {
            int var12 = (int)((var4 - var8) / var10 * var1.l);
            int var13 = (int)((var6 - var9) / var11 * var1.m);
            return var12 >= 0 && var13 >= 0 && var12 < var1.l && var13 < var1.m ? var1.k[var13 * var1.l + var12] : false;
         }
      } else {
         return false;
      }
   }

   private void a(MouseElement.Zone var1) {
      if (!var1.j) {
         var1.j = true;
         String var2 = "/assets/pulse/textures/keybind/m" + (var1.b - 1450 + 1) + ".png";

         try {
            try (InputStream var3 = MouseElement.class.getResourceAsStream(var2)) {
               if (var3 != null) {
                  NativeImage var4 = NativeImage.read(var3);
                  int var5 = var4.getWidth();
                  int var6 = var4.getHeight();
                  boolean[] var7 = new boolean[var5 * var6];

                  for (int var8 = 0; var8 < var6; var8++) {
                     for (int var9 = 0; var9 < var5; var9++) {
                        int var10 = var4.getColorArgb(var9, var8) >>> 24 & 0xFF;
                        var7[var8 * var5 + var9] = var10 > 30;
                     }
                  }

                  var4.close();
                  var1.k = var7;
                  var1.l = var5;
                  var1.m = var6;
                  return;
               }
            }
         } catch (Exception var13) {
         }
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class Zone {
      final String a;
      final int b;
      final float c;
      final float d;
      final float e;
      final float f;
      final float g;
      final float h;
      final HoverAnim i = new HoverAnim();
      boolean j;
      boolean[] k;
      int l;
      int m;

      Zone(String var1, int var2, float var3, float var4, float var5, float var6, float var7, float var8) {
         this.a = var1;
         this.b = var2;
         this.c = var3;
         this.d = var4;
         this.e = var5;
         this.f = var6;
         this.g = var7;
         this.h = var8;
      }

      String a() {
         return KeyNames.a(this.b);
      }
   }
}
