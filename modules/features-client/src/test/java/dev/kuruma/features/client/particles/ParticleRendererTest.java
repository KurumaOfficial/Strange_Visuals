package dev.kuruma.features.client.particles;

import com.mojang.blaze3d.vertex.PoseStack;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class ParticleRendererTest {
    @Test
    void cubeAndPyramidBloomUsesSoupFiveTimesSize() {
        assertEquals(5.0f, ParticleRenderer.bloomQuadSize(1.0f), 1.0e-6);
        assertEquals(20.0f, ParticleRenderer.bloomQuadSize(4.0f), 1.0e-6);
    }

    @Test
    void geometricModesUseLineGeometry() {
        assertFalse(ParticleMode.CUBE.textured());
        assertFalse(ParticleMode.PYRAMID.textured());
        assertFalse(ParticleMode.NETWORK.textured());
    }

    @Test
    void rawQuadOffsetMatchesPoseTransform() {
        Quaternionf camera = new Quaternionf().rotationXYZ(0.31f, -0.72f, 0.11f);
        Quaternionf spin = new Quaternionf().rotationZ(0.43f);
        Quaternionf combined = new Quaternionf(camera).mul(spin);
        float x = 1.25f;
        float y = -0.5f;
        float z = 2.75f;
        float half = 0.4f;
        float[] locals = {-half, -half, half, -half, half, half, -half, half};

        for (int index = 0; index < locals.length; index += 2) {
            verifyQuadCorner(camera, combined, x, y, z, locals[index], locals[index + 1], 0.0f);
            verifyQuadCorner(camera, combined, x, y, z, locals[index], locals[index + 1], half);
        }
    }

    private static void verifyQuadCorner(
        Quaternionf camera,
        Quaternionf combined,
        float x,
        float y,
        float z,
        float localX,
        float localY,
        float pivot
    ) {
        PoseStack pose = new PoseStack();
        pose.translate(x, y, z);
        pose.mulPose(camera);
        pose.mulPose(new Quaternionf().rotationZ(0.43f));
        pose.scale(ParticleRenderer.WORLD_SCALE, ParticleRenderer.WORLD_SCALE, ParticleRenderer.WORLD_SCALE);
        if (pivot != 0.0f) {
            pose.translate(pivot, pivot, 0.0f);
        }
        Vector3f expected = pose.last()
            .pose()
            .transformPosition(new Vector3f(localX, localY, 0.0f));

        Vector3f actual = new Vector3f();
        ParticleRenderer.rawQuadOffset(combined, localX + pivot, localY + pivot, actual);
        actual.add(x, y, z);

        assertEquals(expected.x, actual.x, 1.0e-4f);
        assertEquals(expected.y, actual.y, 1.0e-4f);
        assertEquals(expected.z, actual.z, 1.0e-4f);
    }
}
