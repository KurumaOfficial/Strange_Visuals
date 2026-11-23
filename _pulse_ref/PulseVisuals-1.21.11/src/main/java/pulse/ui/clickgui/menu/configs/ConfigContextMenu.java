package pulse.ui.clickgui.menu.configs;

import java.awt.Color;
import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.ui.clickgui.common.OverlayElement;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;

@Environment(EnvType.CLIENT)
public class ConfigContextMenu {
   private static final float a = 79.0F;
   private static final float b = 12.0F;
   private static final float c = 11.0F;
   private static final float d = 9.5F;
   private static final float e = 7.0F;
   private static final float f = 6.5F;
   private static final float g = 8.0F;
   private static final float h = 4.0F;
   private static final float i = 3.0F;
   private boolean j = false;
   private float k;
   private float l;
   private float m;
   private ConfigEntry n;
   private final Animation o = new Animation();
   private final Animation[] p = new Animation[4];
   private final boolean[] q = new boolean[4];
   private Consumer<ConfigContextMenu.MenuAction> r;
   private Runnable s;

   public ConfigContextMenu() {
      for (int var1 = 0; var1 < 4; var1++) {
         this.p[var1] = new Animation();
         this.q[var1] = false;
      }
   }

   public void a(float var1, float var2, float var3, ConfigEntry var4) {
      float var5 = 69.5F;
      this.m = var1 + var3 / 2.0F;
      this.k = this.m - 39.5F;
      this.l = var2 + 3.0F;
      this.n = var4;
      this.j = true;
      this.o.d(0.0);
      this.o.a(1.0, 0.25, Easings.F);

      for (int var6 = 0; var6 < 4; var6++) {
         this.p[var6].d(0.0);
         this.q[var6] = false;
      }

      OverlayElement.a().d(true);
      MouseUtil.a(this.k, this.l, 79.0F, var5);
   }

   private boolean a(ConfigContextMenu.MenuAction var1) {
      if (this.n == null) {
         return false;
      } else if (this.n.f()) {
         return var1 != ConfigContextMenu.MenuAction.a;
      } else {
         boolean var2 = this.n.e();
         return var2 && (var1 == ConfigContextMenu.MenuAction.d || var1 == ConfigContextMenu.MenuAction.c);
      }
   }

   private String b(ConfigContextMenu.MenuAction var1) {
      return this.n != null && this.n.f() && var1 == ConfigContextMenu.MenuAction.a ? "Применить" : var1.a();
   }

   public void a(float var1, float var2, ConfigEntry var3) {
      this.a(var1, var2, 0.0F, var3);
   }

   public void a() {
      if (this.j) {
         this.o.a(0.0, 0.15000000466026245, Easings.g);
         OverlayElement.a().d(false);
         MouseUtil.a();
      }
   }

   public boolean b() {
      return this.j;
   }

   public boolean c() {
      return !this.j || this.o.j() < 0.010000003754852457;
   }

   public ConfigEntry d() {
      return this.n;
   }

   public void a(Consumer<ConfigContextMenu.MenuAction> var1) {
      this.r = var1;
   }

   public void a(Runnable var1) {
      this.s = var1;
   }

