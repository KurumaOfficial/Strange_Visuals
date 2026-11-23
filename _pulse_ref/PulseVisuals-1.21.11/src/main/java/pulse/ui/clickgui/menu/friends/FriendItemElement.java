package pulse.ui.clickgui.menu.friends;

import java.awt.Color;
import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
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
public class FriendItemElement {
   public static final float a = 182.5F;
   public static final float b = 37.0F;
   private static final float c = 9.5F;
   private static final float d = 6.5F;
   private static final float e = 24.0F;
   private static final float f = 5.0F;
   private static final float g = 6.5F;
   private static final float h = -8.0F;
   private static final float i = 13.5F;
   private static final float j = 4.0F;
   private static final float k = 6.5F;
   private final FriendEntry l;
   private final Animation m = new Animation();
   private final Animation n = new Animation();
   private boolean o = false;
   private boolean p = false;
   private Consumer<FriendEntry> q;
   private float r;
   private float s;
   private float t;
   private Identifier u;
   private long v;
   private static final long w = 1000L;

   public FriendItemElement(FriendEntry var1) {
      this.l = var1;
   }

   public FriendEntry a() {
      return this.l;
   }

   public void a(Consumer<FriendEntry> var1) {
      this.q = var1;
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8) {
      this.r = var3;
      this.s = var4;
      this.t = var5;
      this.m.a();
      this.n.a();
      int var9 = (int)(255.0F * var8);
      boolean var10 = OverlayElement.a().b();
      boolean var11 = !var10 && MouseUtil.a(var3, var4, var5, 37.0F, (double)var6, (double)var7);
      float var12 = var3 + var5 - 6.5F - 13.5F;
      float var13 = var4 + 6.5F;
      boolean var14 = !var10 && MouseUtil.a(var12, var13, 13.5F, 13.5F, (double)var6, (double)var7);
      if (var10 && this.o) {
         this.m.a(0.0, 0.15000001565838392, Easings.h);
         this.o = false;
      } else if (!var10 && var11 != this.o) {
         this.m.a(var11 ? 1.0 : 0.0, 0.15000001565838392, Easings.h);
         this.o = var11;
      }

      if (var10 && this.p) {
         this.n.a(0.0, 0.15000001565838392, Easings.h);
         this.p = false;
      } else if (!var10 && var14 != this.p) {
         this.n.a(var14 ? 1.0 : 0.0, 0.15000001565838392, Easings.h);
         this.p = var14;
      }

      float var15 = (float)this.m.j();
      Color var16 = ClickGuiColors.a(ClickGuiColors.m, var9);
      Color var17 = ClickGuiColors.a(ClickGuiColors.n, var9);
      var2.a(var3 - 0.5F, var4 - 0.5F, var5 + 1.0F, 38.0F, 9.5F, var16, var16, var17, var17, var1);
      Color var18 = ColorUtils.a(ClickGuiColors.e, ClickGuiColors.g, var15);
      Color var19 = ColorUtils.a(ClickGuiColors.f, ClickGuiColors.h, var15);
      var18 = ClickGuiColors.a(var18, var9);
      var19 = ClickGuiColors.a(var19, var9);
      var2.a(var3, var4, var5, 37.0F, 9.5F, var18, var18, var19, var19, var1);
      float var20 = var3 + 6.5F;
      float var21 = var4 + 6.5F;
      this.a(var1, var2, var20, var21, var9);
      FontRenderer var22 = Fonts.a[15];
      FontRenderer var23 = Fonts.a[11];
      float var24 = var20 + 24.0F + 6.5F;
      String var25 = this.l.a();
      String var26 = this.l.c();
      float var27 = var22.b(var25);
      float var28 = var23.b(var26);
      float var29 = var27 + -8.0F + var28 - 6.0F;
      float var30 = var4 + (37.0F - var29) / 2.0F;
      float var32 = var30 + var27 + -8.0F;
      Color var33 = ClickGuiColors.a(ClickGuiColors.a, var9);
      Color var34 = ClickGuiColors.a(ClickGuiColors.b, var9);
      var22.a(var25, var24, var30, var33, var1);
      var23.a(var26, var24, var32, var34, var1);
      this.a(var1, var2, var12, var13, var8);
      if (var14 && !var10) {
         MouseUtil.g();
      }
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, int var5) {
      Color var6 = ClickGuiColors.a(ClickGuiColors.m, var5);
      Color var7 = ClickGuiColors.a(ClickGuiColors.n, var5);
      var2.a(var3 - 0.5F, var4 - 0.5F, 25.0F, 25.0F, 5.0F, var6, var6, var7, var7, var1);
      Identifier var8 = this.b();
      if (var8 != null) {
         float var9 = 0.125F;
         float var10 = 0.125F;
         float var11 = 0.125F;
         float var12 = 0.125F;
         Color var13 = ClickGuiColors.a(ClickGuiColors.aa, var5);
         var2.a(var8, var3, var4, 24.0F, 24.0F, 5.0F, var9, var10, var11, var12, var13, var1);
         float var14 = 0.625F;
         float var15 = 0.125F;
         float var16 = 0.125F;
         float var17 = 0.125F;
         var2.a(var8, var3, var4, 24.0F, 24.0F, 5.0F, var14, var15, var16, var17, var13, var1);
      } else {
         Color var18 = ClickGuiColors.a(ClickGuiColors.ac, var5);
         var2.a(var3, var4, 24.0F, 24.0F, 5.0F, var18, var1);
      }
   }

