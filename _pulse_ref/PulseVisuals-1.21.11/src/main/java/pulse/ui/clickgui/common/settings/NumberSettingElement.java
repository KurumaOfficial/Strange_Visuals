package pulse.ui.clickgui.common.settings;

import aethereal.NativeMethodLookup;
import aethereal.api.Compile;
import java.awt.Color;
import java.util.Locale;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.core.settings.NumberSetting;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;
import pulse.utils.animation.TextScrollAnimation;

@Environment(EnvType.CLIENT)
public class NumberSettingElement implements SettingElement {
   public static final float a = 28.0F;
   private static final float b = 8.0F;
   private static final float c = 6.0F;
   private static final float d = 20.0F;
   private static final float e = 3.0F;
   private static final float f = 7.0F;
   private static final float g = 8.0F;
   private static final Color h = ClickGuiColors.P;
   private static final Color i = ClickGuiColors.Q;
   private static final Color j = ClickGuiColors.R;
   private final String k;
   private float l;
   private final float m;
   private final float n;
   private final float o;
   private final NumberSetting p;
   private final Animation q = new Animation();
   private final Animation r = new Animation();
   private final Animation s = new Animation();
   private final Animation t = new Animation();
   private final Animation u = new Animation();
   private final Animation v = new Animation();
   private final TextScrollAnimation w = new TextScrollAnimation();
   private boolean x = false;
   private boolean y = false;
   private float z;
   private float A = 0.0F;
   private float B = 0.0F;
   private boolean C = false;
   private float D;
   private final Animation E = new Animation();
   private final Animation F = new Animation();

   public NumberSettingElement(String var1, float var2, float var3, float var4, float var5) {
      this(null, var1, var2, var3, var4, var5);
   }

   public NumberSettingElement(NumberSetting var1) {
      this(var1, var1.l(), var1.b(), var1.d(), var1.e(), var1.f());
   }

   private NumberSettingElement(NumberSetting var1, String var2, float var3, float var4, float var5, float var6) {
      this.p = var1;
      this.k = var2;
      this.l = var3;
      this.m = var4;
      this.n = var5;
      this.o = var6;
      this.z = var3;
      this.D = var3;
      this.u.d(this.k());
      this.E.d(this.k());
      this.F.d(var3);
      this.s.d(0.0);
      this.t.d(0.0);
      this.v.d(0.0);
   }

   public void a(boolean var1) {
      this.C = var1;
   }

   public boolean e() {
      return this.C;
   }

   @Override
   public String a() {
      return this.k;
   }

   @Override
   public float b() {
      return 28.0F;
   }

   public float f() {
      if (this.p != null && !this.y) {
         float var1 = this.p.b();
         if (Math.abs(this.l - var1) > 0.001F) {
            this.l = var1;
            this.D = this.l;
            if (this.C) {
               this.F.d(this.l);
            }

            this.u.d(this.k());
            this.E.d(this.k());
            this.z = this.l;
         }
      }

      return this.C ? (float)this.F.j() : this.l;
   }

   public void a(float var1) {
      this.l = Math.max(this.m, Math.min(this.n, var1));
      if (this.p != null) {
         this.p.a(this.l);
      }
   }

   public float g() {
      return this.m;
   }

   public float h() {
      return this.n;
   }

   public float i() {
      return this.o;
   }

   private float k() {
      if (this.n == this.m) {
         return 0.0F;
      } else {
         float var1 = this.C && this.y ? this.D : this.l;
         return (var1 - this.m) / (this.n - this.m);
      }
   }

   private float m() {
      return this.C && this.y ? this.D : this.l;
   }

   private String b(float var1) {
      if (this.o >= 1.0F) {
         return String.valueOf((int)var1);
      } else {
         return this.o >= 0.1F ? String.format(Locale.US, "%.1f", var1) : String.format(Locale.US, "%.2f", var1);
      }
   }

