package dev.kuruma.api.client;

import java.util.List;

/** Short messages shown in the corner: a feature switched on, a config reloaded, and so on. */
public interface Notifications {

    /** Queues a message; the oldest one is dropped when the queue is full. Client thread only. */
    void push(String message);

    /**
     * Messages still on screen, oldest first.
     *
     * <p>The list is prepared by the implementation and handed out as is, so drawing a frame does not
     * allocate. Callers must not modify it.
     */
    List<String> visible();
}
