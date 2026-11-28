package dev.kuruma.menu.screens;

import dev.kuruma.render.FrameTexture;
import dev.kuruma.render.GifImage;
import dev.kuruma.render.GifPlayer;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * A GIF from the class path played as a screen's moving background (ADR-0171): every frame is
 * decoded in order, so none is lost, passed through the style's look and uploaded when it is due.
 * Playback starts with the first frame on the first draw and follows the wall clock; a frame shows
 * for its own delay ({@link #frameMillis}). The indexed file is kept for the session, the canvas and
 * texture for the life of the background ({@link #close()}).
 *
 * <p>A GIF that cannot be read is reported once with its cause; {@link #frame} then returns
 * {@code null} and the screen shows the gap.
 */
public final class MovingBackground implements AutoCloseable {

    /** Turns a composed frame into what is shown: {@code out} receives the pixels of {@code canvas}. */
    @FunctionalInterface
    public interface Look {
        void apply(int[] canvas, int[] out, int width, int height);
    }

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/start");
    private static final Map<String, GifImage> FILES = new ConcurrentHashMap<>();
    private static final Map<String, Boolean> FAILED = new ConcurrentHashMap<>();

    private final String resource;
    private final Look look;
    private GifPlayer player;
    private FrameTexture texture;
    private int[] shown;
    private int[] ends;
    private long start = -1;
    private int uploaded = -1;

    public MovingBackground(String resource, Look look) {
        this.resource = resource;
        this.look = look;
    }

    /**
     * How long a frame with {@code delayCentis} shows: the delay in milliseconds, at least 20; 100
     * for a frame without timing ({@code -1}).
     */
    public static int frameMillis(int delayCentis) {
        return delayCentis < 0 ? 100 : Math.max(20, delayCentis * 10);
    }

    /** The texture showing the frame due at {@code now}, or {@code null} if the GIF cannot be read. Render thread. */
    public FrameTexture frame(long now) {
        if (player == null && !open()) {
            return null;
        }
        if (start < 0) {
            start = now;
        }
        int due = frameAt(ends, (now - start) % ends[ends.length - 1]);
        int guard = player.image().frameCount();
        try {
            while (player.shown() != due && guard-- > 0) {
                player.step();
            }
        } catch (IllegalStateException e) {
            LOGGER.error("Background {} has a broken frame; it is no longer drawn", resource, e);
            FAILED.put(resource, Boolean.TRUE);
            player = null;
            return null;
        }
        if (uploaded != player.shown()) {
            look.apply(player.canvas(), shown, texture.width(), texture.height());
            texture.upload(shown);
            uploaded = player.shown();
        }
        return texture;
    }

    /** The frame showing {@code elapsed} milliseconds into a loop whose frames end at {@code ends}. */
    static int frameAt(int[] ends, long elapsed) {
        int low = 0;
        int high = ends.length - 1;
        while (low < high) {
            int middle = (low + high) >>> 1;
            if (elapsed < ends[middle]) {
                high = middle;
            } else {
                low = middle + 1;
            }
        }
        return low;
    }

    private boolean open() {
        if (FAILED.containsKey(resource)) {
            return false;
        }
        GifImage image = FILES.get(resource);
        if (image == null) {
            image = load(resource);
            if (image == null) {
                FAILED.put(resource, Boolean.TRUE);
                return false;
            }
            FILES.put(resource, image);
        }
        player = new GifPlayer(image);
        ends = new int[image.frameCount()];
        int total = 0;
        for (int i = 0; i < ends.length; i++) {
            total += frameMillis(image.frame(i).delayCentis());
            ends[i] = total;
        }
        shown = new int[image.width() * image.height()];
        texture = new FrameTexture(resource, image.width(), image.height());
        return true;
    }

    /** Reads and indexes {@code resource}; {@code null} with an error in the log when it cannot. */
    static GifImage load(String resource) {
        try (InputStream in = MovingBackground.class.getResourceAsStream(resource)) {
            if (in == null) {
                LOGGER.error("Background {} is missing", resource);
                return null;
            }
            return GifImage.read(in.readAllBytes());
        } catch (IOException | IllegalArgumentException e) {
            LOGGER.error("Background {} cannot be read", resource, e);
            return null;
        }
    }

    /** Frees the texture; a later {@link #frame} makes it again and goes on from the frame shown. */
    @Override
    public void close() {
        if (texture != null) {
            texture.close();
        }
        uploaded = -1;
    }
}
