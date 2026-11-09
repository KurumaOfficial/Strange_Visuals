package dev.kuruma.core.input;

import dev.kuruma.api.input.KeyInputListener;
import dev.kuruma.api.input.KeyInputService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Startup-safe key listener registry.
 */
public final class KeyInputServiceImpl implements KeyInputService {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/input");

    private final CopyOnWriteArrayList<KeyInputListener> listeners =
        new CopyOnWriteArrayList<>();

    @Override
    public void addListener(KeyInputListener listener) {
        listeners.addIfAbsent(Objects.requireNonNull(listener, "listener"));
    }

    @Override
    public void removeListener(KeyInputListener listener) {
        listeners.remove(Objects.requireNonNull(listener, "listener"));
    }

    @Override
    public boolean dispatch(int key, int action) {
        boolean consumed = false;
        for (KeyInputListener listener : listeners) {
            try {
                consumed |= listener.onKey(key, action);
            } catch (RuntimeException exception) {
                LOGGER.error("Key listener failed for key {} action {}", key, action, exception);
            }
        }
        return consumed;
    }
}
