package pulse.ui.clickgui.menu.configs;

import java.awt.Color;
import java.util.function.BiConsumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.ui.clickgui.common.InputFieldElement;
import pulse.ui.clickgui.common.OverlayElement;
import pulse.core.api.IMinecraft;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;

@Environment(EnvType.CLIENT)
public class ConfigKeyCreationModal {
   private static final float a = 178.5F;
   private static final float b = 155.0F;
   private static final float c = 9.5F;
   private static final float d = 12.0F;
   private static final float e = 11.0F;
   private static final float f = 11.5F;
   private static final float g = 2.5F;
   private static final float h = 22.0F;
   private static final float i = 9.5F;
   private static final float j = 31.5F;
   private static final float k = 18.0F;
   private static final float l = 6.0F;
   private static final float m = 7.0F;
   private static final float n = 18.0F;
   private boolean o = false;
   private ConfigEntry p;
   private final Animation q = new Animation();
   private final Animation r = new Animation();
   private final Animation s = new Animation();
   private final Animation t = new Animation();
   private boolean u = false;
   private boolean v = false;
   private boolean w = false;
   private boolean x = false;
   private final InputFieldElement y = new InputFieldElement(InputFieldElement.InputType.b, "", "1");
   private final InputFieldElement z;
   private BiConsumer<Integer, Integer> A;
   private Runnable B;

   public ConfigKeyCreationModal() {
      this.y.a(6);
      this.y.a(9.5F, 0.0F, 0.0F, 9.5F);
      this.y.a(ClickGuiColors.S, ClickGuiColors.T);
      this.y.a(true);
      this.z = new InputFieldElement(InputFieldElement.InputType.b, "", "1");
      this.z.a(6);
      this.z.a(9.5F);
      this.z.a(ClickGuiColors.S, ClickGuiColors.T);
      this.z.a(true);
   }

   public void a(ConfigEntry var1) {
      this.p = var1;
      this.o = true;
      this.x = false;
      this.q.d(0.0);
      this.q.a(1.0, 0.25, Easings.F);
      this.y.b("");
      this.y.c(false);
      this.y.d(false);
      this.z.b("");
      this.z.c(false);
      OverlayElement.a().e(true);
      MouseUtil.a(0.0F, 0.0F, 10000.0F, 10000.0F);
   }

   public void a() {
      if (this.o) {
         this.q.a(0.0, 0.15000001567606944, Easings.h);
         this.y.c(false);
         this.z.c(false);
         OverlayElement.a().e(false);
         MouseUtil.a();
      }
   }

   public boolean b() {
      return this.o;
   }

   public boolean c() {
      return !this.o || this.q.j() < 0.01000000422006569;
   }

   public ConfigEntry d() {
      return this.p;
   }

   public void a(BiConsumer<Integer, Integer> var1) {
      this.A = var1;
   }

