package dev.kuruma.features.hud.cooldowns;

import dev.kuruma.api.world.CooldownEvent;
import dev.kuruma.api.world.CooldownFeedService;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;

/**
 * Mutable CoolDowns state, refreshed once per client tick.
 *
 * <p>Drains the cooldown packet feed, resolves the packet's cooldown group to an inventory stack and
 * keeps rows alive while the vanilla cooldown manager still reports the group as cooling.</p>
 */
final class CoolDownState {
    private final List<CoolDownRow> rows = new ArrayList<>();
    private Player lastPlayer;

    List<CoolDownRow> rows() {
        return rows;
    }

    void tick(Player player, CooldownFeedService feed, long nowMs) {
        if (player == null) {
            rows.clear();
            lastPlayer = null;
            return;
        }
        if (player != lastPlayer) {
            rows.clear();
            lastPlayer = player;
        }
        feed.drain(event -> apply(player, event, nowMs));

        ItemCooldowns cooldowns = player.getCooldowns();
        for (int i = rows.size() - 1; i >= 0; i--) {
            CoolDownRow row = rows.get(i);
            boolean cooling = !row.retired() && cooldowns.isOnCooldown(row.stack());
            row.target(cooling, nowMs);
            row.refresh(nowMs);
            if (!cooling && row.value(nowMs) <= 0.01f) {
                rows.remove(i);
            }
        }
    }

    private void apply(Player player, CooldownEvent event, long nowMs) {
        if (event.ticks() <= 0) {
            return;
        }
        for (int i = 0; i < rows.size(); i++) {
            CoolDownRow existing = rows.get(i);
            if (existing.group().equals(event.group())) {
                existing.retire(nowMs);
            }
        }
        ItemStack stack = findStack(player, event.group());
        if (stack.isEmpty()) {
            return;
        }
        CoolDownRow row = new CoolDownRow(
            event.group(),
            stack,
            event.receivedAtMs() + event.ticks() * 50L
        );
        row.target(true, nowMs);
        row.refresh(nowMs);
        rows.add(row);
    }

    private static ItemStack findStack(Player player, Identifier group) {
        ItemCooldowns cooldowns = player.getCooldowns();
        ItemStack mainHand = player.getMainHandItem();
        if (!mainHand.isEmpty() && cooldowns.getCooldownGroup(mainHand).equals(group)) {
            return mainHand;
        }
        ItemStack offHand = player.getOffhandItem();
        if (!offHand.isEmpty() && cooldowns.getCooldownGroup(offHand).equals(group)) {
            return offHand;
        }
        Inventory inventory = player.getInventory();
        int slots = inventory.getContainerSize();
        for (int slot = 0; slot < slots; slot++) {
            ItemStack stack = inventory.getItem(slot);
            if (!stack.isEmpty() && cooldowns.getCooldownGroup(stack).equals(group)) {
                return stack;
            }
        }
        return ItemStack.EMPTY;
    }

    void reset() {
        rows.clear();
        lastPlayer = null;
    }
}
