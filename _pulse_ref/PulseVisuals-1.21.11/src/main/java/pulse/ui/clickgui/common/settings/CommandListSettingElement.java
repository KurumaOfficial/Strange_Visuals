package pulse.ui.clickgui.common.settings;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.ui.clickgui.common.InputFieldElement;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.core.settings.CommandListSetting;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;

@Environment(EnvType.CLIENT)
public class CommandListSettingElement implements SettingElement {
   private static final float a = 20.0F;
   private static final float b = 17.0F;
   private static final float c = 5.0F;
   private static final float d = 8.0F;
   private static final float e = 39.0F;
   private static final float f = 16.0F;
   private static final float g = 20.0F;
   private static final float h = 4.0F;
   private static final float i = 8.0F;
   private static final float j = 5.0F;
   private static final float k = 5.0F;
   private static final float l = 7.5F;
   private static final float m = 8.0F;
   private static final float n = 17.0F;
   private static final float o = 44.0F;
   private final CommandListSetting p;
   private final List<CommandListSettingElement.Row> q = new ArrayList<>();
   private final Animation r = new Animation();
   private boolean s;

   public CommandListSettingElement(CommandListSetting var1) {
      this.p = var1;
   }

   @Override
   public String a() {
      return this.p.l();
   }

   @Override
   public float b() {
      this.f();
      return 20.0F + this.e() + 8.0F + 20.0F + 4.0F;
   }

   @Override
   public boolean d() {
      return this.p.r();
   }

   private float e() {
      return this.q.isEmpty() ? 16.0F : this.q.size() * 39.0F + (this.q.size() - 1) * 8.0F;
   }

   private void f() {
      List var1 = this.p.b();

      while (this.q.size() < var1.size()) {
         this.q.add(new CommandListSettingElement.Row());
      }

      while (this.q.size() > var1.size()) {
         this.q.removeLast();
      }

      for (int var2 = 0; var2 < var1.size(); var2++) {
         CommandListSetting.Entry var3 = (CommandListSetting.Entry)var1.get(var2);
         CommandListSettingElement.Row var4 = this.q.get(var2);
         this.a(var4.a, var3.a());
         this.a(var4.b, String.valueOf(var3.b()));
      }
   }

   private void a(InputFieldElement var1, String var2) {
      if (!var1.d()) {
         if (!var2.equals(var1.b())) {
            var1.b(var2);
         }
      }
   }

   private void a(int var1) {
      List var2 = this.p.b();
      if (var1 >= 0 && var1 < var2.size() && var1 < this.q.size()) {
         CommandListSetting.Entry var3 = (CommandListSetting.Entry)var2.get(var1);
         CommandListSettingElement.Row var4 = this.q.get(var1);
         var3.a(var4.a.b());
         var3.a(var4.b.c());
         this.p.d();
      }
   }

   private float a(float var1, float var2) {
      return var1 + 8.0F * var2;
   }

   private float b(float var1, float var2) {
      return var1 - 16.0F * var2;
   }

   private float a(float var1, int var2, float var3) {
      return var1 + (20.0F + var2 * 47.0F) * var3;
   }

   private float c(float var1, float var2) {
      return var1 + (20.0F + this.e() + 8.0F) * var2;
   }

   private float a(float var1, float var2, float var3) {
      return this.a(var1, var3) + this.b(var2, var3) - 66.0F * var3;
   }

   private float b(float var1, float var2, float var3) {
      return this.a(var1, var3) + this.b(var2, var3) - 17.0F * var3;
   }

   private void a(CommandListSettingElement.Row var1, float var2, float var3, float var4, int var5, float var6) {
      float var7 = this.a(var3, var5, var6);
      float var8 = 17.0F * var6;
      var1.a.a(this.a(var2, var6), var7);
      var1.a.b(this.b(var4, var6), var8);
      var1.b.a(this.a(var2, var4, var6), var7 + 22.0F * var6);
      var1.b.b(44.0F * var6, var8);
   }

