package dev.kuruma.api.hud;

import net.minecraft.world.item.ItemStack;

/**
 * The tints the player chose for items in slots (ADR-0160). One palette serves the hot bar and the
 * offhand, the Inventory card and the visible slots of open container screens.
 */
public interface ItemHighlightView {

    /** No tints at all: what a slot reads while the highlights are off. */
    ItemHighlightView NONE = () -> false;

    /** Whether slots draw highlights at all. */
    boolean highlightItems();

    /** The explicit tint as unsigned ARGB (0 to 0xFFFFFFFFL), or -1L when it is disabled. */
    default long individualItemHighlight(ItemStack stack, long millis) {
        return -1L;
    }

    /** RGB tint for potions with mostly beneficial effects, or -1 when disabled. */
    default int beneficialPotionColor() {
        return -1;
    }

    /** RGB tint for potions with mostly harmful effects, or -1 when disabled. */
    default int harmfulPotionColor() {
        return -1;
    }

    /** Alpha (0–255) of an enabled potion tint at the given time. */
    default int potionHighlightAlpha(long millis) {
        return 170;
    }
}
