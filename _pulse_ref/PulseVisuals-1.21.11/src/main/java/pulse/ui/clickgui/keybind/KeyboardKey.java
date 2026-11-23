package pulse.ui.clickgui.keybind;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.core.input.KeybindManager;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;

@Environment(EnvType.CLIENT)
public class KeyboardKey {
   private static final float h = 8.0F;
   public final String a;
   public final int b;
   public final boolean c;
   public final float d;
   public final float e;
   public final float f;
   public final float g;
   private final Animation i = new Animation();

   public KeyboardKey(String var1, int var2, boolean var3, float var4, float var5, float var6, float var7) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
      this.e = var5;
      this.f = var6;
      this.g = var7;
   }

   public boolean a(float var1, float var2, double var3, double var5, boolean var7) {
      return var7 && this.c && KbUtil.a(var3, var5, var1 + this.d, var2 + this.e, this.f, this.g);
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6, float var7, boolean var8) {
      float var9 = var3 + this.d;
      float var10 = var4 + this.e;
      boolean var11 = this.c && KeybindManager.a().b(this.b);
      boolean var12 = this.a(var3, var4, var5, var6, var8);
      KbUtil.a(var12);
      this.i.a();
      float var13 = var12 ? 1.0F : 0.0F;
      if (Math.abs(this.i.j() - var13) > 0.00100000000045919 && this.i.d()) {
         this.i.a(var13, 0.15000007899150206, Easings.h);
      }

      Color var14;
      Color var15;
      if (var11) {
         var14 = KbColors.d;
         var15 = KbColors.f;
      } else {
         var14 = KbUtil.a(KbColors.b, KbColors.c, (float)this.i.j());
         var15 = KbColors.e;
      }

      var2.a(var9, var10, this.f, this.g, 8.0F, KbUtil.a(var14, var7), var1);
      if (this.a != null && !this.a.isEmpty()) {
         FontRenderer var16 = Fonts.b[12];
         float var17 = KbUtil.a(var16, this.a);
         var16.b(this.a, var9 + this.f / 2.0F, var10 + (this.g - var17) / 2.0F, KbUtil.a(var15, var7), var1);
      }
   }
}
