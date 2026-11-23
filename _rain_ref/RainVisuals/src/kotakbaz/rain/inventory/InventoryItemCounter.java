package kotakbaz.rain.inventory;

import kotakbaz.rain.ui.inventory.InventorySnapshot;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class InventoryItemCounter {
    @NotNull public static final InventoryItemCounter INSTANCE;
    @NotNull private static final String[] ARMOR_NAMES;

    private final List<MissingItem> missingItems(InventorySnapshot var1, ScreenHandler var2) {
        List var3 = (List) (new ArrayList());
        Iterable var4 = (Iterable) InventorySnapshot.Companion.getMANAGED_SLOTS();
        boolean var5 = false;
        Iterator var6 = var4.iterator();

        while (var6.hasNext()) {
            int var7 = ((IntIterator) var6).nextInt();
            int var8 = var7;
            boolean var9 = false;
            ItemStack var10 = var1.expectedAt(var8);
            if (!var10.isEmpty()) {
                INSTANCE.add(var3, var10);
            }
        }

        var4 = (Iterable) InventorySnapshot.Companion.getMANAGED_SLOTS();
        var5 = false;
        var6 = var4.iterator();

        while (var6.hasNext()) {
            int var27 = ((IntIterator) var6).nextInt();
            int var30 = var27;
            boolean var33 = false;
            ItemStack stackValue = var2.getSlot(var30).getStack();
            Intrinsics.checkNotNullExpressionValue(stackValue, "getItem(...)");
            ItemStack var36 = stackValue;
            if (!var36.isEmpty()) {
                Iterable var11 = (Iterable) var3;
                boolean var12 = false;
                Iterator var13 = var11.iterator();
                InventoryItemCounterItemTotal var10000;
                while (true) {
                    if (var13.hasNext()) {
                        Object var14 = var13.next();
                        InventoryItemCounterItemTotal var15 = (InventoryItemCounterItemTotal) var14;
                        boolean var16 = false;
                        if (!INSTANCE.matches(var15.getStack(), var36)) {
                            continue;
                        }

                        var10000 = (InventoryItemCounterItemTotal) var14;
                        break;
                    }

                    var10000 = null;
                    break;
                }

                var10000 = var10000;
                if (var10000 != null) {
                    var10000.setPresent(true);
                }
            }
        }

        var4 = (Iterable) var3;
        var5 = false;
        Iterable var25 = var4;
        Collection var28 = (Collection) (new ArrayList());
        boolean var31 = false;

        for (Object var37 : var25) {
            InventoryItemCounterItemTotal var39 = (InventoryItemCounterItemTotal) var37;
            boolean var41 = false;
            if (!var39.getPresent()) {
                var28.add(var37);
            }
        }

        var4 = (Iterable & List) var28;
        var5 = false;
        Iterable var26 = var4;
        var28 = (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var4, 10)));
        var31 = false;

        for (Object var38 : var26) {
            InventoryItemCounterItemTotal var40 = (InventoryItemCounterItemTotal) var38;
            Collection var17 = var28;
            boolean var42 = false;
            ItemStack var10002 = var40.getStack().copyWithCount(1);
            Intrinsics.checkNotNullExpressionValue(var10002, "copyWithCount(...)");
            var17.add(new MissingItem(var10002, var40.getCount()));
        }

        return (List<MissingItem>) var28;
    }

    private final InventorySlotState stateOf(ItemStack var1, ItemStack var2) {
        return this.matches(var1, var2)
                ? InventorySlotState.CORRECT
                : (var1.isEmpty() && !var2.isEmpty()
                        ? InventorySlotState.MISSING
                        : (!var1.isEmpty() && !var2.isEmpty()
                                ? InventorySlotState.CONFLICT
                                : (!var1.isEmpty() ? InventorySlotState.MISPLACED : null)));
    }

    private final boolean matches(ItemStack var1, ItemStack var2) {
        return ItemIdentity.INSTANCE.matches(var1, var2);
    }

    private final Map<Integer, Integer> destinations(InventorySnapshot var1, ScreenHandler var2) {
        int var32;

        Iterable var4 = (Iterable) InventorySnapshot.Companion.getMANAGED_SLOTS();
        var var5 = (Collection & List) (new ArrayList());
        boolean var6 = false;

        for (Object var8 : var4) {
            boolean var30;
            label54:
            {
                int var9 = ((Number) var8).intValue();
                boolean var10 = false;
                ItemStack var11 = var1.expectedAt(var9);
                if (!var11.isEmpty()) {
                    InventoryItemCounter var10000 = INSTANCE;
                    ItemStack var10001 = var2.getSlot(var9).getStack();
                    Intrinsics.checkNotNullExpressionValue(var10001, "getItem(...)");
                    if (!var10000.matches(var10001, var11)) {
                        var30 = true;
                        break label54;
                    }
                }

                var30 = false;
            }

            if (var30) {
                var5.add(var8);
            }
        }

        List var3 = (List) var5;
        Map var22 = MapsKt.createMapBuilder();
        Map var23 = var22;
        var6 = false;
        Iterable var25 = (Iterable) InventorySnapshot.Companion.getMANAGED_SLOTS();
        boolean var26 = false;
        Iterator var27 = var25.iterator();

        while (var27.hasNext()) {
            int var28 = ((IntIterator) var27).nextInt();
            int var29 = var28;
            boolean var12 = false;
            ItemStack var31 = var2.getSlot(var29).getStack();
            Intrinsics.checkNotNullExpressionValue(var31, "getItem(...)");
            ItemStack var13 = var31;
            if (!var13.isEmpty() && !INSTANCE.matches(var13, var1.expectedAt(var29))) {
                List var14 = var3;
                boolean var15 = false;
                int var16 = 0;
                Iterator var17 = var14.iterator();

                while (true) {
                    if (!var17.hasNext()) {
                        var32 = -1;
                        break;
                    }

                    Object var18 = var17.next();
                    int var19 = ((Number) var18).intValue();
                    boolean var20 = false;
                    if (INSTANCE.matches(var13, var1.expectedAt(var19))) {
                        var32 = var16;
                        break;
                    }

                    var16++;
                }

                int var21 = var32;
                if (var21 >= 0) {
                    var23.put(var29, var3.remove(var21));
                }
            }
        }

        return MapsKt.build(var22);
    }

    @NotNull
    public final String slotName(int var1) {
        int var2 = var1;
        IntRange var3 = InventorySnapshot.Companion.getARMOR_SLOTS();
        int var4 = var3.getFirst();
        String var10000;
        if (var2 <= var3.getLast() ? var4 <= var2 : false) {
            var10000 = ARMOR_NAMES[var1 - InventorySnapshot.Companion.getARMOR_SLOTS().getFirst()];
        } else {
            var3 = InventorySnapshot.Companion.getHOTBAR_SLOTS();
            var4 = var3.getFirst();
            if (var2 <= var3.getLast() ? var4 <= var2 : false) {
                var10000 = var1 - InventorySnapshot.Companion.getHOTBAR_SLOTS().getFirst() + 1 + "";
            } else {
                var3 = InventorySnapshot.Companion.getINVENTORY_SLOTS();
                var4 = var3.getFirst();
                if (var2 <= var3.getLast() ? var4 <= var2 : false) {
                    int var7 = var1 - InventorySnapshot.Companion.getINVENTORY_SLOTS().getFirst();
                    var10000 = "" + (var7 / 9 + 1) + (var7 % 9 + 1);
                } else {
                    var10000 = var2 == 45 ? "Вторая рука" : "Неизвестный слот";
                }
            }
        }

        return var10000;
    }

    private InventoryItemCounter() {}

    private final void add(List<InventoryItemCounterItemTotal> var1, ItemStack var2) {
        Iterable var4 = (Iterable) var1;
        boolean var5 = false;
        Iterator var6 = var4.iterator();

        Object var10000;
        while (true) {
            if (var6.hasNext()) {
                Object var7 = var6.next();
                InventoryItemCounterItemTotal var8 = (InventoryItemCounterItemTotal) var7;
                boolean var9 = false;
                if (!INSTANCE.matches(var8.getStack(), var2)) {
                    continue;
                }

                var10000 = var7;
                break;
            }

            var10000 = null;
            break;
        }

        InventoryItemCounterItemTotal var3 = (InventoryItemCounterItemTotal) var10000;
        if (var3 != null) {
            InventoryItemCounterItemTotal var10 = var3;
            boolean var11 = false;
            var10.setCount(var10.getCount() + var2.getCount());
        } else {
            var1.add(new InventoryItemCounterItemTotal(var2, var2.getCount(), false, 4, null));
        }
    }

    @NotNull
    public final InventoryAnalysis analyze(
            @NotNull InventorySnapshot var1, @NotNull ScreenHandler var2) {
        Intrinsics.checkNotNullParameter(var1, "snapshot");
        Intrinsics.checkNotNullParameter(var2, "menu");
        Map var3 = this.destinations(var1, var2);
        Iterable var5 = (Iterable) InventorySnapshot.Companion.getMANAGED_SLOTS();
        boolean var6 = false;
        Iterable var7 = var5;
        Collection var8 = (Collection) (new ArrayList());
        boolean var9 = false;
        Iterable var10 = var7;
        boolean var11 = false;
        Iterator var12 = var10.iterator();

        while (var12.hasNext()) {
            int var13 = ((IntIterator) var12).nextInt();
            int var14 = var13;
            boolean var15 = false;
            int var16 = var14;
            boolean var17 = false;
            ItemStack var10000 = var2.getSlot(var16).getStack();
            Intrinsics.checkNotNullExpressionValue(var10000, "getItem(...)");
            ItemStack var18 = var10000;
            ItemStack var19 = var1.expectedAt(var16);
            InventorySlotState var23 = INSTANCE.stateOf(var18, var19);
            Pair var24;
            if (var23 == null) {
                var24 = null;
            } else {
                InventorySlotState var20 = var23;
                var24 =
                        TuplesKt.to(
                                var16,
                                new InventorySlotVisual(
                                        var20,
                                        var19,
                                        (Integer) var3.get(var16),
                                        var3.values().contains(var16)));
            }

            if (var24 != null) {
                Pair var21 = var24;
                boolean var22 = false;
                var8.add(var21);
            }
        }

        Map var4 = MapsKt.toMap((Iterable & List) var8);
        return new InventoryAnalysis(var4, this.missingItems(var1, var2));
    }

    static {
        String[] var0 = new String[] {"Шлем", "Нагрудник", "Поножи", "Ботинки"};
        INSTANCE = new InventoryItemCounter();
        ARMOR_NAMES = var0;
    }
}
