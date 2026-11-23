package pulse.utils.render.backends.gl;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL31;
import org.lwjgl.opengl.GL33;
import org.lwjgl.opengl.GL43;
import org.lwjgl.opengl.GLCapabilities;
import org.lwjgl.opengl.GLDebugMessageCallback;
import org.lwjgl.opengl.KHRDebug;
import pulse.utils.render.core.RenderFrameMetrics;

@Environment(EnvType.CLIENT)
public final class GlBackend {
   private static final int a = 4096;
   private static final int b = 16;
   private static final int c = 144;
   private static final int d = 0;
   private static final int e = 1;
   private static final int f = 2;
   private static final int g = 3;
   private static final int h = 16;
   private static final int i = 32;
   private static final int j = 64;
   private static final int k = 67108864;
   private static final float[] l = new float[]{1.0F, 0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F, 0.0F, 1.0F};
   private final boolean m;
   private final boolean n;
   private final ShaderProgram o;
   private final int p;
   private final int q;
   private final int r;
   private final ByteBuffer s;
   private int t = 0;
   private GlState.Snapshot u;
   private boolean v = false;
   private int w;
   private int x;
   private int y;
   private boolean z = false;
   private int A = 0;
   private int B = 0;
   private int C = Integer.MAX_VALUE;
   private int D = Integer.MAX_VALUE;
   private float E = 0.0F;
   private float F = 0.0F;
   private float G = 0.0F;
   private float H = 0.0F;
   private final int[] I = new int[16];
   private int J = 0;
   private final int[] K = new int[16];
   private int L = -1;
   private boolean M = false;
   private GLDebugMessageCallback N;
   private boolean O = false;

   private static int b(int var0) {
      int var1 = var0 >> 16 & 0xFF;
      int var2 = var0 >> 8 & 0xFF;
      int var3 = var0 & 0xFF;
      int var4 = var0 >>> 24 & 0xFF;
      return var4 << 24 | var3 << 16 | var2 << 8 | var1;
   }

   private void e() {
      this.c(1);
   }

   private void c(int var1) {
      if (var1 > 0) {
         if (var1 > 4096) {
            throw new IllegalArgumentException("additionalInstances must be between 1 and 4096");
         }

         if (this.t + var1 > 4096) {
            this.c();
            this.t = 0;
            this.s.clear();
            this.J = 0;
         }
      }
   }

   public GlBackend() {
      GLCapabilities var1 = GL.getCapabilities();
      this.m = var1.OpenGL43 || var1.GL_ARB_shader_storage_buffer_object;
      this.n = var1.OpenGL43 || var1.GL_KHR_debug;
      boolean var2 = var1.OpenGL33 || var1.GL_ARB_instanced_arrays;
      boolean var3 = var1.OpenGL31 || var1.GL_ARB_draw_instanced;
      if (this.m || var2 && var3) {
         String var4 = this.m ? "assets/pulse/shaders/shape.vert" : "assets/pulse/shaders/shape_compat.vert";
         this.o = ShaderProgram.a(var4, "assets/pulse/shaders/shape.frag");
         this.p = GL30.glGenVertexArrays();
         int var5 = GL15.glGenBuffers();
         GL30.glBindVertexArray(this.p);
         GL15.glBindBuffer(34962, var5);
         float[] var6 = new float[]{0.0F, 0.0F, 1.0F, 0.0F, 1.0F, 1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 0.0F, 1.0F};
         GL15.glBufferData(34962, var6, 35044);
         GL20.glEnableVertexAttribArray(0);
         GL20.glVertexAttribPointer(0, 2, 5126, false, 0, 0L);
         int var7 = 0;
         if (!this.m) {
            var7 = GL15.glGenBuffers();
            GL15.glBindBuffer(34962, var7);
            short var8 = 144;
            long var9 = 0L;
            GL20.glEnableVertexAttribArray(1);
            GL20.glVertexAttribPointer(1, 4, 5126, false, var8, var9);
            GL33.glVertexAttribDivisor(1, 1);
            var9 += 16L;
            GL20.glEnableVertexAttribArray(2);
            GL20.glVertexAttribPointer(2, 4, 5126, false, var8, var9);
            GL33.glVertexAttribDivisor(2, 1);
            var9 += 16L;
            GL20.glEnableVertexAttribArray(3);
            GL30.glVertexAttribIPointer(3, 4, 5124, var8, var9);
            GL33.glVertexAttribDivisor(3, 1);
            var9 += 16L;
            GL20.glEnableVertexAttribArray(4);
            GL20.glVertexAttribPointer(4, 4, 5126, false, var8, var9);
            GL33.glVertexAttribDivisor(4, 1);
            var9 += 16L;
            GL20.glEnableVertexAttribArray(5);
            GL20.glVertexAttribPointer(5, 4, 5126, false, var8, var9);
            GL33.glVertexAttribDivisor(5, 1);
            var9 += 16L;
            GL20.glEnableVertexAttribArray(6);
            GL30.glVertexAttribIPointer(6, 4, 5124, var8, var9);
            GL33.glVertexAttribDivisor(6, 1);
            var9 += 16L;
            GL20.glEnableVertexAttribArray(7);
            GL20.glVertexAttribPointer(7, 4, 5126, false, var8, var9);
            GL33.glVertexAttribDivisor(7, 1);
            var9 += 16L;
            GL20.glEnableVertexAttribArray(8);
            GL20.glVertexAttribPointer(8, 4, 5126, false, var8, var9);
            GL33.glVertexAttribDivisor(8, 1);
            var9 += 16L;
            GL20.glEnableVertexAttribArray(9);
            GL30.glVertexAttribIPointer(9, 1, 5124, var8, var9);
            GL33.glVertexAttribDivisor(9, 1);
            var9 += 4L;
            GL20.glEnableVertexAttribArray(10);
            GL30.glVertexAttribIPointer(10, 1, 5124, var8, var9);
            GL33.glVertexAttribDivisor(10, 1);
            GL15.glBindBuffer(34962, 0);
         }

         GL15.glBindBuffer(34962, 0);
         GL30.glBindVertexArray(0);
         this.q = this.m ? GL15.glGenBuffers() : 0;
         this.r = var7;
         this.s = ByteBuffer.allocateDirect(589824).order(ByteOrder.nativeOrder());
         if (this.n) {
            this.a(var1);
         }
      } else {
         throw new IllegalStateException("OpenGL instanced rendering is required when shader storage buffers are unavailable");
      }
   }

