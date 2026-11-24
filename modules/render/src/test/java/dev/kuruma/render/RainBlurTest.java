package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RainBlurTest {

    @Test
    void halfRoundsUpAsRainDoes() {
        assertEquals(960, RainBlur.half(1920));
        assertEquals(961, RainBlur.half(1921));
        assertEquals(1, RainBlur.half(1));
        assertEquals(1, RainBlur.half(0));
    }

    @Test
    void passOffsetsFollowRainsKawaseRenderer() {
        // The first pass reads the whole screen at index 0: no offset.
        assertEquals(0.0f, RainBlur.passOffset(0, 1920, 1920));
        // Later passes read the half-size textures: 25 * 0.5 * i / 3 times one half, in float.
        assertEquals(25.0f * 0.5f * (1.0f / 3) * 0.5f, RainBlur.passOffset(1, 960, 1920));
        assertEquals(25.0f * 0.5f * (2.0f / 3) * 0.5f, RainBlur.passOffset(2, 960, 1920));
        assertEquals(25.0f * 0.5f * (3.0f / 3) * 0.5f, RainBlur.passOffset(3, 960, 1920));
    }
}
