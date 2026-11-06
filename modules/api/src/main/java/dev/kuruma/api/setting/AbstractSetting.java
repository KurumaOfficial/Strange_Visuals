package dev.kuruma.api.setting;

import java.util.Objects;

/**
 * Base implementation for validated settings.
 *
 * @param <T> value type
 */
abstract class AbstractSetting<T> implements Setting<T> {
    private final String id;
    private final SettingType type;
    private final Class<?> valueType;
    private final T defaultValue;
    private volatile T value;
    private volatile Runnable listener;

    protected AbstractSetting(String id, SettingType type, Class<?> valueType, T defaultValue) {
        this.id = requireId(id);
        this.type = Objects.requireNonNull(type, "type");
        this.valueType = Objects.requireNonNull(valueType, "valueType");
        this.defaultValue = Objects.requireNonNull(defaultValue, "defaultValue");
        this.value = defaultValue;
    }

    @Override
    public final String id() {
        return id;
    }

    @Override
    public final SettingType type() {
        return type;
    }

    @Override
    public final Class<?> valueType() {
        return valueType;
    }

    @Override
    public final T defaultValue() {
        return defaultValue;
    }

    @Override
    public final T value() {
        return value;
    }

    @Override
    public final void set(T newValue) {
        T validated = validate(Objects.requireNonNull(newValue, "value"));
        if (Objects.equals(value, validated)) {
            return;
        }
        value = validated;
        Runnable currentListener = listener;
        if (currentListener != null) {
            currentListener.run();
        }
    }

    @Override
    public final void onChange(Runnable listener) {
        this.listener = listener;
    }

    /**
     * Validates and normalizes a candidate value.
     *
     * @param candidate candidate value
     * @return value to store
     * @throws IllegalArgumentException when the candidate is invalid
     */
    protected abstract T validate(T candidate);

    private static String requireId(String id) {
        Objects.requireNonNull(id, "id");
        if (id.isBlank()) {
            throw new IllegalArgumentException("Setting id must not be blank");
        }
        for (int i = 0; i < id.length(); i++) {
            if (Character.isWhitespace(id.charAt(i))) {
                throw new IllegalArgumentException("Setting id must not contain whitespace: " + id);
            }
        }
        return id;
    }
}
