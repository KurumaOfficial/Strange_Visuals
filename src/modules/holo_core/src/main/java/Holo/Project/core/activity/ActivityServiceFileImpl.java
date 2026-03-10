/**
 * FALLBACK СЂРµР°Р»РёР·Р°С†РёСЏ {@link Holo.Project.api.activity.ActivityService}.
 *
 * <h2>РќР°Р·РЅР°С‡РµРЅРёРµ</h2>
 * <p>РћС‚СЃР»РµР¶РёРІР°РµС‚ Р°РєС‚РёРІРЅРѕСЃС‚СЊ РёРіСЂРѕРєР° (СЃРµСЃСЃРёРё РїРѕ РґРЅСЏРј) Рё С…СЂР°РЅРёС‚ РґР°РЅРЅС‹Рµ РІ С„Р°Р№Р»Рµ
 * {@code holo/activity.json}. РСЃРїРѕР»СЊР·СѓРµС‚СЃСЏ РєР°Рє fallback РґРѕ РїРѕСЏРІР»РµРЅРёСЏ СЃРµСЂРІРµСЂРЅРѕР№
 * СЃРёСЃС‚РµРјС‹ РѕС‚СЃР»РµР¶РёРІР°РЅРёСЏ Р°РєС‚РёРІРЅРѕСЃС‚Рё.</p>
 *
 * <h3>Р¤РѕСЂРјР°С‚ {@code holo/activity.json}:</h3>
 * <pre>{@code
 * {
 *   "sessions": {
 *     "2026-03-04": 3,
 *     "2026-03-03": 1
 *   }
 * }
 * }</pre>
 * <p>РљР»СЋС‡Рё вЂ” РґР°С‚С‹ РІ С„РѕСЂРјР°С‚Рµ {@code yyyy-MM-dd} (ISO 8601). Р—РЅР°С‡РµРЅРёСЏ вЂ” РєРѕР»РёС‡РµСЃС‚РІРѕ СЃРµСЃСЃРёР№ РІ СЌС‚РѕС‚ РґРµРЅСЊ.</p>
 *
 * <h3>Р—Р°РїРёСЃСЊ СЃРµСЃСЃРёРё:</h3>
 * <p>{@link #recordSession(java.time.LocalDate)} РІС‹Р·С‹РІР°РµС‚СЃСЏ Р°РІС‚РѕРјР°С‚РёС‡РµСЃРєРё РїСЂРё РєР°Р¶РґРѕРј Р·Р°РїСѓСЃРєРµ РёРіСЂС‹
 * РёР· {@code HoloCoreEntrypoint.initServices()} вЂ” РёРЅРєСЂРµРјРµРЅС‚РёСЂСѓРµС‚ СЃС‡С‘С‚С‡РёРє С‚РµРєСѓС‰РµРіРѕ РґРЅСЏ.</p>
 *
 * <h3>РћРіСЂР°РЅРёС‡РµРЅРёСЏ FALLBACK-СЂРµР°Р»РёР·Р°С†РёРё:</h3>
 * <ul>
 *   <li>Р”Р°РЅРЅС‹Рµ С…СЂР°РЅСЏС‚СЃСЏ С‚РѕР»СЊРєРѕ Р»РѕРєР°Р»СЊРЅРѕ вЂ” РЅРµС‚ СЃРµСЂРІРµСЂРЅРѕР№ СЃРёРЅС…СЂРѕРЅРёР·Р°С†РёРё.</li>
 *   <li>Р—Р°СЃС‡РёС‚С‹РІР°РµС‚СЃСЏ С„Р°РєС‚ Р·Р°РїСѓСЃРєР° РёРіСЂС‹, Р° РЅРµ РІСЂРµРјСЏ РІ РёРіСЂРµ ({@code totalPlayTime} = 0).</li>
 *   <li>{@link #getSessionStartTime()} РІРѕР·РІСЂР°С‰Р°РµС‚ 0 (РЅРµС‚ live-РѕС‚СЃР»РµР¶РёРІР°РЅРёСЏ).</li>
 * </ul>
 *
 * <h3>TODO: РѕСЃРЅРѕРІРЅР°СЏ СЃРёСЃС‚РµРјР° Р°РєС‚РёРІРЅРѕСЃС‚Рё (PLANNED, РЅРµ СЂРµР°Р»РёР·РѕРІР°РЅР°):</h3>
 * <p>Р’ Р±СѓРґСѓС‰РµРј РїР»Р°РЅРёСЂСѓРµС‚СЃСЏ СЃРµСЂРІРµСЂРЅР°СЏ СЃРёСЃС‚РµРјР° РѕС‚СЃР»РµР¶РёРІР°РЅРёСЏ Р°РєС‚РёРІРЅРѕСЃС‚Рё.
 * РљРѕРіРґР° РѕРЅР° РїРѕСЏРІРёС‚СЃСЏ вЂ” {@code ActivityServiceFileImpl} СЃС‚Р°РЅРµС‚ fallback'РѕРј,
 * РѕСЃРЅРѕРІРЅР°СЏ СЃРёСЃС‚РµРјР° Р±СѓРґРµС‚ Р·Р°СЂРµРіРёСЃС‚СЂРёСЂРѕРІР°РЅР° РІРјРµСЃС‚Рѕ СЌС‚РѕР№ СЂРµР°Р»РёР·Р°С†РёРё РІ {@code ServiceRegistry}.</p>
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

    /** РџСѓС‚СЊ Рє С„Р°Р№Р»Сѓ Р°РєС‚РёРІРЅРѕСЃС‚Рё. */
    private static final Path ACTIVITY_FILE = Paths.get("holo", "activity.json");

    /** Р¤РѕСЂРјР°С‚ РґР°С‚С‹: ISO 8601 ({@code yyyy-MM-dd}). */
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ISO_LOCAL_DATE;

    /**
     * РљР°СЂС‚Р° РґР°С‚Р° в†’ РєРѕР»РёС‡РµСЃС‚РІРѕ СЃРµСЃСЃРёР№.
     * {@link LinkedHashMap} РґР»СЏ СЃС‚Р°Р±РёР»СЊРЅРѕРіРѕ РїРѕСЂСЏРґРєР° РїСЂРё Р·Р°РїРёСЃРё РІ JSON.
     * Thread-safe РЅРµ С‚СЂРµР±СѓРµС‚СЃСЏ вЂ” РІСЃС‘ РЅР° MC client-thread.
     */
    private final Map<LocalDate, Integer> sessions = new LinkedHashMap<>();

    public ActivityServiceFileImpl() {
        load();
        HoloLogger.debug("ActivityService: loaded {} day(s) of activity from '{}'",
                sessions.size(), ACTIVITY_FILE);
    }

    // в”Ђв”Ђ РћСЃРЅРѕРІРЅС‹Рµ РјРµС‚РѕРґС‹ (РЅСѓР¶РЅС‹ ActivityCalendarComponent) в”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђ

    /**
     * {@inheritDoc}
     *
     * <p>1:1 СЃ РѕСЂРёРіРёРЅР°Р»РѕРј {@code ActivityManager.getActivityForDate(String)}.
     * FALLBACK: {@code totalPlayTime} = 0, {@code sessionsCount} = СЂРµР°Р»СЊРЅС‹Р№ СЃС‡С‘С‚С‡РёРє.</p>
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
     * <p>FALLBACK: РїРѕСЃРєРѕР»СЊРєСѓ {@code totalPlayTime} РЅРµ РѕС‚СЃР»РµР¶РёРІР°РµС‚СЃСЏ, РІРѕР·РІСЂР°С‰Р°РµС‚
     * СЃСѓРјРјР°СЂРЅРѕРµ РєРѕР»РёС‡РµСЃС‚РІРѕ СЃРµСЃСЃРёР№ РІ С„РѕСЂРјР°С‚Рµ "N sessions".</p>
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
     * <p>FALLBACK: РІСЃРµРіРґР° РІРѕР·РІСЂР°С‰Р°РµС‚ 0 вЂ” live-РѕС‚СЃР»РµР¶РёРІР°РЅРёРµ СЃРµСЃСЃРёРё РЅРµ СЂРµР°Р»РёР·РѕРІР°РЅРѕ.</p>
     */
    @Override
    public long getSessionStartTime() {
        return 0L;
    }

    // в”Ђв”Ђ Р’СЃРїРѕРјРѕРіР°С‚РµР»СЊРЅС‹Рµ РјРµС‚РѕРґС‹ в”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђ

    /**
     * {@inheritDoc}
     *
     * <p>Р’РѕР·РІСЂР°С‰Р°РµС‚ С‚РѕР»СЊРєРѕ Р·Р°РїРёСЃРё Р·Р° СѓРєР°Р·Р°РЅРЅС‹Р№ РіРѕРґ Рё РјРµСЃСЏС†, РѕС‚СЃРѕСЂС‚РёСЂРѕРІР°РЅРЅС‹Рµ РїРѕ РґР°С‚Рµ.</p>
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
     * <p>РРЅРєСЂРµРјРµРЅС‚РёСЂСѓРµС‚ СЃС‡С‘С‚С‡РёРє СЃРµСЃСЃРёР№ РґР»СЏ СѓРєР°Р·Р°РЅРЅРѕР№ РґР°С‚С‹ Рё СЃРѕС…СЂР°РЅСЏРµС‚ С„Р°Р№Р».</p>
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
     * <p>РЎСѓРјРјРёСЂСѓРµС‚ СЃС‡С‘С‚С‡РёРєРё СЃРµСЃСЃРёР№ Р·Р° РІСЃРµ РґРЅРё.</p>
     */
    @Override
    public int getTotalSessionCount() {
        int total = 0;
        for (int count : sessions.values()) {
            total += count;
        }
        return total;
    }

    // в”Ђв”Ђ I/O в”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђв”Ђ

    /**
     * Р—Р°РіСЂСѓР¶Р°РµС‚ РґР°РЅРЅС‹Рµ Р°РєС‚РёРІРЅРѕСЃС‚Рё РёР· {@code holo/activity.json}.
     * Р•СЃР»Рё С„Р°Р№Р» РѕС‚СЃСѓС‚СЃС‚РІСѓРµС‚ вЂ” РѕСЃС‚Р°РІР»СЏРµС‚ РїСѓСЃС‚СѓСЋ РєР°СЂС‚Сѓ (РЅРѕСЂРјР°Р»СЊРЅРѕРµ СЃРѕСЃС‚РѕСЏРЅРёРµ РїСЂРё РїРµСЂРІРѕРј Р·Р°РїСѓСЃРєРµ).
     * Р—Р°РїРёСЃРё СЃРѕСЂС‚РёСЂСѓСЋС‚СЃСЏ РїРѕ РґР°С‚Рµ РїСЂРё Р·Р°РіСЂСѓР·РєРµ.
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

            // РЎРѕР±РёСЂР°РµРј Рё СЃРѕСЂС‚РёСЂСѓРµРј РїРѕ РєР»СЋС‡Сѓ (РґР°С‚Рµ) РґР»СЏ СЃС‚Р°Р±РёР»СЊРЅРѕРіРѕ РїРѕСЂСЏРґРєР° РІ LinkedHashMap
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
            HoloLogger.error("ActivityService: failed to load '{}': {}", ACTIVITY_FILE, e.getMessage());
        }
    }

    /**
     * РЎРѕС…СЂР°РЅСЏРµС‚ РґР°РЅРЅС‹Рµ Р°РєС‚РёРІРЅРѕСЃС‚Рё РІ {@code holo/activity.json}.
     * Р—Р°РїРёСЃРё СЃРѕСЂС‚РёСЂСѓСЋС‚СЃСЏ РїРѕ РґР°С‚Рµ РґР»СЏ С‡РёС‚Р°РµРјРѕСЃС‚Рё С„Р°Р№Р»Р°.
     */
    private void save() {
        try {
            Files.createDirectories(ACTIVITY_FILE.getParent());

            // РЎРѕСЂС‚РёСЂСѓРµРј РїРѕ РґР°С‚Рµ РґР»СЏ С‡РёС‚Р°РµРјРѕСЃС‚Рё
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
            HoloLogger.error("ActivityService: failed to save '{}': {}", ACTIVITY_FILE, e.getMessage());
        }
    }
}
