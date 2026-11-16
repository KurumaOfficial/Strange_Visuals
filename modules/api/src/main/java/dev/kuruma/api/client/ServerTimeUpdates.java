package dev.kuruma.api.client;

/**
 * Receives the server's time updates. {@code hooks} calls {@link #timeUpdate()} on the client
 * thread each time one is handled; the server sends one every 20 of its ticks.
 */
public interface ServerTimeUpdates {

    void timeUpdate();
}
