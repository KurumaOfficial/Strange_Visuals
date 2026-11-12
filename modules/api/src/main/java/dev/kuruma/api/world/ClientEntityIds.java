package dev.kuruma.api.world;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Allocator for client-only entity IDs.
 *
 * <p>Server entity IDs are positive. A client-only entity that uses the same positive range can
 * shadow a server entity, so a later {@code ClientboundSetEntityDataPacket} is applied to the local
 * entity and may fail with an incompatible data-item type. This allocator hands out IDs from the
 * negative range, starting at {@link Integer#MIN_VALUE}, which vanilla never sends for server
 * entities.</p>
 */
public final class ClientEntityIds {
    private static final AtomicInteger NEXT = new AtomicInteger(Integer.MIN_VALUE);

    private ClientEntityIds() {
    }

    /**
     * Allocates an unused negative entity ID.
     *
     * @return negative entity ID
     */
    public static int allocate() {
        return NEXT.getAndIncrement();
    }
}