   public void a(MatrixStack var1, Render var2, int var3, int var4) {
      this.o.a();
      float var5 = (float)this.o.j();
      if (var5 < 0.01F) {
         if (this.j && this.o.d()) {
            this.j = false;
            if (this.s != null) {
               this.s.run();
            }
         }
      } else {
         for (int var6 = 0; var6 < 4; var6++) {
            this.p[var6].a();
         }

         float var33 = 69.5F;
         float var7 = Math.max(0.0F, Math.min(1.0F, var5));
         int var8 = (int)(255.0F * var7);
         float var9 = 79.0F * var7;
         float var10 = var33 * var7;
         float var11 = this.k + 39.5F;
         float var12 = this.l + var33 / 2.0F;
         float var13 = var11 - var9 / 2.0F;
         float var14 = var12 - var10 / 2.0F;
         Color var15 = ClickGuiColors.a(ClickGuiColors.q, var8);
         Color var16 = ClickGuiColors.a(ClickGuiColors.r, var8);
         var2.a(var13 - 0.5F * var7, var14 - 0.5F * var7, var9 + var7, var10 + var7, 9.5F * var7, var15, var15, var16, var16, var1);
         Color var17 = ClickGuiColors.a(ClickGuiColors.e, var8);
         Color var18 = ClickGuiColors.a(ClickGuiColors.f, var8);
         var2.a(var13, var14, var9, var10, 9.5F * var7, var17, var17, var18, var18, var1);
         if (var7 > 0.1F) {
            var1.push();
            var1.translate(var11, var12, 0.0F);
            var1.scale(var7, var7, 1.0F);
            var1.translate(-var11, -var12, 0.0F);
            int var19 = (int)(this.k + 12.0F);
            int var20 = (int)(this.l + 11.0F);
            float var21 = 13.5F;
            FontRenderer var22 = Fonts.a[12];
            ConfigContextMenu.MenuAction[] var23 = ConfigContextMenu.MenuAction.values();

            for (int var24 = 0; var24 < var23.length; var24++) {
               float var25 = var20 + var24 * var21;
               float var26 = 55.0F;
               float var27 = 7.0F;
               boolean var28 = this.a(var23[var24]);
               boolean var29 = !var28
                  && var7 > 0.5F
                  && MouseUtil.a(
                     var13 + 12.0F * var7 - 5.0F,
                     var14 + 11.0F * var7 + var24 * var21 * var7 - 2.0F,
                     var26 * var7 + 10.0F,
                     var27 * var7 + 4.0F,
                     (double)var3,
                     (double)var4
                  );
               if (var29 != this.q[var24]) {
                  this.p[var24].a(var29 ? 1.0 : 0.0, 0.15000000466026245, Easings.h);
                  this.q[var24] = var29;
               }

               float var30 = (float)this.p[var24].j();
               Color var31;
               if (var28) {
                  var31 = ClickGuiColors.b;
               } else if (var23[var24] == ConfigContextMenu.MenuAction.d) {
                  var31 = ColorUtils.a(ClickGuiColors.Z, ClickGuiColors.b(ClickGuiColors.Z, 30), var30);
               } else {
                  var31 = ColorUtils.a(ClickGuiColors.a, ClickGuiColors.aa, var30);
               }

               var31 = ClickGuiColors.a(var31, var8);
               String var32 = this.b(var23[var24]);
               this.a(var1, var2, var22, var19, var25, 1.0F, var23[var24], var32, var31, var8);
               if (var29) {
                  MouseUtil.g();
               }
            }

            var1.pop();
         }
      }
   }

   private void a(
      MatrixStack var1,
      Render var2,
      FontRenderer var3,
      float var4,
      float var5,
      float var6,
      ConfigContextMenu.MenuAction var7,
      String var8,
      Color var9,
      int var10
   ) {
      float var11 = 8.0F * var6;
      float var12 = var4 + var11 + 4.0F * var6;
      this.a(var1, var2, var4, var5, var11, var7, var9);
      var3.a(var8, var12, var5, var9, var1);
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, ConfigContextMenu.MenuAction var6, Color var7) {
      String var8;
      switch (var6) {
         case a:
            var8 = "\ue920";
            break;
         case b:
            var8 = "\ue922";
            break;
         case c:
            var8 = "\ue909";
            break;
         case d:
            var8 = "\ue924";
            break;
         default:
            return;
      }

      FontRenderer var9 = Fonts.d[14];
      var9.a(var8, var3, var4, var7, var1);
   }

   public boolean a(int var1, int var2) {
      if (this.j && !(this.o.j() < 0.5)) {
         float var3 = 69.5F;
         if (!MouseUtil.a(this.k, this.l, 79.0F, var3, (double)var1, (double)var2)) {
            this.a();
            return true;
         } else {
            float var4 = this.k + 12.0F;
            float var5 = this.l + 11.0F;
            float var6 = 13.5F;
            ConfigContextMenu.MenuAction[] var7 = ConfigContextMenu.MenuAction.values();

            for (int var8 = 0; var8 < var7.length; var8++) {
               float var9 = var5 + var8 * var6;
               float var10 = 55.0F;
               float var11 = 7.0F;
               if (MouseUtil.a(var4 - 5.0F, var9 - 2.0F, var10 + 10.0F, var11 + 4.0F, (double)var1, (double)var2)) {
                  if (this.a(var7[var8])) {
                     return true;
                  }

                  if (this.r != null) {
                     this.r.accept(var7[var8]);
                  }

                  this.a();
                  return true;
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public boolean b(int var1, int var2) {
      if (!this.j) {
         return false;
      } else {
         float var3 = 69.5F;
         return MouseUtil.a(this.k, this.l, 79.0F, var3, (double)var1, (double)var2);
      }
   }

   @Environment(EnvType.CLIENT)
   public static enum MenuAction {
      a("Сохранить в"),
      b("Поделиться"),
      c("Переименовать"),
      d("Удалить");

      private final String e;

      private MenuAction(String var3) {
         this.e = var3;
      }

      public String a() {
         return this.e;
      }

      private static ConfigContextMenu.MenuAction[] b() {
         return new ConfigContextMenu.MenuAction[]{a, b, c, d};
      }
   }
}
