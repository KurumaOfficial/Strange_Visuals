package dev.kuruma.api.hud;

/**
 * Whether a list card draws the thin bar of the time left under each row: as the layout draws it by
 * itself ({@link #STYLE}: the bar is in the layout's own look or it has none), always, or never.
 * One setting for every layout (ADR-0026); the bar of a layout that is made of it, such as the
 * upright bar of a column card, goes with {@link #HIDDEN} too.
 */
public enum TimeBarMode {
    STYLE, SHOWN, HIDDEN;

    /**
     * Whether the bar is drawn.
     *
     * @param ownBar whether the layout draws one of its own when left to itself
     */
    public boolean on(boolean ownBar) {
        return switch (this) {
            case STYLE -> ownBar;
            case SHOWN -> true;
            case HIDDEN -> false;
        };
    }
}
