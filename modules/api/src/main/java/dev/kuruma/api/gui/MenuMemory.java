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
}
