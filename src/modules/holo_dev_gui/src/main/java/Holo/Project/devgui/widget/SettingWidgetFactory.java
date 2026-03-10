/**
 * Фабрика виджетов настроек.
 *
 * <p>Создаёт подходящий виджет для типа настройки.</p>
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.devgui.widget;

import Holo.Project.api.feature.setting.BooleanSetting;
import Holo.Project.api.feature.setting.Setting;
import Holo.Project.api.feature.setting.SelectSetting;
import Holo.Project.api.feature.setting.ValueSetting;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SettingWidgetFactory {

    private SettingWidgetFactory() {}

    /**
     * Создаёт виджет для настройки.
     *
     * @param setting настройка
     * @return виджет или null если тип не поддерживается
     */
    @Nullable
    public static SettingWidget create(@NotNull Setting<?> setting) {
        // Boolean → toggle
        if (setting instanceof BooleanSetting boolSetting) {
            return new BooleanSettingWidget(boolSetting);
        }

        // Number → slider
        if (setting instanceof ValueSetting<?> valueSetting) {
            return new ValueSettingWidget(valueSetting);
        }

        if (setting instanceof SelectSetting<?> selectSetting) {
            return new SelectSettingWidget(selectSetting);
        }

        // TODO: ColorSetting, etc.
        // Пока возвращаем null для неподдерживаемых типов
        return null;
    }
}
