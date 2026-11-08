package dev.kuruma.api.render;

/**
 * Terrain-fog bridge shared between the Fog feature and the render hooks.
 *
 * <p>The feature publishes its current settings; the hooks mixin reads them while building the
 * vanilla fog uniform. Values are plain volatiles so the render thread never blocks.</p>
 */
public interface FogService {
    /**
     * Publishes the current fog state.
     *
     * @param active   whether the feature is enabled
     * @param distance fog end distance in blocks
     * @param color    fog ARGB color
     */
    void apply(boolean active, float distance, int color);

    /**
     * Restores vanilla fog.
     */
    void reset();

    boolean active();

    float distance();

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

    /**
     * Returns the alpha component in {@code [0, 1]}.
     *
     * @return alpha component
     */
    default float alpha() {
        return ((color() >>> 24) & 0xFF) / 255.0f;
    }
}
