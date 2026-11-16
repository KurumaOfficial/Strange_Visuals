package dev.kuruma.core.config;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import dev.kuruma.api.setting.BooleanSetting;
import dev.kuruma.api.setting.ColorSetting;
import dev.kuruma.api.setting.DynamicSelectSetting;
import dev.kuruma.api.setting.EnumSetting;
import dev.kuruma.api.setting.FloatSetting;
import dev.kuruma.api.setting.GroupSetting;
import dev.kuruma.api.setting.IntSetting;
import dev.kuruma.api.setting.KeyBindSetting;
import dev.kuruma.api.setting.MultiColor;
import dev.kuruma.api.setting.MultiColorSetting;
import dev.kuruma.api.setting.MultiSelectSetting;
import dev.kuruma.api.setting.Setting;
import dev.kuruma.api.setting.StringSetting;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * The config form of every setting type.
 *
 * <table>
 *   <caption>JSON shapes</caption>
 *   <tr><td>boolean</td><td>boolean</td></tr>
 *   <tr><td>integer, key bind, colour</td><td>integer; a colour is signed 32-bit ARGB</td></tr>
 *   <tr><td>float</td><td>number</td></tr>
 *   <tr><td>string, enum, dynamic select</td><td>string; an enum is its constant name</td></tr>
 *   <tr><td>multi-colour</td><td>array of exactly four integers</td></tr>
 *   <tr><td>multi-select</td><td>array of constant names in selection order</td></tr>
 * </table>
 */
public final class SettingCodec {

    /** What {@link #decode} did with a stored value. Anything but {@link #APPLIED} means the file needs rewriting. */
    public enum Result {
        /** The stored value was valid and is now the setting's value. */
        APPLIED,
        /** The stored value was usable only after clamping, trimming or dropping parts of it. */
        REPAIRED,
        /** The stored value was unusable; the setting was reset to its default. */
        REJECTED
    }

    private static final Logger LOGGER = LoggerFactory.getLogger("kuruma/config");
    private static final long UNSIGNED_INT_MAX = 0xFFFF_FFFFL;

    private SettingCodec() {
    }

    /** The JSON form of the setting's current value. */
    public static JsonElement encode(Setting<?> setting) {
        return switch (setting) {
            case BooleanSetting s -> new JsonPrimitive(s.get());
            case IntSetting s -> new JsonPrimitive(s.get());
            case FloatSetting s -> new JsonPrimitive(s.get());
            case StringSetting s -> new JsonPrimitive(s.value());
            case EnumSetting<?> s -> new JsonPrimitive(s.value().name());
            case KeyBindSetting s -> new JsonPrimitive(s.get());
            case ColorSetting s -> new JsonPrimitive(s.get());
            case MultiColorSetting s -> encodeColors(s.value());
            case MultiSelectSetting<?> s -> encodeNames(s.value().selected());
            case DynamicSelectSetting s -> new JsonPrimitive(s.value());
            case GroupSetting s -> new JsonPrimitive(s.get());
        };
    }

    /**
     * Applies a stored value to the setting. The setting never ends up holding an invalid value: an
     * unusable one resets it to the default. Every outcome other than {@link Result#APPLIED} is logged.
     */
    public static Result decode(Setting<?> setting, JsonElement json) {
        Result result = switch (setting) {
            case BooleanSetting s -> decodeBoolean(s, json);
            case IntSetting s -> decodeInt(s, json);
            case FloatSetting s -> decodeFloat(s, json);
            case StringSetting s -> decodeString(s, json);
            case EnumSetting<?> s -> decodeEnum(s, json);
            case KeyBindSetting s -> decodeKeyBind(s, json);
            case ColorSetting s -> decodeColor(s, json);
            case MultiColorSetting s -> decodeColors(s, json);
            case MultiSelectSetting<?> s -> decodeSelection(s, json);
            case DynamicSelectSetting s -> decodeDynamic(s, json);
            case GroupSetting s -> decodeGroup(s, json);
        };
        if (result == Result.REJECTED) {
            // Resetting a group would reset the settings in it too; only its toggle is stored here.
            if (setting instanceof GroupSetting group && group.hasToggle()) {
                group.set(group.defaultValue());
            } else {
                setting.reset();
            }
            LOGGER.warn("Config value {} is not valid for '{}'; using the default", json, setting.nameKey());
        } else if (result == Result.REPAIRED) {
            LOGGER.warn("Config value {} of '{}' was adjusted to {}", json, setting.nameKey(), encode(setting));
        }
        return result;
    }

    private static Result decodeGroup(GroupSetting setting, JsonElement json) {
        if (!setting.hasToggle() || !(json instanceof JsonPrimitive primitive) || !primitive.isBoolean()) {
            return Result.REJECTED;
        }
        setting.set(primitive.getAsBoolean());
        return Result.APPLIED;
    }

    private static Result decodeBoolean(BooleanSetting setting, JsonElement json) {
        if (!(json instanceof JsonPrimitive primitive) || !primitive.isBoolean()) {
            return Result.REJECTED;
        }
        setting.set(primitive.getAsBoolean());
        return Result.APPLIED;
    }

