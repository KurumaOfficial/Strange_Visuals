package dev.kuruma.render.weather;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ColumnMapTest {

    @Test
    void heightsRoundTripAtSixteenthsAndFurther() {
        for (float y = -64.0f; y <= 320.0f; y += 0.0625f) {
            assertEquals(y, ColumnMap.decode(ColumnMap.encode(y)), 1.0f / 128.0f);
        }
        assertEquals(63.9375f, ColumnMap.decode(ColumnMap.encode(63.9375f)), 0.0f);
    }

    @Test
    void zeroStaysNotKnown() {
        assertTrue(Float.isNaN(ColumnMap.decode(0)));
        assertTrue(ColumnMap.encode(-10_000.0f) >= 1);
        assertEquals(65_535, ColumnMap.encode(10_000.0f));
    }
}
