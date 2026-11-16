package dev.kuruma.api.client;

/** How fast the connected server is ticking, as measured by the client. */
public interface ServerTicks {

    /**
     * Ticks per second, at most 20. Measured from the time updates the server sends every 20
     * ticks, averaged over the last few; 20 until there are two of them.
     */
    float tps();
}
