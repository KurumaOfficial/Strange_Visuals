package dev.kuruma.api.client;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;

/** Finished food and drink uses by the local player, reported on the client thread. */
public interface Consumptions {

    enum Kind { FOOD, DRINK }

    @FunctionalInterface
    interface Listener {
        void finished(LocalPlayer player, Kind kind, Component itemName);
    }

    void addListener(Listener listener);

    void removeListener(Listener listener);

    boolean hasListeners();

    /** Reports a completed use with the item's name captured before consumption. */
    void finished(LocalPlayer player, Kind kind, Component itemName);
}
