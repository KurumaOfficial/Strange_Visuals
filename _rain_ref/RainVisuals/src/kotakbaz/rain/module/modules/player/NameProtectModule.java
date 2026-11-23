package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.impl.TextSetting;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;

public final class NameProtectModule extends ClientModule {
    @NotNull private static final TextSetting protectedText;
    @NotNull public static final NameProtectModule INSTANCE;

    private NameProtectModule() {
        super(
                "NameProtect",
                ModuleCategories.getPLAYER(),
                "Визуальная смена никнейма",
                "NameProtectModule");
    }

    @NotNull
    public final String protectString(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "value");
        if (this.isEnabled() && ((CharSequence) var1).length() != 0) {
            String var10000 = MinecraftAccess.getMc().getSession().getUsername();
            Intrinsics.checkNotNullExpressionValue(var10000, "getName(...)");
            String var2 = var10000;
            return ((CharSequence) var2).length() != 0
                            && KotlinDefaults.indexOf$default(
                                            (CharSequence) var1, var2, 0, true, 2, null)
                                    >= 0
                    ? StringsKt.replace(var1, var2, (String) protectedText.getValue(), true)
                    : var1;
        } else {
            return var1;
        }
    }

    static {
        INSTANCE = new NameProtectModule();
        protectedText =
                NameProtectModule.INSTANCE.text("Текст", "rainvisuals.pro", 16, "protectedText");
    }
}
