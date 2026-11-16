package dev.kuruma.core.client;

import dev.kuruma.api.client.Attacks;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.world.entity.Entity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Passes the player's attacks to the listeners in the order they were added; one failing does not stop the rest. */
public final class AttackDispatcher implements Attacks {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/attacks");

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
    public void before(Entity target) {
        for (Listener listener : listeners) {
            try {
                listener.beforeAttack(target);
            } catch (RuntimeException e) {
                LOGGER.error("An attack listener failed", e);
            }
        }
    }

    @Override
    public void after(Entity target) {
        for (Listener listener : listeners) {
            try {
                listener.afterAttack(target);
            } catch (RuntimeException e) {
                LOGGER.error("An attack listener failed", e);
            }
        }
    }
}
