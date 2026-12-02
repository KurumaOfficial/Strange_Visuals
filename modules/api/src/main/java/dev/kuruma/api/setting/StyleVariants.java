package dev.kuruma.api.setting;

/**
 * The surfaces whose styles a setting's options may name (see {@link EnumSetting#styleVariants}). The ids are
 * the ones of the style registries.
 */
public final class StyleVariants {

    /** The menu layouts. */
    public static final String GUI = "gui";
    /** The HUD layouts. */
    public static final String HUD = "hud";
    /** The start screens. */
    public static final String START = "start";

    private StyleVariants() {
    }
}
