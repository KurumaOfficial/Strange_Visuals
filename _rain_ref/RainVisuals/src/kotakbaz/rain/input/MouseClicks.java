package kotakbaz.rain.input;

import kotakbaz.rain.inventory.ItemIdentity;
import kotakbaz.rain.ui.inventory.InventorySnapshot;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.sequences.SequencesKt;

import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.PlayerScreenHandler;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Iterator;

public final class MouseClicks {
    private static boolean running;
    private static boolean clicking;
    @NotNull public static final MouseClicks INSTANCE;
    private static final long STEP_DELAY_MS = 120L;
    @NotNull private static final IntRange swapSlots;
    private static long nextStepAt;

    private static final boolean nextMove$lambda$0(
            InventorySnapshot var0, ScreenHandler var1, PlayerEntity var2, int var3) {
        return INSTANCE.canFill(var3, var0, var1, var2);
    }

    public final boolean getBlocksInput() {
        return running && !clicking;
    }

    public final void toggle(@Nullable InventorySnapshot var1) {
        if (running) {
            this.stop();
        } else {
            this.start(var1);
        }
    }

    private final boolean matches(ItemStack var1, ItemStack var2) {
        return ItemIdentity.INSTANCE.matches(var1, var2);
    }

    public final void stop() {
        running = false;
        nextStepAt = 0L;
        clicking = false;
    }

    private static final MouseClicksMove nextMove$lambda$1(
            InventorySnapshot var0, ScreenHandler var1, PlayerEntity var2, int var3) {
        ItemStack var4 = var0.expectedAt(var3);
        return (MouseClicksMove)
                SequencesKt.firstOrNull(
                        SequencesKt.mapNotNull(
                                SequencesKt.filter(
                                        CollectionsKt.asSequence(
                                                (Iterable)
                                                        InventorySnapshot.Companion
                                                                .getMANAGED_SLOTS()),
                                        rain$inventorySourceFilter(var3, var4, var0, var1, var2)),
                                rain$inventorySourceMap(var1, var3)));
    }

    private final MouseClicksMove nextMove(
            InventorySnapshot var1, ScreenHandler var2, PlayerEntity var3) {
        return (MouseClicksMove)
                SequencesKt.firstOrNull(
                        SequencesKt.mapNotNull(
                                SequencesKt.filter(
                                        CollectionsKt.asSequence(
                                                (Iterable)
                                                        InventorySnapshot.Companion
                                                                .getMANAGED_SLOTS()),
                                        rain$inventoryFilter(var1, var2, var3)),
                                rain$inventoryMap(var1, var2, var3)));
    }

    public final boolean getRunning() {
        return running;
    }

    private final boolean canMove(
            int var1,
            ItemStack var2,
            InventorySnapshot var3,
            ScreenHandler var4,
            PlayerEntity var5) {
        Slot var10000 = var4.getSlot(var1);
        Intrinsics.checkNotNullExpressionValue(var10000, "getSlot(...)");
        Slot var6 = var10000;
        if (var6.canTakeItems(var5)) {
            ItemStack var10001 = var6.getStack();
            Intrinsics.checkNotNullExpressionValue(var10001, "getItem(...)");
            if (this.matches(var10001, var2)) {
                var10001 = var6.getStack();
                Intrinsics.checkNotNullExpressionValue(var10001, "getItem(...)");
                if (!this.matches(var10001, var3.expectedAt(var1))) {
                    return true;
                }
            }
        }

        return false;
    }

    private final boolean step(InventorySnapshot var1, ScreenHandler var2, PlayerEntity var3) {
        MouseClicksMove var10000 = this.nextMove(var1, var2, var3);
        if (var10000 == null) {
            return false;
        }

        MouseClicksMove var4 = var10000;
        clicking = true;

        try {
            Iterable var5 = (Iterable) var4.getClicks();
            boolean var6 = false;

            for (Object var8 : var5) {
                MouseClicksClick var9 = (MouseClicksClick) var8;
                boolean var10 = false;
                ClientPlayerInteractionManager var13 = MinecraftAccess.getMc().interactionManager;
                if (var13 != null) {
                    var13.clickSlot(
                            var2.syncId, var9.getSlot(), var9.getButton(), var9.getType(), var3);
                }
            }

            var2.sendContentUpdates();
        } finally {
            clicking = false;
        }

        if (var2.getCursorStack().isEmpty()) {
            ItemStack var10001 = var2.getSlot(var4.getTarget()).getStack();
            Intrinsics.checkNotNullExpressionValue(var10001, "getItem(...)");
            if (this.matches(var10001, var1.expectedAt(var4.getTarget()))) {
                return true;
            }
        }

        return false;
    }

