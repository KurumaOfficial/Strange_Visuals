package kotakbaz.rain.inventory;

import kotakbaz.rain.client.RainClient;
import kotakbaz.rain.input.MouseClicks;
import kotakbaz.rain.ui.inventory.InventoryManagerScreen;
import kotakbaz.rain.ui.inventory.InventorySnapshot;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.screen.ScreenHandler;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;

public final class InventoryLayoutManager {
    private static final int AUCTION_CLOSE_CONFIRM_TICKS = 2;
    private static boolean initialized;
    @NotNull private static InventoryLayoutManagerAuctionReturnState auctionReturnState;
    @NotNull private static InventoryAnalysis analysis;
    @Nullable private static InventorySnapshot snapshot;
    @NotNull public static final InventoryLayoutManager INSTANCE;
    private static int auctionClosedTicks;
    @NotNull private static final HashSet<Long> ghostPositions;
    private static int auctionTransitionTicks;
    private static final int AUCTION_OPEN_TIMEOUT_TICKS = 100;

    private final long positionKey(int var1, int var2) {
        return (long) var1 << 32 ^ var2 & 4294967295L;
    }

    @NotNull
    public final String slotName(int var1) {
        return InventoryItemCounter.INSTANCE.slotName(var1);
    }

    public final boolean isSorting() {
        return MouseClicks.INSTANCE.getRunning();
    }

    public final void unload() {
        MouseClicks.INSTANCE.stop();
        snapshot = null;
        this.clearFrame();
        InventoryManagerScreen.INSTANCE.clearLoadedSelection();
        this.clearAuctionReturn();
    }

    public final boolean hasLoadedInventory() {
        return snapshot != null;
    }

    private final void tickOpenAuction(MinecraftClient var1) {
        Screen var2 = var1.currentScreen;
        if (var2 instanceof InventoryScreen) {
            this.clearAuctionReturn();
        } else if (var2 instanceof HandledScreen) {
            auctionClosedTicks = 0;
        } else if (var2 == null) {
            int var3 = auctionClosedTicks++;
            if (auctionClosedTicks < 2) {
                return;
            }

            if (var1.player == null) {
                InventoryLayoutManager var4 = this;
                boolean var5 = false;
                var4.clearAuctionReturn();
                return;
            }

            ClientPlayerEntity var6 = var1.player;
            this.clearAuctionReturn();
            var1.setScreen((Screen) (new InventoryScreen((PlayerEntity) var6)));
        } else {
            this.clearAuctionReturn();
        }
    }

    private InventoryLayoutManager() {}

    private static final void initialize$lambda$1(
            ClientPlayNetworkHandler var0, PacketSender var1, MinecraftClient var2) {
        Intrinsics.checkNotNullParameter(var0, "<unused var>");
        Intrinsics.checkNotNullParameter(var1, "<unused var>");
        Intrinsics.checkNotNullParameter(var2, "<unused var>");
        INSTANCE.unload();
    }

    @Nullable
    public final InventorySlotVisual visualAt(int var1) {
        return (InventorySlotVisual) analysis.getVisuals().get(var1);
    }

    private final void clearAuctionReturn() {
        auctionReturnState = InventoryLayoutManagerAuctionReturnState.IDLE;
        auctionTransitionTicks = 0;
        auctionClosedTicks = 0;
    }

    public final void beginInventoryFrame(@NotNull ScreenHandler var1) {
        InventoryAnalysis var10000;
        label11:
        {
            Intrinsics.checkNotNullParameter(var1, "menu");
            ghostPositions.clear();
            if (snapshot != null) {
                InventorySnapshot var2 = snapshot;
                boolean var3 = false;
                var10000 = InventoryItemCounter.INSTANCE.analyze(var2, var1);
                if (var10000 != null) {
                    break label11;
                }
            }

            var10000 = new InventoryAnalysis(MapsKt.emptyMap(), CollectionsKt.emptyList());
        }

        analysis = var10000;
    }

