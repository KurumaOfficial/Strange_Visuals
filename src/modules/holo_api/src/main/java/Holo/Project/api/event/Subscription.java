/**
 * Подписка на событие.
 *
 * <p>Используется для отмены подписки:</p>
 * <pre>{@code
 * Subscription sub = eventBus.subscribe(TickEvent.class, e -> {...});
 * // позже
 * sub.unsubscribe();
 * }</pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.event;

public interface Subscription {

    /**
     * Отменяет подписку.
     */
    void unsubscribe();

    /**
     * Проверяет, активна ли подписка.
     *
     * @return true если активна
     */
    boolean isActive();
}
