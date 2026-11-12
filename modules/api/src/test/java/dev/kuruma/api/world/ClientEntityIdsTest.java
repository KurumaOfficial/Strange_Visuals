package dev.kuruma.api.world;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ClientEntityIdsTest {
    @Test
    void allocatesDistinctNegativeIds() {
        int first = ClientEntityIds.allocate();
        int second = ClientEntityIds.allocate();

        assertTrue(first < 0);
        assertTrue(second < 0);
        assertNotEquals(first, second);
        assertTrue(second > first);
    }
}
