/**
 * Реализация EventBus.
 *
 * <p>Thread-safe реализация шины событий с поддержкой приоритетов.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.core.event;

import Holo.Project.api.event.*;
import Holo.Project.api.util.HoloLogger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;

public final class EventBusImpl implements EventBus {

    private final Map<Class<? extends Event>, List<HandlerEntry<?>>> handlers = new ConcurrentHashMap<>();

    @Override
    @NotNull
    public <T extends Event> Subscription subscribe(
        @NotNull Class<T> eventType,
        @NotNull Consumer<T> handler
    ) {
        return subscribeInternal(eventType, null, EventPriority.NORMAL, handler);
    }

    @Override
    @NotNull
    public <T extends Event> Subscription subscribe(
        @NotNull Class<T> eventType,
        @NotNull EventPriority priority,
        @NotNull Consumer<T> handler
    ) {
        return subscribeInternal(eventType, null, priority, handler);
    }

    @Override
    @NotNull
    public <T extends Event> Subscription subscribeOwned(
        @NotNull Class<T> eventType,
        @NotNull Object owner,
        @NotNull Consumer<T> handler
    ) {
        Objects.requireNonNull(owner, "owner cannot be null");
        return subscribeInternal(eventType, owner, EventPriority.NORMAL, handler);
    }

    @Override
    @NotNull
    public <T extends Event> Subscription subscribeOwned(
        @NotNull Class<T> eventType,
        @NotNull Object owner,
        @NotNull EventPriority priority,
        @NotNull Consumer<T> handler
    ) {
        Objects.requireNonNull(owner, "owner cannot be null");
        return subscribeInternal(eventType, owner, priority, handler);
    }

    @NotNull
    private <T extends Event> Subscription subscribeInternal(
        @NotNull Class<T> eventType,
        @Nullable Object owner,
        @NotNull EventPriority priority,
        @NotNull Consumer<T> handler
    ) {
        Objects.requireNonNull(eventType, "eventType cannot be null");
        Objects.requireNonNull(priority, "priority cannot be null");
        Objects.requireNonNull(handler, "handler cannot be null");

        HandlerEntry<T> entry = new HandlerEntry<>(priority, owner, handler);

        handlers.computeIfAbsent(eventType, k -> new CopyOnWriteArrayList<>())
            .add(entry);

        sortHandlers(eventType);

        HoloLogger.trace("Event subscription added: {} (priority: {}, owner: {})",
            eventType.getSimpleName(), priority,
            owner != null ? owner.getClass().getSimpleName() : "none");

        return new SubscriptionImpl(eventType, entry);
    }

    @Override
    @NotNull
    public <T extends Event> T publish(@NotNull T event) {
        Objects.requireNonNull(event, "event cannot be null");

        List<HandlerEntry<?>> eventHandlers = handlers.get(event.getClass());
        if (eventHandlers == null || eventHandlers.isEmpty()) {
            return event;
        }

        for (HandlerEntry<?> entry : eventHandlers) {
            if (!entry.active) {
                continue;
            }

            // Проверяем отмену для CancellableEvent
            if (event instanceof CancellableEvent cancellable && cancellable.isCancelled()) {
                // MONITOR приоритет получает события даже если отменены
                if (entry.priority != EventPriority.MONITOR) {
                    continue;
                }
            }

            try {
                dispatch(entry, event);
            } catch (Exception e) {
                HoloLogger.error(
                    "Exception in event handler for " + event.getClass().getSimpleName(),
                    e
                );
                // Не пробрасываем — изоляция ошибок
            }
        }

        return event;
    }

    private static <T extends Event> void dispatch(@NotNull HandlerEntry<?> entry, @NotNull T event) {
        @SuppressWarnings("unchecked")
        Consumer<T> handler = (Consumer<T>) entry.handler;
        handler.accept(event);
    }

    @Override
    public void unsubscribeAll(@NotNull Object owner) {
        Objects.requireNonNull(owner, "owner cannot be null");

        int removed = 0;
        for (List<HandlerEntry<?>> list : handlers.values()) {
            int before = list.size();
            list.removeIf(entry -> {
                if (entry.owner == owner) {
                    entry.active = false;
                    return true;
                }
                return false;
            });
            removed += before - list.size();
        }

        if (removed > 0) {
            HoloLogger.debug("EventBus.unsubscribeAll: removed {} subscription(s) for owner {}",
                removed, owner.getClass().getSimpleName());
        } else {
            HoloLogger.warn("EventBus.unsubscribeAll: no owned subscriptions found for {}. " +
                "Did you register them via subscribeOwned()?",
                owner.getClass().getSimpleName());
        }
    }

    private void sortHandlers(Class<? extends Event> eventType) {
        List<HandlerEntry<?>> list = handlers.get(eventType);
        if (list != null && list.size() > 1) {
            list.sort(Comparator.comparingInt(e -> e.priority.order()));
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // INNER CLASSES
    // ═══════════════════════════════════════════════════════════════════════════════

    private static final class HandlerEntry<T extends Event> {
        final EventPriority priority;
        /** Владелец подписки (null если зарегистрирована через subscribe() без owner). */
        @Nullable final Object owner;
        final Consumer<T> handler;
        volatile boolean active = true;

        HandlerEntry(EventPriority priority, @Nullable Object owner, Consumer<T> handler) {
            this.priority = priority;
            this.owner = owner;
            this.handler = handler;
        }
    }

    private final class SubscriptionImpl implements Subscription {
        private final Class<? extends Event> eventType;
        private final HandlerEntry<?> entry;

        SubscriptionImpl(Class<? extends Event> eventType, HandlerEntry<?> entry) {
            this.eventType = eventType;
            this.entry = entry;
        }

        @Override
        public void unsubscribe() {
            entry.active = false;
            List<HandlerEntry<?>> list = handlers.get(eventType);
            if (list != null) {
                list.remove(entry);
            }
            HoloLogger.trace("Event subscription removed: {}", eventType.getSimpleName());
        }

        @Override
        public boolean isActive() {
            return entry.active;
        }
    }
}
