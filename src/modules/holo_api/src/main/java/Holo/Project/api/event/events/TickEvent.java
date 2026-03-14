package Holo.Project.api.event.events;
import Holo.Project.api.event.Event;

/**
 * Событие игрового тика.
 *
 * @author Kuruma
 * @since 4.0.0
 */
public record TickEvent() implements Event {

    /** Синглтон для избежания аллокаций */
    public static final TickEvent INSTANCE = new TickEvent();
}
