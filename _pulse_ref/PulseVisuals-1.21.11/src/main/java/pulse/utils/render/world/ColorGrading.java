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
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import pulse.mixin.accessor.RenderPipelinesInvoker;

@Environment(EnvType.CLIENT)
public final class ColorGrading {
   private static final String b = "pulse";
   private static volatile int c = -1;
   private static volatile float d = 0.0F;
   private static volatile float e = 0.0F;
   public static final RenderPipeline a = RenderPipelinesInvoker.pulse$register(
      RenderPipeline.builder()
         .withLocation(Identifier.of("pulse", "pipeline/world_color_grading"))
         .withVertexShader(Identifier.of("minecraft", "core/screenquad"))
         .withFragmentShader(Identifier.of("pulse", "post/world_color_grading"))
         .withSampler("InSampler")
         .withUniform("Params", UniformType.UNIFORM_BUFFER)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withColorWrite(true, true)
         .withCull(false)
         .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
         .build()
   );
   private static MappableRingBuffer f;
   private static Framebuffer g;

   private ColorGrading() {
   }

   public static void a(int var0) {
      c = var0;
   }

   public static void a(float var0) {
      d = var0;
   }

   public static void b(float var0) {
      e = var0;
   }

   public static void a() {
      c = -1;
      d = 0.0F;
      e = 0.0F;
   }

   public static void b() {
      if (!c()) {
         MinecraftClient var0 = MinecraftClient.getInstance();
         Framebuffer var1 = var0.getFramebuffer();
         if (var1 != null) {
            g = a(g, var1);
            Framebuffer var2 = g;
            GpuTexture var3 = var1.getColorAttachment();
            GpuTexture var4 = var2.getColorAttachment();
            GpuTextureView var5 = var1.getColorAttachmentView();
            GpuTextureView var6 = var2.getColorAttachmentView();
            if (var3 != null && var4 != null && var5 != null && var6 != null) {
               CommandEncoder var7 = RenderSystem.getDevice().createCommandEncoder();
               var7.copyTextureToTexture(var3, var4, 0, 0, 0, 0, 0, var2.textureWidth, var2.textureHeight);
               if (f == null) {
                  f = new MappableRingBuffer(() -> "Pulse ColorGrading UBO", 130, new Std140SizeCalculator().putVec4().putVec4().get());
               }

               try (MappedView var8 = var7.mapBuffer(f.getBlocking(), false, true)) {
                  Std140Builder.intoBuffer(var8.data())
                     .putVec4((c >> 16 & 0xFF) / 255.0F, (c >> 8 & 0xFF) / 255.0F, (c & 0xFF) / 255.0F, 0.0F)
                     .putVec4(d, e, 0.0F, 0.0F);
               }

               GpuSampler var16 = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);

               try (RenderPass var9 = var7.createRenderPass(() -> "pulse_color_grading", var5, OptionalInt.empty())) {
                  var9.setPipeline(a);
                  var9.setUniform("Params", f.getBlocking());
                  var9.bindTexture("InSampler", var6, var16);
                  var9.draw(0, 3);
               }

               f.rotate();
            }
         }
      }
   }

   private static boolean c() {
      return c == -1 && d == 0.0F && e == 0.0F;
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
