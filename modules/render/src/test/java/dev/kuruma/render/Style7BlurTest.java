package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Style7BlurTest {

    @Test
    void halfRoundsUpAsStyle7Does() {
        assertEquals(960, Style7Blur.half(1920));
        assertEquals(961, Style7Blur.half(1921));
        assertEquals(1, Style7Blur.half(1));
        assertEquals(1, Style7Blur.half(0));
    }

    @Test
    void passOffsetsFollowStyle7sKawaseRenderer() {
        // The first pass reads the whole screen at index 0: no offset.
        assertEquals(0.0f, Style7Blur.passOffset(0, 1920, 1920));
        // Later passes read the half-size textures: 25 * 0.5 * i / 3 times one half, in float.
        assertEquals(25.0f * 0.5f * (1.0f / 3) * 0.5f, Style7Blur.passOffset(1, 960, 1920));
        assertEquals(25.0f * 0.5f * (2.0f / 3) * 0.5f, Style7Blur.passOffset(2, 960, 1920));
        assertEquals(25.0f * 0.5f * (3.0f / 3) * 0.5f, Style7Blur.passOffset(3, 960, 1920));
    }
}
