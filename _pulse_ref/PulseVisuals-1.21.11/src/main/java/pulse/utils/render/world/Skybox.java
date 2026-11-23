package pulse.utils.render.world;

import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.buffers.GpuBuffer.MappedView;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.OptionalInt;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import pulse.mixin.accessor.RenderPipelinesInvoker;
import pulse.utils.render.ScreenUtils;

@Environment(EnvType.CLIENT)
public final class Skybox {
   private static final String b = "pulse";
   public static final RenderPipeline a = RenderPipelinesInvoker.pulse$register(
      RenderPipeline.builder()
         .withLocation(Identifier.of("pulse", "pipeline/skybox"))
         .withVertexShader(Identifier.of("minecraft", "core/screenquad"))
         .withFragmentShader(Identifier.of("pulse", "post/skybox"))
         .withUniform("Sky", UniformType.UNIFORM_BUFFER)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withColorWrite(true, true)
         .withCull(false)
         .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
         .build()
   );
   private static MappableRingBuffer c;

   private Skybox() {
   }

   public static boolean a(int var0, float var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      Framebuffer var3 = var2.getFramebuffer();
      if (var3 != null && var2.gameRenderer != null) {
         Camera var4 = var2.gameRenderer.getCamera();
         if (var4 == null) {
            return false;
         } else {
            GpuTextureView var5 = var3.getColorAttachmentView();
            if (var5 == null) {
               return false;
            } else {
               Quaternionf var6 = var4.getRotation();
               Vector3f var7 = var6.transform(new Vector3f(0.0F, 0.0F, -1.0F));
               Vector3f var8 = var6.transform(new Vector3f(1.0F, 0.0F, 0.0F));
               Vector3f var9 = var6.transform(new Vector3f(0.0F, 1.0F, 0.0F));
               float var10 = ScreenUtils.a.m11();
               float var11 = ScreenUtils.a.m00();
               if (var10 != 0.0F && var11 != 0.0F) {
                  float var12 = 1.0F / var10;
                  float var13 = var10 / var11;
                  if (c == null) {
                     c = new MappableRingBuffer(() -> "Pulse Skybox UBO", 130, new Std140SizeCalculator().putVec4().putVec4().putVec4().putVec4().get());
                  }

                  CommandEncoder var14 = RenderSystem.getDevice().createCommandEncoder();

                  try (MappedView var15 = var14.mapBuffer(c.getBlocking(), false, true)) {
                     Std140Builder.intoBuffer(var15.data())
                        .putVec4(var1, var0, var12, var13)
                        .putVec4(var7.x, var7.y, var7.z, 0.0F)
                        .putVec4(var8.x, var8.y, var8.z, 0.0F)
                        .putVec4(var9.x, var9.y, var9.z, 0.0F);
                  }

                  try (RenderPass var22 = var14.createRenderPass(() -> "pulse_skybox", var5, OptionalInt.empty())) {
                     var22.setPipeline(a);
                     var22.setUniform("Sky", c.getBlocking());
                     var22.draw(0, 3);
                  }

                  c.rotate();
                  return var0 == 6;
               } else {
                  return var0 == 6;
               }
            }
         }
      } else {
         return false;
      }
   }
}
