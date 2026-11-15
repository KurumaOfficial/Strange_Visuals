package dev.kuruma.api.client;

/**
 * Colour of the distance fog, as the client should draw it.
 *
 * <p>The feature writes, the render hook reads. Only the colour is overridden: distances, shape and
 * density stay vanilla's, so an inactive tint changes nothing at all.
 *
 * <p>Client thread only, no allocation on read.
 */
public interface FogTint {

    /** Whether the custom colour applies. */
    boolean isActive();

    /** ARGB colour of the fog. */
    int color();

    /** Sets both values at once, so the hook never sees a half-applied state. */
    void set(boolean active, int color);
}
