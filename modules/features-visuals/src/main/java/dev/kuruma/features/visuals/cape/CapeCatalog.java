package dev.kuruma.features.visuals.cape;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * The picture capes shipped with the client, from {@code /assets/kuruma/textures/cosmetics/capes/catalog.json}:
 * for each one its id (also the name of its PNG beside the catalog), the picture's size and, when it
 * is animated, how the frames are stacked in the picture.
 */
public final class CapeCatalog {

    /** Where the catalog and the pictures are on the class path. */
    public static final String CAPES = "/assets/kuruma/textures/cosmetics/capes/";

    /** The width of a cape's pixels on the game's cape layout, 64 by 32: the cape itself is 22 by 17. */
    private static final int CAPE_WIDTH = 22;
    private static final int LAYOUT_WIDTH = 64;
    private static final int LAYOUT_HEIGHT = 32;

    /**
     * Frames stacked down the picture, each {@code width} by {@code height} pixels. A frame that is not a
     * whole layout (64 by 32 in any enlargement) covers the cape's 22 by 17 area of the layout, enlarged by
     * {@code width / 22}. The frames are shown for {@code ticks} ticks each, or, when {@code delays} is
     * not empty, each for its own time in milliseconds (a GIF's).
     */
    public record Frames(int width, int height, int count, int ticks, List<Integer> delays) {

        public Frames {
            if (width <= 0 || height <= 0 || count <= 0 || ticks <= 0) {
                throw new IllegalArgumentException("Frames " + width + "x" + height + " x" + count + " for " + ticks);
            }
            delays = List.copyOf(delays);
            if (!delays.isEmpty() && (delays.size() != count || delays.stream().anyMatch(d -> d <= 0))) {
                throw new IllegalArgumentException("Delays " + delays + " for " + count + " frames");
            }
        }

        /** Frames that all show for {@code ticks} ticks. */
        public Frames(int width, int height, int count, int ticks) {
            this(width, height, count, ticks, List.of());
        }

        /** The frame shown at {@code millis}. */
        public int at(long millis) {
            if (delays.isEmpty()) {
                return (int) (millis / 50L / ticks % count);
            }
            long total = 0;
            for (int delay : delays) {
                total += delay;
            }
            long into = millis % total;
            for (int i = 0; i < count; i++) {
                if (into < delays.get(i)) {
                    return i;
                }
                into -= delays.get(i);
            }
            return count - 1;
        }

        /** How many times larger than the 22 by 17 cape the frames are, at least one. */
        public int scale() {
            return Math.max(1, width / CAPE_WIDTH);
        }

        /** Whether a frame is a whole layout, 64 by 32 in some enlargement, and not just the cape's area. */
        public boolean wholeLayout() {
            return width * LAYOUT_HEIGHT == height * LAYOUT_WIDTH;
        }
    }

    /** One cape; {@code frames} is {@code null} for a still picture. */
    public record Entry(String id, int width, int height, Frames frames) {

        /**
         * The size the game's cape layer needs: a picture laid out like the game's capes is used as it is,
         * any other is placed in the layout's 64 by 32 enlarged by its width over 22.
         */
        public int canvasWidth() {
            return fitsLayout() ? width : wholeFrames() ? frames.width() : LAYOUT_WIDTH * scale();
        }

        public int canvasHeight() {
            return fitsLayout() ? height : wholeFrames() ? frames.height() : LAYOUT_HEIGHT * scale();
        }

        private boolean wholeFrames() {
            return frames != null && frames.wholeLayout();
        }

        /** Whether the picture is already laid out like the game's capes. */
        public boolean fitsLayout() {
            return frames == null && width * LAYOUT_HEIGHT == height * LAYOUT_WIDTH;
        }

        private int scale() {
            return frames != null ? frames.scale() : Math.max(1, width / CAPE_WIDTH);
        }

        public String resource() {
            return CAPES + id + ".png";
        }
    }

    private CapeCatalog() {
    }

    /** Reads the catalog. */
    public static List<Entry> read() throws IOException {
        JsonObject file;
        try (InputStream in = CapeCatalog.class.getResourceAsStream(CAPES + "catalog.json")) {
            if (in == null) {
                throw new IOException("Missing " + CAPES + "catalog.json");
            }
            try (Reader reader = new InputStreamReader(in, StandardCharsets.UTF_8)) {
                file = JsonParser.parseReader(reader).getAsJsonObject();
            }
        }
        List<Entry> entries = new ArrayList<>();
        for (JsonElement element : file.getAsJsonArray("capes")) {
            JsonObject cape = element.getAsJsonObject();
            Frames frames = null;
            if (cape.has("frames")) {
                JsonObject f = cape.getAsJsonObject("frames");
                frames = new Frames(f.get("width").getAsInt(), f.get("height").getAsInt(), f.get("count").getAsInt(),
                    f.get("ticks").getAsInt());
            }
            entries.add(new Entry(cape.get("id").getAsString(), cape.get("width").getAsInt(),
                cape.get("height").getAsInt(), frames));
        }
        return List.copyOf(entries);
    }
}
