package dev.kuruma.features.hud.gps;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;

/**
 * Mutable GPS target shared by the commands, tick logic and renderer.
 */
final class GpsState {
    private BlockPos target;
    private boolean ignoreY;

    void set(int x, int y, int z, boolean ignoreY) {
        this.target = new BlockPos(x, y, z);
        this.ignoreY = ignoreY;
    }

    void clear() {
        target = null;
        ignoreY = false;
    }

    BlockPos target() {
        return target;
    }

    boolean ignoreY() {
        return ignoreY;
    }

    /**
     * Returns the horizontal distance from the player to the target.
     *
     * @param player       player
     * @param partialTick  interpolation factor
     * @return distance in blocks, or {@code 0} without a target
     */
    float distance(Player player, float partialTick) {
        BlockPos pos = target;
        if (pos == null) {
            return 0.0f;
        }
        return horizontalDistance(player.getX(partialTick), player.getZ(partialTick), pos);
    }

    static float horizontalDistance(double playerX, double playerZ, BlockPos target) {
        double dx = target.getX() - playerX;
        double dz = target.getZ() - playerZ;
        return (float) Math.sqrt(dx * dx + dz * dz);
    }
}
