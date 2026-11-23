package pulse.ui.clickgui.menu.events;

import java.awt.Color;
import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.util.math.MatrixStack;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.ui.clickgui.common.OverlayElement;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;

@Environment(EnvType.CLIENT)
public class EventItemElement {
   public static final float a = 36.5F;
   private static final float b = 6.5F;
   private static final float c = 1.5F;
   private static final float d = 19.0F;
   private static final float e = 2.0F;
   private static final float f = 6.5F;
   private static final float g = 9.0F;
   private static final float h = -6.0F;
   private static final float i = 19.0F;
   private static final float j = 5.0F;
   private final EventEntry k;
   private final Animation l = new Animation();
   private final Animation m = new Animation();
   private boolean n = false;
   private boolean o = false;
   private Consumer<EventEntry> p;

   public EventItemElement(EventEntry var1) {
      this.k = var1;
   }

   public EventEntry a() {
      return this.k;
   }

   public void a(Consumer<EventEntry> var1) {
      this.p = var1;
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8) {
      this.l.a();
      this.m.a();
      int var9 = (int)(255.0F * var8);
      boolean var10 = OverlayElement.a().b();
      boolean var11 = !var10 && MouseUtil.a(var3, var4, var5, 36.5F, (double)var6, (double)var7);
      float var12 = var3 + var5 - 9.0F - 19.0F;
      float var13 = var4 + 8.75F + 0.7F;
      boolean var14 = !var10 && MouseUtil.a(var12, var13, 19.0F, 19.0F, (double)var6, (double)var7);
      if (var10 && this.n) {
         this.l.a(0.0, 0.15000000004839273, Easings.h);
         this.n = false;
      } else if (!var10 && var11 != this.n) {
         this.l.a(var11 ? 1.0 : 0.0, 0.15000000004839273, Easings.h);
         this.n = var11;
      }

      if (var10 && this.o) {
         this.m.a(0.0, 0.15000000004839273, Easings.h);
         this.o = false;
      } else if (!var10 && var14 != this.o) {
         this.m.a(var14 ? 1.0 : 0.0, 0.15000000004839273, Easings.h);
         this.o = var14;
      }

      float var15 = (float)this.l.j();
      Color var16 = new Color(17, 17, 22);
      Color var17 = new Color(14, 14, 19);
      Color var18 = new Color(22, 22, 29);
      Color var19 = ColorUtils.a(var16, ClickGuiColors.g, var15);
      Color var20 = ColorUtils.a(var17, ClickGuiColors.h, var15);
      var19 = ClickGuiColors.a(var19, var9);
      var20 = ClickGuiColors.a(var20, var9);
      var2.a(var3 - 0.5F, var4 - 0.5F, var5 + 1.0F, 37.5F, 6.5F, var18, var18, var18, var18, var1);
      var2.a(var3, var4, var5, 36.5F, 6.5F, var19, var19, var20, var20, var1);
      float var21 = var3 + 6.5F;
      FontRenderer var22 = Fonts.a[11];
      FontRenderer var23 = Fonts.a[15];
      float var24 = var21 + 3.0F;
      String var25;
      String var26;
      if (this.k.d() == EventEntry.EventType.b) {
         var25 = String.valueOf(this.k.c());
         var26 = this.k.b();
      } else {
         var25 = this.k.k();
         var26 = this.k.m();
      }

      float var27 = var22.b(var25);
      float var28 = var23.b(var26);
      float var29 = var27 + -6.0F + var28 - 8.0F;
      float var30 = var4 + (36.5F - var29) / 2.0F;
      float var32 = var30 + var27 + -6.0F;
      Color var33 = ClickGuiColors.a(ClickGuiColors.b, var9);
      Color var34 = ClickGuiColors.a(ClickGuiColors.a, var9);
      var22.a(var25, var24, var30, var33, var1);
      var23.a(var26, var24, var32, var34, var1);
      String var35 = this.k.j();
      float var36 = var22.a(var35);
      float var37 = var12 - 5.0F - var36;
      float var38 = var4 + 18.25F - var22.b(var35) / 4.0F;
      var22.a(var35, var37, var38, var33, var1);
      this.a(var1, var2, (int)var12, (int)var13, var8);
      if (var14 && !var10) {
         MouseUtil.g();
      }
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5) {
      int var6 = (int)(255.0F * var5);
      float var7 = (float)this.m.j();
      Color var8 = ColorUtils.a(ClickGuiColors.f, ClickGuiColors.I, var7);
      Color var9 = ColorUtils.a(ClickGuiColors.e, ClickGuiColors.K, var7);
      var8 = ClickGuiColors.a(var8, var6);
      var9 = ClickGuiColors.a(var9, var6);
      Color var10 = new Color(19, 19, 25);
      var2.a(var3 - 0.5F, var4 - 0.5F, 20.0F, 20.0F, 6.0F, var10, var10, var10, var10, var1);
      var2.a(var3, var4, 19.0F, 19.0F, 6.0F, var8, var8, var9, var9, var1);
      Color var11 = ColorUtils.a(ClickGuiColors.b, ClickGuiColors.O, var7);
      var11 = ClickGuiColors.a(var11, var6);
      FontRenderer var12 = Fonts.d[12];
      float var13 = var12.a("\ue91a");
      float var14 = var12.b("\ue91a");
      float var15 = var3 + (19.0F - var13) / 2.0F;
      float var16 = var4 + (19.0F - var14) / 2.0F + 2.5F;
      var12.a("\ue91a", var15, var16, var11, var1);
   }

   public boolean a(float var1, float var2, float var3, int var4, int var5) {
      float var6 = var1 + var3 - 9.0F - 19.0F;
      float var7 = var2 + 8.75F;
      if (MouseUtil.a(var6, var7, 19.0F, 19.0F, (double)var4, (double)var5)) {
         if (this.p != null) {
            this.p.accept(this.k);
         }

         return true;
      } else {
         return false;
      }
   }
}
