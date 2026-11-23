package kotakbaz.rain.account;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public final class AccountManagerAccountEntry {
    @NotNull private final AccountManagerAccountType type;
    @NotNull private final String addedAt;
    @NotNull private final String name;
    private boolean favourite;
    @Nullable private final UUID uuid;

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof AccountManagerAccountEntry var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
        } else if (!Intrinsics.areEqual(this.addedAt, var2.addedAt)) {
            return false;
        } else if (this.favourite != var2.favourite) {
            return false;
        } else {
            return this.type != var2.type ? false : Intrinsics.areEqual(this.uuid, var2.uuid);
        }
    }

    @NotNull
    public final AccountManagerAccountType component4() {
        return this.type;
    }

    public final boolean component3() {
        return this.favourite;
    }

    @NotNull
    public final AccountManagerAccountType getType() {
        return this.type;
    }

    @NotNull
    public final String component2() {
        return this.addedAt;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @Nullable
    public final UUID getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        int var1 = this.name.hashCode();
        var1 = var1 * 31 + this.addedAt.hashCode();
        var1 = var1 * 31 + Boolean.hashCode(this.favourite);
        var1 = var1 * 31 + this.type.hashCode();
        return var1 * 31 + (this.uuid == null ? 0 : this.uuid.hashCode());
    }

    @NotNull
    public String toString() {
        return this.name + this.addedAt + this.favourite + this.type + this.uuid;
    }

    @Nullable
    public final UUID component5() {
        return this.uuid;
    }

    @NotNull
    public final AccountManagerAccountEntry copy(
            @NotNull String var1,
            @NotNull String var2,
            boolean var3,
            @NotNull AccountManagerAccountType var4,
            @Nullable UUID var5) {
        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "addedAt");
        Intrinsics.checkNotNullParameter(var4, "type");
        return new AccountManagerAccountEntry(var1, var2, var3, var4, var5);
    }

    public AccountManagerAccountEntry(
            @NotNull String var1,
            @NotNull String var2,
            boolean var3,
            @NotNull AccountManagerAccountType var4,
            @Nullable UUID var5) {
        this(prepareConstructor1(var1, var2, var3, var4, var5), var1, var2, var3, var4, var5);
    }

    public final void setFavourite(boolean var1) {
        this.favourite = var1;
    }

    @NotNull
    public final String getAddedAt() {
        return this.addedAt;
    }

    public final boolean getFavourite() {
        return this.favourite;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1,
            @NotNull String var2,
            boolean var3,
            @NotNull AccountManagerAccountType var4,
            @Nullable UUID var5) {

        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "addedAt");
        Intrinsics.checkNotNullParameter(var4, "type");

        return null;
    }

    private AccountManagerAccountEntry(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull String var2,
            boolean var3,
            @NotNull AccountManagerAccountType var4,
            @Nullable UUID var5) {
        super();
        this.name = var1;
        this.addedAt = var2;
        this.favourite = var3;
        this.type = var4;
        this.uuid = var5;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ AccountManagerAccountEntry copy$default(
            AccountManagerAccountEntry accountManagerAccountEntry,
            String string,
            String string2,
            boolean bl,
            AccountManagerAccountType accountManagerAccountType,
            UUID uUID,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = accountManagerAccountEntry.name;
        }
        if ((n & 2) != 0) {
            string2 = accountManagerAccountEntry.addedAt;
        }
        if ((n & 4) != 0) {
            bl = accountManagerAccountEntry.favourite;
        }
        if ((n & 8) != 0) {
            accountManagerAccountType = accountManagerAccountEntry.type;
        }
        if ((n & 0x10) != 0) {
            uUID = accountManagerAccountEntry.uuid;
        }
        return accountManagerAccountEntry.copy(
                string, string2, bl, accountManagerAccountType, uUID);
    }

    public /* synthetic */ AccountManagerAccountEntry(
            String string,
            String string2,
            boolean bl,
            AccountManagerAccountType accountManagerAccountType,
            UUID uUID,
            int n,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                string,
                string2,
                bl,
                (((n & 8) != 0)
                        ? (accountManagerAccountType = AccountManagerAccountType.OFFLINE)
                        : accountManagerAccountType),
                (((n & 0x10) != 0) ? (uUID = null) : uUID));
    }
}
