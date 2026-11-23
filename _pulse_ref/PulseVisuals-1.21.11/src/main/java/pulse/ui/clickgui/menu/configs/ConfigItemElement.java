package pulse.ui.clickgui.menu.configs;

import aethereal.NativeMethodLookup;
import aethereal.api.Compile;
import java.awt.Color;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.ui.clickgui.common.OverlayElement;
import pulse.core.api.IMinecraft;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;

@Environment(EnvType.CLIENT)
public class ConfigItemElement {
   public static final float a = 36.5F;
   private static final float b = 9.5F;
   private static final float c = 11.0F;
   private static final float d = 9.0F;
   private static final float e = 19.5F;
   private static final float f = 6.5F;
   private static final float g = 6.0F;
   private static final float h = 3.0F;
   private static final float i = 5.0F;
   private static final Color j = new Color(13, 13, 17);
   private static final Color k = new Color(17, 17, 23);
   private static final Color l = new Color(18, 18, 23);
   private static final Color m = new Color(19, 19, 25);
   private static final Color n = new Color(26, 26, 46);
   private static final Color o = new Color(18, 18, 33);
   private static final Color p = new Color(36, 36, 66);
   private static final Color q = new Color(18, 18, 33);
   private static final Color r = new Color(20, 20, 27);
   private static final Color s = new Color(24, 24, 32);
   private static final Color t = new Color(36, 36, 60);
   private static final Color u = new Color(26, 26, 45);
   private static final Color v = new Color(30, 25, 15);
   private static final Color w = new Color(25, 20, 12);
   private static final Color x = new Color(80, 65, 30);
   private static final Color y = new Color(55, 45, 20);
   private static final Color z = new Color(40, 33, 18);
   private static final Color A = new Color(35, 28, 15);
   private static final Color B = new Color(255, 200, 80);
   private static final long C = 400L;
   private final ConfigEntry D;
   private final Animation E = new Animation();
   private final Animation F = new Animation();
   private final Animation G = new Animation();
   private final Animation H = new Animation();
   private boolean I = false;
   private boolean J = false;
   private boolean K = false;
   private boolean L = false;
   private Consumer<ConfigEntry> M;
   private Consumer<ConfigEntry> N;
   private Consumer<ConfigEntry> O;
   private BiConsumer<ConfigEntry, Float[]> P;
   private BiConsumer<String, String> Q;
   private long R = 0L;
   private float S;
   private float T;
   private float U;
   private boolean V = false;
   private String W = "";
   private String X = "";
   private int Y = 0;
   private int Z = -1;
   private int aa = -1;
   private final Animation ab = new Animation();
   private boolean ac = true;
   private static final String ad = "\\/:*?\"<>| ";

   public ConfigItemElement(ConfigEntry var1) {
      this.D = var1;
   }

   public ConfigEntry a() {
      return this.D;
   }

   public void a(Consumer<ConfigEntry> var1) {
      this.M = var1;
   }

   public void b(Consumer<ConfigEntry> var1) {
      this.N = var1;
   }

   public void c(Consumer<ConfigEntry> var1) {
      this.O = var1;
   }

   public void a(BiConsumer<ConfigEntry, Float[]> var1) {
      this.P = var1;
   }

   public void b(BiConsumer<String, String> var1) {
      this.Q = var1;
   }

   public void b() {
      this.V = true;
      this.X = this.D.a();
      this.W = this.D.a();
      this.Y = this.W.length();
      this.Z = -1;
      this.aa = -1;
      this.ab.d(1.0);
      this.ac = false;
      this.ab.a(0.3000001508753101, 0.5, Easings.i);
   }

   public String c() {
      return this.X;
   }

   public void a(boolean var1) {
      if (this.V) {
         this.V = false;
         if (var1) {
            String var2 = this.W.trim();
            if (!var2.isEmpty() && !var2.equals(this.X)) {
               String var3 = this.X;
               this.D.a(var2);
               if (this.Q != null) {
                  this.Q.accept(var3, var2);
               }
            }
         }
      }
   }

   public boolean d() {
      return this.V;
   }

