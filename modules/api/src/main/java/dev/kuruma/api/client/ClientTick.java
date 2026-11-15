package dev.kuruma.api.client;

/**
 * One client tick, as the game loop delivers it.
 *
 * <p>{@code hooks} calls {@link #tick()} once per client tick, twenty times a second, before the
 * world is rendered. The implementation runs every periodic job of the client in a fixed order:
 * features first, then the jobs that observe what they changed. It must not allocate.
 */
public interface ClientTick {

    void tick();
}
