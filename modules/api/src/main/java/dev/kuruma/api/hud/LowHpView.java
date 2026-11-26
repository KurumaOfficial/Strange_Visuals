package dev.kuruma.api.hud;

/**
 * The warning shown while the player's health is low: a heart that beats faster the lower it gets,
 * the health left beside it, and the screen's edges tinted from amber to red.
 *
 * <p>The beat runs in the frame: call {@link #frame} once per frame before reading the rest.
 */
public interface LowHpView extends HudView {

    /** Where the heart sits. */
    enum Placement { ABOVE_HOTBAR, UNDER_CROSSHAIR, BOTTOM_RIGHT }

    /** Colour of the warning at no severity: amber. */
    int MILD = 0xFFFFB040;
    /** Colour of the warning at full severity: red. */
    int SEVERE = 0xFFFF3838;

    /** Advances the beat and the appear animation to {@code nowNanos}; call once per frame. */
    void frame(long nowNanos);

    Placement placement();

    /** Whether the heart and the number are shown. */
    boolean heart();

    /** Whether the screen's edges are tinted. */
    boolean edges();

    /** How strong the edge tint is at its peak, 0..1. */
    float edgeStrength();

    /** How far the warning has appeared, 0..1. */
    float appear();

    /** The beat now, 0..1, a hit flashing it to 1. */
    float beat();

    /** How far below the threshold the health is, 0 at the threshold to 1 at none. */
    float severity();

    /** Health with absorption as text: whole, or with one decimal when it is not. */
    CharSequence health();

    /**
     * Rows of hearts above the first, 0..4: the vanilla health bar grows by one row of 10 units for
     * every 20 points of health and absorption, and the heart above the hotbar sits above them.
     */
    int extraHeartRows();

    /** The warning colour at {@code severity}: amber to red, channel by channel, as the reference blends. */
    static int color(float severity) {
        float t = Math.max(0, Math.min(1, severity));
        int red = (int) ((MILD >> 16 & 0xFF) + ((SEVERE >> 16 & 0xFF) - (MILD >> 16 & 0xFF)) * t);
        int green = (int) ((MILD >> 8 & 0xFF) + ((SEVERE >> 8 & 0xFF) - (MILD >> 8 & 0xFF)) * t);
        int blue = (int) ((MILD & 0xFF) + ((SEVERE & 0xFF) - (MILD & 0xFF)) * t);
        return 0xFF000000 | red << 16 | green << 8 | blue;
    }
}
