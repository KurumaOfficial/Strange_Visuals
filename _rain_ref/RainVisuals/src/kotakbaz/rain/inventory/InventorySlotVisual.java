package kotakbaz.rain.inventory;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InventorySlotVisual {
    private final boolean available;
    @NotNull private final ItemStack expected;
    @NotNull private final InventorySlotState state;
    @Nullable private final Integer destination;

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof InventorySlotVisual var2)) {
            return false;
        } else if (this.state != var2.state) {
            return false;
        } else if (!Intrinsics.areEqual(this.expected, var2.expected)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.destination, var2.destination)
                    ? false
                    : this.available == var2.available;
        }
    }

    public final boolean component4() {
        return this.available;
    }

    @NotNull
    public final InventorySlotVisual copy(
            @NotNull InventorySlotState var1,
            @NotNull ItemStack var2,
            @Nullable Integer var3,
            boolean var4) {
        Intrinsics.checkNotNullParameter(var1, "state");
        Intrinsics.checkNotNullParameter(var2, "expected");
        return new InventorySlotVisual(var1, var2, var3, var4);
    }

    @NotNull
    public final InventorySlotState getState() {
        return this.state;
    }

    @NotNull
    public final ItemStack getExpected() {
        return this.expected;
    }

    @NotNull
    public String toString() {
        return "" + this.state + this.expected + this.destination + this.available;
    }

    public final boolean getAvailable() {
        return this.available;
    }

    @Nullable
    public final Integer component3() {
        return this.destination;
    }

    public int hashCode() {
        int var1 = this.state.hashCode();
        var1 = var1 * 31 + this.expected.hashCode();
        var1 = var1 * 31 + (this.destination == null ? 0 : this.destination.hashCode());
        return var1 * 31 + Boolean.hashCode(this.available);
    }

    public InventorySlotVisual(
            @NotNull InventorySlotState var1,
            @NotNull ItemStack var2,
            @Nullable Integer var3,
            boolean var4) {
        this(prepareConstructor1(var1, var2, var3, var4), var1, var2, var3, var4);
    }

    @NotNull
    public final InventorySlotState component1() {
        return this.state;
    }

    @Nullable
    public final Integer getDestination() {
        return this.destination;
    }

    @NotNull
    public final ItemStack component2() {
        return this.expected;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull InventorySlotState var1,
            @NotNull ItemStack var2,
            @Nullable Integer var3,
            boolean var4) {

        Intrinsics.checkNotNullParameter(var1, "state");
        Intrinsics.checkNotNullParameter(var2, "expected");

        return null;
    }

    private InventorySlotVisual(
            ConstructorPrelude1 constructorPrelude,
            @NotNull InventorySlotState var1,
            @NotNull ItemStack var2,
            @Nullable Integer var3,
            boolean var4) {
        super();
        this.state = var1;
        this.expected = var2;
        this.destination = var3;
        this.available = var4;
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ InventorySlotVisual(
            InventorySlotState inventorySlotState,
            ItemStack itemStack,
            Integer n,
            boolean bl,
            int n2,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                inventorySlotState,
                itemStack,
                (((n2 & 4) != 0) ? (n = null) : n),
                (((n2 & 8) != 0) ? (bl = false) : bl));
    }

    public static /* synthetic */ InventorySlotVisual copy$default(
            InventorySlotVisual inventorySlotVisual,
            InventorySlotState inventorySlotState,
            ItemStack itemStack,
            Integer n,
            boolean bl,
            int n2,
            Object object) {
        if ((n2 & 1) != 0) {
            inventorySlotState = inventorySlotVisual.state;
        }
        if ((n2 & 2) != 0) {
            itemStack = inventorySlotVisual.expected;
        }
        if ((n2 & 4) != 0) {
            n = inventorySlotVisual.destination;
        }
        if ((n2 & 8) != 0) {
            bl = inventorySlotVisual.available;
        }
        return inventorySlotVisual.copy(inventorySlotState, itemStack, n, bl);
    }
}
