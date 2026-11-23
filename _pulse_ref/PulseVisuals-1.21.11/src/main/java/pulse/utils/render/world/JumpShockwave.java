package pulse.utils.render.world;

import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.buffers.GpuBuffer.MappedView;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.OptionalInt;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import pulse.mixin.accessor.RenderPipelinesInvoker;
import pulse.utils.render.PostProcessFramebuffers;
import pulse.utils.render.ScreenUtils;

@Environment(EnvType.CLIENT)
public final class JumpShockwave {
   private static final String b = "pulse";
   private static final int c = 8;
   public static final RenderPipeline a = RenderPipelinesInvoker.pulse$register(
      RenderPipeline.builder()
         .withLocation(Identifier.of("pulse", "pipeline/jump_shockwave"))
         .withVertexShader(Identifier.of("minecraft", "core/screenquad"))
         .withFragmentShader(Identifier.of("pulse", "post/jump_shockwave"))
         .withSampler("InSampler")
         .withSampler("DepthSampler")
         .withUniform("Wave", UniformType.UNIFORM_BUFFER)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withColorWrite(true, true)
         .withCull(false)
         .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
         .build()
   );
   private static MappableRingBuffer d;
   private static Framebuffer e;
   private static volatile float f = 1.4F;
   private static volatile float g = 24.0F;
   private static volatile float h = 2.5F;
   private static volatile float i = 18.0F;
   private static final Deque<JumpShockwave.Wave> j = new ArrayDeque<>();
   private static volatile int k = 0;

   private JumpShockwave() {
   }

   public static void a(float var0, float var1, float var2, float var3) {
      f = var0;
      g = var1;
      h = var2;
      i = var3;
   }

   public static synchronized void a(Vec3d var0, float var1) {
      j.addLast(new JumpShockwave.Wave(var0, System.nanoTime(), var1));

      while (j.size() > 8) {
         j.removeFirst();
      }

      k = j.size();
   }

   public static synchronized void a() {
      j.clear();
      k = 0;
   }

   public static synchronized boolean b() {
      return !j.isEmpty();
   }

   public static void c() {
      if (k != 0) {
         long var0 = System.nanoTime();
         float var2 = f * 1.6F + g / Math.max(i, 0.1F) * 1.4F;
         synchronized (JumpShockwave.class) {
            Iterator var4 = j.iterator();

            while (var4.hasNext()) {
               JumpShockwave.Wave var5 = (JumpShockwave.Wave)var4.next();
               if ((float)(var0 - var5.b) / 1.0E9F > var2) {
                  var4.remove();
               }
            }

            k = j.size();
            if (j.isEmpty()) {
               return;
            }
         }

         MinecraftClient var29 = MinecraftClient.getInstance();
         Framebuffer var30 = var29.getFramebuffer();
         if (var30 != null) {
            Camera var31 = var29.gameRenderer != null ? var29.gameRenderer.getCamera() : null;
            if (var31 != null) {
               Framebuffer var6 = PostProcessFramebuffers.a();
               GpuTextureView var7 = var6 != null ? var6.getDepthAttachmentView() : var30.getDepthAttachmentView();
               if (var7 != null) {
                  e = a(e, var30);
                  Framebuffer var8 = e;
                  GpuTexture var9 = var30.getColorAttachment();
                  GpuTexture var10 = var8.getColorAttachment();
                  GpuTextureView var11 = var30.getColorAttachmentView();
                  GpuTextureView var12 = var8.getColorAttachmentView();
                  if (var9 != null && var10 != null && var11 != null && var12 != null) {
                     Vec3d var13 = var31.getCameraPos();
                     Matrix4f var14 = new Matrix4f(ScreenUtils.a).mul(ScreenUtils.c);
                     Matrix4f var15 = new Matrix4f(var14).invert();
                     CommandEncoder var16 = RenderSystem.getDevice().createCommandEncoder();
                     var16.copyTextureToTexture(var9, var10, 0, 0, 0, 0, 0, var8.textureWidth, var8.textureHeight);
                     if (d == null) {
                        Std140SizeCalculator var17 = new Std140SizeCalculator().putMat4f().putMat4f().putVec4();

                        for (int var18 = 0; var18 < 8; var18++) {
                           var17.putVec4();
                        }

                        for (int var33 = 0; var33 < 8; var33++) {
                           var17.putVec4();
                        }

                        d = new MappableRingBuffer(() -> "Pulse JumpShockwave UBO", 130, var17.get());
                     }

                     JumpShockwave.Wave[] var32 = new JumpShockwave.Wave[8];
                     synchronized (JumpShockwave.class) {
                        int var19 = 0;

                        for (JumpShockwave.Wave var21 : j) {
                           if (var19 >= 8) {
                              break;
                           }

                           var32[var19++] = var21;
                        }
                     }

                     try (MappedView var35 = var16.mapBuffer(d.getBlocking(), false, true)) {
                        Std140Builder var37 = Std140Builder.intoBuffer(var35.data()).putMat4f(var15).putMat4f(var14).putVec4(f, g, h, i);

                        for (int var39 = 0; var39 < 8; var39++) {
                           JumpShockwave.Wave var42 = var32[var39];
                           if (var42 != null) {
                              float var22 = (float)(var0 - var42.b) / 1.0E9F;
                              var37.putVec4((float)(var42.a.x - var13.x), (float)(var42.a.y - var13.y), (float)(var42.a.z - var13.z), var22);
                           } else {
                              var37.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
                           }
                        }

                        for (int var40 = 0; var40 < 8; var40++) {
                           JumpShockwave.Wave var43 = var32[var40];
                           if (var43 != null) {
                              var37.putVec4(var43.c, 0.0F, 0.0F, 0.0F);
                           } else {
                              var37.putVec4(0.0F, 0.0F, 0.0F, 0.0F);
                           }
                        }
                     }

                     GpuSampler var36 = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
                     GpuSampler var38 = RenderSystem.getSamplerCache().get(FilterMode.NEAREST);

                     try (RenderPass var41 = var16.createRenderPass(() -> "pulse_jump_shockwave", var11, OptionalInt.empty())) {
                        var41.setPipeline(a);
                        var41.setUniform("Wave", d.getBlocking());
                        var41.bindTexture("InSampler", var12, var36);
                        var41.bindTexture("DepthSampler", var7, var38);
                        var41.draw(0, 3);
                     }

                     d.rotate();
                  }
               }
            }
         }
      }
   }

   private static Framebuffer a(Framebuffer var0, Framebuffer var1) {
      int var2 = Math.max(var1.textureWidth, 1);
      int var3 = Math.max(var1.textureHeight, 1);
      Framebuffer var4 = var0 != null ? var0 : new SimpleFramebuffer(null, var2, var3, false);
      if (((Framebuffer)var4).textureWidth != var2 || ((Framebuffer)var4).textureHeight != var3) {
         var4.resize(var2, var3);
      }

      return (Framebuffer)var4;
   }

   @Environment(EnvType.CLIENT)
   private static final class Wave {
      final Vec3d a;
      final long b;
      final float c;

      Wave(Vec3d var1, long var2, float var4) {
         this.a = var1;
         this.b = var2;
         this.c = var4;
      }
   }
}
