package pulse.ui.clickgui.common.settings;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.ui.clickgui.common.ColorPickerElement;
import pulse.ui.clickgui.common.ScrollElement;
import pulse.utils.render.Render;
import pulse.utils.input.MouseUtil;

@Environment(EnvType.CLIENT)
public class SettingsContainer {
   private static final float a = 3.0F;
   private static final float b = 5.0F;
   private static final float c = -2.0F;
   private static final float d = 3.0F;
   private static final float e = 1.0F;
   private static final float f = 10.0F;
   private final List<SettingElement> g = new ArrayList<>();
   private final ScrollElement h;
   private float i = 0.0F;
   private float j;
   private float k;
   private float l;
   private float m;
   private float n;
   private float o;

   public SettingsContainer() {
      this.h = new ScrollElement(1.0F, 15.0F);
      this.h.b(10.0F);
   }

   public void a(float var1) {
      this.i = var1;
   }

   public void b(float var1) {
   }

   public void c(float var1) {
   }

   public void a(SettingElement var1) {
      this.g.add(var1);
   }

   public void b(SettingElement var1) {
      this.g.remove(var1);
   }

   public void a(int var1, SettingElement var2) {
      if (var1 < 0) {
         var1 = 0;
      }

      if (var1 > this.g.size()) {
         var1 = this.g.size();
      }

      this.g.add(var1, var2);
   }

   public void a() {
      this.g.clear();
      this.h.e();
   }

   public List<SettingElement> b() {
      return this.g;
   }

   public float c() {
      if (this.g.isEmpty()) {
         return 0.0F;
      } else {
         float var1 = 0.0F;
         int var2 = 0;

         for (SettingElement var4 : this.g) {
            if (var4.d()) {
               var1 += var4.b() + -2.0F;
               var2++;
            }
         }

         if (var2 > 0) {
            var1 -= -2.0F;
         }

         return var1;
      }
   }

   private float f(float var1) {
      return var1 - 5.0F - 3.0F;
   }

   public boolean d(float var1) {
      float var2 = this.i > 0.0F ? this.i : var1;
      return this.c() > this.f(var2);
   }

   public boolean d() {
      if (ColorPickerElement.a().c()) {
         return true;
      } else {
         for (SettingElement var2 : this.g) {
            if (var2.d() && var2.l()) {
               return true;
            }
         }

         return false;
      }
   }

   public ModeSettingElement e() {
      for (SettingElement var2 : this.g) {
         if (var2.d() && var2 instanceof ModeSettingElement var3 && var3.m()) {
            return var3;
         }
      }

      return null;
   }

   public ColorSettingElement f() {
      for (SettingElement var2 : this.g) {
         if (var2.d() && var2 instanceof ColorSettingElement var3 && var3.h()) {
            return var3;
         }
      }

      return null;
   }

