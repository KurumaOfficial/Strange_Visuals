package pulse.utils.render;

import java.awt.Color;
import java.nio.ByteBuffer;
import java.util.Optional;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL30;
import pulse.features.modules.ModuleRegistry;
import pulse.features.modules.visuals.CustomHandModule;
import pulse.utils.render.shader.ShaderProgram;
import pulse.utils.render.shader.ShaderRegistry;

@Environment(EnvType.CLIENT)
public final class HandShaderRenderer {
   private static final MinecraftClient a = MinecraftClient.getInstance();
   private static int b = 0;
   private static int c = 0;
   private static int d = 0;
   private static int e = 0;
   private static int f = 0;
   private static int g = 0;
   private static boolean h = false;
   private static int i = 0;
   private static int j = 0;
   private static int k = 0;
   private static int l = 0;
   private static int m = 0;
   private static int n = 0;

   private HandShaderRenderer() {
   }

   public static boolean a() {
      return h;
   }

   private static boolean a(CustomHandModule var0) {
      return var0 != null && var0.k() && (var0.f.a() || var0.g.a() || var0.i.a());
   }

   public static void b() {
      if (!h) {
         CustomHandModule var0 = ModuleRegistry.f;
         if (a(var0)) {
            int var1 = a.getWindow().getFramebufferWidth();
            int var2 = a.getWindow().getFramebufferHeight();
            if (var1 > 0 && var2 > 0) {
               g = GL11.glGetInteger(36006);
               if (b == 0 || e != var1 || f != var2) {
                  d();
                  if (!a(var1, var2)) {
                     GL30.glBindFramebuffer(36160, g);
                     return;
                  }

                  e = var1;
                  f = var2;
               }

               GL30.glBindFramebuffer(36008, g);
               GL30.glBindFramebuffer(36009, b);
               GL30.glBlitFramebuffer(0, 0, var1, var2, 0, 0, var1, var2, 256, 9728);
               GL30.glBindFramebuffer(36160, b);
               GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
               GL11.glClear(16384);
               h = true;
            }
         }
      }
   }

   public static void c() {
      if (h) {
         h = false;
         GL30.glBindFramebuffer(36160, g);
         CustomHandModule var0 = ModuleRegistry.f;
         if (a(var0)) {
            if (var0.i.a()) {
               c(var0);
               d(var0);
            }

            b(var0);
         }
      }
   }

   private static boolean a(int var0, int var1) {
      c = GL11.glGenTextures();
      GL11.glBindTexture(3553, c);
      GL11.glTexImage2D(3553, 0, 32856, var0, var1, 0, 6408, 5121, (ByteBuffer)null);
      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
      GL11.glTexParameteri(3553, 10242, 33071);
      GL11.glTexParameteri(3553, 10243, 33071);
      d = GL11.glGenTextures();
      GL11.glBindTexture(3553, d);
      GL11.glTexImage2D(3553, 0, 33190, var0, var1, 0, 6402, 5126, (ByteBuffer)null);
      GL11.glTexParameteri(3553, 10241, 9728);
      GL11.glTexParameteri(3553, 10240, 9728);
      GL11.glBindTexture(3553, 0);
      b = GL30.glGenFramebuffers();
      GL30.glBindFramebuffer(36160, b);
      GL30.glFramebufferTexture2D(36160, 36064, 3553, c, 0);
      GL30.glFramebufferTexture2D(36160, 36096, 3553, d, 0);
      GL11.glDrawBuffer(36064);
      int var2 = GL30.glCheckFramebufferStatus(36160);
      return var2 == 36053;
   }

