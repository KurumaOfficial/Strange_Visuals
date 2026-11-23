package pulse.ui.clickgui.common.settings;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.core.settings.FolderSetting;
import pulse.utils.render.ColorUtils;
import pulse.utils.render.LayerManager;
import pulse.utils.input.MouseUtil;
import pulse.utils.animation.TextScrollAnimation;

@Environment(EnvType.CLIENT)
public class FolderSettingElement implements SettingElement {
   public static final float a = 25.0F;
   private static final float b = 8.0F;
   private static final float c = 17.0F;
   private static final float d = 6.0F;
   private static final float e = 8.0F;
   private static final float f = 7.5F;
   private static final float g = 6.0F;
   private static final float h = -2.0F;
   private static final float i = 7.5F;
   private static final float j = 6.0F;
   private static final float k = 1.5F;
   private static final float l = 60.0F;
   private static final String m = "Открыть папку";
   private final FolderSetting n;
   private final String o;
   private boolean p = false;
   private final Animation q = new Animation();
   private final Animation r = new Animation();
   private final TextScrollAnimation s = new TextScrollAnimation();
   private final List<Animation> t = new ArrayList<>();
   private final List<Boolean> u = new ArrayList<>();
   private boolean v = false;
   private boolean w = false;
   private List<String> x = new ArrayList<>();
   private float y;
   private float z;
   private float A;
   private float B = 1.0F;
   private float C;
   private float D;
   private float E;
   private float F;

   public FolderSettingElement(FolderSetting var1) {
      this.n = var1;
      this.o = var1.l();
   }

   @Override
   public String a() {
      return this.o;
   }

   @Override
   public float b() {
      return 25.0F;
   }

   public boolean e() {
      return this.p;
   }

   public boolean f() {
      return this.p || this.q.j() > 0.010000000582541689;
   }

   public float g() {
      if (!this.f()) {
         return 0.0F;
      } else {
         float var1 = (float)this.q.j();
         return this.D + this.F * var1;
      }
   }

   public void h() {
      if (this.p) {
         this.p = false;
      }
   }

   public boolean b(int var1, int var2) {
      if (!this.p && this.q.j() < 0.10000000310053139) {
         return false;
      } else {
         float var3 = (float)this.q.j();
         float var4 = this.F * var3;
         return MouseUtil.a(this.C, this.D, this.E, var4, (double)var1, (double)var2);
      }
   }

   public boolean c(int var1, int var2) {
      float var3 = 17.0F * this.B;
      boolean var4 = MouseUtil.a(this.y, this.z, this.A, var3, (double)var1, (double)var2);
      if (!this.p && !(this.q.j() > 0.10000000310053139)) {
         return var4;
      } else {
         boolean var5 = MouseUtil.a(this.C, this.D, this.E, this.F, (double)var1, (double)var2);
         return var4 || var5;
      }
   }

   @Override
   public boolean j() {
      return this.f();
   }

   @Override
   public boolean l() {
      return this.p || this.q.j() > 0.10000000310053139;
   }

   private List<String> i() {
      ArrayList var1 = new ArrayList<>(this.x);
      var1.add("Открыть папку");
      return var1;
   }

   private boolean a(int var1) {
      return var1 == this.x.size();
   }

   private void b(int var1) {
      while (this.t.size() < var1) {
         this.t.add(new Animation());
         this.u.add(false);
      }

      while (this.t.size() > var1) {
         this.t.remove(this.t.size() - 1);
         this.u.remove(this.u.size() - 1);
      }
   }

   private String a(FontRenderer var1, String var2, float var3) {
      if (var1.a(var2) <= var3) {
         return var2;
      } else {
         StringBuilder var4 = new StringBuilder(var2);

         while (var4.length() > 1 && var1.a(var4 + "...") > var3) {
            var4.deleteCharAt(var4.length() - 1);
         }

         return var4 + "...";
      }
   }

   private String a(FontRenderer var1) {
      String var2 = this.n.g();
      return var2 == null ? "-" : this.a(var1, var2, 60.0F);
   }