    private final MouseClicksClick pickup(int var1) {
        return new MouseClicksClick(var1, 0, SlotActionType.PICKUP);
    }

    private static final boolean nextMove$lambda$1$0(
            int var0,
            ItemStack var1,
            InventorySnapshot var2,
            ScreenHandler var3,
            PlayerEntity var4,
            int var5) {
        return var5 != var0 && INSTANCE.canMove(var5, var1, var2, var3, var4);
    }

    private final MouseClicksMove plan(ScreenHandler var1, int var2, int var3) {
        boolean var40;
        boolean var42;

        Slot slotResult = var1.getSlot(var2);
        Intrinsics.checkNotNullExpressionValue(slotResult, "getSlot(...)");
        Slot var4 = slotResult;
        slotResult = var1.getSlot(var3);
        Intrinsics.checkNotNullExpressionValue(slotResult, "getSlot(...)");
        Slot var5 = slotResult;
        Integer var10000;
        if (var5.getStack().isEmpty()) {
            MouseClicksClick[] var19 =
                    new MouseClicksClick[] {this.pickup(var2), this.pickup(var3)};
            return new MouseClicksMove(var3, CollectionsKt.listOf(var19));
        }

        Integer var6 = this.swapButton(var2);
        if (var6 != null) {
            int var25 = ((Number) var6).intValue();
            boolean var30 = false;
            return new MouseClicksMove(var3, CollectionsKt.listOf(INSTANCE.swap(var3, var25)));
        }

        var6 = this.swapButton(var3);
        if (var6 != null) {
            Integer var8 = var6;
            int var9 = ((Number) var8).intValue();
            boolean var10 = false;
            Integer var7 = var4.canInsert(var5.getStack()) ? var8 : null;
            if (var7 != null) {
                var9 = ((Number) var7).intValue();
                var10 = false;
                return new MouseClicksMove(var3, CollectionsKt.listOf(INSTANCE.swap(var2, var9)));
            }
        }

        Iterable var20 = (Iterable) swapSlots;
        int var22 = 0;
        Iterator var26 = var20.iterator();

        while (true) {
            if (!var26.hasNext()) {
                var10000 = null;
                break;
            }

            Object var31;
            label83:
            {
                var31 = var26.next();
                int var11 = ((Number) var31).intValue();
                boolean var12 = false;
                if (var11 != var2 && var11 != var3) {
                    MouseClicks var39 = INSTANCE;
                    ItemStack var10003 = var5.getStack();
                    Intrinsics.checkNotNullExpressionValue(var10003, "getItem(...)");
                    if (var39.canPivot(var1, var2, var10003, var11)) {
                        var40 = true;
                        break label83;
                    }
                }

                var40 = false;
            }

            if (var40) {
                var10000 = (Integer) var31;
                break;
            }
        }

        var6 = var10000;
        if (var6 != null) {
            var22 = ((Number) var6).intValue();
            boolean var28 = false;
            var10000 = INSTANCE.swapButton(var22);
            Intrinsics.checkNotNull(var10000);
            int var33 = var10000;
            MouseClicksClick[] var36 =
                    new MouseClicksClick[] {
                        INSTANCE.swap(var2, var33),
                        INSTANCE.swap(var3, var33),
                        INSTANCE.swap(var2, var33)
                    };
            return new MouseClicksMove(var3, CollectionsKt.listOf(var36));
        }

        Iterable var23 = (Iterable) InventorySnapshot.Companion.getSTORAGE_SLOTS();
        boolean var27 = false;
        Iterator var32 = var23.iterator();

        while (true) {
            if (!var32.hasNext()) {
                var10000 = null;
                break;
            }

            Object var35;
            label69:
            {
                var35 = var32.next();
                int var37 = ((Number) var35).intValue();
                boolean var13 = false;
                if (var37 != var2 && var37 != var3) {
                    Slot var14 = var1.getSlot(var37);
                    boolean var15 = false;
                    if (var14.getStack().isEmpty() && var14.canInsert(var5.getStack())) {
                        var42 = true;
                        break label69;
                    }
                }

                var42 = false;
            }

            if (var42) {
                var10000 = (Integer) var35;
                break;
            }
        }

        var10000 = var10000;
        if (var10000 != null) {
            int var18 = var10000;
            MouseClicksClick[] var21 =
                    new MouseClicksClick[] {
                        this.pickup(var3), this.pickup(var18), this.pickup(var2), this.pickup(var3)
                    };
            return new MouseClicksMove(var3, CollectionsKt.listOf(var21));
        } else {
            return null;
        }
    }

