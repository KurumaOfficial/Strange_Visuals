package dev.kuruma.api.client;

/**
 * A procedural sky (SkyColor). The sixth style's skies are painted over vanilla's sky disc; the
 * sun, the moon, the stars and the world are drawn over them afterwards. The seventh style's skies
 * take the place of vanilla's whole sky pass and paint their own sun, moon and stars (ADR-0211).
 * Render thread.
 */
public interface SkyShader {

    /** The sky to paint, an index the render module knows within its style's skies. */
    int mode();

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
