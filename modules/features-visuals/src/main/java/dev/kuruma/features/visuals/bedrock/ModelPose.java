package dev.kuruma.features.visuals.bedrock;

import java.util.Arrays;

/**
 * The animated pose of one worn model: for every bone a rotation (radians, added to its rest
 * rotation), a position offset (pixels) and a scale.
 *
 * <p>Each wearer state keeps its own clock from the first time it is seen, so a looping animation
 * goes on where it would have been; a clip that does not loop starts over whenever its state comes
 * back. When the state changes, the pose blends from where it was to the new animation over half a
 * second with a smoothstep. Allocation-free after construction.
 */
public final class ModelPose {

    /** Floats per bone: rotation x, y, z; position x, y, z; scale x, y, z. */
    public static final int BONE = 9;
    static final long BLEND_MILLIS = 500L;

    private final BedrockAnimations animations;
    private final float[] rest;
    private final float[] values;
    private final float[] from;
    private final float[] sample = new float[3];
    private final long[] started = new long[WearerMotion.values().length];
    private WearerMotion state;
    private long blendStart = -1L;

    public ModelPose(BedrockGeometry geometry, BedrockAnimations animations) {
        this.animations = animations;
        int count = geometry.bones().size();
        rest = new float[count * BONE];
        for (int i = 0; i < count; i++) {
            var bone = geometry.bones().get(i);
            rest[i * BONE] = bone.pitch();
            rest[i * BONE + 1] = bone.yaw();
            rest[i * BONE + 2] = bone.roll();
            rest[i * BONE + 6] = 1.0f;
            rest[i * BONE + 7] = 1.0f;
            rest[i * BONE + 8] = 1.0f;
        }
        values = rest.clone();
        from = rest.clone();
        Arrays.fill(started, -1L);
    }

    /** The bone's current value {@code channel} (0..8, see {@link #BONE}). */
    public float value(int bone, int channel) {
        return values[bone * BONE + channel];
    }

    /** Poses the model for {@code motion} at {@code now} (milliseconds of a monotonic clock). */
    public void update(WearerMotion motion, long now) {
        BedrockAnimations.Clip clip = animations.clip(motion);
        if (clip == null) {
            return;
        }
        if (state != motion) {
            if (state != null) {
                System.arraycopy(values, 0, from, 0, values.length);
                blendStart = now;
                if (!clip.loop()) {
                    started[motion.ordinal()] = now;
                }
            }
            state = motion;
        }
        if (started[motion.ordinal()] < 0L) {
            started[motion.ordinal()] = now;
        }
        float blend = 1.0f;
        if (blendStart >= 0L) {
            float elapsed = (now - blendStart) / (float) BLEND_MILLIS;
            if (elapsed < 1.0f) {
                blend = elapsed * elapsed * (3.0f - 2.0f * elapsed);
            } else {
                blendStart = -1L;
            }
        }
        float time = BedrockAnimations.time(clip, (now - started[motion.ordinal()]) / 1000.0f);
        System.arraycopy(rest, 0, values, 0, values.length);
        var tracks = clip.tracks();
        for (int k = 0; k < tracks.size(); k++) {
            BedrockAnimations.Track track = tracks.get(k);
            int at = track.bone() * BONE;
            if (track.rotation() != null) {
                track.rotation().sample(time, sample, 0);
                values[at] = rest[at] + (float) Math.toRadians(-sample[0]);
                values[at + 1] = rest[at + 1] + (float) Math.toRadians(-sample[1]);
                values[at + 2] = rest[at + 2] + (float) Math.toRadians(sample[2]);
            }
            if (track.position() != null) {
                track.position().sample(time, sample, 0);
                values[at + 3] = sample[0];
                values[at + 4] = sample[1];
                values[at + 5] = sample[2];
            }
            if (track.scale() != null) {
                track.scale().sample(time, sample, 0);
                values[at + 6] = sample[0];
                values[at + 7] = sample[1];
                values[at + 8] = sample[2];
            }
        }
        if (blend < 1.0f) {
            for (int i = 0; i < values.length; i++) {
                values[i] = from[i] + (values[i] - from[i]) * blend;
            }
        }
    }
}
