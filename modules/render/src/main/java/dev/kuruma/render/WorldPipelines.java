package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.platform.DestFactor;
import com.mojang.blaze3d.platform.SourceFactor;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;

/**
 * Render types for shapes drawn into the world that vanilla has no type for. Only
 * {@link #GLOW_QUADS_DEPTH} writes depth; behind the others, what lies there still draws.
 */
public final class WorldPipelines {

    /** How a shape's colour meets what is behind it. */
    public enum Blend {
        /** Ordinary transparency (source alpha, one minus source alpha). */
        TRANSLUCENT(BlendFunction.TRANSLUCENT),
        /** Added onto the scene (source alpha, one): light; black adds nothing. */
        ADD(BlendFunction.LIGHTNING),
        /** Added in full (one, one): alpha does not dim it, only a fully clear pixel is left out. */
        ADDITIVE(BlendFunction.ADDITIVE),
        /** Screen (one, one minus source colour): brightens like smoke in light, never past white. */
        SCREEN(new BlendFunction(SourceFactor.ONE, DestFactor.ONE_MINUS_SRC_COLOR));

        final BlendFunction function;

        Blend(BlendFunction function) {
            this.function = function;
        }
    }

    /**
     * Coloured, translucent triangles with back faces culled, depth tested - one side of a surface
     * shows. Vertex order picks the side: counter-clockwise as seen faces the viewer.
     */
    public static final RenderType TRIANGLES = RenderType.create("kuruma_world_triangles",
        RenderSetup.builder(colored("triangles", Blend.TRANSLUCENT, VertexFormat.Mode.TRIANGLES, true))
            .sortOnUpload().createRenderSetup());

    /** Coloured, translucent triangles, with both sides visible and no depth writes. */
    public static final RenderType TRANSLUCENT_TRIANGLES = RenderType.create("kuruma_world_translucent_triangles",
        RenderSetup.builder(colored("translucent_triangles", Blend.TRANSLUCENT, VertexFormat.Mode.TRIANGLES, false))
            .createRenderSetup());

    /**
     * Coloured, translucent triangles, both sides, depth tested without writing depth, sorted back
     * to front: thin see-through solids whose faces overlap, such as a ring with walls.
     */
    public static final RenderType SORTED_TRANSLUCENT_TRIANGLES = RenderType.create(
        "kuruma_world_sorted_translucent_triangles",
        RenderSetup.builder(colored("sorted_translucent_triangles", Blend.TRANSLUCENT, VertexFormat.Mode.TRIANGLES, false))
            .sortOnUpload().createRenderSetup());

    /** Coloured, translucent quads, both sides, depth tested, sorted back to front: ribbons and sheets. */
    public static final RenderType TRANSLUCENT_QUADS = RenderType.create("kuruma_world_translucent_quads",
        RenderSetup.builder(colored("translucent_quads", Blend.TRANSLUCENT, VertexFormat.Mode.QUADS, false))
            .sortOnUpload().createRenderSetup());

    /** Coloured quads added onto the scene, both sides, depth tested: glowing walls and bands. */
    public static final RenderType GLOW_QUADS = RenderType.create("kuruma_world_glow_quads",
        RenderSetup.builder(colored("glow_quads", Blend.ADD, VertexFormat.Mode.QUADS, false)).createRenderSetup());

    /** Coloured lines added onto the scene, depth tested, one pixel wide: glowing edges. */
    public static final RenderType GLOW_LINES = RenderType.create("kuruma_world_glow_lines",
        RenderSetup.builder(colored("glow_lines", Blend.ADD, VertexFormat.Mode.DEBUG_LINES, false)).createRenderSetup());

    /**
     * Coloured quads added onto the scene, both sides, depth tested and writing depth: solid-looking
     * glowing shapes that hide what is drawn behind them afterwards.
     */
    public static final RenderType GLOW_QUADS_DEPTH = RenderType.create("kuruma_world_glow_quads_depth",
        RenderSetup.builder(colored("glow_quads_depth", Blend.ADD, VertexFormat.Mode.QUADS, false, true)).createRenderSetup());

    /** Coloured quads added onto the scene, both sides, drawn over everything: glowing shapes seen through walls. */
    public static final RenderType GLOW_QUADS_THROUGH = RenderType.create("kuruma_world_glow_quads_through",
        RenderSetup.builder(colored("glow_quads_through", Blend.ADD, VertexFormat.Mode.QUADS, false, false, false))
            .createRenderSetup());

    /** Coloured lines added onto the scene, one pixel wide, drawn over everything: glowing edges seen through walls. */
    public static final RenderType GLOW_LINES_THROUGH = RenderType.create("kuruma_world_glow_lines_through",
        RenderSetup.builder(colored("glow_lines_through", Blend.ADD, VertexFormat.Mode.DEBUG_LINES, false, false, false))
            .createRenderSetup());

