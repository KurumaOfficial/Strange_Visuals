package dev.kuruma.features.client;

/**
 * The magnified interface of the seventh style's zoom (ADR-0453).
 *
 * <p>Holding the zoom key with Control and Shift in an open screen magnifies the interface about the mouse: the factor
 * starts at 2, the wheel moves it by a fifth of itself a notch between 1 and 5, and it follows its target by an
 * exponential approach of rate 18 a second; the fixed point follows the mouse at rate 14.5 a second, so the picture
 * drifts with the hand. Letting the key go sends the target back to 1. Once the key is down the modifiers may be let
 * go. The numbers are the reference's; the state is plain numbers and nothing here allocates.
 */
final class Style7GuiZoomMotion {

    static final float MIN_SCALE = 1.0f;
    static final float MAX_SCALE = 5.0f;
    /** The factor a press starts at. */
    static final float START_SCALE = 2.0f;
    /** The factor's approach rate, a second. */
    static final double SCALE_RATE = 18.0;
    /** The fixed point's approach rate, a second. */
    static final double PIVOT_RATE = 14.5;
    /** The share of itself the factor changes by a wheel notch. */
    static final float NOTCH = 0.2f;
    private static final double LONGEST_FRAME = 0.1;
    /** Within this of its target a value is the target. */
    private static final float SNAP = 0.005f;

    private float target = MIN_SCALE;
    private float scale = MIN_SCALE;
    private float pivotX;
    private float pivotY;
    private boolean zooming;
    private long lastFrame;

    /**
     * One frame.
     *
     * @param held whether the key is down with the modifiers, or without them if the zoom is already going
     * @param mouseX the mouse in GUI-scaled pixels, as drawn (not mapped)
     */
    void frame(long nanos, boolean held, float mouseX, float mouseY) {
        double elapsed = lastFrame == 0L ? 0.0 : Math.clamp((nanos - lastFrame) / 1.0e9, 0.0, LONGEST_FRAME);
        lastFrame = nanos;
        if (held != zooming) {
            if (held) {
                // A press starts about the cursor: what is under it stays under it.
                pivotX = mouseX;
                pivotY = mouseY;
            }
            zooming = held;
            target = held ? START_SCALE : MIN_SCALE;
        }
        scale = approach(scale, target, elapsed, SCALE_RATE);
        if (scale != MIN_SCALE || zooming) {
            pivotX = approach(pivotX, mouseX, elapsed, PIVOT_RATE);
            pivotY = approach(pivotY, mouseY, elapsed, PIVOT_RATE);
        }
    }

    /** One frame's move of {@code value} towards {@code goal}. */
    static float approach(float value, float goal, double elapsed, double rate) {
        float next = value + (float) ((goal - value) * (1.0 - Math.exp(-elapsed * rate)));
        return Math.abs(goal - next) < SNAP ? goal : next;
    }

    /** The target after a wheel turn of {@code notches} (up positive). */
    static float scrolled(float target, double notches) {
        return Math.clamp(target + (float) (notches * NOTCH * target), MIN_SCALE, MAX_SCALE);
    }

    /** Takes a wheel turn while zooming; whether it was taken. */
    boolean scroll(double notches) {
        if (!zooming) {
            return false;
        }
        target = scrolled(target, notches);
        return true;
    }

    /** Puts everything back at rest; the next press starts anew. */
    void reset() {
        target = MIN_SCALE;
        scale = MIN_SCALE;
        zooming = false;
        lastFrame = 0L;
    }

    boolean zooming() {
        return zooming;
    }

    /** Whether the interface is drawn magnified this frame. */
    boolean active() {
        return scale != MIN_SCALE;
    }

    float scale() {
        return scale;
    }

    float pivotX() {
        return pivotX;
    }

    float pivotY() {
        return pivotY;
    }

    /** The point of the unmagnified interface that lies under screen position {@code v}, along one axis. */
    static float unmap(float v, float pivot, float scale) {
        return pivot + (v - pivot) / scale;
    }
}
