package dev.kuruma.api.hud;

/**
 * The crosshair drawn in place of vanilla's: a cross, a blob that stretches over entities and
 * squashes on a hit, or a ring filling with the attack strength; or one of style 2's custom
 * crosshair shapes - lines, a dot, a circle, brackets - that light up over a target, before a
 * critical hit and on a hit. It shows where vanilla's would.
 */
public interface CrossHairView extends HudView {

    /** The first three are style 1's, then style 2', then the sixth style's plain cross. */
    enum Style {
        CROSS, BLOB, RING, LINES, DOT, CIRCLE, BRACKETS, STYLE6;

        /** Whether this is one of style 2's shapes, drawn by {@link #shape()}. */
        public boolean style2() {
            return ordinal() >= LINES.ordinal() && this != STYLE6;
        }
    }

    /**
     * The sixth style's cross, in that style's units of two framebuffer pixels: arm length,
     * thickness and gap from the centre; a black rim half a unit wide, a 2x2 centre dot, red
     * (255, 64, 64) over a living entity when {@code targetColor}, arms spreading by up to 8 while the
     * attack recharges when {@code dynamic}; and its colour.
     */
    record PlainCross(float length, float thickness, float gap, boolean outline, boolean dot, boolean targetColor,
                      boolean dynamic, int color) {
    }

    /** The sixth style's cross; read only for {@link Style#STYLE6}. */
    PlainCross plainCross();

    /**
     * The ninth style's hit marker, drawn over whichever crosshair is chosen: four diagonal ticks that
     * fly outward and fade for {@code seconds} after a landed attack. The sizes are in GUI pixels.
     */
    record HitMarker(boolean enabled, float size, float gap, int thickness, float seconds, int color) {
    }

    /** The ninth style's hit marker as set; off unless the user turned it on. */
    default HitMarker hitMarker9() {
        return new HitMarker(false, 6, 3, 1, 0.5f, 0xFFFF5050);
    }

    /** Whether the entity under the crosshair is a living one, whatever its state. */
    boolean overLivingEntity();

    /**
     * A style 2 shape as set: its size (line or bracket length, dot size, circle radius),
     * line thickness, gap from the centre, centre dot, and whether it spreads while the attack
     * recharges; then the opacity (0-255), black rim, the target and hit highlights and the colours.
     */
    record Shape(float size, float thickness, float gap, boolean dot, boolean dynamic, int opacity, boolean outline,
                 boolean targetHighlight, boolean hitMarker, int color, int targetColor, int critColor, int hitColor) {
    }

    /** The style 2 shape's values; read only when {@link Style#style2()}. */
    Shape shape();

    /** Whether the crosshair is over a living entity other than the player. */
    boolean onLivingTarget();

    /** Whether an attack now would be a critical hit on the entity under the crosshair. */
    boolean critReady();

    /** The attack strength as the style 2 shapes read it, at half a tick, 0..1. */
    float attackCharge();

    /** When the player's attack last landed, by {@link System#currentTimeMillis()}; 0 before any. */
    long lastHit();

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
