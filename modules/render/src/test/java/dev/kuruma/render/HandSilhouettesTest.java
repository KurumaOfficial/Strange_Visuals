package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HandSilhouettesTest {

    /** What the pattern shaders read back: (light.x + light.y × 256) of the packed coordinates. */
    private static int shaderTime(int packed) {
        return (packed & 0xFFFF) + (packed >>> 16) * 256;
    }

    @Test
    void timeIsMillisecondsTimesAFifthTimesSpeedWrappedToSixteenBits() {
        assertEquals(0, HandSilhouettes.packedTime(0, 1.0f));
        assertEquals(200, shaderTime(HandSilhouettes.packedTime(1000, 1.0f)));
        assertEquals(0x34 | 0x12 << 16, HandSilhouettes.packedTime(0x1234 * 5, 1.0f));
        assertEquals(0x1234, shaderTime(HandSilhouettes.packedTime(0x1234 * 5, 1.0f)));
        // 65 536 / 0.2 ms: one full turn of the 16-bit time at speed 1.
        assertEquals(0, HandSilhouettes.packedTime(327_680, 1.0f));
        assertEquals(65_535, shaderTime(HandSilhouettes.packedTime(327_679, 1.0f)));
        long now = 1_795_823_298_225L;
        for (float speed : new float[] {0.1f, 1.0f, 2.3f, 3.0f}) {
            long expected = (long) (now * 0.2 * speed) & 65535L;
            assertEquals(expected, shaderTime(HandSilhouettes.packedTime(now, speed)));
        }
    }

    @Test
    void ghostsFadeByLengthFromTheDensityAndStopUnderTheCutoff() {
        assertEquals(0.8f * (float) Math.pow(0.9f, 1), HandSilhouettes.ghostAlpha(0.8f, 0.9f, 0));
        assertEquals(0.8f * (float) Math.pow(0.9f, 14), HandSilhouettes.ghostAlpha(0.8f, 0.9f, 13));
        assertEquals(1.0f, HandSilhouettes.ghostAlpha(2.0f, 0.97f, 0));
        assertEquals(-1.0f, HandSilhouettes.ghostAlpha(0.1f, 0.5f, 3));
        assertEquals(-1.0f, HandSilhouettes.ghostAlpha(0.8f, 0.5f, 5));
        assertEquals(0.025f, HandSilhouettes.ghostAlpha(0.05f, 0.5f, 0));
    }
}
