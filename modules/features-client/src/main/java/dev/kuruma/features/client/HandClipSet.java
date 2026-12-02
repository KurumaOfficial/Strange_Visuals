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
        SET1("/assets/kuruma/handclips/set1.animation.json", "/assets/kuruma/handclips/set1.tuning.json"),
        SET2("/assets/kuruma/handclips/set2.animation.json", "/assets/kuruma/handclips/set2.tuning.json");

        private final String resource;
        private final String tuningResource;
        private HandClipSet loaded;
        private HandTuning tuning;

        Choice(String resource, String tuningResource) {
            this.resource = resource;
            this.tuningResource = tuningResource;
        }

        /** The set's pose corrections by item, read on first use (ADR-0386). */
        synchronized HandTuning tuning() {
            if (tuning == null) {
                tuning = HandTuning.read(tuningResource);
            }
            return tuning;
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

    /** Every clip of the set, in no order. */
    java.util.Collection<ClipFile.Clip> all() {
        return clips.values();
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
