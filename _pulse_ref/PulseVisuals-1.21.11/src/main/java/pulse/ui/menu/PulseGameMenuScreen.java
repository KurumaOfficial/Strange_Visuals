package pulse.ui.menu;

import aethereal.NativeMethodLookup;
import aethereal.api.Compile;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.StatsScreen;
import net.minecraft.client.gui.screen.advancement.AdvancementsScreen;
import net.minecraft.client.gui.screen.option.LanguageOptionsScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.text.Text;
import pulse.ui.clickgui.keybind.HoverAnim;
import pulse.ui.clickgui.keybind.KeybindManagerScreen;
import pulse.core.api.IMinecraft;
import pulse.features.modules.ModuleRegistry;
import pulse.features.modules.utilities.PVPSafeModule;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.font.FontRenderer;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;
import pulse.utils.game.PVPUtils;

@Environment(EnvType.CLIENT)
public class PulseGameMenuScreen extends Screen implements IMinecraft {
   private static final Color a = new Color(86, 86, 102);
   private static final Color b = new Color(255, 255, 255);
   private static final Color c = new Color(38, 38, 49);
   private static final Color f = new Color(25, 25, 33);
   private static final Color g = new Color(243, 82, 66);
   private static final Color h = new Color(38, 38, 49);
   private static final float i = 8.0F;
   private static final float j = 306.0F;
   private static final float k = 150.0F;
   private static final float l = 24.0F;
   private static final float m = 6.0F;
   private static final float n = 32.0F;
   private static final float o = 24.0F;
   private static final float p = 6.0F;
   private static final float q = 16.0F;
   private final HoverAnim[] r = new HoverAnim[]{new HoverAnim(), new HoverAnim(), new HoverAnim(), new HoverAnim(), new HoverAnim(), new HoverAnim()};
   private final HoverAnim s = new HoverAnim();
   private List<PauseMenuMods.Entry> t = Collections.emptyList();
   private List<HoverAnim> u = new ArrayList<>();
   private final List<PulseGameMenuScreen.ClickRegion> v = new ArrayList<>();

   public PulseGameMenuScreen() {
      super(Text.translatable("menu.game"));
   }

   @Override
   protected void init() {
      super.init();
      this.t = PauseMenuMods.a(d, this.width, this.height);
      this.u = new ArrayList<>();

      for (int var1 = 0; var1 < this.t.size(); var1++) {
         this.u.add(new HoverAnim());
      }
   }

   private static float a(FontRenderer var0, String var1) {
      return var0.b(var1) / 2.0F;
   }

   private static float a(FontRenderer var0) {
      return var0.b("A") / 2.0F;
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
      List<ClickRegion> regions = this.v;
      MatrixStack matrix = new MatrixStack();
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
               render.a(0.0F, 0.0F, width, height, new Color(0, 0, 0, 160), matrix);
               this.a(render, matrix, width, height, mouseX, mouseY);
               PartyEscPanels.a(render, matrix, width, height);
               this.a(render, matrix, height);
               this.a(width, height, matrix);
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
      var context = pulse.features.modules.hud.HudRenderContext.a();
      if (context != null) {
         PartyEscPanels.a(context, var4);
         pulse.features.modules.hud.HudRenderContext.c();
      }
   }

   private void a(Render var1, MatrixStack var2, float var3, float var4, int var5, int var6) {
      FontRenderer var7 = Fonts.b[32];
      String var8 = "Меню";
      float var9 = a(var7);
      int var10 = (this.t.size() + 1) / 2;
      int var11 = 4 + var10;
      float var12 = var11 * 24.0F + (var11 - 1) * 6.0F;
      float var13 = var9 + 32.0F + var12 + 32.0F + 24.0F;
      float var14 = var4 / 2.0F - var13 / 2.0F;
      float var15 = var3 / 2.0F;
      var7.a(var8, var15 - var7.a(var8) / 2.0F, var14, b, var2);
      float var16 = var15 - 153.0F;
      float var17 = var14 + var9 + 32.0F;
      this.a(var1, var2, var16, var17, 306.0F, "Вернуться к игре", null, this.r[0], false, var5, var6, this::a);
      float var18 = var17 + 24.0F + 6.0F;
      this.a(
         var1,
         var2,
         var16,
         var18,
         150.0F,
         "Достижения",
         null,
         this.r[1],
         false,
         var5,
         var6,
         () -> d.setScreen(new AdvancementsScreen(d.player.networkHandler.getAdvancementHandler(), this))
      );
      this.a(
         var1,
         var2,
         var16 + 150.0F + 6.0F,
         var18,
         150.0F,
         "Статистика",
         null,
         this.r[2],
         false,
         var5,
         var6,
         () -> d.setScreen(new StatsScreen(this, d.player.getStatHandler()))
      );
      float var19 = var18 + 24.0F + 6.0F;
      this.a(var1, var2, var16, var19, 150.0F, "Настройки", null, this.r[3], false, var5, var6, () -> d.setScreen(new OptionsScreen(this, d.options)));
      this.a(
         var1,
         var2,
         var16 + 150.0F + 6.0F,
         var19,
         150.0F,
         "Кейбинд менеджер",
         null,
         this.r[4],
         false,
         var5,
         var6,
         () -> d.setScreen(new KeybindManagerScreen(this))
      );
      float var20 = var19 + 24.0F + 6.0F;

      for (int var21 = 0; var21 < var10; var21++) {
         int var22 = var21 * 2;
         int var23 = var22 + 1;
         PauseMenuMods.Entry var24 = this.t.get(var22);
         if (var23 < this.t.size()) {
            PauseMenuMods.Entry var25 = this.t.get(var23);
            this.a(var1, var2, var16, var20, 150.0F, var24.a, null, this.u.get(var22), false, var5, var6, var24.b);
            this.a(var1, var2, var16 + 150.0F + 6.0F, var20, 150.0F, var25.a, null, this.u.get(var23), false, var5, var6, var25.b);
         } else {
            this.a(var1, var2, var16, var20, 306.0F, var24.a, null, this.u.get(var22), false, var5, var6, var24.b);
         }

         var20 += 30.0F;
      }

      this.a(var1, var2, var16, var20, 306.0F, "Сохранить и выйти", "\ue940", this.r[5], true, var5, var6, this::b);
      float var26 = var17 + var12 + 32.0F;
      float var27 = var15 - 12.0F;
      this.a(var1, var2, var27, var26, "\ue939", this.s, var5, var6, () -> d.setScreen(new LanguageOptionsScreen(this, d.options, d.getLanguageManager())));
   }