    /** Wide coloured lines (vanilla's line shader, width per vertex) added onto the scene, depth tested. */
    public static final RenderType GLOW_WIDE_LINES = RenderType.create("kuruma_world_glow_wide_lines",
        RenderSetup.builder(wideLines("glow_wide_lines", true)).createRenderSetup());

    /** Wide coloured lines added onto the scene, drawn over everything. */
    public static final RenderType GLOW_WIDE_LINES_THROUGH = RenderType.create("kuruma_world_glow_wide_lines_through",
        RenderSetup.builder(wideLines("glow_wide_lines_through", false)).createRenderSetup());

    /** Coloured, translucent triangles, both sides, no depth writes, drawn over everything. */
    public static final RenderType TRANSLUCENT_TRIANGLES_THROUGH = RenderType.create("kuruma_world_translucent_triangles_through",
        RenderSetup.builder(colored("translucent_triangles_through", Blend.TRANSLUCENT, VertexFormat.Mode.TRIANGLES, false, false,
            false)).createRenderSetup());

    /** Wide coloured lines (vanilla's line shader, width per vertex), blended translucently, drawn over everything. */
    public static final RenderType TRANSLUCENT_LINES_THROUGH = RenderType.create("kuruma_world_translucent_lines_through",
        RenderSetup.builder(wideLines("translucent_lines_through", false, Blend.TRANSLUCENT)).createRenderSetup());

    /**
     * Lines with a soft halo (the sixth style's trail edges): a solid core of the vertex's width and
     * a quarter-strength glow falling off over about five pixels on each side; blended
     * translucently, depth tested, no depth writes.
     */
    public static final RenderType HALO_LINES = RenderType.create("kuruma_world_halo_lines",
        RenderSetup.builder(RenderPipeline.builder()
            .withLocation(Identifier.fromNamespaceAndPath(GuiPipelines.NAMESPACE, "pipeline/world_halo_lines"))
            .withVertexShader(Identifier.fromNamespaceAndPath(GuiPipelines.NAMESPACE, "core/world_glow_line"))
            .withFragmentShader(Identifier.fromNamespaceAndPath(GuiPipelines.NAMESPACE, "core/world_glow_line"))
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withUniform("Globals", UniformType.UNIFORM_BUFFER)
            .withBlend(Blend.TRANSLUCENT.function)
            .withCull(false)
            .withDepthWrite(false)
            .withVertexFormat(net.minecraft.client.renderer.RenderPipelines.LINES.getVertexFormat(),
                net.minecraft.client.renderer.RenderPipelines.LINES.getVertexFormatMode())
            .build()).createRenderSetup());

    /**
     * Wide coloured lines (vanilla's line shader, width per vertex) blended over the scene, depth
     * tested without writing depth, sorted back to front: the edges of a see-through solid.
     */
    public static final RenderType TRANSLUCENT_WIDE_LINES = RenderType.create("kuruma_world_translucent_wide_lines",
        RenderSetup.builder(wideLines("translucent_wide_lines", true, Blend.TRANSLUCENT)).sortOnUpload().createRenderSetup());

    private static final Map<String, RenderPipeline> TEXTURE_PIPELINES = new ConcurrentHashMap<>();
    private static final Map<String, RenderType> TEXTURES = new ConcurrentHashMap<>();

    private WorldPipelines() {
    }

    private static RenderPipeline colored(String name, Blend blend, VertexFormat.Mode mode, boolean cull) {
        return colored(name, blend, mode, cull, false);
    }

    private static RenderPipeline colored(String name, Blend blend, VertexFormat.Mode mode, boolean cull, boolean depthWrite) {
        return colored(name, blend, mode, cull, depthWrite, true);
    }

