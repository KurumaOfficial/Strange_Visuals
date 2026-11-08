package dev.kuruma.features.hud.inventory;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

/**
 * Mutable Inventory state, refreshed once per client tick.
 *
 * <p>Soup reads the 27 main-inventory slots ({@code 9..35}) and keeps the stack references until the
 * next tick. The same {@link ArrayList} is reused so ticking allocates nothing.</p>
 */
final class InventoryState {
    static final int FIRST_SLOT = 9;
    static final int LAST_SLOT = 36;

    private final List<ItemStack> stacks = new ArrayList<>(InventoryRenderer.TOTAL_ITEMS);

    List<ItemStack> stacks() {
        return stacks;
    }

    void tick(Player player) {
        stacks.clear();
        for (int slot = FIRST_SLOT; slot < LAST_SLOT; slot++) {
            stacks.add(player.getInventory().getItem(slot));
        }
    }

    void reset() {
        stacks.clear();
    }
}