   private boolean a(char var1) {
      return "\\/:*?\"<>| ".indexOf(var1) == -1 && !Character.isISOControl(var1);
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8) {
      this.S = var3;
      this.T = var4;
      this.U = var5;
      this.E.a();
      this.F.a();
      this.G.a();
      this.H.a();
      int var9 = (int)(255.0F * var8);
      boolean var10 = OverlayElement.a().b();
      boolean var11 = this.D.e();
      boolean var12 = this.D.f();
      if (!var12 && var11 != this.J) {
         this.F.a(var11 ? 1.0 : 0.0, 0.2000000358937863, Easings.h);
         this.J = var11;
      }

      float var13 = (float)this.E.j();
      float var14 = var12 ? 0.0F : (float)this.F.j();
      if (var12) {
         float var15 = var3 + var5 - 11.0F - 19.5F;
         float var16 = var4 + 8.5F;
         boolean var17 = !var10 && MouseUtil.a(var15, var16, 19.5F, 19.5F, (double)var6, (double)var7);
         boolean var18 = !var10 && MouseUtil.a(var3, var4, var5, 36.5F, (double)var6, (double)var7);
         boolean var19 = var18 && !var17;
         this.a(this.E, var19, this.I, var10);
         this.I = !var10 && var19;
         this.a(this.H, var17, this.L, var10);
         this.L = !var10 && var17;
         this.a(var1, var2, var3, var4, var5, var9, var13, var14);
         this.a(var1, var2, var3, var4, var6, var7, var9, var8);
         this.a(var1, var2, var15, var16, var9);
         if (var17 && !var10) {
            MouseUtil.g();
         }
      } else {
         float var22 = var3 + var5 - 11.0F - 19.5F;
         float var23 = var22 - 6.0F - 19.5F;
         float var24 = var4 + 8.5F;
         boolean var25 = !var10 && MouseUtil.a(var23, var24, 19.5F, 19.5F, (double)var6, (double)var7);
         boolean var26 = !var10 && MouseUtil.a(var22, var24, 19.5F, 19.5F, (double)var6, (double)var7);
         boolean var20 = !var10 && MouseUtil.a(var3, var4, var5, 36.5F, (double)var6, (double)var7);
         boolean var21 = var20 && !var25 && !var26;
         this.a(this.E, var21, this.I, var10);
         this.I = !var10 && var21;
         this.a(this.G, var25, this.K, var10);
         this.K = !var10 && var25;
         this.a(this.H, var26, this.L, var10);
         this.L = !var10 && var26;
         this.a(var1, var2, var3, var4, var5, var9, var13, var14);
         this.a(var1, var2, var3, var4, var6, var7, var9, var8);
         this.a(var1, var2, var23, var22, var24, var9, var14);
         if ((var25 || var26) && !var10) {
            MouseUtil.g();
         }
      }
   }

