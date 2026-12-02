package dev.kuruma.features.world;

import dev.kuruma.api.client.Sounds;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.sounds.SoundSource;

/** A sound service that only writes down what it was asked to play. */
final class RecordingSounds implements Sounds {

    record Flat(String event, SoundSource category, float volume, float pitch) {
    }

    /**
     * A loop that writes down what it was told and moves like the game's: rises to its target and falls after
     * {@code fadeOut} by 0.05 a {@link #tick}, and has stopped once it has fallen.
     */
    static final class RecordedLoop implements Loop {
        final String event;
        final SoundSource category;
        final float start;
        float target;
        float level;
        int age;
        boolean fadedOut;
        boolean stoppedNow;
        boolean fallen;

        RecordedLoop(String event, SoundSource category, float start) {
            this.event = event;
            this.category = category;
            this.start = start;
            this.target = start;
        }

        /** One game tick of the sound engine, if it still plays. */
        void tick() {
            if (isStopped()) {
                return;
            }
            age++;
            float goal = fadedOut ? 0.0f : target;
            level = level < goal ? Math.min(goal, level + 0.05f) : Math.max(goal, level - 0.05f);
            if (fadedOut && level <= 0.0f) {
                fallen = true;
            }
        }

        /** Whether it is audible: begun and not yet stopped. */
        boolean sounds() {
            return !isStopped();
        }

        @Override
        public void fadeTo(float volume) {
            target = volume;
        }

        @Override
        public void fadeOut() {
            fadedOut = true;
        }

        @Override
        public void stopNow() {
            stoppedNow = true;
        }

        @Override
        public boolean isStopped() {
            return stoppedNow || fallen;
        }

        @Override
        public int ageTicks() {
            return age;
        }
    }

    final List<Flat> flats = new ArrayList<>();
    final List<RecordedLoop> loops = new ArrayList<>();

    /** One game tick for every loop. */
    void tick() {
        for (RecordedLoop loop : loops) {
            loop.tick();
        }
    }

    @Override
    public void play(String name, float volume, float pitch) {
    }

    @Override
    public void playFlat(String event, SoundSource category, float volume, float pitch) {
        flats.add(new Flat(event, category, volume, pitch));
    }

    @Override
    public Loop loop(String event, SoundSource category, float volume) {
        RecordedLoop loop = new RecordedLoop(event, category, volume);
        loops.add(loop);
        return loop;
    }

    @Override
    public void playWav(String name, float volumePercent) {
    }

    @Override
    public void playWavFile(Path file, float volumePercent) {
    }
}
