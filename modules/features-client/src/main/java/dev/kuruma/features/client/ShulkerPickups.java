package dev.kuruma.features.client;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.Container;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.level.block.ShulkerBoxBlock;

/**
 * Pickups that land straight inside shulker boxes the player carries, the seventh style's way
 * (ADR-0215). Each tick the carried boxes are grouped by their look without contents, and the
 * contents of a group summed; when a group keeps its number of boxes and an item in it grows, the
 * growth is a pickup, less whatever confirmed pickups of the same item reported in the last second
 * already account for. The first scan of a player, a new player or no player only takes the snapshot.
 */
final class ShulkerPickups {

    /** How long a confirmed pickup can still account for growth inside a box. */
    static final long PICKUP_WINDOW_MILLIS = 1000L;

    /** Where the growth is reported. */
    @FunctionalInterface
    interface Report {
        void pickedUp(ItemStack stack, int count);
    }

    private static final class Group {
        final ItemStack shell;
        final List<ItemStack> contents = new ArrayList<>();
        int boxes;

        Group(ItemStack shell) {
            this.shell = shell;
        }

        void add(ItemStack stack) {
            for (ItemStack content : contents) {
                if (ItemStack.isSameItemSameComponents(content, stack)) {
                    content.grow(stack.getCount());
                    return;
                }
            }
            contents.add(stack.copy());
        }

        int count(ItemStack stack) {
            for (ItemStack content : contents) {
                if (ItemStack.isSameItemSameComponents(content, stack)) {
                    return content.getCount();
                }
            }
            return 0;
        }
    }

    private static final class Recent {
        final ItemStack stack;
        final long at;
        int remaining;

        Recent(ItemStack stack, int remaining, long at) {
            this.stack = stack;
            this.remaining = remaining;
            this.at = at;
        }
    }

    private final List<Recent> recent = new ArrayList<>();
    private List<Group> snapshot = List.of();
    private Object player;

    /** A confirmed pickup of {@code count} of {@code stack} at {@code now}. */
    void confirmed(ItemStack stack, int count, long now) {
        discardOld(now);
        recent.add(new Recent(stack.copyWithCount(1), Math.max(count, 1), now));
    }

    /** Compares the boxes in {@code inventory} of {@code owner} with the last scan's, at {@code now}. */
    void scan(Object owner, Container inventory, long now, Report report) {
        if (owner == null || inventory == null) {
            reset();
            return;
        }
        List<Group> groups = capture(inventory);
        if (owner != player) {
            player = owner;
            snapshot = groups;
            recent.clear();
            return;
        }
        for (Group group : groups) {
            Group before = find(snapshot, group.shell);
            if (before == null || before.boxes != group.boxes) {
                continue;
            }
            for (ItemStack content : group.contents) {
                int growth = content.getCount() - before.count(content);
                if (growth > 0) {
                    int unexplained = consume(content, growth, now);
                    if (unexplained > 0) {
                        report.pickedUp(content, unexplained);
                    }
                }
            }
        }
        snapshot = groups;
        discardOld(now);
    }

    /** Forgets the snapshot, the player and the confirmed pickups. */
    void reset() {
        player = null;
        snapshot = List.of();
        recent.clear();
    }

    static boolean isShulkerBox(ItemStack stack) {
        return stack.getItem() instanceof BlockItem block && block.getBlock() instanceof ShulkerBoxBlock;
    }

    private static List<Group> capture(Container inventory) {
        List<Group> groups = null;
        for (int slot = 0, size = inventory.getContainerSize(); slot < size; slot++) {
            ItemStack stack = inventory.getItem(slot);
            if (!isShulkerBox(stack)) {
                continue;
            }
            if (groups == null) {
                groups = new ArrayList<>();
            }
            ItemStack shell = stack.copyWithCount(1);
            shell.remove(DataComponents.CONTAINER);
            Group group = find(groups, shell);
            if (group == null) {
                group = new Group(shell);
                groups.add(group);
            }
            group.boxes += stack.getCount();
            ItemContainerContents contents = stack.get(DataComponents.CONTAINER);
            if (contents != null) {
                for (ItemStack content : contents.nonEmptyItems()) {
                    group.add(content);
                }
            }
        }
        return groups == null ? List.of() : groups;
    }

    private static Group find(List<Group> groups, ItemStack shell) {
        for (Group group : groups) {
            if (ItemStack.isSameItemSameComponents(group.shell, shell)) {
                return group;
            }
        }
        return null;
    }

    private int consume(ItemStack stack, int amount, long now) {
        discardOld(now);
        int left = amount;
        Iterator<Recent> it = recent.iterator();
        while (it.hasNext() && left > 0) {
            Recent pickup = it.next();
            if (!ItemStack.isSameItemSameComponents(pickup.stack, stack)) {
                continue;
            }
            int taken = Math.min(left, pickup.remaining);
            left -= taken;
            pickup.remaining -= taken;
            if (pickup.remaining <= 0) {
                it.remove();
            }
        }
        return left;
    }

    private void discardOld(long now) {
        long oldest = now - PICKUP_WINDOW_MILLIS;
        for (Iterator<Recent> it = recent.iterator(); it.hasNext(); ) {
            if (it.next().at < oldest) {
                it.remove();
            }
        }
    }
}
