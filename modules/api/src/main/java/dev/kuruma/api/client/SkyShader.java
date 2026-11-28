package dev.kuruma.api.client;

/**
 * A procedural sky painted over vanilla's sky disc (SkyColor). The sun, the moon, the stars and
 * the world are drawn over it afterwards. Render thread.
 */
public interface SkyShader {

    /** The sky to paint, an index the render module knows. */
    int mode();

    /** Called once for each frame the sky disc is drawn: the animation time to paint this frame with. */
    float advance();
}
