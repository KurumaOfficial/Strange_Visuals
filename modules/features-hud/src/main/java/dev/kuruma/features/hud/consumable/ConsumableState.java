package dev.kuruma.features.hud.consumable;

import dev.kuruma.api.setting.MultiSelect;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

/**
 * Mutable Consumable state, refreshed once per client tick.
 *
 * <p>Counts every matching stack across the player inventory. Entries keep a ready-to-render
 * {@link ItemStack} so the render loop performs no allocations.</p>
 */
final class ConsumableState {
    record Entry(ConsumableItem item, ItemStack stack) {
    }

    private final List<Entry> entries = new ArrayList<>(ConsumableSettings.ITEMS.size());

    List<Entry> entries() {
        return entries;
    }

    void tick(Player player, MultiSelect<ConsumableItem> selected) {
        entries.clear();
        if (player == null) {
            return;
        }
        Inventory inventory = player.getInventory();
        int slots = inventory.getContainerSize();
        for (int i = 0; i < ConsumableSettings.ITEMS.size(); i++) {
            ConsumableItem type = ConsumableSettings.ITEMS.get(i);
            if (!selected.contains(type)) {
                continue;
            }
            Item item = type.item();
            int count = 0;
            for (int slot = 0; slot < slots; slot++) {
                ItemStack stack = inventory.getItem(slot);
                if (!stack.isEmpty() && stack.getItem() == item) {
                    count += stack.getCount();
                }
            }
            if (count > 0) {
                entries.add(new Entry(type, new ItemStack(item, count)));
            }
        }
    }

    void reset() {
        entries.clear();
    }
}
