package dev.kuruma.features.hud;

import net.minecraft.resources.Identifier;

/**
 * Shared TargetHud/Trinket particle atlas identifiers.
 *
 * <p>Both HUDs consume the same particle folder, Glyph pool and Things pool. Keeping the paths and
 * name tables here prevents the two renderers from drifting apart and makes the additive/trail
 * asset split explicit.</p>
 */
public final class HudParticleTextures {
    /** Particle atlas directory inside {@code kuruma_features_hud}. */
    public static final String PATH = "textures/hud/targethud/particles/";

    /** Additive Bloom particle mask. */
    public static final Identifier BLOOM = texture("bloom.png");

    /** Small additive mask used by Cube/Pyramid geometric glow. */
    public static final Identifier BLOOM_SMALL = texture("bloom_small.png");

    /** Opaque grayscale mask for the screen-blended Trinket trail. */
    public static final Identifier TRAIL = texture("trail.png");

    private static final String[] GLYPH_NAMES = {
        "abs", "arrow", "arrow_line", "circle", "cross", "inf", "line", "quad", "star",
        "triangle", "zigzag"
    };

    private static final String[] GLYPH_ALT_NAMES = {
        "abs", "arrow", "arrow_line", "blink_outline", "circle", "cross", "flower", "inf",
        "line", "quad", "logo", "logo_2", "triangle", "zigzag"
    };

    /** Random Glyph variants. */
    public static final Identifier[] GLYPHS = textures("glyph", GLYPH_NAMES);

    /** Random Things variants. */
    public static final Identifier[] GLYPH_ALTS = textures("glyph_alt", GLYPH_ALT_NAMES);

    private HudParticleTextures() {
    }

    /**
     * Resolves one file inside the shared particle folder.
     *
     * @param fileName PNG file name
     * @return particle texture identifier
     */
    public static Identifier texture(String fileName) {
        return Identifier.fromNamespaceAndPath("kuruma_features_hud", PATH + fileName);
    }

    /**
     * Resolves every file in a particle subfolder.
     *
     * @param folder subfolder name
     * @param names  PNG names without extension
     * @return texture identifiers in input order
     */
    public static Identifier[] textures(String folder, String[] names) {
        Identifier[] textures = new Identifier[names.length];
        for (int index = 0; index < names.length; index++) {
            textures[index] = texture(folder + "/" + names[index] + ".png");
        }
        return textures;
    }
}
