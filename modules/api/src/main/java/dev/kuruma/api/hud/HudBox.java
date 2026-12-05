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
    private float scale = 1.0f;
    private boolean pinned;
    private float pinnedX;
    private float pinnedY;
    private boolean growsLeft;
    private boolean fitsHorizontally;
    private boolean scalesAboutCentre;
    private boolean pinnedXOnly;
    private boolean pinnedYOnly;
    private boolean startsAt;
    private float startX;
    private float startY;
    private boolean editing;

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

    /** How far the host scales the element about its top left corner this frame ({@link HudStyle#elementScale}). */
    public float scale() {
        return scale;
    }

    /** The width the element takes on screen: {@link #width} times {@link #scale}. */
    public float drawnWidth() {
        return width * scale;
    }

    /** The height the element takes on screen: {@link #height} times {@link #scale}. */
    public float drawnHeight() {
        return height * scale;
    }

    /** Sets the scale; called by the core before measuring. */
    public void scale(float scale) {
        this.scale = scale > 0 ? scale : 1.0f;
    }

    /** From 0 (hidden) to 1 (fully shown): the appear animation, to multiply every colour with. */
    public float opacity() {
        return opacity;
    }

    /**
     * Whether the HUD layout is being edited this frame. A style that shows sample content for an
     * empty element, as the style 2 HUD does, shows it only then.
     */
    public boolean editing() {
        return editing;
    }

    /** Sets whether the layout is being edited; called by the core before measuring. */
    public void editing(boolean editing) {
        this.editing = editing;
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

    /**
     * Places the element vertically where the renderer decides; the user still moves it left and
     * right. Call it from {@code measure}.
     */
    public void pinY(float y) {
        pinnedYOnly = true;
        pinnedY = y;
    }

    /**
     * Places the element where the renderer decides for as long as the user has not moved it from its
     * first place ({@link HudElementType#defaultX}, {@link HudElementType#defaultY}); once moved, the user's
     * place counts, and sending the element back to its first place brings this one back. Unlike
     * {@link #pin} the element can be dragged. Call it from {@code measure}.
     */
    public void startAt(float x, float y) {
        startsAt = true;
        startX = x;
        startY = y;
    }

    /** Whether the renderer asked for a first place this frame ({@link #startAt}). */
    public boolean startsAt() {
        return startsAt;
    }

    /** The left edge asked for by {@link #startAt}. */
    public float startLeft() {
        return startX;
    }

    /** The top edge asked for by {@link #startAt}. */
    public float startTop() {
        return startY;
    }

    /** Whether only the vertical place is the renderer's this frame ({@link #pinY}); the horizontal is the user's. */
    public boolean pinnedYOnly() {
        return pinnedYOnly;
    }

    /**
     * Whether only the horizontal place is the renderer's this frame ({@link #pinX}); the vertical is the user's. Not
     * the pinned x value, which is {@link #pinnedLeft()}.
     */
    public boolean pinnedX() {
        return pinnedXOnly;
    }

    /** Whether the whole place is the renderer's this frame ({@link #pin}). */
    public boolean pinned() {
        return pinned;
    }

    /** The left edge the renderer decided, for {@link #pin} and {@link #pinX}. */
    public float pinnedLeft() {
        return pinnedX;
    }

    /** The top edge the renderer decided, for {@link #pin} and {@link #pinY}. Not the flag, which is {@link #pinnedYOnly()}. */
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

    /** Whether {@link #growLeftOnRightHalf} was asked this frame. */
    public boolean growsLeft() {
        return growsLeft;
    }

    /**
     * Asks that the style's scale ({@link #scale}) grow the element about its centre instead of its top left corner,
     * as an island pinned to the middle of the screen wants. Call it from {@code measure}.
     */
    public void scaleAboutCentre() {
        scalesAboutCentre = true;
    }

    /** Whether {@link #scaleAboutCentre} was asked this frame. */
    public boolean scalesAboutCentre() {
        return scalesAboutCentre;
    }

    /** Keeps the displayed box inside the screen without changing the saved position. */
    public void fitHorizontally() {
        fitsHorizontally = true;
    }

    /** Whether {@link #fitHorizontally} was asked this frame. */
    public boolean fitsHorizontally() {
        return fitsHorizontally;
    }

    /** Clears the per-frame requests; the host calls it before every {@code measure}. */
    public void resetRequests() {
        pinned = false;
        pinnedXOnly = false;
        pinnedYOnly = false;
        startsAt = false;
        growsLeft = false;
        fitsHorizontally = false;
        scalesAboutCentre = false;
    }

    /** Sets the appear progress; called by the core. */
    public void opacity(float opacity) {
        this.opacity = Math.max(0, Math.min(1, opacity));
    }
}
