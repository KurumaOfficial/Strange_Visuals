package dev.kuruma.api.client;

/**
 * A procedural sky (SkyColor). The sixth style's skies are painted over vanilla's sky disc; the
 * sun, the moon, the stars and the world are drawn over them afterwards. The seventh style's skies
 * take the place of vanilla's whole sky pass and paint their own sun, moon and stars (ADR-0211).
 * Render thread.
 */
public interface SkyShader {

    /** The sky to paint, an index the render module knows within its style's skies; unused while {@link #style8()} is set. */
    int mode();

    /**
     * The eighth style's sky, when it is the one to paint (ADR-0216): one of its eleven looks with
     * its own stars, pattern size, opacity and two colours. The sun, the moon and the stars of
     * vanilla stay, but its sunrise glow and the dark disc below the horizon are not drawn.
     * {@code null} paints the sixth or the seventh style's sky.
     */
    default Style8 style8() {
        return null;
    }

    /**
     * The eighth style's sky as painted.
     *
     * @param look 0 to 10, the shader's own numbering
     * @param opacity how much of the sky below it shows through: 0 to 1, 1 covers it
     * @param stars how many of the sky's stars show, 0 to 1
     * @param scale the size of the pattern, 0.05 and up
     * @param rgb the chosen colour, {@code 0xRRGGBB}; the sky keeps it at least 45 % bright and derives
     *            a second one beside it on the colour wheel
     */
    record Style8(int look, float opacity, float stars, float scale, int rgb) {
    }

    /** Called once for each frame the sky is painted: the animation time to paint this frame with. */
    float advance();

    /** Whether this is one of the seventh style's skies, painted instead of vanilla's whole sky pass. */
    boolean replacesSky();

    /**
     * How strongly the fog colour covers the seventh style's skies near the horizon while a fog is
     * set, 0 to 1.
     */
    float fogStrength();
}
