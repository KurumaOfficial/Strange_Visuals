package pulse.ui.clickgui.menu.configs;

import java.awt.Color;
import java.util.function.Consumer;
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
public class ConfigActivationModal {
   private static final float a = 178.5F;
   private static final float b = 94.0F;
   private static final float c = 9.5F;
   private static final float d = 12.0F;
   private static final float e = 3.0F;
   private static final float f = 11.5F;
   private static final float g = 22.0F;
   private static final float h = 9.5F;
   private static final float i = 18.0F;
   private static final float j = 6.0F;
   private static final float k = 7.0F;
   private boolean l = false;
   private final Animation m = new Animation();
   private final Animation n = new Animation();
   private final Animation o = new Animation();
   private boolean p = false;
   private boolean q = false;
   private final InputFieldElement r = new InputFieldElement(InputFieldElement.InputType.e, "", "XXXX-XXXX-XXXX");
   private Consumer<String> s;
   private Runnable t;

   public ConfigActivationModal() {
      this.r.a(9.5F);
      this.r.a(ClickGuiColors.S, ClickGuiColors.T);
      this.r.a(true);
      this.r.b(true);
   }

   public void a() {
      this.l = true;
      this.m.d(0.0);
      this.m.a(1.0, 0.25, Easings.F);
      this.r.b("");
      OverlayElement.a().e(true);
      MouseUtil.a(0.0F, 0.0F, 10000.0F, 10000.0F);
   }

   public void b() {
      if (this.l) {
         this.m.a(0.0, 0.15000002055117415, Easings.h);
         this.r.c(false);
         OverlayElement.a().e(false);
         MouseUtil.a();
      }
   }

   public boolean c() {
      return this.l;
   }

   public boolean d() {
      return !this.l || this.m.j() < 0.010000001419363766;
   }

   public void a(Consumer<String> var1) {
      this.s = var1;
   }

   public void a(Runnable var1) {
      this.t = var1;
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6) {
      this.m.a();
      this.n.a();
      this.o.a();
      float var7 = (float)this.m.j();
      if (var7 < 0.01F) {
         if (this.l && this.m.d()) {
            this.l = false;
            if (this.t != null) {
               this.t.run();
            }
         }
      } else {
         int var8 = (int)(255.0F * var7);
         float var9 = (var3 - 178.5F) / 2.0F;
         float var10 = (var4 - 94.0F) / 2.0F;
         float var11 = 0.9F + 0.1F * var7;
         float var12 = 178.5F * var11;
         float var13 = 94.0F * var11;
         float var14 = var9 + (178.5F - var12) / 2.0F;
         float var15 = var10 + (94.0F - var13) / 2.0F;
         Color var16 = ClickGuiColors.a(new Color(17, 17, 23, 204), var8);
         Color var17 = ClickGuiColors.a(new Color(13, 13, 17, 204), var8);
         var2.a(var14, var15, var12, var13, 9.5F * var11, var16, var16, var17, var17, var1);
         FontRenderer var18 = Fonts.b[15];
         String var19 = "Активация конфига";
         float var20 = var18.a(var19);
         float var21 = var14 + (var12 - var20) / 2.0F;
         float var22 = var15 + 3.0F * var11;
         var18.a(var19, var21, var22 + 5.0F, ClickGuiColors.a(ClickGuiColors.a, var8), var1);
         float var23 = var14 + 12.0F * var11;
         float var24 = var22 + var18.b(var19) + 11.5F * var11;
         float var25 = var12 - 24.0F * var11;
         float var26 = 22.0F * var11;
         this.r.a(var1, var2, var23, var24, var25, var26, var5, var6, var7);
         float var27 = var24 + var26 + 11.5F * var11;
         float var28 = (var25 - 7.0F * var11) / 2.0F;
         float var30 = var23 + var28 + 7.0F * var11;
         boolean var31 = MouseUtil.a(var23, var27, var28, 18.0F * var11, (double)var5, (double)var6);
         boolean var32 = MouseUtil.a(var30, var27, var28, 18.0F * var11, (double)var5, (double)var6);
         if (var31 != this.p) {
            this.n.a(var31 ? 1.0 : 0.0, 0.15000002055117415, Easings.h);
            this.p = var31;
         }

         if (var32 != this.q) {
            this.o.a(var32 ? 1.0 : 0.0, 0.15000002055117415, Easings.h);
            this.q = var32;
         }

         this.a(var1, var2, var23, var27, var28, 18.0F * var11, var8);
         this.b(var1, var2, var30, var27, var28, 18.0F * var11, var8);
         if (var31 || var32) {
            MouseUtil.g();
         }
      }
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, int var7) {
      float var8 = (float)this.n.j();
      Color var9 = ColorUtils.a(ClickGuiColors.y, ClickGuiColors.B, var8);
      Color var10 = ColorUtils.a(ClickGuiColors.z, ClickGuiColors.y, var8);
      var9 = ClickGuiColors.a(var9, var7);
      var10 = ClickGuiColors.a(var10, var7);
      var2.a(var3, var4, var5, var6, 6.0F, var9, var9, var10, var10, var1);
      FontRenderer var11 = Fonts.a[12];
      String var12 = "Активировать";
      float var13 = var11.a(var12);
      float var14 = var3 + (var5 - var13) / 2.0F;
      float var15 = var4 + (var6 - var11.b(var12)) / 2.0F + 3.5F;
      var11.a(var12, var14, var15, ClickGuiColors.a(ClickGuiColors.aa, var7), var1);
   }

   private void b(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, int var7) {
      float var8 = (float)this.o.j();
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
      if (this.l && !(this.m.j() < 0.5)) {
         float var5 = IMinecraft.u().getWidth() / 2.0F;
         float var6 = IMinecraft.u().getHeight() / 2.0F;
         float var7 = (var5 - 178.5F) / 2.0F;
         float var8 = (var6 - 94.0F) / 2.0F;
         if (!MouseUtil.a(var7, var8, 178.5F, 94.0F, (double)var3, (double)var4)) {
            this.b();
            return true;
         } else if (this.r.a(var3, var4)) {
            return true;
         } else {
            FontRenderer var9 = Fonts.b[15];
            float var10 = var7 + 12.0F;
            float var11 = var8 + 3.0F + var9.b("Активация конфига") + 11.5F;
            float var12 = 154.5F;
            float var13 = var11 + 22.0F + 11.5F;
            float var14 = (var12 - 7.0F) / 2.0F;
            float var16 = var10 + var14 + 7.0F;
            if (MouseUtil.a(var10, var13, var14, 18.0F, (double)var3, (double)var4)) {
               if (this.s != null) {
                  this.s.accept(this.r.a());
               }

               this.b();
               return true;
            } else if (MouseUtil.a(var16, var13, var14, 18.0F, (double)var3, (double)var4)) {
               this.b();
               return true;
            } else {
               return true;
            }
         }
      } else {
         return false;
      }
   }

   public boolean a(int var1, int var2, int var3) {
      return !this.l ? false : this.r.a(var1, var2, var3);
   }

   public boolean a(char var1, int var2) {
      return !this.l ? false : this.r.a(var1, var2);
   }

   public boolean e() {
      return this.l && this.r.d();
   }
}
