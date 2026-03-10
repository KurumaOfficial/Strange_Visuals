/**
 * Событие игрового тика.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.event.events;

import Holo.Project.api.event.Event;

public record TickEvent() implements Event {

    /** Синглтон для избежания аллокаций */
    public static final TickEvent INSTANCE = new TickEvent();
}
