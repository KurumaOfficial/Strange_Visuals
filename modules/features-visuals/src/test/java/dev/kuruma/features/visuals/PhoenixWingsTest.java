package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

final class PhoenixWingsTest {

    @Test
    void theCountMatchesWhatTheEffectUploads() {
        List<float[]> rows = PhoenixWings.build();
        assertEquals(PhoenixWings.vertices(), rows.size());
        for (float[] row : rows) {
            assertEquals(PhoenixWings.FLOATS, row.length);
        }
    }

    @Test
    void bothSidesGetTheSameFeathersAndEachWingItsGlow() {
        List<float[]> rows = PhoenixWings.build();
        int left = 0;
        int right = 0;
        int glows = 0;
        for (float[] row : rows) {
            if (row[15] > 0) {
                left++;
            } else {
                right++;
            }
            if (row[9] > 0.5f) {
                glows++;
            }
        }
        assertEquals(left, right);
        assertEquals(12, glows);
    }

    @Test
    void featherNumbersStayInTheRangesTheShaderReads() {
        for (float[] row : PhoenixWings.build()) {
            boolean feather = row[9] < 0.5f;
            if (feather) {
                assertTrue(row[0] >= 0.0f && row[0] <= 1.0f, "along the feather");
                assertTrue(row[1] == -1.0f || row[1] == 1.0f, "across the feather");
                assertTrue(row[5] > 0.0f && row[5] <= 1.0f, "the place on the arm");
                assertTrue(row[7] > 0.0f, "a length");
                assertTrue(row[16] > 0.0f, "a width");
                assertTrue(row[10] >= 0.0f && row[10] <= 2.0f, "a row");
            }
            assertTrue(row[8] >= 0.0f && row[8] <= 1.0f, "the random number");
            assertEquals(1.0f, Math.abs(row[15]));
        }
    }
}
