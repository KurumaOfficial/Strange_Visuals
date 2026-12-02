package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

final class GlitchShapeTest {

    @Test
    void theShardsMarksAndScanRingComeInOrderWithTheirKinds() {
        List<float[]> rows = GlitchShape.build(3L);
        assertEquals(GlitchShape.totalVertices(), rows.size());
        int at = 0;
        for (int i = 0; i < GlitchShape.shardVertices(); i++, at++) {
            assertEquals(1.0f, rows.get(at)[9]);
            assertEquals(1.0f, Math.abs(rows.get(at)[0]));
        }
        for (int i = 0; i < GlitchShape.markVertices(); i++, at++) {
            float[] row = rows.get(at);
            assertEquals(2.0f, row[9]);
            assertEquals(1.0f, Math.abs(row[5]));
            assertEquals(1.0f, Math.abs(row[7]));
            assertEquals(1.0f, Math.abs(row[15]) + Math.abs(row[16]) + Math.abs(row[17]));
        }
        float max = 0;
        for (int i = 0; i < GlitchShape.scanVertices(); i++, at++) {
            float[] row = rows.get(at);
            assertEquals(3.0f, row[9]);
            max = Math.max(max, row[0]);
        }
        assertEquals(1.0f, max);
        assertEquals(rows.size(), at);
    }
}
