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

    private WorldPipelines() {
    }
}
