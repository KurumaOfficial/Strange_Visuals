/**
 * FALLBACK реализация {@link Holo.Project.api.activity.ActivityService}.
 *
 * <h2>Назначение</h2>
 * <p>Отслеживает активность игрока по дням и хранит данные в файле
 * {@code holo/activity.json}. Используется как локальный fallback до появления
 * основной серверной системы активности.</p>
 *
 * <h3>Формат {@code holo/activity.json}:</h3>
 * <pre>{@code
 * {
 *   "sessions": {
 *     "2026-03-04": 3,
 *     "2026-03-03": 1
 *   }
 * }
 * }</pre>
 * <p>Ключи — даты в формате {@code yyyy-MM-dd} (ISO 8601). Значения — количество
 * сессий в соответствующий день.</p>
 *
 * <h3>Запись сессии:</h3>
 * <p>{@link #recordSession(java.time.LocalDate)} вызывается автоматически при каждом
 * запуске игры из {@code HoloCoreEntrypoint.initServices()} и инкрементирует счётчик
 * текущего дня.</p>
 *
 * <h3>Ограничения fallback-реализации:</h3>
 * <ul>
 *   <li>Данные хранятся только локально — серверной синхронизации нет.</li>
 *   <li>Фиксируется факт запуска игры, а не реальное время в сессии ({@code totalPlayTime = 0}).</li>
 *   <li>{@link #getSessionStartTime()} возвращает {@code 0}, потому что live-отслеживание пока не реализовано.</li>
 * </ul>
 *
 * <h3>TODO: основная система активности (PLANNED, не реализована):</h3>
 * <p>Когда появится серверная система активности, {@code ActivityServiceFileImpl}
 * останется честным fallback'ом, а основная реализация будет зарегистрирована вместо
 * него в {@code ServiceRegistry}.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 * @see Holo.Project.api.activity.ActivityService
 */
package Holo.Project.core.activity;

