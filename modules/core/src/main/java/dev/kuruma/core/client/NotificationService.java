package dev.kuruma.core.client;

import dev.kuruma.api.client.Notifications;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import net.minecraft.network.chat.Component;

/**
 * The reference's notification list: at most twelve messages, the one expiring last first. A
 * message stays {@link #FADE_MILLIS} past its lifetime so the HUD can fade it out.
 */
public final class NotificationService implements Notifications {

    public static final int CAPACITY = 12;

    private final List<Notice> notices = new ArrayList<>(CAPACITY + 1);
    private final List<Notice> view = Collections.unmodifiableList(notices);
    private final java.util.function.LongSupplier clock;

    public NotificationService(java.util.function.LongSupplier clock) {
        this.clock = Objects.requireNonNull(clock, "clock");
    }

    @Override
    public void push(Component message, long lifetimeMillis) {
        push(message, lifetimeMillis, null);
    }

    @Override
    public void push(Component message, long lifetimeMillis, Presentation presentation) {
        Objects.requireNonNull(message, "message");
        long now = clock.getAsLong();
        notices.add(new Notice(message, now, now + lifetimeMillis, presentation));
        if (notices.size() > CAPACITY) {
            // The oldest posted goes, as in the reference, which drops the first one added.
            Notice oldest = notices.getFirst();
            for (Notice notice : notices) {
                if (notice.postedAt() < oldest.postedAt()) {
                    oldest = notice;
                }
            }
            notices.remove(oldest);
        }
        notices.sort((a, b) -> Long.compare(b.expiresAt(), a.expiresAt()));
    }

    @Override
    public List<Notice> visible(long nowMillis) {
        notices.removeIf(notice -> nowMillis > notice.expiresAt() + FADE_MILLIS);
        return view;
    }
}
