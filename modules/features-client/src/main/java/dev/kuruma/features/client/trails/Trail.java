package dev.kuruma.features.client.trails;

/**
 * One trail segment between two interpolated player positions.
 *
 * <p>Endpoints are stored as floats so the history and per-frame interpolation do not allocate
 * vectors. Instances are pooled by the feature and reset for reuse; the lifetime cache is unchanged
 * from the Soup-compatible renderer.</p>
 */
final class Trail {
    private float fromX;
    private float fromY;
    private float fromZ;
    private float toX;
    private float toY;
    private float toZ;
    private int color;
    private float entityHeight;
    private long creationMs;
    private long lifetimeMs;
    private long cacheMs = -1L;
    private float progress;
    private float alpha;

    Trail() {
    }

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
        reset(
            fromX,
            fromY,
            fromZ,
            toX,
            toY,
            toZ,
            color,
            entityHeight,
            lifetimeMs,
            creationMs
        );
    }

    void reset(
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
        this.cacheMs = -1L;
        this.progress = 0.0f;
        this.alpha = 1.0f;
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
