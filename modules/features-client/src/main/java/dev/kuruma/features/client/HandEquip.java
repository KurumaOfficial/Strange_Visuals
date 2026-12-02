package dev.kuruma.features.client;

import dev.kuruma.api.anim.bedrock.ClipFile;

/**
 * The clips of a hand that puts its item away and takes one out (ADR-0325). Lowering follows vanilla's progress
 * through the {@code hand_out} clip. Once the progress turns back, {@code hand_in} plays by time: it starts at the pose
 * {@code hand_out} ends in, and is longer than the vanilla rise, so the hand settles after the item is up.
 */
final class HandEquip {

    private final double[] risingSince = {-1, -1};
    private final float[] last = new float[2];

    /** Forgets what was playing. */
    void reset() {
        risingSince[0] = -1;
        risingSince[1] = -1;
        last[0] = 0;
        last[1] = 0;
    }

    /**
     * Writes the pose of arm {@code arm} (0 right, 1 left) into {@code out} at that arm's place of a two-arm pose.
     *
     * @param progress vanilla's equip progress of this arm's hand: 0 up, 1 down
     * @param rise the clip that plays on the way up
     * @return whether anything was written
     */
    boolean pose(double now, int arm, float progress, HandClipSet set, String rise, float speed, float[] out) {
        float before = last[arm];
        last[arm] = progress;
        if (progress > before + 1.0e-4f) {
            risingSince[arm] = -1;
        } else if (progress < before - 1.0e-4f && risingSince[arm] < 0) {
            risingSince[arm] = now;
        }
        if (risingSince[arm] >= 0) {
            ClipFile.Clip in = set.clip(rise);
            double time = in == null ? 0 : (now - risingSince[arm]) * in.speed() * speed;
            if (in != null && time < in.length()) {
                HandClipPlayer.fill(out, in, (float) time, false);
                return true;
            }
            risingSince[arm] = -1;
        }
        ClipFile.Clip lower = progress > 0 ? set.clip("hand_out") : null;
        if (lower == null) {
            return false;
        }
        HandClipPlayer.fill(out, lower, progress * lower.length(), false);
        return true;
    }
}
