package dev.kuruma.api.anim.bedrock;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Keyframes of one channel of a Bedrock animation bone - rotation in degrees, position in pixels, scale as
 * a factor - read from a file and sampled by time in seconds (ADR-0176, ADR-0307).
 *
 * <p>A channel is a constant (a number or a vector) or keyframes by time; a keyframe is a vector, a number,
 * or an object with {@code vector} or {@code pre}/{@code post}, an optional {@code lerp_mode}
 * ({@code linear}, {@code catmullrom}, {@code step}) and an optional {@code easing} into it. A keyframe
 * that names no mode is smoothed with Catmull-Rom; one that names {@code linear} on both ends of a segment,
 * a {@code step} or an easing is drawn that way. Expressions (Molang) are not evaluated: such a keyframe is
 * left out and reported.
 */
public final class KeyChannel {

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/animations");

    /** How a keyframe is left towards the next one; a segment is smoothed when either end is. */
    private enum Lerp { LINEAR, CATMULLROM, STEP }

    private final float[] times;
    private final float[] pre;
    private final float[] post;
    private final Lerp[] lerp;
    private final KeyEasing[] easing;

    KeyChannel(float[] times, float[] pre, float[] post, Lerp[] lerp, KeyEasing[] easing) {
        this.times = times;
        this.pre = pre;
        this.post = post;
        this.lerp = lerp;
        this.easing = easing;
    }

    /** Writes the channel's value at {@code time} into {@code out[at..at+2]}. Allocation-free. */
    public void sample(float time, float[] out, int at) {
        int count = times.length;
        if (time <= times[0] || count == 1) {
            copy(time <= times[0] ? pre : post, 0, out, at);
            return;
        }
        if (time >= times[count - 1]) {
            copy(post, count - 1, out, at);
            return;
        }
        int low = 0;
        int high = count - 1;
        while (high - low > 1) {
            int middle = (low + high) >>> 1;
            if (times[middle] <= time) {
                low = middle;
            } else {
                high = middle;
            }
        }
        int i = low;
        float t = (time - times[i]) / (times[i + 1] - times[i]);
        if (lerp[i] == Lerp.STEP || easing[i + 1] == KeyEasing.STEP) {
            copy(post, i, out, at);
        } else if (easing[i + 1] == KeyEasing.LINEAR
            && (lerp[i] == Lerp.CATMULLROM || lerp[i + 1] == Lerp.CATMULLROM)) {
            int before = Math.max(i - 1, 0);
            int after = Math.min(i + 2, count - 1);
            for (int axis = 0; axis < 3; axis++) {
                out[at + axis] = catmullRom(post[before * 3 + axis], post[i * 3 + axis], pre[(i + 1) * 3 + axis],
                    pre[after * 3 + axis], t);
            }
        } else {
            float eased = easing[i + 1].apply(t);
            for (int axis = 0; axis < 3; axis++) {
                float from = post[i * 3 + axis];
                out[at + axis] = from + (pre[(i + 1) * 3 + axis] - from) * eased;
            }
        }
    }

    private static void copy(float[] values, int key, float[] out, int at) {
        out[at] = values[key * 3];
        out[at + 1] = values[key * 3 + 1];
        out[at + 2] = values[key * 3 + 2];
    }

    /** Uniform Catmull-Rom between {@code p1} and {@code p2}. */
    public static float catmullRom(float p0, float p1, float p2, float p3, float t) {
        float t2 = t * t;
        float t3 = t2 * t;
        return 0.5f * (2.0f * p1 + (-p0 + p2) * t + (2.0f * p0 - 5.0f * p1 + 4.0f * p2 - p3) * t2
            + (-p0 + 3.0f * p1 - 3.0f * p2 + p3) * t3);
    }

    public static float end(KeyChannel channel) {
        return channel == null ? 0.0f : channel.times[channel.times.length - 1];
    }

    public static KeyChannel read(JsonElement element, String source) {
        if (element == null || element.isJsonNull()) {
            return null;
        }
        List<float[]> keys = new ArrayList<>();
        if (element.isJsonObject() && !element.getAsJsonObject().has("vector")) {
            for (var entry : element.getAsJsonObject().entrySet()) {
                float time;
                try {
                    time = Float.parseFloat(entry.getKey());
                } catch (NumberFormatException notTime) {
                    LOGGER.warn("{}: keyframe time '{}' is not a number; left out", source, entry.getKey());
                    continue;
                }
                float[] key = keyframe(time, entry.getValue(), source);
                if (key != null) {
                    keys.add(key);
                }
            }
        } else {
            float[] key = keyframe(0.0f, element, source);
            if (key != null) {
                keys.add(key);
            }
        }
        if (keys.isEmpty()) {
            return null;
        }
        keys.sort((a, b) -> Float.compare(a[0], b[0]));
        int count = keys.size();
        float[] times = new float[count];
        float[] pre = new float[count * 3];
        float[] post = new float[count * 3];
        Lerp[] lerp = new Lerp[count];
        KeyEasing[] easing = new KeyEasing[count];
        for (int i = 0; i < count; i++) {
            float[] key = keys.get(i);
            times[i] = key[0];
            System.arraycopy(key, 1, pre, i * 3, 3);
            System.arraycopy(key, 4, post, i * 3, 3);
            lerp[i] = Lerp.values()[(int) key[7]];
            easing[i] = KeyEasing.values()[(int) key[8]];
        }
        return new KeyChannel(times, pre, post, lerp, easing);
    }

    /** {@code {time, pre x y z, post x y z, lerp, easing}}, or {@code null} when it cannot be read. */
    private static float[] keyframe(float time, JsonElement value, String source) {
        float[] pre;
        float[] post;
        Lerp lerp = Lerp.CATMULLROM;
        KeyEasing easing = KeyEasing.LINEAR;
        if (value.isJsonObject()) {
            JsonObject key = value.getAsJsonObject();
            if (key.has("vector")) {
                pre = vector(key.get("vector"), source);
                post = pre;
            } else {
                pre = key.has("pre") ? vector(key.get("pre"), source) : null;
                post = key.has("post") ? vector(key.get("post"), source) : null;
                if (pre == null) {
                    pre = post;
                }
                if (post == null) {
                    post = pre;
                }
            }
            if (key.has("lerp_mode")) {
                lerp = switch (key.get("lerp_mode").getAsString()) {
                    case "linear" -> Lerp.LINEAR;
                    case "step" -> Lerp.STEP;
                    default -> Lerp.CATMULLROM;
                };
            }
            if (key.has("easing")) {
                easing = KeyEasing.named(key.get("easing").getAsString(), source);
            }
        } else {
            pre = vector(value, source);
            post = pre;
        }
        if (pre == null) {
            return null;
        }
        return new float[] {time, pre[0], pre[1], pre[2], post[0], post[1], post[2], lerp.ordinal(), easing.ordinal()};
    }

    private static float[] vector(JsonElement value, String source) {
        try {
            if (value.isJsonPrimitive()) {
                float all = value.getAsFloat();
                return new float[] {all, all, all};
            }
            JsonArray array = value.getAsJsonArray();
            if (array.size() == 1) {
                float all = array.get(0).getAsFloat();
                return new float[] {all, all, all};
            }
            return new float[] {array.get(0).getAsFloat(), array.get(1).getAsFloat(), array.get(2).getAsFloat()};
        } catch (NumberFormatException | IllegalStateException | IndexOutOfBoundsException expression) {
            LOGGER.warn("{}: keyframe value {} is not numbers (expressions are not evaluated); left out", source, value);
            return null;
        }
    }
}
