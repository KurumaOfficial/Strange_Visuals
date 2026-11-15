package dev.kuruma.api.client;

/**
 * The light the client shows: its colour and its strength.
 *
 * <p>Both live in one contract because both end up in the same environment-attribute layer of the
 * level; splitting them would mean building the layer twice. Vanilla values are the defaults, so an
 * untouched contract adds nothing to the frame.
 */
public interface LightOverride {

    boolean customColor();

    /** ARGB colour of the sky light. */
    int color();

    /** Multiplier of the sky light: 1.0 is vanilla. */
    float factor();

    void set(boolean customColor, int color, float factor);
}
