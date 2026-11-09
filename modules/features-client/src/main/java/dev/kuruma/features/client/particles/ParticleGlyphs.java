package dev.kuruma.features.client.particles;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Ported Soup glyph texture names used by the {@code Glyph} and {@code Things} modes.
 *
 * <p>The {@code Things} assets were renamed from Soup's {@code holo*} files to Kuruma's
 * {@code logo*} names; the table below always matches the files packaged under
 * {@code assets/kuruma_features_client/textures/particles/}.</p>
 */
public final class ParticleGlyphs {
    private static final String[] GLYPH = {
        "abs.png", "arrow.png", "arrow_line.png", "circle.png", "cross.png",
        "inf.png", "line.png", "quad.png", "star.png", "triangle.png", "zigzag.png"
    };
    private static final String[] THINGS = {
        "abs.png", "arrow.png", "arrow_line.png", "blink_outline.png", "circle.png",
        "cross.png", "flower.png", "inf.png", "line.png", "logo.png", "logo_2.png",
        "quad.png", "triangle.png", "zigzag.png"
    };
    private static final List<String> GLYPH_NAMES = List.of(GLYPH);
    private static final List<String> THING_NAMES = List.of(THINGS);

    private ParticleGlyphs() {
    }

    /**
     * Returns a random Glyph texture name.
     *
     * @param random thread-local random source
     * @return texture file name
     */
    public static String randomGlyph(ThreadLocalRandom random) {
        return GLYPH[random.nextInt(GLYPH.length)];
    }

    /**
     * Returns a random Things texture name.
     *
     * @param random thread-local random source
     * @return texture file name
     */
    public static String randomThing(ThreadLocalRandom random) {
        return THINGS[random.nextInt(THINGS.length)];
    }

    /**
     * Returns the immutable Glyph texture names.
     *
     * @return 11 texture file names
     */
    public static List<String> glyphNames() {
        return GLYPH_NAMES;
    }

    /**
     * Returns the immutable Things texture names.
     *
     * @return 14 texture file names
     */
    public static List<String> thingNames() {
        return THING_NAMES;
    }
}
