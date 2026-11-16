package dev.kuruma.api.hud;

/**
 * The crosshair drawn in place of vanilla's: a cross, a blob that stretches over entities and
 * squashes on a hit, or a ring filling with the attack strength. It shows where vanilla's would.
 */
public interface CrossHairView extends HudView {

    enum Style { CROSS, BLOB, RING }

    /** The blob's growth curve as the attack recharges, in the reference's order. */
    enum Curve { EASE_OUT, SPRING, DECELERATE, FAST, SMOOTH, BALANCED, ELASTIC, BOUNCE }

    enum ColorMode { SYNC, CUSTOM }

    /** Custom colours flowing round, or the first one only. */
    enum ColorFlow { WAVE, STATIC }

    Style style();

    Curve curve();

    float crossWidth();

    float crossHeight();

    float blobSize();

    float blobThickness();

    float outlineThickness();

    float attackSizeMultiplier();

    float entityWidthMultiplier();

    float entityHeightMultiplier();

    float hitStretchMultiplier();

    float colorSpeed();

    float hitSpeed();

    boolean fill();

    float fillMaxAlpha();

    float ringSize();

    float ringThickness();

    float ringRoundness();

    /** How far the cross arms spread while the attack recharges. */
    int attackIndent();

    int indent();

    boolean dynamic();

    boolean dynamicInvert();

    int dynamicRange();

    float dynamicSpeed();

    float dynamicBackSpeed();

    boolean invertColor();

    ColorMode colorMode();

    /** The custom colours in use, one to four; empty in the synced mode. */
    int[] customColors();

    ColorFlow colorFlow();

    int targetColor();

    /** Whether vanilla would draw its crosshair now. */
    boolean shown();

    /** Whether the crosshair is over an entity. */
    boolean onEntity();

    /** The attack strength 0..1 at this frame. */
    float attackStrength();

    /** The view's yaw and pitch at this frame, degrees. */
    float yaw();

    float pitch();

    @Override
    default boolean hasContent() {
        return shown();
    }
}
