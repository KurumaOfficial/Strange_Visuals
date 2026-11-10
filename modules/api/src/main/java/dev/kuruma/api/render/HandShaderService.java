package dev.kuruma.api.render;

/**
 * First-person hand post-effect bridge shared between the HandsShader feature and the hand hook.
 *
 * <p>The feature owns the GPU resources and settings; the item-in-hand hook only brackets the
 * vanilla hand submission with these calls. Implementations must be safe to call on the render
 * thread even when the feature is disabled.</p>
 */
public interface HandShaderService {
    /**
     * Returns whether the feature is enabled.
     *
     * @return {@code true} while the hand effect is active
     */
    boolean active();

    /**
     * Prepares the frame before the first-person hand geometry is submitted.
     *
     * <p>When the selected glass configuration hides the hand texture, this redirects the hand
     * colour output away from the main target while keeping its depth, so the post-effect can
     * reconstruct the hand silhouette from depth.</p>
     */
    void beforeHands();

    /**
     * Restores the frame state after the hand geometry was submitted and runs the effect pass.
     */
    void afterHands();

    /**
     * Releases GPU resources. Must be called on the render thread.
     */
    void close();
}
