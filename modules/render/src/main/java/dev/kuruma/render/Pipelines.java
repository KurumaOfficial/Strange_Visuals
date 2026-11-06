package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormatElement;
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

    /**
     * SDF rounded-rectangle vertex layout.
     *
     * <p>UV1 carries width/height, UV2 carries radius/softness in 1/16 pixel units.</p>
     */
    public static final VertexFormat SDF_RECT_FORMAT = VertexFormat.builder()
        .add("Position", VertexFormatElement.POSITION)
        .add("Color", VertexFormatElement.COLOR)
        .add("UV0", VertexFormatElement.UV0)
        .add("UV1", VertexFormatElement.UV1)
        .add("UV2", VertexFormatElement.UV2)
        .build();

    /**
     * GUI rounded-rectangle pipeline evaluated by {@code kuruma:core/sdf_rect}.
     */
    public static final RenderPipeline SDF_RECT = RenderPipeline.builder()
        .withLocation(Kuruma.id("pipeline/sdf_rect"))
        .withVertexShader(Kuruma.id("core/sdf_rect"))
        .withFragmentShader(Kuruma.id("core/sdf_rect"))
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withCull(false)
        .withVertexFormat(SDF_RECT_FORMAT, VertexFormat.Mode.QUADS)
        .build();

    private Pipelines() {
    }
}
