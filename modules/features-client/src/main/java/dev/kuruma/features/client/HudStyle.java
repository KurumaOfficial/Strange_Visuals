package dev.kuruma.features.client;

/**
 * Visual constants shared by the default HUD panels.
 *
 * <p>One place for the colour, radius and softness while there is no HUD theme yet; the theme will
 * take over these values, and every panel will read them from there instead of from this class.
 */
final class HudStyle {

    static final int BACKGROUND = 0xB4000000;
    static final int TEXT = 0xFFFFFFFF;
    static final float SOFTNESS = 0.5f;
    static final int RADIUS = 3;

    private HudStyle() {
    }
}
