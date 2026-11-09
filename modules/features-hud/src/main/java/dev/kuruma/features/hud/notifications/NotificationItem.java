package dev.kuruma.features.hud.notifications;

/**
 * One notification row with a 300 ms fade-in/fade-out.
 */
final class NotificationItem {
    private static final long FADE_MS = 300L;

    private final String prefix;
    private final String name;
    private final String suffix;
    private final int highlightColor;
    private final boolean sample;
    private final long createdAt;
    private final long removeTime;
    private boolean removing;
    private long removeStartedAt;

    NotificationItem(
        String prefix,
        String name,
        String suffix,
        int highlightColor,
        long durationMillis,
        boolean sample
    ) {
        this.prefix = prefix;
        this.name = name;
        this.suffix = suffix;
        this.highlightColor = highlightColor;
        this.sample = sample;
        this.createdAt = System.currentTimeMillis();
        this.removeTime = sample
            ? Long.MAX_VALUE
            : createdAt + Math.max(1L, durationMillis);
    }

    String prefix() {
        return prefix;
    }

    String name() {
        return name;
    }

    String suffix() {
        return suffix;
    }

    int highlightColor() {
        return highlightColor;
    }

    boolean sample() {
        return sample;
    }

    long removeTime() {
        return removeTime;
    }

    long createdAt() {
        return createdAt;
    }

    boolean removing() {
        return removing;
    }

    void beginRemove(long now) {
        if (!removing) {
            removing = true;
            removeStartedAt = now;
        }
    }

    float alpha(long now) {
        float fadeIn = Math.min(1.0f, (now - createdAt) / (float) FADE_MS);
        float fadeOut = removing
            ? 1.0f - Math.min(1.0f, (now - removeStartedAt) / (float) FADE_MS)
            : 1.0f;
        return Math.max(0.0f, Math.min(fadeIn, fadeOut));
    }

    boolean finished(long now) {
        return removing && now - removeStartedAt >= FADE_MS;
    }
}
