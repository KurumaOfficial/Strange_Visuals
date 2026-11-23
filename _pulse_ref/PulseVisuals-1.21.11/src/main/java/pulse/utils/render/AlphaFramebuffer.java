package pulse.utils.render;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import java.nio.FloatBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.render.state.TexturedQuadGuiElementRenderState;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Matrix3x2f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL30;
import org.lwjgl.system.MemoryStack;
import pulse.Pulse;
import pulse.features.modules.hud.HudRenderContext;
import pulse.utils.render.backends.gl.GlBackend;
import pulse.utils.render.core.Renderer2D;

@Environment(EnvType.CLIENT)
public class AlphaFramebuffer {
   private static final MinecraftClient a = MinecraftClient.getInstance();
   private static final List<AlphaFramebuffer.Target> b = new ArrayList<>();
   private static final List<AlphaFramebuffer.Target> c = new ArrayList<>();
   private static List<AlphaFramebuffer.Target> d = b;
   private static int e = 0;
   private static DrawContext f;
   private static final Deque<AlphaFramebuffer.Scope> g = new ArrayDeque<>();

   public static void a(DrawContext var0) {
      if (f != var0) {
         f = var0;
         e = 0;
      }

      d = b;
   }

   public static void b(DrawContext var0) {
      if (f != var0) {
         f = var0;
      }

      d = c;
      e = 0;
   }

   public static void a(float var0, float var1, float var2, float var3) {
      RenderSystem.assertOnRenderThread();
      Renderer2D var4 = Pulse.l().o();
      if (var4 != null && !(var2 <= 0.0F) && !(var3 <= 0.0F)) {
         float var5 = ScaleUtils.d();
         float var6 = (float)Math.floor(var0);
         float var7 = (float)Math.floor(var1);
         float var8 = (float)Math.ceil(var0 + var2) - var6;
         float var9 = (float)Math.ceil(var1 + var3) - var7;
         int var10 = Math.max(1, Math.round(var8 * var5));
         int var11 = Math.max(1, Math.round(var9 * var5));
         AlphaFramebuffer.Target var12 = a(var10, var11);
         if (var12 != null) {
            var4.a();
            GlBackend var13 = var4.b();
            AlphaFramebuffer.Scope var14 = new AlphaFramebuffer.Scope();
            var14.a = var12;
            var14.b = d == b;
            var14.c = var13.a();
            var14.e = GL11.glGetInteger(36006);
            var14.d = GL11.glGetInteger(36010);
            var14.f = var6;
            var14.g = var7;
            var14.h = var8;
            var14.i = var9;
            g.push(var14);
            var13.a(var12.b, var10, var11);
            e();
            b();
            var4.a(-var6, -var7);
            var14.j = true;
         }
      }
   }

   public static void a(Render var0, float var1, MatrixStack var2) {
      RenderSystem.assertOnRenderThread();
      if (!g.isEmpty()) {
         AlphaFramebuffer.Scope var3 = g.pop();
         Renderer2D var4 = Pulse.l().o();
         if (var4 != null) {
            AlphaFramebuffer.Target var5 = var3.a;
            var4.a();
            if (var3.j) {
               var4.g();
            }

            var4.b().a(var3.c, a.getWindow().getFramebufferWidth(), a.getWindow().getFramebufferHeight());
            GL30.glBindFramebuffer(36008, var3.d);
            GL30.glBindFramebuffer(36009, var3.e);
            boolean var6 = !g.isEmpty();
            if (var6) {
               b();
            }

            float var7 = Math.max(0.0F, Math.min(1.0F, var1));
            if (!(var7 <= 0.001F) && var5 != null && var5.a != null) {
               int var8 = Math.max(0, Math.min(255, Math.round(var7 * 255.0F)));
               int var9 = var8 << 24 | var8 << 16 | var8 << 8 | var8;
               if (!var6 && !var3.b) {
                  DrawContext var16 = HudRenderContext.a();
                  if (var16 != null) {
                     float var18 = ScaleUtils.d() / a.getWindow().getScaleFactor();
                     float var12 = var3.f * var18;
                     float var13 = var3.g * var18;
                     int var14 = Math.max(1, Math.round(var3.h * var18));
                     int var15 = Math.max(1, Math.round(var3.i * var18));
                     var16.state
                        .addSimpleElement(
                           new TexturedQuadGuiElementRenderState(
                              RenderPipelines.GUI_TEXTURED_PREMULTIPLIED_ALPHA,
                              TextureSetup.of(var5.a.getColorAttachmentView(), RenderSystem.getSamplerCache().get(FilterMode.NEAREST)),
                              new Matrix3x2f().translation(var12, var13),
                              0,
                              0,
                              var14,
                              var15,
                              0.0F,
                              1.0F,
                              1.0F,
                              0.0F,
                              var9,
                              var16.scissorStack.peekLast()
                           )
                        );
                  }
               } else {
                  if (var5.a.getColorAttachment() instanceof GlTexture var10) {
                     int var17 = var10.getGlId();
                     var4.b(var17, var3.f, var3.g, var3.h, var3.i, var9, true);
                  }
               }
            }
         }
      }
   }

