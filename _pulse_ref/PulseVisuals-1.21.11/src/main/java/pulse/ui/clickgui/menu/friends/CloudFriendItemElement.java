package pulse.ui.clickgui.menu.friends;

import java.awt.Color;
import java.util.function.BiConsumer;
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
import pulse.services.tracker.v2.RemoteTextureLoader;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;

@Environment(EnvType.CLIENT)
public class CloudFriendItemElement {
   public static final float a = 31.0F;
   private static final float b = 9.5F;
   private static final float c = 8.0F;
   private static final float d = 7.0F;
   private static final float e = 13.0F;
   private static final Identifier f = Identifier.ofVanilla("textures/gui/sprites/hud/heart/container.png");
   private static final Identifier g = Identifier.ofVanilla("textures/gui/sprites/hud/heart/full.png");
   private static final Identifier h = Identifier.ofVanilla("textures/gui/sprites/hud/heart/half.png");
   private static final Identifier i = Identifier.ofVanilla("textures/gui/sprites/hud/heart/absorbing_full.png");
   private static final Identifier j = Identifier.ofVanilla("textures/gui/sprites/hud/heart/absorbing_half.png");
   private static final float k = 6.5F;
   private static final float l = 18.0F;
   private static final float m = 5.0F;
   private static final float n = 5.5F;
   private static final float o = -8.0F;
   private static final float p = 3.0F;
   private static final float q = 2.0F;
   private static final float r = 4.0F;
   private static final float s = 3.0F;
   private static final float t = 2.0F;
   private static final float u = 6.5F;
   private static final float v = 6.0F;
   private static final Color w = new Color(80, 80, 112);
   private static final Color x = new Color(80, 80, 112);
   private static final Color y = new Color(223, 223, 243);
   private static final Color z = new Color(87, 215, 106);
   private static final Color A = new Color(80, 80, 112);
   private static final Color B = new Color(243, 82, 66);
   private static final Color C = new Color(243, 82, 66);
   private static final Color D = new Color(243, 187, 66);
   private static final Color E = new Color(66, 169, 243);
   private static final Color F = new Color(223, 223, 243);
   private static final Color G = new Color(115, 83, 255);
   private final CloudFriendEntry H;
   private final boolean I;
   private final CloudFriendItemElement.PillMode J;
   private final boolean K;
   private final Animation L = new Animation();
   private boolean M = false;
   private BiConsumer<CloudFriendEntry, CloudFriendItemElement.ProfileOpenContext> N;
   private float O;
   private float P;
   private float Q;
   private float R;
   private float S;
   private PlayerListEntry T;
   private boolean U;
   private long V;

   public CloudFriendItemElement(CloudFriendEntry var1, boolean var2, CloudFriendItemElement.PillMode var3, boolean var4) {
      this.H = var1;
      this.I = var2;
      this.J = var3;
      this.K = var4;
   }

   public CloudFriendEntry a() {
      return this.H;
   }

   public float b() {
      return this.H.a() ? 44.0F : 31.0F;
   }

   public void a(BiConsumer<CloudFriendEntry, CloudFriendItemElement.ProfileOpenContext> var1) {
      this.N = var1;
   }

