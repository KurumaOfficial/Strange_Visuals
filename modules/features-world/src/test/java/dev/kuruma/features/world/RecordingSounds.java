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

    /** A loop that writes down what it was told. */
    static final class RecordedLoop implements Loop {
        final String event;
        final SoundSource category;
        final float start;
        float target;
        boolean fadedOut;
        boolean stoppedNow;

        RecordedLoop(String event, SoundSource category, float start) {
            this.event = event;
            this.category = category;
            this.start = start;
            this.target = start;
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
            return stoppedNow;
        }
    }

    final List<Flat> flats = new ArrayList<>();
    final List<RecordedLoop> loops = new ArrayList<>();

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
