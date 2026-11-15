package dev.kuruma.features.client;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Items the Consumable HUD can count, in display order.
 *
 * <p>Each constant owns one stack used by the renderer; the count is refreshed when the inventory
 * snapshot is rebuilt, so a frame never allocates a stack.
 */
public enum ConsumableItem {
    SNOWBALL(Items.SNOWBALL),
    EGG(Items.EGG),
    WIND_CHARGE(Items.WIND_CHARGE),
    GOLDEN_APPLE(Items.GOLDEN_APPLE),
    ENCHANTED_GOLDEN_APPLE(Items.ENCHANTED_GOLDEN_APPLE),
    ARROW(Items.ARROW),
    SPECTRAL_ARROW(Items.SPECTRAL_ARROW),
    TIPPED_ARROW(Items.TIPPED_ARROW),
    TOTEM_OF_UNDYING(Items.TOTEM_OF_UNDYING),
    CHORUS_FRUIT(Items.CHORUS_FRUIT),
    ENDER_PEARL(Items.ENDER_PEARL),
    FIREWORK_ROCKET(Items.FIREWORK_ROCKET),
    EXPERIENCE_BOTTLE(Items.EXPERIENCE_BOTTLE);

    private final Item item;
    private final ItemStack stack;

    ConsumableItem(Item item) {
        this.item = item;
        this.stack = new ItemStack(item);
    }

    Item item() {
        return item;
    }

    /** The shared stack; only the count is changed between inventory rebuilds. */
    ItemStack stack() {
        return stack;
    }
}
