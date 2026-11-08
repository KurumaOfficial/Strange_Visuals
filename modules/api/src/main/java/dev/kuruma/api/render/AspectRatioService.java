package dev.kuruma.api.render;

/**
 * Projection-aspect bridge shared between the AspectRatio feature and the render hooks.
 *
 * <p>The feature publishes its current enabled state and ratio; the hooks mixin rebuilds the
 * vanilla perspective projection with that ratio. Values are plain volatiles so the render thread
 * never blocks.</p>
 */
public interface AspectRatioService {
    /**
     * Publishes the current aspect-ratio state.
     *
     * @param active whether the feature is enabled
     * @param ratio  projection aspect ratio
     */
    void apply(boolean active, float ratio);

    /**
     * Restores the vanilla window aspect.
     */
    void reset();

    boolean active();

    float ratio();
}
