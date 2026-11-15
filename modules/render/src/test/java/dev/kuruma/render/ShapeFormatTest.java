package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** The vertex encoding must round-trip through what {@code shape.vsh} decodes. */
class ShapeFormatTest {

    @Test
    void radiiPackSevenBitsInHalfUnits() {
        int packed = ShapeFormat.packRadii(3.0f, 10.5f);
        assertEquals(6, packed & 127);
        assertEquals(21, packed >> 7 & 127);
    }

    @Test
    void radiiAreClampedToWhatSevenBitsHold() {
        int packed = ShapeFormat.packRadii(-1.0f, 1000.0f);
        assertEquals(0, packed & 127);
        assertEquals(127, packed >> 7 & 127);
        assertEquals(true, packed <= Short.MAX_VALUE, "fits a signed short");
    }

    @Test
    void extentsAreEighthsAndFitAShort() {
        assertEquals(80, ShapeFormat.extentSteps(10.0f));
        assertEquals(Short.MAX_VALUE, ShapeFormat.extentSteps(1.0e6f));
        assertEquals(0, ShapeFormat.extentSteps(-5.0f));
    }

    @Test
    void softnessIsAFractionOfEightUnits() {
        assertEquals(0.5f, ShapeFormat.softnessComponent(4.0f));
        assertEquals(1.0f, ShapeFormat.softnessComponent(100.0f));
        assertEquals(0.0f, ShapeFormat.softnessComponent(-1.0f));
    }
}