   @Override
   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9) {
      this.f();
      this.a(var1, var3, var4, var5, var8, var9);
      if (this.q.isEmpty()) {
         this.b(var1, var3, var4, var5, var8, var9);
      } else {
         for (int var10 = 0; var10 < this.q.size(); var10++) {
            this.a(var1, var2, this.q.get(var10), var3, var4, var5, var10, var6, var7, var8, var9);
         }
      }

      this.b(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   private void a(MatrixStack var1, float var2, float var3, float var4, float var5, float var6) {
      FontRenderer var7 = Fonts.a[14];
      FontRenderer var8 = Fonts.a[12];
      int var9 = (int)(255.0F * var5);
      float var10 = this.a(var2, var6);
      float var11 = this.b(var4, var6);
      float var12 = var3 + 20.0F * var6 / 2.0F;
      this.a(var1, var7, this.a(), var10, var12 - var7.b(this.a()) * var6 / 4.0F - 1.0F, ClickGuiColors.a(ClickGuiColors.a, var9), var6);
      String var13 = String.valueOf(this.q.size());
      this.a(
         var1, var8, var13, var10 + var11 - var8.a(var13) * var6, var12 - var8.b(var13) * var6 / 4.0F - 1.0F, ClickGuiColors.a(ClickGuiColors.b, var9), var6
      );
   }

   private void b(MatrixStack var1, float var2, float var3, float var4, float var5, float var6) {
      FontRenderer var7 = Fonts.a[12];
      String var8 = "Команды не заданы";
      float var9 = this.a(var2, var6);
      float var10 = this.b(var4, var6);
      float var11 = var3 + 28.0F * var6;
      this.a(
         var1,
         var7,
         var8,
         var9 + (var10 - var7.a(var8) * var6) / 2.0F,
         var11 - var7.b(var8) * var6 / 4.0F - 1.0F,
         ClickGuiColors.a(ClickGuiColors.b, (int)(255.0F * var5)),
         var6
      );
   }

   private void a(
      MatrixStack var1,
      Render var2,
      CommandListSettingElement.Row var3,
      float var4,
      float var5,
      float var6,
      int var7,
      int var8,
      int var9,
      float var10,
      float var11
   ) {
      this.a(var3, var4, var5, var6, var7, var11);
      float var12 = 17.0F * var11;
      float var13 = this.a(var5, var7, var11);
      float var14 = this.a(var4, var11);
      float var15 = this.b(var6, var11);
      this.a(var1, var2, var3.c, var3.a.d(), this.a(var3, true), var14, var13, var15, var12, var10, var11);
      var3.a.a(var1, var2, var14, var13, var15, var12, var8, var9, var10);
      float var16 = var13 + 22.0F * var11;
      float var17 = this.a(var4, var6, var11);
      float var18 = 44.0F * var11;
      this.c(var1, var14, var16, var12, var10, var11);
      this.a(var1, var2, var3.d, var3.b.d(), this.a(var3, false), var17, var16, var18, var12, var10, var11);
      var3.b.a(var1, var2, var17, var16, var18, var12, var8, var9, var10);
      this.a(var1, var2, var3, this.b(var4, var6, var11), var16, 17.0F * var11, var12, var8, var9, var10, var11);
   }

   private boolean a(CommandListSettingElement.Row var1, boolean var2) {
      if (var2) {
         boolean var4 = var1.a.d() != var1.f;
         var1.f = var1.a.d();
         return var4;
      } else {
         boolean var3 = var1.b.d() != var1.g;
         var1.g = var1.b.d();
         return var3;
      }
   }

   private void a(
      MatrixStack var1, Render var2, Animation var3, boolean var4, boolean var5, float var6, float var7, float var8, float var9, float var10, float var11
   ) {
      if (var5) {
         var3.a(var4 ? 1.0 : 0.0, 0.19999998572105443, Easings.h);
      }

      var3.a();
      float var12 = (float)var3.j();
      int var13 = (int)(255.0F * var10);
      Color var14 = ClickGuiColors.a(ColorUtils.a(ClickGuiColors.m, ClickGuiColors.y, var12), var13);
      Color var15 = ClickGuiColors.a(ColorUtils.a(ClickGuiColors.r, ClickGuiColors.z, var12), var13);
      var2.a(var6 - 0.5F * var11, var7 - 0.5F * var11, var8 + var11, var9 + var11, 5.0F * var11, var14, var14, var15, var15, var1);
   }

   private void c(MatrixStack var1, float var2, float var3, float var4, float var5, float var6) {
      FontRenderer var7 = Fonts.a[14];
      String var8 = "Интервал, сек";
      this.a(var1, var7, var8, var2, var3 + var4 / 2.0F - var7.b(var8) * var6 / 4.0F - 1.0F, ClickGuiColors.a(ClickGuiColors.a, (int)(255.0F * var5)), var6);
   }

   private void a(
      MatrixStack var1,
      Render var2,
      CommandListSettingElement.Row var3,
      float var4,
      float var5,
      float var6,
      float var7,
      int var8,
      int var9,
      float var10,
      float var11
   ) {
      FontRenderer var12 = Fonts.d[12];
      int var13 = (int)(255.0F * var10);
      boolean var14 = MouseUtil.a(var4, var5, var6, var7, (double)var8, (double)var9);
      if (var14 != var3.h) {
         var3.e.a(var14 ? 1.0 : 0.0, 0.1500000745095124, Easings.h);
         var3.h = var14;
      }

      var3.e.a();
      float var15 = (float)var3.e.j();
      Color var16 = ClickGuiColors.a(ClickGuiColors.m, var13);
      Color var17 = ClickGuiColors.a(ClickGuiColors.r, var13);
      var2.a(var4 - 0.5F * var11, var5 - 0.5F * var11, var6 + var11, var7 + var11, 7.5F * var11, var16, var16, var17, var17, var1);
      Color var18 = ClickGuiColors.a(ColorUtils.a(ClickGuiColors.e, ClickGuiColors.L, var15), var13);
      Color var19 = ClickGuiColors.a(ColorUtils.a(ClickGuiColors.f, ClickGuiColors.M, var15), var13);
      var2.a(var4, var5, var6, var7, 7.5F * var11, var18, var18, var19, var19, var1);
      String var20 = "\ue924";
      this.a(
         var1,
         var12,
         var20,
         var4 + (var6 - var12.a(var20) * var11) / 2.0F,
         var5 + var7 / 2.0F - var12.b(var20) * var11 / 4.0F - 1.0F,
         ClickGuiColors.a(ColorUtils.a(ClickGuiColors.O, ClickGuiColors.Z, var15), var13),
         var11
      );
      if (var14) {
         MouseUtil.g();
      }
   }

   private void b(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9) {
      FontRenderer var10 = Fonts.a[14];
      FontRenderer var11 = Fonts.d[12];
      int var12 = (int)(255.0F * var8);
      float var13 = this.a(var3, var9);
      float var14 = this.b(var5, var9);
      float var15 = this.c(var4, var9);
      float var16 = 20.0F * var9;
      boolean var17 = MouseUtil.a(var13, var15, var14, var16, (double)var6, (double)var7);
      if (var17 != this.s) {
         this.r.a(var17 ? 1.0 : 0.0, 0.1500000745095124, Easings.h);
         this.s = var17;
      }

      this.r.a();
      float var18 = (float)this.r.j();
      Color var19 = ClickGuiColors.a(ColorUtils.a(ClickGuiColors.m, ClickGuiColors.y, var18), var12);
      Color var20 = ClickGuiColors.a(ColorUtils.a(ClickGuiColors.n, ClickGuiColors.z, var18), var12);
      var2.a(var13 - 0.5F * var9, var15 - 0.5F * var9, var14 + var9, var16 + var9, 8.0F * var9, var19, var19, var20, var20, var1);
      int var21 = (int)(var18 * 6.0F);
      Color var22 = ClickGuiColors.a(ClickGuiColors.b(ClickGuiColors.e, var21), var12);
      Color var23 = ClickGuiColors.a(ClickGuiColors.b(ClickGuiColors.f, var21), var12);
      var2.a(var13, var15, var14, var16, 8.0F * var9, var22, var22, var23, var23, var1);
      String var24 = "Добавить команду";
      float var25 = var11.a("\ue91c") * var9;
      float var26 = var10.a(var24) * var9;
      float var27 = 5.0F * var9;
      float var28 = var13 + (var14 - var25 - var27 - var26) / 2.0F;
      float var29 = var15 + var16 / 2.0F;
      Color var30 = ClickGuiColors.a(ColorUtils.a(ClickGuiColors.b, ClickGuiColors.a, var18), var12);
      this.a(var1, var11, "\ue91c", var28, var29 - var11.b("\ue91c") * var9 / 4.0F - 1.0F, var30, var9);
      this.a(var1, var10, var24, var28 + var25 + var27, var29 - var10.b(var24) * var9 / 4.0F - 1.0F, var30, var9);
      if (var17) {
         MouseUtil.g();
      }
   }

   private void a(MatrixStack var1, FontRenderer var2, String var3, float var4, float var5, Color var6, float var7) {
      var1.push();
      var1.translate(var4, var5, 0.0F);
      var1.scale(var7, var7, 1.0F);
      var1.translate(-var4, -var5, 0.0F);
      var2.a(var3, var4, var5, var6, var1);
      var1.pop();
   }

   @Override
   public boolean a(float var1, float var2, float var3, int var4, int var5) {
      this.f();

      for (int var6 = 0; var6 < this.q.size(); var6++) {
         CommandListSettingElement.Row var7 = this.q.get(var6);
         this.a(var7, var1, var2, var3, var6, 1.0F);
         boolean var8 = var7.a.a(var4, var5);
         boolean var9 = var7.b.a(var4, var5);
         if (var8 || var9) {
            return true;
         }

         float var10 = this.a(var2, var6, 1.0F) + 17.0F + 5.0F;
         if (MouseUtil.a(this.b(var1, var3, 1.0F), var10, 17.0F, 17.0F, (double)var4, (double)var5)) {
            this.g();
            this.p.b(var6);
            this.f();
            return true;
         }
      }

      if (MouseUtil.a(this.a(var1, 1.0F), this.c(var2, 1.0F), this.b(var3, 1.0F), 20.0F, (double)var4, (double)var5)) {
         this.g();
         this.h();
         return true;
      } else {
         return false;
      }
   }

   private void g() {
      for (CommandListSettingElement.Row var2 : this.q) {
         var2.a.c(false);
         var2.b.c(false);
      }
   }

   private void h() {
      this.p.a("", 60);
      this.f();
      if (!this.q.isEmpty()) {
         this.q.getLast().a.c(true);
      }
   }

   @Override
   public boolean a(int var1, int var2, int var3) {
      for (int var4 = 0; var4 < this.q.size(); var4++) {
         CommandListSettingElement.Row var5 = this.q.get(var4);

         for (InputFieldElement var9 : new InputFieldElement[]{var5.a, var5.b}) {
            if (var9.d()) {
               boolean var10 = var9.a(var1, var2, var3);
               if (var10) {
                  this.a(var4);
               }

               return var10;
            }
         }
      }

      return false;
   }

   @Override
   public boolean a(char var1, int var2) {
      for (int var3 = 0; var3 < this.q.size(); var3++) {
         CommandListSettingElement.Row var4 = this.q.get(var3);

         for (InputFieldElement var8 : new InputFieldElement[]{var4.a, var4.b}) {
            if (var8.d()) {
               boolean var9 = var8.a(var1, var2);
               if (var9) {
                  this.a(var3);
               }

               return var9;
            }
         }
      }

      return false;
   }

   @Override
   public boolean a_() {
      for (CommandListSettingElement.Row var2 : this.q) {
         if (var2.a.d() || var2.b.d()) {
            return true;
         }
      }

      return false;
   }

   @Environment(EnvType.CLIENT)
   private static final class Row {
      final InputFieldElement a = a();
      final InputFieldElement b = b();
      final Animation c = new Animation();
      final Animation d = new Animation();
      final Animation e = new Animation();
      boolean f;
      boolean g;
      boolean h;

      static InputFieldElement a() {
         InputFieldElement var0 = new InputFieldElement(InputFieldElement.InputType.a, "/heal");
         var0.a(5.0F);
         var0.a(100);
         var0.b(6.0F);
         return var0;
      }

      static InputFieldElement b() {
         InputFieldElement var0 = new InputFieldElement(InputFieldElement.InputType.b, String.valueOf(60));
         var0.b(true);
         var0.a(5.0F);
         var0.a(4);
         var0.b(4.0F);
         return var0;
      }
   }
}
