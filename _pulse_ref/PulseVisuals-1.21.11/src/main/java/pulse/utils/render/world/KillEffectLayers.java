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
public final class KillEffectLayers {
   public static final RenderPipeline a = a("kill_lightning", "core/kill_lightning");
   public static final RenderLayer b = a("pulse:kill_lightning", a);
   public static final RenderPipeline c = a("kill_impact", "core/kill_impact");
   public static final RenderLayer d = a("pulse:kill_impact", c);
   public static final RenderPipeline e = a("kill_shockwave", "core/kill_shockwave");
   public static final RenderLayer f = a("pulse:kill_shockwave", e);
   public static final RenderLayer[] g = new RenderLayer[]{b, d, f};

   private static RenderPipeline a(String var0, String var1) {
      return RenderPipeline.builder()
         .withLocation(Identifier.of("pulse", "pipeline/" + var0))
         .withVertexShader(Identifier.of("pulse", "core/block_overlay"))
         .withFragmentShader(Identifier.of("pulse", var1))
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
         .withCull(false)
         .withBlend(BlendFunction.LIGHTNING)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
         .withUniform("Projection", UniformType.UNIFORM_BUFFER)
         .build();
   }

   private static RenderLayer a(String var0, RenderPipeline var1) {
      return RenderLayerAccessor.pulse$invokeOf(var0, RenderSetup.builder(var1).translucent().expectedBufferSize(512).build());
   }

   private KillEffectLayers() {
   }
}
