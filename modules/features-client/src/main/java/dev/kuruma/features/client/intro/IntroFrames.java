package dev.kuruma.features.client.intro;

import com.mojang.blaze3d.platform.NativeImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Reads the intro's frames ahead of the screen on a thread of its own (ADR-0475), so the render thread only hands
 * the newest ready picture to the texture. A frame the screen has already passed is not read at all; a few frames
 * wait ready at most.
 */
final class IntroFrames implements AutoCloseable {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/intro");
    private static final int AHEAD = 6;

    record Frame(int index, NativeImage image) {}

    private final String folder;
    private final int count;
    private final ArrayBlockingQueue<Frame> ready = new ArrayBlockingQueue<>(AHEAD);
    private final Thread thread;
    private volatile int wanted;
    private volatile boolean closed;

    IntroFrames(String folder, int count) {
        this.folder = folder;
        this.count = count;
        thread = new Thread(this::read, "kuruma-intro-frames");
        thread.setDaemon(true);
        thread.start();
    }

    /** The newest frame read at or before {@code index}, or {@code null} for none yet; the caller owns it. */
    Frame take(int index) {
        wanted = index;
        Frame best = null;
        Frame head;
        while ((head = ready.peek()) != null && head.index() <= index) {
            ready.poll();
            if (best != null) {
                best.image().close();
            }
            best = head;
        }
        return best;
    }

    private void read() {
        try {
            for (int index = 0; index < count && !closed; index++) {
                index = Math.max(index, wanted);
                NativeImage image = decode(index);
                if (image == null) {
                    return;
                }
                Frame frame = new Frame(index, image);
                while (!ready.offer(frame, 50, TimeUnit.MILLISECONDS)) {
                    if (closed) {
                        image.close();
                        return;
                    }
                }
            }
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
        } finally {
            if (closed) {
                drain();
            }
        }
    }

    private NativeImage decode(int index) {
        String path = folder + String.format("%03d.png", index);
        try (InputStream in = IntroFrames.class.getResourceAsStream(path)) {
            if (in == null) {
                LOGGER.error("The intro frame {} is missing; the intro holds the last frame it has", path);
                return null;
            }
            return NativeImage.read(NativeImage.Format.RGBA, in);
        } catch (IOException e) {
            LOGGER.error("The intro frame {} cannot be read; the intro holds the last frame it has", path, e);
            return null;
        }
    }

    private void drain() {
        Frame frame;
        while ((frame = ready.poll()) != null) {
            frame.image().close();
        }
    }

    @Override
    public void close() {
        closed = true;
        thread.interrupt();
        try {
            thread.join(500L);
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
        }
        drain();
    }
}
