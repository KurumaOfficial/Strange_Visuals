package pulse.ui.clickgui.common.settings;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.ui.clickgui.common.ColorPickerElement;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.core.settings.ColorSetting;
import pulse.utils.input.MouseUtil;
import pulse.utils.animation.TextScrollAnimation;

@Environment(EnvType.CLIENT)
public class ColorSettingElement implements SettingElement {
   public static final float a = 20.0F;
   private static final float b = 8.0F;
   private static final float c = 14.0F;
   private static final float d = 6.0F;
   private static final float e = 11.0F;
   private static final float f = 4.0F;
   private static final Color g = ClickGuiColors.V;
   private final String h;
   private float i;
   private float j;
   private float k;
   private final ColorSetting l;
   private final Animation m = new Animation();
   private final TextScrollAnimation n = new TextScrollAnimation();
   private boolean o = false;
   private float p;
   private float q;
   private float r = 1.0F;
   private boolean s = false;

   public ColorSettingElement(ColorSetting var1) {
      this.l = var1;
      this.h = var1.l();
      this.i = var1.c();
      this.j = var1.d();
      this.k = var1.e();
   }

   public ColorSettingElement(String var1, Color var2) {
      this.l = null;
      this.h = var1;
      float[] var3 = Color.RGBtoHSB(var2.getRed(), var2.getGreen(), var2.getBlue(), null);
      this.i = var3[0];
      this.j = var3[1];
      this.k = var3[2];
   }

   public ColorSettingElement(String var1, float var2, float var3, float var4) {
      this.l = null;
      this.h = var1;
      this.i = var2;
      this.j = var3;
      this.k = var4;
   }

   @Override
   public String a() {
      return this.h;
   }

   @Override
   public float b() {
      return 20.0F;
   }

   public Color c() {
      return Color.getHSBColor(this.i, this.j, this.k);
   }

   public void a(Color var1) {
      float[] var2 = Color.RGBtoHSB(var1.getRed(), var1.getGreen(), var1.getBlue(), null);
      this.i = var2[0];
      this.j = var2[1];
      this.k = var2[2];
      if (this.l != null) {
         this.l.a(var1);
      }
   }

   public float e() {
      return this.i;
   }

   public float f() {
      return this.j;
   }

   public float g() {
      return this.k;
   }

   public boolean h() {
      return this.s && ColorPickerElement.a().c();
   }

   public boolean i() {
      return this.s && ColorPickerElement.a().c();
   }

   @Override
   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9) {
      FontRenderer var10 = Fonts.a[14];
      float var11 = 20.0F * var9;
      float var12 = 8.0F * var9;
      this.r = var9;
      boolean var13 = MouseUtil.a(var3, var4, var5, var11, (double)var6, (double)var7);
      this.n.a(var13);
      this.m.a();
      int var14 = (int)(255.0F * var8);
      float var15 = 14.0F * var9;
      float var16 = var3 + var5 - var12 - var15;
      float var17 = var16 - (var3 + var12) - 4.0F * var9;
      float var18 = var4 + var11 / 2.0F - var10.b(this.h) * var9 / 4.0F;
      this.n.a(var1, var2, var10, this.h, var3 + var12, var18, var17, var9, ClickGuiColors.a, var8);
      float var19 = var4 + var11 / 2.0F - var15 / 2.0F;
      this.p = var16;
      this.q = var19;
      boolean var20 = MouseUtil.a(var16, var19, var15, var15, (double)var6, (double)var7);
      if (var20 != this.o) {
         this.m.a(var20 ? 1.0 : 0.0, 0.15000003552486377, Easings.h);
         this.o = var20;
      }

      Color var21 = this.c();
      float var22 = 6.0F * var9;
      Color var23 = ClickGuiColors.a(g, var14);
      var2.a(var16, var19, var15, var15, var22, var23, var1);
      float var24 = 11.0F * var9;
      float var25 = 4.0F * var9;
      float var26 = var16 + (var15 - var24) / 2.0F;
      float var27 = var19 + (var15 - var24) / 2.0F;
      Color var28 = ClickGuiColors.a(var21, var14);
      var2.a(var26, var27, var24, var24, var25, var28, var1);
      if (var20) {
         MouseUtil.g();
      }
   }

   @Override
   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, int var7, int var8, float var9, float var10) {
   }

   @Override
   public boolean j() {
      return false;
   }

   @Override
   public boolean a(float var1, float var2, float var3, int var4, int var5) {
      float var6 = 14.0F * this.r;
      boolean var7 = MouseUtil.a(this.p, this.q, var6, var6, (double)var4, (double)var5);
      if (var7) {
         if (this.s) {
            this.k();
         } else {
            this.o();
         }

         return true;
      } else {
         return false;
      }
   }

   private void o() {
      float var1 = 14.0F * this.r;
      int var2 = (int)(this.p + var1 / 2.0F);
      int var3 = (int)(this.q + var1 + 5.0F * this.r);
      this.s = true;
      ColorPickerElement.a().a(var2, var3, ColorPickerElement.Direction.b, this.h, this.c(), this.r, this::b);
   }

   public void k() {
      this.s = false;
      ColorPickerElement.a().b();
   }

   private void b(Color var1) {
      this.a(var1);
   }

   @Override
   public void a(int var1, int var2) {
   }

   @Override
   public void a(int var1, int var2, double var3, double var5) {
   }

   @Override
   public boolean l() {
      return this.s && ColorPickerElement.a().c();
   }

   public void m() {
      if (this.s) {
         this.k();
      }
   }

   public boolean b(int var1, int var2) {
      return !this.s ? false : ColorPickerElement.a().c(var1, var2);
   }

   public float[] n() {
      return !this.s ? null : ColorPickerElement.a().f();
   }

   @Override
   public boolean d() {
      return this.l == null || this.l.r();
   }
}