   @Override
   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9) {
      FontRenderer var10 = Fonts.a[14];
      float var11 = 25.0F * var9;
      float var12 = 8.0F * var9;
      this.B = var9;
      this.x = this.n.e();
      this.b(this.x.size() + 1);
      boolean var13 = MouseUtil.a(var3, var4, var5, var11, (double)var6, (double)var7);
      this.s.a(var13);
      if (this.p != this.w) {
         this.q.a(this.p ? 1.0 : 0.0, this.p ? 0.20000000747662233 : 0.15000000000370914, Easings.h);
         this.w = this.p;
      }

      this.q.a();
      this.r.a();
      int var14 = (int)(255.0F * var8);
      float var15 = 0.0F;

      for (String var17 : this.i()) {
         var15 = Math.max(var15, Math.min(var10.a(var17), 60.0F));
      }

      var15 = Math.max(var15, var10.a(this.a(var10)));
      float var42 = 6.0F * var9;
      float var43 = 8.0F * var9;
      float var18 = 6.0F * var9;
      float var19 = 17.0F * var9;
      float var20 = 7.5F * var9;
      float var21 = var15 * var9 + var43 + var18;
      float var22 = var21 + var42 * 2.0F;
      float var23 = var3 + var5 - var12 - var22 + 1.0F;
      float var24 = var23 - (var3 + var12) - 4.0F * var9;
      float var25 = var4 + var11 / 2.0F - var10.b(this.o) * var9 / 4.0F - 1.0F;
      this.s.a(var1, var2, var10, this.o, var3 + var12, var25, var24, var9, ClickGuiColors.a, var8);
      String var26 = this.a(var10);
      float var27 = var4 + var11 / 2.0F - var19 / 2.0F - 1.0F;
      this.y = var23;
      this.z = var27;
      this.A = var22;
      boolean var28 = MouseUtil.a(var23, var27, var22, var19, (double)var6, (double)var7);
      if (var28 != this.v) {
         this.r.a(var28 ? 1.0 : 0.0, 0.15000000000370914, Easings.h);
         this.v = var28;
      }

      float var29 = (float)this.q.j();
      Color var30 = this.a(ClickGuiColors.e, var8);
      Color var31 = this.a(ClickGuiColors.f, var8);
      Color var32 = this.a(ClickGuiColors.w, var8);
      float var34 = var20 * (1.0F - var29);
      var2.a(var23 - 0.5F * var9, var27 - 0.5F * var9, var22 + var9, var19 + var9, var20, var20, var34, var34, var32, var32, var32, var32, var1);
      var2.a(var23, var27, var22, var19, var20, var20, var34, var34, var30, var30, var31, var31, var1);
      float var35 = var23 + var42;
      float var36 = var27 + var19 / 2.0F - var10.b(var26) * var9 / 4.0F - 1.0F;
      Color var37 = ClickGuiColors.a(ClickGuiColors.aa, var14);
      var1.push();
      var1.translate(var35, var36, 0.0F);
      var1.scale(var9, var9, 1.0F);
      var1.translate(-var35, -var36, 0.0F);
      var10.a(var26, var35, var36, var37, var1);
      var1.pop();
      float var38 = var23 + var22 - var42 - var18;
      float var39 = var27 + var19 / 2.0F;
      float var40 = 1.5F * var9;
      this.a(var2, var38, var39, var18, var40, var29, var14, var1);
      if (var28) {
         MouseUtil.g();
      }
   }

   private void a(Render var1, float var2, float var3, float var4, float var5, float var6, int var7, MatrixStack var8) {
      Color var9 = ClickGuiColors.a(ClickGuiColors.aa, var7);
      float var10 = var4 / 2.0F;
      var1.a(var2, var3 - var5 / 2.0F, var10 + 0.5F * this.B, var5, var9, var8);
      var1.a(var2 + var10 - 0.5F * this.B, var3 - var5 / 2.0F, var10 + 0.5F * this.B, var5, var9, var8);
   }

   @Override
   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, int var7, int var8, float var9, float var10) {
      if (this.p || !(this.q.j() < 0.010000000582541689)) {
         this.q.a();
         float var11 = (float)this.q.j();
         if (!(var11 < 0.01F)) {
            FontRenderer var12 = Fonts.a[14];
            List var13 = this.i();
            this.b(var13.size());
            float var14 = 6.0F * this.B;
            float var15 = -2.0F * this.B;
            float var16 = 7.5F * this.B;
            float var17 = var12.b((String)var13.get(0)) * this.B;
            float var18 = var13.size() * var17 + (var13.size() - 1) * var15;
            float var19 = var18 + var14 * 2.0F - 8.0F;
            float var20 = this.A;
            float var21 = this.y;
            float var22 = this.z + 17.0F * this.B;
            this.C = var21;
            this.D = var22;
            this.E = var20;
            this.F = var19;
            float var23 = var19 * var11;
            if (this.p && var11 > 0.5F) {
               LayerManager.a().a(LayerManager.Layer.g, var21, var22, var20, var23);
            }

            Color var24 = this.a(ClickGuiColors.e, var9 * var11);
            Color var25 = this.a(ClickGuiColors.f, var9 * var11);
            Color var26 = this.a(ClickGuiColors.w, var9 * var11);
            var2.a(
               var21 - 0.5F * this.B,
               var22 - 0.5F * this.B,
               var20 + this.B,
               var23 + this.B,
               0.0F,
               0.0F,
               var16 * var11,
               var16 * var11,
               var26,
               var26,
               var26,
               var26,
               var1
            );
            var2.a(var21, var22, var20, var23, 0.0F, 0.0F, var16 * var11, var16 * var11, var24, var24, var25, var25, var1);
            if (var11 > 0.3F) {
               float var27 = Math.min(1.0F, (var11 - 0.3F) / 0.7F);
               int var28 = (int)(255.0F * var9 * var27);
               float var29 = var22 + var14 * var11;
               float var30 = var17 + var15;
               float var31 = var22 + var14 * var11;
               float var32 = var8 - var31;
               int var33 = var30 > 0.0F ? (int)(var32 / var30) : -1;
               boolean var34 = false;
               if (var33 >= 0 && var33 < var13.size()) {
                  float var35 = var31 + var33 * var30;
                  float var36 = var8 - var35;
                  var34 = var36 >= 0.0F && var36 < var17;
               }

               boolean var46 = var7 >= var21 && var7 <= var21 + var20;
               String var47 = this.n.g();

               for (int var37 = 0; var37 < var13.size() && !(var29 > var22 + var23); var37++) {
                  boolean var38 = this.a(var37);
                  boolean var39 = !var38 && ((String)var13.get(var37)).equals(var47);
                  boolean var40 = var46 && var34 && var37 == var33 && var11 > 0.8F && this.p;
                  if (var40 != this.u.get(var37)) {
                     this.t.get(var37).a(var40 ? 1.0 : 0.0, 0.1200000002330689, Easings.h);
                     this.u.set(var37, var40);
                  }

                  this.t.get(var37).a();
                  float var41 = (float)this.t.get(var37).j();
                  Color var42;
                  if (var38) {
                     Color var43 = ColorUtils.a(ClickGuiColors.y, ClickGuiColors.aa, var41);
                     var42 = ClickGuiColors.a(var43, var28);
                  } else if (var39) {
                     var42 = ClickGuiColors.a(ClickGuiColors.aa, var28);
                  } else {
                     Color var48 = ColorUtils.a(ClickGuiColors.b, ClickGuiColors.U, var41);
                     var42 = ClickGuiColors.a(var48, var28);
                  }

                  String var49 = this.a(var12, (String)var13.get(var37), 60.0F);
                  float var44 = var21 + var14;
                  var1.push();
                  var1.translate(var44, var29, 0.0F);
                  var1.scale(this.B, this.B, 1.0F);
                  var1.translate(-var44, -var29, 0.0F);
                  var12.a(var49, var44, var29, var42, var1);
                  var1.pop();
                  if (var40 && this.p) {
                     MouseUtil.g();
                  }

                  var29 += var17 + var15;
               }
            }
         }
      }
   }

   @Override
   public boolean a(float var1, float var2, float var3, int var4, int var5) {
      return this.d(var4, var5);
   }

   @Override
   public boolean b(float var1, float var2, float var3, int var4, int var5) {
      return this.d(var4, var5);
   }

   private boolean d(int var1, int var2) {
      float var3 = 17.0F * this.B;
      boolean var4 = MouseUtil.a(this.y, this.z, this.A, var3, (double)var1, (double)var2);
      if (var4) {
         this.p = !this.p;
         return true;
      } else if (this.p && this.q.j() > 0.5) {
         FontRenderer var5 = Fonts.a[14];
         List var6 = this.i();
         float var7 = (float)this.q.j();
         float var8 = 6.0F * this.B;
         float var9 = -2.0F * this.B;
         float var10 = var5.b((String)var6.get(0)) * this.B;
         float var11 = this.z + 17.0F * this.B;
         float var12 = var10 + var9;
         float var13 = var11 + var8 * var7;
         float var14 = var2 - var13;
         int var15 = var12 > 0.0F ? (int)(var14 / var12) : -1;
         boolean var16 = false;
         if (var15 >= 0 && var15 < var6.size()) {
            float var17 = var13 + var15 * var12;
            float var18 = var2 - var17;
            var16 = var18 >= 0.0F && var18 < var10;
         }

         boolean var19 = var1 >= this.C && var1 <= this.C + this.E;
         if (var19 && var16 && var15 >= 0 && var15 < var6.size()) {
            if (this.a(var15)) {
               this.n.c();
            } else {
               this.n.a((String)var6.get(var15));
            }

            this.p = false;
            return true;
         } else {
            boolean var20 = MouseUtil.a(this.C, this.D, this.E, this.F, (double)var1, (double)var2);
            if (!var20) {
               this.p = false;
            }

            return true;
         }
      } else {
         return false;
      }
   }

   private Color a(Color var1, float var2) {
      return new Color(var1.getRed(), var1.getGreen(), var1.getBlue(), Math.max(0, Math.min(255, (int)(var1.getAlpha() * var2))));
   }

   @Override
   public boolean d() {
      return this.n == null || this.n.r();
   }
}
