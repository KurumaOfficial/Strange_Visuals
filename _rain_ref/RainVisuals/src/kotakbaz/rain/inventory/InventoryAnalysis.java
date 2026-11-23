package kotakbaz.rain.inventory;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Map;

public final class InventoryAnalysis {
    @NotNull private final List<MissingItem> missingItems;
    @NotNull private final Map<Integer, InventorySlotVisual> visuals;

    @NotNull
    public String toString() {
        return "" + this.visuals + this.missingItems;
    }

    @NotNull
    public final InventoryAnalysis copy(
            @NotNull Map<Integer, InventorySlotVisual> var1, @NotNull List<MissingItem> var2) {
        Intrinsics.checkNotNullParameter(var1, "visuals");
        Intrinsics.checkNotNullParameter(var2, "missingItems");
        return new InventoryAnalysis(var1, var2);
    }

    @NotNull
    public final List<MissingItem> component2() {
        return this.missingItems;
    }

    @NotNull
    public final Map<Integer, InventorySlotVisual> getVisuals() {
        return this.visuals;
    }

    @NotNull
    public final List<MissingItem> getMissingItems() {
        return this.missingItems;
    }

    @NotNull
    public final Map<Integer, InventorySlotVisual> component1() {
        return this.visuals;
    }

    public int hashCode() {
        int var1 = this.visuals.hashCode();
        return var1 * 31 + this.missingItems.hashCode();
    }

    public InventoryAnalysis(
            @NotNull Map<Integer, InventorySlotVisual> var1, @NotNull List<MissingItem> var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof InventoryAnalysis var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.visuals, var2.visuals)
                    ? false
                    : Intrinsics.areEqual(this.missingItems, var2.missingItems);
        }
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull Map<Integer, InventorySlotVisual> var1, @NotNull List<MissingItem> var2) {

        Intrinsics.checkNotNullParameter(var1, "visuals");
        Intrinsics.checkNotNullParameter(var2, "missingItems");

        return null;
    }

    private InventoryAnalysis(
            ConstructorPrelude1 constructorPrelude,
            @NotNull Map<Integer, InventorySlotVisual> var1,
            @NotNull List<MissingItem> var2) {
        super();
        this.visuals = var1;
        this.missingItems = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ InventoryAnalysis copy$default(
            InventoryAnalysis inventoryAnalysis, Map map, List list, int n, Object object) {
        if ((n & 1) != 0) {
            map = inventoryAnalysis.visuals;
        }
        if ((n & 2) != 0) {
            list = inventoryAnalysis.missingItems;
        }
        return inventoryAnalysis.copy(map, list);
    }
}