   private static void b(CustomHandModule var0) {
      Optional var1 = ShaderRegistry.a().a("hand_shader");
      if (!var1.isEmpty() && ((ShaderProgram)var1.get()).b()) {
         ShaderProgram var2 = (ShaderProgram)var1.get();
         Color var3 = var0.p();
         float var4 = (float)(System.currentTimeMillis() % 100000L) / 1000.0F * var0.l.b();
         float var5 = var0.m.b();
         int var6 = a.getWindow().getFramebufferWidth();
         int var7 = a.getWindow().getFramebufferHeight();
         boolean var8 = GL11.glIsEnabled(2929);
         boolean var9 = GL11.glIsEnabled(3042);
         int var10 = GL11.glGetInteger(32873);
         int var11 = GL11.glGetInteger(34016);
         GL11.glDisable(2929);
         GL11.glEnable(3042);
         GL14.glBlendFuncSeparate(1, 771, 1, 771);
         GL13.glActiveTexture(33984);
         GL11.glBindTexture(3553, c);
         var2.d();
         Matrix4f var12 = new Matrix4f().setOrtho(0.0F, var6, var7, 0.0F, -1.0F, 1.0F);
         float[] var13 = new float[16];
         var12.get(var13);
         var2.a("ProjMat", var13);
         float[] var14 = new float[]{1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F};
         var2.a("ModelViewMat", var14);
         var2.a("time", var4);
         var2.a("screenSize", (float)var6, (float)var7);
         var2.a("baseColor", var3.getRed() / 255.0F, var3.getGreen() / 255.0F, var3.getBlue() / 255.0F, 1.0F);
         var2.a("alpha", var5);
         var2.b("handTexture", 0);
         var2.b("shaderMode", var0.f.a() ? var0.o() : -1);
         var2.b("shaderOnlyMode", var0.n.a() ? 1 : 0);
         var2.b("outlineEnabled", var0.g.a() ? 1 : 0);
         ShaderProgram.a(0.0F, 0.0F, var6, var7);
         var2.e();
         GL11.glBindTexture(3553, var10);
         GL13.glActiveTexture(var11);
         if (!var9) {
            GL11.glDisable(3042);
         }

         if (var8) {
            GL11.glEnable(2929);
         }
      }
   }

   private static void b(int var0, int var1) {
      if (i == 0 || k == 0 || m != var0 || n != var1) {
         e();
         int[] var2 = c(var0, var1);
         i = var2[0];
         j = var2[1];
         int[] var3 = c(var0, var1);
         k = var3[0];
         l = var3[1];
         m = var0;
         n = var1;
      }
   }

   private static int[] c(int var0, int var1) {
      int var2 = GL11.glGenTextures();
      GL11.glBindTexture(3553, var2);
      GL11.glTexImage2D(3553, 0, 32856, var0, var1, 0, 6408, 5121, (ByteBuffer)null);
      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
      GL11.glTexParameteri(3553, 10242, 33071);
      GL11.glTexParameteri(3553, 10243, 33071);
      GL11.glBindTexture(3553, 0);
      int var3 = GL30.glGenFramebuffers();
      GL30.glBindFramebuffer(36160, var3);
      GL30.glFramebufferTexture2D(36160, 36064, 3553, var2, 0);
      GL11.glDrawBuffer(36064);
      GL11.glClearColor(0.0F, 0.0F, 0.0F, 0.0F);
      GL11.glClear(16384);
      return new int[]{var3, var2};
   }

