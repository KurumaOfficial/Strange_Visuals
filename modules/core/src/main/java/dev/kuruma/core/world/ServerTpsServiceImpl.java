package dev.kuruma.core.world;

import dev.kuruma.api.world.ServerTpsService;

/**
 * Estimates the server TPS from the vanilla time-packet cadence.
 *
 * <p>Reads happen on the HUD render thread while the packet hook writes on the client thread; the
 * estimate is a single {@code volatile} float. The measurement matches Soup's
 * {@code ServerUtil}: {@code 20 × (1 s / elapsed)}, clamped to {@code [0, 20]}.</p>
 */
public final class ServerTpsServiceImpl implements ServerTpsService {
    static final float MAX_TPS = 20.0f;
    private static final float SECOND_NANOS = 1.0E9f;

    private long lastNanos;
    private volatile float tps = MAX_TPS;

    /**
     * Records one server time packet and updates the estimate.
     */
    public void recordTimePacket() {
        record(System.nanoTime());
    }

    void record(long nowNanos) {
        long previous = lastNanos;
        lastNanos = nowNanos;
        if (previous == 0L) {
            return;
        }
        long elapsed = nowNanos - previous;
        if (elapsed <= 0L) {
            return;
        }
        float raw = MAX_TPS * (SECOND_NANOS / elapsed);
        tps = Math.max(0.0f, Math.min(MAX_TPS, raw));
    }

    @Override
    public float tps() {
        return tps;
    }
}