   public void a(int var1) {
      this.f();
      this.w = var1;
      GL30.glBindFramebuffer(36160, var1);
   }

   public void a(int var1, int var2, int var3) {
      this.f();
      this.w = var1;
      this.x = Math.max(1, var2);
      this.y = Math.max(1, var3);
      GL30.glBindFramebuffer(36160, var1);
      GL11.glViewport(0, 0, this.x, this.y);
   }

   public int a() {
      return this.w;
   }

   public void a(int var1, int var2) {
      this.w = GL11.glGetInteger(36006);
      this.x = var1;
      this.y = var2;
      this.t = 0;
      this.s.clear();
      this.J = 0;
      this.v = false;
      this.u = null;
   }

   private void f() {
      if (!this.v) {
         this.v = true;
         this.u = GlState.a();
         GL11.glViewport(0, 0, this.x, this.y);
         this.o.a();
         if (this.L == -1) {
            this.L = this.o.a("uViewport");
         }

         GL30.glBindVertexArray(this.p);
         GL20.glUniform2f(this.L, this.x, this.y);
         GL11.glDisable(2929);
         GL11.glDisable(2884);
         GL11.glDisable(3089);
         GL11.glEnable(3042);
         GL14.glBlendFuncSeparate(1, 771, 1, 771);
         GL11.glColorMask(true, true, true, true);
         if (!this.M) {
            for (int var1 = 0; var1 < 16; var1++) {
               int var2 = this.o.a("uTextures[" + var1 + "]");
               if (var2 != -1) {
                  GL20.glUniform1i(var2, var1);
               }
            }

            this.M = true;
         }
      }
   }

   public void b() {
      this.c();
      if (this.v && this.u != null) {
         GL30.glBindVertexArray(0);
         GL20.glUseProgram(0);
         GL20.glUseProgram(this.u.r);
         GL30.glBindVertexArray(this.u.s);
         GL15.glBindBuffer(34962, this.u.t);
         GL15.glBindBuffer(34963, this.u.u);
         GL13.glActiveTexture(this.u.v);
         GL11.glBindTexture(3553, this.u.w);
         GL11.glPixelStorei(3317, this.u.x);
         a(3089, this.u.c);
         a(2929, this.u.e);
         a(2884, this.u.f);
         a(3042, this.u.g);
         a(36281, this.u.h);
         GL14.glBlendFuncSeparate(this.u.i, this.u.j, this.u.k, this.u.l);
         GL11.glColorMask(this.u.m, this.u.n, this.u.o, this.u.p);
         GL11.glDepthMask(this.u.q);
         GL11.glViewport(this.u.b[0], this.u.b[1], this.u.b[2], this.u.b[3]);
         GL11.glScissor(this.u.d[0], this.u.d[1], this.u.d[2], this.u.d[3]);
      }

      this.v = false;
      this.u = null;
      this.t = 0;
      this.s.clear();
   }

