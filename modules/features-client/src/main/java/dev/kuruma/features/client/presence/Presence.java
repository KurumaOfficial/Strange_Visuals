package dev.kuruma.features.client.presence;

import java.util.Objects;

/**
 * One state of the presence as the application shows it. A text left empty is not sent;
 * {@code startSeconds} is the Unix time the elapsed counter counts from, or 0 for no counter.
 */
public record Presence(String details, String state, String largeImage, String largeText,
                       String smallImage, String smallText, long startSeconds) {

    public Presence {
        Objects.requireNonNull(details, "details");
        Objects.requireNonNull(state, "state");
        Objects.requireNonNull(largeImage, "largeImage");
        Objects.requireNonNull(largeText, "largeText");
        Objects.requireNonNull(smallImage, "smallImage");
        Objects.requireNonNull(smallText, "smallText");
    }
}