   public void a(MatrixStack var1, Render var2, float var3, float var4, float var5, int var6, int var7, float var8) {
      this.O = var3;
      this.P = var4;
      this.Q = var5;
      this.L.a();
      boolean var9 = OverlayElement.a().b();
      boolean var10 = !var9 && MouseUtil.a(var3, var4, var5, this.b(), (double)var6, (double)var7);
      if (var9 && this.M) {
         this.L.a(0.0, 0.150000012125402, Easings.h);
         this.M = false;
      } else if (!var9 && var10 != this.M) {
         this.L.a(var10 ? 1.0 : 0.0, 0.150000012125402, Easings.h);
         this.M = var10;
      }

      float var11 = (float)this.L.j();
      int var12 = (int)(255.0F * var8);
      if (this.K) {
         float var13 = this.b();
         Color var14 = ClickGuiColors.a(ClickGuiColors.m, var12);
         Color var15 = ClickGuiColors.a(ClickGuiColors.n, var12);
         var2.a(var3 - 0.5F, var4 - 0.5F, var5 + 1.0F, var13 + 1.0F, 9.5F, var14, var14, var15, var15, var1);
         Color var16 = ColorUtils.a(ClickGuiColors.e, ClickGuiColors.g, var11);
         Color var17 = ColorUtils.a(ClickGuiColors.f, ClickGuiColors.h, var11);
         var16 = ClickGuiColors.a(var16, var12);
         var17 = ClickGuiColors.a(var17, var12);
         var2.a(var3, var4, var5, var13, 9.5F, var16, var16, var17, var17, var1);
      }

      float var39 = var3 + 6.5F;
      float var40 = var4 + 6.5F;
      this.R = var39;
      this.S = var40;
      this.a(var1, var2, var39, var40, var12);
      FontRenderer var41 = Fonts.a[15];
      String var43 = this.H.k();
      String var45 = this.H.l();
      boolean var18 = var43 != null && !var43.isEmpty();
      boolean var19 = var45 != null && !var45.isEmpty();
      FontRenderer var20 = !var18 && var19 ? Fonts.a[15] : Fonts.a[12];
      FontRenderer var21 = !var18 && var19 ? Fonts.d[18] : Fonts.d[14];
      float var22 = !var18 && var19 ? 7.0F : 4.0F;
      float var23 = var39 + 18.0F + 5.5F;
      float var24 = var18 ? var41.b(var43) : 0.0F;
      float var25 = var19 ? var20.b(var45) : 0.0F;
      float var26;
      if (var18 && var19) {
         var26 = var24 + -8.0F + var25 - 6.0F;
      } else if (var18) {
         var26 = var24;
      } else {
         var26 = var25;
      }

      float var27 = var4 + (31.0F - var26) / 2.0F + 1.0F;
      if (!var18 && var19) {
         var27 += 3.0F;
      }

      float var29 = var18 ? var27 + var24 + -8.0F : var27;
      Color var30 = ClickGuiColors.a(y, var12);
      Color var31 = ClickGuiColors.a(w, var12);
      Color var32 = ClickGuiColors.a(x, var12);
      if (var18) {
         var41.a(var43, var23, var27 + 1.0F, var30, var1);
         if (this.I) {
            float var33 = var41.a(var43);
            float var34 = var41.b("A");
            float var35 = var23 + var33 + 2.0F;
            float var36 = var27 + var34 / 3.5F - 1.5F + 1.0F;
            Color var37 = ClickGuiColors.a(this.a(this.H.m()), var12);
            var2.a(var35, var36, 3.0F, 3.0F, 3.0F, var37, var1);
         }
      } else if (var19 && this.I) {
         float var46 = var20.a(var45);
         float var47 = var22 + 3.0F;
         float var49 = var20.b("A");
         float var51 = var23 + var47 + var46 + 2.0F;
         float var53 = var29 + var49 / 3.5F - 1.5F + 1.0F;
         Color var38 = ClickGuiColors.a(this.a(this.H.m()), var12);
         var2.a(var51, var53, 3.0F, 3.0F, 3.0F, var38, var1);
      }

      if (var19) {
         float var48 = var29 + (var25 - var22) / 2.0F - 0.5F;
         float var50 = var21.a("\ue91e");
         float var52 = var23 + (var22 - var50) / 2.0F;
         float var54 = var48 + (var22 - var21.b("\ue91e")) / 2.0F;
         if (!var18) {
            var54++;
         }

         var21.a("\ue91e", var52, var54, var32, var1);
         float var55 = var23 + var22 + 3.0F;
         var20.a(var45, var55, var29, var31, var1);
      }

      this.a(var1, var2, var3, var4, var5, var8);
      if (this.H.a()) {
         this.a(var2, var1, var39, var4 + 31.0F - 2.0F, var12);
      }

      if (var10 && !var9) {
         MouseUtil.g();
      }
   }

   private void a(Render var1, MatrixStack var2, float var3, float var4, int var5) {
      Color var6 = ClickGuiColors.a(ClickGuiColors.aa, var5);
      int var7 = (int)Math.ceil(this.H.c() / 2.0F);
      int var8 = (int)Math.floor(this.H.b() / 2.0F);
      boolean var9 = this.H.b() - var8 * 2.0F >= 1.0F;

      for (int var10 = 0; var10 < var7; var10++) {
         float var11 = var3 + var10 * 7.0F;
         this.a(var1, var2, f, var11, var4, var6);
         if (var10 < var8) {
            this.a(var1, var2, g, var11, var4, var6);
         } else if (var10 == var8 && var9) {
            this.a(var1, var2, h, var11, var4, var6);
         }
      }

      int var16 = (int)Math.floor(this.H.d() / 2.0F);
      boolean var17 = this.H.d() - var16 * 2.0F >= 1.0F;
      int var12 = var16 + (var17 ? 1 : 0);

      for (int var13 = 0; var13 < var12; var13++) {
         float var14 = var3 + (var7 + var13) * 7.0F;
         boolean var15 = var17 && var13 == var12 - 1;
         this.a(var1, var2, var15 ? j : i, var14, var4, var6);
      }
   }

   private void a(Render var1, MatrixStack var2, Identifier var3, float var4, float var5, Color var6) {
      var1.a(var3, var4, var5, 8.0F, 8.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, var6, var2);
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, float var5, float var6) {
      String var7 = this.c();
      if (var7 != null) {
         Color var8 = this.d();
         if (var8 != null) {
            FontRenderer var9 = Fonts.a[12];
            float var10 = var9.a(var7);
            float var11 = var9.b(var7) / 2.0F;
            float var12 = var10 + 4.0F;
            float var13 = var11 + 4.0F;
            float var14 = var3 + var5 - 6.5F - var12;
            float var15 = var4 + (31.0F - var13) / 2.0F;
            int var16 = (int)(255.0F * var6);
            Color var17 = ClickGuiColors.a(var8, (int)(var16 * 0.4F));
            Color var18 = ClickGuiColors.a(var8, var16);
            var2.a(var14, var15, var12, var13, 6.0F, var17, var1);
            var9.a(var7, var14 + 2.0F, var15 + 2.0F - 0.5F, var18, var1);
         }
      }
   }

