package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

final class ChainShapeTest {

    @Test
    void theLinksHaveTheirCountsAndEveryNormalIsAUnitVector() {
        List<float[]> links = ChainShape.links(5L);
        assertEquals(ChainShape.linksTotal(), links.size());
        for (float[] row : links) {
            assertEquals(PhoenixWings.FLOATS, row.length);
            assertEquals(0.0f, row[9]);
            assertEquals(1.0f, row[15] * row[15] + row[16] * row[16] + row[17] * row[17], 1.0e-4f);
        }
    }

    @Test
    void aLinkSurfaceStaysWithinTheWireOfItsLoopAndTheLinksAlternate() {
        float reach = ChainShape.HALF + ChainShape.WIRE + 1.0e-4f;
        int[] turns = new int[2];
        for (float[] row : ChainShape.links(1L)) {
            assertTrue(Math.abs(row[0]) <= reach, "x " + row[0]);
            assertTrue(Math.abs(row[1]) <= ChainShape.END + ChainShape.WIRE + 1.0e-4f, "y " + row[1]);
            assertTrue(Math.abs(row[2]) <= ChainShape.WIRE + 1.0e-4f, "z " + row[2]);
            assertTrue(row[5] >= 0 && row[5] < ChainShape.CHAINS);
            assertTrue(row[6] >= 0.0f && row[6] <= 1.0f);
            turns[(int) row[7]]++;
        }
        assertEquals(turns[0], turns[1]);
    }

    @Test
    void theLoopIsAClosedStadium() {
        float[][] loop = ChainShape.loop();
        assertEquals(ChainShape.SEGMENTS, loop.length);
        for (int i = 0; i < loop.length; i++) {
            float[] a = loop[i];
            float[] b = loop[(i + 1) % loop.length];
            assertTrue(Math.hypot(a[0] - b[0], a[1] - b[1]) < 0.12, "gap " + i);
        }
    }

    @Test
    void theSquaresHaveSixCornersOfTheirKind() {
        List<float[]> flash = ChainShape.square(3.0f);
        assertEquals(6, flash.size());
        for (float[] row : flash) {
            assertEquals(3.0f, row[9]);
            assertEquals(1.0f, Math.abs(row[0]));
            assertEquals(1.0f, Math.abs(row[1]));
        }
    }
}
