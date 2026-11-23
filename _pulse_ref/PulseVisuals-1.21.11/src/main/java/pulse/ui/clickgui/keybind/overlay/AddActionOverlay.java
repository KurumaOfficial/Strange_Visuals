package pulse.ui.clickgui.keybind.overlay;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.keybind.HoverAnim;
import pulse.ui.clickgui.keybind.KbColors;
import pulse.ui.clickgui.keybind.KbTextInput;
import pulse.ui.clickgui.keybind.KbUtil;
import pulse.ui.clickgui.keybind.KeybindManagerScreen;
import pulse.core.input.KeybindManager;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;

@Environment(EnvType.CLIENT)
public class AddActionOverlay extends Overlay {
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
   private static final float v = 4.0F;
   private static final float w = 2.0F;
   private static final float x = 19.0F;
   private static final String y = "Добавление действия";
   private static final String z = "Выберите действие, которое должно выполняться при нажатии на выбранную кнопку.";
   private final int A;
   private AddActionOverlay.Stage B = AddActionOverlay.Stage.a;
   private KbTextInput C;
   private final Animation D = new Animation();
   private float E;
   private final HoverAnim F = new HoverAnim();
   private final HoverAnim G = new HoverAnim();
   private final HoverAnim H = new HoverAnim();
   private final HoverAnim I = new HoverAnim();

   public AddActionOverlay(KeybindManagerScreen var1, float var2, float var3, int var4) {
      super(var1, var2, var3, KbUtil.ArrowDir.a);
      this.A = var4;
      this.D.d(0.0);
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
      return KbUtil.a(this.i(), "Выберите действие, которое должно выполняться при нажатии на выбранную кнопку.", 112.0F, 2.0F);
   }

   private float m() {
      return 18.0F + this.l();
   }

   private float n() {
      return 6.0F + this.m() + 6.0F + 16.0F + 6.0F;
   }

   private float o() {
      return 47.0F;
   }

   @Override
   protected float a() {
      return 128.0F;
   }

   @Override
   protected float b() {
      this.D.a();
      this.E = this.B == AddActionOverlay.Stage.a ? 0.0F : (float)this.D.j();
      return this.n() + this.E * this.o();
   }

   @Override
   protected void a(MatrixStack var1, Render var2, int var3, int var4, float var5) {
      float var6 = this.g + 8.0F;
      float var7 = this.h + 6.0F;
      FontRenderer var8 = this.k();
      FontRenderer var9 = this.h();
      float var10 = KbUtil.a(var8, "\ue932");
      float var11 = var8.a("\ue932");
      float var12 = KbUtil.a(var9, "Добавление действия");
      var8.a("\ue932", var6, var7 + (16.0F - var10) / 2.0F, KbUtil.a(KbColors.d, var5), var1);
      var9.a("Добавление действия", var6 + var11 + 4.0F, var7 + (16.0F - var12) / 2.0F, KbUtil.a(KbColors.f, var5), var1);
      KbUtil.a(
         var1,
         var2,
         this.i(),
         "Выберите действие, которое должно выполняться при нажатии на выбранную кнопку.",
         var6,
         var7 + 16.0F + 2.0F,
         112.0F,
         2.0F,
         KbUtil.a(KbColors.e, var5)
      );
      float var13 = var7 + this.m() + 6.0F;
      float var14 = 53.0F;
      this.a(var1, var2, var6, var13, var14, var3, var4, var5, "\ue931", "Команда", this.B == AddActionOverlay.Stage.b, this.F);
      this.a(var1, var2, var6 + var14 + 6.0F, var13, var14, var3, var4, var5, "\ue933", "Функция", this.B == AddActionOverlay.Stage.c, this.G);
      if (this.B != AddActionOverlay.Stage.a && this.E > 0.01F) {
         float var15 = var5 * this.E;
         float var16 = var13 + 16.0F + 6.0F;
         KbUtil.a(this.f && KbUtil.a(var3, var4, var6, var16, 112.0F, 19.0F));
         var2.a(var6, var16, 112.0F, 19.0F, 8.0F, KbUtil.a(KbColors.c, var15), var1);
         if (this.C != null) {
            this.C.a(var1, var2, var6, var16, 112.0F, 19.0F, var15);
         }

         float var17 = var16 + 19.0F + 6.0F;
         this.a(var1, var2, var6, var17, 112.0F, var3, var4, var15);
      }
   }

