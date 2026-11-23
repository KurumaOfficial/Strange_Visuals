package pulse.ui.menu;

import aethereal.NativeMethodLookup;
import aethereal.api.Compile;
import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import pulse.Pulse;
import pulse.ui.clickgui.keybind.HoverAnim;
import pulse.core.api.IMinecraft;
import pulse.utils.render.AlphaFramebuffer;
import pulse.utils.render.Fonts;
import pulse.utils.render.Render;
import pulse.utils.render.core.Renderer2D;
import pulse.utils.render.font.FontRenderer;
import pulse.utils.render.ColorUtils;
import pulse.utils.input.MouseUtil;
import pulse.utils.render.ScaleUtils;
import pulse.utils.math.Vec2i;

@Environment(EnvType.CLIENT)
public class PulseConfirmExitScreen extends Screen implements IMinecraft {
   private static final Color a = new Color(86, 86, 102);
   private static final Color b = new Color(255, 255, 255);
   private static final Color c = new Color(38, 38, 49);
   private static final Color f = new Color(25, 25, 33);
   private static final Color g = new Color(243, 82, 66);
   private static final Color h = new Color(38, 38, 49);
   private static final float i = 8.0F;
   private static final float j = 150.0F;
   private static final float k = 24.0F;
   private static final float l = 6.0F;
   private static final float m = 16.0F;
   private static final float n = 32.0F;
   private static final float o = 6.0F;
   private static final float p = 16.0F;
   private final Screen q;
   private final Runnable r;
   private final HoverAnim s = new HoverAnim();
   private final HoverAnim t = new HoverAnim();
   private float u;
   private float v;
   private float w;

   public PulseConfirmExitScreen(Screen var1, Runnable var2) {
      super(Text.literal("Подтверждение выхода"));
      this.q = var1;
      this.r = var2;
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
   public void close() {
      d.setScreen(this.q);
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

   public void a(int var1, int var2, float var3, float var4) {
      MatrixStack var5 = new MatrixStack();
      MouseUtil.h();
      ScaleUtils.a(2.0);
      Vec2i var6 = ScaleUtils.a((double)var1, (double)var2);
      int var7 = var6.a();
      int var8 = var6.b();
      float var9 = IMinecraft.u().getWidth() / 2.0F;
      float var10 = IMinecraft.u().getHeight() / 2.0F;
      Render var11 = Pulse.l().p();
      Renderer2D var12 = Pulse.l().o();
      int var13 = IMinecraft.u().getFramebufferWidth();
      int var14 = IMinecraft.u().getFramebufferHeight();
      float var15 = var4 >= 0.0F ? var4 : 1.0F;

      try {
         var12.a(var13, var14);

         try {
            var12.b(2.0F, 2.0F);

            try {
               AlphaFramebuffer.a(0.0F, 0.0F, var9, var10);
               var11.a(0.0F, 0.0F, var9, var10, new Color(0, 0, 0, 160), var5);
               this.a(var11, var5, var9, var10, var7, var8);
               this.a(var5, var10);
               this.a(var9, var10, var5);
               var12.a();
            } finally {
               var12.h();
            }

            AlphaFramebuffer.a(var11, var15, var5);
         } finally {
            var12.c();
         }
      } catch (Throwable var26) {
         var26.printStackTrace();
      }

      MouseUtil.i();
      ScaleUtils.a();
   }

   private void a(Render var1, MatrixStack var2, float var3, float var4, int var5, int var6) {
      FontRenderer var7 = Fonts.b[32];
      FontRenderer var8 = Fonts.b[16];
      String var9 = "Выход с сервера";
      String var10 = "Вы уверены что хотите выйти с сервера в режиме PvP?";
      float var11 = a(var7);
      float var12 = a(var8);
      float var13 = var11 + 16.0F + var12 + 32.0F + 24.0F;
      float var14 = var4 / 2.0F - var13 / 2.0F;
      float var15 = var3 / 2.0F;
      var7.a(var9, var15 - var7.a(var9) / 2.0F, var14, b, var2);
      float var16 = var14 + var11 + 16.0F;
      var8.a(var10, var15 - var8.a(var10) / 2.0F, var16, a, var2);
      this.w = var16 + var12 + 32.0F;
      this.u = var15 - 3.0F - 150.0F;
      this.v = var15 + 3.0F;
      this.a(var1, var2, this.u, this.w, "Отмена", null, this.s, false, var5, var6);
      this.a(var1, var2, this.v, this.w, "Выйти", "\ue940", this.t, true, var5, var6);
   }

   private void a(Render var1, MatrixStack var2, float var3, float var4, String var5, String var6, HoverAnim var7, boolean var8, int var9, int var10) {
      boolean var11 = MouseUtil.a(var3, var4, 150.0F, 24.0F, (double)var9, (double)var10);
      float var12 = var7.a(var11);
      if (var11) {
         MouseUtil.g();
      }

      Color var13 = ColorUtils.a(f, var8 ? g : c, var12);
      Color var14 = ColorUtils.a(a, b, var12);
      var1.a(var3, var4, 150.0F, 24.0F, 8.0F, var13, var2);
      FontRenderer var15 = Fonts.b[16];
      float var16 = var15.a(var5);
      float var17 = a(var15);
      if (var6 != null) {
         FontRenderer var18 = Fonts.d[16];
         float var19 = var18.a(var6);
         float var20 = a(var18, var6);
         float var21 = var19 + 6.0F + var16;
         float var22 = var3 + (150.0F - var21) / 2.0F;
         float var23 = var22 + var19 / 2.0F;
         var2.push();
         var2.translate(var23, 0.0F, 0.0F);
         var2.scale(-1.0F, 1.0F, 1.0F);
         var2.translate(-var23, 0.0F, 0.0F);
         var18.a(var6, var22, var4 + (24.0F - var20) / 2.0F, var14, var2);
         var2.pop();
         var15.a(var5, var22 + var19 + 6.0F, var4 + (24.0F - var17) / 2.0F, var14, var2);
      } else {
         var15.a(var5, var3 + (150.0F - var16) / 2.0F, var4 + (24.0F - var17) / 2.0F, var14, var2);
      }
   }

   private void a(MatrixStack var1, float var2) {
      FontRenderer var3 = Fonts.a[16];
      String var4 = "Pulse Visuals 1.21.11";
      var3.a(var4, 16.0, var2 - 16.0F - a(var3), a, var1);
   }

   private void a(float var1, float var2, MatrixStack var3) {
      FontRenderer var4 = Fonts.d[32];
      String var5 = "\ue91e";
      float var6 = var4.a(var5);
      float var7 = a(var4, var5);
      var4.a(var5, var1 - 16.0F - var6, var2 - 16.0F - var7, h, var3);
   }

   @Compile
   @Override
   public boolean mouseClicked(Click click, boolean doubled) {
      if (click.button() == 0) {
         Vec2i position = ScaleUtils.a(click.x(), click.y());
         int x = position.a();
         int y = position.b();
         if (x >= this.u && y >= this.w && !(x > this.u + 150.0F) && !(y > this.w + 24.0F)) {
            d.setScreen(this.q);
            return true;
         }
         if (x >= this.v && y >= this.w && !(x > this.v + 150.0F) && !(y > this.w + 24.0F)) {
            this.r.run();
            return true;
         }
      }
      return super.mouseClicked(click, doubled);
   }

   @Override
   public boolean shouldPause() {
      return false;
   }

   static {
      NativeMethodLookup.lookup(PulseConfirmExitScreen.class, 40);
   }
}
