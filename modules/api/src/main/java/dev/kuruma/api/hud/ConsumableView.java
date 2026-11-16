package dev.kuruma.api.hud;

import net.minecraft.world.item.ItemStack;

/** Counts of chosen consumables in the inventory, as stacks of the summed count. */
public interface ConsumableView extends HudView {

    /** How the items are arranged. */
    enum Layout { LINE, COLUMN, TABLE }

    Layout layout();

    boolean showCount();

    float scale();

    boolean showBackground();

    int size();

    /** The item with the total carried, which may exceed a stack. */
    ItemStack stack(int index);

    @Override
    default boolean hasContent() {
        return size() > 0;
    }
}
