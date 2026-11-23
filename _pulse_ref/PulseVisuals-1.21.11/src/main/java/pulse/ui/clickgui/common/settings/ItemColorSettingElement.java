package pulse.ui.clickgui.common.settings;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.ui.clickgui.common.ColorPickerElement;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.core.settings.ItemColorSetting;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;
import pulse.utils.animation.TextScrollAnimation;

@Environment(EnvType.CLIENT)
public class ItemColorSettingElement implements SettingElement {
   public static final float a = 20.0F;
   private static final float b = 8.0F;
   private static final float c = 18.0F;
   private static final float d = 10.0F;
   private static final float e = 5.0F;
   private static final float f = 14.0F;
   private static final float g = 6.0F;
   private static final float h = 11.0F;
   private static final float i = 4.0F;
   private final String j;
   private final Item k;
   private final ItemStack l;
   private boolean m;
   private Color n;
   private final Color o;
   private final ItemColorSetting p;
   private final Animation q = new Animation();
   private final Animation r = new Animation();
   private final TextScrollAnimation s = new TextScrollAnimation();
   private boolean t = false;
   private boolean u = false;
   private float v;
   private float w;
   private float x = 1.0F;
   private boolean y = false;

   public ItemColorSettingElement(ItemColorSetting var1) {
      this.p = var1;
      this.j = var1.l();
      this.k = var1.d();
      this.l = new ItemStack(this.k);
      this.m = var1.b();
      this.n = var1.e();
      this.o = var1.e();
      this.u = this.m;
      this.q.d(this.m ? 1.0 : 0.0);
   }

   public ItemColorSettingElement(String var1, Item var2, boolean var3, Color var4) {
      this.p = null;
      this.j = var1;
      this.k = var2;
      this.l = new ItemStack(var2);
      this.m = var3;
      this.n = var4;
      this.o = var4;
      this.u = var3;
      this.q.d(var3 ? 1.0 : 0.0);
   }

   @Override
   public String a() {
      return this.j;
   }

   @Override
   public float b() {
      return 20.0F;
   }

   public Item e() {
      return this.k;
   }

   public boolean f() {
      return this.m;
   }

   public void a(boolean var1) {
      this.m = var1;
      if (this.p != null) {
         this.p.a(var1);
      }
   }

   public void g() {
      this.m = !this.m;
      if (this.p != null) {
         this.p.a(this.m);
      }
   }

   public Color h() {
      return this.n;
   }

   public void a(Color var1) {
      this.n = var1;
      if (this.p != null) {
         this.p.a(var1);
      }
   }

   public Color i() {
      return this.o;
   }

   public float k() {
      float[] var1 = Color.RGBtoHSB(this.n.getRed(), this.n.getGreen(), this.n.getBlue(), null);
      return var1[0];
   }

   public float m() {
      float[] var1 = Color.RGBtoHSB(this.n.getRed(), this.n.getGreen(), this.n.getBlue(), null);
      return var1[1];
   }

   public float n() {
      float[] var1 = Color.RGBtoHSB(this.n.getRed(), this.n.getGreen(), this.n.getBlue(), null);
      return var1[2];
   }

   public void a(float var1, float var2, float var3) {
      this.n = Color.getHSBColor(var1, var2, var3);
   }

   public void o() {
      this.n = this.o;
   }

   public boolean p() {
      return this.y && ColorPickerElement.a().c();
   }

   public boolean q() {
      return this.y && ColorPickerElement.a().c();
   }