   private void a(
      Render var1,
      MatrixStack var2,
      float var3,
      float var4,
      float var5,
      String var6,
      String var7,
      HoverAnim var8,
      boolean var9,
      int var10,
      int var11,
      Runnable var12
   ) {
      boolean var13 = MouseUtil.a(var3, var4, var5, 24.0F, (double)var10, (double)var11);
      float var14 = var8.a(var13);
      if (var13) {
         MouseUtil.g();
      }

      this.v.add(new PulseGameMenuScreen.ClickRegion(var3, var4, var5, 24.0F, var12));
      Color var15 = ColorUtils.a(f, var9 ? g : c, var14);
      Color var16 = ColorUtils.a(a, b, var14);
      var1.a(var3, var4, var5, 24.0F, 8.0F, var15, var2);
      FontRenderer var17 = Fonts.b[16];
      float var18 = var17.a(var6);
      float var19 = a(var17);
      if (var7 != null) {
         FontRenderer var20 = Fonts.d[16];
         float var21 = var20.a(var7);
         float var22 = a(var20, var7);
         float var23 = var21 + 6.0F + var18;
         float var24 = var3 + (var5 - var23) / 2.0F;
         float var25 = var24 + var21 / 2.0F;
         var2.push();
         var2.translate(var25, 0.0F, 0.0F);
         var2.scale(-1.0F, 1.0F, 1.0F);
         var2.translate(-var25, 0.0F, 0.0F);
         var20.a(var7, var24, var4 + (24.0F - var22) / 2.0F, var16, var2);
         var2.pop();
         var17.a(var6, var24 + var21 + 6.0F, var4 + (24.0F - var19) / 2.0F, var16, var2);
      } else {
         var17.a(var6, var3 + (var5 - var18) / 2.0F, var4 + (24.0F - var19) / 2.0F, var16, var2);
      }
   }

   private void a(Render var1, MatrixStack var2, float var3, float var4, String var5, HoverAnim var6, int var7, int var8, Runnable var9) {
      boolean var10 = MouseUtil.a(var3, var4, 24.0F, 24.0F, (double)var7, (double)var8);
      float var11 = var6.a(var10);
      if (var10) {
         MouseUtil.g();
      }

      this.v.add(new PulseGameMenuScreen.ClickRegion(var3, var4, 24.0F, 24.0F, var9));
      Color var12 = ColorUtils.a(f, c, var11);
      Color var13 = ColorUtils.a(a, b, var11);
      var1.a(var3, var4, 24.0F, 24.0F, 8.0F, var12, var2);
      FontRenderer var14 = Fonts.d[16];
      float var15 = var14.a(var5);
      float var16 = a(var14, var5);
      var14.a(var5, var3 + (24.0F - var15) / 2.0F, var4 + (24.0F - var16) / 2.0F, var13, var2);
   }

   private void a(Render var1, MatrixStack var2, float var3) {
      FontRenderer var4 = Fonts.a[16];
      String var5 = "Pulse Visuals 1.21.11";
      var4.a(var5, 16.0, var3 - 16.0F - a(var4), a, var2);
   }

   private void a(float var1, float var2, MatrixStack var3) {
      FontRenderer var4 = Fonts.d[24];
      String var5 = "\ue91e";
      float var6 = var4.a(var5);
      float var7 = a(var4, var5);
      var4.a(var5, var1 - 16.0F - var6, var2 - 16.0F - var7, h, var3);
   }

   private void a() {
      d.setScreen(null);
      d.mouse.lockCursor();
   }

   private void b() {
      PVPSafeModule var1 = ModuleRegistry.I;
      if (var1 != null && var1.k() && PVPUtils.a().a()) {
         d.setScreen(new PulseConfirmExitScreen(this, this::c));
      } else {
         this.c();
      }
   }

   private void c() {
      d.disconnect(ClientWorld.QUITTING_MULTIPLAYER_TEXT);
   }

   @Compile
   @Override
   public boolean mouseClicked(Click click, boolean doubled) {
      List<PulseGameMenuScreen.ClickRegion> regions = this.v;
      var position = pulse.utils.render.ScaleUtils.a(click.x(), click.y());
      int x = position.a();
      int y = position.b();
      if (click.button() == 0) {
         for (int index = regions.size() - 1; index >= 0; index--) {
            PulseGameMenuScreen.ClickRegion region = regions.get(index);
            if (x >= region.a && y >= region.b && x <= region.a + region.c && y <= region.b + region.d) {
               region.e.run();
               return true;
            }
         }
      }
      return super.mouseClicked(click, doubled);
   }

   @Override
   public boolean shouldPause() {
      return true;
   }

   static {
      NativeMethodLookup.lookup(PulseGameMenuScreen.class, 41);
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
