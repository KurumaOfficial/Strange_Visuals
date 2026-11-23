package pulse.ui.menu;

import aethereal.NativeMethodLookup;
import aethereal.api.Compile;
import java.awt.Color;
import java.net.URI;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.LanguageOptionsScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import pulse.Pulse;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.keybind.HoverAnim;
import pulse.ui.clickgui.keybind.KbUtil;
import pulse.core.api.IMinecraft;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.utils.render.gif.GifTexture;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;
import pulse.utils.render.ScaleUtils;
import pulse.services.accounts.UserInfo;
import pulse.utils.math.Vec2i;

@Environment(EnvType.CLIENT)
public class PulseMainMenuScreen extends Screen implements IMinecraft {
   private static final String a = "https://pulsevisuals.pro/dashboard/store";
   private static final String b = "https://pulsevisuals.pro/dashboard/daily-bonus";
   private static final String c = "https://pulsevisuals.pro/dashboard/balance";
   private static final Color f = new Color(17, 17, 23);
   private static final Color g = new Color(17, 17, 23, 204);
   private static final Color h = new Color(17, 17, 23, 242);
   private static final Color i = new Color(100, 72, 227);
   private static final Color j = new Color(89, 64, 201);
   private static final Color k = new Color(100, 72, 227, 51);
   private static final Color l = new Color(100, 72, 227, 82);
   private static final Color m = new Color(86, 86, 102);
   private static final Color n = new Color(255, 255, 255);
   private static final Color o = new Color(38, 38, 49);
   private static final Color p = new Color(25, 25, 33);
   private static final Color q = new Color(17, 17, 23);
   private static final Color r = new Color(223, 223, 243);
   private static final Color s = new Color(243, 82, 66);
   private static final Color t = new Color(243, 82, 66, 102);
   private static final float u = 8.0F;
   private static final float v = 6.0F;
   private static final float w = 256.0F;
   private static final float x = 24.0F;
   private static final float y = 6.0F;
   private static final float z = 32.0F;
   private static final float A = 32.0F;
   private static final float B = 24.0F;
   private static final float C = 6.0F;
   private static final float D = 6.0F;
   private static final float E = 8.0F;
   private static final float F = 16.0F;
   private static final float G = 16.0F;
   private static final float H = 4.0F;
   private static final float I = 4.0F;
   private static final DateTimeFormatter J = DateTimeFormatter.ofPattern("HH:mm:ss");
   private final MatrixStack K = new MatrixStack();
   private long L = -1L;
   private String M = "";
   private final HoverAnim[] N = new HoverAnim[]{new HoverAnim(), new HoverAnim(), new HoverAnim()};
   private final HoverAnim[] O = new HoverAnim[]{new HoverAnim(), new HoverAnim(), new HoverAnim(), new HoverAnim(), new HoverAnim()};
   private final HoverAnim P = new HoverAnim();
   private final HoverAnim Q = new HoverAnim();
   private final HoverAnim R = new HoverAnim();
   private final HoverAnim S = new HoverAnim();
   private final ThemeOverlay T = new ThemeOverlay();
   private final AltOverlay U = new AltOverlay();
   private final HoverAnim V = new HoverAnim();
   private final List<PulseMainMenuScreen.ClickRegion> W = new ArrayList<>();
   private Theme X;
   private Theme Y;
   private final Animation Z = new Animation();
   private final Animation aa = new Animation();
   private boolean ab;
   private boolean ac;
   private boolean ad;
   private final Animation ae = new Animation();
   private boolean af = false;

   public PulseMainMenuScreen() {
      super(Text.literal("PulseVisuals"));
   }

   private static float a(FontRenderer var0, String var1) {
      return var0.b(var1) / 2.0F;
   }

   private static float a(FontRenderer var0) {
      return var0.b("A") / 2.0F;
   }

   private static Color a(Color var0, float var1) {
      int var2 = (int)(var0.getAlpha() * Math.max(0.0F, Math.min(1.0F, var1)));
      return new Color(var0.getRed(), var0.getGreen(), var0.getBlue(), var2);
   }

