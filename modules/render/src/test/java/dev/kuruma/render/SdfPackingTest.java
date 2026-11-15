package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * The Java side packs what the fragment shader decodes. If the two ever disagree the panels are
 * visibly wrong, so the decode is repeated here exactly as the shader performs it.
 */
class SdfPackingTest {

    private static final float PRECISION = 16.0f;

    /** The shader reads {@code sdfParams = UV2 / 16} and then {@code packed = -sdfParams * 16}. */
    private static float decodedRadius(int encoded) {
        float params = encoded / PRECISION;
        if (params >= 0.0f) {
            return params;
        }
        return (float) Math.floor(-params);
    }

    private static int decodedMask(int encoded) {
        float params = encoded / PRECISION;
        if (params >= 0.0f) {
            return SdfCorners.ALL;
        }
        return Math.round(((-params) * PRECISION) % PRECISION);
    }

    @Test
    void allRoundedCornersKeepTheRadiusInSixteenthsOfAPixel() {
        assertEquals(16, SdfCorners.pack(1, SdfCorners.ALL), "one pixel is sixteen steps");
        assertEquals(1.0f, decodedRadius(SdfCorners.pack(1, SdfCorners.ALL)));
        assertEquals(0.0f, decodedRadius(0));
        assertEquals(SdfCorners.ALL, decodedMask(SdfCorners.pack(4, SdfCorners.ALL)));
    }

    @Test
    void splitCornersCarryRadiusAndMaskInOneValue() {
        int corners = SdfCorners.TOP_LEFT | SdfCorners.BOTTOM_LEFT;
        int encoded = SdfCorners.pack(6, corners);

        assertEquals(-((6 << 4) | corners), encoded);
        assertEquals(6.0f, decodedRadius(encoded));
        assertEquals(corners, decodedMask(encoded));
    }

    @Test
    void splitRadiusIsClampedToTheFourBitField() {
        int encoded = SdfCorners.pack(40, SdfCorners.TOP_RIGHT);

        assertEquals(SdfCorners.MAX_SPLIT_RADIUS, (int) decodedRadius(encoded));
        assertEquals(SdfCorners.TOP_RIGHT, decodedMask(encoded));
    }

    @Test
    void softnessIsStoredInSixteenthsAndCanBeNegativeForRings() {
        assertEquals(16, SdfCorners.packSoftness(1.0f));
        assertEquals(8, SdfCorners.packSoftness(0.5f));
        assertEquals(-48, SdfCorners.packSoftness(-3.0f));
    }

    @Test
    void aZeroRadiusStaysExactButASplitZeroStillCarriesItsMask() {
        assertEquals(0, SdfCorners.pack(0, SdfCorners.ALL));
        assertEquals(-SdfCorners.TOP_LEFT, SdfCorners.pack(0, SdfCorners.TOP_LEFT));
        assertEquals(SdfCorners.TOP_LEFT, decodedMask(SdfCorners.pack(0, SdfCorners.TOP_LEFT)));
    }
}
