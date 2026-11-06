package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.kuruma.api.Kuruma;

/**
 * Kuruma-owned render pipelines.
 *
 * <p>Pipelines are compiled lazily by the Blaze3D device on first use. {@link KurumaRender} performs
 * a one-time warm-up so a broken shader is reported before the first visible draw.</p>
 */
public final class Pipelines {
    /**
     * GUI solid-color pipeline.
     *
     * <p>Uses the vanilla-compatible {@code POSITION_COLOR} quad layout, translucent blending and
     * no depth test/write, matching the GUI render pass.</p>
     */
    public static final RenderPipeline GUI_SOLID = RenderPipeline.builder()
        .withLocation(Kuruma.id("pipeline/gui_solid"))
        .withVertexShader(Kuruma.id("core/gui_solid"))
        .withFragmentShader(Kuruma.id("core/gui_solid"))
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withCull(false)
        .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, VertexFormat.Mode.QUADS)
        .build();

    private Pipelines() {
    }
}
