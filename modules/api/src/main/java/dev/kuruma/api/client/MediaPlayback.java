package dev.kuruma.api.client;

import net.minecraft.resources.Identifier;

/**
 * What the computer is playing, from the computer's media controls (ADR-0461): on Windows the global media transport
 * controls, elsewhere nothing. The contract has no platform types; a media widget reads {@link #track()} in its frame
 * and never waits on the platform.
 *
 * <p>The service reads the platform only while someone holds it: a widget calls {@link #acquire()} when it starts
 * showing and {@link #release()} when it stops. Held by nobody, it costs nothing.
 */
public interface MediaPlayback {

    /** The state last read; the same object until the state changes, {@link Track#NONE} when nothing plays. */
    Track track();

    /**
     * The current track's cover art as a texture, or {@code null} when the track has none. Call on the render thread:
     * a new cover is uploaded here, once per track.
     */
    Identifier cover();

    /** Whether this platform can report media at all; when not, {@link #track()} stays {@link Track#NONE}. */
    boolean supported();

    /** Starts (or keeps) reading the platform for one more holder. */
    void acquire();

    /** Ends one holder's interest; the last one stops the reading. */
    void release();

    /** Asks the current player to do something; ignored without one. */
    void command(Command command);

    enum Command {
        TOGGLE,
        NEXT,
        PREVIOUS
    }

    /**
     * One reading of the player.
     *
     * @param position playback position in milliseconds at {@code sampledNanos}
     * @param duration track length in milliseconds, 0 when unknown (a stream)
     * @param sampledNanos {@link System#nanoTime()} when the position was read
     */
    record Track(boolean present, String title, String artist, String album, long position, long duration,
        boolean playing, long sampledNanos) {

        public static final Track NONE = new Track(false, "", "", "", 0, 0, false, 0);

        /** The position at {@code nowNanos}: it runs on while playing, clamped to the length when known. */
        public long positionAt(long nowNanos) {
            if (!playing) {
                return position;
            }
            long at = position + Math.max(0, nowNanos - sampledNanos) / 1_000_000;
            return duration > 0 ? Math.min(at, duration) : at;
        }
    }
}
