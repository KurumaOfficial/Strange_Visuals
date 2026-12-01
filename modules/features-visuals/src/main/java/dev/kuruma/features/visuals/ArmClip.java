package dev.kuruma.features.visuals;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * A clip for the arms of the player model: keyframed rotation (degrees) and position (model pixels) per
 * bone, read from a Bedrock animation file (ADR-0279). Between two keyframes the value is linear and
 * before the first or after the last it holds; a track written as one vector is constant. A keyframe
 * written as an object gives its value as {@code post} (or {@code pre}); the smoothing modes of such
 * keyframes are not read.
 */
final class ArmClip {

    /** One bone's keyframes of one channel: times in seconds with their x, y, z values. */
    private static final class Channel {
        private final float[] times;
        private final float[][] values;

        Channel(TreeMap<Float, float[]> keys) {
            times = new float[keys.size()];
            values = new float[keys.size()][];
            int i = 0;
            for (Map.Entry<Float, float[]> key : keys.entrySet()) {
                times[i] = key.getKey();
                values[i++] = key.getValue();
            }
        }

        void sample(float seconds, float[] out, int at) {
            int last = times.length - 1;
            if (seconds <= times[0]) {
                System.arraycopy(values[0], 0, out, at, 3);
                return;
            }
            if (seconds >= times[last]) {
                System.arraycopy(values[last], 0, out, at, 3);
                return;
            }
            int next = 1;
            while (times[next] < seconds) {
                next++;
            }
            float span = times[next] - times[next - 1];
            float share = span <= 0 ? 1 : (seconds - times[next - 1]) / span;
            for (int axis = 0; axis < 3; axis++) {
                out[at + axis] = values[next - 1][axis] + (values[next][axis] - values[next - 1][axis]) * share;
            }
        }
    }

    private record Track(Channel rotation, Channel position) {
    }

    private final float length;
    private final Map<String, Track> tracks;

    private ArmClip(float length, Map<String, Track> tracks) {
        this.length = length;
        this.tracks = tracks;
    }

    /** The clip's length in seconds. */
    float length() {
        return length;
    }

    /** Whether the clip moves {@code bone}. */
    boolean moves(String bone) {
        return tracks.containsKey(bone);
    }

    /**
     * Writes the bone's rotation then position at {@code seconds} into {@code out} (six values, zeros for a
     * channel the bone does not have).
     */
    void sample(String bone, float seconds, float[] out) {
        java.util.Arrays.fill(out, 0, 6, 0f);
        Track track = tracks.get(bone);
        if (track == null) {
            return;
        }
        if (track.rotation != null) {
            track.rotation.sample(seconds, out, 0);
        }
        if (track.position != null) {
            track.position.sample(seconds, out, 3);
        }
    }

    /** Reads the animation called {@code name} from a Bedrock animation file. */
    static ArmClip read(JsonObject file, String name) {
        JsonObject animation = file.getAsJsonObject("animations").getAsJsonObject(name);
        float length = animation.has("animation_length") ? animation.get("animation_length").getAsFloat() : 0;
        Map<String, Track> tracks = new HashMap<>();
        JsonObject bones = animation.getAsJsonObject("bones");
        float end = 0;
        for (Map.Entry<String, JsonElement> bone : bones.entrySet()) {
            JsonObject channels = bone.getValue().getAsJsonObject();
            Channel rotation = channel(channels.get("rotation"));
            Channel position = channel(channels.get("position"));
            tracks.put(bone.getKey(), new Track(rotation, position));
            for (Channel channel : new Channel[] {rotation, position}) {
                if (channel != null) {
                    end = Math.max(end, channel.times[channel.times.length - 1]);
                }
            }
        }
        return new ArmClip(length > 0 ? length : end, Map.copyOf(tracks));
    }

    /** Reads animation {@code name} from the classpath file {@code resource}. */
    static ArmClip load(String resource, String name) {
        try (InputStream in = ArmClip.class.getResourceAsStream(resource)) {
            if (in == null) {
                throw new IllegalStateException("Missing animation file " + resource);
            }
            return read(JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject(), name);
        } catch (IOException e) {
            throw new IllegalStateException("Cannot read animation file " + resource, e);
        }
    }

    private static Channel channel(JsonElement element) {
        if (element == null || element.isJsonNull()) {
            return null;
        }
        TreeMap<Float, float[]> keys = new TreeMap<>();
        if (element.isJsonArray()) {
            keys.put(0f, vector(element));
        } else {
            for (Map.Entry<String, JsonElement> key : element.getAsJsonObject().entrySet()) {
                JsonElement value = key.getValue();
                if (value.isJsonObject()) {
                    JsonObject object = value.getAsJsonObject();
                    value = object.has("post") ? object.get("post") : object.get("pre");
                }
                keys.put(Float.parseFloat(key.getKey()), vector(value));
            }
        }
        return keys.isEmpty() ? null : new Channel(keys);
    }

    private static float[] vector(JsonElement value) {
        JsonArray array = value.getAsJsonArray();
        return new float[] {array.get(0).getAsFloat(), array.get(1).getAsFloat(), array.get(2).getAsFloat()};
    }
}
