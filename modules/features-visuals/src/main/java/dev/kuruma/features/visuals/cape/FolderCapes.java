package dev.kuruma.features.visuals.cape;

import com.mojang.blaze3d.platform.NativeImage;
import dev.kuruma.render.GifImage;
import dev.kuruma.render.GifPlayer;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;
import java.util.zip.CRC32;

/**
 * The player's own capes: the PNG and GIF pictures in a folder (ADR-0233), as the reference's capes
 * folder takes them. A picture is a cape when it is laid out like the game's capes - 64 by 32 in any
 * enlargement - or is just the cape's 22 by 17 area in a whole-number enlargement; a GIF is the same
 * with every frame, each shown for its own delay. Anything else is left out of the list.
 */
public final class FolderCapes {

    /** What a GIF frame shows for when it gives no usable delay, and the least it is trusted to ask. */
    private static final int DEFAULT_DELAY = 50;
    private static final int MIN_DELAY = 20;
    /** The most pixels of every frame of one GIF together. */
    private static final long MAX_PIXELS = 16_000_000L;

    /** A cape file: {@code id} is a valid cosmetic id, {@code name} the file's name without its extension. */
    public record Cape(String id, String name, Path file, boolean animated, int width, int height) {
    }

    private FolderCapes() {
    }

    /** Whether a picture of {@code width} by {@code height} is a cape's layout or its 22 by 17 area. */
    public static boolean fits(int width, int height) {
        if (width <= 0 || height <= 0) {
            return false;
        }
        return width * 32L == height * 64L || width % 22 == 0 && height == width / 22 * 17;
    }

    /** The capes in {@code folder}, by name without regard to case; none when it is missing. */
    public static List<Cape> scan(Path folder) {
        if (!Files.isDirectory(folder)) {
            return List.of();
        }
        List<Path> files;
        try (Stream<Path> list = Files.list(folder)) {
            files = list.filter(Files::isRegularFile).sorted(Comparator.comparing(
                (Path p) -> p.getFileName().toString().toLowerCase(Locale.ROOT)).thenComparing(p -> p.getFileName().toString()))
                .toList();
        } catch (IOException e) {
            return List.of();
        }
        List<Cape> capes = new ArrayList<>();
        for (Path file : files) {
            String name = file.getFileName().toString();
            String lower = name.toLowerCase(Locale.ROOT);
            boolean gif = lower.endsWith(".gif");
            if (!gif && !lower.endsWith(".png")) {
                continue;
            }
            int[] size = size(file, gif);
            if (size != null && fits(size[0], size[1])) {
                capes.add(new Cape(idOf(name), name.substring(0, name.length() - 4), file, gif, size[0], size[1]));
            }
        }
        return List.copyOf(capes);
    }

    /** A number that changes when a file in {@code folder} is added, removed, changed or renamed. */
    public static long fingerprint(Path folder) {
        if (!Files.isDirectory(folder)) {
            return 0;
        }
        long hash = 1125899906842597L;
        try (Stream<Path> list = Files.list(folder)) {
            for (Path file : (Iterable<Path>) list.sorted()::iterator) {
                hash = 31 * hash + file.getFileName().toString().hashCode();
                hash = 31 * hash + Files.size(file);
                hash = 31 * hash + Files.getLastModifiedTime(file).toMillis();
            }
        } catch (IOException e) {
            return -1;
        }
        return hash;
    }

    /** The cosmetic id of a cape file: its name cut down to letters and digits, and a checksum of the whole name. */
    static String idOf(String fileName) {
        StringBuilder id = new StringBuilder("capefile_");
        for (char c : fileName.toLowerCase(Locale.ROOT).toCharArray()) {
            if (id.length() >= 40) {
                break;
            }
            id.append(c >= 'a' && c <= 'z' || c >= '0' && c <= '9' ? c : '_');
        }
        CRC32 crc = new CRC32();
        crc.update(fileName.getBytes(java.nio.charset.StandardCharsets.UTF_8));
        return id + "_" + Long.toHexString(crc.getValue());
    }

