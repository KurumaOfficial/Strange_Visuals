package kotakbaz.rain.setting.impl;

import kotakbaz.rain.setting.Setting;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;

public final class TextSetting extends Setting<String> {
    @NotNull private Function1<? super String, Boolean> validator;
    private int maxLength;

    @NotNull
    public final TextSetting setMaxLength(int var1) {
        this.maxLength = RangesKt.coerceAtLeast(var1, 0);
        return this;
    }

    private static final boolean validator$lambda$0(String var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        return true;
    }

    public final void setMaxLength$compilerOnlyVoid(int var1) {
        this.maxLength = var1;
    }

    @NotNull
    public final TextSetting setValidator(@NotNull Function1<? super String, Boolean> var1) {
        Intrinsics.checkNotNullParameter(var1, "validator");
        this.validator = var1;
        return this;
    }

    @NotNull
    public TextSetting setVisible(@NotNull Function0<Boolean> var1) {
        Intrinsics.checkNotNullParameter(var1, "condition");
        super.setVisible(var1);
        return this;
    }

    public final void setText(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "text");
        String var2 = this.normalize(var1);
        if (this.accepts(var2)) {
            this.set(var2);
        }
    }

    public TextSetting(@NotNull String var1, @NotNull String var2, int var3, @NotNull String var4) {
        this(prepareConstructor1(var1, var2, var3, var4), var1, var2, var3, var4);
    }

    public final int getMaxLength() {
        return this.maxLength;
    }

    @NotNull
    public final String normalize(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "text");
        return StringsKt.take(var1, RangesKt.coerceAtLeast(this.maxLength, 0));
    }

    public final boolean accepts(@NotNull String var1) {
        Intrinsics.checkNotNullParameter(var1, "text");
        return (Boolean) this.validator.invoke(var1);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, @NotNull String var2, int var3, @NotNull String var4) {

        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "initialValue");
        Intrinsics.checkNotNullParameter(var4, "configKey");

        return null;
    }

    private TextSetting(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull String var2,
            int var3,
            @NotNull String var4) {
        super(var1, var2, var4);
        this.maxLength = var3;
        this.validator = TextSetting::validator$lambda$0;
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ TextSetting(
            String string,
            String string2,
            int n,
            String string3,
            int n2,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                string,
                (((n2 & 2) != 0) ? (string2 = "") : string2),
                (((n2 & 4) != 0) ? (n = 20) : n),
                string3);
    }
}
