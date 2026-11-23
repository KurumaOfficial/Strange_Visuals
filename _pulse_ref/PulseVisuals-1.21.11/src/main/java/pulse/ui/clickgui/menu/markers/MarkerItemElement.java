package pulse.ui.clickgui.menu.markers;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.ui.clickgui.common.OverlayElement;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.utils.input.MouseUtil;
import pulse.utils.animation.TextScrollAnimation;

@Environment(EnvType.CLIENT)
public class MarkerItemElement {
   public static final float a = 27.5F;
   private static final float b = 7.5F;
   private static final float c = 4.0F;
   private static final float d = 20.0F;
   private static final float e = 6.5F;
   private static final float f = 12.0F;
   private static final float g = 5.0F;
   private static final float h = -6.0F;
   private final MarkerEntry i;
   private final Animation j = new Animation();
   private final Animation k = new Animation();
   private final TextScrollAnimation l = new TextScrollAnimation();
   private boolean m = false;
   private boolean n = false;

   public MarkerItemElement(MarkerEntry var1) {
      this.i = var1;
   }

   public MarkerEntry a() {
      return this.i;
   }

   public void a(boolean var1) {
      if (this.n != var1) {
         this.n = var1;
         this.k.a(var1 ? 1.0 : 0.0, 0.20000001552205032, Easings.h);
      }
   }

   public boolean b() {
      return this.n;
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8) {
      this.j.a();
      this.k.a();
      boolean var9 = OverlayElement.a().b();
      boolean var10 = this.i.j();
      boolean var11 = !var9 && MouseUtil.a(var3, var4, var5, 27.5F, (double)var6, (double)var7);
      if (var9 && this.m) {
         this.j.a(0.0, 0.15000002992238712, Easings.h);
         this.m = false;
      } else if (!var9 && var11 != this.m) {
         this.j.a(var11 ? 1.0 : 0.0, 0.15000002992238712, Easings.h);
         this.m = var11;
      }

      float var12 = (float)this.j.j();
      float var13 = (float)this.k.j();
      int var14 = (int)(255.0F * var8);
      float var15 = Math.max(var12 * 0.6F, var13);
      if (var10) {
         Color var16 = this.i.e();
         float var17 = Math.max(0.3F, var15 * 0.4F + 0.3F);
         Color var18 = ClickGuiColors.a(var16, (int)(var17 * 255.0F * var8));
         var2.a(var3 - 0.5F, var4 - 0.5F, var5 + 1.0F, 28.5F, 7.5F, var18, var18, var18, var18, var1);
         var2.a(
            var3,
            var4,
            var5,
            27.5F,
            7.5F,
            ClickGuiColors.a(ClickGuiColors.e, var14),
            ClickGuiColors.a(ClickGuiColors.e, var14),
            ClickGuiColors.a(ClickGuiColors.f, var14),
            ClickGuiColors.a(ClickGuiColors.f, var14),
            var1
         );
      } else if (var15 > 0.01F) {
         Color var19;
         Color var32;
         Color var34;
         Color var36;
         if (var13 > var12 * 0.6F) {
            var32 = ClickGuiColors.a(ClickGuiColors.s, var13 * var8);
            var34 = ClickGuiColors.a(ClickGuiColors.t, var13 * var8);
            var36 = ClickGuiColors.a(ClickGuiColors.i, var13 * var8);
            var19 = ClickGuiColors.a(ClickGuiColors.j, var13 * var8);
         } else {
            float var20 = var12 * 0.6F;
            var32 = ClickGuiColors.a(ClickGuiColors.u, var20 * var8);
            var34 = ClickGuiColors.a(ClickGuiColors.v, var20 * var8);
            var36 = ClickGuiColors.a(ClickGuiColors.k, var20 * var8);
            var19 = ClickGuiColors.a(ClickGuiColors.l, var20 * var8);
         }

         var2.a(var3 - 0.5F, var4 - 0.5F, var5 + 1.0F, 28.5F, 7.5F, var32, var32, var34, var34, var1);
         var2.a(var3, var4, var5, 27.5F, 7.5F, var36, var36, var19, var19, var1);
      }

      float var33 = var3 + 4.0F;
      float var35 = var4 + 4.0F;
      this.a(var1, var2, var33, var35, var14);
      FontRenderer var37 = Fonts.a[12];
      FontRenderer var38 = Fonts.a[9];
      float var39 = var33 + 20.0F + 5.0F;
      String var21 = this.i.a();
      String var22 = this.i.g();
      if (this.i.j()) {
         long var23 = this.i.p();
         if (var23 > 0L) {
            int var25 = (int)(var23 / 1000L);
            int var26 = var25 / 60;
            var25 %= 60;
            if (var26 > 0) {
               var21 = var21 + " (" + var26 + " мин " + var25 + " сек)";
            } else {
               var21 = var21 + " (" + var25 + " сек)";
            }
         }
      }

      float var40 = var37.b(var21);
      float var24 = var38.b(var22);
      float var42 = var40 + -6.0F + var24 - 4.0F;
      float var43 = var4 + (27.5F - var42) / 2.0F;
      float var28 = var43 + var40 + -6.0F;
      Color var29 = ClickGuiColors.a(ClickGuiColors.a, var14);
      Color var30 = ClickGuiColors.a(ClickGuiColors.b, var14);
      float var31 = var3 + var5 - var39 - 4.0F;
      this.l.a(var11 || this.n);
      this.l.a(var1, var2, var37, var21, var39, var43, var31, 1.0F, ClickGuiColors.a, var8);
      var38.a(var22, var39, var28, var30, var1);
      if (var11 && !this.n && !var9) {
         MouseUtil.g();
      }
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, int var5) {
      Color var6 = this.i.e();
      Color var7 = ClickGuiColors.a(var6, var5);
      Color var8 = ClickGuiColors.a(ClickGuiColors.c(var6, 150), var5);
      Color var9 = ClickGuiColors.b(var6, 50);
      Color var10 = ClickGuiColors.a(var9, (int)(50 * var5 / 255.0F));
      Color var11 = ClickGuiColors.a(var9, (int)(10 * var5 / 255.0F));
      var2.a(var3 - 0.5F, var4 - 0.5F, 21.0F, 21.0F, 6.5F, var10, var10, var11, var11, var1);
      var2.a(var3, var4, 20.0F, 20.0F, 6.5F, var7, var7, var8, var8, var1);
      FontRenderer var12 = Fonts.d[22];
      String var13 = this.i.f().b();
      float var14 = var3 + 4.0F;
      float var15 = var4 + 4.0F;
      Color var16 = ClickGuiColors.a(ClickGuiColors.aa, var5);
      var12.a(var13, var14 + 0.5F, var15, var16, var1);
   }

   public boolean a(float var1, float var2, float var3, int var4, int var5) {
      return MouseUtil.a(var1, var2, var3, 27.5F, (double)var4, (double)var5);
   }

   public boolean c() {
      return !this.n;
   }
}
