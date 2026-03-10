/**
 * Шина событий для коммуникации между модулями.
 *
 * <p>Единственный способ общения между модулями (кроме ServiceRegistry).
 * Все модули подписываются и публикуют события через EventBus.</p>
 *
 * <h2>Использование:</h2>
 * <pre>{@code
 * // Подписка на событие
 * eventBus.subscribe(TickEvent.class, event -> {
 *     // обработка
 * });
 *
 * // Публикация события
 * eventBus.publish(new TickEvent());
 * }</pre>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.event;

import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public interface EventBus {

    /**
     * Подписывается на событие.
     *
     * @param eventType тип события
     * @param handler обработчик
     * @param <T> тип события
     * @return подписка для отмены
     */
    @NotNull
    <T extends Event> Subscription subscribe(
        @NotNull Class<T> eventType,
        @NotNull Consumer<T> handler
    );

    /**
     * Подписывается на событие с приоритетом.
     *
     * @param eventType тип события
     * @param priority приоритет (меньше = раньше)
     * @param handler обработчик
     * @param <T> тип события
     * @return подписка для отмены
     */
    @NotNull
    <T extends Event> Subscription subscribe(
        @NotNull Class<T> eventType,
        @NotNull EventPriority priority,
        @NotNull Consumer<T> handler
    );

    /**
     * Публикует событие всем подписчикам.
     *
     * @param event событие
     * @param <T> тип события
     * @return событие (возможно, изменённое обработчиками)
     */
    @NotNull
    <T extends Event> T publish(@NotNull T event);

    /**
     * Подписывается на событие с привязкой к владельцу.
     *
     * <p>Используйте этот метод вместо {@link #subscribe} если вам нужен
     * {@link #unsubscribeAll(Object)} — только подписки, зарегистрированные
     * через {@code subscribeOwned}, будут удалены.</p>
     *
     * @param eventType тип события
     * @param owner     владелец подписки (передайте {@code this})
     * @param handler   обработчик
     * @param <T>       тип события
     * @return подписка для ручной отмены
     */
    @NotNull
    <T extends Event> Subscription subscribeOwned(
        @NotNull Class<T> eventType,
        @NotNull Object owner,
        @NotNull Consumer<T> handler
    );

    /**
     * Подписывается на событие с приоритетом и привязкой к владельцу.
     *
     * @param eventType тип события
     * @param owner     владелец подписки
     * @param priority  приоритет
     * @param handler   обработчик
     * @param <T>       тип события
     * @return подписка для ручной отмены
     */
    @NotNull
    <T extends Event> Subscription subscribeOwned(
        @NotNull Class<T> eventType,
        @NotNull Object owner,
        @NotNull EventPriority priority,
        @NotNull Consumer<T> handler
    );

    /**
     * Отменяет все подписки от указанного владельца.
     *
     * <p><b>Важно:</b> работает только для подписок, зарегистрированных через
     * {@link #subscribeOwned(Class, Object, java.util.function.Consumer)}.
     * Подписки, созданные через {@link #subscribe}, не удаляются.
     * Для них используйте {@link Subscription#unsubscribe()}.</p>
     *
     * @param owner владелец подписок
     */
    void unsubscribeAll(@NotNull Object owner);
}
