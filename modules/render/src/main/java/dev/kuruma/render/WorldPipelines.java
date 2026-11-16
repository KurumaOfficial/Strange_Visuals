package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;

/**
 * Render types for shapes drawn into the world that vanilla has no type for.
 *
 * <p>{@link #TRIANGLES}: coloured, translucent triangles with back faces culled and depth tested but
 * not written - one side of a surface shows, and what lies behind it still draws. Vertex order
 * picks the side: counter-clockwise as seen faces the viewer.
 */
public final class WorldPipelines {

    private static final RenderPipeline TRIANGLES_PIPELINE = RenderPipeline.builder()
        .withLocation(Identifier.fromNamespaceAndPath(GuiPipelines.NAMESPACE, "pipeline/world_triangles"))
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withVertexShader("core/position_color")
        .withFragmentShader("core/position_color")
        .withBlend(BlendFunction.TRANSLUCENT)
        .withCull(true)
        .withDepthWrite(false)
        .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, VertexFormat.Mode.TRIANGLES)
        .build();

    public static final RenderType TRIANGLES = RenderType.create("kuruma_world_triangles",
        RenderSetup.builder(TRIANGLES_PIPELINE).sortOnUpload().createRenderSetup());

    private static final RenderPipeline GLOW_TEXTURE_PIPELINE = RenderPipeline.builder()
        .withLocation(Identifier.fromNamespaceAndPath(GuiPipelines.NAMESPACE, "pipeline/world_glow_texture"))
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withVertexShader("core/position_tex_color")
        .withFragmentShader("core/position_tex_color")
        .withSampler("Sampler0")
        .withBlend(BlendFunction.LIGHTNING)
        .withCull(false)
        .withDepthWrite(false)
        .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, VertexFormat.Mode.QUADS)
        .build();

    private static final java.util.Map<Identifier, RenderType> GLOW_TEXTURES = new java.util.concurrent.ConcurrentHashMap<>();

    /**
     * A texture added onto what is behind it (source alpha, one): the brighter the texel and its
     * alpha, the more it lights the scene up; black adds nothing. Both sides show; depth tested,
     * not written. One render type per texture, made once.
     */
    public static RenderType glowTexture(Identifier texture,
                                         java.util.function.Supplier<com.mojang.blaze3d.textures.GpuSampler> sampler) {
        return GLOW_TEXTURES.computeIfAbsent(texture, id -> RenderType.create("kuruma_world_glow_texture",
            RenderSetup.builder(GLOW_TEXTURE_PIPELINE).withTexture("Sampler0", id, sampler).createRenderSetup()));
    }

    private WorldPipelines() {
    }
}
