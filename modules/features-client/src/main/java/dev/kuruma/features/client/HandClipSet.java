package dev.kuruma.features.client;

import com.google.gson.JsonParser;
import dev.kuruma.api.anim.bedrock.ClipFile;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/** One file of hand clips (ADR-0307), read once: every clip by its name. */
final class HandClipSet {

    /** The sets that are shipped, in menu order. */
    enum Choice {
        SET1("/assets/kuruma/handclips/set1.animation.json"),
        SET2("/assets/kuruma/handclips/set2.animation.json");

        private final String resource;
        private HandClipSet loaded;

        Choice(String resource) {
            this.resource = resource;
        }

        /** The set, read on first use. */
        synchronized HandClipSet get() {
            if (loaded == null) {
                loaded = read(resource);
            }
            return loaded;
        }
    }

    private final Map<String, ClipFile.Clip> clips;

    HandClipSet(Iterable<ClipFile.Clip> list) {
        Map<String, ClipFile.Clip> byName = new HashMap<>();
        for (ClipFile.Clip clip : list) {
            byName.put(clip.name(), clip);
        }
        clips = Map.copyOf(byName);
    }

    /** The clip called {@code name}, or {@code null}. */
    ClipFile.Clip clip(String name) {
        return clips.get(name);
    }

    int size() {
        return clips.size();
    }

    static HandClipSet read(String resource) {
        try (InputStream in = HandClipSet.class.getResourceAsStream(resource)) {
            if (in == null) {
                throw new IllegalStateException("Missing hand clips " + resource);
            }
            var file = JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject();
            return new HandClipSet(ClipFile.read(file, resource));
        } catch (IOException e) {
            throw new IllegalStateException("Cannot read hand clips " + resource, e);
        }
    }
}
