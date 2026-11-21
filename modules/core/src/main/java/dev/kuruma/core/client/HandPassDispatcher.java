package dev.kuruma.core.client;

import dev.kuruma.api.client.HandPass;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Runs the hand pass listeners in order; one that fails is reported and removed. */
public final class HandPassDispatcher implements HandPass {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/hand-pass");

    private final List<Listener> listeners = new CopyOnWriteArrayList<>();

    @Override
    public void add(Listener listener) {
        listeners.add(Objects.requireNonNull(listener, "listener"));
    }

    @Override
    public void remove(Listener listener) {
        listeners.remove(listener);
    }

    @Override
    public void beforeHand() {
        for (Listener listener : listeners) {
            long started = dev.kuruma.core.perf.Timings.start();
            try {
                listener.beforeHand();
            } catch (RuntimeException e) {
                fail(listener, e);
            }
            dev.kuruma.core.perf.Timings.end("world/hand-before", started);
        }
    }

    @Override
    public void afterHand() {
        for (Listener listener : listeners) {
            long started = dev.kuruma.core.perf.Timings.start();
            try {
                listener.afterHand();
            } catch (RuntimeException e) {
                fail(listener, e);
            }
            dev.kuruma.core.perf.Timings.end("world/hand-after", started);
        }
    }

    @Override
    public boolean splitHands() {
        boolean split = false;
        for (Listener listener : listeners) {
            try {
                split |= listener.splitHands();
            } catch (RuntimeException e) {
                fail(listener, e);
            }
        }
        return split;
    }

    @Override
    public void handDrawn(boolean mainHand, net.minecraft.world.item.ItemStack item) {
        for (Listener listener : listeners) {
            long started = dev.kuruma.core.perf.Timings.start();
            try {
                listener.handDrawn(mainHand, item);
            } catch (RuntimeException e) {
                fail(listener, e);
            }
            dev.kuruma.core.perf.Timings.end("world/hand-drawn", started);
        }
    }

    private void fail(Listener listener, RuntimeException e) {
        LOGGER.error("A hand pass listener failed and is removed", e);
        listeners.remove(listener);
    }
}