   private void a(Animation var1, boolean var2, boolean var3, boolean var4) {
      if (var4 && var3) {
         var1.a(0.0, 0.150000004936056, Easings.h);
      } else if (!var4 && var2 != var3) {
         var1.a(var2 ? 1.0 : 0.0, 0.150000004936056, Easings.h);
      }
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, float var7, float var8) {
      Color var9;
      Color var10;
      Color var11;
      Color var12;
      if (this.D.f()) {
         var9 = ClickGuiColors.a(x, var6);
         var10 = ClickGuiColors.a(y, var6);
         var11 = ClickGuiColors.a(ColorUtils.a(v, z, var7), var6);
         var12 = ClickGuiColors.a(ColorUtils.a(w, A, var7), var6);
      } else {
         Color var13 = l;
         Color var14 = m;
         Color var15 = p;
         Color var16 = q;
         var9 = ClickGuiColors.a(ColorUtils.a(var13, var15, var8), var6);
         var10 = ClickGuiColors.a(ColorUtils.a(var14, var16, var8), var6);
         Color var17 = ColorUtils.a(j, r, var7);
         Color var18 = ColorUtils.a(k, s, var7);
         Color var19 = ColorUtils.a(n, t, var7);
         Color var20 = ColorUtils.a(o, u, var7);
         var11 = ClickGuiColors.a(ColorUtils.a(var17, var19, var8), var6);
         var12 = ClickGuiColors.a(ColorUtils.a(var18, var20, var8), var6);
      }

      var2.a(var3 - 0.5F, var4 - 0.5F, var5 + 1.0F, 37.5F, 9.5F, var9, var9, var10, var10, var1);
      var2.a(var3, var4, var5, 36.5F, 9.5F, var11, var11, var12, var12, var1);
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6, int var7, float var8) {
      FontRenderer var9 = Fonts.a[12];
      FontRenderer var10 = Fonts.b[15];
      FontRenderer var11 = Fonts.b[15];
      float var12 = var3 + 11.0F;
      float var13 = var4 + 9.0F;
      float var14 = var13 + var9.b("A") - 6.0F;
      Color var15 = ClickGuiColors.a(ClickGuiColors.b, var7);
      Color var16 = ClickGuiColors.a(ClickGuiColors.a, var7);
      Color var17 = ClickGuiColors.a(ClickGuiColors.b, var7);
      var9.a(this.D.d(), var12, var13, var15, var1);
      if (this.V) {
         this.ab.a();
         if (this.ab.d()) {
            this.ac = !this.ac;
            this.ab.a(this.ac ? 1.0 : 0.3000001508753101, 0.5, Easings.i);
         }

         float var18 = var10.a(this.W);
         float var19 = var10.b("A");
         if (this.i()) {
            int var20 = Math.min(this.Z, this.aa);
            int var21 = Math.max(this.Z, this.aa);
            String var22 = this.W.substring(0, var20);
            String var23 = this.W.substring(var20, var21);
            float var24 = var12 + var10.a(var22);
            float var25 = var10.a(var23);
            Color var26 = ClickGuiColors.a(new Color(ClickGuiColors.y.getRed(), ClickGuiColors.y.getGreen(), ClickGuiColors.y.getBlue(), 80), var7);
            var2.a(var24, var14, var25, var19 - 8.0F, 2.0F, var26, var1);
         }

         var10.a(this.W, var12, var14, var16, var1);
         if (!this.i()) {
            float var29 = (float)this.ab.j();
            if (var29 > 0.1F) {
               String var32 = this.W.substring(0, this.Y);
               float var35 = var12 + var10.a(var32);
               float var38 = var19 - 9.0F;
               float var40 = var14 + 1.0F;
               Color var41 = ClickGuiColors.a(ClickGuiColors.y, (int)(var7 * var29));
               var2.a(var35, var40, 1.5F, var38, 0.5F, var41, var1);
            }
         }

         float var30 = var12 + var18 + 5.0F;
         float var33 = var14 + var10.b("A") / 2.0F - 5.0F;
         var2.a(var30, var33, 3.0F, 3.0F, 1.5F, var17, var1);
         float var36 = var30 + 3.0F + 5.0F;
         String var39 = this.D.b() != null ? this.D.b() : "Unknown";
         var11.a(var39, var36, var14, var16, var1);
      } else {
         float var27 = var10.a(this.D.a());
         var10.a(this.D.a(), var12, var14, var16, var1);
         float var28 = var12 + var27 + 5.0F;
         float var31 = var14 + var10.b("A") / 2.0F - 5.0F;
         var2.a(var28, var31, 3.0F, 3.0F, 1.5F, var17, var1);
         float var34 = var28 + 3.0F + 5.0F;
         String var37 = this.D.b() != null ? this.D.b() : "Unknown";
         var11.a(var37, var34, var14, var16, var1);
      }
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, float var7) {
      float var8 = (float)this.G.j();
      float var9 = (float)this.H.j();
      this.a(var1, var2, (int)var3, (int)var5, var6, var8, var7, true);
      this.a(var1, var2, (int)var4, (int)var5, var6, var9, var7, false);
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, int var5, float var6, float var7, boolean var8) {
      Color var9 = ColorUtils.a(j, r, var6);
      Color var10 = ColorUtils.a(k, s, var6);
      Color var11 = ColorUtils.a(l, var9, var6);
      Color var12 = ColorUtils.a(m, var10, var6);
      Color var13 = ColorUtils.a(n, t, var6);
      Color var14 = ColorUtils.a(o, u, var6);
      Color var15 = ColorUtils.a(p, var13, var6);
      Color var16 = ColorUtils.a(q, var14, var6);
      Color var17 = ColorUtils.a(var9, var13, var7);
      Color var18 = ColorUtils.a(var10, var14, var7);
      Color var19 = ColorUtils.a(var11, var15, var7);
      Color var20 = ColorUtils.a(var12, var16, var7);
      var19 = ClickGuiColors.a(var19, var5);
      var20 = ClickGuiColors.a(var20, var5);
      var2.a(var3 - 0.5F, var4 - 0.5F, 20.5F, 20.5F, 6.5F, var19, var19, var20, var20, var1);
      var17 = ClickGuiColors.a(var17, var5);
      var18 = ClickGuiColors.a(var18, var5);
      var2.a(var3, var4, 19.5F, 19.5F, 6.5F, var17, var17, var18, var18, var1);
      Color var21 = ColorUtils.a(ClickGuiColors.a, ClickGuiColors.aa, var6);
      var21 = ClickGuiColors.a(var21, var5);
      if (var8) {
         this.a(var1, var2, var3, var4, var21);
      } else {
         this.b(var1, var2, var3, var4, var21);
      }
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, Color var5) {
      float var6 = 1.5F;
      float var7 = 1.5F;
      float var8 = 1.0F;
      float var9 = var7 * 3.0F + var8 * 2.0F;
      float var10 = var3 + (19.5F - var6) / 2.0F;
      float var11 = var4 + (19.5F - var9) / 2.0F;

      for (int var12 = 0; var12 < 3; var12++) {
         float var13 = var11 + var12 * (var7 + var8);
         var2.a(var10, var13, var6, var7, var6 / 2.0F, var5, var1);
      }
   }

