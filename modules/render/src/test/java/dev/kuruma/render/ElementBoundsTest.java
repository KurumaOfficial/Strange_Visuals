package dev.kuruma.render;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import net.minecraft.client.gui.navigation.ScreenRectangle;
import org.joml.Matrix3x2f;
import org.junit.jupiter.api.Test;

/** Bounds are the transformed hull, clipped by the scissor, reused while unchanged. */
class ElementBoundsTest {

    @Test
    void hullOfAnIdentityQuadRoundsOutwards() {
        ScreenRectangle bounds = ElementBounds.of(new Matrix3x2f(), 1.5f, 2.5f, 10.2f, 4.0f, null, null);
        assertEquals(new ScreenRectangle(1, 2, 10, 2), bounds);
    }

    @Test
    void poseScalesAndTranslates() {
        Matrix3x2f pose = new Matrix3x2f().translate(5, 5).scale(2);
        assertEquals(new ScreenRectangle(5, 5, 20, 10), ElementBounds.of(pose, 0, 0, 10, 5, null, null));
    }

    @Test
    void scissorClipsAndHides() {
        ScreenRectangle scissor = new ScreenRectangle(0, 0, 8, 8);
        assertEquals(new ScreenRectangle(4, 4, 4, 4),
            ElementBounds.of(new Matrix3x2f(), 4, 4, 20, 20, scissor, null));
        assertNull(ElementBounds.of(new Matrix3x2f(), 10, 10, 20, 20, scissor, null));
    }

    @Test
    void anUnchangedElementReusesItsRectangle() {
        ScreenRectangle first = ElementBounds.of(new Matrix3x2f(), 0, 0, 10, 10, null, null);
        assertSame(first, ElementBounds.of(new Matrix3x2f(), 0, 0, 10, 10, null, first));
    }
}
