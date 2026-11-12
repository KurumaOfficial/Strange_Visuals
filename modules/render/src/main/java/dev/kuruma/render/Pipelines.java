package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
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
     * Soup's additive particle blend: {@code SRC_ALPHA, ONE}.
     *
     * <p>Blaze3D's built-in {@link BlendFunction#ADDITIVE} is {@code ONE, ONE}; Soup multiplies the
     * source by its alpha before adding, so the trail quads accumulate into a white-hot core.</p>
     */
    public static final BlendFunction ADDITIVE_SRC_ALPHA = new BlendFunction(
        SourceFactor.SRC_ALPHA,
        DestFactor.ONE
    );

    /**
     * Soup's Ghost Smoke screen blend: {@code ONE, ONE_MINUS_SRC_COLOR}.
     */
    public static final BlendFunction SMOKE_SCREEN = new BlendFunction(
        SourceFactor.ONE,
        DestFactor.ONE_MINUS_SRC_COLOR
    );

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
     * GUI invert-blend pipeline used by the Soup crosshair invert mode.
     *
     * <p>Uses Blaze3D's {@link BlendFunction#INVERT}, which is exactly Soup's
     * {@code ONE_MINUS_DST_COLOR / ONE_MINUS_SRC_COLOR} blend.</p>
     */
    public static final RenderPipeline GUI_INVERT = RenderPipeline.builder()
        .withLocation(Kuruma.id("pipeline/gui_invert"))
        .withVertexShader(Kuruma.id("core/gui_solid"))
        .withFragmentShader(Kuruma.id("core/gui_solid"))
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.INVERT)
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
     * GUI rounded-panel pipeline evaluated by {@code kuruma:core/sdf_panel}.
     *
     * <p>The sign of the packed thickness in {@code UV2.y} selects the fragment mode: positive is a
     * filled rounded rectangle carrying softness, negative is the border ring carrying thickness.
     * Fills and outlines share one pipeline so a fill and its outline merge into one draw while
     * keeping the original vertex order.</p>
     */
    public static final RenderPipeline SDF_PANEL = RenderPipeline.builder()
        .withLocation(Kuruma.id("pipeline/sdf_panel"))
        .withVertexShader(Kuruma.id("core/sdf_rect"))
        .withFragmentShader(Kuruma.id("core/sdf_panel"))
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withCull(false)
        .withVertexFormat(SDF_RECT_FORMAT, VertexFormat.Mode.QUADS)
        .build();

    /**
     * Legacy fill-only SDF pipeline kept for the {@code sdf_panel} A/B switch.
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

    /**
     * Legacy ring-only SDF pipeline kept for the {@code sdf_panel} A/B switch.
     */
    public static final RenderPipeline SDF_OUTLINE = RenderPipeline.builder()
        .withLocation(Kuruma.id("pipeline/sdf_outline"))
        .withVertexShader(Kuruma.id("core/sdf_rect"))
        .withFragmentShader(Kuruma.id("core/sdf_outline"))
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withCull(false)
        .withVertexFormat(SDF_RECT_FORMAT, VertexFormat.Mode.QUADS)
        .build();

    /**
     * SDF arc vertex layout.
     *
     * <p>Extends the rectangle layout with a normal-coded second color. Start/radius/thickness and
     * the sweep are passed as float bits in the integer UV attributes.</p>
     */
    public static final VertexFormat SDF_ARC_FORMAT = VertexFormat.builder()
        .add("Position", VertexFormatElement.POSITION)
        .add("Color", VertexFormatElement.COLOR)
        .add("UV0", VertexFormatElement.UV0)
        .add("UV1", VertexFormatElement.UV1)
        .add("UV2", VertexFormatElement.UV2)
        .add("Normal", VertexFormatElement.NORMAL)
        .build();

    /**
     * GUI arc pipeline evaluated by {@code kuruma:core/sdf_arc}.
     *
     * <p>Reuses the SDF shading path with arc-specific vertex parameters.</p>
     */
    public static final RenderPipeline SDF_ARC = RenderPipeline.builder()
        .withLocation(Kuruma.id("pipeline/sdf_arc"))
        .withVertexShader(Kuruma.id("core/sdf_arc"))
        .withFragmentShader(Kuruma.id("core/sdf_arc"))
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withCull(false)
        .withVertexFormat(SDF_ARC_FORMAT, VertexFormat.Mode.QUADS)
        .build();

    /**
     * Batched GUI text pipeline.
     *
     * <p>All glyphs of one string are submitted as a single quad batch with the font atlas bound
     * to {@code Sampler0}. The fragment shader uses the atlas alpha as coverage and multiplies the
     * vertex color, so the atlas itself only needs a white glyph mask.</p>
     */
    public static final RenderPipeline GUI_TEXT = RenderPipeline.builder()
        .withLocation(Kuruma.id("pipeline/gui_text"))
        .withVertexShader(Kuruma.id("core/gui_text"))
        .withFragmentShader(Kuruma.id("core/gui_text"))
        .withSampler("Sampler0")
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withDepthWrite(false)
        .withCull(false)
        .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, VertexFormat.Mode.QUADS)
        .build();

    /**
     * GUI additive textured pipeline.
     *
     * <p>Soup's Trinket and TargetHud particles use {@code SRC_ALPHA, ONE}, so the texture is
     * sampled as RGBA and accumulated instead of alpha-blended. Reuses the texture-free GUI
     * uniforms and the vanilla {@code POSITION_TEX_COLOR} quad layout.</p>
     */
    public static final RenderPipeline GUI_TEXTURED_ADDITIVE = guiTexturedPipeline(
        "gui_textured_additive",
        ADDITIVE_SRC_ALPHA
    );

    /**
     * GUI screen textured pipeline.
     *
     * <p>Soup's Trinket trail uses {@code ONE, ONE_MINUS_SRC_COLOR}; the same pipeline shape as the
     * additive variant with the screen blend substituted.</p>
     */
    public static final RenderPipeline GUI_TEXTURED_SCREEN = guiTexturedPipeline(
        "gui_textured_screen",
        SMOKE_SCREEN
    );

    private static RenderPipeline guiTexturedPipeline(String name, BlendFunction blend) {
        return RenderPipeline.builder()
            .withLocation(Kuruma.id("pipeline/" + name))
            .withVertexShader(Kuruma.id("core/gui_textured"))
            .withFragmentShader(Kuruma.id("core/gui_textured"))
            .withSampler("Sampler0")
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withBlend(blend)
            .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
            .withDepthWrite(false)
            .withCull(false)
            .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, VertexFormat.Mode.QUADS)
            .build();
    }

    /**
     * World-space textured quad pipelines used by the Soup particle, circle and Ghost ports.
     *
     * <p>Both pipelines share the {@code particle_textured} shader and Soup's depth test on,
     * depth write off, no-cull state. The additive pipeline uses {@code SRC_ALPHA, ONE} for
     * particles, Plasma and Legacy; the smoke pipeline uses {@code ONE, ONE_MINUS_SRC_COLOR} for
     * Ghost Smoke.</p>
     */
    public static final RenderPipeline PARTICLE_ADDITIVE = particlePipeline(
        "particle_additive",
        ADDITIVE_SRC_ALPHA
    );

    public static final RenderPipeline PARTICLE_SMOKE = particlePipeline(
        "particle_smoke",
        SMOKE_SCREEN
    );

    /**
     * Additive textured overlay pipeline without depth testing.
     *
     * <p>Soup draws the visible Legacy reticle through its non-depth {@code TEXTURE} batch so the
     * brackets stay on top of the tracked entity. The geometry and blend are otherwise identical to
     * {@link #PARTICLE_ADDITIVE}.</p>
     */
    public static final RenderPipeline PARTICLE_ADDITIVE_OVERLAY = particlePipeline(
        "particle_additive_overlay",
        ADDITIVE_SRC_ALPHA,
        DepthTestFunction.NO_DEPTH_TEST
    );

    /**
     * World-space translucent trail ribbon.
     *
     * <p>Matches Soup's {@code POSITION_COLOR} ribbon batch: depth test on, depth write off, no
     * cull and standard {@code SRC_ALPHA, ONE_MINUS_SRC_ALPHA} blending. Reuses the GUI solid
     * shader because it is the same position/color contract without a texture.</p>
     */
    public static final RenderPipeline TRAIL_RIBBON = RenderPipeline.builder()
        .withLocation(Kuruma.id("pipeline/trail_ribbon"))
        .withVertexShader(Kuruma.id("core/gui_solid"))
        .withFragmentShader(Kuruma.id("core/gui_solid"))
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
        .withDepthWrite(false)
        .withCull(false)
        .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, VertexFormat.Mode.QUADS)
        .build();

    /**
     * TargetRender Circle band.
     *
     * <p>Soup draws the vertical wave as a {@code TRIANGLE_STRIP} with
     * {@code SRC_ALPHA, ONE_MINUS_CONSTANT_ALPHA}; the blend constant is never set, so the constant
     * alpha is zero and the destination is preserved. That resolves to the same
     * {@code SRC_ALPHA, ONE} additive blend as {@link #ADDITIVE_SRC_ALPHA}.</p>
     */
    public static final RenderPipeline TARGET_CIRCLE_BAND = RenderPipeline.builder()
        .withLocation(Kuruma.id("pipeline/target_circle_band"))
        .withVertexShader(Kuruma.id("core/gui_solid"))
        .withFragmentShader(Kuruma.id("core/gui_solid"))
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(ADDITIVE_SRC_ALPHA)
        .withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST)
        .withDepthWrite(false)
        .withCull(false)
        .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, VertexFormat.Mode.QUADS)
        .build();

    private static RenderPipeline particlePipeline(String name, BlendFunction blend) {
        return particlePipeline(name, blend, DepthTestFunction.LEQUAL_DEPTH_TEST);
    }

    private static RenderPipeline particlePipeline(
        String name,
        BlendFunction blend,
        DepthTestFunction depthTest
    ) {
        return RenderPipeline.builder()
            .withLocation(Kuruma.id("pipeline/" + name))
            .withVertexShader(Kuruma.id("core/particle_textured"))
            .withFragmentShader(Kuruma.id("core/particle_textured"))
            .withSampler("Sampler0")
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withBlend(blend)
            .withDepthTestFunction(depthTest)
            .withDepthWrite(false)
            .withCull(false)
            .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, VertexFormat.Mode.QUADS)
            .build();
    }

    private Pipelines() {
    }
}
