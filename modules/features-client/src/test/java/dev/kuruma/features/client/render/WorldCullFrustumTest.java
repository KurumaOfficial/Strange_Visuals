package dev.kuruma.features.client.render;

import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.world.phys.AABB;
import org.joml.Matrix4f;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WorldCullFrustumTest {
    @Test
    void matchesVanillaFrustumForBoxes() {
        Matrix4f projection = new Matrix4f().perspective(
            (float) Math.toRadians(70.0),
            16.0f / 9.0f,
            0.05f,
            1000.0f
        );
        double cameraX = 10.0;
        double cameraY = 20.0;
        double cameraZ = 30.0;
        Matrix4f view = new Matrix4f().translation(
            (float) -cameraX,
            (float) -cameraY,
            (float) -cameraZ
        );
        Frustum vanilla = new Frustum(view, projection);
        vanilla.prepare(cameraX, cameraY, cameraZ);
        WorldCullFrustum cull = new WorldCullFrustum();
        cull.capture(projection, view, cameraX, cameraY, cameraZ);

        for (int x = -40; x <= 40; x += 10) {
            for (int y = -20; y <= 40; y += 10) {
                for (int z = -40; z <= 40; z += 10) {
                    AABB box = new AABB(
                        cameraX + x - 0.5,
                        cameraY + y - 0.5,
                        cameraZ + z - 0.5,
                        cameraX + x + 0.5,
                        cameraY + y + 0.5,
                        cameraZ + z + 0.5
                    );
                    assertEquals(
                        vanilla.isVisible(box),
                        cull.isVisible(
                            box.minX,
                            box.minY,
                            box.minZ,
                            box.maxX,
                            box.maxY,
                            box.maxZ
                        ),
                        "box at " + x + ", " + y + ", " + z
                    );
                }
            }
        }
    }

    @Test
    void cullsBehindCameraAndKeepsBoxInFront() {
        Matrix4f projection = new Matrix4f().perspective(
            (float) Math.toRadians(70.0),
            16.0f / 9.0f,
            0.05f,
            1000.0f
        );
        WorldCullFrustum cull = new WorldCullFrustum();
        Matrix4f view = new Matrix4f().rotationY((float) Math.PI);
        cull.capture(projection, view, 0.0, 0.0, 0.0);

        assertTrue(cull.isVisible(-0.5, -0.5, 4.5, 0.5, 0.5, 5.5));
        assertFalse(cull.isVisible(-0.5, -0.5, -5.5, 0.5, 0.5, -4.5));
    }

    @Test
    void missingFrustumKeepsGeometryVisible() {
        WorldCullFrustum cull = new WorldCullFrustum();
        assertFalse(cull.ready());
        assertTrue(cull.isVisible(-1.0, -1.0, -1.0, 1.0, 1.0, 1.0));
    }
}
