package pulse.ui.clickgui.keybind;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.joml.Quaternionf;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.keybind.overlay.QuickBindOverlay;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.utils.render.TextureRegistry;

@Environment(EnvType.CLIENT)
public class HeaderElement {
   public static final float a = 28.0F;
   private static final float b = 8.0F;
   private static final float c = 4.0F;
   private static final float d = 77.5F;
   private static final float e = 16.0F;
   private static final float f = 61.5F;
   private static final float g = 16.0F;
   private static final float h = 8.0F;
   private static final float i = 2.0F;
   private static final float j = 8.0F;
   private static final double k = 2.400000000120292;
   private final KeybindManagerScreen l;
   private final Animation m = new Animation();

   public HeaderElement(KeybindManagerScreen var1) {
      this.l = var1;
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6, float var7, boolean var8) {
      float var10 = var4 - 28.0F;
      float var11 = 434.0F;
      FontRenderer var12 = Fonts.d[24];
      FontRenderer var13 = Fonts.b[24];
      float var14 = KbUtil.a(var12, "\ue930");
      float var15 = var12.a("\ue930");
      float var16 = KbUtil.a(var13, "Кейбинд менеджер");
      float var17 = var10 + 14.0F;
      var12.a("\ue930", var3 + 8.0F, var17 - var14 / 2.0F, KbUtil.a(KbColors.e, var7), var1);
      var13.a("Кейбинд менеджер", var3 + 8.0F + var15 + 4.0F, var17 - var16 / 2.0F, KbUtil.a(KbColors.f, var7), var1);
      float var18 = var3 + var11 - 77.5F;
      float var19 = var10 + 1.0F;
      KbUtil.a(var1, var2, var18, var19, 77.5F, 28.0F, 16.0F, KbUtil.a(KbColors.a, var7), false, false, true, true);
      Identifier var20 = TextureRegistry.a("vec_rad");
      float var21 = var18 - 8.0F + 1.0F;
      float var22 = var19 + 28.0F - 8.0F;
      float var23 = var21 + 4.0F;
      float var24 = var22 + 4.0F;
      var1.push();
      var1.translate(var23, var24, 0.0F);
      var1.multiply(new Quaternionf().rotationZ((float)Math.toRadians(180.0)));
      var1.translate(-var23, -var24, 0.0F);
      var2.a(var20, var21, var22, 8.0F, 8.0F, KbUtil.a(Color.WHITE, var7), var1);
      var1.pop();
      float var25 = var18 + 8.0F;
      float var26 = var19 + 6.0F;
      KbUtil.a(var8 && KbUtil.a(var5, var6, var25, var26, 61.5F, 16.0F));
      var2.a(var25, var26, 61.5F, 16.0F, 8.0F, KbUtil.a(KbColors.d, var7), var1);
      var2.b(var25, var26, 61.5F, 16.0F, 8.0F, 0.5F, KbUtil.a(KbColors.f, 0.12F * var7), var1);
      this.m.a();
      if (this.m.d()) {
         this.m.d(0.0);
         this.m.a(1.0, 2.400000000120292, Easings.f);
      }

      float var27 = (float)this.m.j();
      KbUtil.a(var1, var2, var25, var26, 61.5F, 16.0F, 8.0F, var27, KbColors.f, 0.39215687F * var7);
      FontRenderer var28 = Fonts.d[16];
      FontRenderer var29 = Fonts.b[12];
      String var30 = "Быстрый бинд";
      float var31 = var28.a("\ue92d");
      float var32 = KbUtil.a(var28, "\ue92d");
      float var33 = var29.a(var30);
      float var34 = KbUtil.a(var29, var30);
      float var35 = var31 + 2.0F + var33;
      float var36 = var25 + (61.5F - var35) / 2.0F;
      float var37 = var26 + 8.0F;
      var28.a("\ue92d", var36, var37 - var32 / 2.0F, KbUtil.a(KbColors.f, var7), var1);
      var29.a(var30, var36 + var31 + 2.0F, var37 - var34 / 2.0F, KbUtil.a(KbColors.f, var7), var1);
   }

   public boolean a(float var1, float var2, int var3, int var4) {
      float var6 = var2 - 28.0F;
      float var7 = 434.0F;
      float var8 = var1 + var7 - 77.5F;
      float var9 = var8 + 8.0F;
      float var10 = var6 + 1.0F + 6.0F;
      if (KbUtil.a(var3, var4, var9, var10, 61.5F, 16.0F)) {
         float var11 = var9 + 61.5F;
         float var12 = var10 + 8.0F;
         this.l.a(new QuickBindOverlay(this.l, var11, var12));
         return true;
      } else {
         return false;
      }
   }
}
