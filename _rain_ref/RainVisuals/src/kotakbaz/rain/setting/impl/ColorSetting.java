package kotakbaz.rain.setting.impl;

import kotakbaz.rain.setting.Setting;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.awt.Color;

public final class ColorSetting extends Setting<Color> {
    public ColorSetting(@NotNull String var1, @NotNull Color var2, @NotNull String var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    public final void setColor(@NotNull Color var1) {
        Intrinsics.checkNotNullParameter(var1, "color");
        this.set(var1);
    }

    @NotNull
    public ColorSetting setVisible(@NotNull Function0<Boolean> var1) {
        Intrinsics.checkNotNullParameter(var1, "condition");
        super.setVisible(var1);
        return this;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, @NotNull Color var2, @NotNull String var3) {

        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "initialValue");
        Intrinsics.checkNotNullParameter(var3, "configKey");

        return null;
    }

    private ColorSetting(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull Color var2,
            @NotNull String var3) {
        super(var1, var2, var3);
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ ColorSetting(
            String string,
            Color color,
            String string2,
            int n,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(string, (((n & 2) != 0) ? (color = recoveredCheckedDefault_1()) : color), string2);
    }

    private static Color recoveredCheckedDefault_1() {
        Color color2 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue(color2, "WHITE");
        return color2;
    }
}
