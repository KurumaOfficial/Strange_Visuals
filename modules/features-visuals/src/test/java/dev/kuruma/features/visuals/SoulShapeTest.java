package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;

final class SoulShapeTest {

    @Test
    void theCordAndTheShellHaveTheirVertexCountsAndKinds() {
        List<float[]> cord = SoulShape.cord();
        List<float[]> shell = SoulShape.shell();
        assertEquals(SoulShape.cordVertices(), cord.size());
        assertEquals(SoulShape.shellVertices(), shell.size());
        for (float[] row : cord) {
            assertEquals(PhoenixWings.FLOATS, row.length);
            assertEquals(1.0f, row[9]);
        }
        for (float[] row : shell) {
            assertEquals(2.0f, row[9]);
            assertEquals(1.0f, row[0] * row[0] + row[1] * row[1] + row[2] * row[2], 1.0e-5f);
        }
    }

    @Test
    void theCordsRingsRunFromTheStartToTheEndOfItsLength() {
        float min = Float.MAX_VALUE;
        float max = -Float.MAX_VALUE;
        for (float[] row : SoulShape.cord()) {
            min = Math.min(min, row[0]);
            max = Math.max(max, row[0]);
            assertEquals(1.0f, row[1] * row[1] + row[2] * row[2], 1.0e-5f);
        }
        assertEquals(0.0f, min);
        assertEquals(1.0f, max);
    }
}
