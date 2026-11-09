package dev.kuruma.api.setting;

/**
 * Serialization and UI category of a setting value.
 */
public enum SettingType {
    /** Boolean toggle. */
    BOOLEAN,
    /** 32-bit signed integer. */
    INTEGER,
    /** 32-bit floating point number. */
    FLOAT,
    /** 64-bit floating point number. */
    DOUBLE,
    /** UTF-8 string. */
    STRING,
    /** Enum constant serialized by {@link Enum#name()}. */
    ENUM,
    /** GLFW key code stored as a 32-bit signed integer. */
    KEYBIND,
    /** ARGB color stored as a 32-bit signed integer. */
    COLOR,
    /** Four ARGB colors serialized as a JSON array. */
    MULTI_COLOR,
    /** Ordered subset of enum constants serialized as a JSON string array. */
    MULTI_SELECT
}
