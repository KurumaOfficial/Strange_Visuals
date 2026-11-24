package dev.kuruma.api.client;

import org.joml.Vector3f;

/**
 * Where a point of the world appears on screen this frame, with the camera and projection the
 * world was drawn with. Render thread.
 */
public interface WorldProjection {

    /**
     * Projects a world point into GUI-scaled screen coordinates.
     *
     * @param out receives x and y in GUI units and z, the depth (0 at the near plane, 1 at the far one)
     * @return {@code false} when the point is behind the camera or no world frame has been drawn
     */
    boolean project(double x, double y, double z, Vector3f out);

    /**
     * Unprojects GUI-scaled coordinates and depth (0 to 1) into a camera-relative world point.
     * Returns false before a usable world projection is available.
     */
    default boolean unprojectRelative(float x, float y, float depth, Vector3f out) {
        return false;
    }

    /**
     * Copies the last world frame's camera-relative view-projection matrix (projection times view)
     * and the camera position it was drawn from, for screen effects that reproject pixels.
     *
     * @return {@code false}, leaving both untouched, before a world frame has been drawn
     */
    default boolean lastFrame(org.joml.Matrix4f viewProjection, org.joml.Vector3d camera) {
        return false;
    }

    /** Called by the hooks module as the world starts drawing, with that frame's matrices. */
    void frame(org.joml.Matrix4f view, org.joml.Matrix4f projection, net.minecraft.world.phys.Vec3 camera);
}
