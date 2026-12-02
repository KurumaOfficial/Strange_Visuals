package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BordersFeatureTest {

    @Test
    void wallsFadeToNothingAtTheRangeAndNeverShowBeyondIt() {
        assertEquals(1.0f, BordersFeature.fadeFactor(0, 12), 1e-6f);
        assertEquals(0.5f, BordersFeature.fadeFactor(6, 12), 1e-6f);
        assertEquals(0.0f, BordersFeature.fadeFactor(12, 12), 1e-6f);
        assertEquals(0.0f, BordersFeature.fadeFactor(30, 12), 1e-6f);
    }

    @Test
    void gridLinesSitOnMultiplesOfFour() {
        assertEquals(8, BordersFeature.ceilTo(5.2, 4));
        assertEquals(8, BordersFeature.ceilTo(8.0, 4));
        assertEquals(-4, BordersFeature.ceilTo(-5.5, 4));
        assertEquals(0, BordersFeature.ceilTo(-0.5, 4));
    }

    @Test
    void rangeIsCappedAtTwentyBlocks() {
        assertEquals(20, BordersFeature.MAX_RANGE);
    }
}
