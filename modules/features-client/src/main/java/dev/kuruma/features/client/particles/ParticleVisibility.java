package dev.kuruma.features.client.particles;

import net.minecraft.client.renderer.culling.Frustum;

/**
 * Soup-style particle visibility test.
 *
 * <p>Soup wraps each particle in a tiny AABB before culling. The AABB is immutable in 1.21.11, so
 * the hot path approximates it with seven point tests instead of allocating a box per particle per
 * frame. The center test keeps the common visible case to one check; the axis offsets cover the
 * particle's small radius at the screen edge.</p>
 */
public final class ParticleVisibility {
    private ParticleVisibility() {
    }

    /**
     * Returns whether a particle's small bounding box intersects the frustum.
     *
     * @param frustum extraction frustum, or {@code null} when culling is unavailable
     * @param x       particle center x
     * @param y       particle center y
     * @param z       particle center z
     * @param size    particle half-size
     * @return {@code true} when the particle should be drawn
     */
    public static boolean isVisible(
        Frustum frustum,
        float x,
        float y,
        float z,
        float size
    ) {
        if (frustum == null) {
            return true;
        }
        if (frustum.pointInFrustum(x, y, z)) {
            return true;
        }
        return frustum.pointInFrustum(x + size, y, z)
            || frustum.pointInFrustum(x - size, y, z)
            || frustum.pointInFrustum(x, y + size, z)
            || frustum.pointInFrustum(x, y - size, z)
            || frustum.pointInFrustum(x, y, z + size)
            || frustum.pointInFrustum(x, y, z - size);
    }
}