   private void a(
      MatrixStack var1,
      Render var2,
      float var3,
      float var4,
      float var5,
      int var6,
      int var7,
      float var8,
      String var9,
      String var10,
      boolean var11,
      HoverAnim var12
   ) {
      boolean var13 = KbUtil.a(var6, var7, var3, var4, var5, 16.0F);
      KbUtil.a(this.f && var13 && !var11);
      float var14 = var12.a(var13 && !var11);
      Color var15;
      Color var16;
      if (var11) {
         var15 = KbColors.d;
         var16 = KbColors.f;
      } else {
         var15 = KbUtil.a(KbColors.c, KbColors.g, var14);
         var16 = KbUtil.a(KbColors.e, KbColors.f, var14);
      }

      var2.a(var3, var4, var5, 16.0F, 8.0F, KbUtil.a(var15, var8), var1);
      FontRenderer var17 = this.k();
      FontRenderer var18 = this.j();
      float var19 = var17.a(var9);
      float var20 = KbUtil.a(var17, var9);
      float var21 = var18.a(var10);
      float var22 = KbUtil.a(var18, var10);
      float var23 = var19 + 4.0F + var21;
      float var24 = var3 + (var5 - var23) / 2.0F;
      float var25 = var4 + 8.0F;
      var17.a(var9, var24, var25 - var20 / 2.0F, KbUtil.a(var16, var8), var1);
      var18.a(var10, var24 + var19 + 4.0F, var25 - var22 / 2.0F, KbUtil.a(var16, var8), var1);
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8) {
      boolean var9 = this.p();
      float var10 = this.I.a(var9);
      boolean var11 = var9 && KbUtil.a(var6, var7, var3, var4, var5, 16.0F);
      KbUtil.a(this.f && var11);
      float var12 = this.H.a(var11);
      Color var13 = KbUtil.a(KbColors.c, KbColors.g, var12);
      Color var14 = KbUtil.a(KbColors.e, KbColors.f, var12);
      Color var15 = KbUtil.a(KbColors.b, var13, var10);
      Color var16 = KbUtil.a(KbColors.g, var14, var10);
      var2.a(var3, var4, var5, 16.0F, 8.0F, KbUtil.a(var15, var8), var1);
      FontRenderer var17 = this.k();
      FontRenderer var18 = this.j();
      String var19 = "Добавить";
      float var20 = var17.a("\ue929");
      float var21 = KbUtil.a(var17, "\ue929");
      float var22 = var18.a(var19);
      float var23 = KbUtil.a(var18, var19);
      float var24 = var20 + 2.0F + var22;
      float var25 = var3 + (var5 - var24) / 2.0F;
      float var26 = var4 + 8.0F;
      var17.a("\ue929", var25, var26 - var21 / 2.0F, KbUtil.a(var16, var8), var1);
      var18.a(var19, var25 + var20 + 2.0F, var26 - var23 / 2.0F, KbUtil.a(var16, var8), var1);
   }

   @Override
   public boolean a(int var1, int var2, int var3) {
      if (var3 != 0) {
         return false;
      } else {
         float var4 = this.g + 8.0F;
         float var5 = this.h + 6.0F;
         float var6 = var5 + this.m() + 6.0F;
         float var7 = 53.0F;
         if (KbUtil.a(var1, var2, var4, var6, var7, 16.0F)) {
            this.a(AddActionOverlay.Stage.b, true, "Введите команду");
            return true;
         } else if (KbUtil.a(var1, var2, var4 + var7 + 6.0F, var6, var7, 16.0F)) {
            this.a(AddActionOverlay.Stage.c, false, "Введите название");
            return true;
         } else {
            if (this.B != AddActionOverlay.Stage.a) {
               float var8 = var6 + 16.0F + 6.0F;
               if (KbUtil.a(var1, var2, var4, var8, 112.0F, 19.0F)) {
                  if (this.C != null) {
                     this.C.a(true);
                  }

                  return true;
               }

               float var9 = var8 + 19.0F + 6.0F;
               if (KbUtil.a(var1, var2, var4, var9, 112.0F, 16.0F)) {
                  this.q();
                  return true;
               }
            }

            return false;
         }
      }
   }

   private void a(AddActionOverlay.Stage var1, boolean var2, String var3) {
      if (this.B != var1) {
         boolean var4 = this.B == AddActionOverlay.Stage.a;
         this.B = var1;
         this.C = new KbTextInput(var2, var3);
         if (var4) {
            this.D.d(0.0);
            this.D.a(1.0, 0.20000000060754958, Easings.n);
         }
      }
   }

   private boolean p() {
      if (this.C == null) {
         return false;
      } else if (this.B == AddActionOverlay.Stage.b) {
         return !this.C.b().trim().isEmpty();
      } else {
         return this.B == AddActionOverlay.Stage.c ? this.C.d() != null : false;
      }
   }

   private void q() {
      if (this.p()) {
         String var1 = this.C.f();
         if (this.B == AddActionOverlay.Stage.b) {
            KeybindManager.a().a(this.A, var1);
         } else if (this.B == AddActionOverlay.Stage.c) {
            KeybindManager.a().b(this.A, var1);
         }

         this.b.b();
      }
   }

   @Override
   public boolean b(int var1, int var2, int var3) {
      if (this.C == null || !this.C.a()) {
         return false;
      } else if (var1 != 257 && var1 != 335) {
         if (var1 == 258) {
            this.C.e();
            return true;
         } else {
            return this.C.a(var1, var3);
         }
      } else {
         if (this.p()) {
            this.q();
         } else {
            this.C.a(false);
         }

         return true;
      }
   }

   @Override
   public boolean a(char var1, int var2) {
      return this.C != null && this.C.a() ? this.C.a(var1) : false;
   }

   @Environment(EnvType.CLIENT)
   private static enum Stage {
      a,
      b,
      c;

      private static AddActionOverlay.Stage[] a() {
         return new AddActionOverlay.Stage[]{a, b, c};
      }
   }
}
