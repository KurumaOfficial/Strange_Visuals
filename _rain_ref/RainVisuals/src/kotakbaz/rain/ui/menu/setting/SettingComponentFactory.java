package kotakbaz.rain.ui.menu.setting;

import kotakbaz.rain.setting.ModeSetting;
import kotakbaz.rain.setting.Setting;
import kotakbaz.rain.setting.impl.BindSetting;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.ColorSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.setting.impl.TextSetting;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SettingComponentFactory {
    @NotNull public static final SettingComponentFactory INSTANCE;

    @Nullable
    public final ModuleSettingComponent<?> create(@NotNull Setting<?> settingValue2) {
        Intrinsics.checkNotNullParameter(settingValue2, "setting");
        Setting<?> setting2 = settingValue2;
        return setting2 instanceof BooleanSetting
                ? (ModuleSettingComponent)
                        new BooleanSettingComponent((BooleanSetting) settingValue2)
                : (setting2 instanceof SliderSetting
                        ? (ModuleSettingComponent)
                                new SliderSettingComponent((SliderSetting) settingValue2)
                        : (setting2 instanceof ModeSetting
                                ? (ModuleSettingComponent)
                                        new ModeSettingComponent((ModeSetting) settingValue2)
                                : (setting2 instanceof TextSetting
                                        ? (ModuleSettingComponent)
                                                new TextSettingComponent(
                                                        (TextSetting) settingValue2)
                                        : (setting2 instanceof BindSetting
                                                ? (ModuleSettingComponent)
                                                        new BindSettingComponent(
                                                                (BindSetting) settingValue2,
                                                                false,
                                                                null,
                                                                6,
                                                                null)
                                                : (setting2 instanceof ColorSetting
                                                        ? (ModuleSettingComponent)
                                                                new ColorSettingComponent(
                                                                        (ColorSetting)
                                                                                settingValue2)
                                                        : null)))));
    }

    private SettingComponentFactory() {
        super();
    }

    static {
        INSTANCE = new SettingComponentFactory();
    }
}
