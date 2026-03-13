/**
 * Утилита сериализации/десериализации значений {@link Setting} в JSON.
 *
 * <p>Контракт сериализации (плоская JSON-структура, flat per-feature):</p>
 * <ul>
 *   <li>BOOLEAN     → {@code "id": true}</li>
 *   <li>VALUE       → {@code "id": 1.5}  (float)</li>
 *   <li>COLOR       → {@code "id": -15066592}  (int ARGB)</li>
 *   <li>MULTI_COLOR → {@code "id": [-1499549, -13273872, ...]}</li>
 *   <li>SELECT      → {@code "id": "Dark"}  (value.toString())</li>
 *   <li>MULTI_SELECT → {@code "id": ["FPS", "Ping"]}  (each item.toString())</li>
 *   <li>TEXT        → {@code "id": "текст"}</li>
 *   <li>BIND        → {@code "id": 71}  (GLFW key code, -1 = unbound)</li>
 *   <li>GROUP       → если hasCheckbox: {@code "id": true}, дети — flat в тот же объект</li>
 *   <li>BUTTON      → пропускается (нет постоянного значения)</li>
 * </ul>
 *
 * <p>Десериализация — graceful: отсутствующие / некорректные ключи пропускаются,
 * сохраняется текущее значение настройки.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.core.config;

import Holo.Project.api.feature.setting.GroupSetting;
import Holo.Project.api.feature.setting.MultiSelectSetting;
import Holo.Project.api.feature.setting.SelectSetting;
import Holo.Project.api.feature.setting.Setting;
import Holo.Project.api.util.HoloLogger;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

final class SettingSerializer {

    private SettingSerializer() {}

    // ═══════════════════════════════════════════════════════════════════════════════
    // SERIALIZE (Setting → JsonObject)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Сериализует список настроек в плоский JSON-объект.
     *
     * <p>GROUP-настройки раскрываются на том же уровне (flat).
     * BUTTON-настройки пропускаются.</p>
     *
     * @param settings список настроек (кроме "enabled" — он сохраняется отдельно)
     * @return плоский JSON-объект
     */
    @NotNull
    static JsonObject serialize(@NotNull List<Setting<?>> settings) {
        JsonObject obj = new JsonObject();
        for (Setting<?> s : settings) {
            writeToJson(s, obj);
        }
        return obj;
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void writeToJson(@NotNull Setting<?> setting, @NotNull JsonObject target) {
        switch (setting.type()) {

            case BOOLEAN ->
                target.addProperty(setting.id(), (Boolean) setting.value());

            case VALUE ->
                target.addProperty(setting.id(), ((Number) setting.value()).floatValue());

            case COLOR ->
                target.addProperty(setting.id(), (Integer) setting.value());

            case BIND ->
                target.addProperty(setting.id(), (Integer) setting.value());

            case TEXT ->
                target.addProperty(setting.id(), (String) setting.value());

            case MULTI_COLOR -> {
                JsonArray arr = new JsonArray();
                for (Integer color : (List<Integer>) setting.value()) {
                    arr.add(color);
                }
                target.add(setting.id(), arr);
            }

            case SELECT ->
                target.addProperty(setting.id(), setting.value().toString());

            case MULTI_SELECT -> {
                JsonArray arr = new JsonArray();
                for (Object option : (Set<?>) setting.value()) {
                    arr.add(option.toString());
                }
                target.add(setting.id(), arr);
            }

            case GROUP -> {
                GroupSetting group = (GroupSetting) setting;
                // Если у группы есть чекбокс — сохраняем его boolean-значение
                if (group.hasCheckbox()) {
                    target.addProperty(group.id(), group.value());
                }
                // Дочерние настройки — рекурсивно в тот же flat-объект
                for (Setting<?> child : group.children()) {
                    writeToJson(child, target);
                }
            }

            case BUTTON -> {
                // ButtonSetting не хранит постоянного значения — пропускаем
            }
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════════
    // DESERIALIZE (JsonObject → Setting values)
    // ═══════════════════════════════════════════════════════════════════════════════

    /**
     * Применяет значения из JSON к списку настроек.
     *
     * <p>Graceful: отсутствующие / некорректные ключи пропускаются,
     * настройка сохраняет текущее (дефолтное) значение.</p>
     *
     * @param json   JSON-объект с сохранёнными настройками
     * @param settings список настроек фичи
     */
    static void deserialize(@NotNull JsonObject json, @NotNull List<Setting<?>> settings) {
        for (Setting<?> s : settings) {
            readFromJson(json, s);
        }
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static void readFromJson(@NotNull JsonObject json, @NotNull Setting<?> setting) {
        JsonElement el = json.get(setting.id());

        switch (setting.type()) {

            case BOOLEAN -> {
                if (el instanceof JsonPrimitive p && p.isBoolean()) {
                    safeApply(() -> setBoolean((Setting<Boolean>) setting, p.getAsBoolean()),
                        setting.id());
                }
            }

            case VALUE -> {
                if (el instanceof JsonPrimitive p) {
                    safeApply(() -> setFloat((Setting<Float>) setting, p.getAsFloat()),
                        setting.id());
                }
            }

            case COLOR, BIND -> {
                if (el instanceof JsonPrimitive p) {
                    safeApply(() -> setInt((Setting<Integer>) setting, p.getAsInt()),
                        setting.id());
                }
            }

            case TEXT -> {
                if (el instanceof JsonPrimitive p) {
                    safeApply(() -> setText((Setting<String>) setting, p.getAsString()),
                        setting.id());
                }
            }

            case MULTI_COLOR -> {
                if (el instanceof JsonArray arr) {
                    safeApply(() -> {
                        List<Integer> colors = new ArrayList<>(arr.size());
                        for (JsonElement item : arr) {
                            colors.add(item.getAsInt());
                        }
                        setMultiColor((Setting<List<Integer>>) setting, colors);
                    }, setting.id());
                }
            }

            case SELECT -> {
                if (el instanceof JsonPrimitive p) {
                    safeApply(() -> {
                        String stored = p.getAsString();
                        SelectSetting selectSetting = (SelectSetting) setting;
                        boolean matched = false;
                        for (Object option : selectSetting.options()) {
                            if (option.toString().equals(stored)) {
                                selectSetting.setValue(option);
                                matched = true;
                                break;
                            }
                        }
                        if (!matched) {
                            HoloLogger.debug(
                                "SettingSerializer: SELECT '{}' — stored value '{}' not in options, keeping default",
                                setting.id(), stored);
                        }
                    }, setting.id());
                }
            }

            case MULTI_SELECT -> {
                if (el instanceof JsonArray arr) {
                    safeApply(() -> {
                        MultiSelectSetting multiSetting = (MultiSelectSetting) setting;
                        Set<String> storedNames = new HashSet<>(arr.size());
                        for (JsonElement item : arr) {
                            storedNames.add(item.getAsString());
                        }
                        // Сначала очищаем выбор (устанавливаем пустой Set)
                        multiSetting.setValue(new HashSet<>());
                        // Затем выбираем совпадающие
                        for (Object option : multiSetting.options()) {
                            if (storedNames.contains(option.toString())) {
                                multiSetting.select((Enum) option);
                            }
                        }
                    }, setting.id());
                }
            }

            case GROUP -> {
                GroupSetting group = (GroupSetting) setting;
                // Восстанавливаем чекбокс группы
                if (group.hasCheckbox() && el instanceof JsonPrimitive p && p.isBoolean()) {
                    safeApply(() -> group.setValue(p.getAsBoolean()), group.id());
                }
                // Рекурсивно — дочерние настройки
                for (Setting<?> child : group.children()) {
                    readFromJson(json, child);
                }
            }

            case BUTTON -> {
                // ButtonSetting не имеет постоянного значения — пропускаем
            }
        }
    }

    // ─────────────────────── Typed setters (устраняют unchecked-cast в лямбдах) ───────────────────────

    @SuppressWarnings("unchecked")
    private static void setBoolean(Setting<Boolean> setting, boolean value) {
        setting.setValue(value);
    }

    @SuppressWarnings("unchecked")
    private static void setFloat(Setting<Float> setting, float value) {
        setting.setValue(value);
    }

    @SuppressWarnings("unchecked")
    private static void setInt(Setting<Integer> setting, int value) {
        setting.setValue(value);
    }

    @SuppressWarnings("unchecked")
    private static void setText(Setting<String> setting, String value) {
        setting.setValue(value);
    }

    @SuppressWarnings("unchecked")
    private static void setMultiColor(Setting<List<Integer>> setting, List<Integer> value) {
        setting.setValue(value);
    }

    // ─────────────────────── Graceful error handling ───────────────────────

    /**
     * Запускает действие, перехватывая любое исключение.
     *
     * <p>Некорректные значения в JSON не должны падать игру — оставляем дефолт.</p>
     */
    private static void safeApply(@NotNull Runnable action, @NotNull String settingId) {
        try {
            action.run();
        } catch (Exception e) {
            HoloLogger.warn(
                "SettingSerializer: cannot apply setting '{}' (keeping current value): {}",
                settingId,
                e.getMessage()
            );
        }
    }
}
