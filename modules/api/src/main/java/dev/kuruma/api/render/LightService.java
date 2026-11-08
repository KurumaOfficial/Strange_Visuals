package dev.kuruma.api.render;

/**
 * Lightmap-color bridge shared between the Light feature and the render hooks.
 *
 * <p>The feature publishes its enabled state and resolved ARGB color; the hooks mixin replaces
 * both vanilla lightmap color vectors. Values are plain volatiles so the render thread never
 * blocks.</p>
 */
public interface LightService {
    /**
     * Publishes the current light-color state.
     *
     * @param active whether the feature is enabled
     * @param color  light ARGB color
     */
    void apply(boolean active, int color);

    /**
     * Restores the vanilla light colors.
     */
    void reset();

    boolean active();

    int color();

    /**
     * Returns the red component in {@code [0, 1]}.
     *
     * @return red component
     */
    default float red() {
        return ((color() >>> 16) & 0xFF) / 255.0f;
    }

    /**
     * Returns the green component in {@code [0, 1]}.
     *
     * @return green component
     */
    default float green() {
        return ((color() >>> 8) & 0xFF) / 255.0f;
    }

    /**
     * Returns the blue component in {@code [0, 1]}.
     *
     * @return blue component
     */
    default float blue() {
        return (color() & 0xFF) / 255.0f;
    }
}
