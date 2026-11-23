package kotakbaz.rain.account;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MicrosoftAccountServiceDeviceCode {
    @NotNull private final String verificationUri;
    @NotNull private final String directVerificationUri;
    @NotNull private final String userCode;

    @NotNull
    public String toString() {
        return this.userCode + this.verificationUri + this.directVerificationUri;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof MicrosoftAccountServiceDeviceCode var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.userCode, var2.userCode)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.verificationUri, var2.verificationUri)
                    ? false
                    : Intrinsics.areEqual(this.directVerificationUri, var2.directVerificationUri);
        }
    }

    @NotNull
    public final String getVerificationUri() {
        return this.verificationUri;
    }

    @NotNull
    public final MicrosoftAccountServiceDeviceCode copy(
            @NotNull String var1, @NotNull String var2, @NotNull String var3) {
        Intrinsics.checkNotNullParameter(var1, "userCode");
        Intrinsics.checkNotNullParameter(var2, "verificationUri");
        Intrinsics.checkNotNullParameter(var3, "directVerificationUri");
        return new MicrosoftAccountServiceDeviceCode(var1, var2, var3);
    }

    public MicrosoftAccountServiceDeviceCode(
            @NotNull String var1, @NotNull String var2, @NotNull String var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    @NotNull
    public final String getDirectVerificationUri() {
        return this.directVerificationUri;
    }

    public int hashCode() {
        int var1 = this.userCode.hashCode();
        var1 = var1 * 31 + this.verificationUri.hashCode();
        return var1 * 31 + this.directVerificationUri.hashCode();
    }

    @NotNull
    public final String component2() {
        return this.verificationUri;
    }

    @NotNull
    public final String getUserCode() {
        return this.userCode;
    }

    @NotNull
    public final String component3() {
        return this.directVerificationUri;
    }

    @NotNull
    public final String component1() {
        return this.userCode;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, @NotNull String var2, @NotNull String var3) {

        Intrinsics.checkNotNullParameter(var1, "userCode");
        Intrinsics.checkNotNullParameter(var2, "verificationUri");
        Intrinsics.checkNotNullParameter(var3, "directVerificationUri");

        return null;
    }

    private MicrosoftAccountServiceDeviceCode(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3) {
        super();
        this.userCode = var1;
        this.verificationUri = var2;
        this.directVerificationUri = var3;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ MicrosoftAccountServiceDeviceCode copy$default(
            MicrosoftAccountServiceDeviceCode microsoftAccountServiceDeviceCode,
            String string,
            String string2,
            String string3,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = microsoftAccountServiceDeviceCode.userCode;
        }
        if ((n & 2) != 0) {
            string2 = microsoftAccountServiceDeviceCode.verificationUri;
        }
        if ((n & 4) != 0) {
            string3 = microsoftAccountServiceDeviceCode.directVerificationUri;
        }
        return microsoftAccountServiceDeviceCode.copy(string, string2, string3);
    }
}
