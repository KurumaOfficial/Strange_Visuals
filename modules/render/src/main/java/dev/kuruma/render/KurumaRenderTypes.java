package dev.kuruma.render;

import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Kuruma-owned world render types.
 *
 * <p>{@link #additiveTextured(Identifier)} mirrors Soup's additive textured particle batch: the
 * texture is bound to {@code Sampler0} and the pipeline blends with {@code SRC_ALPHA, ONE}. Render
 * types are cached per texture because vanilla creates one buffer per type.</p>
 */
public final class KurumaRenderTypes {
    private static final Map<Identifier, RenderType> ADDITIVE_TEXTURED = new ConcurrentHashMap<>();

    /**
     * Returns the cached additive textured render type for a texture.
     *
     * @param texture texture identifier
     * @return additive textured render type
     */
    public static RenderType additiveTextured(Identifier texture) {
        return ADDITIVE_TEXTURED.computeIfAbsent(texture, key -> RenderType.create(
            "kuruma_additive_textured",
            RenderSetup.builder(Pipelines.PARTICLE_ADDITIVE)
                .withTexture("Sampler0", key)
                .createRenderSetup()
        ));
    }

    private KurumaRenderTypes() {
    }
}
