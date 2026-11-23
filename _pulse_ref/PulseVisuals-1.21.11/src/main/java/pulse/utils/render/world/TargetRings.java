package pulse.utils.render.world;

import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.buffers.GpuBuffer.MappedView;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.awt.Color;
import java.util.OptionalInt;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import pulse.mixin.accessor.RenderPipelinesInvoker;
import pulse.features.modules.ModuleRegistry;
import pulse.features.modules.visuals.TargetESPModule;

@Environment(EnvType.CLIENT)
public final class TargetRings {
   private static final String d = "pulse";
   public static final RenderPipeline a = RenderPipelinesInvoker.pulse$register(
      RenderPipeline.builder()
         .withLocation(Identifier.of("pulse", "pipeline/jfa_init"))
         .withVertexShader(Identifier.of("minecraft", "core/screenquad"))
         .withFragmentShader(Identifier.of("pulse", "post/jfa_init"))
         .withSampler("InSampler")
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withColorWrite(true, true)
         .withCull(false)
         .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
         .build()
   );
   public static final RenderPipeline b = RenderPipelinesInvoker.pulse$register(
      RenderPipeline.builder()
         .withLocation(Identifier.of("pulse", "pipeline/jfa_step"))
         .withVertexShader(Identifier.of("minecraft", "core/screenquad"))
         .withFragmentShader(Identifier.of("pulse", "post/jfa_step"))
         .withSampler("InSampler")
         .withUniform("Jfa", UniformType.UNIFORM_BUFFER)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withColorWrite(true, true)
         .withCull(false)
         .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
         .build()
   );
   public static final RenderPipeline c = RenderPipelinesInvoker.pulse$register(
      RenderPipeline.builder()
         .withLocation(Identifier.of("pulse", "pipeline/jfa_rings"))
         .withVertexShader(Identifier.of("minecraft", "core/screenquad"))
         .withFragmentShader(Identifier.of("pulse", "post/jfa_rings"))
         .withSampler("InSampler")
         .withSampler("MaskSampler")
         .withUniform("Rings", UniformType.UNIFORM_BUFFER)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withColorWrite(true, true)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT_PREMULTIPLIED_ALPHA)
         .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
         .build()
   );
   private static final long e = System.nanoTime();
   private static final Framebuffer[] f = new Framebuffer[2];
   private static MappableRingBuffer g;
   private static MappableRingBuffer h;
   private static boolean i;
   private static boolean j;
   private static float k;
   private static LivingEntity l;
   private static Color m;
   private static final Matrix4f n = new Matrix4f();
   private static Vec3d o = Vec3d.ZERO;
   private static final Vector4f p = new Vector4f();
   private static final int[] q = new int[4];

   private TargetRings() {
   }

   public static void a(Matrix4f var0, Matrix4f var1) {
      TargetESPModule var2 = ModuleRegistry.i;
      i = false;
      j = false;
      l = null;
      if (var2 != null && var2.n()) {
         n.set(var1).mul(var0);
         MinecraftClient var3 = MinecraftClient.getInstance();
         if (var3.gameRenderer != null && var3.gameRenderer.getCamera() != null) {
            o = var3.gameRenderer.getCamera().getCameraPos();
         }

         float var4 = var2.p();
         LivingEntity var5 = var2.o();
         if (!(var4 <= 0.01F) && var5 != null) {
            i = true;
            k = var4;
            l = var5;
            m = var2.v();
         }
      }
   }

   public static boolean a() {
      return i;
   }

   public static boolean b() {
      return j;
   }

   public static boolean a(Framebuffer var0) {
      TargetESPModule var1 = ModuleRegistry.i;
      if (var1 != null && i && var0 != null) {
         MinecraftClient var2 = MinecraftClient.getInstance();
         Framebuffer var3 = var2.getFramebuffer();
         if (var3 == null) {
            return false;
         } else {
            float var4 = k;
            LivingEntity var5 = l;
            if (!(var4 <= 0.01F) && var5 != null) {
               Color var6 = m != null ? m : Color.WHITE;
               int var7 = var0.textureWidth;
               int var8 = var0.textureHeight;
               if (var7 > 0 && var8 > 0) {
                  int var9 = Math.max(1, var7 / 2);
                  int var10 = Math.max(1, var8 / 2);

                  for (int var11 = 0; var11 < 2; var11++) {
                     f[var11] = a(f[var11], var9, var10);
                  }

                  GpuTextureView var52 = var0.getColorAttachmentView();
                  GpuTextureView var12 = var3.getColorAttachmentView();
                  GpuTextureView var13 = f[0].getColorAttachmentView();
                  GpuTextureView var14 = f[1].getColorAttachmentView();
                  GpuTexture var15 = f[0].getColorAttachment();
                  GpuTexture var16 = f[1].getColorAttachment();
                  if (var52 != null && var12 != null && var13 != null && var14 != null && var15 != null && var16 != null) {
                     float var17 = 1.0F - (1.0F - var4) * (1.0F - var4);
                     float var18 = (float)var7 / Math.max(1, var2.getWindow().getWidth());
                     float var19 = var1.r() * var18;
                     float var20 = var1.s() * var18;
                     float var21 = var1.q() * var18 * var17;
                     float var22 = var21 + var20 * 0.5F + 2.0F;
                     int var23 = 1;

                     while ((1 << var23) - 1 < var22 / 2.0F && var23 < 12) {
                        var23++;
                     }

                     int[] var24 = a(var5, var7, var8, var22);
                     boolean var25 = var24 != null;
                     float var26 = (float)((System.nanoTime() - e) / 1.0E9 * var1.t() / var1.r() % 1.0);
                     CommandEncoder var27 = RenderSystem.getDevice().createCommandEncoder();
                     GpuSampler var28 = RenderSystem.getSamplerCache().get(FilterMode.NEAREST);
                     var27.clearColorTexture(var15, -1);
                     var27.clearColorTexture(var16, -1);
                     int var29 = 0;
                     int var30 = 0;
                     int var31 = var9;
                     int var32 = var10;
                     if (var25) {
                        var29 = var24[0] / 2;
                        var30 = var24[1] / 2;
                        var31 = Math.max(1, var24[2] / 2);
                        var32 = Math.max(1, var24[3] / 2);
                     }

                     try (RenderPass var33 = var27.createRenderPass(() -> "jfa_init", var13, OptionalInt.empty())) {
                        if (var25) {
                           var33.enableScissor(var29, var30, var31, var32);
                        }

                        var33.setPipeline(a);
                        var33.bindTexture("InSampler", var52, var28);
                        var33.draw(0, 3);
                     }

                     if (g == null) {
                        g = new MappableRingBuffer(() -> "Pulse JFA Step UBO", 130, new Std140SizeCalculator().putVec4().get());
                     }

                     byte var53 = 0;
                     byte var34 = 1;

                     for (int var35 = 0; var35 < var23; var35++) {
                        float var36 = 1 << var23 - 1 - var35;

                        try (MappedView var37 = var27.mapBuffer(g.getBlocking(), false, true)) {
                           Std140Builder.intoBuffer(var37.data()).putVec4(var36, 0.0F, 0.0F, 0.0F);
                        }

                        GpuTextureView var57 = f[var53].getColorAttachmentView();
                        GpuTextureView var38 = f[var34].getColorAttachmentView();
                        if (var57 == null || var38 == null) {
                           break;
                        }

                        try (RenderPass var39 = var27.createRenderPass(() -> "jfa_step", var38, OptionalInt.empty())) {
                           if (var25) {
                              var39.enableScissor(var29, var30, var31, var32);
                           }

                           var39.setPipeline(b);
                           var39.setUniform("Jfa", g.getBlocking());
                           var39.bindTexture("InSampler", var57, var28);
                           var39.draw(0, 3);
                        }

                        g.rotate();
                        byte var58 = var53;
                        var53 = var34;
                        var34 = var58;
                     }

                     if (h == null) {
                        h = new MappableRingBuffer(() -> "Pulse JFA Rings UBO", 130, new Std140SizeCalculator().putVec4().putVec4().get());
                     }

                     try (MappedView var54 = var27.mapBuffer(h.getBlocking(), false, true)) {
                        Std140Builder.intoBuffer(var54.data())
                           .putVec4(var19, var20, var26, var21)
                           .putVec4(var6.getRed() / 255.0F, var6.getGreen() / 255.0F, var6.getBlue() / 255.0F, 1.0F);
                     }

                     GpuTextureView var55 = f[var53].getColorAttachmentView();
                     if (var55 == null) {
                        h.rotate();
                        return false;
                     } else {
                        try (RenderPass var56 = var27.createRenderPass(() -> "jfa_rings", var12, OptionalInt.empty())) {
                           if (var25) {
                              var56.enableScissor(var24[0], var24[1], var24[2], var24[3]);
                           }

                           var56.setPipeline(c);
                           var56.setUniform("Rings", h.getBlocking());
                           var56.bindTexture("InSampler", var55, var28);
                           var56.bindTexture("MaskSampler", var52, var28);
                           var56.draw(0, 3);
                        }

                        h.rotate();
                        j = true;
                        return true;
                     }
                  } else {
                     return false;
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         }
      } else {
         return false;
      }
   }

   private static int[] a(LivingEntity var0, int var1, int var2, float var3) {
      Box var4 = var0.getBoundingBox().expand(1.0);
      double var5 = o.x;
      double var7 = o.y;
      double var9 = o.z;
      float var11 = Float.MAX_VALUE;
      float var12 = Float.MAX_VALUE;
      float var13 = -Float.MAX_VALUE;
      float var14 = -Float.MAX_VALUE;
      boolean var15 = false;
      int var16 = 0;
      Vector4f var17 = p;

      for (int var18 = 0; var18 < 8; var18++) {
         double var19 = (var18 & 1) == 0 ? var4.minX : var4.maxX;
         double var21 = (var18 & 2) == 0 ? var4.minY : var4.maxY;
         double var23 = (var18 & 4) == 0 ? var4.minZ : var4.maxZ;
         var17.set((float)(var19 - var5), (float)(var21 - var7), (float)(var23 - var9), 1.0F);
         var17.mul(n);
         if (var17.w <= 1.0E-4F) {
            var16++;
         } else {
            float var25 = var17.x / var17.w;
            float var26 = var17.y / var17.w;
            float var27 = (var25 * 0.5F + 0.5F) * var1;
            float var28 = (var26 * 0.5F + 0.5F) * var2;
            if (var27 < var11) {
               var11 = var27;
            }

            if (var27 > var13) {
               var13 = var27;
            }

            if (var28 < var12) {
               var12 = var28;
            }

            if (var28 > var14) {
               var14 = var28;
            }

            var15 = true;
         }
      }

      if (!var15) {
         return null;
      } else if (var16 > 0) {
         return null;
      } else {
         int var29 = (int)Math.floor(var11 - var3);
         int var31 = (int)Math.floor(var12 - var3);
         int var20 = (int)Math.ceil(var13 + var3);
         int var34 = (int)Math.ceil(var14 + var3);
         var29 = Math.max(0, Math.min(var1, var29));
         var31 = Math.max(0, Math.min(var2, var31));
         var20 = Math.max(0, Math.min(var1, var20));
         var34 = Math.max(0, Math.min(var2, var34));
         int var22 = var20 - var29;
         int var36 = var34 - var31;
         if (var22 > 0 && var36 > 0) {
            q[0] = var29;
            q[1] = var31;
            q[2] = var22;
            q[3] = var36;
            return q;
         } else {
            return null;
         }
      }
   }

   private static Framebuffer a(Framebuffer var0, int var1, int var2) {
      Framebuffer var3 = var0 != null ? var0 : new SimpleFramebuffer(null, var1, var2, false);
      if (((Framebuffer)var3).textureWidth != var1 || ((Framebuffer)var3).textureHeight != var2) {
         var3.resize(var1, var2);
      }

      return (Framebuffer)var3;
   }
}
