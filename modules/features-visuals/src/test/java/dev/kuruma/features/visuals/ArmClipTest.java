package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** The wave clip read from its file, sampled at values worked out by hand from its keyframes. */
final class ArmClipTest {

    private static final float EPS = 1.0e-4f;
    private static final String FILE = "/assets/kuruma/animations/arm_wave.animation.json";

    private static ArmClip wave() {
        return ArmClip.load(FILE, "say_hi");
    }

    @Test
    void lengthAndBonesCome_fromTheFile() {
        ArmClip clip = wave();
        assertEquals(4.2083f, clip.length(), EPS);
        assertTrue(clip.moves("left_arm"));
        assertFalse(clip.moves("right_arm"));
    }

    @Test
    void rotationIsLinearBetweenKeyframes() {
        float[] out = new float[6];
        ArmClip clip = wave();
        clip.sample("left_arm", 0.5f, out);
        assertEquals(-68.75f, out[2], EPS);
        clip.sample("left_arm", 1.0f, out);
        assertEquals(-137.5f, out[2], EPS);
        clip.sample("left_arm", 1.75f, out);
        // Between 1.5 (-107.5) and 1.75 (-102) the key is -102.
        assertEquals(-102f, out[2], EPS);
        clip.sample("left_arm", 1.625f, out);
        assertEquals(-104.75f, out[2], EPS);
    }

    @Test
    void positionAndHoldAfterTheLastKey() {
        float[] out = new float[6];
        ArmClip clip = wave();
        clip.sample("left_arm", 0.25f, out);
        assertEquals(2.08846f, out[3], EPS);
        assertEquals(0.79896f, out[4], EPS);
        clip.sample("left_arm", 0.125f, out);
        assertEquals(1.04423f, out[3], EPS);
        // The last position key is at 3.9583; later times hold it.
        clip.sample("left_arm", 4.2f, out);
        assertEquals(2.5885f, out[3], EPS);
        assertEquals(-0.18659f, out[4], EPS);
        // The rotation's last key is at 4.2083; after it the value is held.
        clip.sample("left_arm", 4.3f, out);
        assertEquals(-137.5f, out[2], EPS);
    }

    @Test
    void anUnknownBoneIsZero() {
        float[] out = {1, 2, 3, 4, 5, 6};
        wave().sample("head", 1f, out);
        for (float value : out) {
            assertEquals(0f, value);
        }
    }

    @Test
    void theWaveEasesInAndOut() {
        float length = 4.2083f;
        assertEquals(0f, PlayerAnimationsFeature.hiWeight(-0.1f, length));
        assertEquals(0f, PlayerAnimationsFeature.hiWeight(0f, length));
        assertEquals(0.5f, PlayerAnimationsFeature.hiWeight(0.075f, length), EPS);
        assertEquals(1f, PlayerAnimationsFeature.hiWeight(1f, length));
        assertEquals(0.5f, PlayerAnimationsFeature.hiWeight(length + 0.075f, length), EPS);
        assertEquals(0f, PlayerAnimationsFeature.hiWeight(length + 0.15f, length));
    }
}
