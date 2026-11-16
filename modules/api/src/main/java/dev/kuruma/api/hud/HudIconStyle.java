package dev.kuruma.api.hud;

/** How HUD elements show their icons; one choice for the whole HUD. */
public interface HudIconStyle {

    /** Whether elements draw their icons at all. */
    boolean visible();

    /** Whether icons take the accent colour rather than the text colour. */
    boolean colored();

    /** Whether coloured icons pulse between a lighter and a darker accent. */
    boolean gradient();
}
