package kotakbaz.rain.social.presence;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PresenceServicePresenceSnapshot {
    @NotNull private final String uuid;
    @NotNull private final String username;
    @NotNull private final String serverAddress;

    @NotNull
    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        int var1 = this.uuid.hashCode();
        var1 = var1 * 31 + this.username.hashCode();
        return var1 * 31 + this.serverAddress.hashCode();
    }

    public PresenceServicePresenceSnapshot(
            @NotNull String var1, @NotNull String var2, @NotNull String var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    @NotNull
    public String toString() {
        return this.uuid + this.username + this.serverAddress;
    }

    @NotNull
    public final String getUsername() {
        return this.username;
    }

    @NotNull
    public final String component1() {
        return this.uuid;
    }

    @NotNull
    public final String getServerAddress() {
        return this.serverAddress;
    }

    @NotNull
    public final String component2() {
        return this.username;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof PresenceServicePresenceSnapshot var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.uuid, var2.uuid)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.username, var2.username)
                    ? false
                    : Intrinsics.areEqual(this.serverAddress, var2.serverAddress);
        }
    }

    @NotNull
    public final PresenceServicePresenceSnapshot copy(
            @NotNull String var1, @NotNull String var2, @NotNull String var3) {
        Intrinsics.checkNotNullParameter(var1, "uuid");
        Intrinsics.checkNotNullParameter(var2, "username");
        Intrinsics.checkNotNullParameter(var3, "serverAddress");
        return new PresenceServicePresenceSnapshot(var1, var2, var3);
    }

    @NotNull
    public final String component3() {
        return this.serverAddress;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, @NotNull String var2, @NotNull String var3) {

        Intrinsics.checkNotNullParameter(var1, "uuid");
        Intrinsics.checkNotNullParameter(var2, "username");
        Intrinsics.checkNotNullParameter(var3, "serverAddress");

        return null;
    }

    private PresenceServicePresenceSnapshot(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3) {
        super();
        this.uuid = var1;
        this.username = var2;
        this.serverAddress = var3;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ PresenceServicePresenceSnapshot copy$default(
            PresenceServicePresenceSnapshot presenceServicePresenceSnapshot,
            String string,
            String string2,
            String string3,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = presenceServicePresenceSnapshot.uuid;
        }
        if ((n & 2) != 0) {
            string2 = presenceServicePresenceSnapshot.username;
        }
        if ((n & 4) != 0) {
            string3 = presenceServicePresenceSnapshot.serverAddress;
        }
        return presenceServicePresenceSnapshot.copy(string, string2, string3);
    }
}
