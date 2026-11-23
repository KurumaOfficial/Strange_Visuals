package pulse.ui.clickgui.common.settings;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.stream.Collectors;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.core.settings.ModeSetting;
import pulse.utils.render.ColorUtils;
import pulse.utils.render.LayerManager;
import pulse.utils.input.MouseUtil;
import pulse.utils.animation.TextScrollAnimation;

@Environment(EnvType.CLIENT)
public class ModeSettingElement implements SettingElement {
   private static final Set<ModeSettingElement> b = Collections.newSetFromMap(new WeakHashMap<>());
   public static final float a = 25.0F;
   private static final float c = 8.0F;
   private static final float d = 17.0F;
   private static final float e = 6.0F;
   private static final float f = 20.0F;
   private static final float g = 7.5F;
   private static final float h = 6.0F;
   private static final float i = -2.0F;
   private static final float j = 7.5F;
   private static final float k = 6.0F;
   private static final float l = 1.5F;
   private static final float m = 15.0F;
   private static final Color n = ClickGuiColors.U;
   private final String o;
   private final String[] p;
   private final boolean q;
   private final ModeSetting r;
   private int s;
   private final Set<Integer> t;
   private boolean u = false;
   private final Animation v = new Animation();
   private final Animation w = new Animation();
   private final TextScrollAnimation x = new TextScrollAnimation();
   private final List<Animation> y = new ArrayList<>();
   private final List<Boolean> z = new ArrayList<>();
   private boolean A = false;
   private boolean B = false;
   private boolean C = false;
   private float D;
   private float E;
   private float F;
   private float G = 1.0F;
   private float H;
   private float I;
   private float J;
   private float K;

   public ModeSettingElement(ModeSetting var1) {
      this.r = var1;
      this.o = var1.l();
      this.p = var1.b();
      this.q = var1.d();
      this.s = var1.q();
      this.t = new HashSet<>(var1.f());
      this.q();
      b.add(this);
   }

   public ModeSettingElement(String var1, String[] var2, int var3) {
      this(var1, var2, var3, false);
   }

   public ModeSettingElement(String var1, String[] var2, int var3, boolean var4) {
      this.r = null;
      this.o = var1;
      this.p = var2;
      this.q = var4;
      this.s = Math.max(0, Math.min(var3, var2.length - 1));
      this.t = new HashSet<>();
      if (var4 && var3 >= 0 && var3 < var2.length) {
         this.t.add(var3);
      }

      this.q();
      b.add(this);
   }

   public ModeSettingElement(String var1, String[] var2, String var3) {
      this(var1, var2, var3, false);
   }

   public ModeSettingElement(String var1, String[] var2, String var3, boolean var4) {
      this.r = null;
      this.o = var1;
      this.p = var2;
      this.q = var4;
      this.s = 0;
      this.t = new HashSet<>();

      for (int var5 = 0; var5 < var2.length; var5++) {
         if (var2[var5].equals(var3)) {
            this.s = var5;
            if (var4) {
               this.t.add(var5);
            }
            break;
         }
      }

      this.q();
      b.add(this);
   }

   public ModeSettingElement(String var1, String[] var2, int[] var3) {
      this.r = null;
      this.o = var1;
      this.p = var2;
      this.q = true;
      this.s = var3.length > 0 ? var3[0] : 0;
      this.t = new HashSet<>();

      for (int var7 : var3) {
         if (var7 >= 0 && var7 < var2.length) {
            this.t.add(var7);
         }
      }

      this.q();
      b.add(this);
   }

   public ModeSettingElement(String var1, String[] var2, Set<String> var3) {
      this.r = null;
      this.o = var1;
      this.p = var2;
      this.q = true;
      this.s = 0;
      this.t = new HashSet<>();

      for (int var4 = 0; var4 < var2.length; var4++) {
         if (var3.contains(var2[var4])) {
            this.t.add(var4);
            if (this.t.size() == 1) {
               this.s = var4;
            }
         }
      }

      this.q();
      b.add(this);
   }

