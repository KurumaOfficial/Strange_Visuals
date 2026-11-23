package pulse.ui.clickgui.keybind;

import java.awt.Color;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import pulse.ui.clickgui.keybind.overlay.ResetOverlay;
import pulse.core.input.Keybind;
import pulse.core.input.KeybindManager;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.utils.render.TextureRegistry;

@Environment(EnvType.CLIENT)
public class FooterElement {
   public static final float a = 28.0F;
   private static final float b = 77.5F;
   private static final float c = 16.0F;
   private static final float d = 61.5F;
   private static final float e = 16.0F;
   private static final float f = 4.0F;
   private static final float g = 8.0F;
   private static final float h = 19.0F;
   private static final float i = 12.0F;
   private static final float j = 4.0F;
   private static final float k = 4.5F;
   private static final float l = 4.0F;
   private static final int m = 4;
   private final KeybindManagerScreen n;
   private final HoverAnim o = new HoverAnim();
   private final HoverAnim[] p = new HoverAnim[4];

   public FooterElement(KeybindManagerScreen var1) {
      this.n = var1;

      for (int var2 = 0; var2 < 4; var2++) {
         this.p[var2] = new HoverAnim();
      }
   }

   private FontRenderer a() {
      return Fonts.b[12];
   }

   private FontRenderer b() {
      return Fonts.b[12];
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6, float var7, boolean var8) {
      float var10 = var4 + 152.0F;
      float var11 = 434.0F;
      float var13 = var10 - 1.0F;
      KbUtil.a(var1, var2, var3, var13, 77.5F, 28.0F, 16.0F, KbUtil.a(KbColors.a, var7), true, true, false, false);
      Identifier var14 = TextureRegistry.a("vec_rad");
      var2.a(var14, var3 + 77.5F - 1.0F, var13, 8.0F, 8.0F, KbUtil.a(Color.WHITE, var7), var1);
      float var15 = var3 + 8.0F;
      float var16 = var13 + 6.0F;
      boolean var17 = var8 && KbUtil.a(var5, var6, var15, var16, 61.5F, 16.0F);
      KbUtil.a(var17);
      float var18 = this.o.a(var17);
      Color var19 = KbUtil.a(KbColors.a, KbColors.i, var18);
      Color var20 = KbUtil.a(KbColors.e, KbColors.f, var18);
      var2.a(var15, var16, 61.5F, 16.0F, 8.0F, KbUtil.a(var19, var7), var1);
      FontRenderer var21 = Fonts.d[16];
      FontRenderer var22 = Fonts.b[12];
      String var23 = "Сбросить всё";
      float var24 = var21.a("\ue92c");
      float var25 = KbUtil.a(var21, "\ue92c");
      float var26 = var22.a(var23);
      float var27 = KbUtil.a(var22, var23);
      float var28 = var24 + 4.0F + var26;
      float var29 = var15 + (61.5F - var28) / 2.0F;
      float var30 = var16 + 8.0F;
      var21.a("\ue92c", var29, var30 - var25 / 2.0F, KbUtil.a(var20, var7), var1);
      var22.a(var23, var29 + var24 + 4.0F, var30 - var27 / 2.0F, KbUtil.a(var20, var7), var1);
      var var31 = KeybindManager.a().c();
      float var32 = var3 + var11;
      float var33 = var10 + 4.5F;

      for (int var34 = 0; var34 < var31.size() && var34 < 4; var34++) {
         Keybind var35 = (Keybind)var31.get(var34);
         float var36 = this.a(var35);
         float var37 = var32 - var36;
         boolean var38 = var8 && KbUtil.a(var5, var6, var37, var33, var36, 19.0F);
         KbUtil.a(var38);
         float var39 = this.p[var34].a(var38);
         float var40 = (0.2F + 0.2F * var39) * var7;
         var2.a(var37, var33, var36, 19.0F, 12.0F, KbUtil.a(KbColors.d, var40), var1);
         float var41 = var33 + 3.5F;
         float var42 = KbUtil.a(var1, var2, var37 + 4.0F, var41, this.a(), var35.f(), KbColors.d, KbColors.f, var7);
         FontRenderer var43 = this.b();
         float var44 = KbUtil.a(var43, var35.h());
         var43.a(var35.h(), var37 + 4.0F + var42 + 4.5F, var33 + (19.0F - var44) / 2.0F, KbUtil.a(KbColors.f, var7), var1);
         var32 = var37 - 4.0F;
      }
   }

   private float a(Keybind var1) {
      float var2 = KbUtil.b(this.a(), var1.f());
      float var3 = this.b().a(var1.h());
      return 4.0F + var2 + 4.5F + var3 + 4.0F;
   }

   public boolean a(float var1, float var2, int var3, int var4) {
      float var6 = var2 + 152.0F;
      float var7 = 434.0F;
      float var9 = var1 + 8.0F;
      float var10 = var6 - 1.0F + 6.0F;
      if (KbUtil.a(var3, var4, var9, var10, 61.5F, 16.0F)) {
         this.n.a(new ResetOverlay(this.n, var9 + 30.75F, var10 + 16.0F));
         return true;
      } else {
         List<Keybind> var11 = KeybindManager.a().c();
         float var12 = var1 + var7;
         float var13 = var6 + 4.5F;

         for (Keybind var15 : var11) {
            float var16 = this.a(var15);
            float var17 = var12 - var16;
            if (KbUtil.a(var3, var4, var17, var13, var16, 19.0F)) {
               this.n.a(var15.a(), var17 + var16 / 2.0F, var13 + 19.0F);
               return true;
            }

            var12 = var17 - 4.0F;
         }

         return false;
      }
   }
}
