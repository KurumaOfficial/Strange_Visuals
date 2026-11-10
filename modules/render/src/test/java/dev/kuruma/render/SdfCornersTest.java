package dev.kuruma.render;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SdfCornersTest {
    @Test
    void uniformRadiusKeepsPositiveEncoding() {
        assertEquals(64, SdfCorners.pack(4, SdfCorners.ALL));
        assertEquals(320, SdfCorners.pack(20, SdfCorners.ALL));
    }

    @Test
    void splitMaskPacksRadiusAndBits() {
        int packed = SdfCorners.pack(4, SdfCorners.TOP_LEFT | SdfCorners.TOP_RIGHT);

        assertTrue(packed < 0);
        assertEquals(4, (-packed) >> 4);
        assertEquals(3, (-packed) & 15);
    }

    @Test
    void splitRadiusClampsToThePackedRange() {
        int packed = SdfCorners.pack(30, SdfCorners.BOTTOM_LEFT | SdfCorners.BOTTOM_RIGHT);

        assertEquals(SdfCorners.MAX_SPLIT_RADIUS, (-packed) >> 4);
        assertEquals(12, (-packed) & 15);
    }
}
