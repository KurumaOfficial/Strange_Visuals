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
 * {@code dual_handed;} tag of the timeline is {@link Clip#dualHanded()}. The tags {@code keep_arm_tuning} and
 * {@code hide_item} switch on at the first timeline entry that holds them and stay on to the clip's end
 * ({@link Clip#keepsArmTuning}, {@link Clip#hidesItem}); {@code sound_effects} are the clip's cues
 * ({@link Clip#soundTimes()}, {@link Clip#soundNames()}), in time order (ADR-0389). The marks that change what the hands
 * show (item switches, the off hand's arm) are {@link Clip#marks()} (ADR-0441).
 */
public final class ClipFile {

    /** What one animation does to one bone; a channel it leaves alone is {@code null}. */
    public record Bone(KeyChannel rotation, KeyChannel position, KeyChannel scale) {}

    /**
     * One animation: whether it loops, its length in seconds, its speed factor, whether its timeline marks it
     * {@code dual_handed} (both arms play it; without the mark only the arm that acts does) and its bones in file order.
     */
    public record Clip(String name, boolean loop, float length, float speed, boolean dualHanded,
                       Map<String, Bone> bones, float keepTuningFrom, float hideItemFrom, float[] soundTimes,
                       String[] soundNames, ClipMarks marks) {

        /** A clip without timeline tags or cues. */
        public Clip(String name, boolean loop, float length, float speed, boolean dualHanded, Map<String, Bone> bones) {
            this(name, loop, length, speed, dualHanded, bones, NEVER, NEVER, NO_TIMES, NO_NAMES, ClipMarks.NONE);
        }

        /** A clip without the marks that change what the hands show. */
        public Clip(String name, boolean loop, float length, float speed, boolean dualHanded, Map<String, Bone> bones,
                    float keepTuningFrom, float hideItemFrom, float[] soundTimes, String[] soundNames) {
            this(name, loop, length, speed, dualHanded, bones, keepTuningFrom, hideItemFrom, soundTimes, soundNames,
                ClipMarks.NONE);
        }

        /** Whether the arm keeps its item tuning while this clip plays, at clip time {@code time}. */
        public boolean keepsArmTuning(float time) {
            return keepTuningFrom <= time;
        }

        /** Whether the other hand's item is hidden at clip time {@code time}. */
        public boolean hidesItem(float time) {
            return hideItemFrom <= time;
        }

        /** Whether the clip has any cue. */
        public boolean hasSounds() {
            return soundTimes.length > 0;
        }
    }

    /** A time that never comes: the tag is not on the clip. */
    public static final float NEVER = Float.POSITIVE_INFINITY;
    private static final float[] NO_TIMES = new float[0];
    private static final String[] NO_NAMES = new String[0];

    private static final String SPEED = "anim_speed_";
    private static final String DUAL_HANDED = "dual_handed";
    private static final String KEEP_TUNING = "keep_arm_tuning";
    private static final String HIDE_ITEM = "hide_item";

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
            JsonElement cues = animation.get("sound_effects");
            List<Float> times = new ArrayList<>();
            List<String> names = new ArrayList<>();
            readCues(cues, times, names);
            float[] soundTimes = new float[times.size()];
            for (int i = 0; i < soundTimes.length; i++) {
                soundTimes[i] = times.get(i);
            }
            clips.add(new Clip(entry.getKey(), loop, length, speed(timeline), hasTag(timeline, DUAL_HANDED), bones,
                firstTime(timeline, KEEP_TUNING), firstTime(timeline, HIDE_ITEM), soundTimes,
                names.toArray(new String[0]), ClipMarks.read(timeline)));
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

    /** The time of the first timeline entry that holds {@code tag}, or {@link #NEVER}. */
    private static float firstTime(JsonElement timeline, String tag) {
        if (timeline == null || !timeline.isJsonObject()) {
            return NEVER;
        }
        float first = NEVER;
        for (var entry : timeline.getAsJsonObject().entrySet()) {
            if (!entry.getValue().isJsonPrimitive()) {
                continue;
            }
            for (String token : entry.getValue().getAsString().split(";")) {
                if (token.equals(tag)) {
                    try {
                        first = Math.min(first, Float.parseFloat(entry.getKey()));
                    } catch (NumberFormatException notTime) {
                        // an entry that is not at a time is not a cue point
                    }
                }
            }
        }
        return first;
    }

    /**
     * Reads {@code "sound_effects": {"<time>": {"effect": "<name>"}}} (a value may also be the bare name or a list of
     * either) into time-ordered cues.
     */
    private static void readCues(JsonElement cues, List<Float> times, List<String> names) {
        if (cues == null || !cues.isJsonObject()) {
            return;
        }
        List<Map.Entry<Float, String>> found = new ArrayList<>();
        for (var entry : cues.getAsJsonObject().entrySet()) {
            float time;
            try {
                time = Float.parseFloat(entry.getKey());
            } catch (NumberFormatException notTime) {
                continue;
            }
            JsonElement value = entry.getValue();
            if (value.isJsonArray()) {
                for (JsonElement one : value.getAsJsonArray()) {
                    addCue(found, time, one);
                }
            } else {
                addCue(found, time, value);
            }
        }
        found.sort(Map.Entry.comparingByKey());
        for (var cue : found) {
            times.add(cue.getKey());
            names.add(cue.getValue());
        }
    }

    private static void addCue(List<Map.Entry<Float, String>> found, float time, JsonElement value) {
        String name = null;
        if (value.isJsonPrimitive()) {
            name = value.getAsString();
        } else if (value.isJsonObject() && value.getAsJsonObject().has("effect")
            && value.getAsJsonObject().get("effect").isJsonPrimitive()) {
            name = value.getAsJsonObject().get("effect").getAsString();
        }
        if (name != null && !name.isBlank()) {
            found.add(Map.entry(time, name.trim()));
        }
    }
}
