package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;

/**
 * The sixth style's kill effect shaders (ADR-0123): a lightning bolt, the flash where it strikes
 * and a shockwave, each drawn on one quad of position, uv and colour, the colour's alpha carrying
 * the effect's progress. Added onto the scene, both sides, depth tested, no depth writes.
 */
public final class KillEffectShaders {

    /** The shader; each is a third-party shader taken as an asset (Docs/THIRD_PARTY_NOTICES.md). */
    public enum Kind {
        LIGHTNING("world_kill_lightning"), IMPACT("world_kill_impact"), SHOCKWAVE("world_kill_shockwave");

        final String shader;

        Kind(String shader) {
            this.shader = shader;
        }
    }

    private static final Map<Kind, RenderType> TYPES = new EnumMap<>(Kind.class);

    private KillEffectShaders() {
    }

    public static synchronized RenderType quads(Kind kind) {
        return TYPES.computeIfAbsent(kind, key -> RenderType.create("kuruma_" + key.shader,
            RenderSetup.builder(RenderPipeline.builder()
                .withLocation(GuiPipelines.id("pipeline/" + key.shader))
                .withVertexShader(GuiPipelines.id("core/world_overlay"))
                .withFragmentShader(GuiPipelines.id("core/" + key.shader))
                .withVertexFormat(DefaultVertexFormat.POSITION_TEX_COLOR, VertexFormat.Mode.QUADS)
                .withCull(false)
                .withBlend(BlendFunction.LIGHTNING)
                .withDepthWrite(false)
                .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
                .withUniform("Projection", UniformType.UNIFORM_BUFFER)
                .build()).sortOnUpload().createRenderSetup()));
    }
}
