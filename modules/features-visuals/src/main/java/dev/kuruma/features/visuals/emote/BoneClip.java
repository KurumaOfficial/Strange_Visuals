package dev.kuruma.features.visuals.emote;

import dev.kuruma.features.visuals.anim.BoneAnimation;
import java.util.HashMap;
import java.util.Map;

/**
 * One emote's keyframes: for each bone up to nine channels (location, rotation in radians and
 * scale, each on x, y and z), keyed by frame, twenty frames a second.
 *
 * <p>A channel holds its first value before its first key and its last value after its last key.
 * Between two keys the segment follows the left key's mode: {@code CONSTANT} keeps the left value,
 * {@code BEZIER} with handles on both keys is a cubic curve through the left key's right handle and
 * the right key's left handle (its frame solved by 24 halvings), and anything else is a straight
 * line. A missing channel gives the rest value: 0 for location and rotation, 1 for scale.
 */
public final class BoneClip implements BoneAnimation {

    /** Channel slots: location x, y, z, rotation x, y, z, scale x, y, z. */
    static final int CHANNELS = 9;
    static final int ROTATION = 3;
    static final int SCALE = 6;

    static final byte LINEAR = 0;
    static final byte CONSTANT = 1;
    static final byte BEZIER = 2;

    private static final int BEZIER_STEPS = 24;

    private final String name;
    private final float length;
    private final boolean loop;
    private final Map<String, Channel[]> bones;

    BoneClip(String name, float length, boolean loop, Map<String, Channel[]> bones) {
        this.name = name;
        this.length = length;
        this.loop = loop;
        this.bones = Map.copyOf(bones);
    }

    /** The action's name in the file. */
    public String name() {
        return name;
    }

    @Override
    public float length() {
        return length;
    }

    @Override
    public boolean loop() {
        return loop;
    }

    /** The channels of each bone of {@code mesh}, in its bone order; bones the clip does not move get none. */
    Channel[][] bind(RiggedMesh mesh) {
        Channel[][] bound = new Channel[mesh.boneCount()][];
        Map<String, Integer> index = new HashMap<>();
        for (int bone = 0; bone < mesh.boneCount(); bone++) {
            index.putIfAbsent(mesh.boneName(bone), bone);
        }
        for (var entry : bones.entrySet()) {
            Integer bone = index.get(entry.getKey());
            if (bone != null) {
                bound[bone] = entry.getValue();
            }
        }
        return bound;
    }

    /** The value of {@code channel} at {@code frame}, or {@code fallback} when the bone has no such channel. */
    static float sample(Channel channel, float frame, float fallback) {
        return channel == null || channel.size == 0 ? fallback : channel.at(frame);
    }

    /** The keys of one channel in file order. */
    static final class Channel {

        private float[] frame = new float[8];
        private float[] value = new float[8];
        private byte[] mode = new byte[8];
        private boolean[] handles = new boolean[8];
        private float[] leftX = new float[8];
        private float[] leftY = new float[8];
        private float[] rightX = new float[8];
        private float[] rightY = new float[8];
        private int size;

        void add(float at, float v, byte kind, boolean hasHandles, float lx, float ly, float rx, float ry) {
            if (size == frame.length) {
                int grown = size * 2;
                frame = java.util.Arrays.copyOf(frame, grown);
                value = java.util.Arrays.copyOf(value, grown);
                mode = java.util.Arrays.copyOf(mode, grown);
                handles = java.util.Arrays.copyOf(handles, grown);
                leftX = java.util.Arrays.copyOf(leftX, grown);
                leftY = java.util.Arrays.copyOf(leftY, grown);
                rightX = java.util.Arrays.copyOf(rightX, grown);
                rightY = java.util.Arrays.copyOf(rightY, grown);
            }
            frame[size] = at;
            value[size] = v;
            mode[size] = kind;
            handles[size] = hasHandles;
            leftX[size] = lx;
            leftY[size] = ly;
            rightX[size] = rx;
            rightY[size] = ry;
            size++;
        }

        int size() {
            return size;
        }

        float lastFrame() {
            return size == 0 ? 0 : frame[size - 1];
        }

        float at(float f) {
            if (f <= frame[0]) {
                return value[0];
            }
            if (f >= frame[size - 1]) {
                return value[size - 1];
            }
            int a = segment(f);
            int b = a + 1;
            if (mode[a] == CONSTANT) {
                return value[a];
            }
            if (mode[a] == BEZIER && handles[a] && handles[b]) {
                float low = 0.0f;
                float high = 1.0f;
                for (int step = 0; step < BEZIER_STEPS; step++) {
                    float middle = (low + high) * 0.5f;
                    if (cubic(frame[a], rightX[a], leftX[b], frame[b], middle) < f) {
                        low = middle;
                    } else {
                        high = middle;
                    }
                }
                return cubic(value[a], rightY[a], leftY[b], value[b], (low + high) * 0.5f);
            }
            float t = (f - frame[a]) / (frame[b] - frame[a]);
            return value[a] + (value[b] - value[a]) * t;
        }

        /** The first key whose next key is at or after {@code f}; {@code f} lies strictly inside the keys. */
        private int segment(float f) {
            int low = 0;
            int high = size - 2;
            while (low < high) {
                int middle = (low + high) >>> 1;
                if (frame[middle + 1] >= f) {
                    high = middle;
                } else {
                    low = middle + 1;
                }
            }
            return low;
        }

        private static float cubic(float p0, float p1, float p2, float p3, float t) {
            float u = 1.0f - t;
            return u * u * u * p0 + 3.0f * u * u * t * p1 + 3.0f * u * t * t * p2 + t * t * t * p3;
        }
    }
}
