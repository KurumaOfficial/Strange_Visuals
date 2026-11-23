package kotakbaz.rain.setting;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class ModSetting extends ModeSetting {
    @NotNull
    public ModSetting setVisible(@NotNull Function0<Boolean> var1) {
        Intrinsics.checkNotNullParameter(var1, "condition");
        super.setVisible(var1);
        return this;
    }

    public ModSetting(
            @NotNull String var1,
            @NotNull List<String> var2,
            int var3,
            @NotNull String var4,
            @NotNull List<String> var5) {
        this(prepareConstructor1(var1, var2, var3, var4, var5), var1, var2, var3, var4, var5);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1,
            @NotNull List<String> var2,
            int var3,
            @NotNull String var4,
            @NotNull List<String> var5) {

        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "modes");
        Intrinsics.checkNotNullParameter(var4, "configKey");
        Intrinsics.checkNotNullParameter(var5, "modeKeys");

        return null;
    }

    private ModSetting(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull List<String> var2,
            int var3,
            @NotNull String var4,
            @NotNull List<String> var5) {
        super(var1, var2, var3, var4, var5);
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ ModSetting(
            String string,
            List list,
            int n,
            String string2,
            List list2,
            int n2,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(string, list, (((n2 & 4) != 0) ? (n = 0) : n), string2, list2);
    }
}
