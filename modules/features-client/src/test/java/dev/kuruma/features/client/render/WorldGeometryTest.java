package dev.kuruma.features.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Quaternionf;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WorldGeometryTest {
    @Test
    void alphaMultiplicationMirrorsSoup() {
        assertEquals(0x1AFF0000, WorldGeometry.multiplyAlpha(0xFFFF0000, 0.1f));
        assertEquals(0x40FF0000, WorldGeometry.multiplyAlpha(0x80FF0000, 0.5f));
        assertEquals(0x00FF0000, WorldGeometry.multiplyAlpha(0xFFFF0000, 0.0f));
        assertEquals(0xFFFF0000, WorldGeometry.multiplyAlpha(0xFFFF0000, 1.0f));
        assertEquals(0xFFFF0000, WorldGeometry.multiplyAlpha(0xFFFF0000, 2.0f));
        assertEquals(0x00FFFF00, WorldGeometry.multiplyAlpha(0x00FFFF00, 2.0f));
    }

    @Test
    void damageTintLerpsRgbTowardRed() {
        assertEquals(0x80FF0000, WorldGeometry.lerpToRed(0x80FF0000, 0.0f));
        assertEquals(0x80FF0000, WorldGeometry.lerpToRed(0x80FF0000, 1.0f));
        assertEquals(0xFFFF0000, WorldGeometry.lerpToRed(0xFF0000FF, 1.0f));
        assertEquals(0xFF800080, WorldGeometry.lerpToRed(0xFF0000FF, 0.5f));
        assertEquals(0xFFFF8080, WorldGeometry.lerpToRed(0xFFFFFFFF, 0.5f));
        assertEquals(0xFFFF8000, WorldGeometry.lerpToRed(0xFFFFFF00, 0.5f));
    }

    @Test
    void damageTintClampsProgress() {
        assertEquals(0xFFFF0000, WorldGeometry.lerpToRed(0xFF00FF00, 2.0f));
        assertEquals(0xFF00FF00, WorldGeometry.lerpToRed(0xFF00FF00, -1.0f));
    }

    @Test
    void damageTintEndpointsAreExact() {
        assertEquals(0x80123456, WorldGeometry.lerpToRed(0x80123456, 0.0f));
        assertEquals(0x80FF0000, WorldGeometry.lerpToRed(0x80123456, 1.0f));
    }

    @Test
    void identityPoseDetectionOnlyAcceptsExactIdentity() {
        PoseStack pose = new PoseStack();
        assertTrue(WorldGeometry.isIdentity(pose.last()));

        pose.pushPose();
        pose.translate(0.0f, 1.0f, 0.0f);
        assertFalse(WorldGeometry.isIdentity(pose.last()));
        pose.popPose();

        pose.pushPose();
        pose.mulPose(new Quaternionf().rotationZ(0.1f));
        assertFalse(WorldGeometry.isIdentity(pose.last()));
        pose.popPose();

        assertTrue(WorldGeometry.isIdentity(pose.last()));
    }

    @Test
    void rawPoseToggleDisablesIdentityFastPath() {
        PoseStack pose = new PoseStack();
        WorldGeometry.setRawPoseEnabled(false);
        try {
            assertFalse(WorldGeometry.isIdentity(pose.last()));
        } finally {
            WorldGeometry.setRawPoseEnabled(true);
        }
        assertTrue(WorldGeometry.isIdentity(pose.last()));
    }
}
