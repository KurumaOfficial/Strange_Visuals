package pulse.ui.clickgui.menu.configs;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.ui.clickgui.common.OverlayElement;
import pulse.ui.clickgui.common.ScrollElement;
import pulse.core.api.IMinecraft;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;

@Environment(EnvType.CLIENT)
public class ConfigKeyResultModal {
   private static final float a = 178.5F;
   private static final float b = 9.5F;
   private static final float c = 12.0F;
   private static final float d = 11.0F;
   private static final float e = 10.0F;
   private static final float f = 22.0F;
   private static final float g = 3.0F;
   private static final float h = 9.5F;
   private static final float i = 18.0F;
   private static final float j = 6.0F;
   private static final float k = 7.0F;
   private static final float l = 2.0F;
   private static final int m = 5;
   private boolean n = false;
   private String o = "";
   private String[] p = new String[0];
   private ConfigEntry q;
   private boolean r = false;
   private final ScrollElement s = new ScrollElement(2.0F, 20.0F);
   private final Animation t = new Animation();
   private final Animation u = new Animation();
   private final Animation v = new Animation();
   private final Animation w = new Animation();
   private boolean x = false;
   private boolean y = false;
   private Runnable z;

   public void a(String var1, ConfigEntry var2) {
      this.o = var1;
      this.p = var1.split("\n");
      this.q = var2;
      this.r = false;
      this.s.e();
      this.n = true;
      this.t.d(0.0);
      this.t.a(1.0, 0.25, Easings.F);
      this.w.d(0.0);
      OverlayElement.a().e(true);
      MouseUtil.a(0.0F, 0.0F, 10000.0F, 10000.0F);
   }

   private float e() {
      int var1 = Math.min(this.p.length, 5);
      float var2 = var1 * 25.0F - 3.0F;
      float var3 = 20.0F;
      return 11.0F + var3 + 10.0F + var2 + 10.0F + 18.0F + 11.0F;
   }

   private float f() {
      int var1 = Math.min(this.p.length, 5);
      return var1 * 25.0F - 3.0F;
   }

   private float g() {
      return this.p.length * 25.0F - 3.0F;
   }

   private boolean h() {
      return this.p.length > 5;
   }

   public void a() {
      if (this.n) {
         this.t.a(0.0, 0.15000001525344855, Easings.h);
         OverlayElement.a().e(false);
         MouseUtil.a();
      }
   }

   public boolean b() {
      return this.n;
   }

   public boolean c() {
      return !this.n || this.t.j() < 0.010000000007276423;
   }

