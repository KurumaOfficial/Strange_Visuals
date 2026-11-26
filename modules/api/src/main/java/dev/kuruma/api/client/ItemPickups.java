package dev.kuruma.api.client;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;

/** Confirmed ground item pickups by the local player, delivered on the client thread. */
public interface ItemPickups {

    @FunctionalInterface
    interface Listener {
        /** The stack is read-only during this callback. The count is the amount collected. */
        void pickedUp(LocalPlayer player, ItemStack stack, int count);
    }

    void addListener(Listener listener);

    void removeListener(Listener listener);

    void pickedUp(LocalPlayer player, ItemStack stack, int count);
}
