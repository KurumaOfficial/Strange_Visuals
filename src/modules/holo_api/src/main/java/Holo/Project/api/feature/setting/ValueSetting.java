/**
 * Настройка с числовым значением (slider).
 *
 * <p>Поддерживает типы: Integer, Float, Double.</p>
 *
 * @param <T> тип числа
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.setting;

import org.jetbrains.annotations.NotNull;

public interface ValueSetting<T extends Number> extends Setting<T> {

    @Override
    default SettingType type() {
        return SettingType.VALUE;
    }

    /**
     * Минимальное значение.
     *
     * @return минимум
     */
    @NotNull
    T min();

    /**
     * Максимальное значение.
     *
     * @return максимум
     */
    @NotNull
    T max();

    /**
     * Шаг изменения для GUI.
     *
     * @return шаг
     */
    @NotNull
    T step();

    /**
     * Суффикс для отображения (например, "%", "px").
     *
     * @return суффикс или пустая строка
     */
    @NotNull
    default String suffix() {
        return "";
    }

    /**
     * Количество знаков после запятой для отображения.
     *
     * @return количество знаков (0 для целых)
     */
    default int decimalPlaces() {
        return 0;
    }
}
