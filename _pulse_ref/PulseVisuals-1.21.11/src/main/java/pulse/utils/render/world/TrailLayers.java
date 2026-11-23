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
public final class TrailLayers {
   public static final RenderPipeline a = RenderPipeline.builder()
      .withLocation(Identifier.of("pulse", "pipeline/trails_glow_line"))
      .withVertexShader(Identifier.of("pulse", "core/glow_line"))
      .withFragmentShader(Identifier.of("pulse", "core/glow_line"))
      .withVertexFormat(VertexFormats.POSITION_COLOR_NORMAL_LINE_WIDTH, DrawMode.LINES)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Globals", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .build();
   public static final RenderLayer b = RenderLayerAccessor.pulse$invokeOf(
      "pulse:trails_glow_line", RenderSetup.builder(a).translucent().expectedBufferSize(4096).build()
   );
   public static final RenderPipeline c = RenderPipeline.builder()
      .withLocation(Identifier.of("pulse", "pipeline/trails_band"))
      .withVertexShader(Identifier.of("minecraft", "core/position_color"))
      .withFragmentShader(Identifier.of("minecraft", "core/position_color"))
      .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.QUADS)
      .withCull(false)
      .withBlend(BlendFunction.LIGHTNING)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Globals", UniformType.UNIFORM_BUFFER)
      .withUniform("Fog", UniformType.UNIFORM_BUFFER)
      .build();
   public static final RenderLayer d = RenderLayerAccessor.pulse$invokeOf(
      "pulse:trails_band", RenderSetup.builder(c).translucent().expectedBufferSize(4096).build()
   );

   private TrailLayers() {
   }
}
