/**
 * Событие, которое можно отменить.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.event;

public interface CancellableEvent extends Event {

    /**
     * Проверяет, отменено ли событие.
     *
     * @return true если отменено
     */
    boolean isCancelled();

    /**
     * Отменяет событие.
     */
    void cancel();
}
