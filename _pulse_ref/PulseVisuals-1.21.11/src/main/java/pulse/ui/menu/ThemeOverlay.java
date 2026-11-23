package pulse.ui.menu;

import aethereal.NativeMethodLookup;
import aethereal.api.Compile;
import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.keybind.HoverAnim;
import pulse.ui.clickgui.keybind.KbUtil;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;

@Environment(EnvType.CLIENT)
public class ThemeOverlay {
   private static final Color a = new Color(25, 25, 33);
   private static final Color b = new Color(255, 255, 255);
   private static final Color c = new Color(86, 86, 102);
   private static final Color d = new Color(223, 223, 243);
   private static final Color e = new Color(34, 34, 44);
   private static final Color f = new Color(87, 215, 106);
   private static final Color g = new Color(38, 38, 49);
   private static final float h = 251.0F;
   private static final float i = 158.0F;
   private static final float j = 8.0F;
   private static final float k = 12.0F;
   private static final float l = 12.0F;
   private static final float m = 110.5F;
   private static final float n = 21.5F;
   private static final float o = 6.0F;
   private static final float p = 6.0F;
   private static final float q = 4.0F;
   private static final float r = 8.0F;
   private static final float s = 5.0F;
   private static final float t = 16.0F;
   private static final Theme[] u = new Theme[]{Theme.e, Theme.a, Theme.b, Theme.c, Theme.d, Theme.f};
   private final Animation v = new Animation();
   private boolean w;
   private final HoverAnim x = new HoverAnim();
   private final HoverAnim y = new HoverAnim();
   private final HoverAnim[] z = new HoverAnim[]{new HoverAnim(), new HoverAnim(), new HoverAnim(), new HoverAnim(), new HoverAnim(), new HoverAnim()};
   private final HoverAnim[] A = new HoverAnim[]{new HoverAnim(), new HoverAnim(), new HoverAnim(), new HoverAnim(), new HoverAnim(), new HoverAnim()};
   private float B;
   private float C;
   private float D;
   private float E;
   private float F;
   private float G;
   private final float[][] H = new float[6][4];
   private float I;
   private float J;
   private float K;
   private float L;

   public void a() {
      this.w = true;
      this.v.d(0.0);
      this.v.a(1.0, 0.18000001641527136, Easings.h);
   }

   public void b() {
      if (this.w) {
         this.w = false;
         this.v.a(0.0, 0.15000007549922142, Easings.h);
      }
   }

   public boolean c() {
      return this.w;
   }

   public boolean d() {
      this.v.a();
      return this.w || this.v.j() > 0.010000000058677983;
   }

   public float e() {
      return (float)Math.max(0.0, Math.min(1.0, this.v.j()));
   }

