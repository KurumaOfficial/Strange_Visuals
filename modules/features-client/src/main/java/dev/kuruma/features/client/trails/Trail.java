package dev.kuruma.features.client.trails;

/**
 * One trail segment between two interpolated player positions.
 *
 * <p>Endpoints are stored as floats so the history and per-frame interpolation do not allocate
 * vectors. The lifetime cache is unchanged from the Soup-compatible renderer.</p>
 */
final class Trail {
    private final float fromX;
    private final float fromY;
    private final float fromZ;
    private final float toX;
    private final float toY;
    private final float toZ;
    private final int color;
    private final float entityHeight;
    private final long creationMs;
    private final long lifetimeMs;
    private long cacheMs = -1L;
    private float progress;
    private float alpha;

    Trail(
        float fromX,
        float fromY,
        float fromZ,
        float toX,
        float toY,
        float toZ,
        int color,
        float entityHeight,
        long lifetimeMs,
        long creationMs
    ) {
        this.fromX = fromX;
        this.fromY = fromY;
        this.fromZ = fromZ;
        this.toX = toX;
        this.toY = toY;
        this.toZ = toZ;
        this.color = color;
        this.entityHeight = entityHeight;
        this.lifetimeMs = lifetimeMs;
        this.creationMs = creationMs;
    }

    float interpolateX(float partialTick) {
        return fromX + (toX - fromX) * partialTick;
    }

    float interpolateY(float partialTick) {
        return fromY + (toY - fromY) * partialTick;
    }

    float interpolateZ(float partialTick) {
        return fromZ + (toZ - fromZ) * partialTick;
    }

    float toX() {
        return toX;
    }

    float toY() {
        return toY;
    }

    float toZ() {
        return toZ;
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
