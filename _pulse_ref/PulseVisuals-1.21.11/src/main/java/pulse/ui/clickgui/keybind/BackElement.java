package pulse.ui.clickgui.keybind;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;

@Environment(EnvType.CLIENT)
public class BackElement {
   private static final float a = 74.0F;
   private static final float b = 8.0F;
   private static final float c = 4.0F;
   private final KeybindManagerScreen d;
   private final Animation e = new Animation();

   public BackElement(KeybindManagerScreen var1) {
      this.d = var1;
   }

   private FontRenderer a() {
      return Fonts.d[16];
   }

   private FontRenderer b() {
      return Fonts.b[16];
   }

   private float[] a(float var1, float var2) {
      FontRenderer var3 = this.a();
      FontRenderer var4 = this.b();
      float var5 = var3.a("\ue92a");
      float var6 = var4.a("Назад");
      float var7 = Math.max(KbUtil.a(var3, "\ue92a"), KbUtil.a(var4, "Назад"));
      float var8 = var1 + 8.0F;
      float var9 = var2 - 74.0F;
      return new float[]{var8, var9, var5 + 4.0F + var6, var7, var5};
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6, float var7, boolean var8) {
      float[] var9 = this.a(var3, var4);
      float var10 = var9[0];
      float var11 = var9[1];
      float var12 = var9[2];
      float var13 = var9[3];
      float var14 = var9[4];
      boolean var15 = var8 && KbUtil.a(var5, var6, var10, var11, var12, var13);
      KbUtil.a(var15);
      this.e.a();
      float var16 = var15 ? 1.0F : 0.0F;
      if (Math.abs(this.e.j() - var16) > 9.99999535435627E-4 && this.e.d()) {
         this.e.a(var16, 0.15000007456426942, Easings.h);
      }

      Color var17 = KbUtil.a(KbColors.e, KbColors.f, (float)this.e.j());
      FontRenderer var18 = this.a();
      FontRenderer var19 = this.b();
      float var20 = KbUtil.a(var18, "\ue92a");
      float var21 = KbUtil.a(var19, "Назад");
      float var22 = var11 + var13 / 2.0F;
      var18.a("\ue92a", var10, var22 - var20 / 2.0F, KbUtil.a(var17, var7), var1);
      var19.a("Назад", var10 + var14 + 4.0F, var22 - var21 / 2.0F, KbUtil.a(var17, var7), var1);
   }

   public boolean a(float var1, float var2, int var3, int var4) {
      float[] var5 = this.a(var1, var2);
      if (KbUtil.a(var3, var4, var5[0], var5[1], var5[2], var5[3])) {
         this.d.c();
         return true;
      } else {
         return false;
      }
   }
}
