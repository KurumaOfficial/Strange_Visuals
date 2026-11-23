package pulse.ui.clickgui.common.toggle;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.ui.clickgui.common.provider.ToggleEntry;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;

@Environment(EnvType.CLIENT)
public class ModuleEntryRenderer {
   private static final float a = 9.5F;
   private static final float b = 11.0F;
   private static final float c = 18.0F;
   private static final float d = 10.0F;
   private static final float e = 5.0F;
   private static final float f = 12.0F;
   private static final float g = 4.0F;
   private static final Color h = ClickGuiColors.C;
   private static final Color i = ClickGuiColors.D;
   private static final Color j = ClickGuiColors.N;
   private final Map<ToggleEntry, ModuleEntryRenderer.EntryAnimations> k = new HashMap<>();

   public void a(ToggleEntry var1) {
      if (!this.k.containsKey(var1)) {
         ModuleEntryRenderer.EntryAnimations var2 = new ModuleEntryRenderer.EntryAnimations();
         var2.a.d(var1.b() ? 1.0 : 0.0);
         var2.g = var1.b();
         this.k.put(var1, var2);
      }
   }

   public ModuleEntryRenderer.RenderResult a(
      MatrixStack var1,
      Render var2,
      ToggleEntry var3,
      float var4,
      float var5,
      float var6,
      float var7,
      int var8,
      int var9,
      boolean var10,
      boolean var11,
      boolean var12,
      boolean var13
   ) {
      this.a(var3);
      ModuleEntryRenderer.EntryAnimations var14 = this.k.get(var3);
      FontRenderer var15 = Fonts.b[14];
      float var16 = var4 + var6 - 11.0F - 18.0F;
      float var17 = var5 + var7 / 2.0F - 5.0F;
      float var18 = var16 - 4.0F - 12.0F;
      float var19 = var5 + var7 / 2.0F - 6.0F - 0.5F;
      boolean var20 = var3.g() || var3.h();
      boolean var21 = !var10 && !var11 && MouseUtil.a(var4, var5, var6, var7, (double)var8, (double)var9);
      boolean var22 = var20 && !var10 && MouseUtil.a(var18, var19, 12.0F, 12.0F, (double)var8, (double)var9) && var21;
      boolean var23 = var21 && !var22;
      boolean var24 = var20 && (var21 || var11) && var3.d();
      boolean var25 = var13 && !var12;
      boolean var26 = !var13 && var12;
      if (!var20) {
         if (var21 != var14.e) {
            var14.b.a(var21 ? 1.0 : 0.0, 0.15000007945732344, Easings.h);
            var14.e = var21;
         }
      } else if (var13) {
         if (var11) {
            if (var25) {
               var14.b.a(0.0, 0.15000007945732344, Easings.h);
               var14.d.a(1.0, 0.15000007945732344, Easings.h);
            }

            var14.c.d(1.0);
         } else if (var25 && var14.e) {
            var14.b.a(0.0, 0.15000007945732344, Easings.h);
            var14.c.a(0.0, 0.20000000095678933, Easings.h);
            var14.e = false;
         }
      } else if (var26) {
         if (var21) {
            var14.b.a(1.0, 0.15000007945732344, Easings.h);
            var14.c.a(1.0, 0.20000000095678933, Easings.h);
            var14.e = true;
         }

         if (!var22) {
            var14.d.a(0.0, 0.15000007945732344, Easings.h);
            var14.f = false;
         }
      } else if (var24 != var14.e) {
         var14.b.a(var21 ? 1.0 : 0.0, 0.15000007945732344, Easings.h);
         var14.c.a(var21 ? 1.0 : 0.0, 0.20000000095678933, Easings.h);
         var14.e = var24;
      }

      if (var20 && !var11 && var22 != var14.f) {
         var14.d.a(var22 ? 1.0 : 0.0, 0.15000007945732344, Easings.h);
         var14.f = var22;
      }

      boolean var27 = var3.b();
      if (var27 != var14.g) {
         var14.a.a(var27 ? 1.0 : 0.0, 0.20000000095678933, Easings.h);
         var14.g = var27;
      }

      var14.b.a();
      var14.a.a();
      var14.c.a();
      var14.d.a();
      float var28 = (float)var14.b.j();
      float var29 = (float)var14.a.j();
      float var30 = (float)var14.c.j();
      float var31 = (float)var14.d.j();
      this.a(var1, var2, var4, var5, var6, var7, var28);
      Color var32 = ColorUtils.a(ClickGuiColors.b, ClickGuiColors.aa, var29);
      float var33 = var4 + 11.0F;
      float var34 = var5 + var7 / 2.0F - var15.b(var3.a()) / 4.0F;
      var15.a(var3.a(), (int)var33, (int)var34, var32, var1);
      if (var20 && var30 > 0.01F) {
         this.a(var1, var2, var18, var19, var30, var31, var3);
      }

      this.a(var1, var2, var16, var17, var29);
      return new ModuleEntryRenderer.RenderResult(var23, var22, var18, var19);
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, float var7) {
      float var8 = 1.0F;
      Color var9 = ClickGuiColors.b(ClickGuiColors.q, (int)(var7 * 10.0F));
      Color var10 = ClickGuiColors.b(ClickGuiColors.r, (int)(var7 * 10.0F));
      var2.a(var3 - var8 / 2.0F, var4 - var8 / 2.0F, var5 + var8, var6 + var8, 9.5F, var9, var9, var10, var10, var1);
      int var11 = (int)(var7 * 5.0F);
      Color var12 = ClickGuiColors.b(ClickGuiColors.e, var11);
      Color var13 = ClickGuiColors.b(ClickGuiColors.e, var11);
      var2.a(var3, var4, var5, var6, 9.5F, var12, var12, var13, var13, var1);
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, ToggleEntry var7) {
      Color var8 = ColorUtils.a(ClickGuiColors.b, j, var6);
      int var9 = (int)(255.0F * var5);
      Color var10 = ClickGuiColors.a(var8, var9);
      FontRenderer var11 = Fonts.d[24];
      var11.a("\ue900", var3, var4, var10, var1);
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5) {
      float var6 = 9.0F;
      float var7 = 18.0F - var6 - 1.0F;
      float var8 = var3 + 0.5F + var7 * var5;
      float var9 = var4 + 0.5F;
      if (var5 > 0.01F) {
         var2.a(var3 + 1.0F, var4 - 3.0F, 8.0F, ClickGuiColors.a(ClickGuiColors.E, (int)(255.0F * var5 * 0.5F)), var1);
      }

      Color var10 = ColorUtils.a(ClickGuiColors.q, h, var5);
      Color var11 = ColorUtils.a(ClickGuiColors.r, i, var5);
      var2.a(var3 - 0.5F, var4 - 0.5F, 19.0F, 11.0F, 5.0F, var10, var10, var11, var11, var1);
      Color var12 = ColorUtils.a(ClickGuiColors.f, ClickGuiColors.y, var5);
      Color var13 = ColorUtils.a(ClickGuiColors.H, ClickGuiColors.z, var5);
      var2.a(var3, var4, 18.0F, 10.0F, 5.0F, var12, var12, var13, var13, var1);
      Color var14 = ColorUtils.a(ClickGuiColors.b, ClickGuiColors.a, var5);
      var2.a(var8, var9, var6, var6, var6, var14, var1);
   }

   public static float a() {
      return 18.0F;
   }

   public static float b() {
      return 11.0F;
   }

   public static float c() {
      return 12.0F;
   }

   public static float d() {
      return 4.0F;
   }

   @Environment(EnvType.CLIENT)
   private static class EntryAnimations {
      final Animation a = new Animation();
      final Animation b = new Animation();
      final Animation c = new Animation();
      final Animation d = new Animation();
      boolean e = false;
      boolean f = false;
      boolean g = false;
   }

   @Environment(EnvType.CLIENT)
   public static class RenderResult {
      public final boolean a;
      public final boolean b;
      public final float c;
      public final float d;

      public RenderResult(boolean var1, boolean var2, float var3, float var4) {
         this.a = var1;
         this.b = var2;
         this.c = var3;
         this.d = var4;
      }
   }
}
