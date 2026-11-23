package pulse.utils.render.world;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.texture.SpriteAtlasTexture;
import net.minecraft.util.Identifier;
import pulse.mixin.accessor.RenderLayerAccessor;

@Environment(EnvType.CLIENT)
public final class BlockOverlayLayers {
   public static final RenderPipeline a = RenderPipeline.builder()
      .withLocation(Identifier.of("pulse", "pipeline/overlay_filled_xray"))
      .withVertexShader(Identifier.of("minecraft", "core/position_color"))
      .withFragmentShader(Identifier.of("minecraft", "core/position_color"))
      .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.TRIANGLES)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Globals", UniformType.UNIFORM_BUFFER)
      .withUniform("Fog", UniformType.UNIFORM_BUFFER)
      .build();
   public static final RenderLayer b = RenderLayerAccessor.pulse$invokeOf(
      "pulse:overlay_filled_xray", RenderSetup.builder(a).translucent().expectedBufferSize(1536).build()
   );
   public static final RenderPipeline c = RenderPipeline.builder()
      .withLocation(Identifier.of("pulse", "pipeline/overlay_lines_xray"))
      .withVertexShader(Identifier.of("minecraft", "core/rendertype_lines"))
      .withFragmentShader(Identifier.of("minecraft", "core/rendertype_lines"))
      .withVertexFormat(VertexFormats.POSITION_COLOR_NORMAL_LINE_WIDTH, DrawMode.LINES)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Globals", UniformType.UNIFORM_BUFFER)
      .withUniform("Fog", UniformType.UNIFORM_BUFFER)
      .build();
   public static final RenderLayer d = RenderLayerAccessor.pulse$invokeOf(
      "pulse:overlay_lines_xray", RenderSetup.builder(c).translucent().expectedBufferSize(1536).build()
   );
   public static final RenderPipeline e = RenderPipeline.builder()
      .withLocation(Identifier.of("pulse", "pipeline/overlay_filled_translucent"))
      .withVertexShader(Identifier.of("minecraft", "core/position_color"))
      .withFragmentShader(Identifier.of("minecraft", "core/position_color"))
      .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.TRIANGLES)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Globals", UniformType.UNIFORM_BUFFER)
      .withUniform("Fog", UniformType.UNIFORM_BUFFER)
      .build();
   public static final RenderLayer f = RenderLayerAccessor.pulse$invokeOf(
      "pulse:overlay_filled_translucent", RenderSetup.builder(e).translucent().expectedBufferSize(1536).build()
   );
   public static final RenderPipeline g = RenderPipeline.builder()
      .withLocation(Identifier.of("pulse", "pipeline/overlay_lines_translucent"))
      .withVertexShader(Identifier.of("minecraft", "core/rendertype_lines"))
      .withFragmentShader(Identifier.of("minecraft", "core/rendertype_lines"))
      .withVertexFormat(VertexFormats.POSITION_COLOR_NORMAL_LINE_WIDTH, DrawMode.LINES)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Globals", UniformType.UNIFORM_BUFFER)
      .withUniform("Fog", UniformType.UNIFORM_BUFFER)
      .build();
   public static final RenderLayer h = RenderLayerAccessor.pulse$invokeOf(
      "pulse:overlay_lines_translucent", RenderSetup.builder(g).translucent().expectedBufferSize(1536).build()
   );
   public static final RenderPipeline i = RenderPipeline.builder()
      .withLocation(Identifier.of("pulse", "pipeline/overlay_filled_depth_bias"))
      .withVertexShader(Identifier.of("minecraft", "core/position_color"))
      .withFragmentShader(Identifier.of("minecraft", "core/position_color"))
      .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.TRIANGLES)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withDepthBias(-1.0F, -1.0F)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Globals", UniformType.UNIFORM_BUFFER)
      .withUniform("Fog", UniformType.UNIFORM_BUFFER)
      .build();
   public static final RenderLayer j = RenderLayerAccessor.pulse$invokeOf(
      "pulse:overlay_filled_depth_bias", RenderSetup.builder(i).translucent().expectedBufferSize(1536).build()
   );
   public static final RenderPipeline k = RenderPipeline.builder()
      .withLocation(Identifier.of("pulse", "pipeline/overlay_lines_depth_bias"))
      .withVertexShader(Identifier.of("minecraft", "core/rendertype_lines"))
      .withFragmentShader(Identifier.of("minecraft", "core/rendertype_lines"))
      .withVertexFormat(VertexFormats.POSITION_COLOR_NORMAL_LINE_WIDTH, DrawMode.LINES)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withDepthBias(-1.0F, -1.0F)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Globals", UniformType.UNIFORM_BUFFER)
      .withUniform("Fog", UniformType.UNIFORM_BUFFER)
      .build();
   public static final RenderLayer l = RenderLayerAccessor.pulse$invokeOf(
      "pulse:overlay_lines_depth_bias", RenderSetup.builder(k).translucent().expectedBufferSize(1536).build()
   );
   public static final RenderPipeline m = RenderPipeline.builder()
      .withLocation(Identifier.of("pulse", "pipeline/block_nebula"))
      .withVertexShader(Identifier.of("pulse", "core/block_overlay"))
      .withFragmentShader(Identifier.of("pulse", "core/block_nebula"))
      .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.TRIANGLES)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .build();
   public static final RenderLayer n = RenderLayerAccessor.pulse$invokeOf(
      "pulse:overlay_nebula", RenderSetup.builder(m).translucent().expectedBufferSize(1536).build()
   );
   public static final RenderPipeline o = RenderPipeline.builder()
      .withLocation(Identifier.of("pulse", "pipeline/block_starfield"))
      .withVertexShader(Identifier.of("pulse", "core/block_overlay"))
      .withFragmentShader(Identifier.of("pulse", "core/block_starfield"))
      .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.TRIANGLES)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .build();
   public static final RenderLayer p = RenderLayerAccessor.pulse$invokeOf(
      "pulse:overlay_starfield", RenderSetup.builder(o).translucent().expectedBufferSize(1536).build()
   );
   public static final RenderPipeline q = RenderPipeline.builder()
      .withLocation(Identifier.of("pulse", "pipeline/block_cobweb"))
      .withVertexShader(Identifier.of("pulse", "core/block_overlay"))
      .withFragmentShader(Identifier.of("pulse", "core/block_cobweb"))
      .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.TRIANGLES)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .build();
   public static final RenderLayer r = RenderLayerAccessor.pulse$invokeOf(
      "pulse:overlay_cobweb", RenderSetup.builder(q).translucent().expectedBufferSize(1536).build()
   );
   public static final RenderPipeline s = RenderPipeline.builder()
      .withLocation(Identifier.of("pulse", "pipeline/block_plasma"))
      .withVertexShader(Identifier.of("pulse", "core/block_overlay"))
      .withFragmentShader(Identifier.of("pulse", "core/block_plasma"))
      .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.TRIANGLES)
      .withCull(false)
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .build();
   public static final RenderLayer t = RenderLayerAccessor.pulse$invokeOf(
      "pulse:overlay_plasma", RenderSetup.builder(s).translucent().expectedBufferSize(1536).build()
   );
   private static final VertexFormat M = VertexFormats.POSITION_COLOR_TEXTURE_OVERLAY_LIGHT_NORMAL;
   public static final RenderPipeline u = a("hand_nebula", "core/hand_silhouette_nebula");
   public static final RenderLayer v = a("pulse:hand_nebula_blocks", u, SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE);
   public static final RenderLayer w = a("pulse:hand_nebula_items", u, SpriteAtlasTexture.ITEMS_ATLAS_TEXTURE);
   public static final RenderPipeline x = a("hand_starfield", "core/hand_silhouette_starfield");
   public static final RenderLayer y = a("pulse:hand_starfield_blocks", x, SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE);
   public static final RenderLayer z = a("pulse:hand_starfield_items", x, SpriteAtlasTexture.ITEMS_ATLAS_TEXTURE);
   public static final RenderPipeline A = a("hand_cobweb", "core/hand_silhouette_cobweb");
   public static final RenderLayer B = a("pulse:hand_cobweb_blocks", A, SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE);
   public static final RenderLayer C = a("pulse:hand_cobweb_items", A, SpriteAtlasTexture.ITEMS_ATLAS_TEXTURE);
   public static final RenderPipeline D = a("hand_plasma", "core/hand_silhouette_plasma");
   public static final RenderLayer E = a("pulse:hand_plasma_blocks", D, SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE);
   public static final RenderLayer F = a("pulse:hand_plasma_items", D, SpriteAtlasTexture.ITEMS_ATLAS_TEXTURE);
   public static final RenderPipeline G = a("hand_solid", "core/hand_silhouette_solid");
   public static final RenderLayer H = a("pulse:hand_solid_blocks", G, SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE);
   public static final RenderLayer I = a("pulse:hand_solid_items", G, SpriteAtlasTexture.ITEMS_ATLAS_TEXTURE);
   public static final RenderPipeline J = a();
   public static final RenderLayer K = a("pulse:hand_mask_blocks", J, SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE);
   public static final RenderLayer L = a("pulse:hand_mask_items", J, SpriteAtlasTexture.ITEMS_ATLAS_TEXTURE);

   private static RenderPipeline a(String var0, String var1) {
      return RenderPipeline.builder()
         .withLocation(Identifier.of("pulse", "pipeline/" + var0))
         .withVertexShader(Identifier.of("pulse", "core/hand_silhouette"))
         .withFragmentShader(Identifier.of("pulse", var1))
         .withVertexFormat(M, DrawMode.QUADS)
         .withCull(false)
         .withBlend(BlendFunction.TRANSLUCENT)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withSampler("Sampler0")
         .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
         .withUniform("Projection", UniformType.UNIFORM_BUFFER)
         .build();
   }

   private static RenderLayer a(String var0, RenderPipeline var1, Identifier var2) {
      return RenderLayerAccessor.pulse$invokeOf(var0, RenderSetup.builder(var1).texture("Sampler0", var2).translucent().expectedBufferSize(1536).build());
   }

   public static RenderLayer a(Identifier var0) {
      return SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE.equals(var0) ? H : I;
   }

   private static RenderPipeline a() {
      return RenderPipeline.builder()
         .withLocation(Identifier.of("pulse", "pipeline/hand_mask"))
         .withVertexShader(Identifier.of("pulse", "core/hand_silhouette"))
         .withFragmentShader(Identifier.of("pulse", "core/hand_silhouette_mask"))
         .withVertexFormat(M, DrawMode.QUADS)
         .withCull(false)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withSampler("Sampler0")
         .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
         .withUniform("Projection", UniformType.UNIFORM_BUFFER)
         .build();
   }

   public static RenderLayer b(Identifier var0) {
      return SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE.equals(var0) ? K : L;
   }

   public static RenderLayer a(String var0, Identifier var1) {
      boolean var2 = SpriteAtlasTexture.BLOCK_ATLAS_TEXTURE.equals(var1);
      switch (var0) {
         case "Звёзды":
            return var2 ? y : z;
         case "Паутина":
            return var2 ? B : C;
         case "Плазма":
            return var2 ? E : F;
         default:
            return var2 ? v : w;
      }
   }

   private BlockOverlayLayers() {
   }
}
