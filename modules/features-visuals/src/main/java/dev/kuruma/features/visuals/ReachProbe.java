package dev.kuruma.features.visuals;

import net.minecraft.world.phys.AABB;

/** The reach test of the game's own hit check, on numbers: how far a point is from the nearest point of a box. */
final class ReachProbe {

    private ReachProbe() {
    }

    /** The squared distance from a point to a box; zero inside it. */
    static double distanceSquared(double x, double y, double z, AABB box) {
        double dx = x - Math.clamp(x, box.minX, box.maxX);
        double dy = y - Math.clamp(y, box.minY, box.maxY);
        double dz = z - Math.clamp(z, box.minZ, box.maxZ);
        return dx * dx + dy * dy + dz * dz;
    }

    /** Whether a box is within {@code range} blocks of the point, the edge included. */
    static boolean reaches(double x, double y, double z, AABB box, double range) {
        return distanceSquared(x, y, z, box) <= range * range;
    }
}
