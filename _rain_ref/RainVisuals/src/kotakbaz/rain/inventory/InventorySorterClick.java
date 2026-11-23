package kotakbaz.rain.inventory;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.screen.slot.SlotActionType;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InventorySorterClick {
    @NotNull private final SlotActionType type;
    private final int slot;
    private final int button;

    @NotNull
    public final SlotActionType component3() {
        return this.type;
    }

    @NotNull
    public final InventorySorterClick copy(int var1, int var2, @NotNull SlotActionType var3) {
        Intrinsics.checkNotNullParameter(var3, "type");
        return new InventorySorterClick(var1, var2, var3);
    }

    @NotNull
    public String toString() {
        return "" + this.slot + this.button + this.type;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof InventorySorterClick var2)) {
            return false;
        } else if (this.slot != var2.slot) {
            return false;
        } else {
            return this.button != var2.button ? false : this.type == var2.type;
        }
    }

    public final int component1() {
        return this.slot;
    }

    public final int getSlot() {
        return this.slot;
    }

    public InventorySorterClick(int var1, int var2, @NotNull SlotActionType var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    public final int component2() {
        return this.button;
    }

    @NotNull
    public final SlotActionType getType() {
        return this.type;
    }

    public int hashCode() {
        int var1 = Integer.hashCode(this.slot);
        var1 = var1 * 31 + Integer.hashCode(this.button);
        return var1 * 31 + this.type.hashCode();
    }

    public final int getButton() {
        return this.button;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            int var1, int var2, @NotNull SlotActionType var3) {

        Intrinsics.checkNotNullParameter(var3, "type");

        return null;
    }

    private InventorySorterClick(
            ConstructorPrelude1 constructorPrelude,
            int var1,
            int var2,
            @NotNull SlotActionType var3) {
        super();
        this.slot = var1;
        this.button = var2;
        this.type = var3;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ InventorySorterClick copy$default(
            InventorySorterClick inventorySorterClick,
            int n,
            int n2,
            SlotActionType slotActionType,
            int n3,
            Object object) {
        if ((n3 & 1) != 0) {
            n = inventorySorterClick.slot;
        }
        if ((n3 & 2) != 0) {
            n2 = inventorySorterClick.button;
        }
        if ((n3 & 4) != 0) {
            slotActionType = inventorySorterClick.type;
        }
        return inventorySorterClick.copy(n, n2, slotActionType);
    }
}
