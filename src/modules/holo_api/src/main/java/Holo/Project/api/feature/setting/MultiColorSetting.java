/**
 * Настройка с несколькими цветами (для градиентов).
 *
 * <p>ВАЖНО: Если в оригинале 4 цвета — в рекоде тоже 4 цвета
 * с теми же дефолтами!</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.setting;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public interface MultiColorSetting extends Setting<List<Integer>> {

    @Override
    default SettingType type() {
        return SettingType.MULTI_COLOR;
    }

    /**
     * Количество цветов.
     *
     * @return количество цветов
     */
    int colorCount();

    /**
     * Получает цвет по индексу.
     *
     * @param index индекс (0-based)
     * @return цвет ARGB
     * @throws IndexOutOfBoundsException если индекс вне диапазона
     */
    int getColor(int index);

    /**
     * Устанавливает цвет по индексу.
     *
     * @param index индекс (0-based)
     * @param color цвет ARGB
     * @throws IndexOutOfBoundsException если индекс вне диапазона
     */
    void setColor(int index, int color);

    /**
     * Включена ли альфа-канал.
     *
     * @return true если можно менять прозрачность
     */
    boolean hasAlpha();

    /**
     * Имена/подписи для каждого цвета (для GUI).
     *
     * @return список имён
     */
    @NotNull
    List<String> colorNames();

    /**
     * Индекс выбранного цвета (для ColorWindow и сохранения состояния).
     *
     * @return индекс выбранного цвета (0-based)
     */
    int selectedColorIndex();

    /**
     * Устанавливает выбранный цвет по индексу.
     *
     * @param index индекс выбранного цвета (0-based)
     */
    void setSelectedColorIndex(int index);
}
