package dev.kuruma.api.hud;

/**
 * Readings about the game and the player's connection, one per line: a label and its value.
 * The lines are built on the client tick, in the order the feature lists them.
 */
public interface MetricsView extends HudView {

    /** How many lines there are. */
    int size();

    /** The name of the reading on line {@code index}, such as "FPS". */
    String label(int index);

    /** The value on line {@code index}, with its unit. */
    String value(int index);

    /** The colour of the value on line {@code index}, ARGB, or 0 for the layout's own text colour. */
    int tint(int index);

    @Override
    default boolean hasContent() {
        return size() > 0;
    }
}
