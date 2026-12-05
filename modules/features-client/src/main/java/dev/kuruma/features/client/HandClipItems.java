package dev.kuruma.features.client;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/**
 * What a hand shows while a hand clip plays (ADR-0441): the item the clip's marks put in it ({@link
 * dev.kuruma.api.anim.bedrock.ClipMarks}) in place of the real one, or nothing. The stacks are made once per id and
 * reused, so a frame only looks one up.
 */
final class HandClipItems {

    /** Stacks by item id; an id the game does not know is the empty stack. Render thread only. */
    private static final Map<String, ItemStack> STACKS = new HashMap<>();

    private HandClipItems() {
    }

    /** The stack of the item {@code id}, or {@link ItemStack#EMPTY} for an id that names no item. */
    static ItemStack stack(String id) {
        ItemStack found = STACKS.get(id);
        if (found == null) {
            Identifier name = Identifier.tryParse(id);
            Item item = name == null ? Items.AIR : BuiltInRegistries.ITEM.getValue(name);
            found = item == Items.AIR ? ItemStack.EMPTY : new ItemStack(item);
            STACKS.put(id, found);
        }
        return found;
    }

    /**
     * The stack to draw in a hand: {@code real} unless the clip leaves its item out ({@code hidden}) or puts another one in
     * ({@code marked}, an item id or {@code null}). A hand that uses an item keeps it. {@code baseHidden} (ADR-0472)
     * takes away only the real item: a marked one still shows.
     */
    static ItemStack shown(Player player, InteractionHand hand, ItemStack real, String marked, boolean hidden,
                           boolean baseHidden) {
        if (player.isUsingItem() && player.getUsedItemHand() == hand) {
            return real;
        }
        if (hidden) {
            return ItemStack.EMPTY;
        }
        if (marked != null) {
            ItemStack named = stack(marked);
            if (!named.isEmpty()) {
                return named;
            }
        }
        return baseHidden ? ItemStack.EMPTY : real;
    }
}
