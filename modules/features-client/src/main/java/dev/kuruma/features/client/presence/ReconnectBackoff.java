package dev.kuruma.features.client.presence;

/** The pause before trying the chat application again: it doubles with every failure in a row up to a limit. */
public final class ReconnectBackoff {

    /** Five seconds, doubling, at most a minute: a game started before the chat application is found within a minute of it. */
    public static final ReconnectBackoff STANDARD = new ReconnectBackoff(5_000, 60_000);

    private final long baseMillis;
    private final long maxMillis;

    public ReconnectBackoff(long baseMillis, long maxMillis) {
        if (baseMillis < 1 || maxMillis < baseMillis) {
            throw new IllegalArgumentException("backoff needs 1 <= base <= max");
        }
        this.baseMillis = baseMillis;
        this.maxMillis = maxMillis;
    }

    /** The pause after the {@code failures}-th failure in a row (the first is 1). */
    public long delayMillis(int failures) {
        long delay = baseMillis;
        for (int step = 1; step < failures && delay < maxMillis; step++) {
            delay *= 2;
        }
        return Math.min(delay, maxMillis);
    }
}
