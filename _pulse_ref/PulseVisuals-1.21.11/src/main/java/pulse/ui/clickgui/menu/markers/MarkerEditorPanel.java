package pulse.ui.clickgui.menu.markers;

import java.awt.Color;
import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.ui.clickgui.common.ColorPickerElement;
import pulse.ui.clickgui.common.InputFieldElement;
import pulse.ui.clickgui.common.OverlayElement;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;

@Environment(EnvType.CLIENT)
public class MarkerEditorPanel {
   private static final float a = 11.5F;
   private static final float b = 0.5F;
   private static final float c = 8.0F;
   private static final float d = 8.0F;
   private static final float e = 8.5F;
   private static final float f = 5.0F;
   private static final float g = 10.0F;
   private static final float h = 13.5F;
   private static final float i = 4.0F;
   private static final float j = 22.0F;
   private static final float k = 9.5F;
   private static final float l = 19.5F;
   private static final float m = 6.5F;
   private static final Color n = ClickGuiColors.L;
   private static final Color o = ClickGuiColors.M;
   private MarkerEntry p;
   private final InputFieldElement q;
   private final CoordinatesInputElement r;
   private final IconSelectorElement s;
   private final Animation t = new Animation();
   private boolean u = false;
   private boolean v = false;
   private float w;
   private float x;
   private Consumer<MarkerEntry> y;
   private Consumer<MarkerEntry> z;

   public MarkerEditorPanel() {
      this.q = new InputFieldElement(InputFieldElement.InputType.a, "", "Название");
      this.q.a(24);
      this.q.a(this::a);
      this.q.a(7.5F);
      this.r = new CoordinatesInputElement();
      this.r.a(this::a);
      this.s = new IconSelectorElement();
      this.s.a(this::a);
   }

   public void a(MarkerEntry var1) {
      this.p = var1;
      if (var1 != null) {
         this.q.b(var1.a());
         this.r.a(var1.b(), var1.c(), var1.d());
         this.s.a(var1.f());
         this.s.a(var1.e());
      }

      if (this.v) {
         ColorPickerElement.a().b();
         this.v = false;
      }
   }

   public MarkerEntry a() {
      return this.p;
   }

   public void a(Consumer<MarkerEntry> var1) {
      this.y = var1;
   }

   public void b(Consumer<MarkerEntry> var1) {
      this.z = var1;
   }

   private void a(String var1) {
      if (this.p != null && !var1.isEmpty() && !this.p.j()) {
         this.p.a(var1);
         this.f();
      }
   }

   private void a(int[] var1) {
      if (this.p != null && !this.p.j()) {
         this.p.a(var1[0]);
         this.p.b(var1[1]);
         this.p.c(var1[2]);
         this.f();
      }
   }

   private void a(MarkerEntry.IconType var1) {
      if (this.p != null && !this.p.j()) {
         this.p.a(var1);
         this.f();
      }
   }

   private void a(Color var1) {
      if (this.p != null) {
         this.p.a(var1);
         this.s.a(var1);
         this.f();
      }
   }

   public boolean b() {
      return this.p != null && this.p.j();
   }