import Holo.Project.api.activity.ActivityData;
import Holo.Project.api.activity.ActivityService;
import Holo.Project.api.util.HoloLogger;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class ActivityServiceFileImpl implements ActivityService {

    /** Путь к файлу активности. */
    private static final Path ACTIVITY_FILE = Paths.get("holo", "activity.json");

    /** Формат даты: ISO 8601 ({@code yyyy-MM-dd}). */
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE;

    /**
     * Карта {@code дата -> количество сессий}.
     * {@link LinkedHashMap} нужен для стабильного порядка записей в JSON.
     * Отдельная thread-safety не требуется: сервис работает на client-thread.
     */
    private final Map<LocalDate, Integer> sessions = new LinkedHashMap<>();

    public ActivityServiceFileImpl() {
        load();
        HoloLogger.debug("ActivityService: loaded {} day(s) of activity from '{}'",
                sessions.size(), ACTIVITY_FILE);
    }

    // ── Основные методы (нужны ActivityCalendarComponent) ───────────────────────

    /**
     * {@inheritDoc}
     *
        * <p>1:1 с оригинальным {@code ActivityManager.getActivityForDate(String)}.
        * FALLBACK: {@code totalPlayTime = 0}, а {@code sessionsCount} берётся из локального счётчика.</p>
     */
    @Override
    @NotNull
    public ActivityData getActivityForDate(@NotNull LocalDate date) {
        int count = sessions.getOrDefault(date, 0);
        return ActivityData.forCount(date, count);
    }

    /**
     * {@inheritDoc}
     *
        * <p>FALLBACK: поскольку {@code totalPlayTime} не отслеживается, метод возвращает
        * суммарное число сессий в формате {@code "N sessions"}.</p>
     */
    @Override
    @NotNull
    public String getFormattedTotalPlayTime() {
        int total = getTotalSessionCount();
        return total + (total == 1 ? " session" : " sessions");
    }

    /**
     * {@inheritDoc}
     *
        * <p>FALLBACK: всегда возвращает {@code 0}, потому что live-отслеживание сессии ещё не реализовано.</p>
     */
    @Override
    public long getSessionStartTime() {
        return 0L;
    }

    // ── Вспомогательные методы ───────────────────────────────────────────────────

    /**
     * {@inheritDoc}
     *
        * <p>Возвращает только записи за указанные год и месяц, отсортированные по дате.</p>
     */
    @Override
    @NotNull
    public List<ActivityData> getMonthActivity(int year, int month) {
        List<ActivityData> result = new ArrayList<>();
        for (Map.Entry<LocalDate, Integer> entry : sessions.entrySet()) {
            LocalDate date = entry.getKey();
            if (date.getYear() == year && date.getMonthValue() == month) {
                result.add(ActivityData.forCount(date, entry.getValue()));
            }
        }
        result.sort((a, b) -> a.date().compareTo(b.date()));
        return Collections.unmodifiableList(result);
    }

    /**
     * {@inheritDoc}
     *
        * <p>Инкрементирует счётчик сессий для указанной даты и сразу сохраняет файл.</p>
     */
    @Override
    public void recordSession(@NotNull LocalDate date) {
        sessions.merge(date, 1, Integer::sum);
        save();
        HoloLogger.debug("ActivityService: recorded session for {} (total today: {})",
                date, sessions.get(date));
    }

    /**
     * {@inheritDoc}
     *
        * <p>Суммирует счётчики сессий по всем дням.</p>
     */
    @Override
    public int getTotalSessionCount() {
        int total = 0;
        for (int count : sessions.values()) {
            total += count;
        }
        return total;
    }

    // ── I/O ──────────────────────────────────────────────────────────────────────

    /**
        * Загружает данные активности из {@code holo/activity.json}.
        * Если файл отсутствует — оставляет пустую карту, что является нормой для первого запуска.
        * Записи сортируются по дате ещё на этапе загрузки.
     */
    private void load() {
        if (!Files.exists(ACTIVITY_FILE)) {
            return;
        }
        try (Reader reader = Files.newBufferedReader(ACTIVITY_FILE)) {
            JsonObject root = JsonParser.parseReader(reader).getAsJsonObject();

            if (!root.has("sessions") || !root.get("sessions").isJsonObject()) {
                return;
            }

            JsonObject sessObj = root.get("sessions").getAsJsonObject();

            // Собираем и сортируем по ключу-дате для стабильного порядка в LinkedHashMap.
            List<Map.Entry<String, JsonElement>> entries = new ArrayList<>(sessObj.entrySet());
            entries.sort(Map.Entry.comparingByKey());

            for (Map.Entry<String, JsonElement> entry : entries) {
                if (!entry.getValue().isJsonPrimitive()) continue;
                try {
                    LocalDate date = LocalDate.parse(entry.getKey(), DATE_FORMAT);
                    int count = entry.getValue().getAsInt();
                    if (count > 0) {
                        sessions.put(date, count);
                    }
                } catch (Exception e) {
                    HoloLogger.warn("ActivityService: invalid date entry '{}' — {}, skipping", entry.getKey(), e.getMessage());
                }
            }
        } catch (Exception e) {
            HoloLogger.error("ActivityService: failed to load '" + ACTIVITY_FILE + "'", e);
        }
    }

    /**
        * Сохраняет данные активности в {@code holo/activity.json}.
        * Записи сортируются по дате для читаемости файла и стабильного diff'а.
     */
    private void save() {
        try {
            Files.createDirectories(ACTIVITY_FILE.getParent());

            // Сортируем по дате для читаемого и стабильного JSON.
            JsonObject sessObj = new JsonObject();
            sessions.entrySet().stream()
                    .sorted(Map.Entry.comparingByKey())
                    .forEach(e -> sessObj.addProperty(e.getKey().format(DATE_FORMAT), e.getValue()));

            JsonObject root = new JsonObject();
            root.add("sessions", sessObj);

            String json = new GsonBuilder()
                    .setPrettyPrinting()
                    .create()
                    .toJson(root);

            Files.writeString(ACTIVITY_FILE, json);
        } catch (IOException e) {
            HoloLogger.error("ActivityService: failed to save '" + ACTIVITY_FILE + "'", e);
        }
    }
}
