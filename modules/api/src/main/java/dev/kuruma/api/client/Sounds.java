package dev.kuruma.api.client;

/**
 * Plays the client's own sounds, by their name in {@code assets/kuruma/sounds.json} (for example
 * {@code click} or {@code kill_sounds/whii}). As in the reference, a sound is played at the
 * player's position among block sounds, and only while in a world.
 */
public interface Sounds {

    void play(String name, float volume, float pitch);

    default void play(String name) {
        play(name, 1, 1);
    }
}
