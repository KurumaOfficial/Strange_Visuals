package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Durability percentages must stay inside 0..100 and never divide by zero. */
class ArmorFeatureTest {

    @Test
    void thePercentageIsTheShareOfDurabilityLeft() {
        assertEquals(50, ArmorFeature.percent(182, 364));
        assertEquals(100, ArmorFeature.percent(364, 364));
        assertEquals(0, ArmorFeature.percent(0, 364));
    }

    @Test
    void aStackWithoutDurabilityShowsZeroInsteadOfFailing() {
        assertEquals(0, ArmorFeature.percent(0, 0));
        assertEquals(0, ArmorFeature.percent(10, -1));
    }

    @Test
    void theResultNeverLeavesTheRange() {
        assertEquals(100, ArmorFeature.percent(500, 364));
        assertEquals(0, ArmorFeature.percent(-20, 364));
    }
}
