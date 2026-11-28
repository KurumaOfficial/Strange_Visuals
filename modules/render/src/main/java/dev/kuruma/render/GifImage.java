package dev.kuruma.render;

import java.util.ArrayList;
import java.util.List;

/**
 * A GIF file read into memory and indexed: the size of its logical screen and, for every frame,
 * where it lies, how long it shows, how it is disposed of, its colours and where its compressed
 * pixels start. Nothing is decompressed here; {@link GifPlayer} decodes the frames one after the
 * other. Immutable and safe to share between threads.
 *
 * <p>Read by the GIF89a specification: the global and local colour tables, the graphic control
 * extension (delay, disposal, transparent index), interlaced frames. Other extensions are skipped.
 */
public final class GifImage {

    /** Disposal methods of the graphic control extension. */
    public static final int DISPOSE_NONE = 0;
    public static final int DISPOSE_KEEP = 1;
    public static final int DISPOSE_BACKGROUND = 2;
    public static final int DISPOSE_PREVIOUS = 3;

    /**
     * One frame: its rectangle, colours, transparency, delay and disposal, and where its data starts.
     * The delay is in hundredths of a second, {@code -1} when the frame has no graphic control
     * extension.
     */
    public record Frame(int x, int y, int width, int height, boolean interlaced, int[] palette,
                        int transparent, int delayCentis, int disposal, int dataOffset) {
    }

    private final byte[] data;
    private final int width;
    private final int height;
    private final List<Frame> frames;
    private final int largestFrame;

    private GifImage(byte[] data, int width, int height, List<Frame> frames) {
        this.data = data;
        this.width = width;
        this.height = height;
        this.frames = List.copyOf(frames);
        int largest = 0;
        for (Frame frame : frames) {
            largest = Math.max(largest, frame.width() * frame.height());
        }
        this.largestFrame = largest;
    }

    /**
     * Indexes the GIF in {@code bytes}, which the image keeps; the caller must not change them.
     *
     * @throws IllegalArgumentException if the bytes are not a GIF or end early
     */
    public static GifImage read(byte[] bytes) {
        Reader in = new Reader(bytes);
        String signature = in.ascii(6);
        if (!signature.equals("GIF89a") && !signature.equals("GIF87a")) {
            throw new IllegalArgumentException("Not a GIF: " + signature);
        }
        int width = in.u16();
        int height = in.u16();
        int flags = in.u8();
        in.u8(); // background colour index: disposal to the background clears to transparent
        in.u8(); // pixel aspect ratio
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("GIF logical screen is empty: " + width + "x" + height);
        }
        int[] global = (flags & 0x80) != 0 ? in.palette(2 << (flags & 7)) : null;
        List<Frame> frames = new ArrayList<>();
        int delay = -1;
        int disposal = DISPOSE_NONE;
        int transparent = -1;
        while (true) {
            int block = in.u8();
            if (block == 0x3B) {
                break;
            }
            if (block == 0x21) {
                int label = in.u8();
                if (label == 0xF9) {
                    int size = in.u8();
                    int start = in.position();
                    int packed = in.u8();
                    delay = in.u16();
                    int index = in.u8();
                    disposal = packed >> 2 & 7;
                    transparent = (packed & 1) != 0 ? index : -1;
                    in.seek(start + size);
                }
                in.skipSubBlocks();
            } else if (block == 0x2C) {
                int x = in.u16();
                int y = in.u16();
                int w = in.u16();
                int h = in.u16();
                int packed = in.u8();
                int[] palette = (packed & 0x80) != 0 ? in.palette(2 << (packed & 7)) : global;
                if (palette == null) {
                    throw new IllegalArgumentException("GIF frame " + frames.size() + " has no colour table");
                }
                int dataOffset = in.position();
                in.u8(); // LZW minimum code size, read again when decoding
                in.skipSubBlocks();
                frames.add(new Frame(x, y, w, h, (packed & 0x40) != 0, palette, transparent, delay, disposal, dataOffset));
                delay = -1;
                disposal = DISPOSE_NONE;
                transparent = -1;
            } else {
                throw new IllegalArgumentException("Unknown GIF block 0x" + Integer.toHexString(block)
                    + " at " + (in.position() - 1));
            }
        }
        if (frames.isEmpty()) {
            throw new IllegalArgumentException("GIF has no frames");
        }
        return new GifImage(bytes, width, height, frames);
    }

    /** Width of the logical screen in pixels. */
    public int width() {
        return width;
    }

    /** Height of the logical screen in pixels. */
    public int height() {
        return height;
    }

    public int frameCount() {
        return frames.size();
    }

    public Frame frame(int index) {
        return frames.get(index);
    }

    byte[] data() {
        return data;
    }

    /** Pixels of the largest frame rectangle: the size of a decode buffer. */
    int largestFrame() {
        return largestFrame;
    }

    /** A cursor over the file's bytes that fails clearly when the file ends early. */
    private static final class Reader {
        private final byte[] bytes;
        private int at;

        Reader(byte[] bytes) {
            this.bytes = bytes;
        }

        int position() {
            return at;
        }

        void seek(int position) {
            at = position;
        }

        int u8() {
            if (at >= bytes.length) {
                throw new IllegalArgumentException("GIF ends early at " + at);
            }
            return bytes[at++] & 0xFF;
        }

        int u16() {
            int low = u8();
            return low | u8() << 8;
        }

        String ascii(int count) {
            StringBuilder text = new StringBuilder(count);
            for (int i = 0; i < count; i++) {
                text.append((char) u8());
            }
            return text.toString();
        }

        int[] palette(int entries) {
            int[] colours = new int[entries];
            for (int i = 0; i < entries; i++) {
                int r = u8();
                int g = u8();
                int b = u8();
                colours[i] = 0xFF000000 | r << 16 | g << 8 | b;
            }
            return colours;
        }

        void skipSubBlocks() {
            while (true) {
                int size = u8();
                if (size == 0) {
                    return;
                }
                at += size;
            }
        }
    }
}
