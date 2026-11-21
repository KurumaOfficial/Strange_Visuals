package dev.kuruma.api.client;

import java.nio.file.Path;

/** The client's sounds. */
public interface Sounds {

    enum InterfaceEvent {
        MENU_OPEN, MENU_CLOSE, MODULE_ENABLE, MODULE_DISABLE, FRIEND_ADD, FRIEND_REMOVE,
        GROUP_OPEN, FAVOURITE_ADD, CATEGORY_SWITCH, TOGGLE_ON, TOGGLE_OFF;

        public static InterfaceEvent toggle(boolean enabled) {
            return enabled ? TOGGLE_ON : TOGGLE_OFF;
        }
    }

    /** Whether the interface profile controls these sounds, including when its output is muted. */
    default boolean interfaceProfileActive() {
        return false;
    }

    /** Plays a configured interface cue. Returns true when the profile owns the event. */
    default boolean playInterface(InterfaceEvent event) {
        return false;
    }

    /** One of the client's sounds through the game, at the player; client thread. */
    void play(String name, float volume, float pitch);

    default void play(String name) {
        play(name, 1, 1);
    }

    /**
     * One of the client's WAV sounds ({@code assets/kuruma/wav/<name>.wav}) straight to the system's
     * audio, as Strange Visuals plays its sounds: sample for sample, not through the game's mixer
     * or volume. Plays in the background; at most eight at once, the oldest waiting ones dropped.
     *
     * @param volumePercent 0-100, as a gain of 20·log10(volume/100) dB; 0 is silent
     */
    void playWav(String name, float volumePercent);

    /** A WAV file from disk, as {@link #playWav(String, float)}. */
    void playWavFile(Path file, float volumePercent);
}
