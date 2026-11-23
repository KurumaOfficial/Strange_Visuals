package pulse.ui.clickgui.keybind.overlay;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.keybind.HoverAnim;
import pulse.ui.clickgui.keybind.KbColors;
import pulse.ui.clickgui.keybind.KbUtil;
import pulse.ui.clickgui.keybind.KeybindManagerScreen;
import pulse.core.input.KeyNames;
import pulse.core.input.Keybind;
import pulse.core.input.KeybindManager;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;

@Environment(EnvType.CLIENT)
public class KeyOverlay extends Overlay {
   private static final float k = 8.0F;
   private static final float l = 28.0F;
   private static final float m = 12.0F;
   private static final float n = 6.0F;
   private static final float o = 4.0F;
   private static final float p = 16.0F;
   private static final float q = 4.0F;
   private static final float r = 4.0F;
   private static final float s = 2.0F;
   private static final float t = 25.5F;
   private static final float u = 4.0F;
   private static final float v = 1.0F;
   private static final float w = 12.0F;
   private static final float x = 4.0F;
   private static final float y = 8.0F;
   private final int z;
   private final Animation A = new Animation();
   private final HoverAnim B = new HoverAnim();
   private final HoverAnim C = new HoverAnim();
   private Keybind D;
   private static final float E = 128.0F;
   private static final float F = 192.0F;

   public KeyOverlay(KeybindManagerScreen var1, int var2, float var3, float var4) {
      super(var1, var3, var4, KbUtil.ArrowDir.a);
      this.z = var2;
      this.A.d(KeybindManager.a().b(var2) ? 1.0 : 0.0);
   }

   private FontRenderer h() {
      return Fonts.b[16];
   }

   private FontRenderer i() {
      return Fonts.b[16];
   }

   private FontRenderer j() {
      return Fonts.b[16];
   }

   private FontRenderer k() {
      return Fonts.a[12];
   }

   private FontRenderer l() {
      return Fonts.b[12];
   }

   private FontRenderer m() {
      return Fonts.d[16];
   }

   private String n() {
      return KeyNames.a(this.z);
   }

   private float o() {
      return this.h().a(this.n()) + 12.0F;
   }

   private float p() {
      return this.o() + 4.0F + this.i().a("Клавиша");
   }

   private float q() {
      float var1 = this.m().a("\ue929");
      float var2 = this.l().a("Добавить");
      return 4.0F + var1 + 2.0F + var2 + 4.0F;
   }

   private float r() {
      return 8.0F + this.p() + 8.0F + 4.0F + this.q() + 8.0F;
   }

   private float s() {
      float var1 = 8.0F + this.p() + 8.0F;
      Keybind var2 = this.t();
      float var3 = 0.0F;
      if (var2 != null) {
         var3 = Math.max(this.j().a(var2.h()), this.k().a(var2.i()));
      }

      float var4 = 12.0F + var3 + 4.0F + 12.0F + 4.0F + 8.0F;
      return Math.max(128.0F, Math.min(192.0F, Math.max(var1, var4)));
   }

   private float a(float var1) {
      return Math.max(0.0F, var1 - 4.0F - 4.0F - 12.0F - 4.0F);
   }

   @Override
   protected float a() {
      float var1 = (float)this.A.j();
      return KbUtil.a(this.r(), this.s(), var1);
   }

   @Override
   protected float b() {
      this.A.a();
      float var1 = KeybindManager.a().b(this.z) ? 1.0F : 0.0F;
      if (Math.abs(this.A.j() - var1) > 9.999993965031937E-4 && this.A.d()) {
         this.A.a(var1, 0.20000000607917717, Easings.n);
      }

      return 28.0F + (float)this.A.j() * 33.5F;
   }

   private Keybind t() {
      Keybind var1 = KeybindManager.a().a(this.z);
      if (var1 != null) {
         this.D = var1;
      }

      return var1 != null ? var1 : this.D;
   }

