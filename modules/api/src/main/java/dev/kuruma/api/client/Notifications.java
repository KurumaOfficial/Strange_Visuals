package dev.kuruma.api.client;

import java.util.List;
import net.minecraft.network.chat.Component;

/**
 * Short messages for the player, such as a feature being switched on. A HUD element shows them;
 * the service only keeps them for their lifetime and a moment longer, so they can fade out.
 */
public interface Notifications {

    /** How long a message lingers after it expired, for its fade-out. */
    long FADE_MILLIS = 300;

    enum Kind { ENABLED, DISABLED, WARNING, EFFECT }

    /** Structured local notice data for HUD layouts that show a title and a separate detail. */
    record Presentation(Kind kind, String key, Component title, Component detail) {
    }

    /** One message on screen. Layouts can always render the original text. */
    record Notice(Component text, long postedAt, long expiresAt, Presentation presentation) {
        public Notice(Component text, long postedAt, long expiresAt) {
            this(text, postedAt, expiresAt, null);
        }
    }

    /** Shows {@code message} for {@code lifetimeMillis}. */
    void push(Component message, long lifetimeMillis);

    /** Provides optional structured text alongside the original single-message view. */
    default void push(Component message, long lifetimeMillis, Presentation presentation) {
        push(message, lifetimeMillis);
    }

    /** Messages still shown or fading out at {@code nowMillis}, newest first. Read-only. */
    List<Notice> visible(long nowMillis);
}