   public void a(Runnable var1) {
      this.B = var1;
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6) {
      this.q.a();
      this.r.a();
      this.s.a();
      this.t.a();
      float var7 = (float)this.q.j();
      if (var7 < 0.01F) {
         if (this.o && this.q.d()) {
            this.o = false;
            if (this.B != null) {
               this.B.run();
            }
         }
      } else {
         int var8 = (int)(255.0F * var7);
         float var9 = (var3 - 178.5F) / 2.0F;
         float var10 = (var4 - 155.0F) / 2.0F;
         float var11 = 0.9F + 0.1F * var7;
         float var12 = 178.5F * var11;
         float var13 = 155.0F * var11;
         float var14 = var9 + (178.5F - var12) / 2.0F;
         float var15 = var10 + (155.0F - var13) / 2.0F;
         Color var16 = ClickGuiColors.a(new Color(17, 17, 23, 204), var8);
         Color var17 = ClickGuiColors.a(new Color(13, 13, 17, 204), var8);
         var2.a(var14, var15, var12, var13, 9.5F * var11, var16, var16, var17, var17, var1);
         FontRenderer var18 = Fonts.b[15];
         FontRenderer var19 = Fonts.a[12];
         FontRenderer var20 = Fonts.a[12];
         String var21 = "Создание ключа";
         float var22 = var18.a(var21);
         float var23 = var14 + (var12 - var22) / 2.0F;
         float var24 = var15 + 11.0F * var11;
         var18.a(var21, var23, var24, ClickGuiColors.a(ClickGuiColors.a, var8), var1);
         if (this.p != null) {
            String var25 = "Конфиг: " + this.p.a();
            float var26 = var19.a(var25);
            float var27 = var14 + (var12 - var26) / 2.0F;
            float var28 = var24 + var18.b(var21) - 6.5F;
            var19.a(var25, var27, var28, ClickGuiColors.a(ClickGuiColors.b, var8), var1);
         }

         float var41 = var14 + 12.0F * var11;
         float var42 = var12 - 24.0F * var11;
         float var43 = var24 + var18.b(var21) + 11.5F * var11 + 4.0F;
         var20.a("Количество использований", var41, var43 - 7.0F, ClickGuiColors.a(ClickGuiColors.a, var8), var1);
         float var44 = var43 + var20.b("A") + 2.5F * var11;
         float var29 = var42 - 18.0F * var11 - 3.0F;
         byte var30 = 14;
         this.y.a(var1, var2, var41, var44 - var30, var29 + 3.0F, 22.0F * var11, var5, var6, var7);
         float var31 = var41 + var29 + 3.0F;
         boolean var32 = !this.x && MouseUtil.a(var31, var44 - var30, 18.0F * var11, 22.0F * var11, (double)var5, (double)var6);
         if (this.x && this.w) {
            this.t.a(0.0, 0.15000001567606944, Easings.h);
            this.w = false;
         } else if (var32 != this.w) {
            this.t.a(var32 ? 1.0 : 0.0, 0.15000001567606944, Easings.h);
            this.w = var32;
         }

         this.a(var1, var2, var31, var44 - var30, 18.0F * var11, 22.0F * var11, var8);
         float var33 = var44 + 22.0F * var11 + 31.5F * var11 - 40.0F;
         var20.a("Количество ключей", var41, var33 + 7.0F, ClickGuiColors.a(ClickGuiColors.a, var8), var1);
         float var34 = var33 + var20.b("A") + 2.5F * var11;
         this.z.a(var1, var2, var41, var34, var42, 22.0F * var11, var5, var6, var7);
         float var35 = var34 + 22.0F * var11 + 11.5F * var11;
         float var36 = (var42 - 7.0F * var11) / 2.0F;
         float var38 = var41 + var36 + 7.0F * var11;
         boolean var39 = MouseUtil.a(var41, var35, var36, 18.0F * var11, (double)var5, (double)var6);
         boolean var40 = MouseUtil.a(var38, var35, var36, 18.0F * var11, (double)var5, (double)var6);
         if (var39 != this.u) {
            this.r.a(var39 ? 1.0 : 0.0, 0.15000001567606944, Easings.h);
            this.u = var39;
         }

         if (var40 != this.v) {
            this.s.a(var40 ? 1.0 : 0.0, 0.15000001567606944, Easings.h);
            this.v = var40;
         }

         this.b(var1, var2, var41, var35, var36, 18.0F * var11, var8);
         this.c(var1, var2, var38, var35, var36, 18.0F * var11, var8);
         if (var39 || var40 || !this.x && var32) {
            MouseUtil.g();
         }
      }
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, int var7) {
      float var8 = (float)this.t.j();
      Color var9 = ClickGuiColors.b(ClickGuiColors.q, var7 / 255.0F);
      Color var10 = ClickGuiColors.b(ClickGuiColors.n, var7 / 255.0F);
      var2.a(var3 - 0.5F, var4 - 0.5F, var5 + 1.0F, var6 + 1.0F, 9.5F, var9, var9, var10, var10, var1);
      Color var11 = ColorUtils.a(new Color(12, 12, 20, 153), ClickGuiColors.I, var8);
      Color var12 = ColorUtils.a(new Color(13, 13, 16, 153), ClickGuiColors.J, var8);
      var11 = ClickGuiColors.a(var11, var7);
      var12 = ClickGuiColors.a(var12, var7);
      var2.a(var3, var4, var5, var6, 0.0F, 9.5F, 0.0F, 9.5F, var11, var11, var12, var12, var1);
      FontRenderer var13 = Fonts.b[14];
      String var14 = "∞";
      float var15 = var13.a(var14);
      float var16 = var3 + (var5 - var15) / 2.0F;
      float var17 = var4 + (var6 - var13.b(var14)) / 2.0F + 3.5F;
      Color var18 = ColorUtils.a(ClickGuiColors.a, ClickGuiColors.aa, var8);
      var13.a(var14, var16, var17, ClickGuiColors.a(var18, var7), var1);
   }

   private void b(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, int var7) {
      float var8 = (float)this.r.j();
      Color var9 = ColorUtils.a(ClickGuiColors.y, ClickGuiColors.B, var8);
      Color var10 = ColorUtils.a(ClickGuiColors.z, ClickGuiColors.y, var8);
      var9 = ClickGuiColors.a(var9, var7);
      var10 = ClickGuiColors.a(var10, var7);
      var2.a(var3, var4, var5, var6, 6.0F, var9, var9, var10, var10, var1);
      FontRenderer var11 = Fonts.a[12];
      String var12 = "Создать";
      float var13 = var11.a(var12);
      float var14 = var3 + (var5 - var13) / 2.0F;
      float var15 = var4 + (var6 - var11.b(var12)) / 2.0F + 3.5F;
      var11.a(var12, var14, var15, ClickGuiColors.a(ClickGuiColors.aa, var7), var1);
   }

