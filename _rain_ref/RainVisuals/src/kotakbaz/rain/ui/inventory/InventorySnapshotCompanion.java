package kotakbaz.rain.ui.inventory;

import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public final class InventorySnapshotCompanion {
    @NotNull
    public final IntRange getSTORAGE_SLOTS() {
        return InventorySnapshot.access$getSTORAGE_SLOTS$cp();
    }

    private InventorySnapshotCompanion() {}

    @NotNull
    public final InventorySnapshot capture(@NotNull PlayerEntity var1) {
        Intrinsics.checkNotNullParameter(var1, "player");
        ItemStack[] var2 =
                new ItemStack[] {
                    var1.getEquippedStack(EquipmentSlot.HEAD).copy(),
                    var1.getEquippedStack(EquipmentSlot.CHEST).copy(),
                    var1.getEquippedStack(EquipmentSlot.LEGS).copy(),
                    var1.getEquippedStack(EquipmentSlot.FEET).copy()
                };
        List var10000 = CollectionsKt.listOf(var2);
        ItemStack var10001 = var1.getEquippedStack(EquipmentSlot.OFFHAND).copy();
        Intrinsics.checkNotNullExpressionValue(var10001, "copy(...)");
        Iterable var19 = (Iterable) (new IntRange(9, 35));
        ItemStack var12 = var10001;
        List var11 = var10000;
        boolean var3 = false;
        Iterable var4 = var19;
        Collection var5 =
                (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var19, 10)));
        boolean var6 = false;
        Iterator var7 = var4.iterator();

        while (var7.hasNext()) {
            int var8 = ((IntIterator) var7).nextInt();
            int var9 = var8;
            Collection var13 = var5;
            boolean var10 = false;
            ItemStack var34 = var1.getInventory().getStack(var9).copy();
            Intrinsics.checkNotNullExpressionValue(var34, "copy(...)");
            var13.add(var34);
        }

        List var31 = (List) var5;
        Iterable var20 = (Iterable) (new IntRange(0, 8));
        var31 = var31;
        var12 = var12;
        var11 = var11;
        var3 = false;
        var4 = var20;
        var5 = (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var20, 10)));
        var6 = false;
        var7 = var4.iterator();

        while (var7.hasNext()) {
            int var26 = ((IntIterator) var7).nextInt();
            int var27 = var26;
            Collection var14 = var5;
            boolean var28 = false;
            ItemStack var35 = var1.getInventory().getStack(var27).copy();
            Intrinsics.checkNotNullExpressionValue(var35, "copy(...)");
            var14.add(var35);
        }

        List var33 = (List) var5;
        List var15 = var33;
        List var16 = var31;
        ItemStack var17 = var12;
        List var18 = var11;
        return new InventorySnapshot(var18, var17, var16, var15);
    }

    @NotNull
    public final IntRange getHOTBAR_SLOTS() {
        return InventorySnapshot.access$getHOTBAR_SLOTS$cp();
    }

    @NotNull
    public final IntRange getINVENTORY_SLOTS() {
        return InventorySnapshot.access$getINVENTORY_SLOTS$cp();
    }

    @NotNull
    public final IntRange getMANAGED_SLOTS() {
        return InventorySnapshot.access$getMANAGED_SLOTS$cp();
    }

    @NotNull
    public final IntRange getARMOR_SLOTS() {
        return InventorySnapshot.access$getARMOR_SLOTS$cp();
    }

    // Restored omitted declarations from the independently decompiled class.
    public /* synthetic */ InventorySnapshotCompanion(
            DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
