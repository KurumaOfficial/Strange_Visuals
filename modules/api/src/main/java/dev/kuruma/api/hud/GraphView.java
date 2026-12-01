package dev.kuruma.api.hud;

/**
 * A line graph of the last readings of one number, oldest first: frames per second, ping or speed.
 * The levels are built on the client tick, so a frame only reads them.
 */
public interface GraphView extends HudView {

    /** How many readings there are, at most {@link #capacity()}. */
    int count();

    /** The most readings the graph holds; its width is that many columns. */
    int capacity();

    /** Reading {@code index} (0 is the oldest) between 0 (the lowest of the window) and 1 (the highest). */
    float level(int index);

    /** What is drawn, such as "FPS". */
    String label();

    /** The latest reading with its unit, such as "143". */
    String value();

    /** Height of the plot in GUI pixels. */
    int plotHeight();

    @Override
    default boolean hasContent() {
        return count() > 1;
    }
}