   private void q() {
      for (int var1 = 0; var1 < this.p.length; var1++) {
         this.y.add(new Animation());
         this.z.add(false);
      }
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
      return this.q;
   }

   public String f() {
      return this.p[this.s];
   }

   public int g() {
      return this.s;
   }

   public void a(int var1) {
      this.s = Math.max(0, Math.min(var1, this.p.length - 1));
      if (this.q) {
         this.t.clear();
         this.t.add(this.s);
      }

      if (this.r != null) {
         this.r.a(Integer.valueOf(this.s));
      }
   }

   public void a(String var1) {
      for (int var2 = 0; var2 < this.p.length; var2++) {
         if (this.p[var2].equals(var1)) {
            this.s = var2;
            if (this.q) {
               this.t.clear();
               this.t.add(var2);
            }

            if (this.r != null) {
               this.r.a(var1);
            }
            break;
         }
      }
   }

   public Set<Integer> h() {
      return (Set<Integer>)(this.q ? new HashSet<>(this.t) : Collections.singleton(this.s));
   }

   public Set<String> i() {
      return this.q ? this.t.stream().map(var1 -> this.p[var1]).collect(Collectors.toSet()) : Collections.singleton(this.p[this.s]);
   }

   public boolean b(int var1) {
      return this.q ? this.t.contains(var1) : var1 == this.s;
   }

   public void c(int var1) {
      if (this.q && var1 >= 0 && var1 < this.p.length) {
         if (this.t.contains(var1)) {
            this.t.remove(var1);
         } else {
            this.t.add(var1);
         }

         if (!this.t.isEmpty()) {
            this.s = this.t.iterator().next();
         }

         if (this.r != null) {
            this.r.b(var1);
         }
      }
   }

   public void a(Set<Integer> var1) {
      if (this.q) {
         this.t.clear();

         for (int var3 : var1) {
            if (var3 >= 0 && var3 < this.p.length) {
               this.t.add(var3);
            }
         }

         if (!this.t.isEmpty()) {
            this.s = this.t.iterator().next();
         }

         if (this.r != null) {
            this.r.a(var1);
         }
      }
   }

   public void b(Set<String> var1) {
      if (this.q) {
         this.t.clear();

         for (int var2 = 0; var2 < this.p.length; var2++) {
            if (var1.contains(this.p[var2])) {
               this.t.add(var2);
            }
         }

         if (!this.t.isEmpty()) {
            this.s = this.t.iterator().next();
         }
      }
   }

   public String[] k() {
      return this.p;
   }

   public boolean m() {
      return this.u;
   }

   public float n() {
      if (!this.u && this.v.j() < 0.010000000033746804) {
         return 0.0F;
      } else {
         float var1 = (float)this.v.j();
         return this.I + this.K * var1;
      }
   }

   public boolean o() {
      return this.u || this.v.j() > 0.010000000033746804;
   }

   private String r() {
      if (this.q) {
         if (this.t.isEmpty()) {
            return "-";
         } else {
            ArrayList<Integer> var1 = new ArrayList<>(this.t);
            Collections.sort(var1);
            StringBuilder var2 = new StringBuilder();

            for (int var3 = 0; var3 < var1.size(); var3++) {
               if (var3 > 0) {
                  var2.append(", ");
               }

               var2.append(this.p[var1.get(var3)]);
            }

            return var2.toString();
         }
      } else {
         return this.p[this.s];
      }
   }

