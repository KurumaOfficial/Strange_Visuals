package dev.kuruma.core.client;

import dev.kuruma.api.client.Consumptions;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Delivers completed consumption events to the features listening for them. */
public final class ConsumptionDispatcher implements Consumptions {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/consumptions");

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
    public boolean hasListeners() {
        return !listeners.isEmpty();
    }

    @Override
    public void finished(LocalPlayer player, Kind kind, Component itemName) {
        for (Listener listener : listeners) {
            try {
                listener.finished(player, kind, itemName);
            } catch (RuntimeException e) {
                LOGGER.error("A consumption listener failed", e);
            }
        }
    }
}
