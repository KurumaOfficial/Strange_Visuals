package pulse.utils.render.world;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import pulse.mixin.accessor.RenderLayerAccessor;

@Environment(EnvType.CLIENT)
public final class BubbleLayers {
   public static final Identifier a = Identifier.of("pulse", "textures/bubble_1.png");
   public static final Identifier b = Identifier.of("pulse", "textures/bubble_2.png");
   public static final RenderPipeline c = RenderPipeline.builder()
      .withLocation(Identifier.of("pulse", "pipeline/bubble"))
      .withVertexShader(Identifier.of("pulse", "core/block_overlay"))
      .withFragmentShader(Identifier.of("pulse", "core/bubble"))
      .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
      .withCull(false)
      .withBlend(BlendFunction.LIGHTNING)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withSampler("Sampler0")
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .build();
   public static final RenderLayer d = RenderLayerAccessor.pulse$invokeOf(
      "pulse:bubble_1", RenderSetup.builder(c).texture("Sampler0", a).translucent().expectedBufferSize(512).build()
   );
   public static final RenderLayer e = RenderLayerAccessor.pulse$invokeOf(
      "pulse:bubble_2", RenderSetup.builder(c).texture("Sampler0", b).translucent().expectedBufferSize(512).build()
   );

   public static RenderLayer a(String var0) {
      return "Пузырь 2".equals(var0) ? e : d;
   }

   private BubbleLayers() {
   }
}