   private String c() {
      switch (this.J) {
         case a:
            return this.H.o() ? "Играет на " + a(this.H.n()) : null;
         case b:
            return "Лидер";
         case c:
            return "Участник";
         default:
            return null;
      }
   }

   private Color d() {
      switch (this.J) {
         case a:
            if (!this.H.o()) {
               return null;
            }

            return this.b(this.H.n());
         case b:
         case c:
            Integer var1 = this.H.i();
            if (var1 != null) {
               return new Color(var1);
            }

            return this.J == CloudFriendItemElement.PillMode.b ? G : F;
         default:
            return null;
      }
   }

   private static String a(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         int var1 = var0.indexOf(58);
         String var2 = var1 >= 0 ? var0.substring(0, var1) : var0;
         String var3;
         if (var2.indexOf(46) < 0) {
            var3 = var2;
         } else {
            String[] var4 = var2.split("\\.");
            var3 = var4.length >= 2 ? var4[var4.length - 2] : var2;
         }

         String var5 = var3.toLowerCase();
         if (var5.contains("funtime")) {
            return "FunTime";
         } else if (var5.contains("reallyworld")) {
            return "ReallyWorld";
         } else {
            return var5.contains("holyworld") ? "HolyWorld" : var3;
         }
      } else {
         return var0;
      }
   }

   private Color b(String var1) {
      if (var1 == null) {
         return F;
      } else {
         String var2 = var1.toLowerCase();
         if (var2.contains("funtime")) {
            return C;
         } else if (var2.contains("reallyworld")) {
            return D;
         } else {
            return var2.contains("holyworld") ? E : F;
         }
      }
   }

   private Color a(CloudFriendEntry.Status var1) {
      if (var1 == null) {
         return A;
      } else {
         switch (var1) {
            case a:
               return z;
            case c:
               return B;
            default:
               return A;
         }
      }
   }

   private void a(MatrixStack var1, Render var2, float var3, float var4, int var5) {
      Color var6 = ClickGuiColors.a(ClickGuiColors.m, var5);
      Color var7 = ClickGuiColors.a(ClickGuiColors.n, var5);
      var2.a(var3 - 0.5F, var4 - 0.5F, 19.0F, 19.0F, 12.0F, var6, var6, var7, var7, var1);
      Identifier var8 = RemoteTextureLoader.a(this.H.g());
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
      if (var1.getNetworkHandler() == null) {
         return null;
      } else {
         long var2 = System.currentTimeMillis();
         if (var2 - this.V > 1000L) {
            this.T = null;
            this.U = false;
            String var4 = this.H.k();
            if (var4 != null && !var4.isEmpty()) {
               for (PlayerListEntry var6 : var1.getNetworkHandler().getPlayerList()) {
                  if (var6.getProfile() != null && var6.getProfile().name() != null && var6.getProfile().name().equalsIgnoreCase(var4)) {
                     this.T = var6;
                     break;
                  }
               }
            }

            this.U = this.T == null;
            this.V = var2;
         }

         return this.T != null ? this.T.getSkinTextures().body().texturePath() : DefaultSkinHelper.getTexture();
      }
   }

   public boolean a(int var1, int var2, int var3) {
      if (OverlayElement.a().b()) {
         return false;
      } else {
         boolean var4 = MouseUtil.a(this.O, this.P, this.Q, this.b(), (double)var1, (double)var2);
         if (!var4) {
            return false;
         } else {
            boolean var5 = MouseUtil.a(this.R, this.S, 18.0F, 18.0F, (double)var1, (double)var2);
            if (var3 == 1) {
               if (this.N != null) {
                  this.N.accept(this.H, new CloudFriendItemElement.ProfileOpenContext(var1, var2));
               }

               return true;
            } else if (var3 == 0 && var5) {
               if (this.N != null) {
                  this.N.accept(this.H, new CloudFriendItemElement.ProfileOpenContext(var1, var2));
               }

               return true;
            } else {
               return false;
            }
         }
      }
   }

   @Environment(EnvType.CLIENT)
   public static enum PillMode {
      a,
      b,
      c,
      d;

      private static CloudFriendItemElement.PillMode[] a() {
         return new CloudFriendItemElement.PillMode[]{a, b, c, d};
      }
   }

   @Environment(EnvType.CLIENT)
   public static class ProfileOpenContext {
      public final int a;
      public final int b;

      public ProfileOpenContext(int var1, int var2) {
         this.a = var1;
         this.b = var2;
      }
   }
}
