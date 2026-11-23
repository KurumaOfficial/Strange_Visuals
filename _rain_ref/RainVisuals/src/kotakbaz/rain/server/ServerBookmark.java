package kotakbaz.rain.server;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ServerBookmark {
    @NotNull private final String address;
    @NotNull private final String name;

    @NotNull
    public String toString() {
        return this.name + this.address;
    }

    public ServerBookmark(@NotNull String var1, @NotNull String var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    @NotNull
    public final String component2() {
        return this.address;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ServerBookmark var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.name, var2.name)
                    ? false
                    : Intrinsics.areEqual(this.address, var2.address);
        }
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String getAddress() {
        return this.address;
    }

    @NotNull
    public final ServerBookmark copy(@NotNull String var1, @NotNull String var2) {
        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "address");
        return new ServerBookmark(var1, var2);
    }

    public int hashCode() {
        int var1 = this.name.hashCode();
        return var1 * 31 + this.address.hashCode();
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, @NotNull String var2) {

        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "address");

        return null;
    }

    private ServerBookmark(
            ConstructorPrelude1 constructorPrelude, @NotNull String var1, @NotNull String var2) {
        super();
        this.name = var1;
        this.address = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ServerBookmark copy$default(
            ServerBookmark serverBookmark, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = serverBookmark.name;
        }
        if ((n & 2) != 0) {
            string2 = serverBookmark.address;
        }
        return serverBookmark.copy(string, string2);
    }
}