    private static RenderPipeline colored(String name, Blend blend, VertexFormat.Mode mode, boolean cull, boolean depthWrite,
                                          boolean depthTested) {
        RenderPipeline.Builder builder = RenderPipeline.builder()
            .withLocation(Identifier.fromNamespaceAndPath(GuiPipelines.NAMESPACE, "pipeline/world_" + name))
            .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
            .withUniform("Projection", UniformType.UNIFORM_BUFFER)
            .withVertexShader("core/position_color")
            .withFragmentShader("core/position_color")
            .withBlend(blend.function)
            .withCull(cull)
            .withDepthWrite(depthWrite)
            .withVertexFormat(DefaultVertexFormat.POSITION_COLOR, mode);
        if (!depthTested) {
            builder.withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST);
        }
        return builder.build();
    }

    /** Vanilla's line pipeline - its shader and uniforms - added onto the scene instead of blended. */
    private static RenderPipeline wideLines(String name, boolean depthTested) {
        return wideLines(name, depthTested, Blend.ADD);
    }

    /** Vanilla's line pipeline - its shader and uniforms - with {@code blend}, never writing depth. */
    private static RenderPipeline wideLines(String name, boolean depthTested, Blend blend) {
        RenderPipeline lines = net.minecraft.client.renderer.RenderPipelines.LINES;
        RenderPipeline.Builder builder = RenderPipeline.builder()
            .withLocation(Identifier.fromNamespaceAndPath(GuiPipelines.NAMESPACE, "pipeline/world_" + name))
            .withVertexShader(lines.getVertexShader())
            .withFragmentShader(lines.getFragmentShader())
            .withBlend(blend.function)
            .withCull(false)
            .withDepthWrite(false)
            .withVertexFormat(lines.getVertexFormat(), lines.getVertexFormatMode());
        for (RenderPipeline.UniformDescription uniform : lines.getUniforms()) {
            if (uniform.textureFormat() != null) {
                builder.withUniform(uniform.name(), uniform.type(), uniform.textureFormat());
            } else {
                builder.withUniform(uniform.name(), uniform.type());
            }
        }
        if (!depthTested) {
            builder.withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST);
        }
        return builder.build();
    }

    private static RenderPipeline texturePipeline(Blend blend, boolean depthTested) {
        String name = "world_texture_" + blend.name().toLowerCase(java.util.Locale.ROOT) + (depthTested ? "" : "_through");
        return TEXTURE_PIPELINES.computeIfAbsent(name, key -> {
            RenderPipeline.Builder builder = RenderPipeline.builder()
                .withLocation(Identifier.fromNamespaceAndPath(GuiPipelines.NAMESPACE, "pipeline/" + key))
                .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
                .withUniform("Projection", UniformType.UNIFORM_BUFFER)
                .withVertexShader("core/position_tex_color")
                .withFragmentShader("core/position_tex_color")
                .withSampler("Sampler0")
                .withBlend(blend.function)
                .withCull(false)
                .withDepthWrite(false)
                .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, VertexFormat.Mode.QUADS);
            if (!depthTested) {
                builder.withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST);
            }
            return builder.build();
        });
    }

    private static RenderPipeline cutoffPipeline(Blend blend, boolean depthTested) {
        String name = "world_texture_cutoff_" + blend.name().toLowerCase(java.util.Locale.ROOT) + (depthTested ? "" : "_through");
        return TEXTURE_PIPELINES.computeIfAbsent(name, key -> {
            RenderPipeline.Builder builder = RenderPipeline.builder()
                .withLocation(Identifier.fromNamespaceAndPath(GuiPipelines.NAMESPACE, "pipeline/" + key))
                .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
                .withUniform("Projection", UniformType.UNIFORM_BUFFER)
                .withVertexShader(Identifier.fromNamespaceAndPath(GuiPipelines.NAMESPACE, "core/world_overlay"))
                .withFragmentShader(Identifier.fromNamespaceAndPath(GuiPipelines.NAMESPACE, "core/world_texture_cutoff"))
                .withSampler("Sampler0")
                .withBlend(blend.function)
                .withCull(false)
                .withDepthWrite(false)
                .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, VertexFormat.Mode.QUADS);
            if (!depthTested) {
                builder.withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST);
            }
            return builder.build();
        });
    }

    /**
     * Textured quads like {@link #texture}, but a texel whose own alpha is under 0.01 is left out
     * before the vertex colour is applied, and the colour modulator is not used: the sixth style's
     * billboards (ADR-0120). One render type per texture and kind, made once.
     */
    public static RenderType textureCutoff(Identifier texture, Blend blend, boolean depthTested, Supplier<GpuSampler> sampler) {
        String key = "cutoff|" + texture + "|" + blend + "|" + depthTested;
        return TEXTURES.computeIfAbsent(key, k -> RenderType.create("kuruma_world_texture_cutoff",
            RenderSetup.builder(cutoffPipeline(blend, depthTested)).withTexture("Sampler0", texture, sampler)
                .createRenderSetup()));
    }

    /**
     * Textured quads (position, uv, colour), both sides shown, blended by {@code blend}; drawn over
     * everything when not {@code depthTested}. One render type per texture and kind, made once.
     */
    public static RenderType texture(Identifier texture, Blend blend, boolean depthTested, Supplier<GpuSampler> sampler) {
        String key = texture + "|" + blend + "|" + depthTested;
        return TEXTURES.computeIfAbsent(key, k -> RenderType.create("kuruma_world_texture",
            RenderSetup.builder(texturePipeline(blend, depthTested)).withTexture("Sampler0", texture, sampler)
                .createRenderSetup()));
    }
}
