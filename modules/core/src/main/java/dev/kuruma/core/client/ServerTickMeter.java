package dev.kuruma.core.client;

import dev.kuruma.api.client.ServerTicks;
import dev.kuruma.api.client.ServerTimeUpdates;
import java.util.function.LongSupplier;

/**
 * Measures the server's tick rate from the gaps between its time updates. The server sends one
 * every 20 ticks, so a gap of one second means 20 TPS and two seconds 10.
 */
public final class ServerTickMeter implements ServerTicks, ServerTimeUpdates {

    private static final int SAMPLES = 5;
    /** A longer gap means the connection paused or changed, not a slow server. */
    private static final long STALE_MILLIS = 15_000;

    private final LongSupplier clock;
    private final float[] samples = new float[SAMPLES];
    private int count;
    private int next;
    private long last = -1;

    public ServerTickMeter(LongSupplier clock) {
        this.clock = clock;
    }

    @Override
    public void timeUpdate() {
        long now = clock.getAsLong();
        if (last >= 0) {
            long gap = now - last;
            if (gap > STALE_MILLIS) {
                reset();
            } else if (gap > 0) {
                samples[next] = Math.min(20, 20_000f / gap);
                next = (next + 1) % SAMPLES;
                count = Math.min(SAMPLES, count + 1);
            }
        }
        last = now;
    }

    /** Forgets the measurements, as on leaving a server. */
    public void reset() {
        count = 0;
        next = 0;
        last = -1;
    }

    @Override
    public long millisSinceUpdate() {
        return last < 0 ? 0 : Math.max(0, clock.getAsLong() - last);
    }

    @Override
    public float tps() {
        if (count == 0) {
            return 20;
        }
        float sum = 0;
        for (int i = 0; i < count; i++) {
            sum += samples[i];
        }
        return sum / count;
    }
}