   public static boolean a() {
      return !g.isEmpty();
   }

   public static void b() {
      if (!g.isEmpty()) {
         GL14.glBlendFuncSeparate(770, 771, 1, 771);
      }
   }

   public static void c() {
      RenderSystem.assertOnRenderThread();

      for (AlphaFramebuffer.Target var1 : b) {
         var1.a();
      }

      for (AlphaFramebuffer.Target var3 : c) {
         var3.a();
      }

      b.clear();
      c.clear();
      d = b;
      e = 0;
      f = null;
      g.clear();
   }

   public static void d() {
      c();
   }

   private static AlphaFramebuffer.Target a(int var0, int var1) {
      DrawContext var2 = HudRenderContext.a();
      if (f != var2) {
         a(var2);
      }

      int var3 = e++;

      while (d.size() <= var3) {
         d.add(new AlphaFramebuffer.Target());
      }

      AlphaFramebuffer.Target var4 = d.get(var3);
      return var4.a(var0, var1) ? var4 : null;
   }

   private static void e() {
      try (MemoryStack var0 = MemoryStack.stackPush()) {
         FloatBuffer var1 = var0.mallocFloat(4);
         GL11.glGetFloatv(3106, var1);
         boolean var2 = GL11.glIsEnabled(3089);
         GL11.glDisable(3089);
         GL11.glColorMask(true, true, true, true);
         GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
         GL11.glClear(16384);
         GL11.glClearColor(var1.get(0), var1.get(1), var1.get(2), var1.get(3));
         if (var2) {
            GL11.glEnable(3089);
         }
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class Scope {
      AlphaFramebuffer.Target a;
      boolean b;
      int c;
      int d;
      int e;
      float f;
      float g;
      float h;
      float i;
      boolean j;
   }

   @Environment(EnvType.CLIENT)
   private static final class Target {
      private SimpleFramebuffer a;
      private int b = 0;
      private int c = 0;
      private int d = 0;

      private boolean a(int var1, int var2) {
         if (this.b != 0 && this.a != null && this.c == var1 && this.d == var2) {
            return true;
         } else {
            int var3 = GL11.glGetInteger(36006);
            int var4 = GL11.glGetInteger(36010);
            this.a();
            this.a = new SimpleFramebuffer("Pulse AlphaFramebuffer", var1, var2, false);
            if (this.a.getColorAttachment() instanceof GlTexture var5) {
               int var8 = var5.getGlId();
               GL11.glBindTexture(3553, var8);
               GL11.glTexParameteri(3553, 10242, 33071);
               GL11.glTexParameteri(3553, 10243, 33071);
               GL11.glBindTexture(3553, 0);
               this.b = GL30.glGenFramebuffers();
               GL30.glBindFramebuffer(36160, this.b);
               GL30.glFramebufferTexture2D(36160, 36064, 3553, var8, 0);
               GL11.glDrawBuffer(36064);
               int var7 = GL30.glCheckFramebufferStatus(36160);
               if (var7 != 36053) {
                  this.a();
                  GL30.glBindFramebuffer(36009, var3);
                  GL30.glBindFramebuffer(36008, var4);
                  return false;
               } else {
                  GL30.glBindFramebuffer(36009, var3);
                  GL30.glBindFramebuffer(36008, var4);
                  this.c = var1;
                  this.d = var2;
                  return true;
               }
            } else {
               this.a();
               GL30.glBindFramebuffer(36009, var3);
               GL30.glBindFramebuffer(36008, var4);
               return false;
            }
         }
      }

      private void a() {
         if (this.b != 0) {
            GL30.glDeleteFramebuffers(this.b);
            this.b = 0;
         }

         if (this.a != null) {
            this.a.delete();
            this.a = null;
         }

         this.c = 0;
         this.d = 0;
      }
   }
}