   private void c(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, int var7) {
      float var8 = (float)this.s.j();
      Color var9 = ClickGuiColors.b(ClickGuiColors.q, var7 / 255.0F);
      Color var10 = ClickGuiColors.b(ClickGuiColors.n, var7 / 255.0F);
      var2.a(var3 - 0.5F, var4 - 0.5F, var5 + 1.0F, var6 + 1.0F, 6.0F, var9, var9, var10, var10, var1);
      Color var11 = ColorUtils.a(ClickGuiColors.e, ClickGuiColors.I, var8);
      Color var12 = ColorUtils.a(ClickGuiColors.f, ClickGuiColors.J, var8);
      var11 = ClickGuiColors.a(var11, var7);
      var12 = ClickGuiColors.a(var12, var7);
      var2.a(var3, var4, var5, var6, 6.0F, var11, var11, var12, var12, var1);
      FontRenderer var13 = Fonts.a[12];
      String var14 = "Отмена";
      float var15 = var13.a(var14);
      float var16 = var3 + (var5 - var15) / 2.0F;
      float var17 = var4 + (var6 - var13.b(var14)) / 2.0F + 3.5F;
      Color var18 = ColorUtils.a(ClickGuiColors.b, ClickGuiColors.a, var8);
      var13.a(var14, var16, var17, ClickGuiColors.a(var18, var7), var1);
   }

   public boolean a(float var1, float var2, int var3, int var4) {
      if (this.o && !(this.q.j() < 0.5)) {
         float var5 = IMinecraft.u().getWidth() / 2.0F;
         float var6 = IMinecraft.u().getHeight() / 2.0F;
         float var7 = (var5 - 178.5F) / 2.0F;
         float var8 = (var6 - 155.0F) / 2.0F;
         if (!MouseUtil.a(var7, var8, 178.5F, 155.0F, (double)var3, (double)var4)) {
            this.a();
            return true;
         } else if (this.y.a(var3, var4)) {
            this.z.c(false);
            return true;
         } else if (this.z.a(var3, var4)) {
            this.y.c(false);
            return true;
         } else {
            FontRenderer var9 = Fonts.b[15];
            FontRenderer var10 = Fonts.a[12];
            float var11 = var7 + 12.0F;
            float var12 = 154.5F;
            float var13 = var8 + 11.0F;
            float var14 = var13 + var9.b("Создание ключа") + 11.5F + 4.0F;
            float var15 = var14 + var10.b("A") + 2.5F;
            float var16 = var12 - 18.0F - 3.0F;
            float var17 = var11 + var16 + 3.0F;
            if (!this.x && MouseUtil.a(var17, var15 - 14.0F, 18.0F, 22.0F, (double)var3, (double)var4)) {
               this.x = true;
               this.y.b("-1");
               this.y.c(false);
               this.y.d(true);
               return true;
            } else {
               float var18 = var15 + 22.0F + 31.5F - 40.0F;
               float var19 = var18 + var10.b("A") + 2.5F;
               float var20 = var19 + 22.0F + 11.5F;
               float var21 = (var12 - 7.0F) / 2.0F;
               float var23 = var11 + var21 + 7.0F;
               if (MouseUtil.a(var11, var20, var21, 18.0F, (double)var3, (double)var4)) {
                  int var24 = this.a(this.y.a());
                  int var25 = this.a(this.z.a());
                  this.a();
                  if (this.A != null) {
                     this.A.accept(var24, var25);
                  }

                  return true;
               } else if (MouseUtil.a(var23, var20, var21, 18.0F, (double)var3, (double)var4)) {
                  this.a();
                  return true;
               } else {
                  return true;
               }
            }
         }
      } else {
         return false;
      }
   }

   private int a(String var1) {
      try {
         return Integer.parseInt(var1);
      } catch (NumberFormatException var3) {
         return 1;
      }
   }

   public boolean a(int var1, int var2, int var3) {
      if (!this.o) {
         return false;
      } else if (this.y.d()) {
         return this.y.a(var1, var2, var3);
      } else {
         return this.z.d() ? this.z.a(var1, var2, var3) : false;
      }
   }

   public boolean a(char var1, int var2) {
      if (!this.o) {
         return false;
      } else if (!Character.isDigit(var1)) {
         return true;
      } else if (this.y.d()) {
         return this.y.a(var1, var2);
      } else {
         return this.z.d() ? this.z.a(var1, var2) : false;
      }
   }

   public boolean e() {
      return this.o && (this.y.d() || this.z.d());
   }
}