   private Identifier b() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.getNetworkHandler() == null) {
         this.u = null;
         return DefaultSkinHelper.getTexture();
      } else {
         long var2 = System.currentTimeMillis();
         if (this.u != null && var2 - this.v < 1000L) {
            return this.u;
         } else {
            Identifier var4 = DefaultSkinHelper.getTexture();

            for (PlayerListEntry var6 : var1.getNetworkHandler().getPlayerList()) {
               if (var6.getProfile() != null && var6.getProfile().name() != null && var6.getProfile().name().equalsIgnoreCase(this.l.a())) {
                  var4 = var6.getSkinTextures().body().texturePath();
                  break;
               }
            }

            this.u = var4;
            this.v = var2;
            return var4;
         }
      }
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5) {
      int var6 = (int)(255.0F * var5);
      float var7 = (float)this.n.j();
      Color var8 = ClickGuiColors.b(ClickGuiColors.q, var5);
      Color var9 = ClickGuiColors.b(ClickGuiColors.n, var5);
      var2.a(var3 - 0.5F, var4 - 0.5F, 14.5F, 14.5F, 4.0F, var8, var8, var9, var9, var1);
      Color var10 = ColorUtils.a(ClickGuiColors.f, ClickGuiColors.L, var7);
      Color var11 = ColorUtils.a(ClickGuiColors.e, ClickGuiColors.M, var7);
      var10 = ClickGuiColors.a(var10, var6);
      var11 = ClickGuiColors.a(var11, var6);
      var2.a(var3, var4, 13.5F, 13.5F, 4.0F, var10, var10, var11, var11, var1);
      Color var12 = ColorUtils.a(ClickGuiColors.b, ClickGuiColors.Z, var7);
      var12 = ClickGuiColors.a(var12, var6);
      FontRenderer var13 = Fonts.d[15];
      float var14 = 8.0F;
      float var15 = var3 + (13.5F - var14) / 2.0F;
      float var16 = var4 + (13.5F - var14) / 2.0F - 0.5F;
      var13.a("\ue924", var15, var16, var12, var1);
   }

   public boolean a(float var1, float var2, float var3, int var4, int var5) {
      float var6 = var1 + var3 - 6.5F - 13.5F;
      float var7 = var2 + 6.5F;
      if (MouseUtil.a(var6, var7, 13.5F, 13.5F, (double)var4, (double)var5)) {
         if (this.q != null) {
            this.q.accept(this.l);
         }

         return true;
      } else {
         return false;
      }
   }
}
