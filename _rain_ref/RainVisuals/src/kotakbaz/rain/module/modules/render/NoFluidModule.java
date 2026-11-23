package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.impl.BooleanSetting;

import org.jetbrains.annotations.NotNull;

public final class NoFluidModule extends ClientModule {
    @NotNull private static final BooleanSetting water;
    @NotNull public static final NoFluidModule INSTANCE;
    @NotNull private static final BooleanSetting lava;

    @NotNull
    public final BooleanSetting getLava() {
        return lava;
    }

    public final boolean shouldClearWaterOverlay() {
        return this.isEnabled() && (Boolean) water.getValue();
    }

    public final boolean shouldClearWaterFog() {
        return this.isEnabled() && (Boolean) water.getValue();
    }

    private NoFluidModule() {
        super(
                "NoFluid",
                ModuleCategories.getRENDER(),
                "Убирает размытие под жидкостями",
                "NoFluidModule");
    }

    public final boolean shouldClearLavaFog() {
        return this.isEnabled() && (Boolean) lava.getValue();
    }

    @NotNull
    public final BooleanSetting getWater() {
        return water;
    }

    static {
        INSTANCE = new NoFluidModule();
        water = NoFluidModule.INSTANCE.booleanSetting("Под водой", true, "water");
        lava = INSTANCE.booleanSetting("Под лавой", true, "lava");
    }
}
