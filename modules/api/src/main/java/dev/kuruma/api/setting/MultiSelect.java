package dev.kuruma.api.setting;

import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * Immutable ordered subset of an enum, used by multi-select settings.
 *
 * <p>The value keeps the full option list so a settings GUI can render unchecked options without
 * knowing the owning feature. Reads are allocation-free; membership tests use an {@link EnumSet}.</p>
 *
 * @param <E> enum option type
 */
public final class MultiSelect<E extends Enum<E>> {
    private final Class<E> enumType;
    private final List<E> options;
    private final EnumSet<E> selected;
    private final List<E> selectedList;
    private final Set<E> selectedView;

    private MultiSelect(Class<E> enumType, List<E> options, EnumSet<E> selected) {
        this.enumType = enumType;
        this.options = options;
        this.selected = selected;
        this.selectedList = List.copyOf(selected);
        this.selectedView = Collections.unmodifiableSet(selected);
    }

    /**
     * Creates a validated selection.
     *
     * @param enumType enum type of the options
     * @param options  selectable options in display order
     * @param selected initially selected options
     * @param <E>      enum option type
     * @return immutable selection
     * @throws IllegalArgumentException when the option list is empty, duplicated or contains a
     *                                  value of another enum type
     */
    public static <E extends Enum<E>> MultiSelect<E> of(
        Class<E> enumType,
        List<E> options,
        Collection<E> selected
    ) {
        Objects.requireNonNull(enumType, "enumType");
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(selected, "selected");
        if (options.isEmpty()) {
            throw new IllegalArgumentException("Multi-select requires at least one option");
        }

        EnumSet<E> allowed = EnumSet.noneOf(enumType);
        allowed.addAll(options);
        if (allowed.size() != options.size()) {
            throw new IllegalArgumentException("Multi-select options must be unique");
        }

        EnumSet<E> chosen = EnumSet.noneOf(enumType);
        for (E option : selected) {
            Objects.requireNonNull(option, "selected option");
            if (!allowed.contains(option)) {
                throw new IllegalArgumentException("Option is not selectable: " + option.name());
            }
            chosen.add(option);
        }
        return new MultiSelect<>(enumType, List.copyOf(options), chosen);
    }

    /**
     * Creates an empty selection for the supplied options.
     *
     * @param enumType enum type of the options
     * @param options  selectable options in display order
     * @param <E>      enum option type
     * @return empty selection
     */
    public static <E extends Enum<E>> MultiSelect<E> empty(Class<E> enumType, List<E> options) {
        return of(enumType, options, List.of());
    }

    /**
     * Returns whether an option is selected.
     *
     * @param option option to test
     * @return {@code true} when selected
     */
    public boolean contains(E option) {
        return selected.contains(option);
    }

    /**
     * Returns the selected options in enum declaration order.
     *
     * @return immutable selected list
     */
    public List<E> selected() {
        return selectedList;
    }

    /**
     * Returns a live unmodifiable view of the selected options.
     *
     * @return unmodifiable selected set
     */
    public Set<E> selectedSet() {
        return selectedView;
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
     * Returns the enum type of the options.
     *
     * @return enum type
     */
    public Class<E> enumType() {
        return enumType;
    }

    /**
     * Returns whether no option is selected.
     *
     * @return {@code true} when empty
     */
    public boolean isEmpty() {
        return selected.isEmpty();
    }

    /**
     * Returns the number of selected options.
     *
     * @return selected option count
     */
    public int size() {
        return selected.size();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiSelect<?> selection)) {
            return false;
        }
        return enumType == selection.enumType && selected.equals(selection.selected);
    }

    @Override
    public int hashCode() {
        return 31 * enumType.hashCode() + selected.hashCode();
    }

    @Override
    public String toString() {
        return "MultiSelect[" + enumType.getSimpleName() + " " + selectedList + "]";
    }
}
