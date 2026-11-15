package dev.kuruma.core.client;

import dev.kuruma.api.client.Notifications;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * The notification queue.
 *
 * <p>Bounded: at most {@value #CAPACITY} messages are kept, the oldest is dropped first. A message
 * lives {@value #LIFETIME_TICKS} client ticks. The visible list is rebuilt only when the queue
 * changes, so the HUD walks a prepared list every frame and allocates nothing.
 */
public final class NotificationService implements Notifications {

    public static final int CAPACITY = 8;
    public static final int LIFETIME_TICKS = 100;

    private static final class Entry {
        private final String text;
        private int life;

        private Entry(String text, int life) {
            this.text = text;
            this.life = life;
        }
    }

    private final List<Entry> entries = new ArrayList<>(CAPACITY);
    private final List<String> visible = new ArrayList<>(CAPACITY);
    private boolean dirty = true;

    @Override
    public void push(String message) {
        Objects.requireNonNull(message, "message");
        if (entries.size() == CAPACITY) {
            entries.remove(0);
        }
        entries.add(new Entry(message, LIFETIME_TICKS));
        dirty = true;
    }

    /** Ages the queue by one client tick. */
    public void tick() {
        boolean changed = false;
        for (int index = entries.size() - 1; index >= 0; index--) {
            Entry entry = entries.get(index);
            if (--entry.life <= 0) {
                entries.remove(index);
                changed = true;
            }
        }
        if (changed) {
            dirty = true;
        }
    }

    @Override
    public List<String> visible() {
        if (dirty) {
            dirty = false;
            visible.clear();
            for (int index = 0; index < entries.size(); index++) {
                visible.add(entries.get(index).text);
            }
        }
        return visible;
    }
}
