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
import net.minecraft.util.Identifier;
import pulse.mixin.accessor.RenderPipelinesInvoker;
import pulse.features.modules.ModuleRegistry;
import pulse.features.modules.visuals.CustomHandModule;

@Environment(EnvType.CLIENT)
public final class HandOutlineRenderer {
   private static final String b = "pulse";
   public static final RenderPipeline a = RenderPipelinesInvoker.pulse$register(
      RenderPipeline.builder()
         .withLocation(Identifier.of("pulse", "pipeline/hand_outline"))
         .withVertexShader(Identifier.of("minecraft", "core/screenquad"))
         .withFragmentShader(Identifier.of("pulse", "post/hand_outline"))
         .withSampler("InSampler")
         .withUniform("OutlineParams", UniformType.UNIFORM_BUFFER)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withColorWrite(true, true)
         .withCull(false)
         .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
         .build()
   );
   private static MappableRingBuffer c;
   private static Framebuffer d;
   private static boolean e = false;

   private HandOutlineRenderer() {
   }

   public static boolean a() {
      CustomHandModule var0 = ModuleRegistry.f;
      return var0 != null && var0.k() && var0.g.a();
   }

   public static GpuTextureView b() {
      return d != null ? d.getColorAttachmentView() : null;
   }

   public static void c() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      Framebuffer var1 = var0.getFramebuffer();
      if (var1 != null) {
         d = a(d, var1);
         if (d != null) {
            CommandEncoder var2 = RenderSystem.getDevice().createCommandEncoder();
            var2.clearColorTexture(d.getColorAttachment(), 0);
            RenderSystem.outputColorTextureOverride = d.getColorAttachmentView();
            RenderSystem.outputDepthTextureOverride = null;
         }
      }
   }

   public static void d() {
      RenderSystem.outputColorTextureOverride = null;
      RenderSystem.outputDepthTextureOverride = null;
      e = true;
   }

   public static void e() {
      if (e) {
         e = false;
         CustomHandModule var0 = ModuleRegistry.f;
         if (var0 != null && d != null) {
            MinecraftClient var1 = MinecraftClient.getInstance();
            Framebuffer var2 = var1.getFramebuffer();
            if (var2 != null) {
               GpuTextureView var3 = var2.getColorAttachmentView();
               GpuTextureView var4 = d.getColorAttachmentView();
               if (var3 != null && var4 != null) {
                  Color var5 = var0.p();
                  float var6 = var5.getRed() / 255.0F;
                  float var7 = var5.getGreen() / 255.0F;
                  float var8 = var5.getBlue() / 255.0F;
                  CommandEncoder var9 = RenderSystem.getDevice().createCommandEncoder();
                  if (c == null) {
                     c = new MappableRingBuffer(() -> "Pulse HandOutline UBO", 130, new Std140SizeCalculator().putVec4().putVec4().get());
                  }

                  try (MappedView var10 = var9.mapBuffer(c.getBlocking(), false, true)) {
                     Std140Builder.intoBuffer(var10.data()).putVec4(var6, var7, var8, 1.0F).putVec4(var2.textureWidth, var2.textureHeight, 0.0F, 0.0F);
                  }

                  GpuSampler var18 = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);

                  try (RenderPass var11 = var9.createRenderPass(() -> "pulse_hand_outline", var3, OptionalInt.empty())) {
                     var11.setPipeline(a);
                     var11.setUniform("OutlineParams", c.getBlocking());
                     var11.bindTexture("InSampler", var4, var18);
                     var11.draw(0, 3);
                  }

                  c.rotate();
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
