package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

final class ColorGradeTest {

    @Test
    void onlyAnOpaqueWhiteTintWithoutVibranceOrExposureSkipsThePass() {
        assertTrue(ColorGrade.neutral(0xFFFFFFFF, 0f, 0f));
        assertFalse(ColorGrade.neutral(0xFEFFFFFF, 0f, 0f));
        assertFalse(ColorGrade.neutral(0xFFFFFFFE, 0f, 0f));
        assertFalse(ColorGrade.neutral(0xFFFFFFFF, 0.01f, 0f));
        assertFalse(ColorGrade.neutral(0xFFFFFFFF, 0f, -0.05f));
    }
}
