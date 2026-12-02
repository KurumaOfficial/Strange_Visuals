package dev.kuruma.menu.screens.style5;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * A hand-written stroke animation (ADR-0280), read from an After Effects export: one layer holding a
 * group with one bezier path whose shape changes between keyframes, a trim of the path with a start and
 * an end that move, and a stroke of one width with round ends. No other part of the format is read - the
 * file is of one fixed make and a test holds it to what this class can play: static transforms, one path,
 * a trim of kind "simultaneous", no dash and no masks.
 *
 * <p>{@link #points} gives the stroke at a frame as a polyline in the animation's own units
 * ({@link #width()} by {@link #height()}), cut by the trim and already moved by the layer's and the group's
 * transform.
 */
final class StrokeAnimation {

    /** How many straight pieces a bezier segment is cut into. */
    private static final int STEPS = 14;

    private final float width;
    private final float height;
    private final float frameRate;
    private final float lastFrame;
    private final float strokeWidth;
    private final float[] offset;
    private final float[] scale;
    private final Keyframes path;
    private final Keyframes trimStart;
    private final Keyframes trimEnd;

    private StrokeAnimation(JsonObject root) {
        width = root.get("w").getAsFloat();
        height = root.get("h").getAsFloat();
        frameRate = root.get("fr").getAsFloat();
        lastFrame = root.get("op").getAsFloat();
        JsonObject layer = root.getAsJsonArray("layers").get(0).getAsJsonObject();
        JsonObject group = null;
        for (JsonElement shape : layer.getAsJsonArray("shapes")) {
            if ("gr".equals(shape.getAsJsonObject().get("ty").getAsString())) {
                group = shape.getAsJsonObject();
            }
        }
        if (group == null) {
            throw new IllegalArgumentException("The layer has no group");
        }
        JsonObject pathItem = null;
        JsonObject trim = null;
        JsonObject stroke = null;
        JsonObject groupTransform = null;
        for (JsonElement entry : group.getAsJsonArray("it")) {
            JsonObject item = entry.getAsJsonObject();
            switch (item.get("ty").getAsString()) {
                case "sh" -> pathItem = item;
                case "tm" -> trim = item;
                case "gs", "st" -> stroke = item;
                case "tr" -> groupTransform = item;
                default -> {
                }
            }
        }
        if (pathItem == null || stroke == null) {
            throw new IllegalArgumentException("The group has no path or no stroke");
        }
        path = new Keyframes(pathItem.getAsJsonObject("ks"));
        trimStart = trim == null ? null : new Keyframes(trim.getAsJsonObject("s"));
        trimEnd = trim == null ? null : new Keyframes(trim.getAsJsonObject("e"));
        strokeWidth = new Keyframes(stroke.getAsJsonObject("w")).number(0);
        JsonObject layerTransform = layer.getAsJsonObject("ks");
        float[] layerAnchor = fixed(layerTransform.getAsJsonObject("a"));
        float[] layerPosition = fixed(layerTransform.getAsJsonObject("p"));
        float[] layerScale = fixed(layerTransform.getAsJsonObject("s"));
        float[] groupAnchor = {0, 0};
        float[] groupPosition = {0, 0};
        float[] groupScale = {100, 100};
        if (groupTransform != null) {
            groupAnchor = fixed(groupTransform.getAsJsonObject("a"));
            groupPosition = fixed(groupTransform.getAsJsonObject("p"));
            groupScale = fixed(groupTransform.getAsJsonObject("s"));
        }
        // point -> ((point - groupAnchor) * groupScale + groupPosition - layerAnchor) * layerScale + layerPosition
        scale = new float[] {groupScale[0] * layerScale[0] / 10000f, groupScale[1] * layerScale[1] / 10000f};
        offset = new float[] {
            (groupPosition[0] - layerAnchor[0]) * layerScale[0] / 100f + layerPosition[0] - groupAnchor[0] * scale[0],
            (groupPosition[1] - layerAnchor[1]) * layerScale[1] / 100f + layerPosition[1] - groupAnchor[1] * scale[1]};
    }

    static StrokeAnimation read(String json) {
        return new StrokeAnimation(JsonParser.parseString(json).getAsJsonObject());
    }

    static StrokeAnimation load(String resource) {
        try (InputStream in = StrokeAnimation.class.getResourceAsStream(resource)) {
            if (in == null) {
                throw new IllegalStateException("Missing animation " + resource);
            }
            return new StrokeAnimation(JsonParser.parseReader(new InputStreamReader(in, StandardCharsets.UTF_8)).getAsJsonObject());
        } catch (IOException e) {
            throw new IllegalStateException("Cannot read animation " + resource, e);
        }
    }

    float width() {
        return width;
    }

    float height() {
        return height;
    }

    float strokeWidth() {
        return strokeWidth;
    }

    /** The length in seconds. */
    float seconds() {
        return lastFrame / frameRate;
    }

    /** The stroke at {@code seconds}: x, y pairs of a polyline, or an empty array while the trim shows nothing. */
    float[] points(float seconds) {
        float frame = Math.min(seconds * frameRate, lastFrame);
        List<float[]> flat = flatten(path.shape(frame));
        float total = 0;
        float[] cumulative = new float[flat.size()];
        for (int i = 1; i < flat.size(); i++) {
            float[] a = flat.get(i - 1);
            float[] b = flat.get(i);
            total += (float) Math.hypot(b[0] - a[0], b[1] - a[1]);
            cumulative[i] = total;
        }
        float from = 0;
        float to = total;
        if (trimStart != null) {
            float start = clamp01(trimStart.number(frame) / 100f);
            float end = clamp01(trimEnd.number(frame) / 100f);
            from = Math.min(start, end) * total;
            to = Math.max(start, end) * total;
        }
        if (to - from <= 0 || flat.size() < 2) {
            return new float[0];
        }
        List<float[]> cut = new ArrayList<>();
        cut.add(at(flat, cumulative, from));
        for (int i = 1; i < flat.size() - 1; i++) {
            if (cumulative[i] > from && cumulative[i] < to) {
                cut.add(flat.get(i));
            }
        }
        cut.add(at(flat, cumulative, to));
        float[] out = new float[cut.size() * 2];
        for (int i = 0; i < cut.size(); i++) {
            out[2 * i] = cut.get(i)[0] * scale[0] + offset[0];
            out[2 * i + 1] = cut.get(i)[1] * scale[1] + offset[1];
        }
        return out;
    }

    private static float clamp01(float value) {
        return Math.max(0, Math.min(1, value));
    }

    private static float[] at(List<float[]> flat, float[] cumulative, float length) {
        int i = 1;
        while (i < cumulative.length - 1 && cumulative[i] < length) {
            i++;
        }
        float span = cumulative[i] - cumulative[i - 1];
        float share = span <= 0 ? 0 : (length - cumulative[i - 1]) / span;
        float[] a = flat.get(i - 1);
        float[] b = flat.get(i);
        return new float[] {a[0] + (b[0] - a[0]) * share, a[1] + (b[1] - a[1]) * share};
    }

    private static List<float[]> flatten(Shape shape) {
        List<float[]> out = new ArrayList<>();
        int count = shape.vertices.length;
        out.add(shape.vertices[0].clone());
        for (int k = 0; k + 1 < count || shape.closed && k < count; k++) {
            int next = (k + 1) % count;
            float[] p0 = shape.vertices[k];
            float[] p3 = shape.vertices[next];
            float[] p1 = {p0[0] + shape.out[k][0], p0[1] + shape.out[k][1]};
            float[] p2 = {p3[0] + shape.in[next][0], p3[1] + shape.in[next][1]};
            for (int s = 1; s <= STEPS; s++) {
                float t = s / (float) STEPS;
                float u = 1 - t;
                float a = u * u * u;
                float b = 3 * u * u * t;
                float c = 3 * u * t * t;
                float d = t * t * t;
                out.add(new float[] {a * p0[0] + b * p1[0] + c * p2[0] + d * p3[0],
                    a * p0[1] + b * p1[1] + c * p2[1] + d * p3[1]});
            }
        }
        return out;
    }

    /** A static value: the single keyframe of a property that does not move. */
    private static float[] fixed(JsonObject property) {
        if (property.get("a").getAsInt() != 0) {
            throw new IllegalArgumentException("Animated transforms are not read");
        }
        JsonArray k = property.getAsJsonArray("k");
        float[] out = new float[Math.max(2, k.size())];
        for (int i = 0; i < k.size(); i++) {
            out[i] = k.get(i).getAsFloat();
        }
        if (k.size() == 1) {
            out[1] = out[0];
        }
        return out;
    }

    private record Shape(boolean closed, float[][] vertices, float[][] in, float[][] out) {
        static Shape read(JsonObject object) {
            return new Shape(object.get("c").getAsBoolean(), pairs(object.getAsJsonArray("v")),
                pairs(object.getAsJsonArray("i")), pairs(object.getAsJsonArray("o")));
        }

        static Shape mix(Shape a, Shape b, float t) {
            return new Shape(a.closed, mix(a.vertices, b.vertices, t), mix(a.in, b.in, t), mix(a.out, b.out, t));
        }

        private static float[][] mix(float[][] a, float[][] b, float t) {
            float[][] out = new float[a.length][2];
            for (int i = 0; i < a.length; i++) {
                for (int axis = 0; axis < 2; axis++) {
                    out[i][axis] = a[i][axis] + (b[i][axis] - a[i][axis]) * t;
                }
            }
            return out;
        }

        private static float[][] pairs(JsonArray array) {
            float[][] out = new float[array.size()][2];
            for (int i = 0; i < out.length; i++) {
                out[i][0] = array.get(i).getAsJsonArray().get(0).getAsFloat();
                out[i][1] = array.get(i).getAsJsonArray().get(1).getAsFloat();
            }
            return out;
        }
    }

    /** One animated or fixed property: keyframes with the cubic easing handles of the format. */
    private static final class Keyframes {
        private final boolean animated;
        private final float[] times;
        private final JsonElement[] values;
        private final float[][] easing;

        Keyframes(JsonObject property) {
            animated = property.get("a").getAsInt() == 1;
            JsonElement k = property.get("k");
            if (!animated) {
                times = new float[] {0};
                values = new JsonElement[] {k};
                easing = new float[1][];
                return;
            }
            JsonArray frames = k.getAsJsonArray();
            times = new float[frames.size()];
            values = new JsonElement[frames.size()];
            easing = new float[frames.size()][];
            for (int i = 0; i < times.length; i++) {
                JsonObject frame = frames.get(i).getAsJsonObject();
                times[i] = frame.get("t").getAsFloat();
                values[i] = frame.get("s");
                if (frame.has("o") && frame.has("i")) {
                    easing[i] = new float[] {first(frame.get("o"), "x"), first(frame.get("o"), "y"),
                        first(frame.get("i"), "x"), first(frame.get("i"), "y")};
                }
            }
        }

        private static float first(JsonElement handle, String axis) {
            JsonElement value = handle.getAsJsonObject().get(axis);
            return value.isJsonArray() ? value.getAsJsonArray().get(0).getAsFloat() : value.getAsFloat();
        }

        /** The index of the keyframe before {@code frame} and how far to the next, eased. */
        private float[] position(float frame) {
            if (frame <= times[0]) {
                return new float[] {0, 0};
            }
            int last = times.length - 1;
            if (frame >= times[last]) {
                return new float[] {last, 0};
            }
            int i = 0;
            while (times[i + 1] <= frame) {
                i++;
            }
            float t = (frame - times[i]) / (times[i + 1] - times[i]);
            float[] handles = easing[i];
            return new float[] {i, handles == null ? t : ease(handles, t)};
        }

        float number(float frame) {
            if (!animated) {
                return scalar(values[0]);
            }
            float[] at = position(frame);
            int i = (int) at[0];
            float from = scalar(values[i]);
            if (at[1] == 0 || i + 1 >= values.length) {
                return from;
            }
            return from + (scalar(values[i + 1]) - from) * at[1];
        }

        Shape shape(float frame) {
            if (!animated) {
                throw new IllegalStateException("A fixed path is not read");
            }
            float[] at = position(frame);
            int i = (int) at[0];
            Shape from = Shape.read(values[i].getAsJsonArray().get(0).getAsJsonObject());
            if (at[1] == 0 || i + 1 >= values.length) {
                return from;
            }
            return Shape.mix(from, Shape.read(values[i + 1].getAsJsonArray().get(0).getAsJsonObject()), at[1]);
        }

        private static float scalar(JsonElement value) {
            return value.isJsonArray() ? value.getAsJsonArray().get(0).getAsFloat() : value.getAsFloat();
        }

        /** Solves the cubic bezier through (0,0), (x1,y1), (x2,y2), (1,1) for the y at x = {@code t}. */
        private static float ease(float[] h, float t) {
            float lo = 0;
            float hi = 1;
            float u = t;
            for (int step = 0; step < 40; step++) {
                float x = bezier(h[0], h[2], u);
                if (Math.abs(x - t) < 1e-6f) {
                    break;
                }
                if (x < t) {
                    lo = u;
                } else {
                    hi = u;
                }
                u = (lo + hi) / 2;
            }
            return bezier(h[1], h[3], u);
        }

        private static float bezier(float p1, float p2, float u) {
            float v = 1 - u;
            return 3 * v * v * u * p1 + 3 * v * u * u * p2 + u * u * u;
        }
    }
}