    /** The picture's size from its header, or {@code null} when the header is not a PNG's or a GIF's. */
    static int[] size(Path file, boolean gif) {
        try (var in = Files.newInputStream(file)) {
            byte[] head = in.readNBytes(24);
            if (gif && head.length >= 10 && head[0] == 'G' && head[1] == 'I' && head[2] == 'F') {
                return new int[] {(head[6] & 0xFF) | (head[7] & 0xFF) << 8, (head[8] & 0xFF) | (head[9] & 0xFF) << 8};
            }
            if (!gif && head.length >= 24 && head[1] == 'P' && head[2] == 'N' && head[3] == 'G') {
                return new int[] {readInt(head, 16), readInt(head, 20)};
            }
        } catch (IOException e) {
            // unreadable: not a cape
        }
        return null;
    }

    private static int readInt(byte[] bytes, int at) {
        return (bytes[at] & 0xFF) << 24 | (bytes[at + 1] & 0xFF) << 16 | (bytes[at + 2] & 0xFF) << 8 | bytes[at + 3] & 0xFF;
    }

    /** The catalog entry of a cape whose picture is read, with the frames of a GIF stacked down it. */
    static CapeCatalog.Entry entry(Cape cape, int frames, List<Integer> delays) {
        if (!cape.animated()) {
            return new CapeCatalog.Entry(cape.id(), cape.width(), cape.height(), null);
        }
        return new CapeCatalog.Entry(cape.id(), cape.width(), cape.height() * frames,
            new CapeCatalog.Frames(cape.width(), cape.height(), frames, 1, delays));
    }

    /**
     * Reads the cape's file into a skin. Render thread only.
     *
     * @throws IOException when the file cannot be read or is not the cape it was listed as
     */
    public static CapeSkin open(Cape cape) throws IOException {
        byte[] bytes = Files.readAllBytes(cape.file());
        if (!cape.animated()) {
            NativeImage image = NativeImage.read(NativeImage.Format.RGBA, new java.io.ByteArrayInputStream(bytes));
            return CapeSkin.of(entry(cape, 1, List.of()), image);
        }
        GifImage gif;
        try {
            gif = GifImage.read(bytes);
        } catch (IllegalArgumentException e) {
            throw new IOException(cape.file() + " is not a GIF", e);
        }
        int count = gif.frameCount();
        if (count == 0 || (long) gif.width() * gif.height() * count > MAX_PIXELS || gif.width() != cape.width()
            || gif.height() != cape.height()) {
            throw new IOException(cape.file() + " has " + count + " frames of " + gif.width() + "x" + gif.height());
        }
        NativeImage sheet = new NativeImage(NativeImage.Format.RGBA, gif.width(), gif.height() * count, false);
        List<Integer> delays = new ArrayList<>(count);
        try {
            GifPlayer player = new GifPlayer(gif);
            for (int frame = 0; frame < count; frame++) {
                player.step();
                int[] canvas = player.canvas();
                for (int y = 0; y < gif.height(); y++) {
                    for (int x = 0; x < gif.width(); x++) {
                        sheet.setPixel(x, frame * gif.height() + y, canvas[y * gif.width() + x]);
                    }
                }
                delays.add(delay(gif.frame(frame).delayCentis()));
            }
            return CapeSkin.of(entry(cape, count, delays), sheet);
        } catch (IOException | RuntimeException e) {
            sheet.close();
            throw e instanceof IOException io ? io : new IOException(cape.file() + " cannot be decoded", e);
        }
    }

    /** A frame's delay in milliseconds as the reference reads it: 50 without one, and 50 for under 20. */
    static int delay(int centis) {
        int millis = centis < 0 ? DEFAULT_DELAY : centis * 10;
        return millis < MIN_DELAY ? DEFAULT_DELAY : millis;
    }
}
