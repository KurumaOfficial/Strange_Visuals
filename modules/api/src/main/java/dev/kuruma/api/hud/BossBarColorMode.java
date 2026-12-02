package dev.kuruma.api.hud;

/**
 * What colour the filled part of a boss bar takes (ADR-0355). One choice of the boss bars feature, read by every layout.
 */
public enum BossBarColorMode {

    /** Each layout's own look: the theme's colour in some, the game's bar colour in others (the default). */
    STYLE,
    /** The theme's colour on every bar. */
    THEME,
    /** The colour the server gave the bar (the game's {@code BossEvent} colour). */
    BOSS;

    /**
     * Whether the bar takes the boss's own colour.
     *
     * @param styleDefault what the layout does by itself, when this is {@link #STYLE}
     */
    public boolean bossColor(boolean styleDefault) {
        return switch (this) {
            case STYLE -> styleDefault;
            case THEME -> false;
            case BOSS -> true;
        };
    }
}
