package pulse.ui.clickgui.menu.markers;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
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
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;

@Environment(EnvType.CLIENT)
public class IconSelectorElement {
   private static final float a = 43.25F;
   private static final float b = 22.0F;
   private static final float c = 12.0F;
   private static final float d = 5.0F;
   private static final float e = 9.5F;
   private static final int f = 5;
   private static final Color g = ClickGuiColors.I;
   private static final Color h = ClickGuiColors.J;
   private static final Color i = ClickGuiColors.N;
   private final MarkerEntry.IconType[] j;
   private MarkerEntry.IconType k;
   private final Map<MarkerEntry.IconType, Animation> l = new HashMap<>();
   private final Map<MarkerEntry.IconType, Animation> m = new HashMap<>();
   private final Map<MarkerEntry.IconType, Boolean> n = new HashMap<>();
   private Consumer<MarkerEntry.IconType> o;
   private Color p = ClickGuiColors.y;

   public IconSelectorElement() {
      this.j = MarkerEntry.IconType.values();
      this.k = MarkerEntry.IconType.e;

      for (MarkerEntry.IconType var4 : this.j) {
         this.l.put(var4, new Animation());
         this.m.put(var4, new Animation());
         this.n.put(var4, false);
         if (var4 == this.k) {
            this.m.get(var4).d(1.0);
         }
      }
   }

   public void a(MarkerEntry.IconType var1) {
      if (this.k != var1) {
         if (this.k != null) {
            this.m.get(this.k).a(0.0, 0.19999998513216338, Easings.h);
         }

         this.k = var1;
         this.m.get(var1).a(1.0, 0.19999998513216338, Easings.h);
      }
   }

   public MarkerEntry.IconType a() {
      return this.k;
   }

   public void a(Color var1) {
      this.p = var1;
   }

   public void a(Consumer<MarkerEntry.IconType> var1) {
      this.o = var1;
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8) {
      int var9 = (int)(255.0F * var8);
      boolean var10 = OverlayElement.a().b();

      for (int var11 = 0; var11 < this.j.length; var11++) {
         MarkerEntry.IconType var12 = this.j[var11];
         int var13 = var11 % 5;
         int var14 = var11 / 5;
         float var15 = var3 + var13 * 48.25F;
         float var16 = var4 + var14 * 27.0F;
         boolean var17 = var12 == this.k;
         boolean var18 = !var10 && MouseUtil.a(var15, var16, 43.25F, 22.0F, (double)var6, (double)var7);
         if (var10 && this.n.get(var12)) {
            this.l.get(var12).a(0.0, 0.15000001210749733, Easings.h);
            this.n.put(var12, false);
         } else if (!var10 && var18 != this.n.get(var12)) {
            this.l.get(var12).a(var18 ? 1.0 : 0.0, 0.15000001210749733, Easings.h);
            this.n.put(var12, var18);
         }

         this.l.get(var12).a();
         this.m.get(var12).a();
         float var19 = (float)this.l.get(var12).j();
         float var20 = (float)this.m.get(var12).j();
         Color var25 = ClickGuiColors.q;
         Color var26 = ClickGuiColors.n;
         Color var27 = ClickGuiColors.f;
         Color var28 = ClickGuiColors.e;
         Color var21;
         Color var22;
         Color var23;
         Color var24;
         if (var20 > 0.01F) {
            Color var29 = this.p;
            Color var30 = ClickGuiColors.c(var29, 150);
            var23 = ColorUtils.a(ColorUtils.a(var27, g, var19), var29, var20);
            var24 = ColorUtils.a(ColorUtils.a(var28, h, var19), var30, var20);
            var21 = ColorUtils.a(var25, var29, var20);
            var22 = ColorUtils.a(var26, var30, var20);
         } else {
            var23 = ColorUtils.a(var27, g, var19);
            var24 = ColorUtils.a(var28, h, var19);
            var21 = var25;
            var22 = var26;
         }

         var21 = ClickGuiColors.b(var21, var8);
         var22 = ClickGuiColors.b(var22, var8);
         var23 = ClickGuiColors.a(var23, var9);
         var24 = ClickGuiColors.a(var24, var9);
         var2.a(var15 - 0.5F, var16 - 0.5F, 44.25F, 23.0F, 9.5F, var21, var21, var22, var22, var1);
         var2.a(var15, var16, 43.25F, 22.0F, 9.5F, var23, var23, var24, var24, var1);
         FontRenderer var38 = Fonts.d[22];
         String var39 = var12.b();
         float var31 = var15 + 15.625F;
         float var32 = var16 + 5.0F;
         Color var33;
         if (var20 > 0.01F) {
            var33 = ColorUtils.a(ColorUtils.a(ClickGuiColors.b, i, var19), ClickGuiColors.aa, var20);
         } else {
            var33 = ColorUtils.a(ClickGuiColors.b, i, var19);
         }

         var33 = ClickGuiColors.a(var33, var9);
         var38.a(var39, var31, var32, var33, var1);
         if (var18 && !var10) {
            MouseUtil.g();
         }
      }
   }

   public boolean a(float var1, float var2, int var3, int var4) {
      for (int var5 = 0; var5 < this.j.length; var5++) {
         MarkerEntry.IconType var6 = this.j[var5];
         int var7 = var5 % 5;
         int var8 = var5 / 5;
         float var9 = var1 + var7 * 48.25F;
         float var10 = var2 + var8 * 27.0F;
         if (MouseUtil.a(var9, var10, 43.25F, 22.0F, (double)var3, (double)var4)) {
            this.a(var6);
            if (this.o != null) {
               this.o.accept(var6);
            }

            return true;
         }
      }

      return false;
   }

   public float b() {
      int var1 = (int)Math.ceil(this.j.length / 5.0);
      return var1 * 22.0F + (var1 - 1) * 5.0F;
   }

   public static float c() {
      return 43.25F;
   }

   public static float d() {
      return 22.0F;
   }

   public static float e() {
      return 5.0F;
   }
}
