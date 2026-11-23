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
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import pulse.mixin.accessor.RenderPipelinesInvoker;
import pulse.utils.render.ScreenUtils;

@Environment(EnvType.CLIENT)
public final class MotionBlur {
   private static final String b = "pulse";
   public static final RenderPipeline a = RenderPipelinesInvoker.pulse$register(
      RenderPipeline.builder()
         .withLocation(Identifier.of("pulse", "pipeline/motion_blur"))
         .withVertexShader(Identifier.of("minecraft", "core/screenquad"))
         .withFragmentShader(Identifier.of("pulse", "post/motion_blur"))
         .withSampler("InSampler")
         .withSampler("DepthSampler")
         .withUniform("Params", UniformType.UNIFORM_BUFFER)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withColorWrite(true, true)
         .withCull(false)
         .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
         .build()
   );
   private static final Matrix4f c = new Matrix4f();
   private static final Matrix4f d = new Matrix4f();
   private static Vec3d e;
   private static long f;
   private static MappableRingBuffer g;
   private static Framebuffer h;

   private MotionBlur() {
   }

   public static void a() {
      e = null;
      f = 0L;
   }

   public static void a(float var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1.world != null) {
         Framebuffer var2 = var1.getFramebuffer();
         if (var2 != null) {
            Camera var3 = var1.gameRenderer != null ? var1.gameRenderer.getCamera() : null;
            if (var3 != null) {
               Matrix4f var4 = new Matrix4f(ScreenUtils.a).mul(ScreenUtils.b).mul(ScreenUtils.c);
               long var5 = System.nanoTime();
               float var7 = f == 0L ? 0.0F : MathHelper.clamp((float)(var5 - f) / 1.0E9F, 0.001F, 0.1F);
               f = var5;
               Vec3d var8 = var3.getCameraPos();
               Vec3d var9 = e;
               e = var8;
               if (var9 != null && !(var7 <= 0.0F)) {
                  float var10 = (float)(var8.x - var9.x);
                  float var11 = (float)(var8.y - var9.y);
                  float var12 = (float)(var8.z - var9.z);
                  if (var10 * var10 + var11 * var11 + var12 * var12 > 256.0F) {
                     c.set(var4);
                  } else {
                     d.set(c).translate(var10, var11, var12).mul(new Matrix4f(var4).invert());
                     c.set(var4);
                     float var13 = Math.min(var0 / 100.0F * 0.0166667F / var7, 4.0F);
                     int var14 = var2.textureWidth;
                     int var15 = var2.textureHeight;
                     if (var14 > 0 && var15 > 0) {
                        h = a(h, var2);
                        Framebuffer var16 = h;
                        GpuTexture var17 = var2.getColorAttachment();
                        GpuTexture var18 = var16.getColorAttachment();
                        GpuTextureView var19 = var2.getColorAttachmentView();
                        GpuTextureView var20 = var16.getColorAttachmentView();
                        GpuTextureView var21 = var2.getDepthAttachmentView();
                        if (var17 != null && var18 != null && var19 != null && var20 != null && var21 != null) {
                           CommandEncoder var22 = RenderSystem.getDevice().createCommandEncoder();
                           var22.copyTextureToTexture(var17, var18, 0, 0, 0, 0, 0, var16.textureWidth, var16.textureHeight);
                           if (g == null) {
                              g = new MappableRingBuffer(() -> "Pulse MotionBlur UBO", 130, new Std140SizeCalculator().putMat4f().putVec4().get());
                           }

                           try (MappedView var23 = var22.mapBuffer(g.getBlocking(), false, true)) {
                              Std140Builder.intoBuffer(var23.data()).putMat4f(d).putVec4(var13, 0.0F, 0.0F, 0.0F);
                           }

                           GpuSampler var32 = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
                           GpuSampler var24 = RenderSystem.getSamplerCache().get(FilterMode.NEAREST);

                           try (RenderPass var25 = var22.createRenderPass(() -> "pulse_motion_blur", var19, OptionalInt.empty())) {
                              var25.setPipeline(a);
                              var25.setUniform("Params", g.getBlocking());
                              var25.bindTexture("InSampler", var20, var32);
                              var25.bindTexture("DepthSampler", var21, var24);
                              var25.draw(0, 3);
                           }

                           g.rotate();
                        }
                     }
                  }
               } else {
                  c.set(var4);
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
}
