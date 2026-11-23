package pulse.ui.clickgui.common.settings;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.core.settings.SeparatorSetting;

@Environment(EnvType.CLIENT)
public class SeparatorSettingElement implements SettingElement {
   public static final float a = 18.0F;
   private static final float b = 8.0F;
   private static final float c = 6.0F;
   private static final float d = 1.0F;
   private final String e;
   private final SeparatorSetting f;

   public SeparatorSettingElement(SeparatorSetting var1) {
      this.f = var1;
      this.e = var1.l();
   }

   public SeparatorSettingElement(String var1) {
      this.f = null;
      this.e = var1;
   }

   @Override
   public String a() {
      return this.e;
   }

   @Override
   public float b() {
      return 18.0F;
   }

   @Override
   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9) {
      FontRenderer var10 = Fonts.a[16];
      float var11 = 18.0F * var9;
      float var12 = 8.0F * var9;
      float var13 = 6.0F * var9;
      float var14 = 1.0F * var9;
      int var15 = (int)(255.0F * var8);
      float var16 = var10.a(this.e) * var9;
      float var17 = var3 + var5 / 2.0F;
      float var18 = var17 - var16 / 2.0F;
      float var19 = var4 + var11 / 2.0F - var10.b(this.e) * var9 / 4.0F;
      Color var20 = ClickGuiColors.a(ClickGuiColors.b, var15 / 1.5F);
      var1.push();
      var1.translate(var18, var19, 0.0F);
      var1.scale(var9, var9, 1.0F);
      var1.translate(-var18, -var19, 0.0F);
      var10.a(this.e, var18, var19, var20, var1);
      var1.pop();
      float var21 = var4 + var11 / 2.0F - var14 / 2.0F;
      Color var22 = ClickGuiColors.a(new Color(20, 20, 28), var15);
      float var23 = var3 + var12;
      float var24 = var18 - var13;
      if (var24 > var23) {
         var2.a(var23, var21, var24 - var23, var14, var22, var1);
      }

      float var25 = var18 + var16 + var13;
      float var26 = var3 + var5 - var12;
      if (var26 > var25) {
         var2.a(var25, var21, var26 - var25, var14, var22, var1);
      }
   }

   @Override
   public boolean a(float var1, float var2, float var3, int var4, int var5) {
      return false;
   }

   @Override
   public boolean d() {
      return this.f == null || this.f.r();
   }
}
