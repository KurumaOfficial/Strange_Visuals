package pulse.ui.clickgui.keybind.overlay;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.keybind.KbColors;
import pulse.ui.clickgui.keybind.KbUtil;
import pulse.ui.clickgui.keybind.KeybindManagerScreen;
import pulse.core.input.KeyNames;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;

@Environment(EnvType.CLIENT)
public class QuickBindOverlay extends Overlay {
   private static final float k = 128.0F;
   private static final float l = 8.0F;
   private static final float m = 112.0F;
   private static final float n = 6.0F;
   private static final float o = 6.0F;
   private static final float p = 16.0F;
   private static final float q = 4.0F;
   private static final float r = 2.0F;
   private static final float s = 2.0F;
   private static final float t = 19.0F;
   private static final String u = "Быстрый бинд";
   private static final String v = "Нажмите на кнопку / клавишу на которую хотите применить бинд";
   private boolean w;
   private int x;
   private final Animation y = new Animation();
   private boolean z = true;

   public QuickBindOverlay(KeybindManagerScreen var1, float var2, float var3) {
      super(var1, var2, var3, KbUtil.ArrowDir.b);
      this.y.d(0.0);
   }

   private FontRenderer h() {
      return Fonts.b[16];
   }

   private FontRenderer i() {
      return Fonts.a[12];
   }

   private FontRenderer j() {
      return Fonts.b[16];
   }

   private FontRenderer k() {
      return Fonts.d[16];
   }

   private float l() {
      return KbUtil.a(this.i(), "Нажмите на кнопку / клавишу на которую хотите применить бинд", 112.0F, 2.0F);
   }

   private float m() {
      return 18.0F + this.l();
   }

   @Override
   protected float a() {
      return 128.0F;
   }

   @Override
   protected float b() {
      return 6.0F + this.m() + 6.0F + 19.0F + 6.0F;
   }

   @Override
   public boolean d() {
      return !this.w;
   }

   @Override
   public void a(int var1) {
      if (!this.w) {
         if (var1 != 1450 && var1 != 1451) {
            this.w = true;
            this.x = var1;
            this.b.a(new AddActionOverlay(this.b, this.g + this.i / 2.0F, this.h + this.j, var1));
         }
      }
   }

   @Override
   public boolean a(int var1, int var2, int var3) {
      if (var3 == 0 && this.w) {
         float var4 = this.h + 6.0F;
         float var5 = var4 + this.m() + 6.0F;
         float var6 = this.g + 8.0F;
         if (KbUtil.a(var1, var2, var6, var5, 112.0F, 19.0F)) {
            this.w = false;
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   protected void a(MatrixStack var1, Render var2, int var3, int var4, float var5) {
      float var6 = this.g + 8.0F;
      float var7 = this.h + 6.0F;
      FontRenderer var8 = this.k();
      FontRenderer var9 = this.h();
      float var10 = var8.a("\ue92d");
      float var11 = KbUtil.a(var8, "\ue92d");
      float var12 = KbUtil.a(var9, "Быстрый бинд");
      var8.a("\ue92d", var6, var7 + (16.0F - var11) / 2.0F, KbUtil.a(KbColors.e, var5), var1);
      var9.a("Быстрый бинд", var6 + var10 + 4.0F, var7 + (16.0F - var12) / 2.0F, KbUtil.a(KbColors.f, var5), var1);
      KbUtil.a(
         var1,
         var2,
         this.i(),
         "Нажмите на кнопку / клавишу на которую хотите применить бинд",
         var6,
         var7 + 16.0F + 2.0F,
         112.0F,
         2.0F,
         KbUtil.a(KbColors.e, var5)
      );
      float var13 = var7 + this.m() + 6.0F;
      KbUtil.a(this.w && KbUtil.a(var3, var4, var6, var13, 112.0F, 19.0F));
      Color var14 = this.w ? KbColors.d : KbColors.h;
      var2.a(var6, var13, 112.0F, 19.0F, 8.0F, KbUtil.a(var14, var5), var1);
      FontRenderer var15 = this.j();
      String var16 = this.w ? "Кнопка " + KeyNames.a(this.x) : "КЛАВИША / КНОПКА";
      Color var17;
      if (this.w) {
         var17 = KbColors.f;
      } else {
         this.y.a();
         if (this.y.d()) {
            this.z = !this.z;
            this.y.a(this.z ? 1.0 : 0.0, 0.8000000410824815, Easings.i);
         }

         var17 = KbUtil.a(KbColors.g, KbColors.e, (float)this.y.j());
      }

      float var18 = KbUtil.a(var15, var16);
      var15.b(var16, var6 + 56.0F, var13 + (19.0F - var18) / 2.0F, KbUtil.a(var17, var5), var1);
   }
}
