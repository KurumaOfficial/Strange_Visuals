/**
 * Реализация BooleanSetting.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.setting.impl;

import Holo.Project.api.feature.setting.BooleanSetting;
import Holo.Project.api.feature.setting.SettingType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class BooleanSettingImpl extends AbstractSetting<Boolean> implements BooleanSetting {

    /**
     * Создаёт boolean настройку.
     *
     * @param id уникальный ID
     * @param displayName отображаемое имя
     * @param defaultValue значение по умолчанию
     */
    public BooleanSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        boolean defaultValue
    ) {
        super(id, displayName, null, defaultValue, SettingType.BOOLEAN);
    }

    /**
     * Создаёт boolean настройку с описанием.
     *
     * @param id уникальный ID
     * @param displayName отображаемое имя
     * @param description описание
     * @param defaultValue значение по умолчанию
     */
    public BooleanSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        @Nullable String description,
        boolean defaultValue
    ) {
        super(id, displayName, description, defaultValue, SettingType.BOOLEAN);
    }
}