   @Override
   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9) {
      FontRenderer var10 = Fonts.a[14];
      float var11 = 25.0F * var9;
      float var12 = 8.0F * var9;
      this.G = var9;
      boolean var13 = MouseUtil.a(var3, var4, var5, var11, (double)var6, (double)var7);
      this.x.a(var13);
      if (this.u != this.B) {
         this.v.a(this.u ? 1.0 : 0.0, this.u ? 0.20000000038711302 : 0.1500000354368846, Easings.h);
         if (this.u) {
            this.C = true;
         }

         this.B = this.u;
      }

      this.v.a();
      this.w.a();
      int var14 = (int)(255.0F * var8);
      float var15 = 0.0F;

      for (String var19 : this.p) {
         var15 = Math.max(var15, var10.a(var19));
      }

      float var45 = 6.0F * var9;
      float var46 = 20.0F * var9;
      float var47 = 6.0F * var9;
      float var48 = 17.0F * var9;
      float var20 = 7.5F * var9;
      float var21 = var15 * var9 + var46 + var47;
      float var22 = var21 + var45 * 2.0F;
      float var23 = var3 + var5 - var12 - var22 + 1.0F;
      float var24 = var23 - (var3 + var12) - 4.0F * var9;
      float var25 = var4 + var11 / 2.0F - var10.b(this.o) * var9 / 4.0F - 1.0F;
      this.x.a(var1, var2, var10, this.o, var3 + var12, var25, var24, var9, ClickGuiColors.a, var8);
      String var26 = this.r();
      float var27 = var4 + var11 / 2.0F - var48 / 2.0F - 1.0F;
      this.D = var23;
      this.E = var27;
      this.F = var22;
      boolean var28 = MouseUtil.a(var23, var27, var22, var48, (double)var6, (double)var7);
      if (var28 != this.A) {
         this.w.a(var28 ? 1.0 : 0.0, 0.1500000354368846, Easings.h);
         this.A = var28;
      }

      float var29 = (float)this.v.j();
      Color var30 = this.a(ClickGuiColors.e, var8);
      Color var31 = this.a(ClickGuiColors.f, var8);
      Color var32 = this.a(ClickGuiColors.w, var8);
      float var34 = var20 * (1.0F - var29);
      var2.a(var23 - 0.5F * var9, var27 - 0.5F * var9, var22 + var9, var48 + var9, var20, var20, var34, var34, var32, var32, var32, var32, var1);
      var2.a(var23, var27, var22, var48, var20, var20, var34, var34, var30, var30, var31, var31, var1);
      float var35 = var23 + var45;
      float var36 = var27 + var48 / 2.0F - var10.b(var26) * var9 / 4.0F - 1.0F;
      float var37 = var23 + var22 - var45 - var47;
      float var38 = var37 - var35 - 4.0F * var9;
      float var39 = 15.0F * var9;
      var2.a().a(var35, var27, var38, var48, var1);
      Color var40 = ClickGuiColors.a(ClickGuiColors.aa, var14);
      var1.push();
      var1.translate(var35, var36, 0.0F);
      var1.scale(var9, var9, 1.0F);
      var1.translate(-var35, -var36, 0.0F);
      var10.a(var26, var35, var36, var40, var1);
      var1.pop();
      float var41 = var10.a(var26) * var9;
      if (var41 > var38 - var39) {
         float var42 = var35 + var38 - var39;
         Color var43 = ClickGuiColors.a(ClickGuiColors.e, 0);
         Color var44 = this.a(ClickGuiColors.e, var8);
         var2.a(var42, var27, var39, var48, 0.0F, var43, var44, var43, var44, var1);
      }

      var2.a().a(var1);
      float var49 = var27 + var48 / 2.0F;
      float var50 = 1.5F * var9;
      this.a(var2, var37, var49, var47, var50, var29, var14, var1);
      if (var28) {
         MouseUtil.g();
      }
   }

   private void a(Render var1, float var2, float var3, float var4, float var5, float var6, int var7, MatrixStack var8) {
      Color var9 = ClickGuiColors.a(ClickGuiColors.aa, var7);
      float var10 = var4 / 2.0F;
      var1.a(var2, var3 - var5 / 2.0F, var10 + 0.5F * this.G, var5, var9, var8);
      var1.a(var2 + var10 - 0.5F * this.G, var3 - var5 / 2.0F, var10 + 0.5F * this.G, var5, var9, var8);
   }

   @Override
   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, int var7, int var8, float var9, float var10) {
      if (this.u || !(this.v.j() < 0.010000000033746804)) {
         this.v.a();
         float var11 = (float)this.v.j();
         if (!(var11 < 0.01F)) {
            FontRenderer var12 = Fonts.a[14];
            float var13 = 6.0F * this.G;
            float var14 = -2.0F * this.G;
            float var15 = 7.5F * this.G;
            float var16 = var12.b(this.p[0]) * this.G;
            float var17 = this.p.length * var16 + (this.p.length - 1) * var14;
            float var18 = var17 + var13 * 2.0F - 8.0F;
            float var19 = this.F;
            float var20 = this.D;
            float var21 = this.E + 17.0F * this.G;
            this.H = var20;
            this.I = var21;
            this.J = var19;
            this.K = var18;
            if (this.C) {
               this.s();
               this.C = false;
            }

            float var22 = var18 * var11;
            if (this.u && var11 > 0.5F) {
               LayerManager.a().a(LayerManager.Layer.g, var20, var21, var19, var22);
            }

            Color var23 = this.a(ClickGuiColors.e, var9 * var11);
            Color var24 = this.a(ClickGuiColors.f, var9 * var11);
            Color var25 = this.a(ClickGuiColors.w, var9 * var11);
            var2.a(
               var20 - 0.5F * this.G,
               var21 - 0.5F * this.G,
               var19 + this.G,
               var22 + this.G,
               0.0F,
               0.0F,
               var15 * var11,
               var15 * var11,
               var25,
               var25,
               var25,
               var25,
               var1
            );
            var2.a(var20, var21, var19, var22, 0.0F, 0.0F, var15 * var11, var15 * var11, var23, var23, var24, var24, var1);
            if (var11 > 0.3F) {
               float var26 = Math.min(1.0F, (var11 - 0.3F) / 0.7F);
               int var27 = (int)(255.0F * var9 * var26);
               float var28 = var21 + var13 * var11;
               float var29 = var16 + var14;
               float var30 = var21 + var13 * var11;
               float var31 = var8 - var30;
               int var32 = var29 > 0.0F ? (int)(var31 / var29) : -1;
               boolean var33 = false;
               if (var32 >= 0 && var32 < this.p.length) {
                  float var34 = var30 + var32 * var29;
                  float var35 = var8 - var34;
                  var33 = var35 >= 0.0F && var35 < var16;
               }

               boolean var42 = var7 >= var20 && var7 <= var20 + var19;

               for (int var43 = 0; var43 < this.p.length && !(var28 > var21 + var22); var43++) {
                  boolean var36 = this.b(var43);
                  boolean var37 = var42 && var33 && var43 == var32 && var11 > 0.8F && this.u;
                  if (var37 != this.z.get(var43)) {
                     this.y.get(var43).a(var37 ? 1.0 : 0.0, 0.11999995763211502, Easings.h);
                     this.z.set(var43, var37);
                  }

                  this.y.get(var43).a();
                  float var38 = (float)this.y.get(var43).j();
                  Color var39;
                  if (var36) {
                     var39 = ClickGuiColors.a(ClickGuiColors.aa, var27);
                  } else {
                     Color var40 = ColorUtils.a(ClickGuiColors.b, n, var38);
                     var39 = ClickGuiColors.a(var40, var27);
                  }

                  float var44 = var20 + var13;
                  var1.push();
                  var1.translate(var44, var28, 0.0F);
                  var1.scale(this.G, this.G, 1.0F);
                  var1.translate(-var44, -var28, 0.0F);
                  var12.a(this.p[var43], var44, var28, var39, var1);
                  var1.pop();
                  if (var37 && this.u) {
                     MouseUtil.g();
                  }

                  var28 += var16 + var14;
               }
            }
         }
      }
   }

   @Override
   public boolean j() {
      return this.u || this.v.j() > 0.010000000033746804;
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
      float var3 = 17.0F * this.G;
      boolean var4 = MouseUtil.a(this.D, this.E, this.F, var3, (double)var1, (double)var2);
      if (var4) {
         this.u = !this.u;
         return true;
      } else if (this.u && this.v.j() > 0.5) {
         FontRenderer var5 = Fonts.a[14];
         float var6 = (float)this.v.j();
         float var7 = 6.0F * this.G;
         float var8 = -2.0F * this.G;
         float var9 = var5.b(this.p[0]) * this.G;
         float var10 = this.E + 17.0F * this.G;
         float var11 = this.K * var6;
         float var12 = var9 + var8;
         float var13 = var10 + var7 * var6;
         float var14 = var2 - var13;
         int var15 = var12 > 0.0F ? (int)(var14 / var12) : -1;
         boolean var16 = false;
         if (var15 >= 0 && var15 < this.p.length) {
            float var17 = var13 + var15 * var12;
            float var18 = var2 - var17;
            var16 = var18 >= 0.0F && var18 < var9;
         }

         boolean var19 = var1 >= this.H && var1 <= this.H + this.J;
         if (var19 && var16 && var15 >= 0 && var15 < this.p.length) {
            if (this.q) {
               this.c(var15);
            } else {
               if (var15 != this.s) {
                  this.s = var15;
                  if (this.r != null) {
                     this.r.a(Integer.valueOf(var15));
                  }
               }

               this.u = false;
            }

            return true;
         } else {
            boolean var20 = MouseUtil.a(this.H, this.I, this.J, this.K, (double)var1, (double)var2);
            if (!var20) {
               this.u = false;
            }

            return true;
         }
      } else {
         return false;
      }
   }

   @Override
   public boolean l() {
      return this.u || this.v.j() > 0.10000000303862469;
   }

   public void p() {
      if (this.u) {
         this.u = false;
      }
   }

   public boolean b(int var1, int var2) {
      float var3 = 17.0F * this.G;
      boolean var4 = MouseUtil.a(this.D, this.E, this.F, var3, (double)var1, (double)var2);
      if (!this.u && !(this.v.j() > 0.10000000303862469)) {
         return var4;
      } else {
         boolean var5 = MouseUtil.a(this.H, this.I, this.J, this.K, (double)var1, (double)var2);
         return var4 || var5;
      }
   }

   public boolean c(int var1, int var2) {
      if (!this.u && this.v.j() < 0.10000000303862469) {
         return false;
      } else {
         float var3 = (float)this.v.j();
         float var4 = this.K * var3;
         return MouseUtil.a(this.H, this.I, this.J, var4, (double)var1, (double)var2);
      }
   }

   private boolean a(ModeSettingElement var1) {
      if (var1 != this && var1.u && !(var1.v.j() < 0.10000000303862469)) {
         float var2 = this.I;
         float var3 = this.I + this.K;
         float var4 = this.H;
         float var5 = this.H + this.J;
         float var6 = var1.I;
         float var7 = var1.I + var1.K;
         float var8 = var1.H;
         float var9 = var1.H + var1.J;
         boolean var10 = var4 < var9 && var5 > var8;
         boolean var11 = var2 < var7 && var3 > var6;
         return var10 && var11;
      } else {
         return false;
      }
   }

   private void s() {
      for (ModeSettingElement var2 : b) {
         if (var2 != this && var2.u && this.a(var2)) {
            var2.u = false;
         }
      }
   }

   private Color a(Color var1, float var2) {
      return new Color(var1.getRed(), var1.getGreen(), var1.getBlue(), Math.max(0, Math.min(255, (int)(var1.getAlpha() * var2))));
   }

   @Override
   public boolean d() {
      return this.r == null || this.r.r();
   }
}