   public boolean e(float var1) {
      for (SettingElement var3 : this.g) {
         if (var3.d()) {
            if (var3 instanceof ModeSettingElement var4 && var4.o()) {
               float var5 = var4.n();
               if (var5 > var1) {
                  return true;
               }
            }

            if (var3 instanceof FolderSettingElement var6 && var6.f() && var6.g() > var1) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean a(int var1, int var2) {
      for (SettingElement var4 : this.g) {
         if (var4.d()) {
            if (var4 instanceof ModeSettingElement var5 && var5.c(var1, var2)) {
               return true;
            }

            if (var4 instanceof FolderSettingElement var6 && var6.b(var1, var2)) {
               return true;
            }
         }
      }

      return ColorPickerElement.a().c(var1, var2);
   }

   public void g() {
      for (SettingElement var2 : this.g) {
         if (var2 instanceof ModeSettingElement) {
            ((ModeSettingElement)var2).p();
         }

         if (var2 instanceof FolderSettingElement) {
            ((FolderSettingElement)var2).h();
         }

         if (var2 instanceof ColorSettingElement) {
            ((ColorSettingElement)var2).m();
         }
      }

      ColorPickerElement.a().b();
   }

   public boolean b(int var1, int var2) {
      for (SettingElement var4 : this.g) {
         if (var4.d()) {
            if (var4 instanceof ModeSettingElement var5 && var5.b(var1, var2)) {
               return true;
            }

            if (var4 instanceof FolderSettingElement var6 && var6.c(var1, var2)) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean h() {
      return ColorPickerElement.a().c();
   }

   public void i() {
      for (SettingElement var2 : this.g) {
         if (var2 instanceof ColorSettingElement) {
            ((ColorSettingElement)var2).m();
         }
      }

      ColorPickerElement.a().b();
   }

   public float[] j() {
      return ColorPickerElement.a().f();
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, int var7, int var8, float var9, float var10) {
      if (!this.g.isEmpty()) {
         this.j = var3;
         this.k = var4;
         this.l = var5;
         this.m = var6;
         this.n = var9;
         this.o = var10;
         this.h.a();
         this.h.b(this.c(), this.f(var6));
         float var11 = 3.0F * var10;
         float var12 = 5.0F * var10;
         float var13 = -2.0F * var10;
         float var14 = 3.0F * var10;
         float var15 = var6 - var12 - var14;
         float var16 = var4 + var12;
         float var17 = var16 + var15;
         float var18 = var16 - this.h.b() * var10;
         boolean var19 = this.d();

         for (SettingElement var21 : this.g) {
            if (var21.d()) {
               float var22 = var21.b() * var10;
               if (var18 + var22 >= var16 && var18 <= var17) {
                  int var23 = var19 && !var21.l() ? -9999 : var7;
                  int var24 = var19 && !var21.l() ? -9999 : var8;
                  var21.a(var1, var2, var3 + var11, var18, var5 - var11 * 2.0F, var23, var24, var9, var10);
               }

               var18 += var22 + var13;
            }
         }

         if (this.d(var6)) {
            float var25 = this.c() * var10;
            float var26 = var3 - 3.0F + var5 - 1.0F * var10 / 2.0F;
            float var27 = var4 + var12;
            float var28 = var15 - 8.0F * var10;
            this.h.a(var1, var2, var26, var27 + 4.0F * var10, var28, var25, var15, var7, var8, var19);
         }
      }
   }

   public void a(MatrixStack var1, Render var2, int var3, int var4, float var5, float var6) {
      for (SettingElement var8 : this.g) {
         if (var8.d() && var8.j()) {
            var8.a(var1, var2, this.j, this.k, this.l, this.m, var3, var4, var5, var6);
         }
      }

      ColorPickerElement.a().a(var1, var2, var3, var4, var5);
   }

   public boolean a(float var1, float var2, float var3, float var4, int var5, int var6) {
      if (ColorPickerElement.a().c() && ColorPickerElement.a().a(var5, var6)) {
         return true;
      } else {
         boolean var7 = this.d();
         if (var7) {
            for (SettingElement var17 : this.g) {
               if (var17.d() && var17.l() && var17.a(var1 + 3.0F, 0.0F, var3 - 6.0F, var5, var6)) {
                  return true;
               }
            }

            this.g();
            return true;
         } else {
            float var8 = this.f(var4);
            float var9 = this.c();
            if (this.d(var4)) {
               float var10 = var1 - 3.0F + var3 - 0.5F;
               float var11 = var2 + 5.0F;
               float var12 = var8 - 8.0F;
               if (this.h.a(var10, var11 + 4.0F, var12, var9, var8, var5, var6)) {
                  return true;
               }
            }

            float var18 = var2 + 5.0F;
            if (!MouseUtil.a(var1, var18, var3, var8, (double)var5, (double)var6)) {
               return false;
            } else {
               float var19 = var3 - 6.0F;
               float var20 = var18 - this.h.b();

               for (SettingElement var14 : this.g) {
                  if (var14.d()) {
                     float var15 = var14.b();
                     if (var20 + var15 >= var18
                        && var20 <= var18 + var8
                        && var6 >= var18
                        && var6 <= var18 + var8
                        && var14.a(var1 + 3.0F, var20, var19, var5, var6)) {
                        return true;
                     }

                     var20 += var15 + -2.0F;
                  }
               }

               return false;
            }
         }
      }
   }

   public boolean b(float var1, float var2, float var3, float var4, int var5, int var6) {
      if (ColorPickerElement.a().c()) {
         if (ColorPickerElement.a().c(var5, var6)) {
            return true;
         } else {
            ColorPickerElement.a().b();
            return true;
         }
      } else {
         boolean var7 = this.d();
         if (var7) {
            for (SettingElement var16 : this.g) {
               if (var16.d() && var16.l() && var16.b(var1 + 3.0F, 0.0F, var3 - 6.0F, var5, var6)) {
                  return true;
               }
            }

            this.g();
            return true;
         } else {
            float var8 = this.f(var4);
            float var9 = var2 + 5.0F;
            if (!MouseUtil.a(var1, var9, var3, var8, (double)var5, (double)var6)) {
               return false;
            } else {
               float var10 = var3 - 6.0F;
               float var11 = var9 - this.h.b();

               for (SettingElement var13 : this.g) {
                  if (var13.d()) {
                     float var14 = var13.b();
                     if (var11 + var14 >= var9 && var11 <= var9 + var8 && var6 >= var9 && var6 <= var9 + var8 && var13.b(var1 + 3.0F, var11, var10, var5, var6)
                        )
                      {
                        return true;
                     }

                     var11 += var14 + -2.0F;
                  }
               }

               return false;
            }
         }
      }
   }

   public void c(int var1, int var2) {
      this.h.d();
      ColorPickerElement.a().b(var1, var2);

      for (SettingElement var4 : this.g) {
         if (var4.d()) {
            var4.a(var1, var2);
         }
      }
   }

   public void a(float var1, int var2, int var3, double var4, double var6) {
      if (this.h.c()) {
         float var10 = this.c();
         float var11 = this.f(var1);
         this.h.a(var3, var10, var11);
      } else {
         ColorPickerElement.a().a(var2, var3, var4, var6);

         for (SettingElement var9 : this.g) {
            if (var9.d()) {
               var9.a(var2, var3, var4, var6);
            }
         }
      }
   }

   public void a(float var1, float var2) {
      if (!this.h.c() && this.d(var2) && !this.d()) {
         float var3 = this.c();
         float var4 = this.f(var2);
         this.h.a(var1, var3, var4);
      }
   }

   public void k() {
      this.h.e();
   }

   public boolean c(float var1, float var2, float var3, float var4, int var5, int var6) {
      return MouseUtil.a(var1, var2, var3, var4, (double)var5, (double)var6);
   }

   public boolean a(int var1, int var2, int var3) {
      for (SettingElement var5 : this.g) {
         if (var5.d() && var5.a(var1, var2, var3)) {
            return true;
         }
      }

      return false;
   }

   public boolean a(char var1, int var2) {
      for (SettingElement var4 : this.g) {
         if (var4.d() && var4.a(var1, var2)) {
            return true;
         }
      }

      return false;
   }

   public boolean l() {
      for (SettingElement var2 : this.g) {
         if (var2.d() && var2.a_()) {
            return true;
         }
      }

      return false;
   }

   public float m() {
      return this.c() + 5.0F + 3.0F;
   }
}
