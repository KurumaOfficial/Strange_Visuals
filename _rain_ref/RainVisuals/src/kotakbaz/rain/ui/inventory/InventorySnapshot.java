package kotakbaz.rain.ui.inventory;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class InventorySnapshot {
    @NotNull private final List<ItemStack> armor;
    @NotNull private static final IntRange HOTBAR_SLOTS;
    @NotNull private final ItemStack offhand;
    @NotNull private static final IntRange ARMOR_SLOTS;
    @NotNull private static final IntRange STORAGE_SLOTS;
    public static final int OFFHAND_SLOT = 45;
    @NotNull private static final IntRange INVENTORY_SLOTS;
    @NotNull private final List<ItemStack> inventory;
    @NotNull private static final IntRange MANAGED_SLOTS;
    @NotNull public static final InventorySnapshotCompanion Companion;
    @NotNull private final List<ItemStack> hotbar;

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof InventorySnapshot)) {
            return false;
        }
        InventorySnapshot inventorySnapshot = (InventorySnapshot) object;
        if (!Intrinsics.areEqual(this.armor, inventorySnapshot.armor)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.offhand, inventorySnapshot.offhand)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.inventory, inventorySnapshot.inventory)) {
            return false;
        }
        return Intrinsics.areEqual(this.hotbar, inventorySnapshot.hotbar);
    }

    public static /* synthetic */ InventorySnapshot copy$default(
            InventorySnapshot inventorySnapshot,
            List list,
            ItemStack itemStack,
            List list2,
            List list3,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            list = inventorySnapshot.armor;
        }
        if ((n & 2) != 0) {
            itemStack = inventorySnapshot.offhand;
        }
        if ((n & 4) != 0) {
            list2 = inventorySnapshot.inventory;
        }
        if ((n & 8) != 0) {
            list3 = inventorySnapshot.hotbar;
        }
        return inventorySnapshot.copy(list, itemStack, list2, list3);
    }

    public static final /* synthetic */ IntRange access$getHOTBAR_SLOTS$cp() {
        return HOTBAR_SLOTS;
    }

    @NotNull
    public final ItemStack expectedAt(int n) {
        ItemStack itemStack;
        int n2 = n;
        IntRange intRange = ARMOR_SLOTS;
        int n3 = intRange.getFirst();
        boolean bl = n2 <= intRange.getLast() ? n3 <= n2 : false;
        if (bl) {
            itemStack = this.armor.get(n - ARMOR_SLOTS.getFirst());
        } else {
            intRange = INVENTORY_SLOTS;
            n3 = intRange.getFirst();
            boolean bl2 = n2 <= intRange.getLast() ? n3 <= n2 : false;
            if (bl2) {
                itemStack = this.inventory.get(n - INVENTORY_SLOTS.getFirst());
            } else {
                intRange = HOTBAR_SLOTS;
                n3 = intRange.getFirst();
                boolean bl3 = n2 <= intRange.getLast() ? n3 <= n2 : false;
                if (bl3) {
                    itemStack = this.hotbar.get(n - HOTBAR_SLOTS.getFirst());
                } else if (n2 == 45) {
                    itemStack = this.offhand;
                } else {
                    ItemStack itemStack2 = ItemStack.EMPTY;
                    itemStack = itemStack2;
                    Intrinsics.checkNotNullExpressionValue(itemStack2, "EMPTY");
                }
            }
        }
        return itemStack;
    }

    public static final /* synthetic */ IntRange access$getARMOR_SLOTS$cp() {
        return ARMOR_SLOTS;
    }

    @NotNull
    public final List<ItemStack> getArmor() {
        return this.armor;
    }

    public InventorySnapshot(
            @NotNull List<ItemStack> list,
            @NotNull ItemStack itemStack,
            @NotNull List<ItemStack> list2,
            @NotNull List<ItemStack> list3) {
        this(prepareConstructor1(list, itemStack, list2, list3), list, itemStack, list2, list3);
    }

    public int hashCode() {
        int n = ((Object) this.armor).hashCode();
        n = n * 31 + this.offhand.hashCode();
        n = n * 31 + ((Object) this.inventory).hashCode();
        n = n * 31 + ((Object) this.hotbar).hashCode();
        return n;
    }

    @NotNull
    public final InventorySnapshot deepCopy() {
        Collection<ItemStack> collection;
        Collection<ItemStack> collection2;
        boolean bl;
        Collection collection3;
        ItemStack itemStack;
        Iterable iterable = this.armor;
        boolean bl2 = false;
        Iterable iterable2 = iterable;
        Collection collection4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        boolean bl3 = false;
        for (Object t : iterable2) {
            itemStack = (ItemStack) t;
            collection3 = collection4;
            bl = false;
            ItemStack itemStack2 = itemStack.copy();
            Intrinsics.checkNotNullExpressionValue(itemStack2, "copy(...)");
            collection3.add(itemStack2);
        }
        List list = (List) collection4;
        ItemStack itemStack3 = this.offhand.copy();
        Intrinsics.checkNotNullExpressionValue(itemStack3, "copy(...)");
        iterable = this.inventory;
        ItemStack itemStack4 = itemStack3;
        collection3 = list;
        bl2 = false;
        iterable2 = iterable;
        collection4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        bl3 = false;
        for (Object t : iterable2) {
            itemStack = (ItemStack) t;
            collection2 = collection4;
            bl = false;
            ItemStack itemStack5 = itemStack.copy();
            Intrinsics.checkNotNullExpressionValue(itemStack5, "copy(...)");
            collection2.add(itemStack5);
        }
        collection2 = (List) collection4;
        iterable = this.hotbar;
        bl2 = false;
        iterable2 = iterable;
        collection4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
        bl3 = false;
        for (Object t : iterable2) {
            itemStack = (ItemStack) t;
            collection = collection4;
            bl = false;
            ItemStack itemStack6 = itemStack.copy();
            Intrinsics.checkNotNullExpressionValue(itemStack6, "copy(...)");
            collection.add(itemStack6);
        }
        Collection<ItemStack> collection5 = collection = (List) collection4;
        Collection<ItemStack> collection6 = collection2;
        ItemStack itemStack7 = itemStack4;
        Collection collection7 = collection3;
        return new InventorySnapshot(
                (List<ItemStack>) collection7,
                itemStack7,
                (List<ItemStack>) collection6,
                (List<ItemStack>) collection5);
    }

    @NotNull
    public final List<ItemStack> getInventory() {
        return this.inventory;
    }

    public static final /* synthetic */ IntRange access$getINVENTORY_SLOTS$cp() {
        return INVENTORY_SLOTS;
    }

    @NotNull
    public final List<ItemStack> component3() {
        return this.inventory;
    }

    @NotNull
    public final List<ItemStack> component1() {
        return this.armor;
    }

    public static final /* synthetic */ IntRange access$getSTORAGE_SLOTS$cp() {
        return STORAGE_SLOTS;
    }

    static {
        Companion = new InventorySnapshotCompanion(null);
        ARMOR_SLOTS = new IntRange(5, 8);
        INVENTORY_SLOTS = new IntRange(9, 35);
        HOTBAR_SLOTS = new IntRange(36, 44);
        MANAGED_SLOTS = new IntRange(ARMOR_SLOTS.getFirst(), 45);
        STORAGE_SLOTS = new IntRange(INVENTORY_SLOTS.getFirst(), HOTBAR_SLOTS.getLast());
    }

    @NotNull
    public final ItemStack component2() {
        return this.offhand;
    }

    @NotNull
    public final ItemStack getOffhand() {
        return this.offhand;
    }

    @NotNull
    public String toString() {
        return "InventorySnapshot(armor="
                + this.armor
                + ", offhand="
                + this.offhand
                + ", inventory="
                + this.inventory
                + ", hotbar="
                + this.hotbar
                + ")";
    }

    @NotNull
    public final InventorySnapshot copy(
            @NotNull List<ItemStack> list,
            @NotNull ItemStack itemStack,
            @NotNull List<ItemStack> list2,
            @NotNull List<ItemStack> list3) {
        Intrinsics.checkNotNullParameter(list, "armor");
        Intrinsics.checkNotNullParameter(itemStack, "offhand");
        Intrinsics.checkNotNullParameter(list2, "inventory");
        Intrinsics.checkNotNullParameter(list3, "hotbar");
        return new InventorySnapshot(list, itemStack, list2, list3);
    }

    public static final /* synthetic */ IntRange access$getMANAGED_SLOTS$cp() {
        return MANAGED_SLOTS;
    }

    @NotNull
    public final List<ItemStack> component4() {
        return this.hotbar;
    }

    @NotNull
    public final List<ItemStack> getHotbar() {
        return this.hotbar;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull List<ItemStack> list,
            @NotNull ItemStack itemStack,
            @NotNull List<ItemStack> list2,
            @NotNull List<ItemStack> list3) {

        Intrinsics.checkNotNullParameter(list, "armor");
        Intrinsics.checkNotNullParameter(itemStack, "offhand");
        Intrinsics.checkNotNullParameter(list2, "inventory");
        Intrinsics.checkNotNullParameter(list3, "hotbar");

        return null;
    }

    private InventorySnapshot(
            ConstructorPrelude1 constructorPrelude,
            @NotNull List<ItemStack> list,
            @NotNull ItemStack itemStack,
            @NotNull List<ItemStack> list2,
            @NotNull List<ItemStack> list3) {
        super();
        this.armor = list;
        this.offhand = itemStack;
        this.inventory = list2;
        this.hotbar = list3;
    }
}
