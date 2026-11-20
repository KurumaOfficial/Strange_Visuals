package dev.kuruma.api.gui;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * Every item of the game, for menus that let one choose items: in registry order, searchable by
 * name (as shown now) or id. Built once, on first use, on the client thread.
 */
public final class ItemCatalog {

    /**
     * @param id the full item id ({@code minecraft:diamond_sword})
     * @param stack one of it, for its icon
     */
    public record Entry(String id, ItemStack stack) {

        /** The item's name as the game shows it now, in its language. */
        public String name() {
            return stack.getHoverName().getString();
        }
    }

    private static List<Entry> all;

    private ItemCatalog() {
    }

    public static List<Entry> all() {
        if (all == null) {
            List<Entry> entries = new ArrayList<>();
            for (Item item : BuiltInRegistries.ITEM) {
                if (item == Items.AIR) {
                    continue;
                }
                entries.add(new Entry(BuiltInRegistries.ITEM.getKey(item).toString(), new ItemStack(item)));
            }
            all = List.copyOf(entries);
        }
        return all;
    }

    /**
     * The items whose name or id holds {@code query} (case ignored; every item for a blank one),
     * those that {@code first} accepts first, each part in registry order.
     */
    public static List<Entry> search(String query, Predicate<String> first) {
        String needle = query == null ? "" : query.strip().toLowerCase(Locale.ROOT);
        List<Entry> leading = new ArrayList<>();
        List<Entry> rest = new ArrayList<>();
        for (Entry entry : all()) {
            if (!needle.isEmpty() && !entry.id().contains(needle) && !entry.name().toLowerCase(Locale.ROOT).contains(needle)) {
                continue;
            }
            (first.test(entry.id()) ? leading : rest).add(entry);
        }
        leading.addAll(rest);
        return leading;
    }
}
