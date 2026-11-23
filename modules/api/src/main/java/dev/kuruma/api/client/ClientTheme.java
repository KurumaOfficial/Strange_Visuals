package dev.kuruma.api.client;

/**
 * The theme colours shared by features and styles.
 *
 * <p>SOUP calls the accent its client colour: features fall back to it (fog, light) and styles
 * paint highlights with it. With several client colours the accent moves between them over time;
 * {@link #accent(int)} gives the colour at a phase offset, so neighbouring parts of one element
 * can show different points of the same cycle.
 */
public interface ClientTheme {

    enum MenuBlur { STYLE, ENABLED, DISABLED }

    enum MenuClose { ZOOM_OUT, SHATTER }

    /** How the Strange Beta menu closes. */
    default MenuClose menuClose() {
        return MenuClose.ZOOM_OUT;
    }

    /** Whether the click menu uses its usual blur, enables it explicitly or disables it. */
    default MenuBlur menuBlur() {
        return MenuBlur.STYLE;
    }

    /** Whether the survival inventory blurs the world behind its panel. */
    default boolean inventoryBlur() {
        return false;
    }

    /** The accent colour now, ARGB. */
    default int accent() {
        return accent(0);
    }

    /**
     * The accent at a phase offset, ARGB. The offset is in the cycle's units: a quarter of a turn
     * of the two-colour fade is 90.
     */
    int accent(int offset);

    /** The colours of panels, text and outlines. */
    Palette palette();

    default DesignPreset guiDesign() {
        return DesignPreset.NATIVE;
    }

    default DesignPreset hudDesign() {
        return DesignPreset.NATIVE;
    }

    /** How HUD panels look in the Linken design: Linken's UI module "HUD style". */
    enum LinkenHudVariant { CARD, MINIMAL, NEON, AURORA, GLASS, SOLID, GRADIENT, OUTLINE }

    /** How round HUD panels are in the Linken design: Linken's UI module "HUD shape". */
    enum LinkenHudShape { ROUNDED, PILL, SHARP }

    default LinkenHudVariant linkenHudVariant() {
        return LinkenHudVariant.CARD;
    }

    default LinkenHudShape linkenHudShape() {
        return LinkenHudShape.ROUNDED;
    }

    /**
     * A palette the player can pick, as a style's theme picker shows them (the Strange Legacy
     * style has a page of them). {@code nameKey} is a localisation key.
     */
    record Choice(String id, String nameKey, Palette palette) {
    }

    /**
     * The System style's panel look now, blended while a change of theme plays out. Read it once per
     * frame: the blend moves on with each read in a new millisecond, as the reference's does.
     */
    default PanelTheme panel() {
        return PanelTheme.STANDARD;
    }

    /** The palettes the player can pick, in the order to show them; empty when there is no choice. */
    default java.util.List<Choice> choices() {
        return java.util.List.of();
    }

    /** The id of the picked palette, empty when there is no choice. */
    default String chosen() {
        return "";
    }

    /** Picks a palette by its {@link Choice#id()}; unknown ids are ignored. */
    default void choose(String id) {
    }
}
