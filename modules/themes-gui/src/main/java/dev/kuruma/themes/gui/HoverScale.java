package dev.kuruma.themes.gui;

/**
 * Shared Soup hover scale animation.
 *
 * <p>Soup uses the same 200 ms ease for module cards, Home panels and the header buttons, but with
 * different endpoints: cards and panels rest at {@code 0.95} and grow to {@code 1.0}, while the Home
 * and Search buttons rest at {@code 1.0} and pop to {@code 1.15}. Keeping the progress here gives all
 * of them one deterministic resting state and the same hover feel.</p>
 */
final class HoverScale {
    private static final float RATE = 14.0f;
    private static final float SNAP = 0.002f;

    private final float idleScale;
    private final float hoveredScale;
    private float progress;

    /**
     * Creates a scale animation.
     *
     * @param idleScale    scale while the pointer is away
     * @param hoveredScale scale while the pointer is over the component
     */
    HoverScale(float idleScale, float hoveredScale) {
        this.idleScale = idleScale;
        this.hoveredScale = hoveredScale;
    }

    /**
     * Advances the hover animation.
     *
     * @param hovered      whether the component is under the cursor
     * @param frameSeconds frame duration in seconds
     * @return scale for the current frame
     */
    float update(boolean hovered, float frameSeconds) {
        float target = hovered ? 1.0f : 0.0f;
        if (progress == target) {
            return scale();
        }
        float step = Math.min(1.0f, Math.max(0.0f, frameSeconds) * RATE);
        progress += (target - progress) * step;
        if (Math.abs(target - progress) <= SNAP) {
            progress = target;
        }
        return scale();
    }

    private float scale() {
        return idleScale + (hoveredScale - idleScale) * progress;
    }
}
