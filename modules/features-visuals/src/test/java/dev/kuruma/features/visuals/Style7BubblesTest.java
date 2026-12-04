package dev.kuruma.features.visuals;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.IntSetting;
import org.junit.jupiter.api.Test;

/** The seventh style's hit bubble and jump circle against the reference's envelopes and settings (ADR-0432). */
final class Style7BubblesTest {

    @Test
    void theBubbleGrowsInForASecondAndIsGoneAt1600() {
        assertEquals(0.0f, Style7Bubbles.strength(0), 1e-6f);
        assertEquals(1.0f - (float) Math.pow(2.0, -5.0), Style7Bubbles.strength(500), 1e-6f);
        assertEquals(1.0f, Style7Bubbles.strength(1000), 1e-6f);
        // the fade: one minus the exponential-in of the share of the 600 ms
        assertEquals(1.0f - (float) Math.pow(2.0, 5.0 - 10.0), Style7Bubbles.strength(1300), 1e-6f);
        assertEquals(0.0f, Style7Bubbles.strength(1600), 1e-6f);
        assertEquals(0.0f, Style7Bubbles.strength(1601), 1e-6f);
        assertEquals(0.0f, Style7Bubbles.strength(3400), 1e-6f);
    }

    @Test
    void theSpinSettlesTowardsTwoOverFiveSeconds() {
        assertEquals(0.0f, Style7Bubbles.spin(0), 1e-6f);
        assertEquals(1.5f, Style7Bubbles.spin(1000), 1e-6f);
        assertEquals(2.0f, Style7Bubbles.spin(5000), 1e-6f);
        assertEquals(2.0f, Style7Bubbles.spin(9000), 1e-6f);
    }

    @Test
    void theAlphaByteIsCutNotRounded() {
        assertEquals(0, Style7Bubbles.alphaByte(0.0f));
        assertEquals(127, Style7Bubbles.alphaByte(0.5f));
        assertEquals(255, Style7Bubbles.alphaByte(1.0f));
        assertEquals(255, Style7Bubbles.alphaByte(1.4f));
        assertEquals(0, Style7Bubbles.alphaByte(-0.2f));
        assertEquals(3500L, Style7Bubbles.LIFE);
        assertEquals(10000.0, Style7Bubbles.DROP_DISTANCE_SQUARED);
    }

    @Test
    void theCircleChasesItsTargetByTheSineOutOfTheFrame() {
        // 250 ms to come in; a 25 ms frame is a tenth of it: sin(0.05 pi) of the way
        assertEquals((float) Math.sin(0.05 * Math.PI), Style7JumpCircles.chase(0.0f, 1.0f, 25, 250), 1e-6f);
        // a frame as long as the duration, or longer, lands on the target
        assertEquals(1.0f, Style7JumpCircles.chase(0.2f, 1.0f, 250, 250));
        assertEquals(0.0f, Style7JumpCircles.chase(0.7f, 0.0f, 4000, 250));
        // no time passed, no move
        assertEquals(0.4f, Style7JumpCircles.chase(0.4f, 1.0f, 0, 250), 1e-6f);
        assertEquals(0.4f, Style7JumpCircles.chase(0.4f, 1.0f, -5, 250), 1e-6f);
        assertEquals(1.0f, Style7JumpCircles.chase(0.4f, 1.0f, 1, 0));
        assertEquals(250L, Style7JumpCircles.millis(5));
        assertEquals(50L, Style7JumpCircles.millis(0));
    }

    @Test
    @SuppressWarnings("unchecked")
    void theSeventhStyleSettingsOfTheBubbleAndTheCircle() {
        HitBubblesFeature bubbles = new HitBubblesFeature();
        var bubbleVariant = (EnumSetting<HitBubblesFeature.Variant>) bubbles.setting("variant").orElseThrow();
        var bubbleGroup = bubbles.setting("style7").orElseThrow();
        var bubbleClient = (BooleanSetting) bubbles.setting("style7clientcolor").orElseThrow();
        var bubbleColor = (ColorSetting) bubbles.setting("style7color").orElseThrow();
        assertFalse(bubbleGroup.isVisible());
        bubbleVariant.set(HitBubblesFeature.Variant.STYLE7);
        assertTrue(bubbleGroup.isVisible());
        assertFalse(bubbleClient.get());
        assertEquals(0xFFFFFFFF, bubbleColor.get());

        JumpCirclesFeature circles = new JumpCirclesFeature();
        var circleVariant = (EnumSetting<JumpCirclesFeature.Variant>) circles.setting("variant").orElseThrow();
        var circleGroup = circles.setting("style7").orElseThrow();
        var look = (EnumSetting<Style7JumpCircles.Look>) circles.setting("style7look").orElseThrow();
        var size = (FloatSetting) circles.setting("style7size").orElseThrow();
        var life = (IntSetting) circles.setting("style7life").orElseThrow();
        var spawn = (IntSetting) circles.setting("style7spawn").orElseThrow();
        var die = (IntSetting) circles.setting("style7die").orElseThrow();
        assertFalse(circleGroup.isVisible());
        circleVariant.set(JumpCirclesFeature.Variant.STYLE7);
        assertTrue(circleGroup.isVisible());
        assertEquals(Style7JumpCircles.Look.GLOW, look.value());
        assertEquals(2.0f, size.get(), 1e-6f);
        size.set(9f);
        assertEquals(6.0f, size.get(), 1e-6f);
        size.set(0f);
        assertEquals(1.0f, size.get(), 1e-6f);
        assertEquals(5, life.get());
        assertEquals(5, spawn.get());
        assertEquals(5, die.get());
        die.set(99);
        assertEquals(20, die.get());
    }
}
