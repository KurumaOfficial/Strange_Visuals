package pulse.utils.render.core;

import it.unimi.dsi.fastutil.floats.FloatArrayList;
import java.util.ArrayDeque;
import java.util.Arrays;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import pulse.utils.render.backends.gl.GlBackend;

@Environment(EnvType.CLIENT)
public final class Renderer2D {
   private final GlBackend a;
   private final ArrayDeque<Renderer2D.ClipState> b = new ArrayDeque<>();
   private final FloatArrayList c = new FloatArrayList(16);
   private final TransformStack d = new TransformStack();
   private final ShapeBatcher e;
   private boolean f = false;
   private int g = 0;
   private int h = 0;
   private static final float[] i = new float[4];

   public Renderer2D(GlBackend var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("GlBackend cannot be null");
      } else {
         this.a = var1;
         this.e = new ShapeBatcher(var1);
         this.m();
      }
   }

   public void a() {
      if (this.f && this.e != null) {
         this.e.a();
      }
   }

   public GlBackend b() {
      return this.a;
   }

   public void a(int var1, int var2) {
      if (var1 > 0 && var2 > 0) {
         if (this.f) {
            this.k();
         }

         try {
            this.f = true;
            this.g = var1;
            this.h = var2;
            if (this.a != null) {
               RenderFrameMetrics.a().a(var1, var2);
               this.a.a(var1, var2);
               this.a.a(false);
            }

            this.b.clear();
            this.d.a();
            this.m();
         } catch (Exception var4) {
            this.f = false;
            System.err.println("Error in Renderer2D.begin(): " + var4.getMessage());
            var4.printStackTrace();
            throw new RuntimeException("Failed to begin render frame", var4);
         }
      } else {
         throw new IllegalArgumentException("Width and height must be positive, got: " + var1 + "x" + var2);
      }
   }

   private void k() {
      try {
         if (this.e != null) {
            this.e.a();
         }

         if (this.a != null) {
            this.a.b();
         }

         RenderFrameMetrics.a().b();
      } catch (Exception var5) {
      } finally {
         this.f = false;
         this.g = 0;
         this.h = 0;
         this.b.clear();
         this.d.a();
         this.m();
      }
   }

   private void l() {
      if (!this.f) {
         throw new IllegalStateException("begin() must be called before issuing draw commands");
      } else if (this.a == null) {
         throw new IllegalStateException("Renderer2D backend is null - initialization failed");
      } else if (this.e == null) {
         throw new IllegalStateException("Renderer2D batcher is null - initialization failed");
      }
   }

   public void a(float var1, float var2, float var3, float var4, int var5) {
      this.l();
      this.e.a(var1, var2, var3, var4, 0.0F, 0.0F, 0.0F, 0.0F, this.a(var5), this.d.d());
   }

   public void a(float var1, float var2, float var3, float var4, float var5, int var6) {
      this.a(var1, var2, var3, var4, var5, var5, var5, var5, var6);
   }

   public void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9) {
      this.l();
      float[] var10 = b(var5, var6, var7, var8);
      a(var3, var4, var10);
      this.e.a(var1, var2, var3, var4, var10[0], var10[1], var10[2], var10[3], this.a(var9), this.d.d());
   }

   public void a(int var1, float var2, float var3, float var4, float var5) {
      this.a(var1, var2, var3, var4, var5, -1, true, false);
   }

   public void a(int var1, float var2, float var3, float var4, float var5, int var6) {
      this.a(var1, var2, var3, var4, var5, var6, true, false);
   }

   public void a(int var1, float var2, float var3, float var4, float var5, int var6, boolean var7) {
      this.a(var1, var2, var3, var4, var5, var6, var7, false);
   }

   public void b(int var1, float var2, float var3, float var4, float var5) {
      this.a(var1, var2, var3, var4, var5, -1, true, true);
   }

   public void b(int var1, float var2, float var3, float var4, float var5, int var6, boolean var7) {
      this.a(var1, var2, var3, var4, var5, var6, var7, true);
   }

   public void a(int var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10) {
      this.l();
      if (var1 > 0) {
         this.a.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, this.a(var10), this.d.d(), true);
      }
   }

   public void a(int var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      this.b(var1, var2, var3, var4, var5, var6, var7, var8, var9, -1);
   }

   public void b(int var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10) {
      this.l();
      if (var1 > 0) {
         this.a.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, this.a(var10), this.d.d(), false);
      }
   }

   public void a(int var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      this.l();
      if (var1 > 0) {
         this.a.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, this.a(-1), this.d.d(), false);
      }
   }

   private void a(int var1, float var2, float var3, float var4, float var5, int var6, boolean var7, boolean var8) {
      this.l();
      if (var1 > 0) {
         float var9 = var7 ? 1.0F : 0.0F;
         float var10 = var7 ? 0.0F : 1.0F;
         this.a.a(var1, var2, var3, var4, var5, 0.0F, var9, 1.0F, var10, this.a(var6), this.d.d(), var8);
      }
   }

   public void c() {
      if (this.f) {
         try {
            if (this.e != null) {
               this.e.a();
            }

            if (this.a != null) {
               this.a.b();
            }

            RenderFrameMetrics.a().b();
         } catch (Exception var5) {
            System.err.println("Error in Renderer2D.end(): " + var5.getMessage());
            var5.printStackTrace();
         } finally {
            this.f = false;
            this.g = 0;
            this.h = 0;
            this.b.clear();
            this.d.a();
            this.m();
         }
      }
   }

   public void d() {
      this.l();
      this.e.a();
   }

   public void a(int var1, int var2, int var3, int var4) {
      this.a((float)var1, (float)var2, (float)var3, (float)var4, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   public void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      this.l();
      Renderer2D.ClipState var9 = Renderer2D.ClipState.a(var1, var2, var3, var4, var5, var6, var7, var8, this.d.d());
      Renderer2D.ClipState var10;
      if (this.b.isEmpty()) {
         var10 = var9;
      } else {
         Renderer2D.ClipState var11 = this.b.peek();
         var10 = Renderer2D.ClipState.a(var11, var9);
      }

      this.b.push(var10);
      this.a(var10);
   }

   public void e() {
      this.l();
      if (!this.b.isEmpty()) {
         this.b.pop();
         if (this.b.isEmpty()) {
            this.a.a(false);
         } else {
            this.a(this.b.peek());
         }
      }
   }

   private void a(Renderer2D.ClipState var1) {
      if (var1 == null) {
         this.a.a(false);
      } else {
         this.a.a(true);
         this.a.a(var1.x(), var1.y(), var1.w(), var1.h(), var1.roundTopLeft(), var1.roundTopRight(), var1.roundBottomRight(), var1.roundBottomLeft());
      }
   }

   public void a(float var1, float var2, float var3, float var4, int var5, float var6) {
      this.l();
      var1--;
      var2--;
      var3 += 2.0F;
      var4 += 2.0F;
      this.e.a(var1, var2, var3, var4, 0.0F, 0.0F, 0.0F, 0.0F, this.a(var5), Math.max(1.0F, var6), this.d.d());
   }

   public void a(float var1, float var2, float var3, float var4, float var5, int var6, float var7) {
      this.a(var1, var2, var3, var4, var5, var5, var5, var5, var6, var7);
   }

   public void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, float var10) {
      this.l();
      float[] var11 = b(var5, var6, var7, var8);
      var1--;
      var2--;
      var3 += 2.0F;
      var4 += 2.0F;
      a(var3, var4, var11);
      this.e.a(var1, var2, var3, var4, var11[0], var11[1], var11[2], var11[3], this.a(var9), Math.max(1.0F, var10), this.d.d());
   }

   public void a(float var1, float var2, float var3, float var4, int var5, int var6, int var7, int var8) {
      this.l();
      this.e.a(var1, var2, var3, var4, 0.0F, 0.0F, 0.0F, 0.0F, this.a(var5), this.a(var6), this.a(var7), this.a(var8), this.d.d());
   }

   public void a(float var1, float var2, float var3, float var4, float var5, int var6, int var7, int var8, int var9) {
      this.a(var1, var2, var3, var4, var5, var5, var5, var5, var6, var7, var8, var9);
   }

   public void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10, int var11, int var12) {
      this.l();
      float[] var13 = b(var5, var6, var7, var8);
      a(var3, var4, var13);
      this.e.a(var1, var2, var3, var4, var13[0], var13[1], var13[2], var13[3], this.a(var9), this.a(var10), this.a(var11), this.a(var12), this.d.d());
   }

   public void a(float var1, float var2, float var3, float var4, int var5, int var6) {
      this.a(var1, var2, var3, var4, var5, var6, var6, var5);
   }

   public void a(float var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      this.a(var1, var2, var3, var4, var5, var6, var7, var7, var6);
   }

   public void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10) {
      this.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var10, var9);
   }

   public void b(float var1, float var2, float var3, float var4, int var5, int var6) {
      this.a(var1, var2, var3, var4, var5, var5, var6, var6);
   }

   public void b(float var1, float var2, float var3, float var4, float var5, int var6, int var7) {
      this.a(var1, var2, var3, var4, var5, var6, var6, var7, var7);
   }

   public void b(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, int var9, int var10) {
      this.a(var1, var2, var3, var4, var5, var6, var7, var8, var9, var9, var10, var10);
   }

   public void b(float var1, float var2, float var3, float var4, float var5, int var6) {
      this.l();
      this.e.a(var1, var2, var3, var4, var5, this.a(var6), this.d.d());
   }

   public void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8) {
      this.a(var1, var2, var3, var4, var5, var5, var5, var5, var6, var7, var8);
   }

   public void a(float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10, int var11) {
      this.l();
      if (!(var3 <= 0.0F) && !(var4 <= 0.0F)) {
         float var12 = Math.max(0.0F, var9);
         float var13 = Math.max(0.0F, var10);
         if (!(var12 <= 0.0F) || !(var13 <= 0.0F)) {
            float[] var14 = b(var5, var6, var7, var8);
            a(var3, var4, var14);
            this.a.a(var1, var2, var3, var4, var14[0], var14[1], var14[2], var14[3], var12, var13, this.a(var11), this.d.d());
         }
      }
   }

   public void a(float[] var1) {
      this.l();
      this.d.a();
      this.d.a(var1);
   }

   public void a(float var1) {
      this.l();
      this.d.a(var1);
   }

   public void f() {
      this.l();
      this.d.c();
   }

   public void a(float var1, float var2) {
      this.l();
      this.d.a(var1, var2);
   }

   public void g() {
      this.l();
      this.d.c();
   }

   public void a(float var1, float var2, float var3, float var4, float var5, float var6) {
      this.l();
      this.d.a(var1, var2, var3, var4, var5, var6);
   }

   public void b(float var1) {
      this.b(var1, var1);
   }

   public void b(float var1, float var2) {
      this.l();
      this.d.a(var1, var2, 0.0F, 0.0F);
   }

   public void c(float var1) {
      this.c(var1, var1);
   }

   public void c(float var1, float var2) {
      this.l();
      if (this.g > 0 && this.h > 0) {
         this.d.a(var1, var2, this.g * 0.5F, this.h * 0.5F);
      } else {
         throw new IllegalStateException("Cannot compute frame center before begin(width, height) is called with positive dimensions");
      }
   }

   public void a(float var1, float var2, float var3) {
      this.a(var1, var1, var2, var3);
   }

   public void a(float var1, float var2, float var3, float var4) {
      this.l();
      this.d.a(var1, var2, var3, var4);
   }

   public void h() {
      this.l();
      this.d.c();
   }

   public void d(float var1) {
      this.l();
      float var2 = this.n();
      float var3 = e(var1);
      this.c.push(var2 * var3);
   }

   public void i() {
      this.l();
      if (this.c.size() > 1) {
         this.c.popFloat();
      }
   }

   public TransformStack j() {
      return this.d;
   }

   private void m() {
      this.c.clear();
      this.c.push(1.0F);
   }

   private float n() {
      return this.c.isEmpty() ? 1.0F : this.c.topFloat();
   }

   private int a(int var1) {
      float var2 = this.n();
      if (var2 >= 0.999F) {
         return var1;
      } else {
         int var3 = var1 >>> 24 & 0xFF;
         int var4 = var1 >>> 16 & 0xFF;
         int var5 = var1 >>> 8 & 0xFF;
         int var6 = var1 & 0xFF;
         int var7 = a(var3, var2);
         int var8 = a(var4, var2);
         int var9 = a(var5, var2);
         int var10 = a(var6, var2);
         return var7 << 24 | var8 << 16 | var9 << 8 | var10;
      }
   }

   private static int a(int var0, float var1) {
      float var2 = var0 * var1;
      if (var2 <= 0.0F) {
         return 0;
      } else {
         return var2 >= 255.0F ? 255 : Math.round(var2);
      }
   }

   private static float e(float var0) {
      if (var0 < 0.0F) {
         return 0.0F;
      } else {
         return var0 > 1.0F ? 1.0F : var0;
      }
   }

   private static float[] b(float var0, float var1, float var2, float var3) {
      i[0] = var0;
      i[1] = var1;
      i[2] = var2;
      i[3] = var3;
      return i;
   }

   private static void a(float var0, float var1, float[] var2) {
      if (var2 != null && var2.length >= 4) {
         float var3 = Math.abs(var0);
         float var4 = Math.abs(var1);

         for (int var5 = 0; var5 < 4; var5++) {
            float var6 = var2[var5];
            if (!Float.isFinite(var6)) {
               var6 = 0.0F;
            }

            var2[var5] = Math.max(0.0F, var6);
         }

         if (!(var3 <= 0.0F) && !(var4 <= 0.0F)) {
            float var7 = Math.min(var3, var4) * 0.5F;

            for (int var8 = 0; var8 < 4; var8++) {
               var2[var8] = Math.min(var2[var8], var7);
            }
         } else {
            Arrays.fill(var2, 0.0F);
         }
      } else {
         throw new IllegalArgumentException("radii");
      }
   }

   private static boolean d(float var0, float var1) {
      return Math.abs(var0 - var1) <= 1.0E-4F;
   }

   private static boolean f(float var0) {
      return Math.abs(var0) <= 1.0E-4F;
   }

   private static boolean b(float[] var0) {
      return var0 != null && var0.length >= 9
         ? d(var0[0], 1.0F) && f(var0[1]) && f(var0[2]) && f(var0[3]) && d(var0[4], 1.0F) && f(var0[5]) && f(var0[6]) && f(var0[7]) && d(var0[8], 1.0F)
         : true;
   }

   private static boolean c(float[] var0) {
      return var0 != null && var0.length >= 9 ? f(var0[1]) && f(var0[3]) && f(var0[6]) && f(var0[7]) && d(var0[8], 1.0F) : true;
   }

   private static float a(float[] var0, float var1, float var2) {
      return var0 != null && var0.length >= 9 ? var0[0] * var1 + var0[1] * var2 + var0[2] : var1;
   }

   private static float b(float[] var0, float var1, float var2) {
      return var0 != null && var0.length >= 9 ? var0[3] * var1 + var0[4] * var2 + var0[5] : var2;
   }

   private static float d(float[] var0) {
      if (var0 != null && var0.length >= 9) {
         float var1 = Math.abs(var0[0]);
         float var2 = Math.abs(var0[4]);
         float var3 = Math.min(var1, var2);
         return var3 <= 1.0E-4F ? 0.0F : var3;
      } else {
         return 1.0F;
      }
   }

   @Environment(EnvType.CLIENT)
   private record ClipState(int x, int y, int w, int h, float roundTopLeft, float roundTopRight, float roundBottomRight, float roundBottomLeft) {
      private static Renderer2D.ClipState a(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
         return a(var0, var1, var2, var3, var4, var5, var6, var7, null);
      }

      private static Renderer2D.ClipState a(float var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, float[] var8) {
         if (Float.isFinite(var0) && Float.isFinite(var1) && Float.isFinite(var2) && Float.isFinite(var3)) {
            boolean var9 = var8 != null && var8.length >= 9 && !Renderer2D.b(var8);
            float[] var10 = Renderer2D.b(var4, var5, var6, var7);
            Renderer2D.a(Math.abs(var2), Math.abs(var3), var10);
            if (!var9) {
               float var29 = (float)Math.floor(Math.min(var0, var0 + var2));
               float var30 = (float)Math.floor(Math.min(var1, var1 + var3));
               float var31 = (float)Math.ceil(Math.max(var0, var0 + var2));
               float var32 = (float)Math.ceil(Math.max(var1, var1 + var3));
               int var33 = (int)var29;
               int var34 = (int)var30;
               int var35 = Math.max(0, (int)(var31 - var29));
               int var36 = Math.max(0, (int)(var32 - var30));
               return var35 > 0 && var36 > 0
                  ? new Renderer2D.ClipState(var33, var34, var35, var36, var10[0], var10[1], var10[2], var10[3])
                  : new Renderer2D.ClipState(var33, var34, 0, 0, 0.0F, 0.0F, 0.0F, 0.0F);
            } else {
               float var11 = var0 + var2;
               float var12 = var1 + var3;
               float[] var13 = new float[]{var0, var11, var0, var11};
               float[] var14 = new float[]{var1, var1, var12, var12};
               float var15 = Float.POSITIVE_INFINITY;
               float var16 = Float.POSITIVE_INFINITY;
               float var17 = Float.NEGATIVE_INFINITY;
               float var18 = Float.NEGATIVE_INFINITY;

               for (int var19 = 0; var19 < 4; var19++) {
                  float var20 = Renderer2D.a(var8, var13[var19], var14[var19]);
                  float var21 = Renderer2D.b(var8, var13[var19], var14[var19]);
                  if (!Float.isFinite(var20) || !Float.isFinite(var21)) {
                     return new Renderer2D.ClipState(0, 0, 0, 0, 0.0F, 0.0F, 0.0F, 0.0F);
                  }

                  if (var20 < var15) {
                     var15 = var20;
                  }

                  if (var20 > var17) {
                     var17 = var20;
                  }

                  if (var21 < var16) {
                     var16 = var21;
                  }

                  if (var21 > var18) {
                     var18 = var21;
                  }
               }

               float var37 = (float)Math.floor(Math.min(var15, var17));
               float var38 = (float)Math.floor(Math.min(var16, var18));
               float var39 = (float)Math.ceil(Math.max(var15, var17));
               float var22 = (float)Math.ceil(Math.max(var16, var18));
               int var23 = (int)var37;
               int var24 = (int)var38;
               int var25 = Math.max(0, (int)(var39 - var37));
               int var26 = Math.max(0, (int)(var22 - var38));
               if (var25 > 0 && var26 > 0) {
                  if (Renderer2D.c(var8)) {
                     float var27 = Renderer2D.d(var8);
                     if (var27 > 0.0F) {
                        for (int var28 = 0; var28 < var10.length; var28++) {
                           var10[var28] *= var27;
                        }
                     } else {
                        Arrays.fill(var10, 0.0F);
                     }
                  } else {
                     Arrays.fill(var10, 0.0F);
                  }

                  Renderer2D.a(Math.abs(var39 - var37), Math.abs(var22 - var38), var10);
                  return new Renderer2D.ClipState(var23, var24, var25, var26, var10[0], var10[1], var10[2], var10[3]);
               } else {
                  return new Renderer2D.ClipState(var23, var24, 0, 0, 0.0F, 0.0F, 0.0F, 0.0F);
               }
            }
         } else {
            return new Renderer2D.ClipState(0, 0, 0, 0, 0.0F, 0.0F, 0.0F, 0.0F);
         }
      }

      private static Renderer2D.ClipState a(Renderer2D.ClipState var0, Renderer2D.ClipState var1) {
         if (var0 == null) {
            return var1;
         } else if (var1 == null) {
            return var0;
         } else {
            int var2 = Math.max(var0.x, var1.x);
            int var3 = Math.max(var0.y, var1.y);
            int var4 = Math.min(var0.x + var0.w, var1.x + var1.w);
            int var5 = Math.min(var0.y + var0.h, var1.y + var1.h);
            int var6 = Math.max(0, var4 - var2);
            int var7 = Math.max(0, var5 - var3);
            if (var6 <= 0 || var7 <= 0) {
               return new Renderer2D.ClipState(var2, var3, 0, 0, 0.0F, 0.0F, 0.0F, 0.0F);
            } else if (a(var2, var3, var6, var7, var1)) {
               return new Renderer2D.ClipState(var2, var3, var6, var7, var1.roundTopLeft, var1.roundTopRight, var1.roundBottomRight, var1.roundBottomLeft);
            } else {
               return a(var2, var3, var6, var7, var0)
                  ? new Renderer2D.ClipState(var2, var3, var6, var7, var0.roundTopLeft, var0.roundTopRight, var0.roundBottomRight, var0.roundBottomLeft)
                  : new Renderer2D.ClipState(var2, var3, var6, var7, 0.0F, 0.0F, 0.0F, 0.0F);
            }
         }
      }

      private static boolean a(int var0, int var1, int var2, int var3, Renderer2D.ClipState var4) {
         return var4 != null && var4.x == var0 && var4.y == var1 && var4.w == var2 && var4.h == var3;
      }
   }
}
