package pulse.ui.clickgui.common.settings;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.core.settings.BooleanSetting;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;
import pulse.utils.animation.TextScrollAnimation;

@Environment(EnvType.CLIENT)
public class BooleanSettingElement implements SettingElement {
   public static final float a = 20.0F;
   private static final float b = 8.0F;
   private static final float c = 18.0F;
   private static final float d = 10.0F;
   private static final float e = 5.0F;
   private static final Color f = ClickGuiColors.C;
   private static final Color g = ClickGuiColors.D;
   private final String h;
   private boolean i;
   private final BooleanSetting j;
   private final Animation k = new Animation();
   private final Animation l = new Animation();
   private final TextScrollAnimation m = new TextScrollAnimation();
   private boolean n = false;
   private boolean o = false;

   public BooleanSettingElement(String var1, boolean var2) {
      this(null, var1, var2);
   }

   public BooleanSettingElement(BooleanSetting var1) {
      this(var1, var1.l(), var1.a());
   }

   private BooleanSettingElement(BooleanSetting var1, String var2, boolean var3) {
      this.j = var1;
      this.h = var2;
      this.i = var3;
      this.o = var3;
      this.k.d(var3 ? 1.0 : 0.0);
   }

   @Override
   public String a() {
      return this.h;
   }

   @Override
   public float b() {
      return 20.0F;
   }

   public boolean c() {
      if (this.j != null && this.i != this.j.a()) {
         this.i = this.j.a();
      }

      return this.i;
   }

   public void a(boolean var1) {
      this.i = var1;
      if (this.j != null) {
         this.j.a(var1);
      }
   }

   @Override
   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9) {
      if (this.j != null && this.i != this.j.a()) {
         this.i = this.j.a();
      }

      FontRenderer var10 = Fonts.a[14];
      float var11 = 20.0F * var9;
      float var12 = 8.0F * var9;
      boolean var13 = MouseUtil.a(var3, var4, var5, var11, (double)var6, (double)var7);
      this.m.a(var13);
      if (var13 != this.n) {
         this.l.a(var13 ? 1.0 : 0.0, 0.15000007644413935, Easings.h);
         this.n = var13;
      }

      if (this.i != this.o) {
         this.k.a(this.i ? 1.0 : 0.0, 0.20000001495938408, Easings.h);
         this.o = this.i;
      }

      this.l.a();
      this.k.a();
      float var14 = (float)this.l.j();
      float var15 = (float)this.k.j();
      int var16 = (int)(255.0F * var8);
      float var17 = 18.0F * var9;
      float var18 = var3 + var5 - var12 - var17;
      float var19 = var18 - (var3 + var12) - 4.0F * var9;
      float var20 = var4 + var11 / 2.0F - var10.b(this.h) * var9 / 4.0F;
      this.m.a(var1, var2, var10, this.h, var3 + var12, var20, var19, var9, ClickGuiColors.a, var8);
      float var21 = 10.0F * var9;
      float var22 = var4 + var11 / 2.0F - var21 / 2.0F;
      this.a(var1, var2, var18, var22, var15, var8, var9);
      boolean var23 = MouseUtil.a(var18, var22, var17, var21, (double)var6, (double)var7);
      if (var23) {
         MouseUtil.g();
      }
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, float var7) {
      int var8 = (int)(255.0F * var6);
      float var9 = 18.0F * var7;
      float var10 = 10.0F * var7;
      float var11 = 5.0F * var7;
      float var12 = 9.0F * var7;
      float var13 = var9 - var12 - var7;
      float var14 = var3 + 0.5F * var7 + var13 * var5;
      float var15 = var4 + 0.5F * var7;
      if (var5 > 0.01F) {
         var2.a(var3 + var7, var4 - 3.0F * var7, 8.0F * var7, ClickGuiColors.a(ClickGuiColors.E, (int)(255.0F * var5 * 0.5F * var6)), var1);
      }

      Color var16 = ColorUtils.a(ClickGuiColors.F, f, var5);
      Color var17 = ColorUtils.a(ClickGuiColors.G, g, var5);
      Color var18 = ClickGuiColors.a(var16, var8);
      Color var19 = ClickGuiColors.a(var17, var8);
      var2.a(var3 - 0.5F * var7, var4 - 0.5F * var7, var9 + var7, var10 + var7, var11, var18, var18, var19, var19, var1);
      Color var20 = ColorUtils.a(ClickGuiColors.f, ClickGuiColors.y, var5);
      Color var21 = ColorUtils.a(ClickGuiColors.H, ClickGuiColors.z, var5);
      Color var22 = ClickGuiColors.a(var20, var8);
      Color var23 = new Color(
         var21.getRed(), var21.getGreen(), var21.getBlue(), Math.min(255, (int)(var21.getAlpha() + (255 - var21.getAlpha()) * var5 * var6))
      );
      var2.a(var3, var4, var9, var10, var11, var22, var22, var23, var23, var1);
      Color var24 = ColorUtils.a(ClickGuiColors.b, ClickGuiColors.a, var5);
      Color var25 = ClickGuiColors.a(var24, var8);
      var2.a(var14, var15, var12, var12, var12, var25, var1);
   }

   @Override
   public boolean a(float var1, float var2, float var3, int var4, int var5) {
      float var6 = 8.0F;
      float var7 = 18.0F;
      float var8 = 10.0F;
      float var9 = var1 + var3 - var6 - var7;
      float var10 = var2 + 10.0F - var8 / 2.0F;
      if (MouseUtil.a(var9, var10, var7, var8, (double)var4, (double)var5)) {
         this.i = !this.i;
         if (this.j != null) {
            this.j.a(this.i);
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean d() {
      return this.j == null || this.j.r();
   }
}