   public void a(Runnable var1) {
      this.z = var1;
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6) {
      this.t.a();
      this.u.a();
      this.v.a();
      this.w.a();
      this.s.a();
      float var7 = (float)this.t.j();
      if (var7 < 0.01F) {
         if (this.n && this.t.d()) {
            this.n = false;
            if (this.z != null) {
               this.z.run();
            }
         }
      } else {
         int var8 = (int)(255.0F * var7);
         float var9 = this.e();
         float var10 = (var3 - 178.5F) / 2.0F;
         float var11 = (var4 - var9) / 2.0F;
         float var12 = 0.9F + 0.1F * var7;
         float var13 = 178.5F * var12;
         float var14 = var9 * var12;
         float var15 = var10 + (178.5F - var13) / 2.0F;
         float var16 = var11 + (var9 - var14) / 2.0F;
         Color var17 = ClickGuiColors.a(new Color(17, 17, 23, 204), var8);
         Color var18 = ClickGuiColors.a(new Color(13, 13, 17, 204), var8);
         var2.a(var15, var16, var13, var14, 9.5F * var12, var17, var17, var18, var18, var1);
         FontRenderer var19 = Fonts.b[15];
         FontRenderer var20 = Fonts.a[12];
         String var21 = this.p.length > 1 ? "Ключи успешно созданы" : "Ключ успешно создан";
         float var22 = var19.a(var21);
         float var23 = var15 + (var13 - var22) / 2.0F;
         float var24 = var16 + 11.0F * var12;
         var19.a(var21, var23, var24, ClickGuiColors.a(ClickGuiColors.a, var8), var1);
         float var25 = var24 + var19.b(var21) / 2.0F - 6.0F;
         if (this.q != null) {
            String var26 = "Конфиг: " + this.q.a() + (this.p.length > 1 ? " (" + this.p.length + " шт.)" : "");
            float var27 = var20.a(var26);
            float var28 = var15 + (var13 - var27) / 2.0F;
            var20.a(var26, var28, var25 + 8.0F, ClickGuiColors.a(ClickGuiColors.b, var8), var1);
         }

         float var39 = var15 + 12.0F * var12;
         float var40 = var13 - 24.0F * var12;
         float var41 = var25 + var20.b("A") + 10.0F * var12;
         float var29 = this.f() * var12;
         float var30 = this.g() * var12;
         if (this.h()) {
            var2.a().a(var39, var41, var40 + 10.0F, var29, var1);
         }

         float var31 = this.s.b();

         for (int var32 = 0; var32 < this.p.length; var32++) {
            float var33 = var41 + var32 * 25.0F * var12 - var31;
            if (var33 + 22.0F * var12 >= var41 && var33 <= var41 + var29) {
               this.a(var1, var2, var39, var33, var40, 22.0F * var12, var8, this.p[var32]);
            }
         }

         if (this.h()) {
            var2.a().a(var1);
            float var42 = var15 + var13 - 12.0F * var12 / 2.0F - 2.0F;
            this.s.a(var1, var2, var42, var41, var29, var30, var29, var5, var6, false);
         }

         float var43 = var41 + var29;
         float var44 = var43 + 10.0F * var12;
         float var34 = (var40 - 7.0F * var12) / 2.0F;
         float var36 = var39 + var34 + 7.0F * var12;
         boolean var37 = MouseUtil.a(var39, var44, var34, 18.0F * var12, (double)var5, (double)var6);
         boolean var38 = MouseUtil.a(var36, var44, var34, 18.0F * var12, (double)var5, (double)var6);
         if (var37 != this.x) {
            this.u.a(var37 ? 1.0 : 0.0, 0.15000001525344855, Easings.h);
            this.x = var37;
         }

         if (var38 != this.y) {
            this.v.a(var38 ? 1.0 : 0.0, 0.15000001525344855, Easings.h);
            this.y = var38;
         }

         this.a(var1, var2, var39, var44, var34, 18.0F * var12, var8);
         this.b(var1, var2, var36, var44, var34, 18.0F * var12, var8);
         if (var37 || var38) {
            MouseUtil.g();
         }
      }
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, int var7, String var8) {
      Color var9 = ClickGuiColors.b(ClickGuiColors.q, var7 / 255.0F);
      Color var10 = ClickGuiColors.b(ClickGuiColors.n, var7 / 255.0F);
      var2.a(var3 - 0.5F, var4 - 0.5F, var5 + 1.0F, var6 + 1.0F, 9.5F, var9, var9, var10, var10, var1);
      Color var11 = ClickGuiColors.a(new Color(12, 12, 20, 153), var7);
      Color var12 = ClickGuiColors.a(new Color(13, 13, 16, 153), var7);
      var2.a(var3, var4, var5, var6, 9.5F, var11, var11, var12, var12, var1);
      FontRenderer var13 = Fonts.a[12];
      float var14 = var4 + (var6 - var13.b(var8)) / 2.0F + 3.5F;
      String var15 = var8;
      float var16 = var13.a(var8);
      if (var16 > var5 - 16.0F) {
         while (var13.a(var15 + "...") > var5 - 16.0F && var15.length() > 0) {
            var15 = var15.substring(0, var15.length() - 1);
         }

         var15 = var15 + "...";
      }

      float var17 = var3 + (var5 - var13.a(var15)) / 2.0F;
      var13.a(var15, var17, var14, ClickGuiColors.a(ClickGuiColors.a, var7), var1);
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, int var7) {
      float var8 = (float)this.u.j();
      float var9 = (float)this.w.j();
      Color var10 = ColorUtils.a(ClickGuiColors.y, new Color(34, 197, 94), var9);
      Color var11 = ColorUtils.a(ClickGuiColors.z, new Color(22, 163, 74), var9);
      Color var12 = ColorUtils.a(ClickGuiColors.B, new Color(74, 222, 128), var9);
      Color var13 = ColorUtils.a(ClickGuiColors.y, new Color(34, 197, 94), var9);
      Color var14 = ColorUtils.a(var10, var12, var8);
      Color var15 = ColorUtils.a(var11, var13, var8);
      var14 = ClickGuiColors.a(var14, var7);
      var15 = ClickGuiColors.a(var15, var7);
      var2.a(var3, var4, var5, var6, 6.0F, var14, var14, var15, var15, var1);
      FontRenderer var16 = Fonts.a[12];
      String var17 = this.r ? "Скопировано" : "Копировать";
      float var18 = var16.a(var17);
      float var19 = var3 + (var5 - var18) / 2.0F;
      float var20 = var4 + (var6 - var16.b(var17)) / 2.0F + 3.5F;
      var16.a(var17, var19, var20, ClickGuiColors.a(ClickGuiColors.aa, var7), var1);
   }