   private static void c(CustomHandModule var0) {
      Optional var1 = ShaderRegistry.a().a("hand_trail_accumulate");
      if (!var1.isEmpty() && ((ShaderProgram)var1.get()).b()) {
         int var2 = a.getWindow().getFramebufferWidth();
         int var3 = a.getWindow().getFramebufferHeight();
         b(var2, var3);
         boolean var4 = GL11.glIsEnabled(2929);
         boolean var5 = GL11.glIsEnabled(3042);
         int var6 = GL11.glGetInteger(34016);
         GL30.glBindFramebuffer(36160, k);
         GL11.glDisable(2929);
         GL11.glDisable(3042);
         GL13.glActiveTexture(33985);
         GL11.glBindTexture(3553, j);
         GL13.glActiveTexture(33984);
         GL11.glBindTexture(3553, c);
         ShaderProgram var7 = (ShaderProgram)var1.get();
         var7.d();
         a(var7, var2, var3);
         var7.b("handTexture", 0);
         var7.b("prevTrail", 1);
         var7.a("decay", var0.j.b());
         ShaderProgram.a(0.0F, 0.0F, var2, var3);
         var7.e();
         GL13.glActiveTexture(33985);
         GL11.glBindTexture(3553, 0);
         GL13.glActiveTexture(33984);
         GL11.glBindTexture(3553, 0);
         GL13.glActiveTexture(var6);
         if (var5) {
            GL11.glEnable(3042);
         }

         if (var4) {
            GL11.glEnable(2929);
         }

         int var8 = i;
         i = k;
         k = var8;
         int var9 = j;
         j = l;
         l = var9;
         GL30.glBindFramebuffer(36160, g);
      }
   }

   private static void d(CustomHandModule var0) {
      if (i != 0 && j != 0) {
         Optional var1 = ShaderRegistry.a().a("hand_trail");
         if (!var1.isEmpty() && ((ShaderProgram)var1.get()).b()) {
            Color var2 = var0.p();
            float var3 = (float)(System.currentTimeMillis() % 100000L) / 1000.0F * var0.l.b();
            float var4 = var0.k.b();
            int var5 = a.getWindow().getFramebufferWidth();
            int var6 = a.getWindow().getFramebufferHeight();
            boolean var7 = GL11.glIsEnabled(2929);
            boolean var8 = GL11.glIsEnabled(3042);
            int var9 = GL11.glGetInteger(32873);
            int var10 = GL11.glGetInteger(34016);
            GL11.glDisable(2929);
            GL11.glEnable(3042);
            GL14.glBlendFuncSeparate(1, 771, 1, 771);
            GL13.glActiveTexture(33984);
            GL11.glBindTexture(3553, j);
            ShaderProgram var11 = (ShaderProgram)var1.get();
            var11.d();
            a(var11, var5, var6);
            var11.a("time", var3);
            var11.a("screenSize", (float)var5, (float)var6);
            var11.a("baseColor", var2.getRed() / 255.0F, var2.getGreen() / 255.0F, var2.getBlue() / 255.0F, 1.0F);
            var11.a("density", var4);
            var11.b("trailTexture", 0);
            ShaderProgram.a(0.0F, 0.0F, var5, var6);
            var11.e();
            GL11.glBindTexture(3553, var9);
            GL13.glActiveTexture(var10);
            if (!var8) {
               GL11.glDisable(3042);
            }

            if (var7) {
               GL11.glEnable(2929);
            }
         }
      }
   }

   private static void a(ShaderProgram var0, int var1, int var2) {
      Matrix4f var3 = new Matrix4f().setOrtho(0.0F, var1, var2, 0.0F, -1.0F, 1.0F);
      float[] var4 = new float[16];
      var3.get(var4);
      var0.a("ProjMat", var4);
      float[] var5 = new float[]{1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F};
      var0.a("ModelViewMat", var5);
   }

   private static void e() {
      if (i != 0) {
         GL30.glDeleteFramebuffers(i);
         i = 0;
      }

      if (j != 0) {
         GL11.glDeleteTextures(j);
         j = 0;
      }

      if (k != 0) {
         GL30.glDeleteFramebuffers(k);
         k = 0;
      }

      if (l != 0) {
         GL11.glDeleteTextures(l);
         l = 0;
      }

      m = 0;
      n = 0;
   }

   public static void d() {
      if (b != 0) {
         GL30.glDeleteFramebuffers(b);
         b = 0;
      }

      if (c != 0) {
         GL11.glDeleteTextures(c);
         c = 0;
      }

      if (d != 0) {
         GL11.glDeleteTextures(d);
         d = 0;
      }

      e();
      e = 0;
      f = 0;
      h = false;
   }
}
