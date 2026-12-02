package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.resources.Identifier;

/**
 * The render pipelines this module adds to the GUI.
 *
 * <p>Text and sprites need nothing vanilla lacks and use its textured GUI pipeline; glowing sprites
 * add onto the scene instead. Shapes have three pipelines of their own: plain, frosted and a
 * player's face. Both mirror the vanilla GUI setup - the two uniform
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

    /** Ring sectors and discs of a selection wheel, see {@link Wheel}. */
    public static final RenderPipeline WHEEL = RenderPipeline.builder()
        .withLocation(id("pipeline/wheel"))
        .withVertexShader(id("core/wheel"))
        .withFragmentShader(id("core/wheel"))
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withCull(false)
        .withVertexFormat(WheelElement.FORMAT, VertexFormat.Mode.QUADS)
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

    /** Shapes that invert what is behind them, as vanilla's crosshair does. */
    public static final RenderPipeline SHAPE_INVERT = RenderPipeline.builder()
        .withLocation(id("pipeline/shape_invert"))
        .withVertexShader(id("core/shape"))
        .withFragmentShader(id("core/shape"))
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.INVERT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withCull(false)
        .withVertexFormat(ShapeFormat.FORMAT, VertexFormat.Mode.QUADS)
        .build();

    /** The front of a player's head from their skin, in a rounded box. */
    public static final RenderPipeline FACE = RenderPipeline.builder()
        .withLocation(id("pipeline/face"))
        .withVertexShader(id("core/shape"))
        .withFragmentShader(id("core/face"))
        .withSampler("Sampler0")
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withCull(false)
        .withVertexFormat(ShapeFormat.FORMAT, VertexFormat.Mode.QUADS)
        .build();

    /** A whole texture in a rounded box, tinted by its colour: pictures with cut corners. */
    public static final RenderPipeline ROUND_SPRITE = RenderPipeline.builder()
        .withLocation(id("pipeline/round_sprite"))
        .withVertexShader(id("core/shape"))
        .withFragmentShader(id("core/round_sprite"))
        .withSampler("Sampler0")
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withCull(false)
        .withVertexFormat(ShapeFormat.FORMAT, VertexFormat.Mode.QUADS)
        .build();

    /**
     * The style 4 style's panels in its LiquidGlass theme: the screen behind refracted and blurred
     * (style4_glass). Sampler0 is the screen just before the panel ({@link GlassBackdrop}),
     * Sampler1 the theme texture.
     */
    public static final RenderPipeline STYLE4_GLASS = RenderPipeline.builder()
        .withLocation(id("pipeline/style4_glass"))
        .withVertexShader(id("core/style4_glass"))
        .withFragmentShader(id("core/style4_glass"))
        .withSampler("Sampler0")
        .withSampler("Sampler1")
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withCull(false)
        .withVertexFormat(ShapeFormat.FORMAT, VertexFormat.Mode.QUADS)
        .build();

    /** Style 4's face: the bare front of a player's head as its target HUD draws it (style4_face). */
    public static final RenderPipeline STYLE4_FACE = RenderPipeline.builder()
        .withLocation(id("pipeline/style4_face"))
        .withVertexShader(id("core/style4_face"))
        .withFragmentShader(id("core/style4_face"))
        .withSampler("Sampler0")
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withCull(false)
        .withVertexFormat(ShapeFormat.FORMAT, VertexFormat.Mode.QUADS)
        .build();

    /** Textures added onto what is behind them (source alpha, one), as glowing particles draw. */
    public static final RenderPipeline GLOW_SPRITE = RenderPipeline.builder()
        .withLocation(id("pipeline/glow_sprite"))
        .withVertexShader("core/position_tex_color")
        .withFragmentShader("core/position_tex_color")
        .withSampler("Sampler0")
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.LIGHTNING)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withVertexFormat(com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_TEX_COLOR, VertexFormat.Mode.QUADS)
        .build();

    /**
     * Textures screened onto what is behind them (one, one minus source colour): black adds
     * nothing and bright parts lighten without going past white. The source's alpha is not used
     * for blending, as the reference's trinket trail draws.
     */
    public static final RenderPipeline SCREEN_SPRITE = RenderPipeline.builder()
        .withLocation(id("pipeline/screen_sprite"))
        .withVertexShader("core/position_tex_color")
        .withFragmentShader("core/position_tex_color")
        .withSampler("Sampler0")
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(new BlendFunction(SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_COLOR))
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withVertexFormat(com.mojang.blaze3d.vertex.DefaultVertexFormat.POSITION_TEX_COLOR, VertexFormat.Mode.QUADS)
        .build();

    /**
     * The style 4 style's panels and light controls: the shape vertex layout carrying each panel's
     * size, radius and opacity as exact floats, the theme read from a small texture.
     */
    public static final RenderPipeline STYLE4_RECT = RenderPipeline.builder()
        .withLocation(id("pipeline/style4_rect"))
        .withVertexShader(id("core/style4_rect"))
        .withFragmentShader(id("core/style4_rect"))
        .withSampler("Sampler0")
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withCull(false)
        .withVertexFormat(ShapeFormat.FORMAT, VertexFormat.Mode.QUADS)
        .build();

    /**
     * The style 4 style's text: glyphs of a font atlas, white text shaded from dark at the foot of
     * each glyph to white, as its reference's text shader does.
     */
    public static final RenderPipeline STYLE4_TEXT = RenderPipeline.builder()
        .withLocation(id("pipeline/style4_text"))
        .withVertexShader(id("core/style4_text"))
        .withFragmentShader(id("core/style4_text"))
        .withSampler("Sampler0")
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withCull(false)
        .withVertexFormat(ShapeFormat.FORMAT, VertexFormat.Mode.QUADS)
        .build();

    /** The style 7 style's boxes: plain fills, borders and gradients (style7_rect). */
    public static final RenderPipeline STYLE7_RECT = RenderPipeline.builder()
        .withLocation(id("pipeline/style7_rect"))
        .withVertexShader(id("core/style7_rect"))
        .withFragmentShader(id("core/style7_rect"))
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withCull(false)
        .withVertexFormat(ShapeFormat.FORMAT, VertexFormat.Mode.QUADS)
        .build();

    /**
     * The style 7 style's boxes over a texture: the blurred scene of {@link Style7Blur} under the box's
     * colour, or a picture such as its hue bar.
     */
    public static final RenderPipeline STYLE7_SAMPLED_RECT = RenderPipeline.builder()
        .withLocation(id("pipeline/style7_sampled_rect"))
        .withVertexShader(id("core/style7_rect"))
        .withFragmentShader(id("core/style7_rect"))
        .withShaderDefine("STYLE7_SAMPLED")
        .withSampler("Sampler0")
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withCull(false)
        .withVertexFormat(ShapeFormat.FORMAT, VertexFormat.Mode.QUADS)
        .build();

    /** The style 7 style's text: glyphs of its MTSDF atlases (style7_text). */
    public static final RenderPipeline STYLE7_TEXT = RenderPipeline.builder()
        .withLocation(id("pipeline/style7_text"))
        .withVertexShader(id("core/style4_text"))
        .withFragmentShader(id("core/style7_text"))
        .withSampler("Sampler0")
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withCull(false)
        .withVertexFormat(ShapeFormat.FORMAT, VertexFormat.Mode.QUADS)
        .build();

    /** Style 6's progress ring around an item: one quad for the track, one for the rest (style6_progress_ring). */
    public static final RenderPipeline STYLE6_RING = RenderPipeline.builder()
        .withLocation(id("pipeline/style6_progress_ring"))
        .withVertexShader(id("core/style6_progress_ring"))
        .withFragmentShader(id("core/style6_progress_ring"))
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withCull(false)
        .withVertexFormat(ShapeFormat.FORMAT, VertexFormat.Mode.QUADS)
        .build();

    /** The checkerboard under the alpha track of style 6's colour picker (style6_checker, ADR-0255). */
    public static final RenderPipeline STYLE6_CHECKER = RenderPipeline.builder()
        .withLocation(id("pipeline/style6_checker"))
        .withVertexShader(id("core/style6_effect"))
        .withFragmentShader(id("core/style6_checker"))
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withCull(false)
        .withVertexFormat(ShapeFormat.FORMAT, VertexFormat.Mode.QUADS)
        .build();

    /** The running shine over a card of style 6 (style6_shine, ADR-0255). */
    public static final RenderPipeline STYLE6_SHINE = RenderPipeline.builder()
        .withLocation(id("pipeline/style6_shine"))
        .withVertexShader(id("core/style6_effect"))
        .withFragmentShader(id("core/style6_shine"))
        .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
        .withUniform("Projection", UniformType.UNIFORM_BUFFER)
        .withBlend(BlendFunction.TRANSLUCENT)
        .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
        .withCull(false)
        .withVertexFormat(ShapeFormat.FORMAT, VertexFormat.Mode.QUADS)
        .build();

    /**
     * The blurred frame under a card of style 6 (style6_blur, ADR-0382): the cascade's result, the
     * first level of {@link HudBlur}, cut by the card's rounded box.
     */
    public static final RenderPipeline STYLE6_BLUR = RenderPipeline.builder()
        .withLocation(id("pipeline/style6_blur"))
        .withVertexShader(id("core/style6_blur"))
        .withFragmentShader(id("core/style6_blur"))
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

    static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(NAMESPACE, path);
    }
}