   @Override
   public boolean shouldCloseOnEsc() {
      return false;
   }

   @Override
   public void removed() {
      MouseUtil.h();
      MouseUtil.l();
   }

   @Override
   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
   }

   @Override
   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
   }

   public void a(int var1, int var2, float var3) {
      this.a(var1, var2, var3, -1.0F);
   }

   @Compile
   public void a(int var1, int var2, float var3, float var4) {
      List<ClickRegion> regions = this.W;
      ThemeOverlay themes = this.T;
      AltOverlay accounts = this.U;
      MatrixStack matrix = this.K;
      pulse.utils.input.MouseUtil.h();
      pulse.utils.render.ScaleUtils.a(2.0);
      var mouse = pulse.utils.render.ScaleUtils.a((double)var1, (double)var2);
      int mouseX = mouse.a();
      int mouseY = mouse.b();
      float width = IMinecraft.u().getWidth() * 0.5F;
      float height = IMinecraft.u().getHeight() * 0.5F;
      Render render = pulse.Pulse.l().p();
      var renderer = pulse.Pulse.l().o();
      int framebufferWidth = IMinecraft.u().getFramebufferWidth();
      int framebufferHeight = IMinecraft.u().getFramebufferHeight();
      if (!(var4 >= 0.0F)) {
         var4 = 1.0F;
      }
      regions.clear();
      try {
         renderer.a(framebufferWidth, framebufferHeight);
         try {
            renderer.b(2.0F, 2.0F);
            try {
               pulse.utils.render.AlphaFramebuffer.a(0.0F, 0.0F, width, height);
               boolean themeOpen = themes.d();
               boolean accountsOpen = accounts.d();
               boolean interactive = !themeOpen && !accountsOpen;
               this.a(render, matrix, width, height);
               this.a(render, matrix, width, height, mouseX, mouseY, interactive);
               this.a(render, matrix, mouseX, mouseY, interactive);
               this.a(render, matrix, height);
               this.b(render, matrix, width, height, mouseX, mouseY, interactive);
               this.a(render, matrix, width, mouseX, mouseY, interactive);
               if (themeOpen) {
                  float progress = themes.e();
                  render.a(0.0F, 0.0F, width, height, new Color(0, 0, 0, (int)(progress * 150.0F)), matrix);
                  render.c(0.0F, 0.0F, width, height, matrix);
                  themes.a(render, matrix, width, height, mouseX, mouseY);
                  render.a(progress, matrix);
               }
               if (accountsOpen) {
                  float progress = accounts.e();
                  render.a(0.0F, 0.0F, width, height, new Color(0, 0, 0, (int)(progress * 150.0F)), matrix);
                  render.c(0.0F, 0.0F, width, height, matrix);
                  accounts.a(render, matrix, width, height, mouseX, mouseY);
                  render.a(progress, matrix);
               }
               renderer.a();
            } finally {
               renderer.h();
            }
            pulse.utils.render.AlphaFramebuffer.a(render, var4, matrix);
         } finally {
            renderer.c();
         }
      } catch (Throwable failure) {
         failure.printStackTrace();
      }
      pulse.utils.input.MouseUtil.i();
      pulse.utils.render.ScaleUtils.a();
   }

   private void a(Render var1, MatrixStack var2, float var3, float var4) {
      Theme var5 = MenuState.c();
      if (this.X == null) {
         this.X = var5;
      } else if (var5 != this.X) {
         this.Y = this.X;
         this.X = var5;
         this.Z.d(0.0);
         this.Z.a(1.0, 0.3500000179616184, Easings.h);
      }

      this.Z.a();
      float var6 = (float)this.Z.j();
      boolean var7 = this.Y != null && var6 < 1.0F;
      Identifier var8 = GifTexture.a(this.X.d()).b();
      if (var8 != null && !this.ab) {
         this.ab = true;
         this.aa.d(0.0);
         this.aa.a(1.0, 0.40000003087310054, Easings.h);
      }

      this.aa.a();
      float var9 = this.ab ? (float)Math.max(0.0, Math.min(1.0, this.aa.j())) : 0.0F;
      var1.a(0.0F, 0.0F, var3, var4, f, var2);
      if (var7) {
         Identifier var10 = GifTexture.a(this.Y.d()).b();
         if (var10 != null) {
            var1.a(var10, 0.0F, 0.0F, var3, var4, a(n, var9), var2);
         }

         if (var8 != null) {
            var1.a(var8, 0.0F, 0.0F, var3, var4, a(n, var9 * var6), var2);
         }
      } else {
         this.Y = null;
         if (var8 != null) {
            var1.a(var8, 0.0F, 0.0F, var3, var4, a(n, var9), var2);
         }
      }

      var1.a(0.0F, 0.0F, var3, var4, 0.0F, g, g, h, h, var2);
   }

   private void a(Render var1, MatrixStack var2, float var3, float var4, int var5, int var6, boolean var7) {
      FontRenderer var8 = Fonts.d[40];
      FontRenderer var9 = Fonts.b[32];
      String var10 = "\ue91e";
      String var11 = "PulseVisuals";
      float var12 = a(var8, var10);
      float var13 = a(var9);
      float var14 = Math.max(var12, var13);
      float var15 = 84.0F;
      float var16 = var14 + 32.0F + var15 + 32.0F + 24.0F;
      float var17 = var4 / 2.0F - var16 / 2.0F;
      float var18 = var3 / 2.0F;
      float var19 = var8.a(var10);
      float var20 = var9.a(var11);
      float var21 = var19 + 8.0F + var20;
      float var22 = var18 - var21 / 2.0F;
      float var23 = var17 + var14 / 2.0F;
      var8.a(var10, var22, var23 - var12 / 2.0F, i, var2);
      var9.a(var11, var22 + var19 + 8.0F, var23 - var13 / 2.0F, n, var2);
      float var24 = var18 - 128.0F;
      float var25 = var17 + var14 + 32.0F;
      String[] var26 = new String[]{"Одиночная игра", "Сетевая игра", "Магазин"};
      String[] var27 = new String[]{"\ue93f", "\ue93e", "\ue93d"};
      Runnable[] var28 = new Runnable[]{
         () -> d.setScreen(new SelectWorldScreen(this)),
         () -> d.setScreen(new MultiplayerScreen(this)),
         () -> this.c("https://pulsevisuals.pro/dashboard/store")
      };

      for (int var29 = 0; var29 < 3; var29++) {
         float var30 = var25 + var29 * 30.0F;
         this.a(var1, var2, var24, var30, var26[var29], var27[var29], this.N[var29], var29 == 2, var5, var6, var7, var28[var29]);
      }

      float var37 = 144.0F;
      float var38 = var18 - var37 / 2.0F;
      float var31 = var25 + var15 + 32.0F;
      String[] var32 = new String[]{"\ue93c", "\ue939", "\ue93b", "\ue90d", "\ue940"};
      Runnable[] var33 = new Runnable[]{
         () -> d.setScreen(new OptionsScreen(this, d.options)),
         () -> d.setScreen(new LanguageOptionsScreen(this, d.options, d.getLanguageManager())),
         this::a,
         this.U::a,
         d::scheduleStop
      };

      for (int var34 = 0; var34 < 5; var34++) {
         float var35 = var38 + var34 * 30.0F;
         boolean var36 = var34 == 4;
         this.a(var1, var2, var35, var31, var32[var34], this.O[var34], var5, var6, var7, var36 ? t : o, var36 ? s : n, var33[var34]);
      }
   }

   private void a(
      Render var1,
      MatrixStack var2,
      float var3,
      float var4,
      String var5,
      String var6,
      HoverAnim var7,
      boolean var8,
      int var9,
      int var10,
      boolean var11,
      Runnable var12
   ) {
      boolean var13 = var11 && MouseUtil.a(var3, var4, 256.0F, 24.0F, (double)var9, (double)var10);
      float var14 = var7.a(var13);
      if (var13) {
         MouseUtil.g();
         this.W.add(new PulseMainMenuScreen.ClickRegion(var3, var4, 256.0F, 24.0F, var12));
      } else if (var11) {
         this.W.add(new PulseMainMenuScreen.ClickRegion(var3, var4, 256.0F, 24.0F, var12));
      }

      Color var15;
      Color var16;
      if (var8) {
         var15 = ColorUtils.a(k, l, var14);
         var16 = i;
      } else {
         var15 = ColorUtils.a(p, o, var14);
         var16 = ColorUtils.a(m, n, var14);
      }

      var1.a(var3, var4, 256.0F, 24.0F, 8.0F, var15, var2);
      FontRenderer var17 = Fonts.b[16];
      FontRenderer var18 = Fonts.d[16];
      float var19 = var18.a(var6);
      float var20 = a(var18, var6);
      float var21 = var17.a(var5);
      float var22 = a(var17);
      float var23 = var19 + 6.0F + var21;
      float var24 = var3 + (256.0F - var23) / 2.0F;
      var18.a(var6, var24, var4 + (24.0F - var20) / 2.0F, var16, var2);
      var17.a(var5, var24 + var19 + 6.0F, var4 + (24.0F - var22) / 2.0F, var16, var2);
   }

   private void a(
      Render var1,
      MatrixStack var2,
      float var3,
      float var4,
      String var5,
      HoverAnim var6,
      int var7,
      int var8,
      boolean var9,
      Color var10,
      Color var11,
      Runnable var12
   ) {
      boolean var13 = var9 && MouseUtil.a(var3, var4, 24.0F, 24.0F, (double)var7, (double)var8);
      float var14 = var6.a(var13);
      if (var13) {
         MouseUtil.g();
      }

      if (var9) {
         this.W.add(new PulseMainMenuScreen.ClickRegion(var3, var4, 24.0F, 24.0F, var12));
      }

      Color var15 = ColorUtils.a(p, var10, var14);
      Color var16 = ColorUtils.a(m, var11, var14);
      var1.a(var3, var4, 24.0F, 24.0F, 8.0F, var15, var2);
      FontRenderer var17 = Fonts.d[16];
      float var18 = var17.a(var5);
      float var19 = a(var17, var5);
      var17.a(var5, var3 + (24.0F - var18) / 2.0F, var4 + (24.0F - var19) / 2.0F, var16, var2);
   }

   private void a(Render var1, MatrixStack var2, float var3, float var4, String var5, HoverAnim var6, int var7, int var8, boolean var9, Runnable var10) {
      FontRenderer var11 = Fonts.d[16];
      float var12 = 8.0F + var11.a(var5);
      boolean var13 = var9 && MouseUtil.a(var3, var4, var12, 16.0F, (double)var7, (double)var8);
      float var14 = var6.a(var13);
      if (var13) {
         MouseUtil.g();
      }

      Color var15 = ColorUtils.a(p, o, var14);
      Color var16 = ColorUtils.a(m, n, var14);
      var1.a(var3, var4, var12, 16.0F, 6.0F, var15, var2);
      float var17 = var11.a(var5);
      float var18 = a(var11, var5);
      var11.a(var5, var3 + (var12 - var17) / 2.0F, var4 + (16.0F - var18) / 2.0F, var16, var2);
      if (var9) {
         this.W.add(new PulseMainMenuScreen.ClickRegion(var3, var4, var12, 16.0F, var10));
      }
   }

   private static float a(String var0) {
      return 8.0F + Fonts.d[16].a(var0);
   }

   private void a(Render var1, MatrixStack var2, int var3, int var4, boolean var5) {
      String var6;
      Identifier var7;
      try {
         var6 = d.getSession().getUsername();
         var7 = this.b(var6);
      } catch (Exception var25) {
         return;
      }

      if (var6 == null || var6.isEmpty()) {
         var6 = "Player";
      }

      FontRenderer var8 = Fonts.b[12];
      float var9 = 4.0F;
      float var10 = 8.0F;
      float var11 = 2.0F;
      float var12 = var8.a(var6);
      float var13 = a(var8);
      float var14 = Math.max(var10, var13);
      float var15 = var14 + var9 * 2.0F;
      float var16 = var9 + var10 + var11 + var12 + var9;
      float var17 = 16.0F;
      float var18 = 16.0F;
      boolean var19 = var5 && MouseUtil.a(var17, var18, var16, var15, (double)var3, (double)var4);
      float var20 = this.V.a(var19);
      if (var19) {
         MouseUtil.g();
      }

      if (var5) {
         this.W.add(new PulseMainMenuScreen.ClickRegion(var17, var18, var16, var15, this.U::a));
      }

      var1.a(var17, var18, var16, var15, 4.0F, ColorUtils.a(o, new Color(48, 48, 62), var20), var2);
      float var21 = Math.round(var17 + var9);
      float var22 = Math.round(var18 + (var15 - var10) / 2.0F);
      if (var7 != null) {
         var1.a(var7, var21, var22, var10, var10, 2.0F, 0.125F, 0.125F, 0.125F, 0.125F, n, var2);
         var1.a(var7, var21, var22, var10, var10, 2.0F, 0.625F, 0.125F, 0.125F, 0.125F, n, var2);
      }

      float var23 = var21 + var10 + var11;
      float var24 = var18 + (var15 - var13) / 2.0F;
      var8.a(var6, var23, var24, r, var2);
   }

   private Identifier b(String var1) {
      try {
         if (d.getNetworkHandler() != null && var1 != null) {
            for (PlayerListEntry var3 : d.getNetworkHandler().getPlayerList()) {
               if (var3.getProfile() != null && var1.equalsIgnoreCase(var3.getProfile().name())) {
                  return var3.getSkinTextures().body().texturePath();
               }
            }
         }
      } catch (Exception var4) {
      }

      return DefaultSkinHelper.getTexture();
   }

   private void a(Render var1, MatrixStack var2, float var3) {
      FontRenderer var4 = Fonts.a[16];
      String var5 = "Pulse Visuals 1.21.11";
      var4.a(var5, 16.0, var3 - 16.0F - a(var4), m, var2);
   }

   private void b(Render var1, MatrixStack var2, float var3, float var4, int var5, int var6, boolean var7) {
      UserInfo var8 = Pulse.n();
      boolean var9 = this.af || var8 != null && !var8.d();
      if (!this.ad) {
         this.ad = true;
         this.ac = var9;
         this.ae.d(1.0);
      } else if (var9 != this.ac) {
         this.ac = var9;
         this.ae.d(0.0);
         this.ae.a(1.0, 0.20000004004926558, Easings.h);
      }

      this.ae.a();
      float var10 = (float)Math.max(0.0, Math.min(1.0, this.ae.j()));
      FontRenderer var11 = Fonts.b[12];
      FontRenderer var12 = Fonts.d[16];
      float var13 = var3 - 16.0F;
      float var14 = var4 - 17.0F - 16.0F + (1.0F - var10) * 4.0F;
      if (!var9) {
         String var15 = "Откройте подарок!";
         String var16 = "\ue938";
         float var17 = this.a(var11, var15, var12, var16);
         float var18 = var13 - var17;
         boolean var19 = var7 && MouseUtil.a(var18, var14, var17, 16.0F, (double)var5, (double)var6);
         float var20 = this.P.a(var19);
         if (var19) {
            MouseUtil.g();
         }

         Color var21 = a(ColorUtils.a(i, j, var20), var10);
         this.a(var1, var2, var18, var14, var17, var16, var12, var15, var11, var21, a(n, var10));
         float var22 = (float)(System.currentTimeMillis() % 2000L) / 2000.0F;
         KbUtil.a(var2, var1, var18, var14, var17, 16.0F, 6.0F, var22, n, 0.39215687F * var10);
         if (var7) {
            this.W.add(new PulseMainMenuScreen.ClickRegion(var18, var14, var17, 16.0F, () -> {
               this.c("https://pulsevisuals.pro/dashboard/daily-bonus");
               this.af = true;
            }));
         }
      } else {
         String var29 = "Подарок открыт ;(";
         String var30 = "\ue938";
         UserInfo var31 = Pulse.n();
         long var32 = var31 != null ? var31.e() : 0L;
         String var33;
         if (var32 > 0L) {
            var33 = a(var32);
         } else {
            long var34 = System.currentTimeMillis() / 1000L;
            if (var34 != this.L) {
               this.L = var34;
               this.M = LocalTime.now().format(J);
            }

            var33 = this.M;
         }

         String var35 = "\ue937";
         float var36 = this.a(var11, var29, var12, var30);
         float var23 = this.a(var11, var33, var12, var35);
         float var24 = var13 - var23;
         float var25 = var24 - 2.0F - var36;
         this.a(var1, var2, var25, var14, var36, var30, var12, var29, var11, a(p, var10), a(m, var10));
         this.a(var1, var2, var24, var14, var23, var35, var12, var33, var11, a(q, var10), a(m, var10));
         float var27 = var24 + var23 - var25;
         boolean var28 = var7 && MouseUtil.a(var25, var14, var27, 16.0F, (double)var5, (double)var6);
         if (var28) {
            MouseUtil.g();
         }

         if (var7) {
            this.W.add(new PulseMainMenuScreen.ClickRegion(var25, var14, var27, 16.0F, () -> this.c("https://pulsevisuals.pro/dashboard/daily-bonus")));
         }
      }
   }

   private void a(Render var1, MatrixStack var2, float var3, int var4, int var5, boolean var6) {
      FontRenderer var7 = Fonts.b[12];
      FontRenderer var8 = Fonts.d[16];
      float var9 = 16.0F;
      float var10 = var3 - 16.0F;
      String var11 = "\ue936";
      String var12 = "\ue934";
      String var13 = "\ue935";
      UserInfo var14 = Pulse.n();
      String var15 = var14 != null ? a(var14.c()) : "—";
      float var16 = a(var11);
      float var17 = a(var12);
      float var18 = this.a(var7, var15, var8, var13);
      float var19 = var10 - var16;
      float var20 = var19 - 2.0F - var17;
      float var21 = var20 - 2.0F - var18;
      boolean var22 = var6 && MouseUtil.a(var21, var9, var18, 16.0F, (double)var4, (double)var5);
      this.Q.a(var22);
      if (var22) {
         MouseUtil.g();
      }

      this.a(var1, var2, var21, var9, var18, var13, var8, var15, var7, k, i);
      float var23 = 6.0F;
      float var24 = var21 + var18 - var23 / 2.0F;
      float var25 = var9 - var23 / 2.0F;
      var1.a(var24, var25, var23, var23, var23, i, var2);
      FontRenderer var26 = Fonts.d[8];
      String var27 = "\ue92b";
      var26.a(var27, var24 + (var23 - var26.a(var27)) / 2.0F, var25 + (var23 - a(var26, var27)) / 2.0F - 0.25F, n, var2);
      if (var6) {
         this.W.add(new PulseMainMenuScreen.ClickRegion(var21, var9, var18, 16.0F, () -> this.c("https://pulsevisuals.pro/dashboard/balance")));
      }

      this.a(var1, var2, var20, var9, var12, this.S, var4, var5, var6, () -> {
         MenuState.a(false);
         d.setScreen(new TitleScreen());
      });
      this.a(var1, var2, var19, var9, var11, this.R, var4, var5, var6, this.T::a);
   }

   private static String a(long var0) {
      long var2 = var0 / 3600L;
      long var4 = var0 % 3600L / 60L;
      long var6 = var0 % 60L;
      return String.format("%02d:%02d:%02d", var2, var4, var6);
   }

   private static String a(double var0) {
      return var0 == Math.floor(var0) ? String.valueOf((long)var0) : String.valueOf(Math.round(var0 * 100.0) / 100.0);
   }

   private float a(FontRenderer var1, String var2, FontRenderer var3, String var4) {
      return 4.0F + var3.a(var4) + 4.0F + var1.a(var2) + 4.0F;
   }

   private void a(
      Render var1,
      MatrixStack var2,
      float var3,
      float var4,
      float var5,
      String var6,
      FontRenderer var7,
      String var8,
      FontRenderer var9,
      Color var10,
      Color var11
   ) {
      var1.a(var3, var4, var5, 16.0F, 6.0F, var10, var2);
      float var12 = var7.a(var6);
      float var13 = a(var7, var6);
      float var14 = a(var9);
      var7.a(var6, var3 + 4.0F, var4 + (16.0F - var13) / 2.0F, var11, var2);
      var9.a(var8, var3 + 4.0F + var12 + 4.0F, var4 + (16.0F - var14) / 2.0F - 0.5F, var11, var2);
   }

   @Compile
   @Override
   public boolean mouseClicked(Click click, boolean doubled) {
      AltOverlay accounts = this.U;
      ThemeOverlay themes = this.T;
      List<PulseMainMenuScreen.ClickRegion> regions = this.W;
      var position = pulse.utils.render.ScaleUtils.a(click.x(), click.y());
      int x = position.a();
      int y = position.b();
      if (accounts.c()) {
         return accounts.a(x, y);
      }
      if (themes.c()) {
         return themes.a(x, y);
      }
      if (click.button() == 0) {
         for (int index = regions.size() - 1; index >= 0; index--) {
            PulseMainMenuScreen.ClickRegion region = regions.get(index);
            if (x >= region.a && y >= region.b && x <= region.a + region.c && y <= region.b + region.d) {
               region.e.run();
               return true;
            }
         }
      }
      return super.mouseClicked(click, doubled);
   }

   @Override
   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      Vec2i var9 = ScaleUtils.a(mouseX, mouseY);
      return this.U.c() && this.U.a(var9.a(), var9.b(), verticalAmount) ? true : super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
   }

   @Override
   public boolean mouseReleased(Click click) {
      return this.U.f() ? true : super.mouseReleased(click);
   }

   @Override
   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      Vec2i var6 = ScaleUtils.a(click.x(), click.y());
      return this.U.b(var6.a(), var6.b()) ? true : super.mouseDragged(click, offsetX, offsetY);
   }

   @Override
   public boolean keyPressed(KeyInput input) {
      return this.U.c() && this.U.a(input.key(), input.scancode(), input.modifiers()) ? true : super.keyPressed(input);
   }

   @Override
   public boolean charTyped(CharInput input) {
      return this.U.c() && this.U.a((char)input.codepoint(), input.modifiers()) ? true : super.charTyped(input);
   }

   @Override
   public boolean shouldPause() {
      return false;
   }

   private void c(String var1) {
      try {
         Util.getOperatingSystem().open(new URI(var1));
      } catch (Exception var3) {
         Pulse.m().error("Не удалось открыть ссылку: " + var1, (Throwable)var3);
      }
   }

   private void a() {
      try {
         Util.getOperatingSystem().open(d.runDirectory.toPath().resolve("mods").toUri());
      } catch (Exception var2) {
         Pulse.m().error("Не удалось открыть папку mods", (Throwable)var2);
      }
   }

   static {
      NativeMethodLookup.lookup(PulseMainMenuScreen.class, 42);
   }

   @Environment(EnvType.CLIENT)
   private static final class ClickRegion {
      final float a;
      final float b;
      final float c;
      final float d;
      final Runnable e;

      ClickRegion(float var1, float var2, float var3, float var4, Runnable var5) {
         this.a = var1;
         this.b = var2;
         this.c = var3;
         this.d = var4;
         this.e = var5;
      }
   }
}