   @Override
   protected void a(MatrixStack var1, Render var2, int var3, int var4, float var5) {
      float var6 = (float)this.A.j();
      float var7 = this.h + 14.0F;
      float var8 = this.o();
      float var9 = this.g + 8.0F;
      float var10 = var7 - 6.0F;
      Color var11 = KbUtil.a(KbColors.g, KbColors.d, var6);
      var2.a(var9, var10, var8, 12.0F, 8.0F, KbUtil.a(var11, var5), var1);
      FontRenderer var12 = this.h();
      float var13 = KbUtil.a(var12, this.n());
      var12.b(this.n(), var9 + var8 / 2.0F, var7 - var13 / 2.0F, KbUtil.a(KbColors.f, var5), var1);
      FontRenderer var14 = this.i();
      float var15 = KbUtil.a(var14, "Клавиша");
      var14.a("Клавиша", var9 + var8 + 4.0F, var7 - var15 / 2.0F, KbUtil.a(KbColors.f, var5), var1);
      if (var6 < 0.999F) {
         float var16 = var5 * (1.0F - var6);
         float var17 = this.q();
         float var18 = this.g + this.i - 8.0F - var17;
         float var19 = var7 - 8.0F;
         boolean var20 = KbUtil.a(var3, var4, var18, var19, var17, 16.0F) && !KeybindManager.a().b(this.z);
         KbUtil.a(this.f && var20);
         float var21 = this.B.a(var20);
         Color var22 = KbUtil.a(KbColors.c, KbColors.g, var21);
         Color var23 = KbUtil.a(KbColors.e, KbColors.f, var21);
         var2.a(var18, var19, var17, 16.0F, 8.0F, KbUtil.a(var22, var16), var1);
         FontRenderer var24 = this.m();
         FontRenderer var25 = this.l();
         float var26 = var24.a("\ue929");
         float var27 = KbUtil.a(var24, "\ue929");
         float var28 = KbUtil.a(var25, "Добавить");
         float var29 = var19 + 8.0F;
         var24.a("\ue929", var18 + 4.0F, var29 - var27 / 2.0F, KbUtil.a(var23, var16), var1);
         var25.a("Добавить", var18 + 4.0F + var26 + 2.0F, var29 - var28 / 2.0F, KbUtil.a(var23, var16), var1);
      }

      if (var6 > 0.001F) {
         float var30 = var5 * var6;
         Keybind var31 = this.t();
         float var32 = this.g + 8.0F;
         float var33 = this.h + 28.0F;
         float var34 = this.i - 16.0F;
         var2.a(var32, var33, var34, 25.5F, 8.0F, KbUtil.a(KbColors.h, var30), var1);
         if (var31 != null) {
            FontRenderer var35 = this.j();
            FontRenderer var37 = this.k();
            float var39 = this.a(var34);
            String var41 = KbUtil.b(var35, var31.h(), var39);
            String var43 = KbUtil.b(var37, var31.i(), var39);
            float var45 = KbUtil.a(var35, var41);
            float var47 = KbUtil.a(var37, var43);
            float var49 = var45 + 1.0F + var47;
            float var50 = var33 + (25.5F - var49) / 2.0F;
            var35.a(var41, var32 + 4.0F, var50, KbUtil.a(KbColors.f, var30), var1);
            var37.a(var43, var32 + 4.0F, var50 + var45 + 1.0F, KbUtil.a(KbColors.e, var30), var1);
         }

         float var36 = var32 + var34 - 4.0F - 12.0F;
         float var38 = var33 + 6.75F;
         boolean var40 = KbUtil.a(var3, var4, var36, var38, 12.0F, 12.0F) && KeybindManager.a().b(this.z);
         KbUtil.a(this.f && var40);
         float var42 = this.C.a(var40);
         Color var44 = KbUtil.a(KbColors.i, KbColors.j, var42);
         var2.a(var36, var38, 12.0F, 12.0F, 8.0F, KbUtil.a(var44, var30), var1);
         FontRenderer var46 = this.m();
         float var48 = KbUtil.a(var46, "\ue92b");
         KbUtil.a(var1, var36 + 6.0F, var38 + 6.0F, var48, KbUtil.a(KbColors.f, var30));
      }
   }

   @Override
   public boolean a(int var1, int var2, int var3) {
      if (var3 != 0) {
         return false;
      } else {
         KeybindManager var4 = KeybindManager.a();
         if (var4.b(this.z)) {
            float var5 = this.g + 8.0F;
            float var6 = this.h + 28.0F;
            float var7 = this.i - 16.0F;
            float var8 = var5 + var7 - 4.0F - 12.0F;
            float var9 = var6 + 6.75F;
            if (KbUtil.a(var1, var2, var8, var9, 12.0F, 12.0F)) {
               var4.c(this.z);
               return true;
            }
         } else {
            float var10 = this.h + 14.0F;
            float var11 = this.q();
            float var12 = this.g + this.i - 8.0F - var11;
            float var13 = var10 - 8.0F;
            if (KbUtil.a(var1, var2, var12, var13, var11, 16.0F)) {
               this.b.a(new AddActionOverlay(this.b, this.g + this.i / 2.0F, this.h + this.j, this.z));
               return true;
            }
         }

         return false;
      }
   }
}
