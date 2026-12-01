package dev.kuruma.api.hud;

/** The player's own model standing in a card, as the inventory screen shows it. */
public interface PlayerModelView extends HudView {

    /** Size of the model, 0.6..2.0 times the default. */
    float scale();

    /** Whether the plate is drawn behind the model. */
    boolean background();

    /** Whether the model follows the way the player looks (head and body) rather than facing front. */
    boolean follow();
}
