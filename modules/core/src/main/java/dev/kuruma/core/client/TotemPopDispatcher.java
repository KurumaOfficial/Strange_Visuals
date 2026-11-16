package dev.kuruma.core.client;

import dev.kuruma.api.client.TotemPops;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.world.entity.Entity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Tells every listener of a pop; vanilla's particles are left out when any of them draws its own. */
public final class TotemPopDispatcher implements TotemPops {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/totem-pops");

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
    public boolean pop(Entity entity) {
        boolean replaced = false;
        for (Listener listener : listeners) {
            try {
                replaced |= listener.popped(entity);
            } catch (RuntimeException e) {
                LOGGER.error("A totem pop listener failed", e);
            }
        }
        return replaced;
    }
}
