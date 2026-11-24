package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;

/**
 * The sixth style's animated shader fills (ADR-0121): nebula, stars, web and plasma, drawn on
 * triangles of position, uv and colour. Each vertex carries the draw's constants - the time in
 * seconds in u, the base colour in rgb and the opacity in alpha - and the pattern is laid out in
 * screen pixels. Both sides, translucent, no depth writes, sorted back to front.
 */
public final class ShaderFill {

    /** The pattern; each is a third-party shader taken as an asset (Docs/THIRD_PARTY_NOTICES.md). */
    public enum Pattern {
        NEBULA("world_fill_nebula"), STARS("world_fill_stars"), WEB("world_fill_web"), PLASMA("world_fill_plasma");

        final String shader;

        Pattern(String shader) {
            this.shader = shader;
        }
    }

    private static final Map<Pattern, RenderType> THROUGH = new EnumMap<>(Pattern.class);
    private static final Map<Pattern, RenderType> TESTED = new EnumMap<>(Pattern.class);

    private ShaderFill() {
    }

    /** Triangles filled with {@code pattern}, drawn over everything unless {@code depthTested}. */
    public static synchronized RenderType triangles(Pattern pattern, boolean depthTested) {
        Map<Pattern, RenderType> types = depthTested ? TESTED : THROUGH;
        return types.computeIfAbsent(pattern, key -> {
            String name = key.shader + (depthTested ? "" : "_through");
            RenderPipeline.Builder builder = RenderPipeline.builder()
                .withLocation(GuiPipelines.id("pipeline/" + name))
                .withVertexShader(GuiPipelines.id("core/world_overlay"))
                .withFragmentShader(GuiPipelines.id("core/" + key.shader))
                .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, VertexFormat.Mode.TRIANGLES)
                .withCull(false)
                .withBlend(BlendFunction.TRANSLUCENT)
                .withDepthWrite(false)
                .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
                .withUniform("Projection", UniformType.UNIFORM_BUFFER);
            if (!depthTested) {
                builder.withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST);
            }
            return RenderType.create("kuruma_" + name, RenderSetup.builder(builder.build()).sortOnUpload().createRenderSetup());
        });
    }
}
