package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.impl.BooleanSetting;

import org.jetbrains.annotations.NotNull;

public final class NameTagsModule extends ClientModule {
    @NotNull private static final BooleanSetting addShadow;
    @NotNull public static final NameTagsModule INSTANCE;
    @NotNull private static final BooleanSetting removeBackground;

    @NotNull
    public final BooleanSetting getRemoveBackground() {
        return removeBackground;
    }

    @NotNull
    public final BooleanSetting getAddShadow() {
        return addShadow;
    }

    private NameTagsModule() {
        super(
                "NameTags",
                ModuleCategories.getRENDER(),
                "Настройки визуала неймтэга",
                "NameTagsModule");
    }

    static {
        INSTANCE = new NameTagsModule();
        removeBackground = INSTANCE.booleanSetting("Убрать фон", true, "removeBackground");
        addShadow = NameTagsModule.INSTANCE.booleanSetting("Добавить тени", true, "addShadow");
    }
}
