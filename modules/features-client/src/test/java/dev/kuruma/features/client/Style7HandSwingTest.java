package dev.kuruma.features.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.junit.jupiter.api.Test;

/** The seventh style's swings (ADR-0416): the rest pose, the strength and the turn that has none. */
final class Style7HandSwingTest {

    private static Matrix4f pose(HandTweaksFeature.SwingType type, int side, float progress, float strength) {
        PoseStack stack = new PoseStack();
        Style7HandSwing.apply(stack, type, side, progress, strength);
        return new Matrix4f(stack.last().pose());
    }

    @Test
    void everySwingStartsAtTheFixedOffset() {
        for (HandTweaksFeature.SwingType type : HandTweaksFeature.SwingType.values()) {
            if (type.style7()) {
                Vector3f where = pose(type, 1, 0f, 20f).getTranslation(new Vector3f());
                assertEquals(0.56f, where.x, 1.0e-6f, type.name());
                assertEquals(-0.52f, where.y, 1.0e-6f, type.name());
                assertEquals(-0.72f, where.z, 1.0e-6f, type.name());
                Vector3f left = pose(type, -1, 0f, 20f).getTranslation(new Vector3f());
                assertEquals(-0.56f, left.x, 1.0e-6f, type.name());
            }
        }
    }

    @Test
    void onlyTheMiddleThreeReadTheStrength() {
        assertFalse(Style7HandSwing.usesStrength(HandTweaksFeature.SwingType.STYLE7_1));
        assertTrue(Style7HandSwing.usesStrength(HandTweaksFeature.SwingType.STYLE7_2));
        assertTrue(Style7HandSwing.usesStrength(HandTweaksFeature.SwingType.STYLE7_3));
        assertTrue(Style7HandSwing.usesStrength(HandTweaksFeature.SwingType.STYLE7_4));
        assertFalse(Style7HandSwing.usesStrength(HandTweaksFeature.SwingType.STYLE7_5));
        for (HandTweaksFeature.SwingType type : new HandTweaksFeature.SwingType[] {HandTweaksFeature.SwingType.STYLE7_1,
            HandTweaksFeature.SwingType.STYLE7_5}) {
            assertEquals(pose(type, 1, 0.4f, 20f), pose(type, 1, 0.4f, 75f), type.name());
        }
        for (HandTweaksFeature.SwingType type : new HandTweaksFeature.SwingType[] {HandTweaksFeature.SwingType.STYLE7_2,
            HandTweaksFeature.SwingType.STYLE7_4}) {
            assertFalse(pose(type, 1, 0.4f, 20f).equals(pose(type, 1, 0.4f, 75f), 1.0e-6f), type.name());
        }
    }

    @Test
    void theFifthTurnsWholeOnceAndComesBack() {
        assertTrue(pose(HandTweaksFeature.SwingType.STYLE7_5, 1, 1f, 20f)
            .equals(pose(HandTweaksFeature.SwingType.STYLE7_5, 1, 0f, 20f), 1.0e-5f));
        assertFalse(pose(HandTweaksFeature.SwingType.STYLE7_5, 1, 0.5f, 20f)
            .equals(pose(HandTweaksFeature.SwingType.STYLE7_5, 1, 0f, 20f), 1.0e-3f));
    }
}
