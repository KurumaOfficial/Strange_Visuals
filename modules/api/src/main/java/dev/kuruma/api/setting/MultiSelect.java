package dev.kuruma.api.setting;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;

/**
 * An immutable, ordered subset of the options a multi-select setting allows. The order is the order
 * in which the options were selected, not their declaration order.
 */
public final class MultiSelect<E extends Enum<E>> {

    private final Class<E> type;
    private final List<E> allowedOptions;
    private final List<E> selected;
    private final EnumSet<E> selectedSet;

    private MultiSelect(Class<E> type, List<E> allowedOptions, List<E> selected) {
        this.type = type;
        this.allowedOptions = allowedOptions;
        this.selected = selected;
        this.selectedSet = EnumSet.noneOf(type);
        this.selectedSet.addAll(selected);
    }

    /**
     * @throws IllegalArgumentException if either list repeats an option, or {@code selected} contains
     *     an option that is not allowed
     */
    public static <E extends Enum<E>> MultiSelect<E> of(Class<E> type, List<E> allowedOptions, List<E> selected) {
        Objects.requireNonNull(type, "type");
        List<E> allowed = List.copyOf(allowedOptions);
        requireDistinct(type, allowed, "allowed options");
        return new MultiSelect<>(type, allowed, checkedSelection(type, allowed, selected));
    }

    public Class<E> type() {
        return type;
    }

    public List<E> allowedOptions() {
        return allowedOptions;
    }

    public List<E> selected() {
        return selected;
    }

    /** Constant-time and allocation-free; safe to call every frame. */
    public boolean contains(E option) {
        return selectedSet.contains(option);
    }

    /**
     * Returns a selection with {@code option} removed if it was selected, or appended if it was not.
     *
     * @throws IllegalArgumentException if {@code option} is not allowed
     */
    public MultiSelect<E> toggle(E option) {
        Objects.requireNonNull(option, "option");
        List<E> next = new ArrayList<>(selected);
        if (!next.remove(option)) {
            next.add(option);
        }
        return with(next);
    }

    /**
     * Returns a selection over the same allowed options.
     *
     * @throws IllegalArgumentException if {@code selected} repeats an option or contains one that is
     *     not allowed
     */
    public MultiSelect<E> with(List<E> selected) {
        return new MultiSelect<>(type, allowedOptions, checkedSelection(type, allowedOptions, selected));
    }

    private static <E extends Enum<E>> List<E> checkedSelection(Class<E> type, List<E> allowed, List<E> selected) {
        List<E> copy = List.copyOf(selected);
        requireDistinct(type, copy, "selection");
        for (E option : copy) {
            if (!allowed.contains(option)) {
                throw new IllegalArgumentException(option + " is not an allowed option of " + type.getSimpleName());
            }
        }
        return copy;
    }

    private static <E extends Enum<E>> void requireDistinct(Class<E> type, List<E> options, String what) {
        EnumSet<E> seen = EnumSet.noneOf(type);
        for (E option : options) {
            if (!seen.add(option)) {
                throw new IllegalArgumentException(what + " of " + type.getSimpleName() + " repeat " + option);
            }
        }
    }

    @Override
    public boolean equals(Object other) {
        return other instanceof MultiSelect<?> that
            && type == that.type
            && allowedOptions.equals(that.allowedOptions)
            && selected.equals(that.selected);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, allowedOptions, selected);
    }

    @Override
    public String toString() {
        return "MultiSelect" + selected;
    }
}
