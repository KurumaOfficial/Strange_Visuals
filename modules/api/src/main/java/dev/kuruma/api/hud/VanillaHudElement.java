package dev.kuruma.api.hud;

/**
 * Vanilla HUD layers that a Kuruma feature may replace.
 *
 * <p>Suppression is explicit and scoped: a feature hides only the layers it redraws. The hooks
 * layer consults the service before each vanilla render pass; no mixin contains feature state.</p>
 */
public enum VanillaHudElement {
    /** The vanilla item hotbar, including offhand, cooldowns and the experience bar. */
    HOTBAR,
    /** The vanilla experience-level number above the hotbar. */
    EXPERIENCE_LEVEL,
    /** The vanilla health, armor, food and air rows. */
    STATUS_BARS,
    /** The vanilla crosshair. */
    CROSSHAIR,
    /** The vanilla scoreboard sidebar. */
    SCOREBOARD,
    /** The vanilla boss-bar overlay. */
    BOSS_BARS,
    /** The vanilla selected-item name above the hotbar. */
    SELECTED_ITEM_NAME,
    /** The vanilla action-bar / overlay message above the hotbar. */
    OVERLAY_MESSAGE
}
