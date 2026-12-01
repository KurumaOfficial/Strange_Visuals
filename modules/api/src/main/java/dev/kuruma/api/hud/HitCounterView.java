package dev.kuruma.api.hud;

/**
 * A streak of hits in a row on one target: "×N" from the second hit, with a bar of the time left
 * before the streak lapses. A missed swing can break it, and a broken streak fades out in red.
 *
 * <p>The animations run in the frame: call {@link #frame} once per frame before reading the rest.
 */
public interface HitCounterView extends HudView, Style6Scalable {

    /** Where the counter sits. */
    enum Placement { UNDER_CROSSHAIR, ABOVE_HOTBAR }

    /** Colour of the "×" sign. */
    int SIGN = 0xFF9696AA;
    /** Colour of a streak a miss broke, as it fades. */
    int BROKEN = 0xFFFF4646;

    /** Advances the animations to {@code nowMillis}; call once per frame. */
    void frame(long nowMillis);

    Placement placement();

    /** How far the counter has appeared, 0..1. */
    float appear();

    /** The number shown: the streak, kept while it fades out. */
    int count();

    /** The bump of the number on a hit, 1 just after it to 0. */
    float pop();

    /** Time left before the streak lapses, 1 just after a hit to 0. */
    float window();

    /** Whether the streak ended on a missed swing; it fades in {@link #BROKEN}. */
    boolean broken();

    /** Colour of the number and the bar while the streak runs, ARGB. */
    int color();
}
