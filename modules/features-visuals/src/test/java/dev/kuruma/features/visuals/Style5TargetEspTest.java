package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.Setting;
import java.util.UUID;
import org.junit.jupiter.api.Test;

final class Style5TargetEspTest {

    private static final float EPS = 1e-6f;

    @Test
    void theVariantHasItsOwnSettingsAndHidesTheSharedBehaviour() {
        var feature = new TargetRenderFeature();
        @SuppressWarnings("unchecked")
        var variant = (Setting<TargetRenderFeature.Variant>) feature.setting("variant").orElseThrow();
        var group = feature.setting("style5").orElseThrow();
        assertFalse(group.isVisible());
        variant.set(TargetRenderFeature.Variant.STYLE5);
        assertTrue(group.isVisible());
        assertFalse(feature.setting("behavior").orElseThrow().isVisible());
        @SuppressWarnings("unchecked")
        var mode = (Setting<Style5TargetEsp.Mode>) feature.setting("style5mode").orElseThrow();
        assertEquals(Style5TargetEsp.Mode.ORIGINAL, mode.value());
        assertEquals(false, feature.setting("style5npcs").orElseThrow().value());
        var size = (FloatSetting) feature.setting("style5size").orElseThrow();
        var speed = (FloatSetting) feature.setting("style5speed").orElseThrow();
        var crystals = (IntSetting) feature.setting("style5crystals").orElseThrow();
        assertEquals(15f, size.get());
        assertEquals(1.0f, speed.get());
        assertEquals(14, crystals.get());
        assertTrue(size.isVisible());
        assertFalse(speed.isVisible());
        assertFalse(crystals.isVisible());
        mode.set(Style5TargetEsp.Mode.GHOSTS);
        assertFalse(size.isVisible());
        assertTrue(speed.isVisible());
        mode.set(Style5TargetEsp.Mode.CIRCLES);
        assertTrue(speed.isVisible());
        mode.set(Style5TargetEsp.Mode.CRYSTALS);
        assertTrue(crystals.isVisible());
        assertFalse(speed.isVisible());
        size.set(30f);
        speed.set(0.1f);
        crystals.set(50);
        assertEquals(25f, size.get());
        assertEquals(0.2f, speed.get());
        assertEquals(40, crystals.get());
    }

    @Test
    void theNewVariantComesLastSoSavedChoicesKeepTheirPlace() {
        var values = TargetRenderFeature.Variant.values();
        assertEquals(TargetRenderFeature.Variant.STYLE5, values[values.length - 1]);
    }

    @Test
    void theFadeTakesThreeHundredMillisecondsAndNeverJumpsMoreThan120() {
        assertEquals(0.3f, Style5TargetEsp.stepFade(0f, true, 90), EPS);
        assertEquals(0.4f, Style5TargetEsp.stepFade(0f, true, 5000), EPS);
        assertEquals(1f, Style5TargetEsp.stepFade(0.9f, true, 100), EPS);
        assertEquals(0f, Style5TargetEsp.stepFade(0.1f, false, 100), EPS);
        assertEquals(0.3f, Style5TargetEsp.stepFade(0.3f, true, -5), EPS);
    }

    @Test
    void theOriginalPictureKeepsTheReferenceSizeOnScreen() {
        // 1000 / 10 = 100, times 15 / 30, at 70 degrees; a tenth of 4 blocks off.
        assertEquals(49.6f, Style5TargetEsp.originalPixels(15, 1, 10, 4, 70), 1e-4f);
        // Far away the floor of 10 holds: 10 * 0.5 = 5, less 9.9, so 0.3 of the size.
        assertEquals(4.5f, Style5TargetEsp.originalPixels(15, 1, 200, 99, 70), EPS);
        // A wider field of view draws it smaller.
        assertEquals(100 * 0.5f / (90 / 70f), Style5TargetEsp.originalPixels(15, 1, 10, 0, 90), 1e-4f);
        // Half faded, half the size.
        assertEquals(25f, Style5TargetEsp.originalPixels(15, 0.5f, 10, 0, 70), 1e-4f);
    }

    @Test
    void theOriginalPictureTurnsRedWithTheHurtTime() {
        assertEquals(0xD8123456, Style5TargetEsp.originalColor(0xFF123456, 1f, 0));
        int alpha = (int) (255 * 0.85f);
        assertEquals(alpha, Style5TargetEsp.originalColor(0xFF123456, 1f, 0) >>> 24);
        // hurtTime 3: |sin 1.5| of the way to red.
        float t = (float) Math.abs(Math.sin(1.5));
        int expected = Style5TargetEsp.fade(alpha << 24 | 0x123456, alpha << 24 | 0xFF0000, t);
        assertEquals(expected, Style5TargetEsp.originalColor(0xFF123456, 1f, 3));
        assertEquals((int) (0x12 * (1 - t) + 255 * t), expected >> 16 & 255);
    }

    @Test
    void coloursMixChannelByChannelAndTruncate() {
        assertEquals(0x7F7F7F7F, Style5TargetEsp.fade(0x00000000, 0xFFFFFFFF, 0.5f));
        assertEquals(0xFF7F7F7F, Style5TargetEsp.fade(0xFF000000, 0xFFFFFFFF, 0.4999f) | 0xFF000000);
        int lifted = Style5TargetEsp.pointColor(0xFF0000FF, 200, 0.35f, 0f);
        assertEquals(200, lifted >>> 24);
        assertEquals((int) (255 * 0.35f), lifted >> 16 & 255);
        int hurt = Style5TargetEsp.pointColor(0xFF0000FF, 200, 0.35f, 1f);
        assertEquals(0xC8FF4040, hurt);
    }

