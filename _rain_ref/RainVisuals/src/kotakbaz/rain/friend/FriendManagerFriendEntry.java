package kotakbaz.rain.friend;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.util.Identifier;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FriendManagerFriendEntry {
    private final boolean pin;
    @Nullable private volatile Identifier skinTexture;
    @NotNull private final String name;
    @NotNull private final String addedAt;

    public final boolean component3() {
        return this.pin;
    }

    public final boolean getPin() {
        return this.pin;
    }

    @Nullable
    public final Identifier getSkinTexture() {
        return this.skinTexture;
    }

    @NotNull
    public final String component2() {
        return this.addedAt;
    }

    public FriendManagerFriendEntry(@NotNull String var1, @NotNull String var2, boolean var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    public int hashCode() {
        int var1 = this.name.hashCode();
        var1 = var1 * 31 + this.addedAt.hashCode();
        return var1 * 31 + Boolean.hashCode(this.pin);
    }

    @NotNull
    public final String getAddedAt() {
        return this.addedAt;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public String toString() {
        return this.name + this.addedAt + this.pin;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof FriendManagerFriendEntry var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.addedAt, var2.addedAt) ? false : this.pin == var2.pin;
        }
    }

    @NotNull
    public final FriendManagerFriendEntry copy(
            @NotNull String var1, @NotNull String var2, boolean var3) {
        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "addedAt");
        return new FriendManagerFriendEntry(var1, var2, var3);
    }

    public final void setSkinTexture(@Nullable Identifier var1) {
        this.skinTexture = var1;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, @NotNull String var2, boolean var3) {

        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "addedAt");

        return null;
    }

    private FriendManagerFriendEntry(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull String var2,
            boolean var3) {
        super();
        this.name = var1;
        this.addedAt = var2;
        this.pin = var3;
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ FriendManagerFriendEntry(
            String string,
            String string2,
            boolean bl,
            int n,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(string, string2, (((n & 4) != 0) ? (bl = false) : bl));
    }

    public static /* synthetic */ FriendManagerFriendEntry copy$default(
            FriendManagerFriendEntry friendManagerFriendEntry,
            String string,
            String string2,
            boolean bl,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = friendManagerFriendEntry.name;
        }
        if ((n & 2) != 0) {
            string2 = friendManagerFriendEntry.addedAt;
        }
        if ((n & 4) != 0) {
            bl = friendManagerFriendEntry.pin;
        }
        return friendManagerFriendEntry.copy(string, string2, bl);
    }
}
