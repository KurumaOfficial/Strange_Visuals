package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;

import org.jetbrains.annotations.NotNull;

public final class ThirdNameModule extends ClientModule {
    @NotNull public static final ThirdNameModule INSTANCE;

    private ThirdNameModule() {
        super(
                "ThirdName",
                ModuleCategories.getRENDER(),
                "Отображение ника от третьего лица",
                "ThirdNameModule");
    }

    static {
        INSTANCE = new ThirdNameModule();
    }
}