   private static void a(int var0, boolean var1) {
      if (var1) {
         GL11.glEnable(var0);
      } else {
         GL11.glDisable(var0);
      }
   }

   public void c() {
      if (this.t > 0) {
         this.f();
         GL30.glBindFramebuffer(36160, this.w);
         GL11.glViewport(0, 0, this.x, this.y);
         this.o.a();
         GL30.glBindVertexArray(this.p);
         GL11.glDisable(2929);
         GL11.glDisable(2884);
         GL11.glDisable(3089);
         GL11.glEnable(3042);
         GL14.glBlendFuncSeparate(1, 771, 1, 771);
         GL11.glColorMask(true, true, true, true);
         if (this.L != -1) {
            GL20.glUniform2f(this.L, this.x, this.y);
         }

         this.s.limit(this.t * 144);
         this.s.position(0);
         if (this.m) {
            GL15.glBindBuffer(37074, this.q);
            GL15.glBufferData(37074, this.s, 35040);
            GL43.glBindBufferBase(37074, 0, this.q);
         } else {
            GL15.glBindBuffer(34962, this.r);
            GL15.glBufferData(34962, this.s, 35040);
            GL15.glBindBuffer(34962, 0);
         }

         int var1 = this.u.v;
         int var2 = this.J;

         for (int var3 = 0; var3 < var2; var3++) {
            GL13.glActiveTexture(33984 + var3);
            this.K[var3] = GL11.glGetInteger(32873);
            int var4 = this.I[var3];
            GL11.glBindTexture(3553, var4);
            GL33.glBindSampler(var3, 0);
         }

         int var5 = Math.max(0, this.t) * 2;
         if (var5 > 0) {
            RenderFrameMetrics.a().a(var5);
         }

         if (this.m) {
            GL11.glDrawArrays(4, 0, this.t * 6);
         } else {
            GL31.glDrawArraysInstanced(4, 0, 6, this.t);
         }

         for (int var6 = 0; var6 < var2; var6++) {
            GL13.glActiveTexture(33984 + var6);
            GL11.glBindTexture(3553, this.K[var6]);
         }

         GL13.glActiveTexture(var1);
         this.t = 0;
         this.s.clear();
         this.J = 0;
      }
   }

   public void a(boolean var1) {
      this.z = var1;
      if (!var1) {
         this.E = 0.0F;
         this.F = 0.0F;
         this.G = 0.0F;
         this.H = 0.0F;
      }
   }

   public void a(int var1, int var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      this.A = var1;
      this.B = var2;
      this.C = var3;
      this.D = var4;
      this.E = var5;
      this.F = var6;
      this.G = var7;
      this.H = var8;
   }

   public void a(float[] var1) {
   }

