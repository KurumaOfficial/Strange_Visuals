package dev.kuruma.core.client;

import dev.kuruma.api.client.ChatMessages;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.network.chat.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Tells the chat listeners in the order they were added; one failing does not stop the rest. */
public final class ChatDispatcher implements ChatMessages {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/chat");

    private final List<Listener> listeners = new CopyOnWriteArrayList<>();

    @Override
    public void addListener(Listener listener) {
        listeners.add(Objects.requireNonNull(listener, "listener"));
    }

    @Override
    public void removeListener(Listener listener) {
        listeners.remove(listener);
    }

    @Override
    public void dispatch(Component message, boolean signed, boolean tagged) {
        if (message == null) {
            return;
        }
        for (Listener listener : listeners) {
            try {
                listener.received(message, signed, tagged);
            } catch (RuntimeException e) {
                LOGGER.error("A chat listener failed", e);
            }
        }
    }
}
