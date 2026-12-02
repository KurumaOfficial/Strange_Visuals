package dev.kuruma.api.hud;

/**
 * The totems of undying the player carries, as a row above the right of the hotbar: one icon per
 * totem up to {@link #MAX}, those held in a hand drawn full and the rest empty.
 */
public interface TotemBarView extends HudView {

    /** At most this many icons are shown. */
    int MAX = 10;

    /** Totems in the inventory and the off hand. */
    int count();

    /** Totems held in the main and the off hand, 0..2. */
    int held();

    /**
     * How far above vanilla's food row the totems go, in GUI units: a row for the air bubbles while
     * they show, the rows of a ridden animal's hearts, and the row of saturation icons while the
     * client draws them.
     */
    int raise();

    /**
     * Whether the icons are the reference's 9 by 9 pictures (a totem in colour, and its outline) rather than the
     * layout's own drawing of a totem. Only the sixth layout draws a row of icons; the others show a card with
     * the count and ignore it.
     */
    default boolean picture() {
        return false;
    }

    @Override
    default boolean hasContent() {
        return count() > 0;
    }
}
