package dev.kuruma.features.client.particles;

import net.minecraft.resources.Identifier;

import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/**
 * Resolves and caches world-particle texture identifiers.
 *
 * <p>Glyph/Things particles pick a random file name at spawn. Building the full identifier on every
 * render frame allocated a string and an {@link Identifier}; this cache resolves each atlas path once
 * and keys glyphs by the already-stored file name, so the render loop does not build a new string.</p>
 */
public final class ParticleTextures {
    private static final String NAMESPACE = "kuruma_features_client";
    private static final String ROOT = "textures/particles/";
    private static final Map<String, Identifier> GLYPHS = new HashMap<>();
    private static final Map<String, Identifier> THINGS = new HashMap<>();
    private static final Map<ParticleMode, Identifier> MODES = new EnumMap<>(ParticleMode.class);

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
        if (mode == ParticleMode.GLYPH) {
            return cached(GLYPHS, glyph, "glyph");
        }
        if (mode == ParticleMode.THINGS) {
            return cached(THINGS, glyph, "glyph_alt");
        }
        Identifier cached = MODES.get(mode);
        if (cached == null) {
            cached = Identifier.fromNamespaceAndPath(NAMESPACE, ROOT + mode.textureFile());
            MODES.put(mode, cached);
        }
        return cached;
    }

    private static Identifier cached(
        Map<String, Identifier> cache,
        String key,
        String folder
    ) {
        Identifier cached = cache.get(key);
        if (cached == null) {
            cached = Identifier.fromNamespaceAndPath(
                NAMESPACE,
                ROOT + folder + "/" + key
            );
            cache.put(key, cached);
        }
        return cached;
    }
}
