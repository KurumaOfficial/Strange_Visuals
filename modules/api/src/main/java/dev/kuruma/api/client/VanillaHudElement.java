package dev.kuruma.api.client;

/** The parts of the vanilla HUD the client can take over. */
public enum VanillaHudElement {
    HOTBAR,
    PLAYER_HEALTH,
    CROSSHAIR,
    SCOREBOARD,
    BOSS_BARS,
    SELECTED_ITEM_NAME,
    OVERLAY_MESSAGE,
    STATUS_EFFECTS,
    /** The experience bar and level, or the locator or jump bar in their place. */
    CONTEXTUAL_BAR
}
