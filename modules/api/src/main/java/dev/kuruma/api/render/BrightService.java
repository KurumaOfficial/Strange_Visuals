package dev.kuruma.api.render;

/**
 * Lightmap-brightness bridge shared between the Bright feature and the render hooks.
 *
 * <p>The feature publishes its enabled state and slider value; the hooks mixin raises the vanilla
 * gamma used while rebuilding the lightmap. Values are plain volatiles so the render thread never
 * blocks.</p>
 */
public interface BrightService {
    /**
     * Publishes the current brightness state.
     *
     * @param active     whether the feature is enabled
     * @param brightness slider value in {@code [0, 1]}
     */
    void apply(boolean active, float brightness);

    /**
     * Restores the vanilla gamma.
     */
    void reset();

    boolean active();

    float brightness();
}
