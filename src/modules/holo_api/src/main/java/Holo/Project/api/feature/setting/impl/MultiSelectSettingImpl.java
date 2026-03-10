/**
 * Реализация MultiSelectSetting — настройка множественного выбора.
 *
 * <p>Тип-параметр T должен быть enum. Список доступных вариантов формируется
 * автоматически из констант enum-класса (порядок — ordinal).</p>
 *
 * <p>Особенности:</p>
 * <ul>
 *   <li>Значение — {@link java.util.EnumSet}: порядок итерации = ordinal</li>
 *   <li>defaultValue — EnumSet, переданный в конструктор</li>
 *   <li>setValue() копирует переданный Set (изолирует от внешних мутаций)</li>
 *   <li>toggle/select/deselect работают напрямую через EnumSet</li>
 * </ul>
 *
 * @param <T> тип enum вариантов
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.setting.impl;

import Holo.Project.api.feature.setting.MultiSelectSetting;
import Holo.Project.api.feature.setting.SettingType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public final class MultiSelectSettingImpl<T extends Enum<T>>
    extends AbstractSetting<Set<T>>
    implements MultiSelectSetting<T> {

    private final Class<T> enumClass;
    private final List<T> options;

    // ─────────────────────────────────────────────────────────── constructors ──

    /**
     * Полный конструктор.
     *
     * @param id          уникальный идентификатор настройки
     * @param displayName отображаемое имя
     * @param description описание (может быть null)
     * @param enumClass   класс enum (используется для EnumSet)
     * @param defaults    начально выбранные варианты (копируется)
     */
    public MultiSelectSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        @Nullable String description,
        @NotNull Class<T> enumClass,
        @NotNull Set<T> defaults
    ) {
        super(
            id,
            displayName,
            description,
            copyAsEnumSet(enumClass, defaults),
            SettingType.MULTI_SELECT
        );
        this.enumClass = Objects.requireNonNull(enumClass, "enumClass cannot be null");

        // Список вариантов = все константы enum в порядке ordinal (immutable)
        T[] constants = enumClass.getEnumConstants();
        if (constants == null || constants.length == 0) {
            throw new IllegalArgumentException("enumClass must be an enum with at least one constant");
        }
        this.options = List.of(constants);
    }

    /**
     * Конструктор без описания.
     */
    public MultiSelectSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        @NotNull Class<T> enumClass,
        @NotNull Set<T> defaults
    ) {
        this(id, displayName, null, enumClass, defaults);
    }

    /**
     * Конструктор с пустым начальным выбором.
     */
    public MultiSelectSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        @Nullable String description,
        @NotNull Class<T> enumClass
    ) {
        this(id, displayName, description, enumClass, EnumSet.noneOf(enumClass));
    }

    // ──────────────────────────────────────────────────────── Setting<Set<T>> ──

    /**
     * Возвращает неизменяемое view текущего выбора.
     *
     * <p>Для проверки наличия элемента используй {@link #isSelected(Enum)}.</p>
     */
    @Override
    @NotNull
    public Set<T> value() {
        return Collections.unmodifiableSet(super.value());
    }

    /**
     * Устанавливает новый набор выбранных вариантов (копирует Set).
     *
     * @param value новый набор вариантов
     */
    @Override
    public void setValue(@NotNull Set<T> value) {
        Objects.requireNonNull(value, "value cannot be null");
        super.setValue(copyAsEnumSet(enumClass, value));
    }

    // ─────────────────────────────────────────────────── MultiSelectSetting<T> ──

    @Override
    @NotNull
    public List<T> options() {
        return options;
    }

    @Override
    public void toggle(@NotNull T option) {
        Objects.requireNonNull(option, "option cannot be null");
        EnumSet<T> mutable = mutableCopy();
        if (mutable.contains(option)) {
            mutable.remove(option);
        } else {
            mutable.add(option);
        }
        super.setValue(mutable);
    }

    @Override
    public void select(@NotNull T option) {
        Objects.requireNonNull(option, "option cannot be null");
        if (!super.value().contains(option)) {
            EnumSet<T> mutable = mutableCopy();
            mutable.add(option);
            super.setValue(mutable);
        }
    }

    @Override
    public void deselect(@NotNull T option) {
        Objects.requireNonNull(option, "option cannot be null");
        if (super.value().contains(option)) {
            EnumSet<T> mutable = mutableCopy();
            mutable.remove(option);
            super.setValue(mutable);
        }
    }

    // ─────────────────────────────────────────────────────── AbstractSetting ──

    /**
     * Валидация: фильтрует невалидные варианты (не входящие в options).
     * Гарантирует, что Set всегда содержит только допустимые элементы.
     */
    @Override
    @NotNull
    protected Set<T> validate(@NotNull Set<T> value) {
        if (value.isEmpty()) return EnumSet.noneOf(enumClass);

        // Фильтрация вариантов, не входящих в этот enum (параноидальная защита)
        EnumSet<T> filtered = EnumSet.noneOf(enumClass);
        for (T item : value) {
            if (item.getDeclaringClass() == enumClass) {
                filtered.add(item);
            }
        }
        return filtered;
    }

    // ────────────────────────────────────────────────────────────── helpers ──

    private EnumSet<T> mutableCopy() {
        Set<T> current = super.value();
        return current.isEmpty() ? EnumSet.noneOf(enumClass) : EnumSet.copyOf(current);
    }

    private static <T extends Enum<T>> EnumSet<T> copyAsEnumSet(
        @NotNull Class<T> enumClass,
        @NotNull Set<T> source
    ) {
        return source.isEmpty() ? EnumSet.noneOf(enumClass) : EnumSet.copyOf(source);
    }
}
