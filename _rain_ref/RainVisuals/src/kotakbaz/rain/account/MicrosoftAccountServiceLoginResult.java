package kotakbaz.rain.account;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public final class MicrosoftAccountServiceLoginResult {
    @NotNull private final String name;
    @NotNull private final UUID uuid;
    @NotNull private final String accessToken;

    @NotNull
    public final String component3() {
        return this.accessToken;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof MicrosoftAccountServiceLoginResult var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.uuid, var2.uuid)
                    ? false
                    : Intrinsics.areEqual(this.accessToken, var2.accessToken);
        }
    }

    @NotNull
    public final UUID getUuid() {
        return this.uuid;
    }

    public MicrosoftAccountServiceLoginResult(
            @NotNull String var1, @NotNull UUID var2, @NotNull String var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public String toString() {
        return this.name + this.uuid + this.accessToken;
    }

    @NotNull
    public final String getAccessToken() {
        return this.accessToken;
    }

    public int hashCode() {
        int var1 = this.name.hashCode();
        var1 = var1 * 31 + this.uuid.hashCode();
        return var1 * 31 + this.accessToken.hashCode();
    }

    @NotNull
    public final UUID component2() {
        return this.uuid;
    }

    @NotNull
    public final MicrosoftAccountServiceLoginResult copy(
            @NotNull String var1, @NotNull UUID var2, @NotNull String var3) {
        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "uuid");
        Intrinsics.checkNotNullParameter(var3, "accessToken");
        return new MicrosoftAccountServiceLoginResult(var1, var2, var3);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, @NotNull UUID var2, @NotNull String var3) {

        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "uuid");
        Intrinsics.checkNotNullParameter(var3, "accessToken");

        return null;
    }

    private MicrosoftAccountServiceLoginResult(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull UUID var2,
            @NotNull String var3) {
        super();
        this.name = var1;
        this.uuid = var2;
        this.accessToken = var3;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ MicrosoftAccountServiceLoginResult copy$default(
            MicrosoftAccountServiceLoginResult microsoftAccountServiceLoginResult,
            String string,
            UUID uUID,
            String string2,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = microsoftAccountServiceLoginResult.name;
        }
        if ((n & 2) != 0) {
            uUID = microsoftAccountServiceLoginResult.uuid;
        }
        if ((n & 4) != 0) {
            string2 = microsoftAccountServiceLoginResult.accessToken;
        }
        return microsoftAccountServiceLoginResult.copy(string, uUID, string2);
    }
}
