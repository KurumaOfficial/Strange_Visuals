package dev.kuruma.api.setting;

import java.util.List;
import java.util.Objects;

/**
 * Ordered multi-select setting over an enum.
 *
 * <p>This is the typed equivalent of Soup's {@code MultiSelectSetting}: options keep a stable
 * machine order, while the persisted value contains only the selected enum names. The implementation
 * is public so the configuration and GUI layers can read the option metadata without reflection.</p>
 *
 * @param <E> enum option type
 */
public final class MultiSelectSetting<E extends Enum<E>> extends AbstractSetting<MultiSelect<E>> {
    private final Class<E> enumType;
    private final List<E> options;

    MultiSelectSetting(
        String id,
        Class<E> enumType,
        List<E> options,
        List<E> defaultSelected
    ) {
        super(
            id,
            SettingType.MULTI_SELECT,
            MultiSelect.class,
            MultiSelect.of(enumType, options, defaultSelected)
        );
        this.enumType = Objects.requireNonNull(enumType, "enumType");
        this.options = List.copyOf(Objects.requireNonNull(options, "options"));
    }

    /**
     * Returns the enum type of the options.
     *
     * @return enum type
     */
    public Class<E> enumType() {
        return enumType;
    }

    /**
     * Returns all selectable options in display order.
     *
     * @return immutable option list
     */
    public List<E> options() {
        return options;
    }

    /**
     * Builds a validated selection from persisted enum names.
     *
     * @param names selected enum names
     * @return immutable selection
     * @throws IllegalArgumentException when a name is unknown
     */
    public MultiSelect<E> selectionOf(java.util.Collection<String> names) {
        Objects.requireNonNull(names, "names");
        java.util.EnumSet<E> chosen = java.util.EnumSet.noneOf(enumType);
        for (String name : names) {
            chosen.add(Enum.valueOf(enumType, Objects.requireNonNull(name, "name")));
        }
        return MultiSelect.of(enumType, options, chosen);
    }

    @Override
    protected MultiSelect<E> validate(MultiSelect<E> candidate) {
        if (candidate.enumType() != enumType) {
            throw new IllegalArgumentException("Selection does not use " + enumType.getName());
        }
        return MultiSelect.of(enumType, options, candidate.selected());
    }
}
