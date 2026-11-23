package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.client.RainClient;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.server.ServerFeaturePolicy;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.List;

public final class AutoResaleModule extends ClientModule {
    private static int firstScreenSyncId;
    private static final long STEP_DELAY_MS = 1000L;
    private static final long STEP_TIMEOUT_MS = 15000L;
    @NotNull private static AutoResaleModuleState state;
    @NotNull private static final List<String> storageKeywords;
    private static final long CLOSE_TIMEOUT_MS = 2000L;
    private static final long CYCLE_DELAY_MS = 60000L;
    @NotNull public static final AutoResaleModule INSTANCE;
    private static final int PLAYER_INVENTORY_SLOT_COUNT = 36;
    private static long stepStartedAt;
    private static long nextAuctionAt;

    private final Integer getBottomRowPenultimateSlot(ScreenHandler screenHandler) {
        Integer n = this.getContainerSlotCount(screenHandler);
        if (n == null) {
            return null;
        }
        int n2 = n;
        return n2 + -2;
    }

    static {
        INSTANCE = new AutoResaleModule();
        String[] stringArray = new String[2];
        stringArray[0] = "хранилище";
        stringArray[1] = "storage";
        storageKeywords = CollectionsKt.listOf(stringArray);
        ServerFeaturePolicy.moduleOnFuntime$default(
                ServerFeaturePolicy.INSTANCE, INSTANCE, null, 2, null);
        state = AutoResaleModuleState.WAITING_CYCLE;
        firstScreenSyncId = -1;
    }

    private final void abortActiveCycle(long l) {
        state = AutoResaleModuleState.WAITING_CYCLE;
        nextAuctionAt = l;
        stepStartedAt = 0L;
        firstScreenSyncId = -1;
    }

    private AutoResaleModule() {
        super(
                "AutoResale",
                ModuleCategories.getPLAYER(),
                "Автоматически перевыставляет предметы",
                "AutoReissueModule");
    }

    private final Integer getContainerSlotCount(ScreenHandler screenHandler) {
        int n = screenHandler.slots.size() - 36;
        if (n <= 0 || n % 9 != 0) {
            return null;
        }
        return n;
    }

