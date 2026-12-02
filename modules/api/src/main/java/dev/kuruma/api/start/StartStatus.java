package dev.kuruma.api.start;

import net.minecraft.network.chat.Component;

/**
 * What a status screen shows (ADR-0289): a connection being made, a world being loaded or saved.
 *
 * @param title the heading ("Connecting to the server...", "Loading world"); never {@code null}, an empty one when the screen has none yet
 * @param detail the line under it (the connection's step, the task), or {@code null}
 * @param progress 0 to 1, or a negative number when the length of the wait is not known
 * @param millis the animation clock in milliseconds
 */
public record StartStatus(Component title, Component detail, float progress, long millis) {

    public StartStatus {
        // The progress screen has no heading until its first stage is set.
        title = title == null ? Component.empty() : title;
    }

    /** Whether the wait has no known length, so a bar can only show that something moves. */
    public boolean indeterminate() {
        return progress < 0.0F;
    }
}
