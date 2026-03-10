/**
 * Реализация ColorSetting.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.setting.impl;

import Holo.Project.api.feature.setting.ColorPresets;
import Holo.Project.api.feature.setting.ColorSetting;
import Holo.Project.api.feature.setting.SettingType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;

public class ColorSettingImpl extends AbstractSetting<Integer> implements ColorSetting {

    private final boolean hasAlpha;
    private int[] presets = ColorPresets.copyDefault();

    /**
     * Создаёт настройку цвета.
     *
     * @param id уникальный ID
     * @param displayName отображаемое имя
     * @param defaultValue дефолтный цвет (ARGB)
     */
    public ColorSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        int defaultValue
    ) {
        this(id, displayName, null, defaultValue, true);
    }

    /**
     * Создаёт настройку цвета.
     *
     * @param id уникальный ID
     * @param displayName отображаемое имя
     * @param description описание
     * @param defaultValue дефолтный цвет (ARGB)
     * @param hasAlpha поддержка альфа-канала
     */
    public ColorSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        @Nullable String description,
        int defaultValue,
        boolean hasAlpha
    ) {
        super(id, displayName, description, defaultValue, SettingType.COLOR);
        this.hasAlpha = hasAlpha;
    }

    @Override
    public boolean hasAlpha() {
        return hasAlpha;
    }

    @Override
    @NotNull
    protected Integer validate(@NotNull Integer value) {
        // Если альфа не поддерживается, форсим 255
        if (!hasAlpha) {
            return (value & 0x00FFFFFF) | 0xFF000000;
        }
        return value;
    }

    @Override
    @NotNull
    public int[] presets() {
        return presets.clone();
    }

    @Override
    public void setPresets(@NotNull int[] presets) {
        Objects.requireNonNull(presets, "presets cannot be null");
        this.presets = presets.clone();
    }

    /**
     * Устанавливает пресеты цепочным вызовом.
     *
     * @param presets массив пресетов
     * @return this
     */
    @NotNull
    public ColorSettingImpl presets(@NotNull int... presets) {
        setPresets(presets);
        return this;
    }
}
