package dev.kuruma.api.gui;

/**
 * What the menu keeps between launches, whatever the GUI style: for now which feature cards are
 * open. Kept in the {@code menu} block of the config. Client thread.
 */
public interface MenuMemory {

    /** Whether the feature's card was left open; cards start folded. */
    boolean expanded(String featureId);

    void setExpanded(String featureId, boolean expanded);
}
