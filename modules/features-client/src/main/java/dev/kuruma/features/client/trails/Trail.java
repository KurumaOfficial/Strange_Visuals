package dev.kuruma.features.client.trails;

import net.minecraft.world.phys.Vec3;

/**
 * One trail segment between two interpolated player positions.
 */
final class Trail {
    private final Vec3 from;
    private final Vec3 to;
    private final int color;
    private final float entityHeight;
    private final long creationMs;
    private final long lifetimeMs;
    private long cacheMs = -1L;
    private float progress;
    private float alpha;

    Trail(
        Vec3 from,
        Vec3 to,
        int color,
        float entityHeight,
        long lifetimeMs,
        long creationMs
    ) {
        this.from = from;
        this.to = to;
        this.color = color;
        this.entityHeight = entityHeight;
        this.lifetimeMs = lifetimeMs;
        this.creationMs = creationMs;
    }

    Vec3 interpolate(float partialTick) {
        return new Vec3(
            from.x + (to.x - from.x) * partialTick,
            from.y + (to.y - from.y) * partialTick,
            from.z + (to.z - from.z) * partialTick
        );
    }

    Vec3 to() {
        return to;
    }

    int color() {
        return color;
    }

    float entityHeight() {
        return entityHeight;
    }

    float progress() {
        updateCache();
        return progress;
    }

    float alpha() {
        updateCache();
        return alpha;
    }

    boolean expired(long nowMs) {
        return nowMs - creationMs >= lifetimeMs;
    }

    private void updateCache() {
        long now = System.currentTimeMillis();
        if (now == cacheMs) {
            return;
        }
        cacheMs = now;
        progress = Math.min(1.0f, (float) (now - creationMs) / (float) lifetimeMs);
        alpha = 1.0f - progress;
    }
}
