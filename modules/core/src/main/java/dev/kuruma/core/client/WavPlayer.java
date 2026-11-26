package dev.kuruma.core.client;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Plays overlapping WAV sounds and bounds the waiting queue during bursts of UI events. */
final class WavPlayer {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/sounds");
    private static final int VOICES = 8;
    private static final int WAITING_SOUNDS = 24;

    private final ThreadPoolExecutor worker = new ThreadPoolExecutor(VOICES, VOICES, 0, TimeUnit.SECONDS,
        new ArrayBlockingQueue<>(WAITING_SOUNDS), Thread.ofPlatform().name("Kuruma-WavPlayer").daemon().factory(),
        new ThreadPoolExecutor.DiscardOldestPolicy());

    void playResource(String name, float volumePercent) {
        String location = "/assets/kuruma/wav/" + name + ".wav";
        enqueue(location, volumePercent, () -> {
            InputStream stream = WavPlayer.class.getResourceAsStream(location);
            if (stream == null) {
                LOGGER.warn("Sound resource not found: {}", location);
            }
            return stream;
        });
    }

    void playFile(Path file, float volumePercent) {
        enqueue(file, volumePercent, () -> Files.isRegularFile(file) ? Files.newInputStream(file) : null);
    }

    private void enqueue(Object location, float volume, SoundSource source) {
        Runnable sound = () -> {
            try (InputStream stream = source.open()) {
                if (stream != null) {
                    try (var input = new BufferedInputStream(stream);
                         var audio = AudioSystem.getAudioInputStream(input)) {
                        startClip(audio, volume);
                    }
                }
            } catch (IOException | UnsupportedAudioFileException | LineUnavailableException | IllegalArgumentException failure) {
                LOGGER.warn("Failed to play sound {}", location, failure);
            }
        };
        try {
            worker.execute(sound);
        } catch (RejectedExecutionException full) {
            LOGGER.debug("Dropped a queued sound");
        }
    }

    private static void startClip(AudioInputStream audio, float volume) throws IOException, LineUnavailableException {
        Clip clip = AudioSystem.getClip();
        boolean playing = false;
        try {
            clip.open(audio);
            setGain(clip, volume);
            clip.addLineListener(event -> {
                if (LineEvent.Type.STOP.equals(event.getType())) {
                    clip.close();
                }
            });
            clip.start();
            playing = true;
        } finally {
            if (!playing) {
                clip.close();
            }
        }
    }

    private static void setGain(Clip clip, float volume) {
        var control = FloatControl.Type.MASTER_GAIN;
        if (clip.isControlSupported(control)) {
            FloatControl gain = (FloatControl) clip.getControl(control);
            float percent = Math.clamp(volume, 0f, 100f);
            float decibels = percent == 0f ? gain.getMinimum()
                : Math.clamp((float) (20.0 * Math.log10(percent / 100.0)), gain.getMinimum(), gain.getMaximum());
            gain.setValue(decibels);
        }
    }

    @FunctionalInterface
    private interface SoundSource {
        InputStream open() throws IOException;
    }
}