    @Test
    void ghostsSwirlRoundTheMiddleOfTheBody() {
        float[] out = new float[5];
        assertTrue(Style5TargetEsp.ghost(0, 0, 0, 0, 1f, 0.6f, 1.8f, out));
        // The first point: half the trail, 0.8 of the width out, no wave yet.
        assertEquals(0.48f, out[0], 1e-6f);
        assertEquals(1.0f, out[1], 1e-6f);
        assertEquals(0f, out[2], 1e-6f);
        assertEquals(0.25f, out[3], EPS);
        assertEquals(0.5f, out[4], EPS);
        // A narrow body still gets 0.55 blocks; the last point is 0.975 along.
        assertTrue(Style5TargetEsp.ghost(1, 19, 0, 0, 1f, 0.3f, 1.8f, out));
        double angle = (19 / 20.0 + 1 / 3.0) % 1.0 * 2 * Math.PI;
        double radius = 0.55f * (0.6f + 0.975f * 0.4f);
        assertEquals(Math.cos(angle) * radius, out[0], 1e-5);
        assertEquals(0.975f * 0.5f, out[3], EPS);
        // Faded right out nothing is drawn.
        assertFalse(Style5TargetEsp.ghost(0, 0, 0, 0, 0.01f, 0.6f, 1.8f, out));
    }

    @Test
    void circlesRunInThreeClustersAboveTheMiddle() {
        float[] out = new float[5];
        Style5TargetEsp.circlePoint(0, 0, 0, 0, 1f, 0.6f, 1.8f, out);
        double angle = 0.9 * 2 * Math.PI;
        assertEquals(Math.cos(angle) * 0.48 * 0.875, out[0], 1e-5);
        assertEquals(1.8f * 0.6f + 0.25f, out[1], 1e-5);
        Style5TargetEsp.circlePoint(2, 5, 0.25, 0.25, 1f, 0.6f, 1.8f, out);
        double fraction = (0.25 + 2 / 3.0 + 0.1) % 1.0;
        assertEquals(Math.sin(fraction * 2 * Math.PI) * 0.48 * 1.125, out[2], 1e-5);
        assertEquals(1.8f * 0.6f + 0.3 + 0.25, out[1], 1e-5);
    }

    @Test
    void crystalsSitRoundTheBodyAtSeededHeights() {
        float[] out = new float[4];
        Style5TargetEsp.crystal(0, 14, 0f, 0.3f, 1.8f, out);
        float seed1 = (float) Math.sin(0.3f) * 0.5f + 0.5f;
        float seed2 = (float) Math.cos(0.7f) * 0.5f + 0.5f;
        float seed3 = (float) Math.sin(1.1f) * 0.5f + 0.5f;
        assertEquals(seed1 * 12f, out[3], EPS);
        assertEquals(seed2 * 1.8f, out[1], EPS);
        float radius = 0.3f + 0.25f + seed3 * 0.15f;
        assertEquals(radius * (float) Math.cos(Math.toRadians(seed1 * 12f)), out[0], EPS);
        Style5TargetEsp.crystal(7, 14, 60f, 0.3f, 1.8f, out);
        assertEquals(60f + 180f + ((float) Math.sin(7 * 1.7f + 0.3f) * 0.5f + 0.5f) * 12f, out[3], 1e-4f);
        assertEquals(1f, Style5TargetEsp.easeOutCubic(1f), EPS);
        assertEquals(0.875f, Style5TargetEsp.easeOutCubic(0.5f), EPS);
    }

    @Test
    void onlyAnAllZeroIdMarksAPlayerAsAnNpc() {
        assertTrue(Style5TargetEsp.zero(new UUID(0, 0)));
        assertFalse(Style5TargetEsp.zero(new UUID(0, 1)));
        assertFalse(Style5TargetEsp.zero(null));
    }

    @Test
    void theMarkKeepsTheOwnersRange() {
        assertEquals(400.0, Style5TargetEsp.MAX_DISTANCE_SQUARED);
        assertEquals(1000L, Style5TargetEsp.HOLD_MILLIS);
    }

    @Test
    void hurtRedLastsTenTicks() {
        assertEquals(1f, Style5TargetEsp.hurtFactor(10, 0f), EPS);
        assertEquals(0.45f, Style5TargetEsp.hurtFactor(5, 0.5f), EPS);
        assertEquals(0f, Style5TargetEsp.hurtFactor(0, 0.5f), EPS);
    }

    @Test
    void theOriginalPictureStepsOutOfTheBodyTowardTheCamera() {
        assertEquals(0.739, Style5TargetEsp.towardCamera(0.9f, 5.0), 1.0e-6);
        assertEquals(0.5, Style5TargetEsp.towardCamera(0.9f, 1.0), 1.0e-6, "never closer than half a block to the camera");
        assertEquals(0.0, Style5TargetEsp.towardCamera(0.9f, 0.3), 0.0, "never behind the middle");
    }
}
