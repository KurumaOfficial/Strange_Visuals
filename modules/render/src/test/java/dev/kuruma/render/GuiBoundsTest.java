package dev.kuruma.render;

import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.joml.Matrix3x2f;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GuiBoundsTest {
    @Test
    void matchesVanillaForIdentityPose() {
        assertMatchesVanilla(new Matrix3x2f(), 10.5f, 20.25f, 110.75f, 60.5f);
    }

    @Test
    void matchesVanillaForRotatedAndScaledPose() {
        Matrix3x2f pose = new Matrix3x2f()
            .translate(12.5f, -7.25f)
            .rotate((float) Math.toRadians(37.0))
            .scale(1.75f, 0.8f);
        assertMatchesVanilla(pose, -3.5f, 4.25f, 100.125f, 40.75f);
    }

    @Test
    void matchesVanillaForIntegerEdges() {
        assertMatchesVanilla(new Matrix3x2f().scale(2.0f), 0.0f, 0.0f, 427.0f, 240.0f);
    }

    private static void assertMatchesVanilla(
        Matrix3x2f pose,
        float x0,
        float y0,
        float x1,
        float y1
    ) {
        int left = (int) Math.floor(x0);
        int top = (int) Math.floor(y0);
        int right = (int) Math.ceil(x1);
        int bottom = (int) Math.ceil(y1);
        ScreenRectangle expected = new ScreenRectangle(
            left,
            top,
            right - left,
            bottom - top
        ).transformMaxBounds(pose);

        assertEquals(expected, GuiBounds.compute(pose, x0, y0, x1, y1));
    }
}