    @Override
    public void onDisable() {
        this.resetCycle(System.currentTimeMillis());
    }

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent playerUpdateEvent) {
        Intrinsics.checkNotNullParameter(playerUpdateEvent, "event");
        ClientPlayerEntity clientPlayerEntity = MinecraftAccess.getMc().player;
        if (clientPlayerEntity == null) {
            return;
        }
        ClientPlayerEntity clientPlayerEntity2 = clientPlayerEntity;
        if (MinecraftAccess.getMc().world == null) {
            return;
        }
        ClientPlayNetworkHandler clientPlayNetworkHandler =
                MinecraftAccess.getMc().getNetworkHandler();
        if (clientPlayNetworkHandler == null) {
            return;
        }
        ClientPlayNetworkHandler clientPlayNetworkHandler2 = clientPlayNetworkHandler;
        ClientPlayerInteractionManager clientPlayerInteractionManager =
                MinecraftAccess.getMc().interactionManager;
        if (clientPlayerInteractionManager == null) {
            return;
        }
        ClientPlayerInteractionManager clientPlayerInteractionManager2 =
                clientPlayerInteractionManager;
        long l = System.currentTimeMillis();
        if (!clientPlayerEntity2.isAlive() || clientPlayerEntity2.isSpectator()) {
            this.resetCycle(l);
            return;
        }
        if (PvpExitGuard.INSTANCE.isCombatTagged()) {
            if (state != AutoResaleModuleState.WAITING_CYCLE) {
                this.abortActiveCycle(l);
            }
            return;
        }
        switch (AutoResaleModuleSwitchTable.$EnumSwitchMapping$0[state.ordinal()]) {
            case 1:
                {
                    if (l < nextAuctionAt) {
                        return;
                    }
                    if (this.hasOpenGui()) {
                        return;
                    }
                    clientPlayNetworkHandler2.sendChatCommand("ah");
                    state = AutoResaleModuleState.WAITING_STORAGE_SCREEN;
                    stepStartedAt = l;
                    firstScreenSyncId = -1;
                    break;
                }
            case 2:
                {
                    if (l - stepStartedAt > 15000L) {
                        this.resetCycle(l);
                        return;
                    }
                    if (!(MinecraftAccess.getMc().currentScreen instanceof HandledScreen)) {
                        return;
                    }
                    ScreenHandler screenHandler = clientPlayerEntity2.currentScreenHandler;
                    if (screenHandler == null) {
                        return;
                    }
                    ScreenHandler screenHandler2 = screenHandler;
                    if (firstScreenSyncId == -1) {
                        firstScreenSyncId = screenHandler2.syncId;
                    }
                    if (l - stepStartedAt < 1000L) {
                        return;
                    }
                    Integer n = this.resolveStorageSlot(screenHandler2);
                    if (n == null) {
                        return;
                    }
                    int n2 = n;
                    clientPlayerInteractionManager2.clickSlot(
                            screenHandler2.syncId,
                            n2,
                            0,
                            SlotActionType.PICKUP,
                            clientPlayerEntity2);
                    state = AutoResaleModuleState.WAITING_CONFIRM_SCREEN;
                    stepStartedAt = l;
                    break;
                }
            case 3:
                {
                    if (l - stepStartedAt > 15000L) {
                        this.resetCycle(l);
                        return;
                    }
                    if (!(MinecraftAccess.getMc().currentScreen instanceof HandledScreen)) {
                        return;
                    }
                    ScreenHandler screenHandler = clientPlayerEntity2.currentScreenHandler;
                    if (screenHandler == null) {
                        return;
                    }
                    ScreenHandler screenHandler3 = screenHandler;
                    if (screenHandler3.syncId == firstScreenSyncId) {
                        return;
                    }
                    if (l - stepStartedAt < 1000L) {
                        return;
                    }
                    Integer n = this.resolveConfirmSlot(screenHandler3);
                    if (n == null) {
                        return;
                    }
                    int n3 = n;
                    clientPlayerInteractionManager2.clickSlot(
                            screenHandler3.syncId,
                            n3,
                            0,
                            SlotActionType.PICKUP,
                            clientPlayerEntity2);
                    state = AutoResaleModuleState.WAITING_CLOSE;
                    stepStartedAt = l;
                    break;
                }
            case 4:
                {
                    if (MinecraftAccess.getMc().currentScreen instanceof HandledScreen) {
                        Screen screen = MinecraftAccess.getMc().currentScreen;
                        if (screen != null) {
                            screen.close();
                        }
                        clientPlayerEntity2.closeHandledScreen();
                        MinecraftAccess.getMc().setScreen(null);
                    }
                    if (l - stepStartedAt <= 2000L) break;
                    this.resetCycle(l);
                    break;
                }
            default:
                {
                    throw new NoWhenBranchMatchedException();
                }
        }
    }

    private final void resetCycle(long l) {
        state = AutoResaleModuleState.WAITING_CYCLE;
        nextAuctionAt = l + 60000L;
        stepStartedAt = 0L;
        firstScreenSyncId = -1;
    }

    private final Integer resolveConfirmSlot(ScreenHandler screenHandler) {
        Integer n = this.getBottomRowPenultimateSlot(screenHandler);
        if (n == null) {
            return null;
        }
        int n2 = n;
        if (!(0 <= n2 ? n2 < ((Collection) screenHandler.slots).size() : false)) {
            return null;
        }
        Slot slot = screenHandler.slots.get(n2);
        Intrinsics.checkNotNullExpressionValue(slot, "get(...)");
        if (EntityUtils.getStack(slot).isEmpty()) {
            return null;
        }
        return n2;
    }

    private final boolean hasOpenGui() {
        return RainClient.INSTANCE.getCustomScreen() != null
                || MinecraftAccess.getMc().currentScreen != null;
    }

    @Override
    public void onEnable() {
        state = AutoResaleModuleState.WAITING_CYCLE;
        nextAuctionAt = 0L;
        stepStartedAt = 0L;
        firstScreenSyncId = -1;
    }

    private final Integer resolveStorageSlot(ScreenHandler var1) {
        Integer count = this.getContainerSlotCount(var1);
        if (count == null) return null;
        for (int i = 0; i < count && i < var1.slots.size(); i++) {
            ItemStack stack = var1.slots.get(i).getStack();
            if (stack.isEmpty()) continue;
            String text = stack.getName().getString().toLowerCase(java.util.Locale.ROOT);
            for (String keyword : storageKeywords)
                if (text.contains(keyword.toLowerCase(java.util.Locale.ROOT))) return i;
        }
        return null;
    }

    private final Integer getBottomRowSecondSlot(ScreenHandler screenHandler) {
        Integer n = this.getContainerSlotCount(screenHandler);
        if (n == null) {
            return null;
        }
        int n2 = n;
        return n2 - 8;
    }

    public static /* synthetic */ String lamda$resolveStorageSlot$1_4fbdc20() {
        return "get(...)";
    }

    public static /* synthetic */ String lamda$resolveStorageSlot$2_13a0f230() {
        return "getString(...)";
    }

    public static /* synthetic */ String lamda$resolveStorageSlot$3_5ddd3150() {
        return "ROOT";
    }

    public static /* synthetic */ String lamda$resolveStorageSlot$4_7b255b15() {
        return "toLowerCase(...)";
    }
}