   private void a(
      int var1,
      float var2,
      float var3,
      float var4,
      float var5,
      int var6,
      int var7,
      int var8,
      int var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float[] var15,
      float var16,
      float var17,
      float var18,
      float var19,
      int var20,
      float var21,
      float var22,
      int var23
   ) {
      if (this.t >= 4096) {
         throw new IllegalStateException("Instance capacity exceeded without prior ensureInstanceCapacity call");
      } else {
         int var24 = this.t * 144;
         this.s.position(var24);
         a(this.s, var15, var2, var3, var4, var5);
         int var25 = this.z ? this.A : 0;
         int var26 = this.z ? this.B : 0;
         int var27 = this.z ? this.C : this.x;
         int var28 = this.z ? this.D : this.y;
         float var29 = this.z ? this.E : 0.0F;
         float var30 = this.z ? this.F : 0.0F;
         float var31 = this.z ? this.G : 0.0F;
         float var32 = this.z ? this.H : 0.0F;
         this.s.putInt(var25);
         this.s.putInt(var26);
         this.s.putInt(var27);
         this.s.putInt(var28);
         this.s.putFloat(var29);
         this.s.putFloat(var30);
         this.s.putFloat(var31);
         this.s.putFloat(var32);
         this.s.putFloat(var2);
         this.s.putFloat(var3);
         this.s.putFloat(var4);
         this.s.putFloat(var5);
         this.s.putInt(b(var6));
         this.s.putInt(b(var7));
         this.s.putInt(b(var8));
         this.s.putInt(b(var9));
         float var33 = a(var10);
         float var34 = a(var11);
         float var35 = a(var12);
         float var36 = a(var13);
         this.s.putFloat(var33);
         this.s.putFloat(var34);
         this.s.putFloat(var35);
         this.s.putFloat(var36);
         this.s.putFloat(var16);
         this.s.putFloat(var17);
         this.s.putFloat(var18);
         this.s.putFloat(var19);
         int var37 = var1;
         if (var1 == 1) {
            int var38 = Math.max(0, Math.min(255, Math.round(var14)));
            var37 = var1 | var38 << 2;
         }

         if (var1 == 2) {
            float var44 = var21 % 360.0F;
            if (var44 < 0.0F) {
               var44 += 360.0F;
            }

            int var39 = Math.max(0, Math.min(255, Math.round(var44 / 360.0F * 255.0F)));
            float var40 = Math.max(0.0F, Math.min(1.0F, var22));
            int var41 = Math.max(0, Math.min(255, Math.round(var40 * 255.0F)));
            var37 |= var39 << 10;
            var37 |= var41 << 18;
         }

         if (var1 == 3 && var14 > 0.0F) {
            var37 |= 4;
         }

         var37 |= var23;
         this.s.putInt(var37);
         this.s.putInt(var20);
         this.s.putInt(0);
         this.s.putInt(0);
         this.t++;
      }
   }

   private static void a(ByteBuffer var0, float[] var1, float var2, float var3, float var4, float var5) {
      float[] var6 = var1 != null && var1.length >= 6 ? var1 : l;
      float var7 = var2 + var4;
      float var8 = var3 + var5;
      a(var0, var6, var2, var3);
      a(var0, var6, var7, var3);
      a(var0, var6, var7, var8);
      a(var0, var6, var2, var8);
   }

   private static void a(ByteBuffer var0, float[] var1, float var2, float var3) {
      float var4 = var1[0] * var2 + var1[1] * var3 + var1[2];
      float var5 = var1[3] * var2 + var1[4] * var3 + var1[5];
      var0.putFloat(var4);
      var0.putFloat(var5);
   }

   private static float a(float var0) {
      if (!Float.isFinite(var0)) {
         return 0.0F;
      } else {
         return var0 <= 0.0F ? 0.0F : var0;
      }
   }

   private void a(
      int var1,
      float var2,
      float var3,
      float var4,
      float var5,
      int var6,
      float var7,
      float var8,
      float[] var9,
      float var10,
      float var11,
      float var12,
      float var13,
      int var14,
      float var15,
      float var16
   ) {
      this.a(var1, var2, var3, var4, var5, var6, var6, var6, var6, var7, var7, var7, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, 0);
   }

