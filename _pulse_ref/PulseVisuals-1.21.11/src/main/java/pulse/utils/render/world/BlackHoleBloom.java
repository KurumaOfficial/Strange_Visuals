package pulse.utils.render.world;

import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.buffers.GpuBuffer.MappedView;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import java.util.OptionalInt;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import pulse.mixin.accessor.RenderPipelinesInvoker;

@Environment(EnvType.CLIENT)
public final class BlackHoleBloom {
   private static final String e = "pulse";
   private static final float f = 0.85F;
   public static final RenderPipeline a = RenderPipelinesInvoker.pulse$register(
      RenderPipeline.builder()
         .withLocation(Identifier.of("pulse", "pipeline/bh_bloom_bright"))
         .withVertexShader(Identifier.of("minecraft", "core/screenquad"))
         .withFragmentShader(Identifier.of("pulse", "post/bh_bloom_bright"))
         .withSampler("InSampler")
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withColorWrite(true, true)
         .withCull(false)
         .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
         .build()
   );
   public static final RenderPipeline b = RenderPipelinesInvoker.pulse$register(
      RenderPipeline.builder()
         .withLocation(Identifier.of("pulse", "pipeline/bh_bloom_downsample"))
         .withVertexShader(Identifier.of("minecraft", "core/screenquad"))
         .withFragmentShader(Identifier.of("pulse", "post/bh_bloom_downsample"))
         .withSampler("InSampler")
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withColorWrite(true, true)
         .withCull(false)
         .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
         .build()
   );
   public static final RenderPipeline c = RenderPipelinesInvoker.pulse$register(
      RenderPipeline.builder()
         .withLocation(Identifier.of("pulse", "pipeline/bh_bloom_upsample"))
         .withVertexShader(Identifier.of("minecraft", "core/screenquad"))
         .withFragmentShader(Identifier.of("pulse", "post/bh_bloom_upsample"))
         .withSampler("LowSampler")
         .withSampler("HighSampler")
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withColorWrite(true, true)
         .withCull(false)
         .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
         .build()
   );
   public static final RenderPipeline d = RenderPipelinesInvoker.pulse$register(
      RenderPipeline.builder()
         .withLocation(Identifier.of("pulse", "pipeline/bh_bloom_composite"))
         .withVertexShader(Identifier.of("minecraft", "core/screenquad"))
         .withFragmentShader(Identifier.of("pulse", "post/bh_bloom_composite"))
         .withSampler("InSampler")
         .withSampler("BloomSampler")
         .withUniform("Params", UniformType.UNIFORM_BUFFER)
         .withDepthWrite(false)
         .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
         .withColorWrite(true, true)
         .withCull(false)
         .withVertexFormat(VertexFormats.EMPTY, DrawMode.TRIANGLES)
         .build()
   );
   private static Framebuffer g;
   private static Framebuffer h;
   private static Framebuffer i;
   private static Framebuffer j;
   private static Framebuffer k;
   private static Framebuffer l;
   private static Framebuffer m;
   private static Framebuffer n;
   private static Framebuffer o;
   private static Framebuffer p;
   private static MappableRingBuffer q;

   private BlackHoleBloom() {
   }

