package pulse.utils.render.world;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import pulse.mixin.accessor.RenderLayerAccessor;

@Environment(EnvType.CLIENT)
public final class BillboardLayers {
   private static final RenderPipeline a = a("billboard_t_d", BlendFunction.TRANSLUCENT, true);
   private static final RenderPipeline b = a("billboard_l_d", BlendFunction.LIGHTNING, true);
   private static final RenderPipeline c = a("billboard_t_nd", BlendFunction.TRANSLUCENT, false);
   private static final RenderPipeline d = a("billboard_l_nd", BlendFunction.LIGHTNING, false);
   private static final Map<Identifier, RenderLayer> e = new HashMap<>();
   private static final Map<Identifier, RenderLayer> f = new HashMap<>();
   private static final Map<Identifier, RenderLayer> g = new HashMap<>();
   private static final Map<Identifier, RenderLayer> h = new HashMap<>();

   private static RenderPipeline a(String var0, BlendFunction var1, boolean var2) {
      return RenderPipeline.builder()
         .withLocation(Identifier.of("pulse", "pipeline/" + var0))
         .withVertexShader(Identifier.of("pulse", "core/block_overlay"))
         .withFragmentShader(Identifier.of("pulse", "core/bubble"))
         .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
         .withCull(false)
         .withBlend(var1)
         .withDepthWrite(false)
         .withDepthTestFunction(var2 ? DepthTestFunction.LEQUAL_DEPTH_TEST : DepthTestFunction.NO_DEPTH_TEST)
         .withSampler("Sampler0")
         .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
         .withUniform("Projection", UniformType.UNIFORM_BUFFER)
         .build();
   }

   public static RenderLayer a(Identifier var0, boolean var1, boolean var2) {
      Map var3;
      RenderPipeline var4;
      String var5;
      if (var1) {
         if (var2) {
            var3 = h;
            var4 = d;
            var5 = "l_nd_";
         } else {
            var3 = f;
            var4 = b;
            var5 = "l_d_";
         }
      } else if (var2) {
         var3 = g;
         var4 = c;
         var5 = "t_nd_";
      } else {
         var3 = e;
         var4 = a;
         var5 = "t_d_";
      }

      RenderLayer var6 = (RenderLayer)var3.get(var0);
      if (var6 != null) {
         return var6;
      } else {
         String var7 = var0.toString().replace(':', '_').replace('/', '_');
         String var8 = "pulse:billboard_" + var5 + var7;
         RenderLayer var9 = RenderLayerAccessor.pulse$invokeOf(
            var8, RenderSetup.builder(var4).texture("Sampler0", var0).translucent().expectedBufferSize(256).build()
         );
         var3.put(var0, var9);
         return var9;
      }
   }

   private BillboardLayers() {
   }
}