    private static Result decodeInt(IntSetting setting, JsonElement json) {
        if (!isWhole(json, Integer.MIN_VALUE, Integer.MAX_VALUE)) {
            return Result.REJECTED;
        }
        int stored = json.getAsInt();
        setting.set(stored);
        return setting.get() == stored ? Result.APPLIED : Result.REPAIRED;
    }

    private static Result decodeFloat(FloatSetting setting, JsonElement json) {
        if (!(json instanceof JsonPrimitive primitive) || !primitive.isNumber()) {
            return Result.REJECTED;
        }
        float stored = primitive.getAsFloat();
        if (!Float.isFinite(stored)) {
            return Result.REJECTED;
        }
        setting.set(stored);
        return setting.get() == stored ? Result.APPLIED : Result.REPAIRED;
    }

    private static Result decodeString(StringSetting setting, JsonElement json) {
        if (!(json instanceof JsonPrimitive primitive) || !primitive.isString()) {
            return Result.REJECTED;
        }
        String stored = primitive.getAsString();
        setting.set(stored);
        return setting.value().equals(stored) ? Result.APPLIED : Result.REPAIRED;
    }

    private static <E extends Enum<E>> Result decodeEnum(EnumSetting<E> setting, JsonElement json) {
        if (!(json instanceof JsonPrimitive primitive) || !primitive.isString()) {
            return Result.REJECTED;
        }
        E constant = byName(setting.options(), primitive.getAsString());
        if (constant == null) {
            return Result.REJECTED;
        }
        setting.set(constant);
        return Result.APPLIED;
    }

    private static Result decodeKeyBind(KeyBindSetting setting, JsonElement json) {
        if (!isWhole(json, Integer.MIN_VALUE, Integer.MAX_VALUE) || !KeyBindSetting.isValidCode(json.getAsInt())) {
            return Result.REJECTED;
        }
        setting.set(json.getAsInt());
        return Result.APPLIED;
    }

    private static Result decodeColor(ColorSetting setting, JsonElement json) {
        if (!isWhole(json, Integer.MIN_VALUE, UNSIGNED_INT_MAX)) {
            return Result.REJECTED;
        }
        long stored = json.getAsLong();
        setting.set((int) stored);
        return stored <= Integer.MAX_VALUE ? Result.APPLIED : Result.REPAIRED;
    }

    private static Result decodeColors(MultiColorSetting setting, JsonElement json) {
        if (!(json instanceof JsonArray array) || array.size() != MultiColor.SLOTS) {
            return Result.REJECTED;
        }
        boolean unsignedForm = false;
        for (JsonElement element : array) {
            if (!isWhole(element, Integer.MIN_VALUE, UNSIGNED_INT_MAX)) {
                return Result.REJECTED;
            }
            unsignedForm |= element.getAsLong() > Integer.MAX_VALUE;
        }
        setting.set(new MultiColor(
            (int) array.get(0).getAsLong(),
            (int) array.get(1).getAsLong(),
            (int) array.get(2).getAsLong(),
            (int) array.get(3).getAsLong()));
        return unsignedForm ? Result.REPAIRED : Result.APPLIED;
    }

    /** Unknown and repeated names are dropped; the stored order is kept. */
    private static <E extends Enum<E>> Result decodeSelection(MultiSelectSetting<E> setting, JsonElement json) {
        if (!(json instanceof JsonArray array)) {
            return Result.REJECTED;
        }
        List<E> allowed = setting.defaultValue().allowedOptions();
        List<E> selected = new ArrayList<>(array.size());
        for (JsonElement element : array) {
            E option = element instanceof JsonPrimitive primitive && primitive.isString()
                ? byName(allowed, primitive.getAsString())
                : null;
            if (option != null && !selected.contains(option)) {
                selected.add(option);
            }
        }
        setting.set(setting.defaultValue().with(selected));
        return selected.size() == array.size() ? Result.APPLIED : Result.REPAIRED;
    }

    private static Result decodeDynamic(DynamicSelectSetting setting, JsonElement json) {
        if (!(json instanceof JsonPrimitive primitive) || !primitive.isString()) {
            return Result.REJECTED;
        }
        String stored = primitive.getAsString();
        setting.refresh();
        if (!setting.hasOption(stored)) {
            return Result.REJECTED;
        }
        setting.set(stored);
        return Result.APPLIED;
    }

    private static JsonArray encodeColors(MultiColor colors) {
        JsonArray array = new JsonArray(MultiColor.SLOTS);
        for (int slot = 0; slot < MultiColor.SLOTS; slot++) {
            array.add(colors.get(slot));
        }
        return array;
    }

    private static JsonArray encodeNames(List<? extends Enum<?>> constants) {
        JsonArray array = new JsonArray(constants.size());
        for (Enum<?> constant : constants) {
            array.add(constant.name());
        }
        return array;
    }

    private static <E extends Enum<E>> E byName(List<E> constants, String name) {
        for (E constant : constants) {
            if (constant.name().equals(name)) {
                return constant;
            }
        }
        return null;
    }

    /** Whether {@code json} is a number without a fractional part inside {@code min..max}. */
    static boolean isWhole(JsonElement json, long min, long max) {
        if (!(json instanceof JsonPrimitive primitive) || !primitive.isNumber()) {
            return false;
        }
        double value = primitive.getAsDouble();
        return value == Math.rint(value) && value >= min && value <= max;
    }
}
