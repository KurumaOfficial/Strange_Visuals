package dev.kuruma.api.world;

import java.util.function.Consumer;

/**
 * Client-side feed of item-cooldown packets.
 *
 * <p>The hooks mixin pushes events on the client thread; features drain the queue once per tick.
 * The queue is bounded so an idle disabled feature cannot grow it without limit.</p>
 */
public interface CooldownFeedService {
    /**
     * Drains all pending events in receive order.
     *
     * @param consumer event consumer
     */
    void drain(Consumer<CooldownEvent> consumer);

    /**
     * Discards all pending events.
     */
    void clear();
}
