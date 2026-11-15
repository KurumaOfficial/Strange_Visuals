package dev.kuruma.api.client;

/**
 * Time of day the client shows, regardless of what the server sends.
 *
 * <p>The feature writes, the packet hook reads. While inactive nothing is intercepted.
 */
public interface TimeOverride {

    boolean isActive();

    /** Day time in vanilla ticks: 0 sunrise, 6000 noon, 12000 sunset, 18000 midnight. */
    long dayTime();

    void set(boolean active, long dayTime);
}
