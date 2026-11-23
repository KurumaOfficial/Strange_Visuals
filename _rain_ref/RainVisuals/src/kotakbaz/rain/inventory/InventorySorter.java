package kotakbaz.rain.inventory;

import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.TridentItem;
import net.minecraft.registry.Registries;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.text.TextContent;
import net.minecraft.text.TranslatableTextContent;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public final class InventorySorter {
    @NotNull private static final Set<String> RESOURCES;
    @Nullable private static GenericContainerScreenHandler activeMenu;
    @NotNull private static final Set<String> REDSTONE_ITEMS;
    @NotNull private static final Set<String> MOB_DROPS;
    private static long nextClickAt;
    @NotNull private static final Set<String> NATURE_ITEMS;
    @NotNull public static final InventorySorter INSTANCE;
    private static final long CLICK_DELAY_MS = 90L;
    private static boolean clicking;
    @NotNull private static final Comparator<ItemStack> stackComparator;
    @NotNull private static final Set<String> RESOURCE_BLOCKS;
    @NotNull private static final ArrayDeque<InventorySorterClick> pendingClicks;
    private static boolean initialized;
    @NotNull private static final Set<String> FUNCTIONAL_ITEMS;
    private static boolean stopRequested;
    @NotNull private static final Set<String> COMBAT_SUPPLIES;

    private final boolean isRedstone(String var1) {
        return REDSTONE_ITEMS.contains(var1)
                || KotlinDefaults.contains$default(
                        (CharSequence) var1, (CharSequence) "piston", false, 2, null)
                || KotlinDefaults.contains$default(
                        (CharSequence) var1, (CharSequence) "observer", false, 2, null)
                || KotlinDefaults.contains$default(
                        (CharSequence) var1, (CharSequence) "sensor", false, 2, null)
                || KotlinDefaults.endsWith$default(var1, "_rail", false, 2, null);
    }

    private final boolean isCombatSupply(String var1) {
        return COMBAT_SUPPLIES.contains(var1)
                || KotlinDefaults.endsWith$default(var1, "_arrow", false, 2, null);
    }

    private final boolean isValid(GenericContainerScreenHandler var1, PlayerEntity var2) {
        return var2 != null
                && MinecraftAccess.getMc().interactionManager != null
                && MinecraftAccess.getMc().currentScreen instanceof HandledScreen
                && var2.currentScreenHandler == var1;
    }

    private final boolean isNature(String var1) {
        return NATURE_ITEMS.contains(var1)
                || KotlinDefaults.contains$default(
                        (CharSequence) var1, (CharSequence) "sapling", false, 2, null)
                || KotlinDefaults.contains$default(
                        (CharSequence) var1, (CharSequence) "propagule", false, 2, null)
                || KotlinDefaults.contains$default(
                        (CharSequence) var1, (CharSequence) "leaves", false, 2, null)
                || KotlinDefaults.contains$default(
                        (CharSequence) var1, (CharSequence) "seed", false, 2, null)
                || KotlinDefaults.contains$default(
                        (CharSequence) var1, (CharSequence) "flower", false, 2, null)
                || KotlinDefaults.contains$default(
                        (CharSequence) var1, (CharSequence) "tulip", false, 2, null)
                || KotlinDefaults.contains$default(
                        (CharSequence) var1, (CharSequence) "mushroom", false, 2, null)
                || KotlinDefaults.contains$default(
                        (CharSequence) var1, (CharSequence) "fungus", false, 2, null);
    }

    private final void tick() {
        if (activeMenu != null) {
            GenericContainerScreenHandler var1 = activeMenu;
            ClientPlayerEntity var2 = MinecraftAccess.getMc().player;
            if (!this.isValid(var1, (PlayerEntity) var2)) {
                this.stopImmediately();
            } else {
                long var3 = System.currentTimeMillis();
                if (var3 >= nextClickAt) {
                    if (pendingClicks.isEmpty()) {
                        if (!var1.getCursorStack().isEmpty()) {
                            InventorySorterClick var5 = this.recoveryClick(var1);
                            if (var5 == null) {
                                this.stopImmediately();
                                return;
                            }

                            pendingClicks.add(var5);
                        } else {
                            if (stopRequested) {
                                this.stopImmediately();
                                return;
                            }

                            Intrinsics.checkNotNull(var2);
                            List var10000 = this.nextMerge(var1, (PlayerEntity) var2);
                            if (var10000 == null) {
                                var10000 = this.nextSort(var1, (PlayerEntity) var2);
                            }

                            List var6 = var10000;
                            if (var6 == null) {
                                this.stopImmediately();
                                return;
                            }

                            pendingClicks.addAll((Collection) var6);
                        }
                    }

                    Intrinsics.checkNotNull(var2);
                    PlayerEntity var10002 = (PlayerEntity) var2;
                    Object var10003 = pendingClicks.removeFirst();
                    Intrinsics.checkNotNullExpressionValue(var10003, "removeFirst(...)");
                    this.performClick(var1, var10002, (InventorySorterClick) var10003);
                    nextClickAt = var3 + 90L;
                    if (pendingClicks.isEmpty()
                            && stopRequested
                            && var1.getCursorStack().isEmpty()) {
                        this.stopImmediately();
                    }
                }
            }
        }
    }

    private static final Comparable stackComparator$lambda$0$1(ItemStack var0) {
        Integer var10000 = (Integer) var0.get(DataComponentTypes.DAMAGE);
        return var10000 != null ? (Comparable) var10000 : (Comparable) 0;
    }

    private static final void initialize$lambda$1(
            ClientPlayNetworkHandler var0, PacketSender var1, MinecraftClient var2) {
        Intrinsics.checkNotNullParameter(var0, "<unused var>");
        Intrinsics.checkNotNullParameter(var1, "<unused var>");
        Intrinsics.checkNotNullParameter(var2, "<unused var>");
        INSTANCE.stopImmediately();
    }

    public final boolean isChestScreen(@NotNull Text var1) {
        Intrinsics.checkNotNullParameter(var1, "title");
        TextContent var3 = var1.getContent();
        TranslatableTextContent var10000 =
                var3 instanceof TranslatableTextContent ? (TranslatableTextContent) var3 : null;
        if ((var3 instanceof TranslatableTextContent ? (TranslatableTextContent) var3 : null)
                != null) {
            String var4 = var10000.getKey();
            if (var4 != null) {
                String var2 = var4;
                return Intrinsics.areEqual(var2, "container.chest")
                        || Intrinsics.areEqual(var2, "container.chestDouble");
            }
        }

        return false;
    }

    private final boolean isMobDrop(String var1) {
        return MOB_DROPS.contains(var1)
                || KotlinDefaults.endsWith$default(var1, "_spawn_egg", false, 2, null);
    }

    public final boolean isSorting() {
        return activeMenu != null;
    }

    private final InventorySorterClick pickup(int var1) {
        return new InventorySorterClick(var1, 0, SlotActionType.PICKUP);
    }

    private final boolean sameKind(ItemStack var1, ItemStack var2) {
        return !var1.isEmpty() && !var2.isEmpty()
                ? ItemStack.areItemsAndComponentsEqual(var1, var2)
                : var1.isEmpty() && var2.isEmpty();
    }

    private final boolean isFunctional(String var1) {
        return FUNCTIONAL_ITEMS.contains(var1)
                || KotlinDefaults.endsWith$default(var1, "_furnace", false, 2, null)
                || KotlinDefaults.endsWith$default(var1, "_anvil", false, 2, null);
    }

    private final boolean isResource(String var1) {
        return RESOURCES.contains(var1)
                || RESOURCE_BLOCKS.contains(var1)
                || KotlinDefaults.startsWith$default(var1, "raw_", false, 2, null)
                || KotlinDefaults.endsWith$default(var1, "_ore", false, 2, null)
                || KotlinDefaults.endsWith$default(var1, "_ingot", false, 2, null)
                || KotlinDefaults.endsWith$default(var1, "_nugget", false, 2, null);
    }

    private final void requestStop() {
        stopRequested = true;
        if (pendingClicks.isEmpty()) {
            boolean var1;
            label19:
            {
                if (activeMenu != null) {
                    ItemStack var10000 = activeMenu.getCursorStack();
                    if (var10000 != null) {
                        var1 = var10000.isEmpty();
                        break label19;
                    }
                }

                var1 = false;
            }

            if (var1) {
                this.stopImmediately();
            }
        }
    }

    private static final int stackComparator$lambda$0(ItemStack var0, ItemStack var1) {
        int var10000;
        if (var0.isEmpty() && var1.isEmpty()) {
            var10000 = 0;
        } else if (var0.isEmpty()) {
            var10000 = 1;
        } else if (var1.isEmpty()) {
            var10000 = -1;
        } else {
            Function1[] var2 =
                    new Function1[] {
                        new kotakbaz.rain.inventory.InventorySorterCategoryAdapter(INSTANCE),
                        new kotakbaz.rain.inventory.InventorySorterSubcategoryAdapter(INSTANCE),
                        new kotakbaz.rain.inventory.InventorySorterMaterialRankAdapter(INSTANCE),
                        (Function1<ItemStack, Comparable>)
                                InventorySorter::stackComparator$lambda$0$0,
                        (Function1<ItemStack, Comparable>)
                                InventorySorter::stackComparator$lambda$0$1,
                        new kotakbaz.rain.inventory.InventorySorterRegistryNameAdapter(INSTANCE),
                        (Function1<ItemStack, Comparable>)
                                InventorySorter::stackComparator$lambda$0$2
                    };
            var10000 = ComparisonsKt.compareValuesBy(var0, var1, var2);
        }

        return var10000;
    }

    private final boolean isStorage(String var1) {
        return Intrinsics.areEqual(var1, "barrel")
                || Intrinsics.areEqual(var1, "hopper")
                || Intrinsics.areEqual(var1, "bundle")
                || KotlinDefaults.contains$default(
                        (CharSequence) var1, (CharSequence) "chest", false, 2, null)
                || KotlinDefaults.contains$default(
                        (CharSequence) var1, (CharSequence) "shulker_box", false, 2, null);
    }

    private final int materialRank(ItemStack var1) {
        String var2 = this.registryPath(var1);
        return KotlinDefaults.contains$default(
                        (CharSequence) var2, (CharSequence) "netherite", false, 2, null)
                ? 0
                : (KotlinDefaults.contains$default(
                                (CharSequence) var2, (CharSequence) "diamond", false, 2, null)
                        ? 1
                        : (KotlinDefaults.contains$default(
                                        (CharSequence) var2, (CharSequence) "iron", false, 2, null)
                                ? 2
                                : (KotlinDefaults.contains$default(
                                                (CharSequence) var2,
                                                (CharSequence) "chainmail",
                                                false,
                                                2,
                                                null)
                                        ? 3
                                        : (KotlinDefaults.contains$default(
                                                        (CharSequence) var2,
                                                        (CharSequence) "gold",
                                                        false,
                                                        2,
                                                        null)
                                                ? 4
                                                : (KotlinDefaults.contains$default(
                                                                (CharSequence) var2,
                                                                (CharSequence) "stone",
                                                                false,
                                                                2,
                                                                null)
                                                        ? 5
                                                        : (KotlinDefaults.contains$default(
                                                                        (CharSequence) var2,
                                                                        (CharSequence) "copper",
                                                                        false,
                                                                        2,
                                                                        null)
                                                                ? 6
                                                                : (KotlinDefaults.contains$default(
                                                                                (CharSequence) var2,
                                                                                (CharSequence)
                                                                                        "wooden",
                                                                                false,
                                                                                2,
                                                                                null)
                                                                        ? 7
                                                                        : (KotlinDefaults
                                                                                        .contains$default(
                                                                                                (CharSequence)
                                                                                                        var2,
                                                                                                (CharSequence)
                                                                                                        "leather",
                                                                                                false,
                                                                                                2,
                                                                                                null)
                                                                                ? 8
                                                                                : 9))))))));
    }

    public final boolean shouldBlockInventoryClick() {
        return this.isSorting() && !clicking;
    }

    private final String registryName(ItemStack var1) {
        String var10000 = Registries.ITEM.getId(var1.getItem()).toString();
        Intrinsics.checkNotNullExpressionValue(var10000, "toString(...)");
        return var10000;
    }

    private final int category(ItemStack var1) {
        Item var10000 = var1.getItem();
        Intrinsics.checkNotNullExpressionValue(var10000, "getItem(...)");
        Item var2 = var10000;
        String var3 = this.registryPath(var1);
        return var1.get(DataComponentTypes.WEAPON) != null
                        || var1.get(DataComponentTypes.BLOCKS_ATTACKS) != null
                        || var1.get(DataComponentTypes.PIERCING_WEAPON) != null
                        || var1.get(DataComponentTypes.KINETIC_WEAPON) != null
                        || var2 instanceof BowItem
                        || var2 instanceof CrossbowItem
                        || var2 instanceof TridentItem
                ? 0
                : (var1.get(DataComponentTypes.EQUIPPABLE) != null
                        ? 1
                        : (var1.get(DataComponentTypes.TOOL) != null
                                ? 2
                                : (this.isCombatSupply(var3)
                                        ? 3
                                        : (var1.get(DataComponentTypes.POTION_CONTENTS) != null
                                                ? 4
                                                : (var1.get(DataComponentTypes.FOOD) != null
                                                                || var1.get(
                                                                                DataComponentTypes
                                                                                        .CONSUMABLE)
                                                                        != null
                                                        ? 5
                                                        : (this.isResource(var3)
                                                                ? 6
                                                                : (this.isRedstone(var3)
                                                                        ? 7
                                                                        : (var1.get(
                                                                                                        DataComponentTypes
                                                                                                                .CONTAINER)
                                                                                                == null
                                                                                        && var1.get(
                                                                                                        DataComponentTypes
                                                                                                                .BUNDLE_CONTENTS)
                                                                                                == null
                                                                                        && !this
                                                                                                .isStorage(
                                                                                                        var3)
                                                                                ? (this
                                                                                                .isFunctional(
                                                                                                        var3)
                                                                                        ? 9
                                                                                        : (this
                                                                                                        .isNature(
                                                                                                                var3)
                                                                                                ? 10
                                                                                                : (var2
                                                                                                                instanceof
                                                                                                                BlockItem
                                                                                                        ? 11
                                                                                                        : (this
                                                                                                                        .isMobDrop(
                                                                                                                                var3)
                                                                                                                ? 12
                                                                                                                : 13))))
                                                                                : 8))))))));
    }

    private static final Comparable stackComparator$lambda$0$0(ItemStack var0) {
        return var0.hasGlint() ? (Comparable) 0 : (Comparable) 1;
    }

    private final List<InventorySorterClick> nextSort(
            GenericContainerScreenHandler var1, PlayerEntity var2) {
        boolean var26;

        int var3 = this.containerSize(var1);
        Iterable var5 = (Iterable) RangesKt.until(0, var3);
        boolean var6 = false;
        Iterable var7 = var5;
        Collection var8 =
                (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10)));
        boolean var9 = false;
        Iterator var10 = var7.iterator();

        while (var10.hasNext()) {
            int var11 = ((IntIterator) var10).nextInt();
            int var12 = var11;
            Collection var15 = var8;
            boolean var13 = false;
            var15.add(var1.getSlot(var12).getStack().copy());
        }

        List var4 = CollectionsKt.sortedWith((Iterable & List) var8, stackComparator);

        for (int var16 = 0; var16 < var3; var16++) {
            ItemStack currentSlotStack = var1.getSlot(var16).getStack();
            Intrinsics.checkNotNullExpressionValue(currentSlotStack, "getItem(...)");
            ItemStack var17 = currentSlotStack;
            Integer var10000;
            if (!this.sameKind(var17, (ItemStack) var4.get(var16))) {
                Iterable var19 = (Iterable) RangesKt.until(var16 + 1, var3);
                boolean var20 = false;
                Iterator var21 = var19.iterator();

                while (true) {
                    if (!var21.hasNext()) {
                        var10000 = null;
                        break;
                    }

                    Object var22;
                    label39:
                    {
                        var22 = var21.next();
                        int var23 = ((Number) var22).intValue();
                        boolean var14 = false;
                        InventorySorter var24 = INSTANCE;
                        ItemStack var10001 = var1.getSlot(var23).getStack();
                        Intrinsics.checkNotNullExpressionValue(var10001, "getItem(...)");
                        if (var24.sameKind(var10001, (ItemStack) var4.get(var16))) {
                            InventorySorter var25 = INSTANCE;
                            var10001 = var1.getSlot(var23).getStack();
                            Intrinsics.checkNotNullExpressionValue(var10001, "getItem(...)");
                            if (!var25.sameKind(var10001, (ItemStack) var4.get(var23))) {
                                var26 = true;
                                break label39;
                            }
                        }

                        var26 = false;
                    }

                    if (var26) {
                        var10000 = (Integer) var22;
                        break;
                    }
                }

                var10000 = var10000;
                if (var10000 != null) {
                    int var18 = var10000;
                    return this.swapClicks(var1, var2, var16, var18);
                }
            }
        }

        return null;
    }

    public final void initialize() {
        if (!initialized) {
            initialized = true;
            ClientTickEvents.END_CLIENT_TICK.register(InventorySorter::initialize$lambda$0);
            ClientPlayConnectionEvents.JOIN.register(InventorySorter::initialize$lambda$1);
            ClientPlayConnectionEvents.DISCONNECT.register(InventorySorter::initialize$lambda$2);
        }
    }

    private final List<InventorySorterClick> swapClicks(
            GenericContainerScreenHandler var1, PlayerEntity var2, int var3, int var4) {
        Slot var10000 = var1.getSlot(var3);
        Intrinsics.checkNotNullExpressionValue(var10000, "getSlot(...)");
        Slot var5 = var10000;
        var10000 = var1.getSlot(var4);
        Intrinsics.checkNotNullExpressionValue(var10000, "getSlot(...)");
        Slot var6 = var10000;
        ItemStack var13 = var5.getStack();
        Intrinsics.checkNotNullExpressionValue(var13, "getItem(...)");
        ItemStack var7 = var13;
        ItemStack var14 = var6.getStack();
        Intrinsics.checkNotNullExpressionValue(var14, "getItem(...)");
        ItemStack var8 = var14;
        if (var7.isEmpty()) {
            if (var6.canTakeItems(var2) && var5.canInsert(var8)) {
                InventorySorterClick[] var11 =
                        new InventorySorterClick[] {this.pickup(var4), this.pickup(var3)};
                return CollectionsKt.listOf(var11);
            } else {
                return null;
            }
        } else if (var8.isEmpty()) {
            if (var5.canTakeItems(var2) && var6.canInsert(var7)) {
                InventorySorterClick[] var10 =
                        new InventorySorterClick[] {this.pickup(var3), this.pickup(var4)};
                return CollectionsKt.listOf(var10);
            } else {
                return null;
            }
        } else if (!var6.canTakeItems(var2) || !var5.canTakeItems(var2)) {
            return null;
        } else if (var5.canInsert(var8) && var6.canInsert(var7)) {
            InventorySorterClick[] var9 =
                    new InventorySorterClick[] {
                        this.pickup(var4), this.pickup(var3), this.pickup(var4)
                    };
            return CollectionsKt.listOf(var9);
        } else {
            return null;
        }
    }

    public final boolean isStopping() {
        return this.isSorting() && stopRequested;
    }

    private final String registryPath(ItemStack var1) {
        String var10000 = Registries.ITEM.getId(var1.getItem()).getPath();
        Intrinsics.checkNotNullExpressionValue(var10000, "getPath(...)");
        return var10000;
    }

    private static final Comparable stackComparator$lambda$0$2(ItemStack var0) {
        String var10000 = var0.getName().getString();
        Intrinsics.checkNotNullExpressionValue(var10000, "getString(...)");
        String var1 = var10000;
        Locale var2 = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
        var10000 = var1.toLowerCase(var2);
        Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
        return (Comparable) var10000;
    }

    public final void toggle(@NotNull GenericContainerScreenHandler var1) {
        Intrinsics.checkNotNullParameter(var1, "menu");
        if (activeMenu == var1) {
            this.requestStop();
        } else {
            this.start(var1);
        }
    }

    private final int subcategory(ItemStack var1) {
        String var2 = this.registryPath(var1);

        return switch (this.category(var1)) {
            case 0 ->
                    KotlinDefaults.endsWith$default(var2, "_sword", false, 2, null)
                            ? 0
                            : (!KotlinDefaults.endsWith$default(var2, "_axe", false, 2, null)
                                            && !Intrinsics.areEqual(var2, "mace")
                                    ? (Intrinsics.areEqual(var2, "trident")
                                            ? 2
                                            : (Intrinsics.areEqual(var2, "bow")
                                                    ? 3
                                                    : (Intrinsics.areEqual(var2, "crossbow")
                                                            ? 4
                                                            : (Intrinsics.areEqual(var2, "shield")
                                                                    ? 5
                                                                    : 6))))
                                    : 1);
            case 1 ->
                    !KotlinDefaults.endsWith$default(var2, "_helmet", false, 2, null)
                                    && !Intrinsics.areEqual(var2, "turtle_helmet")
                            ? (KotlinDefaults.endsWith$default(var2, "_chestplate", false, 2, null)
                                    ? 1
                                    : (KotlinDefaults.endsWith$default(
                                                    var2, "_leggings", false, 2, null)
                                            ? 2
                                            : (KotlinDefaults.endsWith$default(
                                                            var2, "_boots", false, 2, null)
                                                    ? 3
                                                    : (Intrinsics.areEqual(var2, "elytra")
                                                            ? 4
                                                            : 5))))
                            : 0;
            case 2 ->
                    KotlinDefaults.endsWith$default(var2, "_pickaxe", false, 2, null)
                            ? 0
                            : (KotlinDefaults.endsWith$default(var2, "_axe", false, 2, null)
                                    ? 1
                                    : (KotlinDefaults.endsWith$default(
                                                    var2, "_shovel", false, 2, null)
                                            ? 2
                                            : (KotlinDefaults.endsWith$default(
                                                            var2, "_hoe", false, 2, null)
                                                    ? 3
                                                    : (Intrinsics.areEqual(var2, "shears")
                                                            ? 4
                                                            : (Intrinsics.areEqual(
                                                                            var2, "fishing_rod")
                                                                    ? 5
                                                                    : (Intrinsics.areEqual(
                                                                                    var2,
                                                                                    "flint_and_steel")
                                                                            ? 6
                                                                            : (Intrinsics.areEqual(
                                                                                            var2,
                                                                                            "brush")
                                                                                    ? 7
                                                                                    : 8)))))));
            case 3 -> {
                label274:
                {
                    String var3 = var2;
                    switch (var3.hashCode()) {
                        case -1714618722:
                            if (var3.equals("tipped_arrow")) {
                                break label274;
                            }
                            break;
                        case -1606277878:
                            if (var3.equals("totem_of_undying")) {
                                yield 0;
                            }
                            break;
                        case -1361787956:
                            if (var3.equals("firework_rocket")) {
                                yield 7;
                            }
                            break;
                        case -749231089:
                            if (var3.equals("ender_pearl")) {
                                yield 4;
                            }
                            break;
                        case -3788636:
                            if (var3.equals("golden_apple")) {
                                yield 2;
                            }
                            break;
                        case 34789067:
                            if (var3.equals("wind_charge")) {
                                yield 5;
                            }
                            break;
                        case 93090825:
                            if (var3.equals("arrow")) {
                                break label274;
                            }
                            break;
                        case 675258059:
                            if (var3.equals("enchanted_golden_apple")) {
                                yield 1;
                            }
                            break;
                        case 1803855826:
                            if (var3.equals("end_crystal")) {
                                yield 3;
                            }
                            break;
                        case 2052608366:
                            if (var3.equals("spectral_arrow")) {
                                break label274;
                            }
                    }

                    yield 8;
                }

                yield 6;
            }
            case 4 -> {
                switch (var2.hashCode()) {
                    case -1714618722:
                        if (var2.equals("tipped_arrow")) {
                            yield 3;
                        }
                        break;
                    case -982431341:
                        if (var2.equals("potion")) {
                            yield 0;
                        }
                        break;
                    case 402451051:
                        if (var2.equals("splash_potion")) {
                            yield 1;
                        }
                        break;
                    case 2038150131:
                        if (var2.equals("lingering_potion")) {
                            yield 2;
                        }
                }

                yield 4;
            }
            default -> 0;
            case 6 ->
                    !KotlinDefaults.endsWith$default(var2, "_ore", false, 2, null)
                                    && !Intrinsics.areEqual(var2, "ancient_debris")
                            ? (KotlinDefaults.startsWith$default(var2, "raw_", false, 2, null)
                                    ? 1
                                    : (!KotlinDefaults.endsWith$default(
                                                            var2, "_ingot", false, 2, null)
                                                    && !Intrinsics.areEqual(var2, "netherite_scrap")
                                            ? (KotlinDefaults.endsWith$default(
                                                            var2, "_nugget", false, 2, null)
                                                    ? 3
                                                    : (KotlinDefaults.endsWith$default(
                                                                    var2, "_block", false, 2, null)
                                                            ? 4
                                                            : 5))
                                            : 2))
                            : 0;
            case 7 ->
                    Intrinsics.areEqual(var2, "redstone")
                            ? 0
                            : (Intrinsics.areEqual(var2, "redstone_torch")
                                    ? 1
                                    : (!Intrinsics.areEqual(var2, "repeater")
                                                    && !Intrinsics.areEqual(var2, "comparator")
                                            ? (KotlinDefaults.contains$default(
                                                            (CharSequence) var2,
                                                            (CharSequence) "piston",
                                                            false,
                                                            2,
                                                            null)
                                                    ? 3
                                                    : (!KotlinDefaults.contains$default(
                                                                            (CharSequence) var2,
                                                                            (CharSequence)
                                                                                    "observer",
                                                                            false,
                                                                            2,
                                                                            null)
                                                                    && !KotlinDefaults
                                                                            .contains$default(
                                                                                    (CharSequence)
                                                                                            var2,
                                                                                    (CharSequence)
                                                                                            "sensor",
                                                                                    false,
                                                                                    2,
                                                                                    null)
                                                            ? (KotlinDefaults.contains$default(
                                                                            (CharSequence) var2,
                                                                            (CharSequence) "rail",
                                                                            false,
                                                                            2,
                                                                            null)
                                                                    ? 5
                                                                    : 6)
                                                            : 4))
                                            : 2));
            case 8 ->
                    KotlinDefaults.contains$default(
                                    (CharSequence) var2,
                                    (CharSequence) "shulker_box",
                                    false,
                                    2,
                                    null)
                            ? 0
                            : (Intrinsics.areEqual(var2, "bundle")
                                    ? 1
                                    : (!KotlinDefaults.contains$default(
                                                            (CharSequence) var2,
                                                            (CharSequence) "chest",
                                                            false,
                                                            2,
                                                            null)
                                                    && !Intrinsics.areEqual(var2, "barrel")
                                            ? (Intrinsics.areEqual(var2, "hopper") ? 3 : 4)
                                            : 2));
            case 10 ->
                    KotlinDefaults.contains$default(
                                            (CharSequence) var2,
                                            (CharSequence) "sapling",
                                            false,
                                            2,
                                            null)
                                    || KotlinDefaults.contains$default(
                                            (CharSequence) var2,
                                            (CharSequence) "propagule",
                                            false,
                                            2,
                                            null)
                            ? 0
                            : (KotlinDefaults.contains$default(
                                            (CharSequence) var2,
                                            (CharSequence) "seed",
                                            false,
                                            2,
                                            null)
                                    ? 1
                                    : (KotlinDefaults.contains$default(
                                                            (CharSequence) var2,
                                                            (CharSequence) "flower",
                                                            false,
                                                            2,
                                                            null)
                                                    || KotlinDefaults.contains$default(
                                                            (CharSequence) var2,
                                                            (CharSequence) "tulip",
                                                            false,
                                                            2,
                                                            null)
                                                    || Intrinsics.areEqual(var2, "dandelion")
                                                    || Intrinsics.areEqual(var2, "poppy")
                                            ? 2
                                            : (KotlinDefaults.contains$default(
                                                            (CharSequence) var2,
                                                            (CharSequence) "leaves",
                                                            false,
                                                            2,
                                                            null)
                                                    ? 3
                                                    : (!KotlinDefaults.contains$default(
                                                                            (CharSequence) var2,
                                                                            (CharSequence)
                                                                                    "mushroom",
                                                                            false,
                                                                            2,
                                                                            null)
                                                                    && !KotlinDefaults
                                                                            .contains$default(
                                                                                    (CharSequence)
                                                                                            var2,
                                                                                    (CharSequence)
                                                                                            "fungus",
                                                                                    false,
                                                                                    2,
                                                                                    null)
                                                            ? 5
                                                            : 4))));
            case 11 ->
                    KotlinDefaults.endsWith$default(var2, "_log", false, 2, null)
                                    || KotlinDefaults.endsWith$default(
                                            var2, "_wood", false, 2, null)
                                    || KotlinDefaults.endsWith$default(
                                            var2, "_stem", false, 2, null)
                                    || KotlinDefaults.endsWith$default(
                                            var2, "_hyphae", false, 2, null)
                            ? 0
                            : (KotlinDefaults.endsWith$default(var2, "_planks", false, 2, null)
                                    ? 1
                                    : (KotlinDefaults.endsWith$default(
                                                    var2, "_slab", false, 2, null)
                                            ? 2
                                            : (KotlinDefaults.endsWith$default(
                                                            var2, "_stairs", false, 2, null)
                                                    ? 3
                                                    : (!KotlinDefaults.endsWith$default(
                                                                            var2, "_wall", false, 2,
                                                                            null)
                                                                    && !KotlinDefaults
                                                                            .endsWith$default(
                                                                                    var2, "_fence",
                                                                                    false, 2, null)
                                                            ? (KotlinDefaults.contains$default(
                                                                            (CharSequence) var2,
                                                                            (CharSequence) "glass",
                                                                            false,
                                                                            2,
                                                                            null)
                                                                    ? 5
                                                                    : (!KotlinDefaults
                                                                                            .contains$default(
                                                                                                    (CharSequence)
                                                                                                            var2,
                                                                                                    (CharSequence)
                                                                                                            "wool",
                                                                                                    false,
                                                                                                    2,
                                                                                                    null)
                                                                                    && !KotlinDefaults
                                                                                            .contains$default(
                                                                                                    (CharSequence)
                                                                                                            var2,
                                                                                                    (CharSequence)
                                                                                                            "carpet",
                                                                                                    false,
                                                                                                    2,
                                                                                                    null)
                                                                                    && !KotlinDefaults
                                                                                            .contains$default(
                                                                                                    (CharSequence)
                                                                                                            var2,
                                                                                                    (CharSequence)
                                                                                                            "concrete",
                                                                                                    false,
                                                                                                    2,
                                                                                                    null)
                                                                                    && !KotlinDefaults
                                                                                            .contains$default(
                                                                                                    (CharSequence)
                                                                                                            var2,
                                                                                                    (CharSequence)
                                                                                                            "terracotta",
                                                                                                    false,
                                                                                                    2,
                                                                                                    null)
                                                                            ? 7
                                                                            : 6))
                                                            : 4))));
        };
    }

    private static final void initialize$lambda$0(MinecraftClient var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        INSTANCE.tick();
    }

    private final void performClick(
            GenericContainerScreenHandler var1, PlayerEntity var2, InventorySorterClick var3) {
        clicking = true;

        try {
            ClientPlayerInteractionManager var10000 = MinecraftAccess.getMc().interactionManager;
            if (var10000 != null) {
                var10000.clickSlot(
                        var1.syncId, var3.getSlot(), var3.getButton(), var3.getType(), var2);
            }

            var1.sendContentUpdates();
        } finally {
            clicking = false;
        }
    }

    private final List<InventorySorterClick> nextMerge(
            GenericContainerScreenHandler var1, PlayerEntity var2) {
        int var3 = this.containerSize(var1);

        for (int var4 = 0; var4 < var3; var4++) {
            Slot var10000 = var1.getSlot(var4);
            Intrinsics.checkNotNullExpressionValue(var10000, "getSlot(...)");
            Slot var5 = var10000;
            ItemStack var13 = var5.getStack();
            Intrinsics.checkNotNullExpressionValue(var13, "getItem(...)");
            ItemStack var6 = var13;
            if (!var6.isEmpty() && var6.getCount() < var5.getMaxItemCount(var6)) {
                for (int var7 = var4 + 1; var7 < var3; var7++) {
                    var10000 = var1.getSlot(var7);
                    Intrinsics.checkNotNullExpressionValue(var10000, "getSlot(...)");
                    Slot var8 = var10000;
                    ItemStack var15 = var8.getStack();
                    Intrinsics.checkNotNullExpressionValue(var15, "getItem(...)");
                    ItemStack var9 = var15;
                    if (!var9.isEmpty()
                            && this.sameKind(var6, var9)
                            && var8.canTakeItems(var2)
                            && var5.canInsert(var9)) {
                        int var10 = var5.getMaxItemCount(var9);
                        InventorySorterClick[] var12 =
                                new InventorySorterClick[] {this.pickup(var7), this.pickup(var4)};
                        ArrayList var11 = CollectionsKt.arrayListOf(var12);
                        if (var6.getCount() + var9.getCount() > var10) {
                            ((Collection) var11).add(this.pickup(var7));
                        }

                        return (List<InventorySorterClick>) var11;
                    }
                }
            }
        }

        return null;
    }

    private final void start(GenericContainerScreenHandler var1) {
        ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
        if (var10000 != null) {
            ClientPlayerEntity var2 = var10000;
            if (MinecraftAccess.getMc().currentScreen instanceof HandledScreen
                    && MinecraftAccess.getMc().interactionManager != null) {
                if (var2.currentScreenHandler == var1 && var1.getCursorStack().isEmpty()) {
                    this.stopImmediately();
                    activeMenu = var1;
                    nextClickAt = 0L;
                }
            }
        }
    }

    private final void stopImmediately() {
        activeMenu = null;
        pendingClicks.clear();
        nextClickAt = 0L;
        stopRequested = false;
        clicking = false;
    }

    private static final void initialize$lambda$2(
            ClientPlayNetworkHandler var0, MinecraftClient var1) {
        Intrinsics.checkNotNullParameter(var0, "<unused var>");
        Intrinsics.checkNotNullParameter(var1, "<unused var>");
        INSTANCE.stopImmediately();
    }

    private final int containerSize(GenericContainerScreenHandler var1) {
        return var1.getRows() * 9;
    }

    private InventorySorter() {}

    private final InventorySorterClick recoveryClick(GenericContainerScreenHandler var1) {
        ItemStack cursorStack = var1.getCursorStack();
        Intrinsics.checkNotNullExpressionValue(cursorStack, "getCarried(...)");
        ItemStack var2 = cursorStack;
        Integer var10000;
        int var3 = this.containerSize(var1);
        Iterable var5 = (Iterable) RangesKt.until(0, var3);
        boolean var6 = false;
        Iterator var7 = var5.iterator();

        while (true) {
            if (!var7.hasNext()) {
                var10000 = null;
                break;
            }

            Object var8 = var7.next();
            int var9 = ((Number) var8).intValue();
            boolean var10 = false;
            Slot var20 = var1.getSlot(var9);
            Intrinsics.checkNotNullExpressionValue(var20, "getSlot(...)");
            Slot var11 = var20;
            InventorySorter var21 = INSTANCE;
            ItemStack var10001 = var11.getStack();
            Intrinsics.checkNotNullExpressionValue(var10001, "getItem(...)");
            if (var21.sameKind(var10001, var2)
                    && var11.getStack().getCount() < var11.getMaxItemCount(var2)
                    && var11.canInsert(var2)) {
                var10000 = (Integer) var8;
                break;
            }
        }

        Integer var4 = var10000;
        if (var4 != null) {
            return this.pickup(var4);
        }

        Iterable var14 = (Iterable) RangesKt.until(0, var3);
        boolean var15 = false;
        Iterator var16 = var14.iterator();

        while (true) {
            if (!var16.hasNext()) {
                var10000 = null;
                break;
            }

            Object var17 = var16.next();
            int var18 = ((Number) var17).intValue();
            boolean var19 = false;
            Slot var23 = var1.getSlot(var18);
            Intrinsics.checkNotNullExpressionValue(var23, "getSlot(...)");
            Slot var12 = var23;
            if (var12.getStack().isEmpty() && var12.canInsert(var2)) {
                var10000 = (Integer) var17;
                break;
            }
        }

        Integer var13 = var10000;
        return var13 != null ? this.pickup(var13) : null;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static final /* synthetic */ String access$registryName(
            InventorySorter inventorySorter, ItemStack itemStack) {
        return inventorySorter.registryName(itemStack);
    }

    public static final /* synthetic */ int access$materialRank(
            InventorySorter inventorySorter, ItemStack itemStack) {
        return inventorySorter.materialRank(itemStack);
    }

    public static final /* synthetic */ int access$subcategory(
            InventorySorter inventorySorter, ItemStack itemStack) {
        return inventorySorter.subcategory(itemStack);
    }

    public static final /* synthetic */ int access$category(
            InventorySorter inventorySorter, ItemStack itemStack) {
        return inventorySorter.category(itemStack);
    }

    static {
        String[] var0 =
                new String[] {
                    "totem_of_undying",
                    "enchanted_golden_apple",
                    "golden_apple",
                    "end_crystal",
                    "ender_pearl",
                    "wind_charge",
                    "arrow",
                    "spectral_arrow",
                    "tipped_arrow",
                    "firework_rocket"
                };
        INSTANCE = new InventorySorter();
        pendingClicks = new ArrayDeque();
        stackComparator = InventorySorter::stackComparator$lambda$0;
        COMBAT_SUPPLIES = SetsKt.setOf(var0);
        var0 =
                new String[] {
                    "coal",
                    "charcoal",
                    "diamond",
                    "emerald",
                    "lapis_lazuli",
                    "quartz",
                    "amethyst_shard",
                    "echo_shard",
                    "prismarine_shard",
                    "prismarine_crystals",
                    "netherite_scrap",
                    "ancient_debris",
                    "clay_ball",
                    "flint"
                };
        RESOURCES = SetsKt.setOf(var0);
        var0 =
                new String[] {
                    "coal_block",
                    "raw_copper_block",
                    "raw_iron_block",
                    "raw_gold_block",
                    "copper_block",
                    "iron_block",
                    "gold_block",
                    "diamond_block",
                    "emerald_block",
                    "lapis_block",
                    "netherite_block",
                    "amethyst_block"
                };
        RESOURCE_BLOCKS = SetsKt.setOf(var0);
        var0 =
                new String[] {
                    "redstone",
                    "redstone_torch",
                    "repeater",
                    "comparator",
                    "lever",
                    "target",
                    "daylight_detector",
                    "tripwire_hook",
                    "lightning_rod",
                    "crafter",
                    "dispenser",
                    "dropper",
                    "note_block"
                };
        REDSTONE_ITEMS = SetsKt.setOf(var0);
        var0 =
                new String[] {
                    "crafting_table",
                    "furnace",
                    "anvil",
                    "blast_furnace",
                    "smoker",
                    "stonecutter",
                    "cartography_table",
                    "fletching_table",
                    "smithing_table",
                    "grindstone",
                    "loom",
                    "enchanting_table",
                    "brewing_stand",
                    "cauldron",
                    "beacon",
                    "lodestone",
                    "respawn_anchor",
                    "end_portal_frame",
                    "jukebox"
                };
        FUNCTIONAL_ITEMS = SetsKt.setOf(var0);
        var0 =
                new String[] {
                    "grass_block",
                    "dirt",
                    "coarse_dirt",
                    "rooted_dirt",
                    "podzol",
                    "mycelium",
                    "mud",
                    "clay",
                    "sand",
                    "red_sand",
                    "gravel",
                    "moss_block",
                    "moss_carpet",
                    "vine",
                    "lily_pad",
                    "cactus",
                    "sugar_cane",
                    "bamboo",
                    "kelp"
                };
        NATURE_ITEMS = SetsKt.setOf(var0);
        var0 =
                new String[] {
                    "rotten_flesh",
                    "bone",
                    "spider_eye",
                    "string",
                    "gunpowder",
                    "slime_ball",
                    "magma_cream",
                    "blaze_rod",
                    "blaze_powder",
                    "ghast_tear",
                    "ender_eye",
                    "phantom_membrane",
                    "rabbit_hide",
                    "rabbit_foot",
                    "feather",
                    "leather",
                    "ink_sac",
                    "glow_ink_sac",
                    "scute",
                    "armadillo_scute",
                    "nautilus_shell",
                    "shulker_shell",
                    "nether_star"
                };
        MOB_DROPS = SetsKt.setOf(var0);
    }
}
