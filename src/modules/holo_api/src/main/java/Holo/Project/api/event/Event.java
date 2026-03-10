/**
 * Базовый интерфейс события.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.event;

public interface Event {

    /**
     * Имя события для логирования.
     *
     * @return имя события
     */
    default String eventName() {
        return getClass().getSimpleName();
    }
}
