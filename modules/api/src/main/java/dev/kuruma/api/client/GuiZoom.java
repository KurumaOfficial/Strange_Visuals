package dev.kuruma.api.client;

/**
 * A magnified interface: while a screen is open and the zoom is held with its modifier keys, everything the GUI draws is
 * scaled about a point that follows the mouse, and the mouse is mapped back so that what is under the cursor is what
 * answers the click (ADR-0453). The wheel turn that changes the factor arrives through {@link ZoomCamera#scroll}.
 *
 * <p>A feature installs it in {@link OverrideSlots#GUI_ZOOM} only while it wants the magnification; with the slot empty
 * the hooks do nothing at all.
 */
public interface GuiZoom {

    /** Advances the state once at the start of a frame, before the mouse is read for the screen. */
    void frame();

    /** The magnification of this frame; {@code 1} when the interface is drawn as usual. */
    float scale();

    /** The fixed point of the magnification, in GUI-scaled pixels. */
    float pivotX();

    float pivotY();
}
