package kotakbaz.rain.social.cloud;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CloudConfigException extends RuntimeException {
    @Nullable private final Integer httpStatus;
    @NotNull private final String code;
    @Nullable private final String details;

    @NotNull
    public final String getCode() {
        return this.code;
    }

    @Nullable
    public final Integer getHttpStatus() {
        return this.httpStatus;
    }

    @Nullable
    public final String getDetails() {
        return this.details;
    }

    public CloudConfigException(
            @NotNull String var1,
            @Nullable Throwable var2,
            @Nullable Integer var3,
            @Nullable String var4) {
        this(prepareConstructor1(var1, var2, var3, var4), var1, var2, var3, var4);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1,
            @Nullable Throwable var2,
            @Nullable Integer var3,
            @Nullable String var4) {

        Intrinsics.checkNotNullParameter(var1, "code");

        return null;
    }

    private CloudConfigException(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @Nullable Throwable var2,
            @Nullable Integer var3,
            @Nullable String var4) {
        super(var1, var2);
        this.code = var1;
        this.httpStatus = var3;
        this.details = var4;
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ CloudConfigException(
            String string,
            Throwable throwable,
            Integer n,
            String string2,
            int n2,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                string,
                (((n2 & 2) != 0) ? (throwable = null) : throwable),
                (((n2 & 4) != 0) ? (n = null) : n),
                (((n2 & 8) != 0) ? (string2 = null) : string2));
    }
}
