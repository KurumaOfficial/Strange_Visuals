package dev.kuruma.core.client;

import dev.kuruma.api.client.Jumps;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Tells the jump listeners in the order they were added; one failing does not stop the rest. */
public final class JumpDispatcher implements Jumps {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/jumps");

    private final List<Runnable> listeners = new CopyOnWriteArrayList<>();

    @Override
    public void addListener(Runnable listener) {
        listeners.add(Objects.requireNonNull(listener, "listener"));
    }

    @Override
    public void removeListener(Runnable listener) {
        listeners.remove(listener);
    }

    @Override
    public void jumped() {
        for (Runnable listener : listeners) {
            try {
                listener.run();
            } catch (RuntimeException e) {
                LOGGER.error("A jump listener failed", e);
            }
        }
    }
}
