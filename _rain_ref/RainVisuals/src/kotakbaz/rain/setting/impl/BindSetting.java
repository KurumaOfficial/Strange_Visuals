package kotakbaz.rain.setting.impl;

import kotakbaz.rain.setting.Setting;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

public final class BindSetting extends Setting<Integer> {
    public final void clear() {
        this.set(-1);
    }

    @NotNull
    public BindSetting setVisible(@NotNull Function0<Boolean> var1) {
        Intrinsics.checkNotNullParameter(var1, "condition");
        super.setVisible(var1);
        return this;
    }

    public final boolean hasBind() {
        return ((Number) this.getValue()).intValue() != -1;
    }

    public BindSetting(@NotNull String var1, int var2, @NotNull String var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    public final void setKey(int var1) {
        this.set(var1);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, int var2, @NotNull String var3) {

        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var3, "configKey");

        return null;
    }

    private BindSetting(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            int var2,
            @NotNull String var3) {
        super(var1, var2, var3);
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ BindSetting(
            String string,
            int n,
            String string2,
            int n2,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(string, (((n2 & 2) != 0) ? (n = -1) : n), string2);
    }
}
