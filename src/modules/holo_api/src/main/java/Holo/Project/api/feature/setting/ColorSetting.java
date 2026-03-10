/**
 * Настройка цвета (ARGB).
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.setting;

import org.jetbrains.annotations.NotNull;

public interface ColorSetting extends Setting<Integer> {

    @Override
    default SettingType type() {
        return SettingType.COLOR;
    }

    /**
     * Включена ли альфа-канал (прозрачность).
     *
     * @return true если можно менять прозрачность
     */
    boolean hasAlpha();

    /**
     * Возвращает значение альфа-канала (0-255).
     *
     * @return альфа
     */
    default int alpha() {
        return (value() >> 24) & 0xFF;
    }

    /**
     * Возвращает значение красного канала (0-255).
     *
     * @return красный
     */
    default int red() {
        return (value() >> 16) & 0xFF;
    }

    /**
     * Возвращает значение зелёного канала (0-255).
     *
     * @return зелёный
     */
    default int green() {
        return (value() >> 8) & 0xFF;
    }

    /**
     * Возвращает значение синего канала (0-255).
     *
     * @return синий
     */
    default int blue() {
        return value() & 0xFF;
    }

    /**
     * Устанавливает цвет из компонентов ARGB.
     *
     * @param a альфа (0-255)
     * @param r красный (0-255)
     * @param g зелёный (0-255)
     * @param b синий (0-255)
     */
    default void setARGB(int a, int r, int g, int b) {
        setValue(((a & 0xFF) << 24) | ((r & 0xFF) << 16) | ((g & 0xFF) << 8) | (b & 0xFF));
    }

    /**
     * Устанавливает цвет из компонентов RGB (альфа = 255).
     *
     * @param r красный (0-255)
     * @param g зелёный (0-255)
     * @param b синий (0-255)
     */
    default void setRGB(int r, int g, int b) {
        setARGB(255, r, g, b);
    }

    /**
     * Возвращает список пресетов цвета (ARGB).
     *
     * @return массив пресетов
     */
    @NotNull
    int[] presets();

    /**
     * Устанавливает список пресетов цвета (ARGB).
     *
     * @param presets массив пресетов
     */
    void setPresets(@NotNull int[] presets);
}
