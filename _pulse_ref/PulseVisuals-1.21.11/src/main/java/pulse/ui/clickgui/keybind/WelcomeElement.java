package pulse.ui.clickgui.keybind;

import java.awt.Color;
import java.util.List;
import java.util.function.Supplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;

@Environment(EnvType.CLIENT)
public class WelcomeElement {
   private static final int a = 16;
   private static final float b = 4.0F;
   private static final float c = 4.0F;
   private static final float d = 220.0F;
   private static final float e = 268.0F;
   private static final float f = 2.0F;
   private static final float g = 2.0F;
   private static final String h = "Добро пожаловать в новый раздел \"Кейбинд менеджер\"";
   private static final String i = "Настраивайте любые функции клиента и команды чата в одно касание. Функция «Быстрый бинд» позволяет мгновенно назначить действие на любую клавишу клавиатуры или мыши. Полная кастомизация для вашего комфорта вместе с Pulse Visuals <3";
   private final String j;
   private final String k;
   private final String l;
   private final Supplier<Boolean> m;
   private final Runnable n;
   private final Animation o = new Animation();
   private final HoverAnim p = new HoverAnim();
   private boolean q;
   private List<String> r;
   private List<String> s;

   private List<String> b() {
      if (this.r == null) {
         this.r = KbUtil.c(this.e(), this.j, 220.0F);
      }

      return this.r;
   }

   private List<String> c() {
      if (this.s == null) {
         this.s = KbUtil.c(this.f(), this.k, 220.0F);
      }

      return this.s;
   }

   private static float a(FontRenderer var0, List<String> var1, float var2) {
      if (var1.isEmpty()) {
         return 0.0F;
      } else {
         float var3 = KbUtil.a(var0);
         return var1.size() * var3 + (var1.size() - 1) * var2;
      }
   }

   private static void a(MatrixStack var0, FontRenderer var1, List<String> var2, float var3, float var4, float var5, Color var6) {
      float var7 = KbUtil.a(var1);
      float var8 = var4;

      for (String var10 : var2) {
         var1.a(var10, var3, var8, var6, var0);
         var8 += var7 + var5;
      }
   }

   public WelcomeElement() {
      this(
         "Добро пожаловать в новый раздел \"Кейбинд менеджер\"",
         "Настраивайте любые функции клиента и команды чата в одно касание. Функция «Быстрый бинд» позволяет мгновенно назначить действие на любую клавишу клавиатуры или мыши. Полная кастомизация для вашего комфорта вместе с Pulse Visuals <3",
         "\ue92d",
         WelcomeState::a,
         WelcomeState::c
      );
   }

   public WelcomeElement(String var1, String var2, String var3, Supplier<Boolean> var4, Runnable var5) {
      this.j = var1;
      this.k = var2;
      this.l = var3;
      this.m = var4;
      this.n = var5;
      this.o.d(1.0);
   }

   public boolean a() {
      return this.q && this.o.d() && this.o.j() < 0.01000000420960647;
   }

   private FontRenderer d() {
      return Fonts.d[16];
   }

   private FontRenderer e() {
      return Fonts.b[16];
   }

   private FontRenderer f() {
      return Fonts.a[12];
   }

   private FontRenderer g() {
      return Fonts.d[16];
   }

   private float[] a(float var1, float var2) {
      FontRenderer var3 = this.d();
      float var4 = var3.a(this.l);
      float var5 = KbUtil.a(var3, this.l);
      float var6 = a(this.e(), this.b(), 2.0F);
      float var7 = a(this.f(), this.c(), 2.0F);
      float var8 = var6 + 4.0F + var7;
      float var9 = Math.max(var5, var8);
      float var10 = var4 + 4.0F + 268.0F;
      float var11 = var1 - var10 / 2.0F;
      return new float[]{var11, var10, var4, var5, var6, var7, var8, var9};
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, int var5, int var6, boolean var7) {
      if (!this.q && this.m.get()) {
         this.q = true;
         this.o.d(0.0);
      }

      this.o.a();
      float var8 = (float)this.o.j();
      if (!this.q || !(var8 < 0.01F)) {
         float[] var9 = this.a(var3, var4);
         float var10 = var9[0];
         float var11 = var9[1];
         float var12 = var9[2];
         float var13 = var9[3];
         float var14 = var9[4];
         float var15 = var9[6];
         float var16 = var9[7];
         float var17 = var10 + var12 + 4.0F;
         float var18 = var4 + (var16 - var15) / 2.0F;
         float var19 = KbUtil.a(this.e());
         float var20 = var18 + (var19 - var13) / 2.0F;
         this.d().a(this.l, var10, var20, KbUtil.a(KbColors.d, var8), var1);
         a(var1, this.e(), this.b(), var17, var18, 2.0F, KbUtil.a(KbColors.f, var8));
         a(var1, this.f(), this.c(), var17, var18 + var14 + 4.0F, 2.0F, KbUtil.a(KbColors.e, var8));
         FontRenderer var21 = this.g();
         float var22 = var21.a("\ue92b");
         float var23 = KbUtil.a(var21, "\ue92b");
         float var24 = var10 + var11 - var22 - 2.0F;
         boolean var26 = var7 && !this.q && KbUtil.a(var5, var6, var24, var4, var22, var23);
         KbUtil.a(var26);
         float var27 = this.p.a(var26);
         Color var28 = KbUtil.a(KbUtil.a(KbColors.l, KbColors.e, var27), var8);
         KbUtil.a(var1, var24 + var22 / 2.0F, var4 + var23 / 2.0F, var23, var28);
      }
   }

   public boolean a(float var1, float var2, int var3, int var4) {
      if (this.q) {
         return false;
      } else {
         float[] var5 = this.a(var1, var2);
         float var6 = var5[0];
         float var7 = var5[1];
         FontRenderer var8 = this.g();
         float var9 = var8.a("\ue92b");
         float var10 = KbUtil.a(var8, "\ue92b");
         float var11 = var6 + var7 - var9 - 2.0F;
         if (KbUtil.a(var3, var4, var11, var2, var9, var10)) {
            this.q = true;
            this.o.a(0.0, 0.25, Easings.h);
            this.n.run();
            return true;
         } else {
            return false;
         }
      }
   }
}