   public void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, float[] var10) {
      this.e();
      this.a(0, var1, var2, var3, var4, var9, var9, var9, var9, var5, var6, var7, var8, 0.0F, var10, 0.0F, 0.0F, 1.0F, 1.0F, -1, 0.0F, 1.0F, 0);
   }

   public void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, float var10, float[] var11) {
      this.e();
      this.a(1, var1, var2, var3, var4, var9, var9, var9, var9, var5, var6, var7, var8, var10, var11, 0.0F, 0.0F, 1.0F, 1.0F, -1, 0.0F, 1.0F, 0);
   }

   public void a(
      float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10, int var11, int var12, float[] var13
   ) {
      this.e();
      this.a(0, var1, var2, var3, var4, var9, var10, var11, var12, var5, var6, var7, var8, 0.0F, var13, 0.0F, 0.0F, 1.0F, 1.0F, -1, 0.0F, 1.0F, 0);
   }

   public void a(float var1, float var2, float var3, float var4, float var5, int var6, float[] var7) {
      float var8 = var3 * 2.0F;
      this.e();
      this.a(2, var1 - var3, var2 - var3, var8, var8, var6, 0.0F, 0.0F, var7, 0.0F, 0.0F, 1.0F, 1.0F, -1, var4, var5);
   }

   public void a(
      float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, int var11, float[] var12
   ) {
      if (!(var3 <= 0.0F) && !(var4 <= 0.0F)) {
         float var13 = var9 > 0.0F ? var9 : 0.0F;
         float var14 = var10 > 0.0F ? var10 : 0.0F;
         float var15 = var14 + var13 * 3.0F;
         float var16 = var1 - var15;
         float var17 = var2 - var15;
         float var18 = var3 + var15 * 2.0F;
         float var19 = var4 + var15 * 2.0F;
         if (!(var18 <= 0.0F) && !(var19 <= 0.0F)) {
            this.e();
            this.a(
               0,
               var16,
               var17,
               var18,
               var19,
               var11,
               var11,
               var11,
               var11,
               var5,
               var6,
               var7,
               var8,
               0.0F,
               var12,
               var3,
               var4,
               Math.max(var13, 0.001F),
               var14,
               0,
               0.0F,
               1.0F,
               67108864
            );
         }
      }
   }

   public void a(int var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10, float[] var11) {
      this.e();
      int var12 = this.d(var1);
      this.a(3, var2, var3, var4, var5, var10, 0.0F, 0.0F, var11, var6, var7, var8, var9, var12, 0.0F, 1.0F);
   }

   public void a(
      int var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, int var11, float[] var12
   ) {
      this.e();
      int var13 = this.d(var1);
      this.a(3, var2, var3, var4, var5, var11, var10, 0.0F, var12, var6, var7, var8, var9, var13, 0.0F, 1.0F);
   }

   public void b(int var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10, float[] var11) {
      this.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, false);
   }

   public void a(
      int var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10, float[] var11, boolean var12
   ) {
      this.e();
      int var13 = this.d(var1);
      int var14 = var12 ? 64 : 0;
      this.a(3, var2, var3, var4, var5, var10, var10, var10, var10, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, var11, var6, var7, var8, var9, var13, 0.0F, 1.0F, var14);
   }

   public void b(
      int var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, int var11, float[] var12
   ) {
      this.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, false);
   }

   public void a(
      int var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      int var11,
      float[] var12,
      boolean var13
   ) {
      this.e();
      int var14 = this.d(var1);
      int var15 = var13 ? 64 : 0;
      this.a(3, var2, var3, var4, var5, var11, var11, var11, var11, var10, var10, var10, var10, 1.0F, var12, var6, var7, var8, var9, var14, 0.0F, 1.0F, var15);
   }

   public void c(
      int var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, int var11, float[] var12
   ) {
      this.e();
      this.b(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, false);
   }

   public void b(
      int var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      int var11,
      float[] var12,
      boolean var13
   ) {
      this.e();
      int var14 = this.d(var1);
      byte var15 = 8;
      if (var13) {
         var15 |= 32;
      }

      this.a(3, var2, var3, var4, var5, var11, var11, var11, var11, var10, var10, var10, var10, 1.0F, var12, var6, var7, var8, var9, var14, 0.0F, 1.0F, var15);
   }

   public void c(int var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10, float[] var11) {
      this.e();
      int var12 = this.d(var1);
      byte var13 = 8;
      this.a(3, var2, var3, var4, var5, var10, var10, var10, var10, 0.0F, 0.0F, 0.0F, 0.0F, 1.0F, var11, var6, var7, var8, var9, var12, 0.0F, 1.0F, var13);
   }

   public void d(
      int var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, int var11, float[] var12
   ) {
      if (var1 > 0) {
         this.e();
         int var13 = this.d(var1);
         float var14 = var2 > 0.0F ? var2 : 0.001F;
         this.a(3, var3, var4, var5, var6, var11, var11, var11, var11, var14, var14, var14, var14, 0.0F, var12, var7, var8, var9, var10, var13, 0.0F, 1.0F, 16);
      }
   }

   private int d(int var1) {
      for (int var2 = 0; var2 < this.J; var2++) {
         if (this.I[var2] == var1) {
            return var2;
         }
      }

      if (this.J >= 16) {
         this.c();
      }

      int var3 = this.J;
      this.I[var3] = var1;
      this.J++;
      return var3;
   }

   public void a(ByteBuffer var1, int var2) {
   }

   public int a(int var1, int var2, ByteBuffer var3) {
      if (var1 <= 0 || var2 <= 0) {
         throw new IllegalArgumentException("Invalid MSDF texture dimensions: " + var1 + "x" + var2);
      } else if (var3 == null) {
         throw new IllegalArgumentException("data");
      } else {
         int var4 = GL11.glGenTextures();
         GL11.glBindTexture(3553, var4);
         GL11.glTexParameteri(3553, 10241, 9729);
         GL11.glTexParameteri(3553, 10240, 9729);
         GL12.glTexParameteri(3553, 33084, 0);
         GL12.glTexParameteri(3553, 33085, 0);
         GL11.glTexParameteri(3553, 10242, 33071);
         GL11.glTexParameteri(3553, 10243, 33071);
         GL11.glPixelStorei(3317, 1);
         GL12.glPixelStorei(3314, 0);
         var3.rewind();
         GL11.glTexImage2D(3553, 0, 32856, var1, var2, 0, 6408, 5121, var3);
         GL11.glBindTexture(3553, 0);
         return var4;
      }
   }

   public int b(int var1, int var2) {
      int var3 = GL11.glGenTextures();
      GL11.glBindTexture(3553, var3);
      GL11.glTexParameteri(3553, 10241, 9729);
      GL11.glTexParameteri(3553, 10240, 9729);
      GL12.glTexParameteri(3553, 33084, 0);
      GL12.glTexParameteri(3553, 33085, 0);
      GL11.glTexParameteri(3553, 10242, 33071);
      GL11.glTexParameteri(3553, 10243, 33071);
      GL11.glTexParameteri(3553, 36418, 6403);
      GL11.glTexParameteri(3553, 36419, 6403);
      GL11.glTexParameteri(3553, 36420, 6403);
      GL11.glTexParameteri(3553, 36421, 6403);
      GL11.glPixelStorei(3317, 1);
      GL12.glPixelStorei(3314, 0);
      GL11.glTexImage2D(3553, 0, 33321, var1, var2, 0, 6403, 5121, (ByteBuffer)null);
      GL11.glBindTexture(3553, 0);
      return var3;
   }

   public void a(int var1, int var2, int var3, int var4, int var5, ByteBuffer var6) {
      int var7 = GL11.glGetInteger(3317);
      int var8 = GL11.glGetInteger(3314);
      var6.order(ByteOrder.nativeOrder());
      GL11.glBindTexture(3553, var1);
      GL11.glPixelStorei(3317, 1);
      GL12.glPixelStorei(3314, 0);
      GL11.glTexSubImage2D(3553, 0, var2, var3, var4, var5, 6403, 5121, var6);
      GL12.glPixelStorei(3314, var8);
      GL11.glPixelStorei(3317, var7);
      GL11.glBindTexture(3553, 0);
   }

   public void a(int var1, int var2, int var3, int var4, int var5, ByteBuffer var6, int var7) {
      int var8 = GL11.glGetInteger(3317);
      int var9 = GL11.glGetInteger(3314);
      var6.order(ByteOrder.nativeOrder());
      GL11.glBindTexture(3553, var1);
      GL11.glPixelStorei(3317, 1);
      GL12.glPixelStorei(3314, var7);
      GL11.glTexSubImage2D(3553, 0, var2, var3, var4, var5, 6403, 5121, var6);
      GL12.glPixelStorei(3314, var9);
      GL11.glPixelStorei(3317, var8);
      GL11.glBindTexture(3553, 0);
   }

   public void d() {
      if (!this.O) {
         this.O = true;
         this.J = 0;
         GL30.glBindVertexArray(0);
         GL20.glUseProgram(0);
         if (this.p != 0) {
            GL30.glDeleteVertexArrays(this.p);
         }

         if (this.q != 0) {
            GL15.glDeleteBuffers(this.q);
         }

         if (this.r != 0) {
            GL15.glDeleteBuffers(this.r);
         }

         this.o.b();
         if (this.N != null) {
            this.N.free();
            this.N = null;
         }
      }
   }

   private void a(GLCapabilities var1) {
      if (this.N == null) {
         this.N = GLDebugMessageCallback.create((var0, var1x, var2, var3, var4, var5, var7) -> {
            String var9 = GLDebugMessageCallback.getMessage(var4, var5);
            if (var3 != 33387) {
               System.err.println("[OpenGL] " + var9 + " (severity=" + e(var3) + ")");
            }
         });
         if (var1.OpenGL43) {
            GL11.glEnable(37600);
            GL11.glEnable(33346);
            GL43.glDebugMessageCallback(this.N, 0L);
            GL43.glDebugMessageControl(4352, 4352, 33387, (int[])null, false);
         } else {
            GL11.glEnable(37600);
            GL11.glEnable(33346);
            KHRDebug.glDebugMessageCallback(this.N, 0L);
            KHRDebug.glDebugMessageControl(4352, 4352, 33387, (int[])null, false);
         }
      }
   }

   private static String e(int var0) {
      return switch (var0) {
         case 33387 -> "NOTIFICATION";
         case 37190 -> "HIGH";
         case 37191 -> "MEDIUM";
         case 37192 -> "LOW";
         default -> Integer.toString(var0);
      };
   }
}
