package kotakbaz.rain.module.modules.hud;

import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.impl.BooleanSetting;

import org.jetbrains.annotations.NotNull;

public final class SaturationModule extends ClientModule {
    @NotNull private static final BooleanSetting showEmpty;
    @NotNull public static final SaturationModule INSTANCE;

    public final boolean shouldRenderEmptySlots() {
        return (Boolean) showEmpty.getValue();
    }

    private SaturationModule() {
        super(
                "SaturationHud",
                ModuleCategories.getHUD(),
                "Показывает запас насыщения над полосой еды",
                "SaturationHudModule");
    }

    static {
        INSTANCE = new SaturationModule();
        showEmpty =
                SaturationModule.INSTANCE.booleanSetting("Отображать пустоту", true, "showEmpty");
    }
}
