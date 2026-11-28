package dev.kuruma.features.visuals.graffiti;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.kuruma.render.GuiTexture;
import dev.kuruma.render.WorldTexture;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * The graffiti shipped with the client, from {@code /assets/kuruma/graffiti/index.json} and
 * {@code /assets/kuruma/textures/graffiti/<key>/<frame>.png}: cropped to their visible pixels,
 * at most 256 pixels on the long side, animated ones with a delay per frame.
 */
public final class GraffitiLibrary {

    /** One graffiti; {@code aspect} is width over height. */
    public static final class Entry {

        private final String key;
        private final WorldTexture[] world;
        private final GuiTexture[] gui;
        private final int[] delays;
        private final int cycle;
        private final float aspect;

        Entry(String key, int frames, int[] delays, float aspect) {
            this.key = key;
            this.world = new WorldTexture[frames];
            this.gui = new GuiTexture[frames];
            for (int i = 0; i < frames; i++) {
                String path = "/assets/kuruma/textures/graffiti/" + key + "/" + i + ".png";
                world[i] = WorldTexture.classpath(path);
                gui[i] = GuiTexture.classpath(path);
            }
            this.delays = delays;
            int total = 0;
            for (int delay : delays) {
                total += delay;
            }
            this.cycle = Math.max(1, total);
            this.aspect = aspect;
        }

        public String key() {
            return key;
        }

        public float aspect() {
            return aspect;
        }

        /** The frame shown at wall-clock {@code millis}: the delays repeat, a still image has one frame. */
        int frame(long millis) {
            if (world.length == 1) {
                return 0;
            }
            int at = (int) (millis % cycle);
            int end = 0;
            for (int i = 0; i < delays.length; i++) {
                end += delays[i];
                if (at < end) {
                    return i;
                }
            }
            return world.length - 1;
        }

        public WorldTexture world(long millis) {
            return world[frame(millis)];
        }

        GuiTexture gui(long millis) {
            return gui[frame(millis)];
        }
    }

    private final List<Entry> entries;

    private GraffitiLibrary(List<Entry> entries) {
        this.entries = List.copyOf(entries);
    }

    public List<Entry> entries() {
        return entries;
    }

    public static GraffitiLibrary load() {
        String index;
        try (InputStream in = GraffitiLibrary.class.getResourceAsStream("/assets/kuruma/graffiti/index.json")) {
            if (in == null) {
                throw new IllegalStateException("Missing /assets/kuruma/graffiti/index.json");
            }
            index = new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException("Cannot read the graffiti index", e);
        }
        List<Entry> entries = new ArrayList<>();
        for (JsonElement element : JsonParser.parseString(index).getAsJsonArray()) {
            JsonObject entry = element.getAsJsonObject();
            var delays = entry.getAsJsonArray("delays");
            int[] frameDelays = new int[delays.size()];
            for (int i = 0; i < frameDelays.length; i++) {
                frameDelays[i] = delays.get(i).getAsInt();
            }
            entries.add(new Entry(entry.get("key").getAsString(), entry.get("frames").getAsInt(), frameDelays,
                entry.get("width").getAsFloat() / entry.get("height").getAsFloat()));
        }
        return new GraffitiLibrary(entries);
    }
}
