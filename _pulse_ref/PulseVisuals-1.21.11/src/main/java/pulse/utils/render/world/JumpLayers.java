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
public final class JumpLayers {
   public static final Identifier a = Identifier.of("pulse", "textures/jump.png");
   public static final RenderPipeline b = RenderPipeline.builder()
      .withLocation(Identifier.of("pulse", "pipeline/jump"))
      .withVertexShader(Identifier.of("pulse", "core/block_overlay"))
      .withFragmentShader(Identifier.of("pulse", "core/bubble"))
      .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withSampler("Sampler0")
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .build();
   public static final RenderLayer c = RenderLayerAccessor.pulse$invokeOf(
      "pulse:jump", RenderSetup.builder(b).texture("Sampler0", a).translucent().expectedBufferSize(512).build()
   );
   public static final RenderPipeline d = a("nebula", "core/block_nebula");
   public static final RenderPipeline e = a("starfield", "core/block_starfield");
   public static final RenderPipeline f = a("cobweb", "core/block_cobweb");
   public static final RenderPipeline g = a("plasma", "core/block_plasma");
   public static final RenderLayer h = a("nebula", d);
   public static final RenderLayer i = a("starfield", e);
   public static final RenderLayer j = a("cobweb", f);
   public static final RenderLayer k = a("plasma", g);
   public static final RenderLayer[] l = new RenderLayer[]{h, i, j, k};

   private static RenderPipeline a(String var0, String var1) {
      return RenderPipeline.builder()
         .withLocation(Identifier.of("pulse", "pipeline/jump_" + var0))
         .withVertexShader(Identifier.of("pulse", "core/block_overlay"))
         .withFragmentShader(Identifier.of("pulse", var1))
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.TRIANGLES)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
         .withUniform("Projection", UniformType.UNIFORM_BUFFER)
         .build();
   }

   private static RenderLayer a(String var0, RenderPipeline var1) {
      return RenderLayerAccessor.pulse$invokeOf("pulse:jump_" + var0, RenderSetup.builder(var1).translucent().expectedBufferSize(1536).build());
   }

   private JumpLayers() {
   }
}
