package pulse.ui.clickgui.menu.friends;

import java.awt.Color;
import java.net.URI;
import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.ClickGuiColors;
import pulse.ui.clickgui.common.OverlayElement;
import pulse.utils.render.Fonts;
import pulse.utils.render.OverlayFramebuffer;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.services.tracker.v2.RemoteTextureLoader;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;
import pulse.utils.render.TextureRegistry;

@Environment(EnvType.CLIENT)
public class FriendProfileOverlay {
   private static final float a = 149.0F;
   private static final float b = 67.0F;
   private static final float c = 12.0F;
   private static final float d = 40.0F;
   private static final float e = 27.0F;
   private static final float f = 18.0F;
   private static final float g = 8.0F;
   private static final float h = 11.0F;
   private static final float i = 4.0F;
   private static final float j = 6.0F;
   private static final float k = -8.0F;
   private static final float l = 3.0F;
   private static final float m = 2.0F;
   private static final float n = 5.0F;
   private static final float o = 2.0F;
   private static final float p = 6.0F;
   private static final float q = 6.0F;
   private static final float r = 4.0F;
   private static final float s = 3.0F;
   private static final int t = 3;
   private static final Color u = new Color(12, 12, 20);
   private static final Color v = new Color(12, 12, 20);
   private static final Color w = new Color(13, 13, 18);
   private static final Color x = new Color(17, 17, 23);
   private static final Color y = new Color(20, 20, 26);
   private static final Color z = new Color(19, 19, 25);
   private static final Color A = new Color(80, 80, 112);
   private static final Color B = new Color(100, 72, 227);
   private static final Color C = new Color(149, 108, 241);
   private static final Color D = new Color(111, 80, 230);
   private static final Color E = new Color(255, 255, 255);
   private static final Color F = new Color(243, 82, 66);
   private static final Color G = new Color(249, 122, 99);
   private static final Color H = new Color(244, 90, 73);
   private static final Color I = new Color(247, 110, 95);
   private static final Color J = new Color(252, 145, 125);
   private static final Color K = new Color(247, 115, 100);
   private static final Color L = new Color(223, 223, 243);
   private static final Color M = new Color(80, 80, 112);
   private static final Color N = new Color(80, 80, 112);
   private static final Color O = new Color(87, 215, 106);
   private static final Color P = new Color(80, 80, 112);
   private static final Color Q = new Color(243, 82, 66);
   private boolean R = false;
   private boolean S = false;
   private float T;
   private float U;
   private CloudFriendEntry V;
   private FriendProfileOverlay.Mode W;
   private final Animation X = new Animation();
   private final OverlayFramebuffer Y = new OverlayFramebuffer();
   private final Animation[] Z = new Animation[3];
   private final boolean[] aa = new boolean[3];
   private Consumer<CloudFriendEntry> ab;
   private Consumer<CloudFriendEntry> ac;
   private Runnable ad;

   public FriendProfileOverlay() {
      for (int var1 = 0; var1 < 3; var1++) {
         this.Z[var1] = new Animation();
         this.aa[var1] = false;
      }
   }

   public void a(Consumer<CloudFriendEntry> var1) {
      this.ab = var1;
   }

   public void b(Consumer<CloudFriendEntry> var1) {
      this.ac = var1;
   }

   public void a(Runnable var1) {
      this.ad = var1;
   }

   public void a(CloudFriendEntry var1, FriendProfileOverlay.Mode var2, int var3, int var4, float var5, float var6) {
      this.V = var1;
      this.W = var2;
      this.R = true;
      this.S = false;
      float var7 = var3;
      float var8 = var4;
      if (var7 + 149.0F > var5) {
         var7 = var5 - 149.0F - 2.0F;
      }

      if (var8 + 67.0F > var6) {
         var8 = var6 - 67.0F - 2.0F;
      }

      if (var7 < 2.0F) {
         var7 = 2.0F;
      }

      if (var8 < 2.0F) {
         var8 = 2.0F;
      }

      this.T = var7;
      this.U = var8;
      this.X.d(0.0);
      this.X.a(1.0, 0.18000002980417024, Easings.h);

      for (int var9 = 0; var9 < 3; var9++) {
         this.Z[var9].d(0.0);
         this.aa[var9] = false;
      }

      OverlayElement.a().d(true);
      MouseUtil.a(this.T, this.U, 149.0F, 67.0F);
   }