   public void a(Render var1, MatrixStack var2, float var3, float var4, int var5, int var6) {
      this.B = var3 / 2.0F - 125.5F;
      this.C = var4 / 2.0F - 79.0F;
      var1.a(this.B, this.C, 251.0F, 158.0F, 8.0F, a, var2);
      float var7 = this.B + 12.0F;
      float var8 = 227.0F;
      FontRenderer var9 = Fonts.d[24];
      FontRenderer var10 = Fonts.b[20];
      FontRenderer var11 = Fonts.a[16];
      FontRenderer var12 = Fonts.d[16];
      String var13 = "\ue936";
      String var14 = "Выберите тему";
      String var15 = "Выберите понравившуюся вам тему и нажмите на нее";
      float var16 = KbUtil.a(var9, var13);
      float var17 = KbUtil.a(var10);
      float var18 = Math.max(var16, var17);
      float var19 = this.C + 12.0F;
      float var20 = var9.a(var13);
      var9.a(var13, var7, var19 + (var18 - var16) / 2.0F, c, var2);
      var10.a(var14, var7 + var20 + 6.0F, var19 + (var18 - var17) / 2.0F, b, var2);
      String var21 = "\ue92b";
      this.F = var12.a(var21);
      this.G = KbUtil.a(var12, var21);
      this.D = var7 + var8 - this.F;
      this.E = var19 + (var18 - this.G) / 2.0F;
      boolean var22 = KbUtil.a(var5, var6, this.D - 2.0F, this.E - 2.0F, this.F + 4.0F, this.G + 4.0F);
      float var23 = this.x.a(var22 && this.w);
      if (var22 && this.w) {
         KbUtil.a(true);
      }

      Color var24 = KbUtil.a(c, b, var23);
      KbUtil.a(var2, this.D + this.F / 2.0F, this.E + this.G / 2.0F, this.G, var24);
      float var25 = var19 + var18 + 4.0F;
      float var26 = KbUtil.a(var2, var1, var11, var15, var7, var25, var8, 1.0F, c);
      float var27 = var18 + 4.0F + var26;
      float var28 = this.C + 12.0F + var27 + 12.0F;
      Theme var29 = MenuState.c();

      for (int var30 = 0; var30 < 6; var30++) {
         int var31 = var30 % 2;
         int var32 = var30 / 2;
         int var33 = Math.round(var7 + var31 * 116.5F);
         int var34 = Math.round(var28 + var32 * 27.5F);
         int var35 = Math.round(110.5F);
         int var36 = Math.round(21.5F);
         Theme var37 = u[var30];
         boolean var38 = this.w && KbUtil.a(var5, var6, var33, var34, var35, var36);
         float var39 = this.z[var30].a(var38);
         if (var38) {
            KbUtil.a(true);
         }

         this.H[var30][0] = var33;
         this.H[var30][1] = var34;
         this.H[var30][2] = var35;
         this.H[var30][3] = var36;
         Identifier var40 = MenuTextures.a(var37);
         if (var40 != null) {
            var1.a(var40, var33, var34, var35, var36, 8.0F, b, var2);
         }

         float var41 = KbUtil.a(0.9F, 0.6F, var39);
         var1.a(var33 - 0.5F, var34 - 0.5F, var35 + 1.0F, var36 + 1.0F, 8.0F, KbUtil.a(e, var41), var2);
         FontRenderer var42 = Fonts.b[16];
         float var43 = KbUtil.a(var42);
         var42.a(var37.b(), var33 + 6.0F, Math.round(var34 + (var36 - var43) / 2.0F), b, var2);
         float var44 = this.A[var30].a(var37 == var29);
         float var45 = Math.round(var33 + var35 - 6.0F - 8.0F);
         float var46 = Math.round(var34 + (var36 - 8.0F) / 2.0F);
         Color var47 = KbUtil.a(e, KbUtil.a(f, 0.2F), var44);
         Color var48 = KbUtil.a(g, f, var44);
         var1.a(var45, var46, 8.0F, 8.0F, 8.0F, var47, var2);
         float var49 = 1.5F;
         var1.a(var45 + var49, var46 + var49, 5.0F, 5.0F, 5.0F, var48, var2);
      }

      float var50 = 76.5F;
      float var51 = var28 + var50 + 12.0F;
      FontRenderer var52 = Fonts.a[12];
      String var53 = "Активная: ";
      String var54 = var29.b();
      float var55 = KbUtil.a(var52);
      float var56 = var51 + (16.0F - var55) / 2.0F;
      float var57 = var52.a(var53);
      var52.a(var53, var7, var56, c, var2);
      var52.a(var54, var7 + var57, var56, d, var2);
      FontRenderer var58 = Fonts.d[16];
      String var59 = "\ue934";
      String var60 = "Восстановить дефолт";
      float var61 = var58.a(var59);
      float var62 = var52.a(var60);
      this.K = var61 + 4.0F + var62;
      this.L = 16.0F;
      this.I = var7 + var8 - this.K;
      this.J = var51;
      boolean var63 = this.w && KbUtil.a(var5, var6, this.I, this.J, this.K, this.L);
      float var64 = this.y.a(var63);
      if (var63) {
         KbUtil.a(true);
      }

      Color var65 = KbUtil.a(c, d, var64);
      float var66 = KbUtil.a(var58, var59);
      var58.a(var59, this.I, var51 + (16.0F - var66) / 2.0F, var65, var2);
      var52.a(var60, this.I + var61 + 4.0F, var56, var65, var2);
   }

   @Compile
   public boolean a(int var1, int var2) {
      if (!this.w) {
         return false;
      }
      if (KbUtil.a(var1, var2, this.D - 2.0F, this.E - 2.0F, this.F + 4.0F, this.G + 4.0F)) {
         this.b();
         return true;
      }
      float[][] buttons = this.H;
      for (int index = 0; index < 6; index++) {
         float[] bounds = buttons[index];
         if (KbUtil.a(var1, var2, bounds[0], bounds[1], bounds[2], bounds[3])) {
            MenuState.a(u[index]);
            return true;
         }
      }
      if (KbUtil.a(var1, var2, this.I, this.J, this.K, this.L)) {
         MenuState.a(Theme.g);
      } else if (!KbUtil.a(var1, var2, this.B, this.C, 251.0F, 158.0F)) {
         this.b();
      }
      return true;
   }

   static {
      NativeMethodLookup.lookup(ThemeOverlay.class, 43);
   }
}
