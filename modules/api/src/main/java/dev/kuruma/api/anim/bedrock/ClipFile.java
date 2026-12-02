package dev.kuruma.api.anim.bedrock;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The animations of a Bedrock animation file ({@code "animations"}), each with its bones by name. A model
 * that has its own bones (ADR-0176) or a rig that names them (ADR-0307) matches them afterwards.
 *
 * <p>An animation without {@code animation_length} lasts until its last keyframe. The play speed is read from
 * an {@code anim_speed_<factor>;} entry of the animation's {@code timeline} (1 when there is none); the
 * {@code dual_handed;} tag of the timeline is {@link Clip#dualHanded()}.
 */
public final class ClipFile {

    /** What one animation does to one bone; a channel it leaves alone is {@code null}. */
    public record Bone(KeyChannel rotation, KeyChannel position, KeyChannel scale) {}

    /**
     * One animation: whether it loops, its length in seconds, its speed factor, whether its timeline marks it
     * {@code dual_handed} (both arms play it; without the mark only the arm that acts does) and its bones in file order.
     */
    public record Clip(String name, boolean loop, float length, float speed, boolean dualHanded,
                       Map<String, Bone> bones) {}

    private static final String SPEED = "anim_speed_";
    private static final String DUAL_HANDED = "dual_handed";

    private ClipFile() {
    }

    /** Reads every animation of {@code file}; the file without {@code "animations"} has none. */
    public static List<Clip> read(JsonObject file, String source) {
        List<Clip> clips = new ArrayList<>();
        if (!file.has("animations")) {
            return clips;
        }
        for (var entry : file.getAsJsonObject("animations").entrySet()) {
            JsonObject animation = entry.getValue().getAsJsonObject();
            Map<String, Bone> bones = new LinkedHashMap<>();
            float last = 0.0f;
            if (animation.has("bones")) {
                for (var bone : animation.getAsJsonObject("bones").entrySet()) {
                    JsonObject channels = bone.getValue().getAsJsonObject();
                    KeyChannel rotation = KeyChannel.read(channels.get("rotation"), source);
                    KeyChannel position = KeyChannel.read(channels.get("position"), source);
                    KeyChannel scale = KeyChannel.read(channels.get("scale"), source);
                    last = Math.max(last, Math.max(KeyChannel.end(rotation),
                        Math.max(KeyChannel.end(position), KeyChannel.end(scale))));
                    bones.put(bone.getKey(), new Bone(rotation, position, scale));
                }
            }
            boolean loop = animation.has("loop") && animation.get("loop").isJsonPrimitive()
                && animation.get("loop").getAsJsonPrimitive().isBoolean() && animation.get("loop").getAsBoolean();
            float length = animation.has("animation_length") ? animation.get("animation_length").getAsFloat() : last;
            JsonElement timeline = animation.get("timeline");
            clips.add(new Clip(entry.getKey(), loop, length, speed(timeline), hasTag(timeline, DUAL_HANDED), bones));
        }
        return clips;
    }

    private static float speed(JsonElement timeline) {
        if (timeline == null || !timeline.isJsonObject()) {
            return 1.0f;
        }
        for (var entry : timeline.getAsJsonObject().entrySet()) {
            if (!entry.getValue().isJsonPrimitive()) {
                continue;
            }
            for (String token : entry.getValue().getAsString().split(";")) {
                if (token.startsWith(SPEED)) {
                    try {
                        float factor = Float.parseFloat(token.substring(SPEED.length()));
                        if (factor > 0.0f) {
                            return factor;
                        }
                    } catch (NumberFormatException notNumber) {
                        // a tag that is not a speed; the clip plays at its own speed
                    }
                }
            }
        }
        return 1.0f;
    }

    private static boolean hasTag(JsonElement timeline, String tag) {
        if (timeline == null || !timeline.isJsonObject()) {
            return false;
        }
        for (var entry : timeline.getAsJsonObject().entrySet()) {
            if (!entry.getValue().isJsonPrimitive()) {
                continue;
            }
            for (String token : entry.getValue().getAsString().split(";")) {
                if (token.equals(tag)) {
                    return true;
                }
            }
        }
        return false;
    }
}