   public void a() {
      if (this.R && !this.S) {
         this.S = true;
         this.X.a(0.0, 0.15000001497865015, Easings.h);
         OverlayElement.a().d(false);
         MouseUtil.a();
      }
   }

   public boolean b() {
      return this.R;
   }

   public boolean c() {
      return !this.R || this.X.d() && this.X.j() < 0.010000003500236327;
   }

   public void a(MatrixStack var1, Render var2, int var3, int var4) {
      this.X.a();
      float var5 = (float)this.X.j();
      if (var5 < 0.01F) {
         if (this.R && this.S && this.X.d()) {
            this.R = false;
            this.S = false;
            if (this.ad != null) {
               this.ad.run();
            }
         }
      } else {
         for (int var6 = 0; var6 < 3; var6++) {
            this.Z[var6].a();
         }

         boolean var10 = var5 < 0.99F;
         if (var10) {
            var2.c(this.T - 2.0F, this.U - 2.0F, 153.0F, 71.0F, var1);
         }

         short var7 = 255;
         float var8 = 1.0F;
         Color var9 = ClickGuiColors.a(u, (int)var7);
         var2.a(this.T, this.U, 149.0F, 67.0F, 12.0F, var9, var1);
         this.a(var1, var2, var7, var8);
         this.a(var1, var2, var3, var4, var8);
         if (var10) {
            var2.a(var5, var1);
         }
      }
   }