   @Override
   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9) {
      FontRenderer var10 = Fonts.a[14];
      float var11 = 20.0F * var9;
      float var12 = 8.0F * var9;
      this.x = var9;
      boolean var13 = MouseUtil.a(var3, var4, var5, var11, (double)var6, (double)var7);
      this.s.a(var13);
      if (var13 != this.t) {
         this.r.a(var13 ? 1.0 : 0.0, 0.15000000005117156, Easings.h);
         this.t = var13;
      }

      if (this.m != this.u) {
         this.q.a(this.m ? 1.0 : 0.0, 0.2000000396122818, Easings.h);
         this.u = this.m;
      }

      this.r.a();
      this.q.a();
      float var14 = (float)this.q.j();
      int var15 = (int)(255.0F * var8);
      float var16 = 16.0F * var9;
      float var17 = var3 + var12 - 3.0F;
      float var18 = var4 + var11 / 2.0F - var16 / 2.0F;
      if (var8 > 0.01F) {
         float[] var19 = var2.a().a();
         int var20 = 0;
         int var21 = 0;
         boolean var22 = true;
         if (var19 != null) {
            float var23 = var19[1] + var19[3];
            float var24 = var23 - 24.0F;
            float var25 = var23 + 1.0F;
            float var26 = 1.0F / (var25 - var24);
            float var27 = Math.max(0.0F, Math.min(1.0F, (var18 - var24) * var26));
            float var28 = Math.max(0.0F, Math.min(1.0F, (var18 + var16 - var24) * var26));
            var20 = Math.round(var27 * 255.0F * var8);
            var21 = Math.round(var28 * 255.0F * var8);
            if (var27 >= 0.999F && var28 >= 0.999F) {
               var22 = false;
            }
         }

         if (var22) {
            ItemIconRenderQueue.a(this.l, var17, var18, var16, var8, var19, var20, var21);
         }
      }

      float var38 = 14.0F * var9;
      float var39 = var3 + var5 - var12 - var38;
      float var40 = var4 + var11 / 2.0F - var38 / 2.0F;
      float var41 = 18.0F * var9;
      float var42 = 10.0F * var9;
      float var43 = var39 - var41 - 6.0F * var9;
      float var44 = var4 + var11 / 2.0F - var42 / 2.0F;
      float var45 = var3 + var12 + var16 - 1.0F * var9;
      float var46 = var43 - var45 - 4.0F * var9;
      float var47 = var4 + var11 / 2.0F - var10.b(this.j) * var9 / 4.0F;
      this.s.a(var1, var2, var10, this.j, var45, var47, var46, var9, ClickGuiColors.a, var8);
      this.v = var39;
      this.w = var40;
      this.a(var1, var2, var43, var44, var14, var8, var9);
      float var29 = 6.0F * var9;
      Color var30 = ClickGuiColors.a(ClickGuiColors.V, var15);
      var2.a(var39, var40, var38, var38, var29, var30, var1);
      float var31 = 11.0F * var9;
      float var32 = 4.0F * var9;
      float var33 = var39 + (var38 - var31) / 2.0F;
      float var34 = var40 + (var38 - var31) / 2.0F;
      Color var35 = ClickGuiColors.a(this.n, var15);
      var2.a(var33, var34, var31, var31, var32, var35, var1);
      boolean var36 = MouseUtil.a(var43, var44, var41, var42, (double)var6, (double)var7);
      boolean var37 = MouseUtil.a(var39, var40, var38, var38, (double)var6, (double)var7);
      if (var36 || var37) {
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

      Color var16 = ColorUtils.a(ClickGuiColors.F, ClickGuiColors.C, var5);
      Color var17 = ColorUtils.a(ClickGuiColors.G, ClickGuiColors.D, var5);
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
      float var7 = 14.0F;
      float var8 = var1 + var3 - var6 - var7;
      float var9 = var2 + 10.0F - var7 / 2.0F;
      float var10 = 18.0F;
      float var11 = 10.0F;
      float var12 = var8 - var10 - 6.0F;
      float var13 = var2 + 10.0F - var11 / 2.0F;
      if (MouseUtil.a(var12, var13, var10, var11, (double)var4, (double)var5)) {
         this.g();
         return true;
      } else if (MouseUtil.a(var8, var9, var7, var7, (double)var4, (double)var5)) {
         if (this.p()) {
            this.r();
         } else {
            this.u();
         }

         return true;
      } else {
         return false;
      }
   }

   private void u() {
      float var1 = 14.0F * this.x;
      int var2 = (int)(this.v + var1 / 2.0F);
      int var3 = (int)(this.w + var1 + 5.0F * this.x);
      this.y = true;
      ColorPickerElement.a().a(var2, var3, ColorPickerElement.Direction.b, this.j, this.n, this.x, this::b);
   }

   public void r() {
      this.y = false;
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
      return this.y && ColorPickerElement.a().c();
   }

   public void s() {
      if (this.y) {
         this.r();
      }
   }

   public boolean b(int var1, int var2) {
      return !this.y ? false : ColorPickerElement.a().c(var1, var2);
   }

   public float[] t() {
      return !this.y ? null : ColorPickerElement.a().f();
   }

   @Override
   public boolean d() {
      return this.p == null || this.p.r();
   }
}
