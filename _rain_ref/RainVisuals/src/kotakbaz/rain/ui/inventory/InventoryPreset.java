package kotakbaz.rain.ui.inventory;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public final class InventoryPreset {
    private final long createdAt;
    @NotNull private final InventorySnapshot snapshot;
    @NotNull private final String name;
    @NotNull private final UUID id;

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof InventoryPreset var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.id, var2.id)) {
            return false;
        } else if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.snapshot, var2.snapshot)
                    ? false
                    : this.createdAt == var2.createdAt;
        }
    }

    @NotNull
    public final InventorySnapshot component3() {
        return this.snapshot;
    }

    public InventoryPreset(
            @NotNull UUID var1, @NotNull String var2, @NotNull InventorySnapshot var3, long var4) {
        this(prepareConstructor1(var1, var2, var3, var4), var1, var2, var3, var4);
    }

    @NotNull
    public final InventoryPreset copy(
            @NotNull UUID var1, @NotNull String var2, @NotNull InventorySnapshot var3, long var4) {
        Intrinsics.checkNotNullParameter(var1, "id");
        Intrinsics.checkNotNullParameter(var2, "name");
        Intrinsics.checkNotNullParameter(var3, "snapshot");
        return new InventoryPreset(var1, var2, var3, var4);
    }

    @NotNull
    public final InventorySnapshot getSnapshot() {
        return this.snapshot;
    }

    @NotNull
    public String toString() {
        return this.id + this.name + this.snapshot + this.createdAt;
    }

    public int hashCode() {
        int var1 = this.id.hashCode();
        var1 = var1 * 31 + this.name.hashCode();
        var1 = var1 * 31 + this.snapshot.hashCode();
        return var1 * 31 + Long.hashCode(this.createdAt);
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final UUID getId() {
        return this.id;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    public final long component4() {
        return this.createdAt;
    }

    @NotNull
    public final UUID component1() {
        return this.id;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull UUID var1, @NotNull String var2, @NotNull InventorySnapshot var3, long var4) {

        Intrinsics.checkNotNullParameter(var1, "id");
        Intrinsics.checkNotNullParameter(var2, "name");
        Intrinsics.checkNotNullParameter(var3, "snapshot");

        return null;
    }

    private InventoryPreset(
            ConstructorPrelude1 constructorPrelude,
            @NotNull UUID var1,
            @NotNull String var2,
            @NotNull InventorySnapshot var3,
            long var4) {
        super();
        this.id = var1;
        this.name = var2;
        this.snapshot = var3;
        this.createdAt = var4;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ InventoryPreset copy$default(
            InventoryPreset inventoryPreset,
            UUID uUID,
            String string,
            InventorySnapshot inventorySnapshot,
            long l,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            uUID = inventoryPreset.id;
        }
        if ((n & 2) != 0) {
            string = inventoryPreset.name;
        }
        if ((n & 4) != 0) {
            inventorySnapshot = inventoryPreset.snapshot;
        }
        if ((n & 8) != 0) {
            l = inventoryPreset.createdAt;
        }
        return inventoryPreset.copy(uUID, string, inventorySnapshot, l);
    }
}
