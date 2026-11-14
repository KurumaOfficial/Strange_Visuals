package dev.kuruma.render;

import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import org.joml.Matrix3x2f;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;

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

    @Test
    void matchesVanillaForFractionalTranslationOnly() {
        assertMatchesVanilla(new Matrix3x2f().translate(12.5f, -7.25f), 10.5f, 20.25f, 110.75f, 60.5f);
    }

    @Test
    void matchesVanillaForAxisAlignedScaleAndTranslation() {
        assertMatchesVanilla(
            new Matrix3x2f().translate(-3.5f, 9.25f).scale(1.75f, 0.8f),
            -3.5f,
            4.25f,
            100.125f,
            40.75f
        );
        assertMatchesVanilla(
            new Matrix3x2f().translate(4.5f, -2.5f).scale(-1.25f, 2.0f),
            -10.0f,
            3.0f,
            50.0f,
            90.0f
        );
    }

    @Test
    void computeIntoMatchesCompute() {
        Matrix3x2f[] poses = {
            new Matrix3x2f(),
            new Matrix3x2f().translate(12.5f, -7.25f),
            new Matrix3x2f().translate(-3.5f, 9.25f).scale(1.75f, 0.8f),
            new Matrix3x2f().translate(4.5f, 3.25f).rotate((float) Math.toRadians(23.0)).scale(0.75f, 1.25f)
        };
        for (Matrix3x2f pose : poses) {
            int[] out = new int[4];
            GuiBounds.computeInto(pose, -3.5f, 4.25f, 100.125f, 40.75f, out);
            ScreenRectangle expected = GuiBounds.compute(pose, -3.5f, 4.25f, 100.125f, 40.75f);
            assertEquals(expected.left(), out[0]);
            assertEquals(expected.top(), out[1]);
            assertEquals(expected.right(), out[2]);
            assertEquals(expected.bottom(), out[3]);
        }
    }

    @Test
    void cachingToggleRecomputesExactBounds() {
        Matrix3x2f pose = new Matrix3x2f()
            .translate(4.5f, 3.25f)
            .rotate((float) Math.toRadians(23.0))
            .scale(0.75f, 1.25f);
        SdfRectangleRenderState state = new SdfRectangleRenderState(
            Pipelines.SDF_PANEL,
            TextureSetup.noTexture(),
            pose,
            10,
            20,
            110,
            60,
            0xFF112233,
            8,
            SdfCorners.ALL,
            1.0f,
            null
        );
        ScreenRectangle cached = state.bounds();

        GuiBounds.setCachingEnabled(false);
        try {
            ScreenRectangle recomputed = state.bounds();
            assertEquals(cached, recomputed);
            assertNotSame(cached, recomputed);
            assertNotSame(recomputed, state.bounds());
        } finally {
            GuiBounds.setCachingEnabled(true);
        }

        assertSame(cached, state.bounds());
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
