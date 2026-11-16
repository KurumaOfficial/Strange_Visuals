package dev.kuruma.api.hud;

/**
 * Shows and hides HUD elements. Implemented by the core; client thread only.
 *
 * <p>Showing an element hands its view to the core, which places it and asks the active style to draw
 * it every frame. Hiding starts the disappear animation; the view is no longer read once it ends.
 */
public interface Hud {

    /**
     * Shows {@code view} as the element {@code type}. Showing a type that is already shown replaces its
     * view.
     */
    <V extends HudView> void show(HudElementType<V> type, V view);

    /** Hides the element; hiding one that is not shown does nothing. */
    void hide(HudElementType<?> type);

    /** Has the active style decorate items as {@code view} says, in every screen. */
    void showItemOverlay(ItemOverlayView view);

    /** Leaves item decorations to vanilla again. */
    void hideItemOverlay();
}
