package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

final class JokerDeckTest {

    @Test
    void theDeckHasTheJokerThirtyOneCardsAndTheTwoLights() {
        List<float[]> rows = JokerDeck.build(2L);
        assertEquals(JokerDeck.totalVertices(), rows.size());
        Set<Float> numbers = new HashSet<>();
        for (int i = 0; i < JokerDeck.CARDS * 6; i++) {
            float[] row = rows.get(i);
            assertEquals(PhoenixWings.FLOATS, row.length);
            assertEquals(0.0f, row[9]);
            assertEquals(1.0f, Math.abs(row[0]));
            numbers.add(row[5]);
            if (row[5] == 0.0f) {
                assertEquals(0.0f, row[7]);
            } else {
                assertTrue(row[6] >= 0 && row[6] <= 3, "suit " + row[6]);
                assertTrue(row[7] >= 1 && row[7] <= 10, "rank " + row[7]);
            }
        }
        assertEquals(JokerDeck.CARDS, numbers.size());
        assertEquals(1.0f, rows.get(JokerDeck.CARDS * 6)[9]);
        assertEquals(2.0f, rows.get(JokerDeck.totalVertices() - 1)[9]);
    }
}
