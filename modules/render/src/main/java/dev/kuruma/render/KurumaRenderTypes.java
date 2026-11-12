package dev.kuruma.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Kuruma-owned world render types.
 *
 * <p>The helpers mirror Soup's textured quad batches: the texture is bound to {@code Sampler0}
 * and the pipeline supplies the blend and depth state. Render types are cached per texture because
 * vanilla creates one buffer per type.</p>
 */
public final class KurumaRenderTypes {
    private static final Map<Identifier, RenderType> ADDITIVE_TEXTURED = new ConcurrentHashMap<>();
    private static final Map<Identifier, RenderType> SMOKE_TEXTURED = new ConcurrentHashMap<>();
    private static final Map<Identifier, RenderType> OVERLAY_TEXTURED = new ConcurrentHashMap<>();
    private static final RenderType TRAIL_RIBBON = RenderType.create(
        "kuruma_trail_ribbon",
        RenderSetup.builder(Pipelines.TRAIL_RIBBON).createRenderSetup()
    );
    private static final RenderType TARGET_CIRCLE_BAND = RenderType.create(
        "kuruma_target_circle_band",
        RenderSetup.builder(Pipelines.TARGET_CIRCLE_BAND).createRenderSetup()
    );

    /**
     * Returns the cached translucent trail-ribbon render type.
     *
     * @return trail-ribbon render type
     */
    public static RenderType trailRibbon() {
        return TRAIL_RIBBON;
    }

    /**
     * Returns the cached TargetRender Circle band render type.
     *
     * @return circle band render type
     */
    public static RenderType targetCircleBand() {
        return TARGET_CIRCLE_BAND;
    }

    /**
     * Returns the cached additive textured render type for a texture.
     *
     * @param texture texture identifier
     * @return additive textured render type
     */
    public static RenderType additiveTextured(Identifier texture) {
        return textured(
            ADDITIVE_TEXTURED,
            "kuruma_additive_textured",
            Pipelines.PARTICLE_ADDITIVE,
            texture
        );
    }

    /**
     * Returns the cached depth-free additive render type for a texture.
     *
     * <p>Used by the Legacy reticle when the target is visible, matching Soup's non-depth
     * {@code TEXTURE} batch.</p>
     *
     * @param texture texture identifier
     * @return additive overlay render type
     */
    public static RenderType additiveOverlayTextured(Identifier texture) {
        return textured(
            OVERLAY_TEXTURED,
            "kuruma_additive_overlay_textured",
            Pipelines.PARTICLE_ADDITIVE_OVERLAY,
            texture
        );
    }

    /**
     * Returns the cached Ghost Smoke screen-blend render type for a texture.
     *
     * @param texture texture identifier
     * @return smoke textured render type
     */
    public static RenderType smokeTextured(Identifier texture) {
        return textured(
            SMOKE_TEXTURED,
            "kuruma_smoke_textured",
            Pipelines.PARTICLE_SMOKE,
            texture
        );
    }

    private static RenderType textured(
        Map<Identifier, RenderType> cache,
        String name,
        RenderPipeline pipeline,
        Identifier texture
    ) {
        return cache.computeIfAbsent(texture, key -> RenderType.create(
            name,
            RenderSetup.builder(pipeline)
                .withTexture("Sampler0", key)
                .createRenderSetup()
        ));
    }

    private KurumaRenderTypes() {
    }
}
