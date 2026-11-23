package kotakbaz.rain.setting;

import kotakbaz.rain.module.modules.hud.InterfaceModule;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.ColorSetting;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;

public final class ClientColorSetting {
    @NotNull private final BooleanSetting useClientColorSetting;
    @NotNull private final ColorSetting colorSetting;

    @NotNull
    public final Color getValue() {
        return this.shouldUseClientColor()
                ? InterfaceModule.INSTANCE.getClientColor()
                : (Color) this.colorSetting.getValue();
    }

    public final boolean shouldUseClientColor() {
        return InterfaceModule.INSTANCE.isEnabled()
                && (Boolean) this.useClientColorSetting.getValue();
    }

    public ClientColorSetting(@NotNull BooleanSetting var1, @NotNull ColorSetting var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull BooleanSetting var1, @NotNull ColorSetting var2) {

        Intrinsics.checkNotNullParameter(var1, "useClientColorSetting");
        Intrinsics.checkNotNullParameter(var2, "colorSetting");

        return null;
    }

    private ClientColorSetting(
            ConstructorPrelude1 constructorPrelude,
            @NotNull BooleanSetting var1,
            @NotNull ColorSetting var2) {
        super();
        this.useClientColorSetting = var1;
        this.colorSetting = var2;
    }
}
