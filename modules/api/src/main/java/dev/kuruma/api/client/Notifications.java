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

    /** One message on screen. */
    record Notice(Component text, long postedAt, long expiresAt) {
    }

    /** Shows {@code message} for {@code lifetimeMillis}. */
    void push(Component message, long lifetimeMillis);

    /** Messages still shown or fading out at {@code nowMillis}, newest first. Read-only. */
    List<Notice> visible(long nowMillis);
}
