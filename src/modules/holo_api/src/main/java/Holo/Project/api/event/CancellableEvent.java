/**
 * Событие, которое можно отменить.
 *
 * <p>Reserved API extension point for modules that need cancellable events.
 * {@code EventBusImpl} already honors this contract even when the current
 * base distribution has no built-in cancellable event classes.</p>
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
