package dev.kuruma.api.client;

/**
 * The colour of the sky light the client shows.
 *
 * <p>Vanilla values are the defaults, so an untouched contract adds nothing to the level.
 */
public interface LightOverride {

    boolean customColor();

    /** ARGB colour of the sky light. */
    int color();

    void set(boolean customColor, int color);
}
