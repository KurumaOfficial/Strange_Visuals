package dev.kuruma.api.hud;

/**
 * How items drawn in any screen are decorated: their size, durability bar, stack count and
 * cooldown. While a view is shown through {@link Hud#showItemOverlay}, the active HUD style's
 * {@link ItemDecorator} draws these in place of vanilla's.
 */
public interface ItemOverlayView {

    enum ColorMode { SYNC, CUSTOM }

    /** Custom colours flowing, or the first one only. */
    enum ColorFlow { WAVE, STATIC }

    enum CooldownStyle { BAR, RING }

    /** The item size, 1 for vanilla's. */
    float itemScale();

    boolean customBar();

    boolean barShadow();

    ColorMode barColorMode();

    /** The custom bar colours in use, one to four; empty in the synced mode. */
    int[] barColors();

    ColorFlow barColorFlow();

    boolean customCount();

    boolean countFont();

    boolean countPrefix();

    /** The count colour, or 0 for the theme's text colour. */
    int countColor();

    boolean customCooldown();

    CooldownStyle cooldownStyle();

    boolean cooldownNumber();

    ColorMode cooldownColorMode();

    int cooldownColor();

    float cooldownAlpha();
}
