package dev.kuruma.api.hud;

/** The player's saturation, shown as a row of food icons over the food bar. */
public interface SaturationView extends HudView {

    /** Saturation points, 0 to 20. */
    float saturation();

    /** Whether the number is written above the row. */
    boolean showNumber();

    /** Colour of the number, ARGB. */
    int numberColor();

    /**
     * Whether a HUD style's status bars replace vanilla's hearts and food; the row then sits above
     * the food bar's place instead of above vanilla's icons.
     */
    boolean overStatusBars();

    /**
     * Whether the empty part of the row is shown: the faint icons or track behind the filled ones. With
     * it off, only the saturation itself is drawn, and nothing at all while it is 0.
     */
    boolean showEmpty();

    /** Whether the player has the Hunger effect: the food icons are then drawn as vanilla draws them, greened (ADR-0434). */
    boolean hunger();

    /** Whether the food bar is on screen: a player who can starve. */
    boolean shown();

    @Override
    default boolean hasContent() {
        return shown();
    }
}
