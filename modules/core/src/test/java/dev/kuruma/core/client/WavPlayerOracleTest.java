package dev.kuruma.core.client;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;
import java.util.function.BooleanSupplier;
import javax.sound.sampled.AudioFileFormat;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * The oracle of the sound player (ADR-0131): what is done to the Java Sound clips - the gain for
 * each volume, the order of open, listener, start and close, the threads, which sounds of a full
 * queue play - recorded from the earlier player and compared with the current one.
 */
final class WavPlayerOracleTest {

    private static final float[] VOLUMES = {-10f, 0f, 1.0E-4f, 0.01f, 0.5f, 1f, 10f, 33.3f, 50f, 72.5f, 99.99f, 100f, 250f,
        Float.NaN, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.MIN_VALUE};

    @TempDir
    Path folder;

    @Test
    void playsAsTheEarlierPlayerDid() throws Exception {
        String property = "javax.sound.sampled.Clip";
        String previous = System.getProperty(property);
        System.setProperty(property, RecordingMixerProvider.class.getName() + "#" + RecordingMixerProvider.NAME);
        try {
            verifyPlayback();
        } finally {
            RecordingMixerProvider.withGain = true;
            RecordingMixerProvider.failOpen = false;
            RecordingMixerProvider.openGate = null;
            RecordingMixerProvider.CLIPS.clear();
            if (previous == null) {
                System.clearProperty(property);
            } else {
                System.setProperty(property, previous);
            }
        }
    }

    private void verifyPlayback() throws Exception {
        OracleTrace trace = new OracleTrace();
        Path small = wav("small.wav", 37);

        for (float volume : VOLUMES) {
            trace.line("resource function_on volume", volume);
            single(trace, player -> player.playResource("function_on", volume), true);
            trace.line("file small volume", volume);
            single(trace, player -> player.playFile(small, volume), true);
        }
        for (String name : List.of("function_off", "friend_remove", "off")) {
            trace.line("resource", name);
            single(trace, player -> player.playResource(name, 64f), true);
        }

        trace.line("missing resource");
        single(trace, player -> player.playResource("no_such_sound", 50f), false);
        trace.line("missing file");
        single(trace, player -> player.playFile(folder.resolve("absent.wav"), 50f), false);
        trace.line("a folder");
        single(trace, player -> player.playFile(folder, 50f), false);
        Path junk = folder.resolve("junk.wav");
        Files.write(junk, new byte[] {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20});
        trace.line("not a sound");
        single(trace, player -> player.playFile(junk, 50f), false);

        RecordingMixerProvider.withGain = false;
        trace.line("no gain control");
        single(trace, player -> player.playFile(small, 50f), true);
        RecordingMixerProvider.withGain = true;

        RecordingMixerProvider.failOpen = true;
        trace.line("open fails");
        single(trace, player -> player.playFile(small, 50f), false);
        RecordingMixerProvider.failOpen = false;
        await(() -> RecordingMixerProvider.CLIPS.stream().allMatch(c -> c.events.contains("close")));
        for (RecordingMixerProvider.RecordedClip clip : RecordingMixerProvider.CLIPS) {
            trace.line("clip", String.join(" | ", clip.events));
        }
        RecordingMixerProvider.CLIPS.clear();

        queue(trace);
        trace.verify("wav-player");
    }

    private interface Play {
        void play(WavPlayer player);
    }

    /** One sound on a fresh player: what happens until it starts, then after it stops. */
    private void single(OracleTrace trace, Play play, boolean starts) throws InterruptedException {
        RecordingMixerProvider.CLIPS.clear();
        WavPlayer player = new WavPlayer();
        play.play(player);
        if (starts) {
            await(() -> !RecordingMixerProvider.CLIPS.isEmpty() && RecordingMixerProvider.CLIPS.get(0).started);
        } else {
            Thread.sleep(300);
        }
        trace.line("clips", RecordingMixerProvider.CLIPS.size());
        for (RecordingMixerProvider.RecordedClip clip : RecordingMixerProvider.CLIPS) {
            trace.line("before stop", String.join(" | ", clip.events));
            StringBuilder gains = new StringBuilder();
            for (Float value : clip.gain.values) {
                gains.append(OracleTrace.word(value)).append(' ');
            }
            trace.line("gain set", gains.toString().trim());
            if (clip.started) {
                clip.stop();
                trace.line("after stop", String.join(" | ", clip.events));
            }
        }
    }

    /** Forty sounds while every playing thread is held: which of them are played. */
    private void queue(OracleTrace trace) throws Exception {
        List<Path> files = new ArrayList<>();
        for (int i = 1; i <= 40; i++) {
            files.add(wav("queued" + i + ".wav", 100 + i));
        }
        Semaphore gate = new Semaphore(0);
        RecordingMixerProvider.openGate = gate;
        WavPlayer player = new WavPlayer();
        for (Path file : files) {
            player.playFile(file, 50f);
        }
        await(() -> RecordingMixerProvider.CLIPS.size() >= 8);
        Thread.sleep(300);
        trace.line("held clips", RecordingMixerProvider.CLIPS.size());
        gate.release(1000);
        await(() -> RecordingMixerProvider.CLIPS.size() >= 32 && RecordingMixerProvider.CLIPS.stream().allMatch(c -> c.started));
        Thread.sleep(300);
        RecordingMixerProvider.openGate = null;
        List<Long> played = new ArrayList<>();
        for (RecordingMixerProvider.RecordedClip clip : RecordingMixerProvider.CLIPS) {
            played.add(clip.frames - 100);
        }
        played.sort(null);
        trace.line("played", played);
        RecordingMixerProvider.CLIPS.clear();
    }

    private Path wav(String name, int frames) throws IOException {
        AudioFormat format = new AudioFormat(8000f, 8, 1, true, false);
        byte[] data = new byte[frames];
        for (int i = 0; i < frames; i++) {
            data[i] = (byte) (i * 7);
        }
        Path file = folder.resolve(name);
        try (AudioInputStream stream = new AudioInputStream(new ByteArrayInputStream(data), format, frames)) {
            AudioSystem.write(stream, AudioFileFormat.Type.WAVE, file.toFile());
        }
        return file;
    }

    private static void await(BooleanSupplier condition) throws InterruptedException {
        long end = System.nanoTime() + 10_000_000_000L;
        while (!condition.getAsBoolean()) {
            assertTrue(System.nanoTime() < end, "timed out");
            Thread.sleep(5);
        }
    }
}
