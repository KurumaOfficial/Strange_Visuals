package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.junit.jupiter.api.Test;

final class CameraMotionBlurTest {

    private static final long FRAME = 16_666_667L;

    private static Matrix4f view(float yaw) {
        return new Matrix4f().perspective((float) Math.toRadians(70), 16f / 9f, 0.05f, 512f).rotateY(yaw);
    }

    @Test
    void theFirstFrameAfterAResetOnlyRecordsTheCamera() {
        var reprojection = new CameraMotionBlur.Reprojection();
        var out = new Matrix4f();
        assertEquals(0f, reprojection.step(view(0), 0, 64, 0, 1_000L, 50f, out));
        assertTrue(reprojection.step(view(0), 0, 64, 0, 1_000L + FRAME, 50f, out) > 0);
        reprojection.reset();
        assertEquals(0f, reprojection.step(view(0), 0, 64, 0, 1_000L + 2 * FRAME, 50f, out));
    }

    @Test
    void theStrengthIsScaledToTheFrameTimeAndCapped() {
        var reprojection = new CameraMotionBlur.Reprojection();
        var out = new Matrix4f();
        reprojection.step(view(0), 0, 0, 0, 1_000L, 50f, out);
        // At sixty frames a second, half strength smears by half.
        assertEquals(0.5f * 0.0166667f / (FRAME / 1.0e9f),
            reprojection.step(view(0), 0, 0, 0, 1_000L + FRAME, 50f, out), 1e-6f);
        // A frame shorter than a millisecond counts as one, and the scale stops at 4.
        assertEquals(4f, reprojection.step(view(0), 0, 0, 0, 1_000L + FRAME + 10L, 100f, out));
        // A frame longer than a tenth of a second counts as a tenth.
        assertEquals(0.5f * 0.0166667f / 0.1f,
            reprojection.step(view(0), 0, 0, 0, 1_000L + FRAME + 10L + 2_000_000_000L, 50f, out), 1e-7f);
    }

    @Test
    void aJumpOfMoreThanSixteenBlocksBlursNothing() {
        var reprojection = new CameraMotionBlur.Reprojection();
        var out = new Matrix4f();
        reprojection.step(view(0), 0, 0, 0, 1_000L, 50f, out);
        assertTrue(reprojection.step(view(0), 16, 0, 0, 1_000L + FRAME, 50f, out) > 0);
        assertEquals(0f, reprojection.step(view(0), 32.01, 0, 0, 1_000L + 2 * FRAME, 50f, out));
        assertTrue(reprojection.step(view(0), 32.01, 0, 0, 1_000L + 3 * FRAME, 50f, out) > 0);
    }

    @Test
    void aStillCameraMapsEveryPixelOntoItself() {
        var reprojection = new CameraMotionBlur.Reprojection();
        var out = new Matrix4f();
        reprojection.step(view(0.3f), 5, 70, -2, 1_000L, 50f, out);
        reprojection.step(view(0.3f), 5, 70, -2, 1_000L + FRAME, 50f, out);
        var point = new Vector4f(0.25f, -0.5f, 0.97f, 1f).mul(out);
        assertEquals(0.25f, point.x / point.w, 1e-4f);
        assertEquals(-0.5f, point.y / point.w, 1e-4f);
    }

    @Test
    void aTurnMovesAPixelToWhereThePreviousCameraSawThatPoint() {
        var reprojection = new CameraMotionBlur.Reprojection();
        var out = new Matrix4f();
        Matrix4f before = view(0f);
        Matrix4f now = view(0.1f);
        reprojection.step(before, 0, 0, 0, 1_000L, 50f, out);
        reprojection.step(now, 0, 0, 0, 1_000L + FRAME, 50f, out);
        // A camera-relative point seen now, then projected by the earlier camera.
        var world = new Vector4f(0.4f, 0.2f, -6f, 1f);
        var seen = new Vector4f(world).mul(now);
        var expected = new Vector4f(world).mul(before);
        var mapped = new Vector4f(seen.x / seen.w, seen.y / seen.w, seen.z / seen.w, 1f).mul(out);
        assertEquals(expected.x / expected.w, mapped.x / mapped.w, 1e-3f);
        assertEquals(expected.y / expected.w, mapped.y / mapped.w, 1e-3f);
    }
}
