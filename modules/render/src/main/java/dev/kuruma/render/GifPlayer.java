package dev.kuruma.render;

import dev.kuruma.render.GifImage.Frame;
import java.util.Arrays;

/**
 * Plays a {@link GifImage} frame by frame onto a canvas of its logical screen, as the GIF89a
 * specification composes it: each frame's opaque pixels are laid over what the previous frames left
 * after their disposal (kept, cleared to transparent, or put back as they were). The canvas starts
 * transparent.
 *
 * <p>Every buffer is made once, so stepping allocates nothing. Not thread-safe.
 */
public final class GifPlayer {

    private static final int MAX_CODES = 4096;

    private final GifImage image;
    private final int[] canvas;
    private final int[] saved;
    private final byte[] indices;
    private final short[] prefix = new short[MAX_CODES];
    private final byte[] suffix = new byte[MAX_CODES];
    private final byte[] stack = new byte[MAX_CODES + 1];
    private int shown = -1;

    public GifPlayer(GifImage image) {
        this.image = image;
        int pixels = image.width() * image.height();
        canvas = new int[pixels];
        saved = new int[pixels];
        indices = new byte[Math.max(1, image.largestFrame())];
    }

    public GifImage image() {
        return image;
    }

    /** The composed picture, ARGB, row by row from the top; read only. */
    public int[] canvas() {
        return canvas;
    }

    /** The frame the canvas shows, {@code -1} before the first step. */
    public int shown() {
        return shown;
    }

    /** Back to before the first frame: the canvas transparent. */
    public void reset() {
        Arrays.fill(canvas, 0);
        shown = -1;
    }

    /**
     * Shows the next frame: disposes of the one shown, then decodes the next over it. After the
     * last frame the animation starts again from a transparent canvas.
     *
     * @throws IllegalStateException if the frame's compressed data is broken
     */
    public void step() {
        int next = shown + 1;
        if (next >= image.frameCount()) {
            reset();
            next = 0;
        } else if (shown >= 0) {
            dispose(image.frame(shown));
        }
        Frame frame = image.frame(next);
        if (frame.disposal() == GifImage.DISPOSE_PREVIOUS) {
            System.arraycopy(canvas, 0, saved, 0, canvas.length);
        }
        int count = frame.width() * frame.height();
        decode(frame, count);
        compose(frame);
        shown = next;
    }

    private void dispose(Frame frame) {
        if (frame.disposal() == GifImage.DISPOSE_BACKGROUND) {
            int width = image.width();
            int right = Math.min(width, frame.x() + frame.width());
            int bottom = Math.min(image.height(), frame.y() + frame.height());
            for (int y = frame.y(); y < bottom; y++) {
                if (frame.x() < right) {
                    Arrays.fill(canvas, y * width + frame.x(), y * width + right, 0);
                }
            }
        } else if (frame.disposal() == GifImage.DISPOSE_PREVIOUS) {
            System.arraycopy(saved, 0, canvas, 0, canvas.length);
        }
    }

    private void compose(Frame frame) {
        int width = image.width();
        int height = image.height();
        int[] palette = frame.palette();
        int transparent = frame.transparent();
        int frameWidth = frame.width();
        int frameHeight = frame.height();
        for (int row = 0; row < frameHeight; row++) {
            int y = frame.y() + (frame.interlaced() ? interlacedRow(row, frameHeight) : row);
            if (y >= height) {
                continue;
            }
            int source = row * frameWidth;
            int target = y * width;
            for (int column = 0; column < frameWidth; column++) {
                int x = frame.x() + column;
                int index = indices[source + column] & 0xFF;
                if (index == transparent || x >= width) {
                    continue;
                }
                canvas[target + x] = index < palette.length ? palette[index] : 0xFF000000;
            }
        }
    }

    /** The image row of the {@code row}-th stored row of an interlaced frame {@code height} high. */
    static int interlacedRow(int row, int height) {
        int pass1 = (height + 7) / 8;
        if (row < pass1) {
            return row * 8;
        }
        row -= pass1;
        int pass2 = (height + 3) / 8;
        if (row < pass2) {
            return 4 + row * 8;
        }
        row -= pass2;
        int pass3 = (height + 1) / 4;
        if (row < pass3) {
            return 2 + row * 4;
        }
        row -= pass3;
        return 1 + row * 2;
    }

    /**
     * Decompresses the frame's LZW data into {@link #indices}: {@code count} colour indices. Data
     * that ends before the last pixel leaves the rest as index 0, as the reference decoder does.
     */
    private void decode(Frame frame, int count) {
        byte[] data = image.data();
        int at = frame.dataOffset();
        int minimum = data[at++] & 0xFF;
        if (minimum < 1 || minimum > 11) {
            throw new IllegalStateException("GIF frame has LZW code size " + minimum);
        }
        int clear = 1 << minimum;
        int end = clear + 1;
        int size = minimum + 1;
        int mask = (1 << size) - 1;
        int available = clear + 2;
        int previous = -1;
        int first = 0;
        int bits = 0;
        int buffer = 0;
        int blockLeft = 0;
        int out = 0;
        for (int code = 0; code < clear; code++) {
            prefix[code] = -1;
            suffix[code] = (byte) code;
        }
        decoding:
        while (out < count) {
            while (bits < size) {
                if (blockLeft == 0) {
                    blockLeft = at < data.length ? data[at++] & 0xFF : 0;
                    if (blockLeft == 0) {
                        break decoding;
                    }
                }
                buffer |= (data[at++] & 0xFF) << bits;
                bits += 8;
                blockLeft--;
            }
            int code = buffer & mask;
            buffer >>>= size;
            bits -= size;
            if (code == clear) {
                size = minimum + 1;
                mask = (1 << size) - 1;
                available = clear + 2;
                previous = -1;
                continue;
            }
            if (code == end) {
                break;
            }
            if (previous == -1) {
                if (code >= clear) {
                    throw new IllegalStateException("GIF frame starts with code " + code);
                }
                indices[out++] = (byte) code;
                previous = code;
                first = code;
                continue;
            }
            int current = code;
            int depth = 0;
            if (code >= available) {
                if (code > available) {
                    throw new IllegalStateException("GIF frame has code " + code + " beyond " + available);
                }
                stack[depth++] = (byte) first;
                current = previous;
            }
            while (current >= clear) {
                stack[depth++] = suffix[current];
                current = prefix[current];
            }
            first = suffix[current] & 0xFF;
            stack[depth++] = (byte) first;
            while (depth > 0 && out < count) {
                indices[out++] = stack[--depth];
            }
            if (available < MAX_CODES) {
                prefix[available] = (short) previous;
                suffix[available] = (byte) first;
                available++;
                if (available == mask + 1 && size < 12) {
                    size++;
                    mask = (1 << size) - 1;
                }
            }
            previous = code;
        }
        if (out < count) {
            Arrays.fill(indices, out, count, (byte) 0);
        }
    }
}
