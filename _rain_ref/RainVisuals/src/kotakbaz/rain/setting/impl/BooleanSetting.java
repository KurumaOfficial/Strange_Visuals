package kotakbaz.rain.setting.impl;

import kotakbaz.rain.setting.Setting;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;

public class BooleanSetting extends Setting<Boolean> {
    @NotNull private final ArrayList<Function1<Boolean, Unit>> listeners;

    protected void onChange(boolean var1) {
        Iterable var2 = (Iterable) this.listeners;
        boolean var3 = false;

        for (Object var5 : var2) {
            Function1 var6 = (Function1) var5;
            boolean var7 = false;
            var6.invoke(var1);
        }
    }

    public BooleanSetting(@NotNull String var1, boolean var2, @NotNull String var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    @NotNull
    public final BooleanSetting onChange(@NotNull Function1<? super Boolean, Unit> var1) {
        Intrinsics.checkNotNullParameter(var1, "listener");
        ((Collection) this.listeners).add(var1);
        return this;
    }

    public final void toggle() {
        this.set(!(Boolean) this.getValue());
    }

    @NotNull
    public BooleanSetting setVisible(@NotNull Function0<Boolean> var1) {
        Intrinsics.checkNotNullParameter(var1, "condition");
        super.setVisible(var1);
        return this;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, boolean var2, @NotNull String var3) {

        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var3, "configKey");

        return null;
    }

    private BooleanSetting(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            boolean var2,
            @NotNull String var3) {
        super(var1, var2, var3);
        this.listeners = new ArrayList();
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ BooleanSetting(
            String string,
            boolean bl,
            String string2,
            int n,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(string, (((n & 2) != 0) ? (bl = false) : bl), string2);
    }
}
