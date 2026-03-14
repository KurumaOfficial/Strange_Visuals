package Holo.Project.api.event.events;

import Holo.Project.api.event.Event;

/**
 * События главного меню.
 *
 * <p>Базовый класс событий главного меню.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
public abstract class MainMenuEvent implements Event {

    /**
     * Событие открытия главного меню.
     */
    public static final class Opened extends MainMenuEvent {
        public static final Opened INSTANCE = new Opened();
        private Opened() {}
    }

    /**
     * Событие закрытия главного меню.
     */
    public static final class Closed extends MainMenuEvent {
        public static final Closed INSTANCE = new Closed();
        private Closed() {}
    }
}