   private void b(MatrixStack var1, Render var2, float var3, float var4, Color var5) {
      FontRenderer var6 = Fonts.d[11];
      String var7 = "\ue913";
      float var8 = var6.a(var7);
      float var9 = var6.b(var7);
      float var10 = var3 + (19.5F - var8) / 2.0F;
      float var11 = var4 + (19.5F - var9 / 2.0F) / 2.0F - 0.5F;
      var6.a(var7, var10, var11, var5, var1);
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, int var5) {
      float var6 = (float)this.H.j();
      Color var7 = v;
      Color var8 = z;
      Color var9 = x;
      Color var10 = new Color(100, 80, 35);
      Color var11 = ClickGuiColors.a(ColorUtils.a(var7, var8, var6), var5);
      Color var12 = ClickGuiColors.a(ColorUtils.a(var9, var10, var6), var5);
      var2.a(var3 - 0.5F, var4 - 0.5F, 20.5F, 20.5F, 6.5F, var12, var12, var12, var12, var1);
      var2.a(var3, var4, 19.5F, 19.5F, 6.5F, var11, var11, var11, var11, var1);
      Color var13 = ClickGuiColors.a(ColorUtils.a(ClickGuiColors.a, ClickGuiColors.aa, var6), var5);
      this.b(var1, var2, var3, var4, var13);
   }

   public boolean a(float var1, float var2, float var3, int var4, int var5) {
      if (this.V && !MouseUtil.a(var1, var2, var3, 36.5F, (double)var4, (double)var5)) {
         this.a(true);
         return true;
      } else {
         boolean var6 = this.D.f();
         if (var6) {
            float var12 = var1 + var3 - 11.0F - 19.5F;
            float var13 = var2 + 8.5F;
            if (MouseUtil.a(var12, var13, 19.5F, 19.5F, (double)var4, (double)var5)) {
               if (this.O != null) {
                  this.O.accept(this.D);
               }

               return true;
            } else {
               return false;
            }
         } else {
            float var7 = var1 + var3 - 11.0F - 19.5F;
            float var8 = var7 - 6.0F - 19.5F;
            float var9 = var2 + 8.5F;
            if (MouseUtil.a(var8, var9, 19.5F, 19.5F, (double)var4, (double)var5)) {
               if (this.V) {
                  this.a(true);
               }

               if (this.M != null) {
                  this.M.accept(this.D);
               }

               if (this.P != null) {
                  this.P.accept(this.D, new Float[]{var8, var9 + 19.5F, 19.5F});
               }

               return true;
            } else if (MouseUtil.a(var7, var9, 19.5F, 19.5F, (double)var4, (double)var5)) {
               if (this.V) {
                  this.a(true);
               }

               if (this.N != null) {
                  this.N.accept(this.D);
               }

               return true;
            } else {
               if (MouseUtil.a(var1, var2, var3, 36.5F, (double)var4, (double)var5)) {
                  long var10 = System.currentTimeMillis();
                  if (var10 - this.R < 400L) {
                     if (!this.V && this.N != null) {
                        this.N.accept(this.D);
                     }

                     this.R = 0L;
                     return true;
                  }

                  this.R = var10;
               }

               return false;
            }
         }
      }
   }

   public float e() {
      float var1 = this.S + this.U - 11.0F - 19.5F;
      return var1 - 6.0F - 19.5F;
   }

   public float f() {
      return this.T + 8.5F + 19.5F;
   }

