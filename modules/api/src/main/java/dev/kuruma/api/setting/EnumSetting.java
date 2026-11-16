package dev.kuruma.api.setting;

import java.util.List;
import java.util.Objects;

/** One constant of an enum. */
public final class EnumSetting<E extends Enum<E>> extends AbstractSetting<E> implements Setting<E> {

    private final Class<E> enumType;
    private final List<E> options;
    private final E defaultValue;
    private E value;

    EnumSetting(SettingSpec spec, Class<E> enumType, E defaultValue) {
        super(spec);
        this.enumType = Objects.requireNonNull(enumType, "enumType");
        this.options = List.of(enumType.getEnumConstants());
        this.defaultValue = Objects.requireNonNull(defaultValue, "defaultValue");
        this.value = defaultValue;
    }

    public Class<E> enumType() {
        return enumType;
    }

    /** Every constant of the enum, in declaration order. */
    public List<E> options() {
        return options;
    }

    /** Localisation key of the label of {@code option}: {@code setting.<owner>.<id>.option.<constant>}. */
    public String optionKey(E option) {
        return optionKey(option.name());
    }

    @Override
    public E value() {
        return value;
    }

    @Override
    public E defaultValue() {
        return defaultValue;
    }

    @Override
    public void set(E value) {
        Objects.requireNonNull(value, "value");
        if (value != this.value) {
            this.value = value;
            notifyListeners(value);
        }
    }

    @Override
    public boolean isDefault() {
        return value == defaultValue;
    }
}
