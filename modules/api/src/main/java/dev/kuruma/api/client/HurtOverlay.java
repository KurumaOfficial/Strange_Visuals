package dev.kuruma.api.client;

import net.minecraft.world.entity.LivingEntity;

/**
 * The red flash of vanilla's hurt overlay, recoloured (HitColor, ADR-0434): the colour it mixes into the model and how much of
 * the model it replaces, and optionally a flash that rises and falls smoothly with the entity's hurt timer instead of vanilla's
 * fixed amount.
 */
public interface HurtOverlay {

    /** The flash: RGB is its colour; alpha (0 to 255) is how much of the model's colour it replaces. */
    int color();

    /** Whether the flash follows {@link #progress} (rising and falling) instead of being the same for the whole hurt time. */
    boolean smooth();

    /**
     * Whether the worn armor flashes with the body (ADR-0454). Vanilla draws armor with no overlay at all; when this is on, a
     * hurt entity's armor is drawn with the same overlay as its body, smoothed or not.
     */
    default boolean armor() {
        return false;
    }

    /**
     * How far into its flash {@code entity} is, from 0 to 1, once per frame per entity. Only asked when {@link #smooth()}.
     */
    float progress(LivingEntity entity);
}
