/**
 * Сервис отслеживания активности игрока.
 *
 * <p>Используется в {@code HomePageComponent} и {@code PersonalInfoPageComponent}
 * для отображения ActivityCalendarComponent на страницах HOME/PERSONAL_INFO.</p>
 *
 * <h3>Текущая реализация (FALLBACK):</h3>
 * <ul>
 *   <li>{@code holo_core}: {@code ActivityServiceFileImpl} — хранит данные активности
 *       в файле {@code holo/activity.json} (формат: {@code {"sessions": {"yyyy-MM-dd": count}}}).
 *       Одна сессия записывается автоматически при каждом запуске игры.</li>
 * </ul>
 *
 * <h3>TODO: основная система (PLANNED, не реализована):</h3>
 * <p>В будущем планируется серверная система отслеживания активности.
 * Когда она появится — {@code ActivityServiceFileImpl} останется как fallback,
 * основная система будет зарегистрирована вместо этой реализации в {@code ServiceRegistry}.</p>
 *
 * <h3>Интеграция:</h3>
 * <ul>
 *   <li>Регистрируется в {@code HoloCoreEntrypoint.initServices()} через {@code ServiceRegistry}.</li>
 *   <li>{@link #recordSession(java.time.LocalDate)} вызывается при каждом запуске игры.</li>
 *   <li>Инжектируется в {@code HomePageComponent} и {@code PersonalInfoPageComponent}
 *       через {@code DefaultGuiThemeRenderer.resolvePageServices()}.</li>
 * </ul>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.activity;

import org.jetbrains.annotations.NotNull;

import java.time.LocalDate;
import java.util.List;

public interface ActivityService {

    /**
     * Возвращает данные активности за один день.
     *
     * <p>1:1 с оригинальным {@code ActivityManager.getActivityForDate(String)}.</p>
     *
     * @param date дата
     * @return {@link ActivityData} за указанный день (пустой если данных нет)
     */
    @NotNull
    ActivityData getActivityForDate(@NotNull LocalDate date);

    /**
     * Возвращает отформатированную строку суммарного времени игры.
     *
     * <p>1:1 с оригинальным {@code ActivityManager.getFormattedTotalPlayTime()}.<br>
     * FALLBACK-реализации возвращают количество сессий вместо времени.</p>
     *
     * @return строка типа "5h 30m" или "42 sessions" для FALLBACK
     */
    @NotNull
    String getFormattedTotalPlayTime();

    /**
     * Возвращает время начала текущей активной сессии.
     *
     * <p>1:1 с оригинальным {@code ActivityManager.getSessionStartTime()}.
     * FALLBACK-реализации возвращают 0.</p>
     *
     * @return timestamp в мс ({@code System.currentTimeMillis()}) или 0 если сессии нет
     */
    long getSessionStartTime();

    /**
     * Возвращает данные активности за указанный месяц (вспомогательный метод).
     *
     * @param year  год (например, 2026)
     * @param month месяц (1–12)
     * @return список {@link ActivityData}, по одной записи на активный день
     */
    @NotNull
    List<ActivityData> getMonthActivity(int year, int month);

    /**
     * Записывает сессию в указанный день (вызывается при запуске игры).
     *
     * @param date дата сессии
     */
    void recordSession(@NotNull LocalDate date);

    /**
     * Возвращает суммарное количество сессий за всё время.
     *
     * @return общее число сессий
     */
    int getTotalSessionCount();
}
