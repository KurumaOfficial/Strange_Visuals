/**
 * Настройка выбора нескольких вариантов из списка.
 *
 * <p>ВАЖНО: Опции должны совпадать с оригиналом 1:1!</p>
 *
 * @param <T> тип enum вариантов
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.setting;

import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Set;

public interface MultiSelectSetting<T extends Enum<T>> extends Setting<Set<T>> {

    @Override
    default SettingType type() {
        return SettingType.MULTI_SELECT;
    }

    /**
     * Все доступные варианты.
     *
     * @return неизменяемый список вариантов
     */
    @NotNull
    List<T> options();

    /**
     * Проверяет, выбран ли вариант.
     *
     * @param option вариант
     * @return true если выбран
     */
    default boolean isSelected(@NotNull T option) {
        return value().contains(option);
    }

    /**
     * Переключает выбор варианта.
     *
     * @param option вариант
     */
    void toggle(@NotNull T option);

    /**
     * Выбирает вариант.
     *
     * @param option вариант
     */
    void select(@NotNull T option);

    /**
     * Снимает выбор с варианта.
     *
     * @param option вариант
     */
    void deselect(@NotNull T option);
}
