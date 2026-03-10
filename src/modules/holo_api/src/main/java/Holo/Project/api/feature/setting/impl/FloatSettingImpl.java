/**
 * Реализация ValueSetting для Float.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.setting.impl;

import Holo.Project.api.feature.setting.SettingType;
import Holo.Project.api.feature.setting.ValueSetting;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class FloatSettingImpl extends AbstractSetting<Float> implements ValueSetting<Float> {

    private final float min;
    private final float max;
    private final float step;
    private final String suffix;
    private final int decimalPlaces;

    /**
     * Создаёт float настройку.
     *
     * @param id уникальный ID
     * @param displayName отображаемое имя
     * @param defaultValue значение по умолчанию
     * @param min минимум
     * @param max максимум
     */
    public FloatSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        float defaultValue,
        float min,
        float max
    ) {
        this(id, displayName, null, defaultValue, min, max, 0.1f, "", 1);
    }

    /**
     * Создаёт float настройку с полными параметрами.
     *
     * @param id уникальный ID
     * @param displayName отображаемое имя
     * @param description описание
     * @param defaultValue значение по умолчанию
     * @param min минимум
     * @param max максимум
     * @param step шаг
     * @param suffix суффикс для отображения
     * @param decimalPlaces знаков после запятой
     */
    public FloatSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        @Nullable String description,
        float defaultValue,
        float min,
        float max,
        float step,
        @NotNull String suffix,
        int decimalPlaces
    ) {
        super(id, displayName, description, defaultValue, SettingType.VALUE);
        this.min = min;
        this.max = max;
        this.step = step;
        this.suffix = suffix;
        this.decimalPlaces = decimalPlaces;
    }

    @Override
    @NotNull
    public Float min() {
        return min;
    }

    @Override
    @NotNull
    public Float max() {
        return max;
    }

    @Override
    @NotNull
    public Float step() {
        return step;
    }

    @Override
    @NotNull
    public String suffix() {
        return suffix;
    }

    @Override
    public int decimalPlaces() {
        return decimalPlaces;
    }

    @Override
    @NotNull
    protected Float validate(@NotNull Float value) {
        // Clamp to range
        return Math.max(min, Math.min(max, value));
    }
}
