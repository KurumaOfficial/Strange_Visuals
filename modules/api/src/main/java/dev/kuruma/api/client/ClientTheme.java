package dev.kuruma.api.client;

/**
 * The theme colours shared by features and styles.
 *
 * <p>SOUP calls the accent its client colour: features fall back to it (fog, light) and styles
 * paint highlights with it. With several client colours the accent moves between them over time;
 * {@link #accent(int)} gives the colour at a phase offset, so neighbouring parts of one element
 * can show different points of the same cycle.
 */
public interface ClientTheme {

    /** The accent colour now, ARGB. */
    default int accent() {
        return accent(0);
    }

    /**
     * The accent at a phase offset, ARGB. The offset is in the cycle's units: a quarter of a turn
     * of the two-colour fade is 90.
     */
    int accent(int offset);

    /** The colours of panels, text and outlines. */
    Palette palette();
}
