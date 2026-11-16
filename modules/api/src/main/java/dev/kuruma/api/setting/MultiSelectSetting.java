package dev.kuruma.api.setting;

import java.util.Objects;

/** Any number of options of an enum, in the order the user picked them. */
public final class MultiSelectSetting<E extends Enum<E>> extends AbstractSetting<MultiSelect<E>>
    implements Setting<MultiSelect<E>> {

    private final MultiSelect<E> defaultValue;
    private MultiSelect<E> value;

    MultiSelectSetting(SettingSpec spec, MultiSelect<E> defaultValue) {
        super(spec);
        this.defaultValue = Objects.requireNonNull(defaultValue, "defaultValue");
        this.value = defaultValue;
    }

    /** Localisation key of the label of {@code option}: {@code setting.<owner>.<id>.option.<constant>}. */
    public String optionKey(E option) {
        return optionKey(option.name());
    }

    @Override
    public MultiSelect<E> value() {
        return value;
    }

    @Override
    public MultiSelect<E> defaultValue() {
        return defaultValue;
    }

    /** Constant-time and allocation-free; safe to call every frame. */
    public boolean contains(E option) {
        return value.contains(option);
    }

    /** @throws IllegalArgumentException if {@code value} was built over different allowed options */
    @Override
    public void set(MultiSelect<E> value) {
        Objects.requireNonNull(value, "value");
        if (!value.allowedOptions().equals(defaultValue.allowedOptions())) {
            throw new IllegalArgumentException("Setting '" + id() + "' was given a selection over other options");
        }
        if (!value.equals(this.value)) {
            this.value = value;
            notifyListeners(value);
        }
    }

    /** Selects {@code option} if it was not selected, deselects it otherwise. */
    public void toggle(E option) {
        set(value.toggle(option));
    }
}