   @Override
   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9) {
      if (this.p != null && !this.y && Math.abs(this.l - this.p.b()) > 0.001F) {
         this.l = this.p.b();
         this.D = this.l;
         this.u.d(this.k());
         this.E.d(this.k());
         this.F.d(this.l);
         this.z = this.l;
      }

      FontRenderer var10 = Fonts.a[14];
      float var11 = 28.0F * var9;
      float var12 = 8.0F * var9;
      boolean var13 = MouseUtil.a(var3, var4, var5, var11, (double)var6, (double)var7);
      this.w.a(var13);
      if (var13 != this.x) {
         this.q.a(var13 ? 1.0 : 0.0, 0.15000003447849472, Easings.h);
         this.x = var13;
      }

      if (this.l != this.z) {
         this.u.a(this.k(), 0.15000003447849472, Easings.C);
         this.v.d(1.0);
         this.v.a(0.0, 0.40000007277808314, Easings.h);
         this.z = this.l;
      }

      this.q.a();
      this.r.a();
      this.s.a();
      this.t.a();
      this.u.a();
      this.v.a();
      this.F.a();
      this.E.a();
      float var14 = (float)this.q.j();
      float var15 = (float)this.r.j();
      float var16 = (float)this.s.j();
      float var17 = (float)this.t.j();
      float var18 = (float)this.v.j();
      float var19;
      if (this.C && this.y) {
         float var20 = this.k();
         this.E.a(var20, 0.10000000391905997, Easings.h);
         var19 = (float)this.E.j();
      } else {
         var19 = (float)this.u.j();
         this.E.d(var19);
      }

      int var60 = (int)(255.0F * var8);
      String var21 = this.b(this.m());
      float var22 = var10.a(var21) * var9;
      float var23 = 5.0F * var9;
      float var24 = var22 + var23 * 2.0F;
      float var25 = var3 + var5 - var12;
      float var26 = var25 - var24;
      float var27 = var26 - (var3 + var12) - 4.0F * var9;
      float var28 = var4 + 6.0F * var9;
      int var29 = (int)(var3 + var12);
      int var30 = (int)var28 - 1;
      this.w.a(var1, var2, var10, this.k, var29, var30, var27, var9, ClickGuiColors.a, var8);
      float var31 = var10.b(var21) * var9;
      float var32 = 14.0F * var9;
      float var33 = var10.b(this.k) * var9;
      float var34 = var28 + var33 / 2.0F - var32 / 2.0F - 5.0F * var9;
      float var35 = 4.0F * var9;
      Color var36 = ClickGuiColors.a(ClickGuiColors.m, var60);
      Color var37 = ClickGuiColors.a(ClickGuiColors.r, var60);
      var2.a(var26 - 0.5F * var9, var34 - 0.5F * var9, var24 + var9, var32 + var9, var35, var36, var36, var37, var37, var1);
      Color var38 = ClickGuiColors.a(ClickGuiColors.e, var60);
      Color var39 = ClickGuiColors.a(ClickGuiColors.f, var60);
      var2.a(var26, var34, var24, var32, var35, var38, var38, var39, var39, var1);
      float var40 = var26 + var24 / 2.0F;
      float var41 = var34 + var32 / 2.0F;
      float var42 = Math.round(var40 - var22 / 2.0F);
      float var43 = Math.round(var41 - var31 / 2.0F);
      Color var44 = ClickGuiColors.a(ClickGuiColors.a, var60);
      var1.push();
      var1.translate(var42, var43, 0.0F);
      var1.scale(var9, var9, 1.0F);
      var1.translate(-var42, -var43, 0.0F);
      var10.a(var21, var42, var43 + 3.5F, var44, var1);
      var1.pop();
      float var45 = var4 + 20.0F * var9;
      float var46 = var5 - var12 * 2.0F;
      float var47 = 3.0F * var9;
      float var48 = var47 / 2.0F;
      float var49 = var3 + var12;
      this.A = var49;
      this.B = var46;
      Color var50 = ColorUtils.a(ClickGuiColors.b, h, var14);
      Color var51 = ClickGuiColors.a(var50, var60);
      var2.a(var49, var45, var46, var47, var48, var51, var1);
      float var52 = var46 * var19;
      if (var52 > 0.0F) {
         Color var53 = ColorUtils.a(ClickGuiColors.y, i, var15);
         Color var54 = ColorUtils.a(ClickGuiColors.z, j, var15);
         Color var55 = ClickGuiColors.a(var53, var60);
         Color var56 = ClickGuiColors.a(var54, var60);
         if (var52 < var48 * 2.0F) {
            var2.a(var49, var45, var52, var47, var52 / 2.0F, var55, var55, var56, var56, var1);
         } else {
            var2.a(var49, var45, var52, var47, var48, var55, var55, var56, var56, var1);
         }
      }

      float var61 = (7.0F + 1.0F * var16) * var9;
      float var62 = var49 + var52 - var61 / 2.0F;
      float var64 = var45 + var47 / 2.0F - var61 / 2.0F;
      var62 = Math.max(var49 - var61 / 2.0F, Math.min(var62, var49 + var46 - var61 / 2.0F));
      Color var65 = ClickGuiColors.a(ClickGuiColors.a, var60);
      var2.a(var62, var64, var61, var61, var61, var65, var1);
      float var57 = var45 - 5.0F * var9;
      float var58 = var47 + 10.0F * var9;
      boolean var59 = MouseUtil.a(var49 - var61 / 2.0F, var57, var46 + var61, var58, (double)var6, (double)var7);
      if (var59 || this.y) {
         MouseUtil.g();
      }
   }

   @Override
   public boolean a(float var1, float var2, float var3, int var4, int var5) {
      float var6 = 8.0F;
      float var7 = var2 + 20.0F;
      float var8 = var3 - var6 * 2.0F;
      float var9 = var1 + var6;
      this.A = var9;
      this.B = var8;
      float var10 = var7 - 5.0F;
      float var11 = 13.0F;
      if (MouseUtil.a(var9 - 3.5F, var10, var8 + 7.0F, var11, (double)var4, (double)var5)) {
         this.y = true;
         if (this.C) {
            this.D = this.l;
         }

         this.r.a(1.0, 0.10000000391905997, Easings.h);
         this.s.a(1.0, 0.15000003447849472, Easings.F);
         this.t.a(1.0, 0.20000000785986788, Easings.h);
         this.a(var9, var8, var4);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void a(int var1, int var2) {
      if (this.y) {
         if (this.C) {
            this.l = this.D;
            if (this.p != null) {
               this.p.a(this.l);
            }

            this.u.d(this.E.j());
            this.z = this.l;
            this.F.a(this.l, 0.20000000785986788, Easings.C);
         }

         this.y = false;
         this.r.a(0.0, 0.20000000785986788, Easings.h);
         this.s.a(0.0, 0.25, Easings.F);
         this.t.a(0.0, 0.30000003364439937, Easings.h);
      }
   }

   @Override
   public void a(int var1, int var2, double var3, double var5) {
      if (this.y && this.B > 0.0F) {
         this.a(this.A, this.B, var1);
      }
   }

   @Compile
   private void a(float var1, float var2, int var3) {
      float fraction = Math.max(0.0F, Math.min(1.0F, ((float)var3 - var1) / var2));
      float value = this.m + (this.n - this.m) * fraction;
      int steps = Math.round(value / this.o);
      float rounded = Math.max(this.m, Math.min(this.n, (float)steps * this.o));
      if (this.C) {
         this.D = rounded;
      } else {
         this.l = rounded;
         if (this.p != null) {
            this.p.a(rounded);
         }
      }
   }

   @Override
   public boolean d() {
      return this.p == null || this.p.r();
   }

   static {
      NativeMethodLookup.lookup(NumberSettingElement.class, 6);
   }
}
