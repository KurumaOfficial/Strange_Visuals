package dev.kuruma.api.client;

import java.nio.file.Path;
import net.minecraft.sounds.SoundSource;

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
     * One of the client's sounds ({@code sounds.json} events of the client's namespace) that is not placed in the world: it
     * comes from no point and does not weaken with distance, in the game's {@code category}, so that category's slider moves it.
     * The caller settles its own loudness by distance if it wants any. Client thread (ADR-0352).
     */
    void playFlat(String event, SoundSource category, float volume, float pitch);

    /** A recording of the client's namespace that loops, not placed in the world, from silence up to {@code volume}. Client thread. */
    Loop loop(String event, SoundSource category, float volume);

    /** A looping sound that fades in and out by its own ticks. */
    interface Loop {

        /** The volume it fades to, by a twentieth a tick. */
        void fadeTo(float volume);

        /** Fades to silence and stops itself. */
        void fadeOut();

        /** Stops at once. */
        void stopNow();

        /** Whether it has stopped. */
        boolean isStopped();

        /** How many game ticks it has been playing, from the one the sound engine first ticked it (ADR-0357). */
        int ageTicks();
    }

    /**
     * One of the client's WAV sounds ({@code assets/kuruma/wav/<name>.wav}) straight to the system's
     * audio, as style 2 plays its sounds: sample for sample, not through the game's mixer
     * or volume. Plays in the background; at most eight at once, the oldest waiting ones dropped.
     *
     * @param volumePercent 0-100, as a gain of 20·log10(volume/100) dB; 0 is silent
     */
    void playWav(String name, float volumePercent);

    /** A WAV file from disk, as {@link #playWav(String, float)}. */
    void playWavFile(Path file, float volumePercent);
}
