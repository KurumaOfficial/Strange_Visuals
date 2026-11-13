package dev.kuruma.features.client.render;

import net.fabricmc.fabric.api.client.rendering.v1.world.WorldExtractionContext;
import net.minecraft.world.phys.Vec3;
import org.joml.FrustumIntersection;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;

/**
 * Allocation-free world culling frustum rebuilt from the extraction matrices.
 *
 * <p>{@link WorldExtractionContext#frustum()} is normally present, but some renderers need an
 * exact box test for many small primitives and cannot allocate an {@code AABB} per test.
 * Reproducing the vanilla {@code Frustum} matrix ({@code cullProjection * view}) in a reusable
 * {@link FrustumIntersection} gives the same plane test with only six float arguments.</p>
 */
public final class WorldCullFrustum {
    private final Matrix4f matrix = new Matrix4f();
    private final FrustumIntersection intersection = new FrustumIntersection();
    private double cameraX;
    private double cameraY;
    private double cameraZ;
    private boolean ready;

    /**
     * Rebuilds the frustum for the current frame.
     *
     * @param context extraction context
     */
    public void capture(WorldExtractionContext context) {
        Vec3 camera = context.camera().position();
        capture(context.cullProjectionMatrix(), context.viewMatrix(), camera.x, camera.y, camera.z);
    }

    void capture(
        Matrix4fc cullProjection,
        Matrix4fc view,
        double cameraX,
        double cameraY,
        double cameraZ
    ) {
        matrix.set(cullProjection).mul(view);
        intersection.set(matrix);
        this.cameraX = cameraX;
        this.cameraY = cameraY;
        this.cameraZ = cameraZ;
        ready = true;
    }

    /** Marks the frustum as unavailable; all tests report visible. */
    public void clear() {
        ready = false;
    }

    /**
     * Tests an axis-aligned box against the current frame frustum.
     *
     * @param minX box minimum X
     * @param minY box minimum Y
     * @param minZ box minimum Z
     * @param maxX box maximum X
     * @param maxY box maximum Y
     * @param maxZ box maximum Z
     * @return {@code true} when the box intersects the frustum or no frustum is available
     */
    public boolean isVisible(
        double minX,
        double minY,
        double minZ,
        double maxX,
        double maxY,
        double maxZ
    ) {
        if (!ready) {
            return true;
        }
        return intersection.testAab(
            (float) (minX - cameraX),
            (float) (minY - cameraY),
            (float) (minZ - cameraZ),
            (float) (maxX - cameraX),
            (float) (maxY - cameraY),
            (float) (maxZ - cameraZ)
        );
    }

    /**
     * Returns whether a frustum has been captured.
     *
     * @return {@code true} when the frustum is ready
     */
    public boolean ready() {
        return ready;
    }
}
