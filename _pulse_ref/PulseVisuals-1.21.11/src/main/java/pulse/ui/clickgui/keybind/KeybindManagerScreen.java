package pulse.ui.clickgui.keybind;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import pulse.Pulse;
import pulse.utils.animation.Animation;
import pulse.utils.animation.util.Easings;
import pulse.ui.clickgui.keybind.overlay.KeyOverlay;
import pulse.ui.clickgui.keybind.overlay.Overlay;
import pulse.core.api.IMinecraft;
import pulse.utils.render.AlphaFramebuffer;
import pulse.utils.render.Render;
import pulse.utils.render.core.Renderer2D;
import pulse.utils.input.MouseUtil;
import pulse.utils.render.ScaleUtils;
import pulse.utils.render.TextureRegistry;
import pulse.utils.math.Vec2i;

@Environment(EnvType.CLIENT)
public class KeybindManagerScreen extends Screen {
   private static final float a = 6.0F;
   private static final float b = 74.0F;
   private static final float c = 82.0F;
   private final KeyboardElement d = new KeyboardElement(this);
   private final HeaderElement e = new HeaderElement(this);
   private final FooterElement f = new FooterElement(this);
   private final AllBindsElement g = new AllBindsElement(this);
   private final MouseElement h = new MouseElement(this);
   private final WelcomeElement i = new WelcomeElement();
   private final BackElement j = new BackElement(this);
   private final List<Overlay> k = new ArrayList<>();
   private final Screen l;
   private final Animation m = new Animation();
   private boolean n;
   private int o;
   private int p;
   private float q;
   private float r;
   private float s;
   private float t;
   private float u;
   private float v;
   private float w;
   private float x;

   public KeybindManagerScreen() {
      this(null);
   }

   public KeybindManagerScreen(Screen var1) {
      super(Text.literal("Keybind Manager"));
      this.l = var1;
   }

   @Override
   protected void init() {
      super.init();
      this.n = false;
      KbGuiOverlay.a().b();
   }

   private void d() {
      this.q = IMinecraft.u().getWidth() / 2.0F;
      this.r = IMinecraft.u().getHeight() / 2.0F;
      float var1 = this.q / 2.0F;
      float var2 = this.r / 2.0F;
      this.s = var1 - 217.0F;
      this.t = var2 - 76.0F;
      this.u = this.s - 6.0F - 128.0F;
      this.v = var2 - 76.0F;
      this.w = this.s + 434.0F + 6.0F;
      this.x = var2 - 76.0F;
   }

   @Override
   public void render(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
   }

   public void a(int var1, int var2, float var3) {
      this.a(var1, var2, var3, -1.0F);
   }

   public void a(int var1, int var2, float var3, float var4) {
      MatrixStack var5 = new MatrixStack();
      if (!this.n) {
         MouseUtil.h();
      }

      float var6 = var4 >= 0.0F ? var4 : KbGuiOverlay.a().c();
      ScaleUtils.a(2.0);
      Vec2i var7 = ScaleUtils.a((double)var1, (double)var2);
      this.o = var7.a();
      this.p = var7.b();
      this.d();
      Render var8 = Pulse.l().p();
      Renderer2D var9 = Pulse.l().o();
      MinecraftClient var10 = MinecraftClient.getInstance();
      int var11 = var10.getWindow().getFramebufferWidth();
      int var12 = var10.getWindow().getFramebufferHeight();

      try {
         var9.a(var11, var12);

         try {
            var9.b(2.0F, 2.0F);

            try {
               AlphaFramebuffer.a(0.0F, 0.0F, this.q, this.r);
               this.a(var5, var8);
               var9.a();
            } finally {
               var9.h();
            }

            AlphaFramebuffer.a(var8, var6, var5);
         } finally {
            var9.c();
         }
      } catch (Throwable var23) {
         var23.printStackTrace();
      }

      if (!this.n) {
         MouseUtil.i();
      }

      ScaleUtils.a();
   }

   public void a(MatrixStack var1, Render var2) {
      boolean var3 = !this.n && this.e() == null;
      Identifier var4 = TextureRegistry.a("shadow");
      var2.a(var4, 0.0F, 0.0F, this.q, this.r, Color.WHITE, var1);
      this.j.a(var1, var2, this.s, this.t, this.o, this.p, 1.0F, var3);
      this.e.a(var1, var2, this.s, this.t, this.o, this.p, 1.0F, var3);
      this.d.a(var1, var2, this.s, this.t, this.o, this.p, 1.0F, var3);
      this.f.a(var1, var2, this.s, this.t, this.o, this.p, 1.0F, var3);
      this.g.a(var1, var2, this.u, this.v, this.o, this.p, 1.0F, var3);
      this.h.a(var1, var2, this.w, this.x, this.o, this.p, 1.0F, var3);
      this.i.a(var1, var2, this.q / 2.0F, this.t + 152.0F + 82.0F, this.o, this.p, var3);
      this.m.a();
      boolean var5 = this.e() != null;
      if (var5 && this.m.j() < 1.0) {
         this.m.a(1.0, 0.2000000363812447, Easings.h);
      } else if (!var5 && this.m.j() > 0.0) {
         this.m.a(0.0, 0.2000000363812447, Easings.h);
      }

      float var6 = (float)this.m.j();
      if (var6 > 0.01F) {
         var2.a(0.0F, 0.0F, this.q, this.r, new Color(0.0F, 0.0F, 0.0F, var6 * 0.3137255F), var1);
      }

      Overlay var7 = this.e();

      for (Overlay var9 : this.k) {
         var9.a(var9 == var7);
         var9.a(var1, var2, this.o, this.p, this.q, this.r);
      }

      this.k.removeIf(Overlay::g);
   }

