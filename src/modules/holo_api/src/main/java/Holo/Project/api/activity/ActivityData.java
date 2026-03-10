/**
 * Запись активности за один день.
 *
 * <p>Структура соответствует оригинальному {@code ActivityData} из мода:
 * {@code date}, {@code sessionsCount}, {@code totalPlayTime}.</p>
 *
 * <h3>FALLBACK-реализация:</h3>
 * <p>В fallback-имплементации ({@code ActivityServiceFileImpl}) {@code totalPlayTime} всегда равно 0
 * (только факт запуска хранится). {@code sessionsCount} — точное количество сессий за день.
 * Используй {@link #forCount(LocalDate, int)} для FALLBACK-данных.</p>
 *
 * @param date          дата (год/месяц/день)
 * @param sessionsCount количество сессий в этот день
 * @param totalPlayTime суммарное время игры в мс (0 для FALLBACK-реализации)
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.activity;

import java.time.LocalDate;

public record ActivityData(LocalDate date, int sessionsCount, long totalPlayTime) {

    /**
     * Фабричный метод для FALLBACK-реализаций, которые отслеживают только количество сессий
     * (без времени игры).
     *
     * @param date          дата
     * @param sessionsCount количество сессий
     * @return ActivityData с totalPlayTime = 0
     */
    public static ActivityData forCount(LocalDate date, int sessionsCount) {
        return new ActivityData(date, sessionsCount, 0L);
    }
}
