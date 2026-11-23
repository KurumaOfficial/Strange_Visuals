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
public final class ParticleLayers {
   public static final Identifier a = Identifier.of("pulse", "textures/particle/heart.png");
   public static final Identifier b = Identifier.of("pulse", "textures/particle/sparkle.png");
   public static final Identifier c = Identifier.of("pulse", "textures/particle/snowflake.png");
   public static final Identifier d = Identifier.of("pulse", "textures/particle/glow.png");
   public static final Identifier e = Identifier.of("pulse", "textures/particle/star.png");
   public static final Identifier f = Identifier.of("pulse", "textures/particle/dollar.png");
   public static final Identifier g = Identifier.of("pulse", "textures/particle/circle.png");
   public static final Identifier h = Identifier.of("pulse", "textures/particle/twirl.png");
   public static final Identifier i = Identifier.of("pulse", "textures/particle/flare.png");
   public static final Identifier j = Identifier.of("pulse", "textures/particle/particle_flare_001.png");
   public static final RenderPipeline k = a("particle_translucent", BlendFunction.TRANSLUCENT);
   public static final RenderPipeline l = a("particle_lightning", BlendFunction.LIGHTNING);
   public static final RenderPipeline m = RenderPipeline.builder()
      .withLocation(Identifier.of("pulse", "pipeline/particle_solid_edges"))
      .withVertexShader(Identifier.of("minecraft", "core/rendertype_lines"))
      .withFragmentShader(Identifier.of("minecraft", "core/rendertype_lines"))
      .withVertexFormat(VertexFormats.POSITION_COLOR_NORMAL_LINE_WIDTH, DrawMode.LINES)
      .withCull(false)
      .withBlend(BlendFunction.LIGHTNING)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Globals", UniformType.UNIFORM_BUFFER)
      .withUniform("Fog", UniformType.UNIFORM_BUFFER)
      .build();
   public static final RenderLayer n = RenderLayerAccessor.pulse$invokeOf(
      "pulse:particle_solid_edges", RenderSetup.builder(m).translucent().expectedBufferSize(1536).build()
   );
   public static final RenderLayer o = a("pulse:particle_heart_t", k, a);
   public static final RenderLayer p = a("pulse:particle_heart_l", l, a);
   public static final RenderLayer q = a("pulse:particle_sparkle_t", k, b);
   public static final RenderLayer r = a("pulse:particle_sparkle_l", l, b);
   public static final RenderLayer s = a("pulse:particle_snowflake_t", k, c);
   public static final RenderLayer t = a("pulse:particle_snowflake_l", l, c);
   public static final RenderLayer u = a("pulse:particle_glow_t", k, d);
   public static final RenderLayer v = a("pulse:particle_glow_l", l, d);
   public static final RenderLayer w = a("pulse:particle_star_t", k, e);
   public static final RenderLayer x = a("pulse:particle_star_l", l, e);
   public static final RenderLayer y = a("pulse:particle_dollar_t", k, f);
   public static final RenderLayer z = a("pulse:particle_dollar_l", l, f);
   public static final RenderLayer A = a("pulse:particle_circle_t", k, g);
   public static final RenderLayer B = a("pulse:particle_circle_l", l, g);
   public static final RenderLayer C = a("pulse:particle_twirl_t", k, h);
   public static final RenderLayer D = a("pulse:particle_twirl_l", l, h);
   public static final RenderLayer E = a("pulse:particle_flare_t", k, i);
   public static final RenderLayer F = a("pulse:particle_flare_l", l, i);
   public static final RenderLayer G = a("pulse:particle_ae_star", l, j);
   public static final RenderPipeline H = RenderPipeline.builder()
      .withLocation(Identifier.of("pulse", "pipeline/particle_ae_trail"))
      .withVertexShader(Identifier.of("minecraft", "core/position_color"))
      .withFragmentShader(Identifier.of("minecraft", "core/position_color"))
      .withVertexFormat(VertexFormats.POSITION_COLOR, DrawMode.DEBUG_LINES)
      .withCull(false)
      .withBlend(BlendFunction.LIGHTNING)
      .withDepthWrite(false)
      .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .build();
   public static final RenderLayer I = RenderLayerAccessor.pulse$invokeOf(
      "pulse:particle_ae_trail", RenderSetup.builder(H).translucent().expectedBufferSize(4096).build()
   );
   public static final RenderLayer[] J = new RenderLayer[]{o, p, q, r, s, t, u, v, w, x, y, z, A, B, C, D, E, F};

   private static RenderPipeline a(String var0, BlendFunction var1) {
      return RenderPipeline.builder()
         .withLocation(Identifier.of("pulse", "pipeline/" + var0))
         .withVertexShader(Identifier.of("pulse", "core/block_overlay"))
         .withFragmentShader(Identifier.of("pulse", "core/bubble"))
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
         .withCull(false)
         .withBlend(var1)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withSampler("Sampler0")
         .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
         .withUniform("Projection", UniformType.UNIFORM_BUFFER)
         .build();
   }

   private static RenderLayer a(String var0, RenderPipeline var1, Identifier var2) {
      return RenderLayerAccessor.pulse$invokeOf(var0, RenderSetup.builder(var1).texture("Sampler0", var2).translucent().expectedBufferSize(1024).build());
   }

   public static RenderLayer a(Identifier var0, boolean var1) {
      if (b.equals(var0)) {
         return var1 ? r : q;
      } else if (c.equals(var0)) {
         return var1 ? t : s;
      } else if (d.equals(var0)) {
         return var1 ? v : u;
      } else if (e.equals(var0)) {
         return var1 ? x : w;
      } else if (f.equals(var0)) {
         return var1 ? z : y;
      } else if (g.equals(var0)) {
         return var1 ? B : A;
      } else if (h.equals(var0)) {
         return var1 ? D : C;
      } else if (i.equals(var0)) {
         return var1 ? F : E;
      } else {
         return var1 ? x : w;
      }
   }

   private ParticleLayers() {
   }
}
