package dev.kuruma.api.gui;

/**
 * What the menu keeps between launches, whatever the GUI style: for now which feature cards are
 * open. Kept in the {@code menu} block of the config. Client thread.
 */
public interface MenuMemory {

    /** Whether the feature's card was left open; cards start folded. */
    boolean expanded(String featureId);

    void setExpanded(String featureId, boolean expanded);

    /** Whether the feature is starred as a favourite (the style 4 style's favourites page). */
    default boolean favourite(String featureId) {
        return false;
    }

    default void setFavourite(String featureId, boolean favourite) {
    }

    /**
     * Where a layout with a movable dock keeps it (the dock layout's category bar): {@code bottom},
     * {@code left} or {@code right}.
     */
    default String dockSide() {
        return "bottom";
    }

    default void setDockSide(String side) {
    }

    /**
     * The keys most recently given a feature on a key manager screen, newest first, at most
     * {@value #RECENT_KEYS}; key and mouse codes as {@code KeyBindSetting} stores them.
     */
    default java.util.List<Integer> recentKeys() {
        return java.util.List.of();
    }

    /** Puts {@code code} first among the recent keys. */
    default void noteKey(int code) {
    }

    /** Takes {@code code} off the recent keys. */
    default void forgetKey(int code) {
    }

    /** Empties the recent keys. */
    default void forgetKeys() {
    }

    /** How many recent keys are kept. */
    int RECENT_KEYS = 4;

    /** Whether the player closed the key manager's welcome note; it then stays closed. */
    default boolean keysWelcomeClosed() {
        return false;
    }

    default void closeKeysWelcome() {
    }
}
