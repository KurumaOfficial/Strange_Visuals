package dev.kuruma.api.hud;

import net.minecraft.world.item.ItemStack;

/** The 27 slots of the main inventory, above the hotbar, row by row. */
public interface InventoryView extends HudView {

    int SLOTS = 27;

    boolean showHeader();

    boolean darkenHeader();

    HudIconStyle icons();

    ItemStack stack(int index);

    @Override
    default boolean hasContent() {
        for (int i = 0; i < SLOTS; i++) {
            if (!stack(i).isEmpty()) {
                return true;
            }
        }
        return false;
    }
}
