package pulse.utils.render.world;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.PolygonMode;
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
public final class PingLayers {
   public static final RenderPipeline a = RenderPipeline.builder()
      .withLocation(Identifier.of("pulse", "pipeline/player_ping_ring"))
      .withVertexShader(Identifier.of("pulse", "core/block_overlay"))
      .withFragmentShader(Identifier.of("pulse", "core/player_ping_ring"))
      .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .build();
   public static final RenderLayer b = RenderLayerAccessor.pulse$invokeOf(
      "pulse:player_ping_ring", RenderSetup.builder(a).translucent().expectedBufferSize(512).build()
   );
   public static final RenderPipeline c = RenderPipeline.builder()
      .withLocation(Identifier.of("pulse", "pipeline/ping_entity_outline"))
      .withVertexShader(Identifier.of("minecraft", "core/entity"))
      .withFragmentShader(Identifier.of("minecraft", "core/entity"))
      .withVertexFormat(VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL, DrawMode.QUADS)
      .withPolygonMode(PolygonMode.WIREFRAME)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withShaderDefine("EMISSIVE")
      .withShaderDefine("NO_OVERLAY")
      .withSampler("Sampler0")
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .withUniform("Lighting", UniformType.UNIFORM_BUFFER)
      .withUniform("Fog", UniformType.UNIFORM_BUFFER)
      .build();

   public static RenderLayer a(Identifier var0) {
      return RenderLayerAccessor.pulse$invokeOf(
         "pulse:ping_entity_outline", RenderSetup.builder(c).texture("Sampler0", var0).translucent().expectedBufferSize(2048).build()
      );
   }

   private PingLayers() {
   }
}
