package dev.kuruma.api.client;

/** The local player's jumps off the ground; listeners are told as the jump starts, client thread. */
public interface Jumps {

    void addListener(Runnable listener);

    void removeListener(Runnable listener);

    /** Called by the hooks module when the local player jumps. */
    void jumped();
}
