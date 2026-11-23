package kotakbaz.rain.module.modules.render;

import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.module.modules.hud.InterfaceModule;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.ColorSetting;
import kotakbaz.rain.setting.impl.SliderSetting;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;

public final class CustomFogModule extends ClientModule {
    @NotNull private static final ColorSetting fogColor;
    @NotNull public static final CustomFogModule INSTANCE;
    @NotNull private static final SliderSetting fogDistance;
    @NotNull private static final SliderSetting fogDensity;
    @NotNull private static final BooleanSetting useClientColor;

    @NotNull
    public final SliderSetting getFogDensity() {
        return fogDensity;
    }

    private static final boolean useClientColor$lambda$0() {
        return InterfaceModule.INSTANCE.isEnabled();
    }

    @NotNull
    public final SliderSetting getFogDistance() {
        return fogDistance;
    }

    @NotNull
    public final ColorSetting getFogColor() {
        return fogColor;
    }

    private CustomFogModule() {
        super(
                "CustomFog",
                ModuleCategories.getRENDER(),
                "Настройка цвета и дальности тумана",
                "ModuleCustomFog");
    }

    public final int fogSkyArgb(int var1) {
        return !this.useCustomFog() ? var1 : this.resolvedFogColor().getRGB();
    }

    private static final boolean fogColor$lambda$0() {
        return !(Boolean) useClientColor.getValue() || !InterfaceModule.INSTANCE.isEnabled();
    }

    public final boolean useCustomFog() {
        return this.isEnabled();
    }

    @NotNull
    public final Color resolvedFogColor() {
        return useClientColor.getValue() && InterfaceModule.INSTANCE.isEnabled()
                ? InterfaceModule.INSTANCE.getClientColor()
                : (Color) fogColor.getValue();
    }

    static {
        INSTANCE = new CustomFogModule();
        CustomFogModule var10000 = INSTANCE;
        String var10001 = "Цвет";
        Color var10002 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(Color.WHITE, "WHITE");
        useClientColor =
                INSTANCE.booleanSetting("Цвет клиента", false, "useClientColor")
                        .setVisible(CustomFogModule::useClientColor$lambda$0);
        fogColor =
                var10000.color(var10001, var10002, "fogColor")
                        .setVisible(CustomFogModule::fogColor$lambda$0);
        fogDistance = INSTANCE.slider("Дистанция", -8.0F, -8.0F, 25.0F, 1.0F, "fogDistance");
        fogDensity = INSTANCE.slider("Плотность", 100.0F, 0.0F, 100.0F, 1.0F, "fogDensity");
    }
}
