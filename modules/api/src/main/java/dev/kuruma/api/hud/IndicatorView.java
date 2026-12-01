package dev.kuruma.api.hud;

/**
 * Timers of the player's own status effects as short lines with a bar under each: the name, the
 * time left and how much of the effect's first length remains. Built on the client tick.
 */
public interface IndicatorView extends HudView {

    /** How many lines there are. */
    int size();

    /** The effect's name on line {@code index}. */
    String label(int index);

    /** The time left on line {@code index}, such as "0:42". */
    String value(int index);

    /** The share of the effect left on line {@code index}, 0..1. */
    float progress(int index);

    /** The effect's colour on line {@code index}, ARGB. */
    int tint(int index);

    @Override
    default boolean hasContent() {
        return size() > 0;
    }
}