   public static void a() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      Framebuffer var1 = var0.getFramebuffer();
      if (var1 != null) {
         int var2 = Math.max(var1.textureWidth, 1);
         int var3 = Math.max(var1.textureHeight, 1);
         g = a(g, var2, var3);
         h = a(h, a(var2, 2), a(var3, 2));
         i = a(i, a(var2, 4), a(var3, 4));
         j = a(j, a(var2, 8), a(var3, 8));
         k = a(k, a(var2, 16), a(var3, 16));
         l = a(l, a(var2, 32), a(var3, 32));
         m = a(m, a(var2, 2), a(var3, 2));
         n = a(n, a(var2, 4), a(var3, 4));
         o = a(o, a(var2, 8), a(var3, 8));
         p = a(p, a(var2, 16), a(var3, 16));
         GpuTexture var4 = var1.getColorAttachment();
         GpuTexture var5 = g.getColorAttachment();
         if (var4 != null && var5 != null) {
            GpuTextureView var6 = var1.getColorAttachmentView();
            GpuTextureView var7 = g.getColorAttachmentView();
            GpuTextureView var8 = h.getColorAttachmentView();
            GpuTextureView var9 = i.getColorAttachmentView();
            GpuTextureView var10 = j.getColorAttachmentView();
            GpuTextureView var11 = k.getColorAttachmentView();
            GpuTextureView var12 = l.getColorAttachmentView();
            GpuTextureView var13 = m.getColorAttachmentView();
            GpuTextureView var14 = n.getColorAttachmentView();
            GpuTextureView var15 = o.getColorAttachmentView();
            GpuTextureView var16 = p.getColorAttachmentView();
            if (var6 != null
               && var7 != null
               && var8 != null
               && var9 != null
               && var10 != null
               && var11 != null
               && var12 != null
               && var13 != null
               && var14 != null
               && var15 != null
               && var16 != null) {
               CommandEncoder var17 = RenderSystem.getDevice().createCommandEncoder();
               GpuSampler var18 = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
               var17.copyTextureToTexture(var4, var5, 0, 0, 0, 0, 0, var2, var3);
               a(var17, "bh_bloom_bright", var8, a, var7, var18);
               a(var17, "bh_bloom_ds_a1", var9, b, var8, var18);
               a(var17, "bh_bloom_ds_a2", var10, b, var9, var18);
               a(var17, "bh_bloom_ds_a3", var11, b, var10, var18);
               a(var17, "bh_bloom_ds_a4", var12, b, var11, var18);
               a(var17, "bh_bloom_us_b3", var16, var12, var11, var18);
               a(var17, "bh_bloom_us_b2", var15, var16, var10, var18);
               a(var17, "bh_bloom_us_b1", var14, var15, var9, var18);
               a(var17, "bh_bloom_us_b0", var13, var14, var8, var18);
               if (q == null) {
                  q = new MappableRingBuffer(() -> "Pulse BHBloom UBO", 130, new Std140SizeCalculator().putVec4().get());
               }

               try (MappedView var19 = var17.mapBuffer(q.getBlocking(), false, true)) {
                  Std140Builder.intoBuffer(var19.data()).putVec4(0.85F, 0.0F, 0.0F, 0.0F);
               }

               try (RenderPass var26 = var17.createRenderPass(() -> "bh_bloom_composite", var6, OptionalInt.empty())) {
                  var26.setPipeline(d);
                  var26.setUniform("Params", q.getBlocking());
                  var26.bindTexture("InSampler", var7, var18);
                  var26.bindTexture("BloomSampler", var13, var18);
                  var26.draw(0, 3);
               }

               q.rotate();
            }
         }
      }
   }

   private static void a(CommandEncoder var0, String var1, GpuTextureView var2, RenderPipeline var3, GpuTextureView var4, GpuSampler var5) {
      try (RenderPass var6 = var0.createRenderPass(() -> var1, var2, OptionalInt.empty())) {
         var6.setPipeline(var3);
         var6.bindTexture("InSampler", var4, var5);
         var6.draw(0, 3);
      }
   }

   private static void a(CommandEncoder var0, String var1, GpuTextureView var2, GpuTextureView var3, GpuTextureView var4, GpuSampler var5) {
      try (RenderPass var6 = var0.createRenderPass(() -> var1, var2, OptionalInt.empty())) {
         var6.setPipeline(c);
         var6.bindTexture("LowSampler", var3, var5);
         var6.bindTexture("HighSampler", var4, var5);
         var6.draw(0, 3);
      }
   }

   private static int a(int var0, int var1) {
      return Math.max(var0 / var1, 1);
   }

   private static Framebuffer a(Framebuffer var0, int var1, int var2) {
      Framebuffer var3 = var0 != null ? var0 : new SimpleFramebuffer(null, var1, var2, false);
      if (((Framebuffer)var3).textureWidth != var1 || ((Framebuffer)var3).textureHeight != var2) {
         var3.resize(var1, var2);
      }

      return (Framebuffer)var3;
   }
}