   public boolean a(int var1, int var2, int var3) {
      if (!this.V) {
         return false;
      } else {
         boolean var4 = (var3 & 2) != 0;
         boolean var5 = (var3 & 1) != 0;
         if (var1 == 257 || var1 == 335) {
            this.a(true);
            return true;
         } else if (var1 == 256) {
            this.a(false);
            return true;
         } else if (var4 && var1 == 65) {
            this.Z = 0;
            this.aa = this.W.length();
            this.Y = this.W.length();
            return true;
         } else if (var4 && var1 == 67) {
            if (this.i()) {
               String var13 = this.k();
               IMinecraft.d.keyboard.setClipboard(var13);
            }

            return true;
         } else if (var4 && var1 == 88) {
            if (this.i()) {
               String var12 = this.k();
               IMinecraft.d.keyboard.setClipboard(var12);
               this.l();
               this.h();
            }

            return true;
         } else if (var4 && var1 == 86) {
            String var6 = IMinecraft.d.keyboard.getClipboard();
            if (var6 != null && !var6.isEmpty()) {
               StringBuilder var7 = new StringBuilder();

               for (char var11 : var6.toCharArray()) {
                  if (this.a(var11)) {
                     var7.append(var11);
                  }
               }

               String var14 = var7.toString();
               if (!var14.isEmpty()) {
                  if (this.i()) {
                     this.l();
                  }

                  int var16 = 32 - this.W.length();
                  if (var16 > 0) {
                     var14 = var14.substring(0, Math.min(var14.length(), var16));
                     this.W = this.W.substring(0, this.Y) + var14 + this.W.substring(this.Y);
                     this.Y = this.Y + var14.length();
                     this.h();
                  }
               }
            }

            return true;
         } else if (var1 == 259) {
            if (this.i()) {
               this.l();
            } else if (this.Y > 0) {
               this.W = this.W.substring(0, this.Y - 1) + this.W.substring(this.Y);
               this.Y--;
            }

            this.h();
            return true;
         } else if (var1 == 261) {
            if (this.i()) {
               this.l();
            } else if (this.Y < this.W.length()) {
               this.W = this.W.substring(0, this.Y) + this.W.substring(this.Y + 1);
            }

            this.h();
            return true;
         } else if (var1 == 263) {
            if (var5) {
               if (!this.i()) {
                  this.Z = this.Y;
               }

               if (this.Y > 0) {
                  this.Y--;
                  this.aa = this.Y;
               }
            } else if (this.i()) {
               this.Y = Math.min(this.Z, this.aa);
               this.j();
            } else if (this.Y > 0) {
               this.Y--;
            }

            this.h();
            return true;
         } else if (var1 == 262) {
            if (var5) {
               if (!this.i()) {
                  this.Z = this.Y;
               }

               if (this.Y < this.W.length()) {
                  this.Y++;
                  this.aa = this.Y;
               }
            } else if (this.i()) {
               this.Y = Math.max(this.Z, this.aa);
               this.j();
            } else if (this.Y < this.W.length()) {
               this.Y++;
            }

            this.h();
            return true;
         } else if (var1 == 268) {
            if (var5) {
               if (!this.i()) {
                  this.Z = this.Y;
               }

               this.Y = 0;
               this.aa = 0;
            } else {
               this.Y = 0;
               this.j();
            }

            this.h();
            return true;
         } else if (var1 == 269) {
            if (var5) {
               if (!this.i()) {
                  this.Z = this.Y;
               }

               this.Y = this.W.length();
               this.aa = this.W.length();
            } else {
               this.Y = this.W.length();
               this.j();
            }

            this.h();
            return true;
         } else {
            return true;
         }
      }
   }

   public boolean a(char var1, int var2) {
      if (!this.V) {
         return false;
      } else {
         if (this.a(var1)) {
            if (this.i()) {
               this.l();
            }

            if (this.W.length() < 32) {
               this.W = this.W.substring(0, this.Y) + var1 + this.W.substring(this.Y);
               this.Y++;
               this.h();
            }
         }

         return true;
      }
   }

   private void h() {
      this.ab.d(1.0);
      this.ac = false;
      this.ab.a(0.3000001508753101, 0.5, Easings.i);
   }

   private boolean i() {
      return this.Z != -1 && this.aa != -1 && this.Z != this.aa;
   }

   @Compile
   private void j() {
      this.Z = -1;
      this.aa = -1;
   }

   private String k() {
      if (!this.i()) {
         return "";
      } else {
         int var1 = Math.min(this.Z, this.aa);
         int var2 = Math.max(this.Z, this.aa);
         return this.W.substring(var1, var2);
      }
   }

   @Compile
   private void l() {
      if (!this.i()) {
         return;
      }
      int start = Math.min(this.Z, this.aa);
      int end = Math.max(this.Z, this.aa);
      this.W = this.W.substring(0, start) + this.W.substring(end);
      this.Y = start;
      this.Z = -1;
      this.aa = -1;
   }

   public boolean g() {
      return this.V;
   }

   static {
      NativeMethodLookup.lookup(ConfigItemElement.class, 9);
   }
}