    private final boolean canPivot(ScreenHandler var1, int var2, ItemStack var3, int var4) {
        IntRange var5 = InventorySnapshot.Companion.getARMOR_SLOTS();
        int var6 = var5.getFirst();
        return (var2 <= var5.getLast() ? var6 > var2 : true)
                || var1.getSlot(var4).getStack().isEmpty() && var1.getSlot(var2).canInsert(var3);
    }

    private final MouseClicksClick swap(int var1, int var2) {
        return new MouseClicksClick(var1, var2, SlotActionType.SWAP);
    }

    public final void start(@Nullable InventorySnapshot var1) {
        ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
        if (var10000 != null) {
            ClientPlayerEntity var2 = var10000;
            if (var1 != null
                    && MinecraftAccess.getMc().currentScreen instanceof InventoryScreen
                    && MinecraftAccess.getMc().interactionManager != null) {
                if (var2.playerScreenHandler.getCursorStack().isEmpty()) {
                    running = true;
                    nextStepAt = 0L;
                }
            }
        }
    }

    private static final MouseClicksMove nextMove$lambda$1$1(
            ScreenHandler var0, int var1, int var2) {
        return INSTANCE.plan(var0, var2, var1);
    }

    // Compile adapters: RestoreInventoryLiteCallbacks_v1 restores the original factories.
    private static final kotlin.jvm.functions.Function1<Integer, Boolean> rain$inventoryFilter(
            InventorySnapshot layout, ScreenHandler handler, PlayerEntity player) {
        return slot -> nextMove$lambda$0(layout, handler, player, slot);
    }

    private static final kotlin.jvm.functions.Function1<Integer, MouseClicksMove> rain$inventoryMap(
            InventorySnapshot layout, ScreenHandler handler, PlayerEntity player) {
        return slot -> nextMove$lambda$1(layout, handler, player, slot);
    }

    private static final kotlin.jvm.functions.Function1<Integer, Boolean>
            rain$inventorySourceFilter(
                    int target,
                    ItemStack expected,
                    InventorySnapshot layout,
                    ScreenHandler handler,
                    PlayerEntity player) {
        return slot -> nextMove$lambda$1$0(target, expected, layout, handler, player, slot);
    }

    private static final kotlin.jvm.functions.Function1<Integer, MouseClicksMove>
            rain$inventorySourceMap(ScreenHandler handler, int target) {
        return slot -> nextMove$lambda$1$1(handler, target, slot);
    }

    private MouseClicks() {}

    private final boolean canFill(
            int var1, InventorySnapshot var2, ScreenHandler var3, PlayerEntity var4) {
        ItemStack var5 = var2.expectedAt(var1);
        Slot var10000 = var3.getSlot(var1);
        Intrinsics.checkNotNullExpressionValue(var10000, "getSlot(...)");
        Slot var6 = var10000;
        if (!var5.isEmpty()) {
            ItemStack var10001 = var6.getStack();
            Intrinsics.checkNotNullExpressionValue(var10001, "getItem(...)");
            if (!this.matches(var10001, var5)
                    && var6.canInsert(var5)
                    && (var6.getStack().isEmpty() || var6.canTakeItems(var4))) {
                return true;
            }
        }

        return false;
    }

    public final void tick(@Nullable InventorySnapshot var1) {
        if (running) {
            ClientPlayerEntity var2 = MinecraftAccess.getMc().player;
            if (var2 != null
                    && var1 != null
                    && MinecraftAccess.getMc().currentScreen instanceof InventoryScreen
                    && MinecraftAccess.getMc().interactionManager != null) {
                PlayerScreenHandler var10000 = var2.playerScreenHandler;
                Intrinsics.checkNotNullExpressionValue(var2.playerScreenHandler, "inventoryMenu");
                PlayerScreenHandler var3 = var10000;
                long var4 = System.currentTimeMillis();
                if (var3.getCursorStack().isEmpty()
                        && (var4 < nextStepAt
                                || this.step(var1, (ScreenHandler) var3, (PlayerEntity) var2))) {
                    if (var4 >= nextStepAt) {
                        nextStepAt = var4 + 120L;
                    }
                } else {
                    this.stop();
                }
            } else {
                this.stop();
            }
        }
    }

    private final Integer swapButton(int var1) {
        int var2 = var1;
        IntRange var3 = InventorySnapshot.Companion.getHOTBAR_SLOTS();
        int var4 = var3.getFirst();
        return (var2 <= var3.getLast() ? var4 <= var2 : false)
                ? var1 - InventorySnapshot.Companion.getHOTBAR_SLOTS().getFirst()
                : (var2 == 45 ? 40 : null);
    }

    static {
        INSTANCE = new MouseClicks();
        swapSlots = new IntRange(InventorySnapshot.Companion.getHOTBAR_SLOTS().getFirst(), 45);
    }
}
