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
public final class HitRangeLayers {
   public static final RenderPipeline a = RenderPipeline.builder()
      .withLocation(Identifier.of("pulse", "pipeline/hit_range_fill"))
      .withVertexShader(Identifier.of("pulse", "core/block_overlay"))
      .withFragmentShader(Identifier.of("pulse", "core/hit_range_fill"))
      .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .build();
   public static final RenderPipeline b = RenderPipeline.builder()
      .withLocation(Identifier.of("pulse", "pipeline/hit_range_outline"))
      .withVertexShader(Identifier.of("pulse", "core/block_overlay"))
      .withFragmentShader(Identifier.of("pulse", "core/hit_range_outline"))
      .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .build();
   public static final RenderLayer c = RenderLayerAccessor.pulse$invokeOf(
      "pulse:hit_range_fill", RenderSetup.builder(a).translucent().expectedBufferSize(512).build()
   );
   public static final RenderLayer d = RenderLayerAccessor.pulse$invokeOf(
      "pulse:hit_range_outline", RenderSetup.builder(b).translucent().expectedBufferSize(512).build()
   );

   private HitRangeLayers() {
   }
}
