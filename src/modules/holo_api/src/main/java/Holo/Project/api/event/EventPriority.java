/**
 * Приоритет обработчика событий.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.event;

public enum EventPriority {
    /** Самый высокий приоритет (первым получает событие) */
    HIGHEST(0),

    /** Высокий приоритет */
    HIGH(1),

    /** Нормальный приоритет (по умолчанию) */
    NORMAL(2),

    /** Низкий приоритет */
    LOW(3),

    /** Самый низкий приоритет (последним получает событие) */
    LOWEST(4),

    /** Мониторинг (только чтение, не меняет событие) */
    MONITOR(5);

    private final int order;

    EventPriority(int order) {
        this.order = order;
    }

    public int order() {
        return order;
    }
}
