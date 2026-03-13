/**
 * Реализация BindSetting.
 *
 * @author Kuruma
 * @since 4.0.0
 */
package Holo.Project.api.feature.setting.impl;

import Holo.Project.api.feature.setting.BindSetting;
import Holo.Project.api.feature.setting.SettingType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class BindSettingImpl extends AbstractSetting<Integer> implements BindSetting {

    public BindSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        int defaultValue
    ) {
        super(id, displayName, null, defaultValue, SettingType.BIND);
    }

    public BindSettingImpl(
        @NotNull String id,
        @NotNull String displayName,
        @Nullable String description,
        int defaultValue
    ) {
        super(id, displayName, description, defaultValue, SettingType.BIND);
    }

    @Override
    public void setKey(int key) {
        setValue(key);
    }
}
