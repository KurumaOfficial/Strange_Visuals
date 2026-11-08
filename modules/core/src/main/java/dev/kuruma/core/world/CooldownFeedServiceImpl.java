package dev.kuruma.core.world;

import dev.kuruma.api.world.CooldownEvent;
import dev.kuruma.api.world.CooldownFeedService;
import net.minecraft.resources.Identifier;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Consumer;

/**
 * Bounded cooldown-packet queue shared with the hooks mixin.
 */
public final class CooldownFeedServiceImpl implements CooldownFeedService {
    private static final int MAX_PENDING = 64;

    private final Queue<CooldownEvent> pending = new ConcurrentLinkedQueue<>();

    /**
     * Records one cooldown packet.
     *
     * @param group cooldown group
     * @param ticks duration in ticks
     */
    public void push(Identifier group, int ticks) {
        pending.add(new CooldownEvent(group, ticks, System.currentTimeMillis()));
        while (pending.size() > MAX_PENDING) {
            pending.poll();
        }
    }

    @Override
    public void drain(Consumer<CooldownEvent> consumer) {
        CooldownEvent event;
        while ((event = pending.poll()) != null) {
            consumer.accept(event);
        }
    }

    @Override
    public void clear() {
        pending.clear();
    }
}