   private void a(MatrixStack var1, Render var2, int var3, float var4) {
      Identifier var5 = RemoteTextureLoader.a(this.V.h());
      Identifier var6 = var5 != null ? var5 : TextureRegistry.a("friends_overlay_bg");
      if (var6 != null) {
         Color var7 = ClickGuiColors.a(ClickGuiColors.aa, var3);
         if (var5 != null) {
            var2.a(var6, this.T, this.U, 149.0F, 40.0F, 24.0F, 0.0F, 0.0F, 1.0F, 1.0F, var7, var1);
         } else {
            var2.a(var6, this.T, this.U, 149.0F, 40.0F, 24.0F, 0.0F, 1.0F, 1.0F, -1.0F, var7, var1);
         }
      }

      Color var40 = ClickGuiColors.a(v, var3);
      var2.a(this.T - 0.5F, this.U - 0.5F, 27.0F, 41.0F, 4.0F, 0.0F, 4.0F, 0.0F, var40, var40, var40, var40, var1);
      Color var8 = ClickGuiColors.a(v, var3);
      Color var9 = ClickGuiColors.a(new Color(0, 0, 0, 0), 0);
      float var10 = this.T + 27.0F - 3.0F;
      float var11 = 125.0F;
      var2.a(var10, this.U - 0.5F, var11, 41.0F, 0.0F, 0.0F, 0.0F, 0.0F, var8, var9, var8, var9, var1);
      float var12 = this.T + 8.0F;
      float var13 = this.U + 11.0F;
      this.a(var1, var2, var12, var13, var3);
      FontRenderer var14 = Fonts.a[15];
      String var15 = this.V.f();
      String var16 = this.V.k();
      String var17 = var15 != null && !var15.isEmpty() ? var15 : var16;
      String var18 = this.V.l();
      boolean var19 = var17 != null && !var17.isEmpty();
      boolean var20 = var18 != null && !var18.isEmpty();
      FontRenderer var21 = !var19 && var20 ? Fonts.a[15] : Fonts.a[12];
      FontRenderer var22 = !var19 && var20 ? Fonts.d[18] : Fonts.d[14];
      float var23 = !var19 && var20 ? 7.0F : 5.0F;
      float var24 = var12 + 18.0F + 6.0F;
      float var25 = var19 ? var14.b(var17) : 0.0F;
      float var26 = var20 ? var21.b(var18) : 0.0F;
      float var27;
      if (var19 && var20) {
         var27 = var25 + -8.0F + var26 - 6.0F;
      } else if (var19) {
         var27 = var25;
      } else {
         var27 = var26;
      }

      float var28 = this.U + (40.0F - var27) / 2.0F + 0.5F;
      if (!var19 && var20) {
         var28 += 3.0F;
      }

      float var30 = var19 ? var28 + var25 + -8.0F : var28;
      Color var31 = ClickGuiColors.a(L, var3);
      Color var32 = ClickGuiColors.a(M, var3);
      Color var33 = ClickGuiColors.a(N, var3);
      if (var19) {
         var14.a(var17, var24, var28 + 1.0F, var31, var1);
         if (this.W == FriendProfileOverlay.Mode.a) {
            float var34 = var14.a(var17);
            float var35 = var14.b("A");
            float var36 = var24 + var34 + 2.0F;
            float var37 = var28 + var35 / 3.5F - 1.5F + 1.0F;
            Color var38 = ClickGuiColors.a(this.a(this.V.m()), var3);
            var2.a(var36, var37, 3.0F, 3.0F, 3.0F, var38, var1);
         }
      } else if (var20 && this.W == FriendProfileOverlay.Mode.a) {
         float var41 = var21.a(var18);
         float var42 = var23 + 2.0F;
         float var44 = var21.b("A");
         float var46 = var24 + var42 + var41 + 2.0F;
         float var48 = var30 + var44 / 3.5F - 1.5F + 1.0F;
         Color var39 = ClickGuiColors.a(this.a(this.V.m()), var3);
         var2.a(var46, var48, 3.0F, 3.0F, 3.0F, var39, var1);
      }

      if (var20) {
         float var43 = var30 + (var26 - var23) / 2.0F - 0.5F;
         float var45 = var22.a("\ue91e");
         float var47 = var24 + (var23 - var45) / 2.0F;
         float var49 = var43 + (var23 - var22.b("\ue91e")) / 2.0F + 0.5F;
         if (!var19) {
            var49++;
         }

         var22.a("\ue91e", var47, var49, var33, var1);
         float var50 = var24 + var23 + 2.0F;
         var21.a(var18, var50, var30, var32, var1);
      }
   }

   private int d() {
      return this.W != FriendProfileOverlay.Mode.b && this.W != FriendProfileOverlay.Mode.d ? 3 : 2;
   }

