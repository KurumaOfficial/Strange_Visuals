package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.resources.Identifier;

/**
 * The render pipelines this module adds to the GUI.
 *
 * <p>Text and sprites need nothing vanilla lacks and use its textured GUI pipeline. Shapes have two
 * pipelines of their own: plain and frosted. Both mirror the vanilla GUI setup - the two uniform
 * blocks the GUI renderer binds, translucent blending, no depth test - with the shape vertex layout.
 * Culling is off so a mirrored pose still draws.
 */
public final class GuiPipelines {

    /** Namespace of every shader and pipeline of the client. */
    public static final String NAMESPACE = "kuruma";

    /** Rounded boxes, rings and soft shadows. */
    public static final RenderPipeline SHAPE = RenderPipeline.builder()
        .withLocation(id("pipeline/shape"))
        .withVertexShader(id("core/shape"))
        .withFragmentShader(id("core/shape"))
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withCull(false)
        .withVertexFormat(ShapeFormat.FORMAT, VertexFormat.Mode.QUADS)
        .build();

    /** Rounded boxes showing the blurred scene behind them, sampled from {@link Backdrop}. */
    public static final RenderPipeline FROSTED = RenderPipeline.builder()
        .withLocation(id("pipeline/frosted"))
        .withVertexShader(id("core/shape"))
        .withFragmentShader(id("core/frosted"))
        .withSampler("Sampler0")
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withCull(false)
        .withVertexFormat(ShapeFormat.FORMAT, VertexFormat.Mode.QUADS)
        .build();

    private GuiPipelines() {
    }

    private static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(NAMESPACE, path);
    }
}
