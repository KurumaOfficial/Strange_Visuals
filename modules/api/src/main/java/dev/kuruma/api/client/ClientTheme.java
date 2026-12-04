package dev.kuruma.api.client;

/**
 * The theme colours shared by features and styles.
 *
 * <p>Style 1 calls the accent its client colour: features fall back to it (fog, light) and styles
 * paint highlights with it. With several client colours the accent moves between them over time;
 * {@link #accent(int)} gives the colour at a phase offset, so neighbouring parts of one element
 * can show different points of the same cycle.
 */
public interface ClientTheme {

    enum MenuBlur { STYLE, ENABLED, DISABLED }

    enum MenuClose { ZOOM_OUT, SHATTER }

    /**
     * What one unit of a style's own size is. {@code STYLE}: the style's own unit where it has one
     * (style 6 draws 2 frame pixels to the unit whatever Minecraft's GUI scale is), the GUI pixel
     * elsewhere; {@code GAME}: one Minecraft GUI pixel for every style.
     */
    enum UnitScale { STYLE, GAME }

    /** The size of a style's unit: the player's "unitscale" choice. */
    default UnitScale unitScale() {
        return UnitScale.STYLE;
    }

    /** How the style 3 menu closes. */
    default MenuClose menuClose() {
        return MenuClose.ZOOM_OUT;
    }

    /**
     * What the style 7 click menu leaves behind in the world when it is closed in a world (ADR-0399).
     *
     * @param hold seconds it stays whole
     * @param fade seconds it then takes to fade out
     * @param distance blocks in front of the camera at which it hangs
     */
    record MenuGhost(float hold, float fade, float distance) {
    }

    /** The picture of the closed style 7 menu left hanging in the world, or {@code null} when it is not left. */
    default MenuGhost menuGhost() {
        return null;
    }

    /**
     * The HUD panels of the eighth style whose glass tint the player can switch off; every other
     * panel of that style is always tinted.
     */
    enum TintedPanel { WATERMARK, HOTBAR, POTIONS, KEYBINDS }

    /** The default {@link #cornerLevel()}: the eighth style's surfaces as drawn without the choice. */
    int CORNER_LEVEL_DEFAULT = 5;

    /**
     * How round the eighth style's surfaces are (HUD styles 8 and 8 classic, GUI style 3), 0 for
     * square corners to 10; each surface's radius at {@link #CORNER_LEVEL_DEFAULT} grows in
     * proportion to the level.
     */
    default int cornerLevel() {
        return CORNER_LEVEL_DEFAULT;
    }

    /** Whether the eighth style's HUD tints the glass of {@code panel} with the accent. */
    default boolean tintsPanel(TintedPanel panel) {
        return true;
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

    /** The opaque theme colour used by surfaces drawn in design 7. */
    default int style7Color() {
        return 0xFFFFFFFF;
    }

    /** Strength of the style 7 panel shadow, 0 for off or 1 through 3. */
    default int style7GlowLevel() {
        return 0;
    }

    /** The colours of style 9, as the player set them (ADR-0395); the reference's by default. */
    default Style9Colors style9Colors() {
        return Style9Colors.DEFAULT;
    }

    /** How style 9's HUD text takes its colour, as the player set it (ADR-0411); one colour by default. */
    default Style9HudColor style9HudColor() {
        return Style9HudColor.DEFAULT;
    }

    /** The menu sounds of style 9, as the player set them (ADR-0396); silent by default. */
    default Style9Sounds style9Sounds() {
        return Style9Sounds.OFF;
    }

    enum Style7Preset {
        CLASSIC(0xFFFFFFFF), RED(0xFFFF4048), BLUE(0xFF3C80FF), GREEN(0xFF35D875),
        VIOLET(0xFF9A54FF), AMBER(0xFFFFB52E), CUSTOM(0xFFFFFFFF);

        private final int color;

        Style7Preset(int color) {
            this.color = color;
        }

        public int color() {
            return color;
        }
    }

    /** How HUD panels look in the style 5 design: style 5's UI module "HUD style". */
    enum Style5HudVariant { CARD, MINIMAL, NEON, AURORA, GLASS, SOLID, GRADIENT, OUTLINE }

    /** How round HUD panels are in the style 5 design: style 5's UI module "HUD shape". */
    enum Style5HudShape { ROUNDED, PILL, SHARP }

    default Style5HudVariant style5HudVariant() {
        return Style5HudVariant.CARD;
    }

    default Style5HudShape style5HudShape() {
        return Style5HudShape.ROUNDED;
    }

    /**
     * Style 5's interface scale (its UI module's "Interface Scale", 0.75 to 1.5) for the click menu, as
     * it moves toward the chosen value (about a tenth of a second per tenth of the way), or 1 while a
     * surface of another design is shown. Read it every frame.
     */
    default float style5MenuScale() {
        return 1;
    }

    /** The same scale for the HUD elements that style 5's panels scale; 1 outside the style 5 HUD design. */
    default float style5HudScale() {
        return 1;
    }

    /** Style 5's "GUI Transparency" as a multiplier of the click menu's alpha, 0.3 to 1; 1 outside the style 5 menu. */
    default float style5MenuOpacity() {
        return 1;
    }

    /** Whether the style 5 design replaces the scoreboard with its own card (its UI module's "Custom Scoreboard"). */
    default boolean style5CustomScoreboard() {
        return false;
    }

    /** The corner radius of that card in GUI units, 0 to 18. */
    default float style5ScoreboardRadius() {
        return 9;
    }

    /** The fill of that card, ARGB; its alpha is the card's opacity. */
    default int style5ScoreboardBackground() {
        return 0xB912141A;
    }

    /** Whether the style 5 design draws the player list on one panel of its own (the UI module's "Custom Tab"). */
    default boolean style5CustomTab() {
        return false;
    }

    /** The fill of that panel, ARGB. */
    default int style5TabColor() {
        return 0xCD0F1116;
    }

    /**
     * A palette the player can pick, as a style's theme picker shows them (the style 2
     * style has a page of them). {@code nameKey} is a localisation key.
     */
    record Choice(String id, String nameKey, Palette palette) {
    }

    /**
     * The style 4 style's panel look now, blended while a change of theme plays out. Read it once per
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
