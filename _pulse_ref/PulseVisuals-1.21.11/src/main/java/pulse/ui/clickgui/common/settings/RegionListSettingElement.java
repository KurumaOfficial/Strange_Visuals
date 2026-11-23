package pulse.ui.clickgui.common.settings;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.ui.clickgui.common.InputFieldElement;
import pulse.features.modules.utilities.ft.RegionSize;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.core.settings.RegionListSetting;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;

@Environment(EnvType.CLIENT)
public class RegionListSettingElement implements SettingElement {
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
   private static final float n = 6.0F;
   private static final float o = 17.0F;
   private final RegionListSetting p;
   private final List<RegionListSettingElement.Row> q = new ArrayList<>();
   private final Animation r = new Animation();
   private boolean s;

   public RegionListSettingElement(RegionListSetting var1) {
      this.p = var1;
   }

   @Override
   public String a() {
      return this.p.l();
   }

   @Override
   public float b() {
      this.e();
      float var1 = this.q.isEmpty() ? 16.0F : this.q.size() * 39.0F + (this.q.size() - 1) * 8.0F;
      return 20.0F + var1 + 8.0F + 20.0F + 4.0F;
   }

   @Override
   public boolean d() {
      return this.p.r();
   }

   private void e() {
      List var1 = this.p.b();

      while (this.q.size() < var1.size()) {
         this.q.add(new RegionListSettingElement.Row());
      }

      while (this.q.size() > var1.size()) {
         this.q.removeLast();
      }

      for (int var2 = 0; var2 < var1.size(); var2++) {
         RegionListSetting.Entry var3 = (RegionListSetting.Entry)var1.get(var2);
         RegionListSettingElement.Row var4 = this.q.get(var2);
         this.a(var4.a[0], var3.a());
         this.a(var4.a[1], var3.b());
         this.a(var4.a[2], var3.c());
      }
   }

   private void a(InputFieldElement var1, int var2) {
      if (!var1.d()) {
         String var3 = String.valueOf(var2);
         if (!var3.equals(var1.b())) {
            var1.b(var3);
         }
      }
   }

