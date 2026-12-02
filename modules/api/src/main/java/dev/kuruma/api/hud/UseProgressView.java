package dev.kuruma.api.hud;

import net.minecraft.world.item.ItemStack;

/**
 * The item the player is using - eating, drinking, drawing a bow, charging a crossbow, raising a
 * shield - in a circle that fills as the use goes on, with a short flash when it completes.
 *
 * <p>The animations run in the frame: call {@link #frame} once per frame before reading the rest.
 */
public interface UseProgressView extends HudView, Style6Blurred {

    /** Advances the animations to {@code nowMillis}; call once per frame. */
    void frame(long nowMillis);

    /** How far the circle has appeared, 0..1: it fades in when a use starts and out after it ends. */
    float appear();

    /** The item in use, kept while the circle fades out; empty when there is none. */
    ItemStack item();

    /** How far the use has gone, 0..1; a completed use stays at 1 while the circle fades out. */
    float progress();

    /**
     * The completion flash: 0 when there is none, otherwise how far it has spread, rising to 1 as it
     * fades out.
     */
    float flash();

    /** Size of the element, 0.8..2.0. */
    float scale();

    @Override
    default boolean hasContent() {
        return appear() > 0;
    }
}