   private void f() {
      if (this.z != null && this.p != null) {
         this.z.accept(this.p);
      }
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, int var7, int var8, float var9) {
      if (this.p != null) {
         this.t.a();
         int var10 = (int)(255.0F * var9);
         Color var11 = ClickGuiColors.a(ClickGuiColors.g, var10);
         Color var12 = ClickGuiColors.a(ClickGuiColors.n, var10);
         var2.a(var3 - 0.5F, var4 - 0.5F, var5 + 1.0F, var6 + 1.0F, 11.5F, var11, var11, var12, var12, var1);
         Color var13 = ClickGuiColors.a(ClickGuiColors.e, var10);
         Color var14 = ClickGuiColors.a(ClickGuiColors.f, var10);
         var2.a(var3, var4, var5, var6, 11.5F, var13, var13, var14, var14, var1);
         FontRenderer var15 = Fonts.a[15];
         FontRenderer var16 = Fonts.a[14];
         float var17 = var3 + 8.0F;
         float var18 = var5 - 16.0F;
         float var19 = var4 + 8.0F;
         Color var20 = ClickGuiColors.a(ClickGuiColors.a, var10);
         var15.a("Настройки меток", var17, var19, var20, var1);
         float var21 = var3 + var5 - 8.0F - 13.5F;
         this.a(var1, var2, var21, var19 - 2.0F, var7, var8, var9);
         var19 += 20.0F;
         Color var22 = ClickGuiColors.a(ClickGuiColors.b, var10);
         byte var23 = 4;
         var16.a("Название метки", var17, var19 - var23, var22, var1);
         byte var24 = 10;
         var19 += var24;
         this.a(var1, var2, var17, var19, var18, var7, var8, var9);
         var19 += 32.0F;
         var16.a("Координаты", var17, var19 - var23, var22, var1);
         var19 += var24;
         this.r.a(var1, var2, var17, var19, var18, var7, var8, var9);
         var19 += CoordinatesInputElement.e() + 5.0F + 5.0F;
         var16.a("Иконка", var17, var19 - var23, var22, var1);
         var19 += var24;
         this.s.a(var1, var2, var17, var19, var18, var7, var8, var9);
      }
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6, float var7) {
      int var8 = (int)(255.0F * var7);
      boolean var9 = OverlayElement.a().b();
      boolean var10 = !var9 && MouseUtil.a(var3, var4, 13.5F, 13.5F, (double)var5, (double)var6);
      if (var9 && this.u) {
         this.t.a(0.0, 0.15000001215448724, Easings.h);
         this.u = false;
      } else if (!var9 && var10 != this.u) {
         this.t.a(var10 ? 1.0 : 0.0, 0.15000001215448724, Easings.h);
         this.u = var10;
      }

      float var11 = (float)this.t.j();
      Color var12 = ClickGuiColors.b(ClickGuiColors.q, var7);
      Color var13 = ClickGuiColors.b(ClickGuiColors.n, var7);
      var2.a(var3 - 0.5F, var4 - 0.5F, 14.5F, 14.5F, 4.0F, var12, var12, var13, var13, var1);
      Color var14 = ColorUtils.a(ClickGuiColors.f, n, var11);
      Color var15 = ColorUtils.a(ClickGuiColors.e, o, var11);
      var14 = ClickGuiColors.a(var14, var8);
      var15 = ClickGuiColors.a(var15, var8);
      var2.a(var3, var4, 13.5F, 13.5F, 4.0F, var14, var14, var15, var15, var1);
      Color var16 = ColorUtils.a(ClickGuiColors.b, ClickGuiColors.Z, var11);
      var16 = ClickGuiColors.a(var16, var8);
      FontRenderer var17 = Fonts.d[15];
      float var18 = 8.0F;
      float var19 = var3 + (13.5F - var18) / 2.0F;
      float var20 = var4 + (13.5F - var18) / 2.0F - 0.5F;
      var17.a("\ue924", var19, var20, var16, var1);
      if (var10 && !var9) {
         MouseUtil.g();
      }
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8) {
      int var9 = (int)(255.0F * var8);
      float var10 = var5 - 19.5F - 8.0F;
      this.q.a(var1, var2, var3, var4, var10, 22.0F, var6, var7, var8);
      this.w = var3 + var10 + 8.0F;
      this.x = var4 + 1.25F;
      Color var11 = this.p.e();
      Color var12 = ClickGuiColors.a(var11, var9);
      Color var13 = ClickGuiColors.c(var12, 150);
      Color var14 = ClickGuiColors.c(var12, 100);
      var2.a(this.w - 0.5F, this.x - 0.5F, 20.5F, 20.5F, 7.0F, var12, var12, var14, var14, var1);
      var2.a(this.w, this.x, 19.5F, 19.5F, 6.5F, var12, var12, var13, var13, var1);
      boolean var15 = OverlayElement.a().b();
      if (!var15 && MouseUtil.a(this.w, this.x, 19.5F, 19.5F, (double)var6, (double)var7)) {
         MouseUtil.g();
      }
   }

   public void a(MatrixStack var1, Render var2, int var3, int var4, float var5) {
      ColorPickerElement.a().a(var1, var2, var3, var4, var5);
   }

   public boolean a(float var1, float var2, float var3, float var4, int var5, int var6) {
      if (this.p == null) {
         return false;
      } else {
         float var7 = var1 + var3 - 8.0F - 13.5F;
         float var8 = var2 + 8.0F - 2.0F;
         if (MouseUtil.a(var7, var8, 13.5F, 13.5F, (double)var5, (double)var6)) {
            if (this.y != null) {
               this.y.accept(this.p);
            }

            return true;
         } else if (MouseUtil.a(this.w, this.x, 19.5F, 19.5F, (double)var5, (double)var6)) {
            if (this.v) {
               this.c();
            } else {
               this.g();
            }

            return true;
         } else if (this.v && ColorPickerElement.a().a(var5, var6)) {
            return true;
         } else if (this.b()) {
            return false;
         } else {
            float var9 = var1 + 8.0F;
            if (this.q.a(var5, var6)) {
               return true;
            } else if (this.r.a(var5, var6)) {
               return true;
            } else {
               float var10 = var2 + 8.0F + 10.0F + 5.0F + 5.0F + 10.0F + 22.0F + 5.0F + 5.0F + 10.0F + CoordinatesInputElement.e() + 5.0F + 5.0F + 10.0F;
               return this.s.a(var9, var10, var5, var6);
            }
         }
      }
   }

   public boolean a(int var1, int var2) {
      if (this.v && ColorPickerElement.a().c(var1, var2)) {
         this.c();
         return true;
      } else {
         return false;
      }
   }

   private void g() {
      this.v = true;
      int var1 = (int)(this.w + 9.75F + 45.0F);
      int var2 = (int)(this.x + 19.5F - 12.0F);
      ColorPickerElement.a().a(var1, var2, ColorPickerElement.Direction.d, "Кастомный цвет", this.p.e(), 1.0F, this::a);
   }

   public void c() {
      if (this.v) {
         ColorPickerElement.a().b();
         this.v = false;
      }
   }

   public void b(int var1, int var2) {
      if (this.v) {
         ColorPickerElement.a().b(var1, var2);
      }
   }

   public void a(int var1, int var2, double var3, double var5) {
      if (this.v) {
         ColorPickerElement.a().a(var1, var2, var3, var5);
      }
   }

   public boolean a(int var1, int var2, int var3) {
      if (this.q.d()) {
         return this.q.a(var1, var2, var3);
      } else {
         return this.r.d() ? this.r.b(var1, var2, var3) : false;
      }
   }

   public boolean a(char var1, int var2) {
      if (this.q.d()) {
         return this.q.a(var1, var2);
      } else {
         return this.r.d() ? this.r.a(var1, var2) : false;
      }
   }

   public boolean d() {
      return this.q.d() || this.r.d();
   }

   public boolean e() {
      return this.v && ColorPickerElement.a().c();
   }
}
