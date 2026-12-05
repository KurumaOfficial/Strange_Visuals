package dev.kuruma.api.hud;

import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;

/**
 * A small card with an item, one figure and a line under it: the seconds on the nearest primed TNT's
 * fuse, or the damage the fall in progress will do. One view for both elements, drawn by one renderer
 * per layout; the card fades in when there is something to say and out after.
 *
 * <p>The fade runs in the frame: call {@link #frame} once per frame before reading the rest.
 */
public interface InfoCardView extends HudView, Style6Blurred {

    /** Advances the fade to {@code nowMillis}; call once per frame. */
    void frame(long nowMillis);

    /** How far the card has appeared, 0..1. */
    float appear();

    /** The item that leads the card. */
    ItemStack icon();

    /**
     * A picture drawn in place of {@link #icon()}, such as a track's cover art (ADR-0461); {@code null} draws the
     * item. Called on the render thread.
     */
    default Identifier picture() {
        return null;
    }

    /** The figure, for example {@code 3.2s} or {@code 12.4}. */
    String value();

    /** The line under the figure, for example {@code x3} or {@code -7 HP}; empty when there is none. */
    String detail();

    /** How close to the worst the figure is, 0..1: the card turns the figure red as it grows. */
    float danger();

    /** Size of the card, 0.8..2.0. */
    float scale();

    @Override
    default boolean hasContent() {
        return appear() > 0;
    }
}
