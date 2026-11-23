package kotakbaz.rain.module.modules.hud;

import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.impl.ColorSetting;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;

public final class InterfaceModule extends ClientModule {
    @NotNull public static final InterfaceModule INSTANCE;
    @NotNull private static final ColorSetting clientColor;

    private InterfaceModule() {
        super(
                "ClientColor",
                ModuleCategories.getRENDER(),
                "Настройка цветов для всех модулей",
                "ClientColorModule");
    }

    @NotNull
    public final Color getClientColor() {
        return (Color) clientColor.getValue();
    }

    static {
        INSTANCE = new InterfaceModule();
        InterfaceModule var10000 = INSTANCE;
        String var10001 = "Цвет клиента";
        Color var10002 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(Color.WHITE, "WHITE");
        clientColor = var10000.color(var10001, var10002, "clientColor");
    }
}
