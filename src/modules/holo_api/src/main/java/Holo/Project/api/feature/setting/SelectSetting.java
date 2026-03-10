/**
 * Настройка выбора одного варианта из списка.
 *
 * <p>ВАЖНО: Опции должны совпадать с оригиналом 1:1!</p>
 *
 * @param <T> тип вариантов
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.setting;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public interface SelectSetting<T> extends Setting<T> {

    @Override
    default SettingType type() {
        return SettingType.SELECT;
    }

    /**
     * Все доступные варианты.
     *
     * @return неизменяемый список вариантов
     */
    @NotNull
    List<T> options();

    /**
     * Переключает на следующий вариант (циклически).
     */
    default void next() {
        List<T> opts = options();
        int idx = opts.indexOf(value());
        int nextIdx = (idx + 1) % opts.size();
        setValue(opts.get(nextIdx));
    }

    /**
     * Переключает на предыдущий вариант (циклически).
     */
    default void previous() {
        List<T> opts = options();
        int idx = opts.indexOf(value());
        int prevIdx = (idx - 1 + opts.size()) % opts.size();
        setValue(opts.get(prevIdx));
    }
}
