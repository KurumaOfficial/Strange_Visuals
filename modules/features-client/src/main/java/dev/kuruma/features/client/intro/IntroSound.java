package dev.kuruma.features.client.intro;

import it.unimi.dsi.fastutil.floats.FloatArrayList;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.CountDownLatch;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;
import net.minecraft.client.sounds.JOrbisAudioStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The intro's sound track (ADR-0475). The game's own sound engine only starts once the loading it hides is done, so
 * the track is decoded with the game's own Vorbis reader and played through Java's own audio line, on a thread of its
 * own: decoded as soon as the intro is claimed, started when its first frame is on the screen.
 */
final class IntroSound implements AutoCloseable {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/intro");
    private static final int CHUNK = 4096;

    private final String resource;
    private final float volume;
    private final CountDownLatch go = new CountDownLatch(1);
    private final Thread thread;
    private volatile boolean closed;

    IntroSound(String resource, float volume) {
        this.resource = resource;
        this.volume = volume;
        thread = new Thread(this::play, "kuruma-intro-sound");
        thread.setDaemon(true);
        thread.start();
    }

    /** The first frame is on the screen: the track starts. */
    void start() {
        go.countDown();
    }

    private void play() {
        try {
            FloatArrayList samples = new FloatArrayList();
            AudioFormat source;
            try (InputStream in = IntroSound.class.getResourceAsStream(resource)) {
                if (in == null) {
                    LOGGER.error("The intro sound {} is missing; the intro plays without it", resource);
                    return;
                }
                try (JOrbisAudioStream stream = new JOrbisAudioStream(in)) {
                    source = stream.getFormat();
                    while (stream.readChunk(samples::add)) {
                        if (closed) {
                            return;
                        }
                    }
                }
            }
            byte[] pcm = scaled(samples.elements(), samples.size(), volume);
            AudioFormat format = new AudioFormat(source.getSampleRate(), 16, source.getChannels(), true, false);
            go.await();
            if (closed) {
                return;
            }
            out(pcm, format);
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
        } catch (IOException | LineUnavailableException | IllegalArgumentException | SecurityException e) {
            LOGGER.warn("The intro sound cannot be played; the intro plays without it", e);
        }
    }

    /** Little-endian 16-bit samples from the reader's -1..1 floats, each times {@code volume}. */
    static byte[] scaled(float[] samples, int count, float volume) {
        byte[] pcm = new byte[count * 2];
        for (int i = 0; i < count; i++) {
            int sample = Math.clamp(Math.round(samples[i] * volume * Short.MAX_VALUE), Short.MIN_VALUE, Short.MAX_VALUE);
            pcm[i * 2] = (byte) sample;
            pcm[i * 2 + 1] = (byte) (sample >> 8);
        }
        return pcm;
    }

    private void out(byte[] pcm, AudioFormat format) throws LineUnavailableException {
        SourceDataLine line = AudioSystem.getSourceDataLine(format);
        line.open(format);
        try {
            line.start();
            for (int offset = 0; offset < pcm.length && !closed; offset += CHUNK) {
                line.write(pcm, offset, Math.min(CHUNK, pcm.length - offset));
            }
            if (!closed) {
                line.drain();
            }
        } finally {
            line.stop();
            line.close();
        }
    }

    @Override
    public void close() {
        closed = true;
        go.countDown();
    }
}