   private void b(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, int var7) {
      float var8 = (float)this.v.j();
      Color var9 = ClickGuiColors.b(ClickGuiColors.q, var7 / 255.0F);
      Color var10 = ClickGuiColors.b(ClickGuiColors.n, var7 / 255.0F);
      var2.a(var3 - 0.5F, var4 - 0.5F, var5 + 1.0F, var6 + 1.0F, 6.0F, var9, var9, var10, var10, var1);
      Color var11 = ColorUtils.a(ClickGuiColors.e, ClickGuiColors.I, var8);
      Color var12 = ColorUtils.a(ClickGuiColors.f, ClickGuiColors.J, var8);
      var11 = ClickGuiColors.a(var11, var7);
      var12 = ClickGuiColors.a(var12, var7);
      var2.a(var3, var4, var5, var6, 6.0F, var11, var11, var12, var12, var1);
      FontRenderer var13 = Fonts.a[12];
      String var14 = "Закрыть";
      float var15 = var13.a(var14);
      float var16 = var3 + (var5 - var15) / 2.0F;
      float var17 = var4 + (var6 - var13.b(var14)) / 2.0F + 3.5F;
      Color var18 = ColorUtils.a(ClickGuiColors.b, ClickGuiColors.a, var8);
      var13.a(var14, var16, var17, ClickGuiColors.a(var18, var7), var1);
   }

   public boolean a(float var1, float var2, int var3, int var4) {
      if (this.n && !(this.t.j() < 0.5)) {
         float var5 = IMinecraft.u().getWidth() / 2.0F;
         float var6 = IMinecraft.u().getHeight() / 2.0F;
         float var7 = this.e();
         float var8 = (var5 - 178.5F) / 2.0F;
         float var9 = (var6 - var7) / 2.0F;
         if (!MouseUtil.a(var8, var9, 178.5F, var7, (double)var3, (double)var4)) {
            this.a();
            return true;
         } else {
            FontRenderer var10 = Fonts.b[15];
            FontRenderer var11 = Fonts.a[12];
            float var12 = var8 + 12.0F;
            float var13 = 154.5F;
            float var14 = var9 + 11.0F;
            float var15 = var14 + var10.b("Ключ успешно создан") / 2.0F - 6.0F;
            float var16 = var15 + var11.b("A") + 10.0F;
            float var17 = this.f();
            float var18 = var16 + var17;
            float var19 = var18 + 10.0F;
            float var20 = (var13 - 7.0F) / 2.0F;
            float var22 = var12 + var20 + 7.0F;
            if (this.h()) {
               float var23 = var8 + 178.5F - 6.0F - 2.0F;
               float var24 = this.g();
               if (this.s.a(var23, var16, var17, var24, var17, var3, var4)) {
                  return true;
               }
            }

            if (MouseUtil.a(var12, var19, var20, 18.0F, (double)var3, (double)var4)) {
               IMinecraft.d.keyboard.setClipboard(this.o);
               this.r = true;
               this.w.a(1.0, 0.20000003742911793, Easings.h);
               return true;
            } else if (MouseUtil.a(var22, var19, var20, 18.0F, (double)var3, (double)var4)) {
               this.a();
               return true;
            } else {
               return true;
            }
         }
      } else {
         return false;
      }
   }

   public void a(float var1, int var2, int var3) {
      if (this.n && this.h()) {
         float var4 = this.f();
         float var5 = this.g();
         this.s.a(var1, var5, var4);
      }
   }

   public void a(int var1, int var2) {
      this.s.d();
   }

   public void a(int var1, int var2, double var3, double var5) {
      if (this.s.c()) {
         float var7 = this.f();
         float var8 = this.g();
         this.s.a(var2, var8, var7);
      }
   }

   public boolean a(int var1, int var2, int var3) {
      return this.n;
   }

   public boolean a(char var1, int var2) {
      return this.n;
   }

   public boolean d() {
      return false;
   }
}
