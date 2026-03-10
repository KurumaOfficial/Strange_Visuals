/**
 * Реализация SelectSetting.
 *
 * @param <T> тип enum вариантов
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.setting.impl;

import Holo.Project.api.feature.setting.SelectSetting;
import Holo.Project.api.feature.setting.SettingType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class SelectSettingImpl<T> extends AbstractSetting<T> implements SelectSetting<T> {

    private List<T> options;

    /**
     * Создаёт select-настройку на основе списка вариантов.
     */
    public SelectSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        @Nullable String description,
        @NotNull T defaultValue,
        @NotNull List<T> options
    ) {
        super(id, displayName, description, defaultValue, SettingType.SELECT);
        this.options = validateOptions(options, defaultValue);
    }

    /**
     * Создаёт select-настройку на основе списка вариантов (без описания).
     */
    public SelectSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        @NotNull T defaultValue,
        @NotNull List<T> options
    ) {
        this(id, displayName, null, defaultValue, options);
    }

    /**
     * Создаёт select-настройку из enum класса (все варианты enum).
     */
    public SelectSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        @Nullable String description,
        @NotNull Class<T> enumClass,
        @NotNull T defaultValue
    ) {
        this(id, displayName, description, defaultValue, enumOptions(enumClass));
    }

    private static <T> List<T> enumOptions(Class<T> enumClass) {
        T[] constants = enumClass.getEnumConstants();
        if (constants == null || constants.length == 0) {
            throw new IllegalArgumentException("enumClass must be an enum with values");
        }
        return List.of(constants);
    }

    @Override
    @NotNull
    public List<T> options() {
        return Collections.unmodifiableList(options);
    }

    /**
     * Обновляет список доступных вариантов.
     *
     * <p>Если текущее значение больше недоступно, выполняется fallback к дефолту
     * или первому элементу списка.</p>
     */
    public void setOptions(@NotNull List<T> newOptions) {
        List<T> validated = validateOptions(newOptions, defaultValue());
        this.options = validated;

        if (!validated.contains(value())) {
            if (validated.contains(defaultValue())) {
                setValue(defaultValue());
            } else {
                setValue(validated.get(0));
            }
        }
    }

    private List<T> validateOptions(List<T> options, T defaultValue) {
        Objects.requireNonNull(options, "options cannot be null");
        if (options.isEmpty()) {
            throw new IllegalArgumentException("SelectSetting options cannot be empty");
        }

        List<T> copy = new ArrayList<>(options);
        if (!copy.contains(defaultValue)) {
            copy.add(0, defaultValue);
        }

        return copy;
    }
}
