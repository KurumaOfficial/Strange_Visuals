package dev.kuruma.api.hud;

import net.minecraft.world.item.ItemStack;

/** The 27 slots of the main inventory, above the hotbar, row by row. */
public interface InventoryView extends HudView {

    int SLOTS = 27;

    boolean showHeader();

    boolean darkenHeader();

    HudIconStyle icons();

    default String title() {
        return "Inventory";
    }

    default boolean style6Background() {
        return true;
    }

    default boolean style6SlotBackground() {
        return false;
    }

    default float style6Scale() {
        return 1.0f;
    }

    ItemStack stack(int index);

    /** The tints of the slots, shared with the hot bar; {@link ItemHighlightView#NONE} while they are off. */
    default ItemHighlightView highlights() {
        return ItemHighlightView.NONE;
    }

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