   private void a(int var1) {
      List var2 = this.p.b();
      if (var1 >= 0 && var1 < var2.size() && var1 < this.q.size()) {
         RegionListSetting.Entry var3 = (RegionListSetting.Entry)var2.get(var1);
         RegionListSettingElement.Row var4 = this.q.get(var1);
         var3.a(var4.a[0].c());
         var3.b(var4.a[1].c());
         var3.c(var4.a[2].c());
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
      float var3 = this.q.isEmpty() ? 16.0F : this.q.size() * 39.0F + (this.q.size() - 1) * 8.0F;
      return var1 + (20.0F + var3 + 8.0F) * var2;
   }

   private float d(float var1, float var2) {
      return (this.b(var1, var2) - 10.0F * var2) / 3.0F;
   }

   private float e(float var1, float var2) {
      return this.b(var1, var2) - 5.0F * var2 - 17.0F * var2;
   }

   private void a(RegionListSettingElement.Row var1, float var2, float var3, float var4, int var5, float var6) {
      float var7 = this.d(var4, var6);
      float var8 = 17.0F * var6;
      float var9 = this.a(var3, var5, var6);
      float var10 = this.a(var2, var6);
      float var11 = var7 + 5.0F * var6;

      for (int var12 = 0; var12 < 3; var12++) {
         var1.a[var12].a(var10 + var11 * var12, var9);
         var1.a[var12].b(var7, var8);
      }
   }

   @Override
   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8, float var9) {
      this.e();
      this.a(var1, var3, var4, var5, var8, var9);
      if (this.q.isEmpty()) {
         this.b(var1, var3, var4, var5, var8, var9);
      } else {
         List var10 = this.p.b();

         for (int var11 = 0; var11 < this.q.size(); var11++) {
            this.a(var1, var2, this.q.get(var11), (RegionListSetting.Entry)var10.get(var11), var3, var4, var5, var11, var6, var7, var8, var9);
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
      String var8 = "Регионы не заданы";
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
      RegionListSettingElement.Row var3,
      RegionListSetting.Entry var4,
      float var5,
      float var6,
      float var7,
      int var8,
      int var9,
      int var10,
      float var11,
      float var12
   ) {
      this.a(var3, var5, var6, var7, var8, var12);
      float var13 = this.d(var7, var12);
      float var14 = 17.0F * var12;
      float var15 = this.a(var6, var8, var12);
      float var16 = this.a(var5, var12);
      float var17 = var13 + 5.0F * var12;

      for (int var18 = 0; var18 < 3; var18++) {
         this.a(var1, var2, var3, var18, var16 + var17 * var18, var15, var13, var14, var11, var12);
         var3.a[var18].a(var1, var2, var16 + var17 * var18, var15, var13, var14, var9, var10, var11);
      }

      float var19 = var15 + 22.0F * var12;
      this.a(var1, var2, var3, var4, var16, var19, this.e(var7, var12), var14, var9, var10, var11, var12);
      this.a(var1, var2, var3, var16 + this.b(var7, var12) - 17.0F * var12, var19, 17.0F * var12, var14, var9, var10, var11, var12);
   }

   private void a(
      MatrixStack var1, Render var2, RegionListSettingElement.Row var3, int var4, float var5, float var6, float var7, float var8, float var9, float var10
   ) {
      boolean var11 = var3.a[var4].d();
      if (var11 != var3.c[var4]) {
         var3.b[var4].a(var11 ? 1.0 : 0.0, 0.20000000005824375, Easings.h);
         var3.c[var4] = var11;
      }

      var3.b[var4].a();
      float var12 = (float)var3.b[var4].j();
      int var13 = (int)(255.0F * var9);
      Color var14 = ClickGuiColors.a(ColorUtils.a(ClickGuiColors.m, ClickGuiColors.y, var12), var13);
      Color var15 = ClickGuiColors.a(ColorUtils.a(ClickGuiColors.r, ClickGuiColors.z, var12), var13);
      var2.a(var5 - 0.5F * var10, var6 - 0.5F * var10, var7 + var10, var8 + var10, 5.0F * var10, var14, var14, var15, var15, var1);
   }

   private void a(
      MatrixStack var1,
      Render var2,
      RegionListSettingElement.Row var3,
      RegionListSetting.Entry var4,
      float var5,
      float var6,
      float var7,
      float var8,
      int var9,
      int var10,
      float var11,
      float var12
   ) {
      FontRenderer var13 = Fonts.a[14];
      FontRenderer var14 = Fonts.a[12];
      FontRenderer var15 = Fonts.d[12];
      int var16 = (int)(255.0F * var11);
      boolean var17 = MouseUtil.a(var5, var6, var7, var8, (double)var9, (double)var10);
      if (var17 != var3.f) {
         var3.d.a(var17 ? 1.0 : 0.0, 0.15000008017377872, Easings.h);
         var3.f = var17;
      }

      var3.d.a();
      float var18 = (float)var3.d.j();
      Color var19 = ClickGuiColors.a(ClickGuiColors.m, var16);
      Color var20 = ClickGuiColors.a(ClickGuiColors.r, var16);
      var2.a(var5 - 0.5F * var12, var6 - 0.5F * var12, var7 + var12, var8 + var12, 7.5F * var12, var19, var19, var20, var20, var1);
      int var21 = (int)(var18 * 5.0F);
      Color var22 = ClickGuiColors.a(ClickGuiColors.b(ClickGuiColors.e, var21), var16);
      Color var23 = ClickGuiColors.a(ClickGuiColors.b(ClickGuiColors.f, var21), var16);
      var2.a(var5, var6, var7, var8, 7.5F * var12, var22, var22, var23, var23, var1);
      RegionSize var24 = RegionSize.a(var4.d());
      String var25 = var24.c();
      String var26 = var24.d() + "×" + var24.d();
      String var27 = "\ue902";
      float var28 = 6.0F * var12;
      float var29 = var6 + var8 / 2.0F;
      this.a(var1, var13, var25, var5 + var28, var29 - var13.b(var25) * var12 / 4.0F - 1.0F, ClickGuiColors.a(ClickGuiColors.a, var16), var12);
      float var30 = var15.a(var27) * var12;
      float var31 = var5 + var7 - var28 - var30;
      this.a(
         var1,
         var15,
         var27,
         var31,
         var29 - var15.b(var27) * var12 / 4.0F - 1.0F,
         ClickGuiColors.a(ColorUtils.a(ClickGuiColors.O, ClickGuiColors.a, var18), var16),
         var12
      );
      float var32 = var14.a(var26) * var12;
      this.a(var1, var14, var26, var31 - 6.0F * var12 - var32, var29 - var14.b(var26) * var12 / 4.0F - 1.0F, ClickGuiColors.a(ClickGuiColors.b, var16), var12);
      if (var17) {
         MouseUtil.g();
      }
   }

   private void a(
      MatrixStack var1,
      Render var2,
      RegionListSettingElement.Row var3,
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
      if (var14 != var3.g) {
         var3.e.a(var14 ? 1.0 : 0.0, 0.15000008017377872, Easings.h);
         var3.g = var14;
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
         this.r.a(var17 ? 1.0 : 0.0, 0.15000008017377872, Easings.h);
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
      String var24 = "Добавить регион";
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
      this.e();
      float var6 = this.a(var1, 1.0F);
      float var7 = this.b(var3, 1.0F);

      for (int var8 = 0; var8 < this.q.size(); var8++) {
         RegionListSettingElement.Row var9 = this.q.get(var8);
         this.a(var9, var1, var2, var3, var8, 1.0F);
         boolean var10 = false;

         for (InputFieldElement var14 : var9.a) {
            var10 |= var14.a(var4, var5);
         }

         if (var10) {
            return true;
         }

         float var15 = this.a(var2, var8, 1.0F) + 17.0F + 5.0F;
         if (MouseUtil.a(var6, var15, this.e(var3, 1.0F), 17.0F, (double)var4, (double)var5)) {
            this.f();
            this.a(var8, true);
            return true;
         }

         if (MouseUtil.a(var6 + var7 - 17.0F, var15, 17.0F, 17.0F, (double)var4, (double)var5)) {
            this.f();
            this.p.a(var8);
            this.e();
            return true;
         }
      }

      if (MouseUtil.a(var6, this.c(var2, 1.0F), var7, 20.0F, (double)var4, (double)var5)) {
         this.f();
         this.g();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean b(float var1, float var2, float var3, int var4, int var5) {
      this.e();
      float var6 = this.a(var1, 1.0F);

      for (int var7 = 0; var7 < this.q.size(); var7++) {
         float var8 = this.a(var2, var7, 1.0F) + 17.0F + 5.0F;
         if (MouseUtil.a(var6, var8, this.e(var3, 1.0F), 17.0F, (double)var4, (double)var5)) {
            this.a(var7, false);
            return true;
         }
      }

      return false;
   }

   private void f() {
      for (RegionListSettingElement.Row var2 : this.q) {
         for (InputFieldElement var6 : var2.a) {
            var6.c(false);
         }
      }
   }

   private void a(int var1, boolean var2) {
      List var3 = this.p.b();
      if (var1 >= 0 && var1 < var3.size()) {
         RegionListSetting.Entry var4 = (RegionListSetting.Entry)var3.get(var1);
         RegionSize var5 = RegionSize.a(var4.d());
         var4.d((var2 ? var5.e() : var5.f()).b());
         this.p.d();
      }
   }

   private void g() {
      BlockPos var1 = BlockPos.ORIGIN;
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player != null) {
         var1 = var2.player.getBlockPos();
      }

      this.p.a(var1.getX(), var1.getY(), var1.getZ(), RegionSize.a.b());
      this.e();
   }

   @Override
   public boolean a(int var1, int var2, int var3) {
      for (int var4 = 0; var4 < this.q.size(); var4++) {
         for (InputFieldElement var8 : this.q.get(var4).a) {
            if (var8.d()) {
               boolean var9 = var8.a(var1, var2, var3);
               if (var9) {
                  this.a(var4);
               }

               return var9;
            }
         }
      }

      return false;
   }

   @Override
   public boolean a(char var1, int var2) {
      for (int var3 = 0; var3 < this.q.size(); var3++) {
         for (InputFieldElement var7 : this.q.get(var3).a) {
            if (var7.d()) {
               boolean var8 = var7.a(var1, var2);
               if (var8) {
                  this.a(var3);
               }

               return var8;
            }
         }
      }

      return false;
   }

   @Override
   public boolean a_() {
      for (RegionListSettingElement.Row var2 : this.q) {
         for (InputFieldElement var6 : var2.a) {
            if (var6.d()) {
               return true;
            }
         }
      }

      return false;
   }

   @Environment(EnvType.CLIENT)
   private static final class Row {
      final InputFieldElement[] a = new InputFieldElement[]{a("X"), a("Y"), a("Z")};
      final Animation[] b = new Animation[]{new Animation(), new Animation(), new Animation()};
      final boolean[] c = new boolean[3];
      final Animation d = new Animation();
      final Animation e = new Animation();
      boolean f;
      boolean g;

      static InputFieldElement a(String var0) {
         InputFieldElement var1 = new InputFieldElement(InputFieldElement.InputType.c, var0);
         var1.b(true);
         var1.a(5.0F);
         var1.a(8);
         var1.b(4.0F);
         return var1;
      }
   }
}
