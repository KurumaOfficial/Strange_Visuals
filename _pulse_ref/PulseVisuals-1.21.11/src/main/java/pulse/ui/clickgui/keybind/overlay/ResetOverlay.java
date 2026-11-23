package pulse.ui.clickgui.keybind.overlay;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.ui.clickgui.keybind.HoverAnim;
import pulse.ui.clickgui.keybind.KbColors;
import pulse.ui.clickgui.keybind.KbUtil;
import pulse.ui.clickgui.keybind.KeybindManagerScreen;
import pulse.core.input.KeybindManager;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;

@Environment(EnvType.CLIENT)
public class ResetOverlay extends Overlay {
   private static final float k = 128.0F;
   private static final float l = 8.0F;
   private static final float m = 112.0F;
   private static final float n = 6.0F;
   private static final float o = 6.0F;
   private static final float p = 16.0F;
   private static final float q = 4.0F;
   private static final float r = 2.0F;
   private static final float s = 2.0F;
   private static final float t = 16.0F;
   private static final float u = 6.0F;
   private static final float v = 25.75F;
   private static final String w = "Сброс настроек";
   private static final String x = "Подтвердите, что вы действительно хотите сбросить все настройки кейбиндов. Вернуть к прошлому состоянию будет невозможно.";
   private final HoverAnim y = new HoverAnim();
   private final HoverAnim z = new HoverAnim();

   public ResetOverlay(KeybindManagerScreen var1, float var2, float var3) {
      super(var1, var2, var3, KbUtil.ArrowDir.a);
   }

   private FontRenderer h() {
      return Fonts.b[16];
   }

   private FontRenderer i() {
      return Fonts.a[12];
   }

   private FontRenderer j() {
      return Fonts.b[12];
   }

   private FontRenderer k() {
      return Fonts.d[16];
   }

   private float l() {
      return KbUtil.a(
         this.i(), "Подтвердите, что вы действительно хотите сбросить все настройки кейбиндов. Вернуть к прошлому состоянию будет невозможно.", 112.0F, 2.0F
      );
   }

   private float m() {
      return 18.0F + this.l();
   }

   private float n() {
      return this.j().a("Сбросить") + 51.5F;
   }

   @Override
   protected float a() {
      return 128.0F;
   }

   @Override
   protected float b() {
      return 6.0F + this.m() + 6.0F + 16.0F + 6.0F;
   }

   @Override
   protected void a(MatrixStack var1, Render var2, int var3, int var4, float var5) {
      float var6 = this.g + 8.0F;
      float var7 = this.h + 6.0F;
      FontRenderer var8 = this.k();
      FontRenderer var9 = this.h();
      float var10 = var8.a("\ue92c");
      float var11 = KbUtil.a(var8, "\ue92c");
      float var12 = KbUtil.a(var9, "Сброс настроек");
      var8.a("\ue92c", var6, var7 + (16.0F - var11) / 2.0F, KbUtil.a(KbColors.i, var5), var1);
      var9.a("Сброс настроек", var6 + var10 + 4.0F, var7 + (16.0F - var12) / 2.0F, KbUtil.a(KbColors.f, var5), var1);
      KbUtil.a(
         var1,
         var2,
         this.i(),
         "Подтвердите, что вы действительно хотите сбросить все настройки кейбиндов. Вернуть к прошлому состоянию будет невозможно.",
         var6,
         var7 + 16.0F + 2.0F,
         112.0F,
         2.0F,
         KbUtil.a(KbColors.e, var5)
      );
      float var13 = var7 + this.m() + 6.0F;
      float var14 = Math.min(this.n(), 82.0F);
      float var15 = var6 + var14 + 6.0F;
      float var16 = 112.0F - var14 - 6.0F;
      boolean var17 = KbUtil.a(var3, var4, var6, var13, var14, 16.0F);
      KbUtil.a(this.f && var17);
      float var18 = this.y.a(var17);
      Color var19 = KbUtil.a(KbColors.i, (0.2F + 0.2F * var18) * var5);
      var2.a(var6, var13, var14, 16.0F, 8.0F, var19, var1);
      FontRenderer var20 = this.j();
      float var21 = KbUtil.a(var20, "Сбросить");
      var20.b("Сбросить", var6 + var14 / 2.0F, var13 + (16.0F - var21) / 2.0F, KbUtil.a(KbColors.i, var5), var1);
      boolean var22 = KbUtil.a(var3, var4, var15, var13, var16, 16.0F);
      KbUtil.a(this.f && var22);
      float var23 = this.z.a(var22);
      Color var24 = KbUtil.a(KbColors.c, KbColors.g, var23);
      Color var25 = KbUtil.a(KbColors.e, KbColors.f, var23);
      var2.a(var15, var13, var16, 16.0F, 8.0F, KbUtil.a(var24, var5), var1);
      float var26 = KbUtil.a(var20, "Отмена");
      var20.b("Отмена", var15 + var16 / 2.0F, var13 + (16.0F - var26) / 2.0F, KbUtil.a(var25, var5), var1);
   }

   @Override
   public boolean a(int var1, int var2, int var3) {
      if (var3 != 0) {
         return false;
      } else {
         float var4 = this.h + 6.0F;
         float var5 = this.g + 8.0F;
         float var6 = var4 + this.m() + 6.0F;
         float var7 = Math.min(this.n(), 82.0F);
         float var8 = var5 + var7 + 6.0F;
         float var9 = 112.0F - var7 - 6.0F;
         if (KbUtil.a(var1, var2, var5, var6, var7, 16.0F)) {
            KeybindManager.a().d();
            this.b.b();
            return true;
         } else if (KbUtil.a(var1, var2, var8, var6, var9, 16.0F)) {
            this.b.a();
            return true;
         } else {
            return false;
         }
      }
   }
}
