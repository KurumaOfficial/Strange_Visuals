package dev.kuruma.features.visuals;

import dev.kuruma.api.client.Sounds;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.sounds.SoundSource;

/** A sound service that only writes down what it was asked to play. */
final class RecordingSounds implements Sounds {

    record Flat(String event, SoundSource category, float volume, float pitch) {
    }

    final List<Flat> flats = new ArrayList<>();

    @Override
    public void play(String name, float volume, float pitch) {
    }

    @Override
    public void playFlat(String event, SoundSource category, float volume, float pitch) {
        flats.add(new Flat(event, category, volume, pitch));
    }

    @Override
    public Loop loop(String event, SoundSource category, float volume) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void playWav(String name, float volumePercent) {
    }

    @Override
    public void playWavFile(Path file, float volumePercent) {
    }
}
