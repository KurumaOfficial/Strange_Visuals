package dev.kuruma.api.hud;

/**
 * Where an element is and how big, in GUI units, plus how far it has appeared.
 *
 * <p>The core owns one box per element and reuses it every frame. A renderer writes the size in
 * {@link HudRenderer#measure} and reads everything in {@link HudRenderer#draw}.
 */
public final class HudBox {

    private float x;
    private float y;
    private float width;
    private float height;
    private float opacity = 1.0f;
    private boolean pinned;
    private float pinnedX;
    private float pinnedY;
    private boolean growsLeft;
    private boolean pinnedXOnly;

    public float x() {
        return x;
    }

    public float y() {
        return y;
    }

    public float width() {
        return width;
    }

    public float height() {
        return height;
    }

    /** From 0 (hidden) to 1 (fully shown): the appear animation, to multiply every colour with. */
    public float opacity() {
        return opacity;
    }

    /** Sets the size; called by renderers while measuring. */
    public void size(float width, float height) {
        this.width = Math.max(0, width);
        this.height = Math.max(0, height);
    }

    /** Sets the position; called by the core. */
    public void position(float x, float y) {
        this.x = x;
        this.y = y;
    }

    /** Sets the appear progress; called by the core. */
    /**
     * Places the element where the renderer decides instead of where the user put it, for this
     * frame; a pinned element cannot be dragged. Call it from {@code measure}.
     */
    public void pin(float x, float y) {
        pinned = true;
        pinnedX = x;
        pinnedY = y;
    }

    /**
     * Places the element horizontally where the renderer decides; the user still moves it up and
     * down. Call it from {@code measure}.
     */
    public void pinX(float x) {
        pinnedXOnly = true;
        pinnedX = x;
    }

    public boolean pinnedX() {
        return pinnedXOnly;
    }

    public boolean pinned() {
        return pinned;
    }

    public float pinnedLeft() {
        return pinnedX;
    }

    public float pinnedY() {
        return pinnedY;
    }

    /**
     * Asks that an element on the right half of the screen keep its right edge when its width
     * changes, so it grows to the left. Call it from {@code measure}.
     */
    public void growLeftOnRightHalf() {
        growsLeft = true;
    }

    public boolean growsLeft() {
        return growsLeft;
    }

    /** Clears the per-frame requests; the host calls it before every {@code measure}. */
    public void resetRequests() {
        pinned = false;
        pinnedXOnly = false;
        growsLeft = false;
    }

    public void opacity(float opacity) {
        this.opacity = Math.max(0, Math.min(1, opacity));
    }
}
