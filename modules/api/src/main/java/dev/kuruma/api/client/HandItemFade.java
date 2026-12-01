package dev.kuruma.api.client;

import net.minecraft.world.item.ItemStack;

/**
 * How opaque the first-person item is drawn (ADR-0238): asked for each item vanilla submits in a
 * hand. Render thread; nothing is allocated by the hook, so an answer must not allocate either.
 */
@FunctionalInterface
public interface HandItemFade {

    /** The item's opacity, from 0 (not drawn) to 1 (as vanilla draws it). */
    float opacity(ItemStack stack);
}
