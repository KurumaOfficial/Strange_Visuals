package dev.kuruma.features.client.particles;

import net.minecraft.resources.Identifier;

import java.util.HashMap;
import java.util.Map;

/**
 * Resolves and caches world-particle texture identifiers.
 *
 * <p>Glyph/Things particles pick a random file name at spawn. Building the full identifier on every
 * render frame allocated a string and an {@link Identifier}; this cache resolves each atlas path once
 * so the render loop only does a map lookup and reuses the existing render type.</p>
 */
public final class ParticleTextures {
    private static final String NAMESPACE = "kuruma_features_client";
    private static final String ROOT = "textures/particles/";
    private static final Map<String, Identifier> CACHE = new HashMap<>();

    private ParticleTextures() {
    }

    /**
     * Resolves the texture for one particle mode.
     *
     * @param mode  particle mode
     * @param glyph random Glyph/Things file name, or {@code null}
     * @return cached texture identifier
     */
    public static Identifier texture(ParticleMode mode, String glyph) {
        String path;
        if (mode == ParticleMode.GLYPH) {
            path = "glyph/" + glyph;
        } else if (mode == ParticleMode.THINGS) {
            path = "glyph_alt/" + glyph;
        } else {
            path = mode.textureFile();
        }
        Identifier cached = CACHE.get(path);
        if (cached == null) {
            cached = Identifier.fromNamespaceAndPath(NAMESPACE, ROOT + path);
            CACHE.put(path, cached);
        }
        return cached;
    }
}