   private void a(MatrixStack var1, Render var2, int var3, int var4, float var5) {
      float var6 = this.U + 40.0F;
      float var7 = 27.0F;
      int var8 = this.d();
      float var9 = var7 - 12.0F;
      float var10 = 137.0F - 6.0F * (var8 - 1);
      float var11 = var10 / var8;
      float var12 = var6 + 6.0F;
      boolean var13 = false;

      for (int var14 = 0; var14 < var8; var14++) {
         float var15 = this.T + 6.0F + var14 * (var11 + 6.0F);
         boolean var16 = !var13 && MouseUtil.a(var15, var12, var11, var9, (double)var3, (double)var4);
         if (var16 != this.aa[var14]) {
            this.Z[var14].a(var16 ? 1.0 : 0.0, 0.15000001497865015, Easings.h);
            this.aa[var14] = var16;
         }

         float var17 = (float)this.Z[var14].j();
         this.a(var1, var2, var15, var12, var11, var9, var17, var5, var14);
         if (var16) {
            MouseUtil.g();
         }
      }
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      int var10 = (int)(255.0F * var8);
      boolean var11 = (this.W == FriendProfileOverlay.Mode.b || this.W == FriendProfileOverlay.Mode.d || this.W == FriendProfileOverlay.Mode.c) && var9 == 0;
      Color var12;
      Color var13;
      Color var14;
      Color var15;
      Color var16;
      if (var11) {
         var12 = ColorUtils.a(G, J, var7);
         var13 = ColorUtils.a(H, K, var7);
         Color var19 = ColorUtils.a(F, I, var7);
         var14 = var19;
         var15 = var19;
         var16 = ClickGuiColors.aa;
      } else {
         var12 = ColorUtils.a(y, C, var7);
         var13 = ColorUtils.a(z, D, var7);
         var14 = ColorUtils.a(w, B, var7);
         var15 = ColorUtils.a(x, B, var7);
         var16 = ColorUtils.a(A, E, var7);
      }

      String var17;
      byte var18;
      if (this.W == FriendProfileOverlay.Mode.a) {
         switch (var9) {
            case 0:
               var17 = "\ue924";
               var18 = 14;
               break;
            case 1:
               var17 = "\ue91e";
               var18 = 24;
               break;
            case 2:
               var17 = "\ue91c";
               var18 = 16;
               break;
            default:
               var17 = "";
               var18 = 14;
         }
      } else if (this.W == FriendProfileOverlay.Mode.c) {
         switch (var9) {
            case 0:
               var17 = "\ue927";
               var18 = 24;
               break;
            case 1:
               var17 = "\ue91e";
               var18 = 24;
               break;
            case 2:
               var17 = "\ue928";
               var18 = 24;
               break;
            default:
               var17 = "";
               var18 = 14;
         }
      } else if (this.W == FriendProfileOverlay.Mode.d) {
         switch (var9) {
            case 0:
               var17 = "\ue924";
               var18 = 14;
               break;
            case 1:
               var17 = "\ue91e";
               var18 = 24;
               break;
            case 2:
               var17 = "";
               var18 = 14;
               break;
            default:
               var17 = "";
               var18 = 14;
         }
      } else {
         switch (var9) {
            case 0:
               var17 = "\ue927";
               var18 = 24;
               break;
            case 1:
               var17 = "\ue91e";
               var18 = 24;
               break;
            case 2:
               var17 = "\ue91c";
               var18 = 16;
               break;
            default:
               var17 = "";
               var18 = 14;
         }
      }

      Color var31 = ClickGuiColors.a(var12, var10);
      Color var20 = ClickGuiColors.a(var13, var10);
      Color var21 = ClickGuiColors.a(var14, var10);
      Color var22 = ClickGuiColors.a(var15, var10);
      float var23 = var6 / 2.0F * 0.55F;
      var2.a(var3, var4, var5, var6, var23, var31, var31, var20, var20, var1);
      float var24 = 0.5F;
      var2.a(var3 + var24, var4 + var24, var5 - var24 * 2.0F, var6 - var24 * 2.0F, Math.max(0.0F, var23 - var24), var21, var21, var22, var22, var1);
      FontRenderer var25 = Fonts.d[var18];
      float var26 = var18 / 2.0F;
      float var27 = this.W == FriendProfileOverlay.Mode.b && var9 == 2 ? 1.0F : 0.0F;
      float var28 = var3 + (var5 - var26) / 2.0F + var27;
      float var29 = var4 + (var6 - var26) / 2.0F;
      Color var30 = ClickGuiColors.a(var16, var10);
      var25.a(var17, var28, var29, var30, var1);
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, int var5) {
      Color var6 = ClickGuiColors.a(ClickGuiColors.m, var5);
      Color var7 = ClickGuiColors.a(ClickGuiColors.n, var5);
      var2.a(var3 - 0.5F, var4 - 0.5F, 19.0F, 19.0F, 18.0F, var6, var6, var7, var7, var1);
      Identifier var8 = RemoteTextureLoader.a(this.V.g());
      if (var8 != null) {
         Color var19 = ClickGuiColors.a(ClickGuiColors.aa, var5);
         var2.a(var8, var3, var4, 18.0F, 18.0F, 18.0F, 0.0F, 0.0F, 1.0F, 1.0F, var19, var1);
      } else {
         Identifier var9 = this.e();
         if (var9 != null) {
            float var10 = 0.125F;
            float var11 = 0.125F;
            float var12 = 0.125F;
            float var13 = 0.125F;
            Color var14 = ClickGuiColors.a(ClickGuiColors.aa, var5);
            var2.a(var9, var3, var4, 18.0F, 18.0F, 18.0F, var10, var11, var12, var13, var14, var1);
            float var15 = 0.625F;
            float var16 = 0.125F;
            float var17 = 0.125F;
            float var18 = 0.125F;
            var2.a(var9, var3, var4, 18.0F, 18.0F, 18.0F, var15, var16, var17, var18, var14, var1);
         } else {
            Color var20 = ClickGuiColors.a(ClickGuiColors.ac, var5);
            var2.a(var3, var4, 18.0F, 18.0F, 18.0F, var20, var1);
         }
      }
   }

