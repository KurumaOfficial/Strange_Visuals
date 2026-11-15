package dev.kuruma.api.client;

/**
 * The theme colours shared by features and styles.
 *
 * <p>SOUP calls the accent its client colour: features fall back to it (fog, light) and styles
 * paint highlights with it.
 */
public interface ClientTheme {

    /** The accent colour, ARGB. */
    int accent();
}
