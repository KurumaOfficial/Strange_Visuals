package dev.kuruma.api.client;

import net.minecraft.network.chat.Component;

/** Messages as they reach the chat, before they are shown. Client thread. */
public interface ChatMessages {

    interface Listener {

        /**
         * @param signed whether the message came signed by a player
         * @param tagged whether the game marked it (a system or modified message)
         */
        void received(Component message, boolean signed, boolean tagged);
    }

    void addListener(Listener listener);

    void removeListener(Listener listener);

    /** Called by the hooks module for each message added to the chat. */
    void dispatch(Component message, boolean signed, boolean tagged);
}