   public void a(MatrixStack var1, float var2) {
      this.d();
      Render var3 = Pulse.l().p();
      AlphaFramebuffer.a(0.0F, 0.0F, this.q, this.r);
      this.a(var1, var3);
      AlphaFramebuffer.a(var3, var2, var1);
   }

   @Override
   public void renderBackground(DrawContext context, int mouseX, int mouseY, float deltaTicks) {
   }

   public void a(Overlay var1) {
      this.k.add(var1);
   }

   public void a() {
      Overlay var1 = this.e();
      if (var1 != null) {
         var1.e();
      }
   }

   public void b() {
      for (Overlay var2 : this.k) {
         var2.e();
      }
   }

   private Overlay e() {
      for (int var1 = this.k.size() - 1; var1 >= 0; var1--) {
         if (!this.k.get(var1).f()) {
            return this.k.get(var1);
         }
      }

      return null;
   }

   public void c() {
      if (!this.n) {
         this.n = true;
         this.b();
         KbGuiOverlay.a().a(this);
         MouseUtil.l();
         IMinecraft.d.setScreen(this.l);
      }
   }

   public void a(int var1, float var2, float var3) {
      this.d();
      float[] var4 = this.d.a(this.s, this.t, var1);
      if (var4 == null) {
         var4 = this.h.a(this.w, this.x, var1);
      }

      float var5 = var4 != null ? var4[0] : var2;
      float var6 = var4 != null ? var4[1] : var3;
      this.a(new KeyOverlay(this, var1, var5, var6));
   }

   @Override
   public boolean mouseClicked(Click click, boolean doubled) {
      double var3 = click.x();
      double var5 = click.y();
      int var7 = click.button();
      Vec2i var8 = ScaleUtils.a(var3, var5);
      int var9 = var8.a();
      int var10 = var8.b();
      this.d();
      Overlay var11 = this.e();
      if (var11 != null) {
         if (var11.d() && var7 >= 2) {
            var11.a(1450 + var7);
            return true;
         } else if (var11.a(var9, var10, var7)) {
            return true;
         } else if (!var11.a((double)var9, (double)var10)) {
            this.a();
            Overlay var12 = this.e();
            if (var12 != null && var12 != var11) {
               var12.a(var9, var10, var7);
            }

            return true;
         } else {
            return true;
         }
      } else {
         if (var7 == 0) {
            if (this.i.a(this.q / 2.0F, this.t + 152.0F + 82.0F, var9, var10)) {
               return true;
            }

            if (this.j.a(this.s, this.t, var9, var10)) {
               return true;
            }

            if (this.e.a(this.s, this.t, var9, var10)) {
               return true;
            }

            if (this.f.a(this.s, this.t, var9, var10)) {
               return true;
            }

            if (this.g.b(this.u, this.v, var9, var10)) {
               return true;
            }

            if (this.h.a(this.w, this.x, var9, var10)) {
               return true;
            }

            if (this.d.a(this.s, this.t, var9, var10)) {
               return true;
            }
         }

         return super.mouseClicked(click, doubled);
      }
   }

   @Override
   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      if (this.e() == null) {
         this.d();
         Vec2i var9 = ScaleUtils.a(mouseX, mouseY);
         if (this.g.a(this.u, this.v, (double)var9.a(), (double)var9.b())) {
            this.g.a((float)verticalAmount);
            return true;
         }
      }

      return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
   }

   @Override
   public boolean mouseDragged(Click click, double offsetX, double offsetY) {
      int var6 = click.button();
      if (var6 == 0 && this.e() == null) {
         this.d();
         Vec2i var7 = ScaleUtils.a(click.x(), click.y());
         if (this.g.a(this.u, this.v, var7.a(), var7.b())) {
            return true;
         }
      }

      return super.mouseDragged(click, offsetX, offsetY);
   }

   @Override
   public boolean mouseReleased(Click click) {
      this.g.a();
      return super.mouseReleased(click);
   }

   @Override
   public boolean keyPressed(KeyInput input) {
      int var2 = input.key();
      int var3 = input.scancode();
      int var4 = input.modifiers();
      if (var2 == 256) {
         if (this.e() != null) {
            this.a();
         } else {
            this.c();
         }

         return true;
      } else {
         Overlay var5 = this.e();
         if (var5 != null) {
            if (var5.d()) {
               var5.a(var2);
               return true;
            } else {
               return var5.b(var2, var3, var4) ? true : true;
            }
         } else {
            return super.keyPressed(input);
         }
      }
   }

   @Override
   public boolean charTyped(CharInput input) {
      char var2 = (char)input.codepoint();
      int var3 = input.modifiers();
      Overlay var4 = this.e();
      return var4 != null && var4.a(var2, var3) ? true : super.charTyped(input);
   }

   @Override
   public void close() {
      this.c();
   }

   @Override
   public boolean shouldPause() {
      return false;
   }
}
