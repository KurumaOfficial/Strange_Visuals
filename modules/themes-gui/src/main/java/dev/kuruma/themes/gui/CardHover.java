package dev.kuruma.themes.gui;

/**
 * Shared Soup panel hover scale.
 *
 * <p>Soup draws module and Home panels at {@code 0.95} while idle and eases them to {@code 1.0}
 * over roughly 200 ms on hover. Keeping the progress here gives cards, Friends and Configs the same
 * deterministic resting state and hover feel.</p>
 */
final class CardHover {
    static final float IDLE_SCALE = 0.95f;
    private static final float RATE = 14.0f;
    private static final float SNAP = 0.002f;

    private float progress;

    /**
     * Advances the hover animation.
     *
     * @param hovered      whether the panel is under the cursor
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
        return IDLE_SCALE + (1.0f - IDLE_SCALE) * progress;
    }
}