   private Identifier e() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.getNetworkHandler() != null) {
         for (PlayerListEntry var3 : var1.getNetworkHandler().getPlayerList()) {
            if (var3.getProfile() != null && var3.getProfile().name() != null && var3.getProfile().name().equalsIgnoreCase(this.V.k())) {
               return var3.getSkinTextures().body().texturePath();
            }
         }
      }

      return DefaultSkinHelper.getTexture();
   }

   private Color a(CloudFriendEntry.Status var1) {
      if (var1 == null) {
         return P;
      } else {
         switch (var1) {
            case a:
               return O;
            case c:
               return Q;
            default:
               return P;
         }
      }
   }

   public boolean a(int var1, int var2, int var3) {
      if (!this.R) {
         return false;
      } else {
         boolean var4 = MouseUtil.a(this.T, this.U, 149.0F, 67.0F, (double)var1, (double)var2);
         if (var3 == 0 && var4) {
            float var5 = this.U + 40.0F;
            float var6 = 27.0F;
            int var7 = this.d();
            float var8 = var6 - 12.0F;
            float var9 = 137.0F - 6.0F * (var7 - 1);
            float var10 = var9 / var7;
            float var11 = var5 + 6.0F;

            for (int var12 = 0; var12 < var7; var12++) {
               float var13 = this.T + 6.0F + var12 * (var10 + 6.0F);
               if (MouseUtil.a(var13, var11, var10, var8, (double)var1, (double)var2)) {
                  this.a(var12);
                  return true;
               }
            }

            return true;
         } else if (!var4) {
            this.a();
            return true;
         } else {
            return false;
         }
      }
   }

   private void a(int var1) {
      if (this.V != null) {
         if (var1 == 0) {
            if (this.ab != null) {
               this.ab.accept(this.V);
            }

            this.a();
         } else if (var1 == 1) {
            this.f();
            this.a();
         } else if (var1 == 2) {
            if (this.ac != null) {
               this.ac.accept(this.V);
            }

            this.a();
         }
      }
   }

   private void f() {
      if (this.V != null) {
         String var1 = this.V.l();
         if (var1 != null && !var1.isEmpty()) {
            try {
               Util.getOperatingSystem().open(new URI("https://pulsevisuals.pro/dashboard/user/" + var1));
            } catch (Exception var3) {
            }
         }
      }
   }

   @Environment(EnvType.CLIENT)
   public static enum Mode {
      a,
      b,
      c,
      d;

      private static FriendProfileOverlay.Mode[] a() {
         return new FriendProfileOverlay.Mode[]{a, b, c, d};
      }
   }
}
