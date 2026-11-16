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

/**
 * Plays WAV sounds on the system's audio lines, as Strange Visuals does: each on a clip of its own,
 * its master gain set to 20·log10(volume/100) dB (the line's least gain for 0), on up to eight
 * background threads with 24 waiting, the oldest waiting dropped when more come.
 */
final class WavPlayer {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/sounds");

    private final ThreadPoolExecutor executor = new ThreadPoolExecutor(8, 8, 0L, TimeUnit.MILLISECONDS,
        new ArrayBlockingQueue<>(24), runnable -> {
            Thread thread = new Thread(runnable, "Kuruma-WavPlayer");
            thread.setDaemon(true);
            return thread;
        }, new ThreadPoolExecutor.DiscardOldestPolicy());

    void playResource(String name, float volumePercent) {
        String path = "/assets/kuruma/wav/" + name + ".wav";
        submit(() -> {
            try (InputStream stream = WavPlayer.class.getResourceAsStream(path)) {
                if (stream == null) {
                    LOGGER.warn("Sound resource not found: {}", path);
                    return;
                }
                play(stream, volumePercent);
            } catch (IOException | UnsupportedAudioFileException | LineUnavailableException | IllegalArgumentException e) {
                LOGGER.warn("Failed to play sound {}", path, e);
            }
        });
    }

    void playFile(Path file, float volumePercent) {
        submit(() -> {
            if (!Files.isRegularFile(file)) {
                return;
            }
            try (InputStream stream = Files.newInputStream(file)) {
                play(stream, volumePercent);
            } catch (IOException | UnsupportedAudioFileException | LineUnavailableException | IllegalArgumentException e) {
                LOGGER.warn("Failed to play sound {}", file, e);
            }
        });
    }

    private void submit(Runnable task) {
        try {
            executor.execute(task);
        } catch (RejectedExecutionException e) {
            LOGGER.debug("Dropped a queued sound");
        }
    }

    private static void play(InputStream raw, float volumePercent)
        throws IOException, UnsupportedAudioFileException, LineUnavailableException {
        try (BufferedInputStream buffered = new BufferedInputStream(raw);
             AudioInputStream audio = AudioSystem.getAudioInputStream(buffered)) {
            Clip clip = AudioSystem.getClip();
            boolean started = false;
            try {
                clip.open(audio);
                if (clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
                    FloatControl gain = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
                    float volume = Math.max(0f, Math.min(100f, volumePercent));
                    if (volume == 0f) {
                        gain.setValue(gain.getMinimum());
                    } else {
                        float db = (float) (20.0 * Math.log10(volume / 100.0));
                        gain.setValue(Math.max(gain.getMinimum(), Math.min(gain.getMaximum(), db)));
                    }
                }
                clip.addLineListener(event -> {
                    if (event.getType() == LineEvent.Type.STOP) {
                        clip.close();
                    }
                });
                clip.start();
                started = true;
            } finally {
                if (!started) {
                    clip.close();
                }
            }
        }
    }
}
