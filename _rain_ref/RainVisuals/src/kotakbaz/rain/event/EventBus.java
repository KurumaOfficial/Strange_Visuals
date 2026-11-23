package kotakbaz.rain.event;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/** Exact event types, descending priorities and synchronous delivery, as used by the client. */
public final class EventBus {
    private static final Logger LOGGER = LoggerFactory.getLogger(EventBus.class);
    public static final EventBus INSTANCE = new EventBus();
    private final Map<Object, List<Handler>> registrations = new IdentityHashMap<>();
    private final Map<Class<?>, CopyOnWriteArrayList<Handler>> listeners =
            new ConcurrentHashMap<>();

    private EventBus() {}

    public synchronized void register(Object owner) {
        Objects.requireNonNull(owner, "owner");
        if (registrations.containsKey(owner)) return;
        List<Handler> handlers = new ArrayList<>();
        for (Method method : owner.getClass().getDeclaredMethods()) {
            Subscribe annotation = method.getAnnotation(Subscribe.class);
            if (annotation == null || method.isBridge() || method.isSynthetic()) continue;
            if (method.getParameterCount() != 1 || method.getReturnType() != void.class) {
                throw new IllegalArgumentException("Invalid event handler: " + method);
            }
            try {
                MethodHandle callback =
                        MethodHandles.privateLookupIn(
                                        method.getDeclaringClass(), MethodHandles.lookup())
                                .unreflect(method);
                if (!Modifier.isStatic(method.getModifiers())) callback = callback.bindTo(owner);
                handlers.add(
                        new Handler(
                                method.getParameterTypes()[0], annotation.priority(), callback));
            } catch (IllegalAccessException exception) {
                throw new IllegalArgumentException("Cannot register " + method, exception);
            }
        }
        for (Handler handler : handlers) {
            CopyOnWriteArrayList<Handler> bucket =
                    listeners.computeIfAbsent(
                            handler.eventType(), ignored -> new CopyOnWriteArrayList<>());
            bucket.add(handler);
            bucket.sort(Comparator.comparingInt(Handler::priority).reversed());
        }
        registrations.put(owner, handlers);
    }

    public synchronized void unregister(Object owner) {
        List<Handler> handlers = registrations.remove(Objects.requireNonNull(owner, "owner"));
        if (handlers == null) return;
        for (Handler handler : handlers) {
            List<Handler> bucket = listeners.get(handler.eventType());
            if (bucket != null) bucket.remove(handler);
        }
    }

    public void post(Object event) {
        Objects.requireNonNull(event, "event");
        List<Handler> bucket = listeners.get(event.getClass());
        if (bucket == null) return;
        for (Handler handler : bucket) {
            try {
                handler.callback().invoke(event);
            } catch (Throwable exception) {
                LOGGER.error(
                        "Event handler failed for {}", event.getClass().getSimpleName(), exception);
            }
        }
    }

    private record Handler(Class<?> eventType, int priority, MethodHandle callback) {}
}