    public final boolean isGhostPosition(int var1, int var2) {
        return MinecraftAccess.getMc().currentScreen instanceof InventoryScreen
                && RainClient.INSTANCE.getCustomScreen() == null
                && ghostPositions.contains(this.positionKey(var1, var2));
    }

    private static final void initialize$lambda$2(
            ClientPlayNetworkHandler var0, MinecraftClient var1) {
        Intrinsics.checkNotNullParameter(var0, "<unused var>");
        Intrinsics.checkNotNullParameter(var1, "<unused var>");
        INSTANCE.unload();
    }

    private static final void initialize$lambda$0(MinecraftClient var0) {
        Intrinsics.checkNotNullParameter(var0, "client");
        MouseClicks.INSTANCE.tick(snapshot);
        INSTANCE.tickAuctionReturn(var0);
    }

    public final void toggleSorting() {
        MouseClicks.INSTANCE.toggle(snapshot);
    }

    private final void tickAuctionReturn(MinecraftClient var1) {
        if (auctionReturnState != InventoryLayoutManagerAuctionReturnState.IDLE) {
            if (var1.player != null && var1.getNetworkHandler() != null) {
                switch (auctionReturnState) {
                    case IDLE:
                        break;
                    case WAITING_FOR_AUCTION:
                        this.tickWaitingForAuction(var1);
                        break;
                    case AUCTION_OPEN:
                        this.tickOpenAuction(var1);
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            } else {
                this.clearAuctionReturn();
            }
        }
    }

    private final void clearFrame() {
        ghostPositions.clear();
        analysis = new InventoryAnalysis(MapsKt.emptyMap(), CollectionsKt.emptyList());
    }

    private final void tickWaitingForAuction(MinecraftClient var1) {
        Screen var2 = var1.currentScreen;
        if (var2 instanceof InventoryScreen || var2 == null) {
            int var3 = auctionTransitionTicks++;
            if (auctionTransitionTicks >= 100) {
                this.clearAuctionReturn();
            }
        } else if (var2 instanceof HandledScreen) {
            auctionReturnState = InventoryLayoutManagerAuctionReturnState.AUCTION_OPEN;
            auctionClosedTicks = 0;
        } else {
            this.clearAuctionReturn();
        }
    }

    public final boolean shouldBlockInventoryClick() {
        return MouseClicks.INSTANCE.getBlocksInput();
    }

    public final void initialize() {
        if (!initialized) {
            initialized = true;
            ClientTickEvents.END_CLIENT_TICK.register(InventoryLayoutManager::initialize$lambda$0);
            ClientPlayConnectionEvents.JOIN.register(InventoryLayoutManager::initialize$lambda$1);
            ClientPlayConnectionEvents.DISCONNECT.register(
                    InventoryLayoutManager::initialize$lambda$2);
        }
    }

    public final void stopSorting() {
        MouseClicks.INSTANCE.stop();
    }

    public final void markGhost(int var1, int var2) {
        ((Collection) ghostPositions).add(this.positionKey(var1, var2));
    }

    public final void expectInventoryReturnFromAuction() {
        auctionReturnState = InventoryLayoutManagerAuctionReturnState.WAITING_FOR_AUCTION;
        auctionTransitionTicks = 0;
        auctionClosedTicks = 0;
    }

    public final void load(@NotNull InventorySnapshot var1) {
        Intrinsics.checkNotNullParameter(var1, "value");
        MouseClicks.INSTANCE.stop();
        snapshot = var1.deepCopy();
    }

    @NotNull
    public final List<MissingItem> missingItems() {
        return analysis.getMissingItems();
    }

    static {
        INSTANCE = new InventoryLayoutManager();
        ghostPositions = new HashSet();
        analysis = new InventoryAnalysis(MapsKt.emptyMap(), CollectionsKt.emptyList());
        auctionReturnState = InventoryLayoutManagerAuctionReturnState.IDLE;
    }
}
