package dev.kuruma.api.hud;

/**
 * Whether the lines of the modules list and the hot keys list start with their feature's category icon (ADR-0356). One
 * choice of each of the two features, read by every layout.
 */
public enum CategoryIconMode {

    /** Each layout's own look: the icon where the layout's design has one, none where it has not (the default). */
    STYLE,
    /** The icon in front of every line. */
    ON,
    /** No icon. */
    OFF;

    /**
     * Whether the lines show their icon.
     *
     * @param styleDefault whether the layout draws the icon by itself, used when this is {@link #STYLE}
     */
    public boolean shown(boolean styleDefault) {
        return switch (this) {
            case STYLE -> styleDefault;
            case ON -> true;
            case OFF -> false;
        };
    }
}
