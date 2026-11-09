package dev.kuruma.core.config;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiSelect;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.api.setting.Setting;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Typed JSON conversion for settings.
 */
final class ConfigJson {
    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/config");

    private ConfigJson() {
    }

    static JsonElement toJson(Setting<?> setting) {
        Object value = setting.value();
        return switch (setting.type()) {
            case BOOLEAN -> new JsonPrimitive((Boolean) value);
            case INTEGER, KEYBIND, COLOR -> new JsonPrimitive((Integer) value);
            case FLOAT -> new JsonPrimitive((Float) value);
            case DOUBLE -> new JsonPrimitive((Double) value);
            case STRING -> new JsonPrimitive((String) value);
            case ENUM -> new JsonPrimitive(((Enum<?>) value).name());
            case MULTI_COLOR -> {
                MultiColor colors = (MultiColor) value;
                JsonArray array = new JsonArray(4);
                array.add(colors.color1());
                array.add(colors.color2());
                array.add(colors.color3());
                array.add(colors.color4());
                yield array;
            }
            case MULTI_SELECT -> {
                MultiSelect<?> selection = (MultiSelect<?>) value;
                JsonArray array = new JsonArray(selection.size());
                for (Enum<?> option : selection.selected()) {
                    array.add(option.name());
                }
                yield array;
            }
        };
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    static boolean applyValue(Setting<?> setting, JsonElement raw) {
        try {
            Object parsed = switch (setting.type()) {
                case BOOLEAN -> isBoolean(raw) ? raw.getAsBoolean() : null;
                case INTEGER, KEYBIND, COLOR -> isIntegral(raw) ? raw.getAsInt() : null;
                case FLOAT -> isNumber(raw) ? raw.getAsFloat() : null;
                case DOUBLE -> isNumber(raw) ? raw.getAsDouble() : null;
                case STRING -> isString(raw) ? raw.getAsString() : null;
                case ENUM -> isString(raw) ? parseEnum(setting.valueType(), raw.getAsString()) : null;
                case MULTI_COLOR -> parseMultiColor(raw);
                case MULTI_SELECT -> parseMultiSelect(setting, raw);
            };
            if (parsed == null) {
                return false;
            }
            ((Setting) setting).set(parsed);
            return true;
        } catch (RuntimeException exception) {
            LOGGER.warn("Failed to apply setting '{}': {}", setting.id(), exception.getMessage());
            return false;
        }
    }

    private static boolean isBoolean(JsonElement element) {
        return element.isJsonPrimitive() && element.getAsJsonPrimitive().isBoolean();
    }

    private static boolean isString(JsonElement element) {
        return element.isJsonPrimitive() && element.getAsJsonPrimitive().isString();
    }

    private static boolean isNumber(JsonElement element) {
        return element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber();
    }

    private static boolean isIntegral(JsonElement element) {
        if (!isNumber(element)) {
            return false;
        }
        try {
            return element.getAsJsonPrimitive().getAsBigDecimal().stripTrailingZeros().scale() <= 0;
        } catch (NumberFormatException exception) {
            return false;
        }
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static Enum<?> parseEnum(Class<?> type, String name) {
        return Enum.valueOf((Class<? extends Enum>) type, name);
    }

    private static MultiColor parseMultiColor(JsonElement element) {
        if (!element.isJsonArray()) {
            return null;
        }
        JsonArray array = element.getAsJsonArray();
        if (array.size() != 4) {
            return null;
        }
        int[] colors = new int[4];
        for (int i = 0; i < 4; i++) {
            JsonElement value = array.get(i);
            if (!isIntegral(value)) {
                return null;
            }
            colors[i] = value.getAsInt();
        }
        return new MultiColor(colors[0], colors[1], colors[2], colors[3]);
    }

    private static MultiSelect<?> parseMultiSelect(Setting<?> setting, JsonElement element) {
        if (!(setting instanceof MultiSelectSetting<?> multiSelect) || !element.isJsonArray()) {
            return null;
        }
        JsonArray array = element.getAsJsonArray();
        java.util.List<String> names = new java.util.ArrayList<>(array.size());
        for (JsonElement value : array) {
            if (!isString(value)) {
                return null;
            }
            names.add(value.getAsString());
        }
        return multiSelect.selectionOf(names);
    }
}
