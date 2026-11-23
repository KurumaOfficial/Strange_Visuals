package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.client.RainClient;
import kotakbaz.rain.command.CommandManager;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.KeyEvent;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.server.ServerFeaturePolicy;
import kotakbaz.rain.setting.ModeSetting;
import kotakbaz.rain.setting.impl.BindSetting;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class ItemSwapModule extends ClientModule {
    @NotNull private static final ModeSetting firstItem;
    private static final long STEP_DELAY_MS = 80L;
    @NotNull private static ItemSwapModuleState state;
    private static boolean wasPressed;
    private static final int OFFHAND_SWAP_BUTTON = 40;
    private static boolean movementStopped;
    @NotNull private static final ModeSetting secondItem;
    private static boolean restoreMouseGrab;
    private static long nextActionAt;
    private static int targetHandlerSlot;
    @NotNull public static final ItemSwapModule INSTANCE;
    @NotNull private static final BindSetting swapKey;

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent var1) {
        if (state == ItemSwapModuleState.IDLE) return;
        var client = MinecraftAccess.getMc();
        if (client.player == null
                || client.interactionManager == null
                || client.currentScreen != null
                || !client.player.isAlive()) {
            this.resetProgress(true);
            return;
        }
        long now = System.currentTimeMillis();
        this.stopMovement();
        if (now < nextActionAt) return;
        switch (state) {
            case STOPPING_MOVEMENT -> state = ItemSwapModuleState.WAITING_BEFORE_SWAP;
            case WAITING_BEFORE_SWAP, SWAPPING -> {
                if (targetHandlerSlot < 0
                        || targetHandlerSlot >= client.player.currentScreenHandler.slots.size()) {
                    this.resetProgress(true);
                    return;
                }
                client.interactionManager.clickSlot(
                        client.player.currentScreenHandler.syncId,
                        targetHandlerSlot,
                        OFFHAND_SWAP_BUTTON,
                        net.minecraft.screen.slot.SlotActionType.SWAP,
                        client.player);
                state = ItemSwapModuleState.FINISHING;
            }
            case FINISHING -> this.resetProgress(false);
            default -> this.resetProgress(true);
        }
        nextActionAt = now + STEP_DELAY_MS;
    }

    @Subscribe
    public final void onKey(@NotNull KeyEvent var1) {
        Integer key = var1.get(KeyEvent.Companion.getBUTTON());
        if (key == null) return;
        boolean mouse = Boolean.TRUE.equals(var1.get(KeyEvent.Companion.getMOUSE()));
        if ((mouse ? key + 400 : key) != swapKey.getValue()) return;
        if (Boolean.TRUE.equals(var1.get(KeyEvent.Companion.getRELEASE()))) {
            wasPressed = false;
            return;
        }
        if (wasPressed) return;
        wasPressed = true;
        var client = MinecraftAccess.getMc();
        if (state != ItemSwapModuleState.IDLE
                || client.player == null
                || client.interactionManager == null
                || client.currentScreen != null
                || RainClient.INSTANCE.getCustomScreen() != null) return;
        ItemSwapModuleSwapItem current = this.currentOffhandType(client.player.getOffHandStack());
        ItemSwapModuleSwapItem wanted = this.targetTypeFor(current);
        Integer slot = this.findInventorySlot(wanted);
        Integer handlerSlot = slot == null ? null : this.toHandlerSlot(slot);
        if (handlerSlot == null) {
            CommandManager.INSTANCE.sendClientMessage("Предмет для свапа не найден");
            return;
        }
        targetHandlerSlot = handlerSlot;
        restoreMouseGrab = client.mouse.isCursorLocked();
        if (restoreMouseGrab) client.mouse.unlockCursor();
        this.stopMovement();
        state = ItemSwapModuleState.STOPPING_MOVEMENT;
        nextActionAt = System.currentTimeMillis() + STEP_DELAY_MS;
    }

    private final void stopMovement() {
        ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
        if (var10000 != null) {
            ClientPlayerEntity var1 = var10000;
            GameOptions var3 = MinecraftAccess.getMc().options;
            Intrinsics.checkNotNullExpressionValue(var3, "options");
            GameOptions var2 = var3;
            var2.forwardKey.setPressed(false);
            var2.backKey.setPressed(false);
            var2.leftKey.setPressed(false);
            var2.rightKey.setPressed(false);
            var2.jumpKey.setPressed(false);
            var2.sprintKey.setPressed(false);
            var1.setSprinting(false);
            movementStopped = true;
        }
    }

    private final Integer findInventorySlot(ItemSwapModuleSwapItem var1) {
        ClientPlayerEntity var10000 = MinecraftAccess.getMc().player;
        if (var10000 == null) {
            return null;
        }

        ClientPlayerEntity var2 = var10000;

        for (int var3 = 0; var3 < 36; var3++) {
            ItemStack var10001 = var2.getInventory().getStack(var3);
            Intrinsics.checkNotNullExpressionValue(var10001, "getItem(...)");
            if (var1.matches(var10001)) {
                return var3;
            }
        }

        return null;
    }

    private ItemSwapModule() {
        super("ItemSwap", ModuleCategories.getPLAYER(), "Быстрый свап предметов", "ItemSwapModule");
    }

    private final void resetProgress(boolean var1) {
        state = ItemSwapModuleState.IDLE;
        nextActionAt = 0L;
        targetHandlerSlot = -1;
        if (movementStopped) {
            KeyBinding.updatePressedStates();
            movementStopped = false;
        }

        this.restoreMouseIfNeeded();
        restoreMouseGrab = false;
        if (var1) {
            wasPressed = false;
        }
    }

    private final void restoreMouseIfNeeded() {
        if (restoreMouseGrab
                && !MinecraftAccess.getMc().mouse.isCursorLocked()
                && MinecraftAccess.getMc().currentScreen == null
                && RainClient.INSTANCE.getCustomScreen() == null
                && MinecraftAccess.getMc().world != null
                && MinecraftAccess.getMc().getNetworkHandler() != null) {
            MinecraftAccess.getMc().mouse.lockCursor();
        }
    }

    public void onEnable() {
        this.resetProgress(true);
    }

    public void onDisable() {
        this.resetProgress(true);
    }

    private final ItemSwapModuleSwapItem targetTypeFor(ItemSwapModuleSwapItem var1) {
        ItemSwapModuleSwapItem var2 = this.selectedFirstItem();
        ItemSwapModuleSwapItem var3 = this.selectedSecondItem();
        return var1 == var2 ? var3 : var2;
    }

    private final Integer toHandlerSlot(int var1) {
        int var2 = var1;
        return (0 <= var2 ? var2 < 9 : false)
                ? 36 + var1
                : ((9 <= var2 ? var2 < 36 : false) ? var1 : null);
    }

    private final ItemSwapModuleSwapItem selectedSecondItem() {
        ItemSwapModuleSwapItem[] var1 = ItemSwapModuleSwapItem.values();
        int var2 = secondItem.getSelectedIndex();
        ItemSwapModuleSwapItem var10000;
        if (0 <= var2 ? var2 < var1.length : false) {
            var10000 = var1[var2];
        } else {
            boolean var4 = false;
            var10000 = ItemSwapModuleSwapItem.SPHERE;
        }

        return var10000;
    }

    private final ItemSwapModuleSwapItem selectedFirstItem() {
        ItemSwapModuleSwapItem[] var1 = ItemSwapModuleSwapItem.values();
        int var2 = firstItem.getSelectedIndex();
        ItemSwapModuleSwapItem var10000;
        if (0 <= var2 ? var2 < var1.length : false) {
            var10000 = var1[var2];
        } else {
            boolean var4 = false;
            var10000 = ItemSwapModuleSwapItem.TALISMAN;
        }

        return var10000;
    }

    private final ItemSwapModuleSwapItem currentOffhandType(ItemStack var1) {
        ItemSwapModuleSwapItem var2 = this.selectedFirstItem();
        ItemSwapModuleSwapItem var3 = this.selectedSecondItem();
        return var2.matches(var1) ? var2 : (var3.matches(var1) ? var3 : null);
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ String lamda$onUpdate$1_4dc34411() {
        return "event";
    }

    public static /* synthetic */ String lamda$onKey$1_626a783b() {
        return "event";
    }

    public static /* synthetic */ String lamda$onKey$2_5563630d() {
        return "getOffhandItem(...)";
    }

    public static /* synthetic */ String lamda$onKey$3_7d82eeb9() {
        return "Нет выбранного предмета для свапа в левой руке";
    }

    public static /* synthetic */ String lamda$onKey$4_49afa057(String string) {
        return string + " не найден в инвентаре";
    }

    public static /* synthetic */ String lamda$onKey$5_78b5b2f9() {
        return "Не удалось определить слот предмета";
    }

    static {
        INSTANCE = new ItemSwapModule();
        ItemSwapModule var10000 = INSTANCE;
        String var10001 = "Предмет 1";
        ItemSwapModuleSwapItem[] var0 = ItemSwapModuleSwapItem.values();
        String var11 = var10001;
        ItemSwapModule var10 = var10000;
        boolean var1 = false;
        ItemSwapModuleSwapItem[] var2 = var0;
        Collection var3 = (Collection) (new ArrayList(var0.length));
        boolean var4 = false;
        int var5 = 0;
        for (int var6 = var2.length; var5 < var6; var5++) {
            ItemSwapModuleSwapItem var7 = var2[var5];
            ItemSwapModuleSwapItem var8 = var7;
            Collection var12 = var3;
            boolean var9 = false;
            var12.add(var8.getTitle());
        }
        List var27 = (List) var3;
        String var10004 = "firstItem";
        String[] var13 = new String[] {"talisman", "totem", "sphere"};
        swapKey = INSTANCE.bind("Кнопка", 82, "swapKey");
        firstItem = var10.mode(var11, var27, 0, var10004, CollectionsKt.listOf(var13));
        var10000 = INSTANCE;
        var10001 = "Предмет 2";
        var0 = ItemSwapModuleSwapItem.values();
        var11 = var10001;
        var10 = var10000;
        var1 = false;
        var2 = var0;
        var3 = (Collection) (new ArrayList(var0.length));
        var4 = false;
        var5 = 0;
        for (int var21 = var2.length; var5 < var21; var5++) {
            ItemSwapModuleSwapItem var22 = var2[var5];
            ItemSwapModuleSwapItem var23 = var22;
            Collection var28 = var3;
            boolean var24 = false;
            var28.add(var23.getTitle());
        }
        var27 = (List) var3;
        var10004 = "secondItem";
        String[] var15 = new String[] {"talisman", "totem", "sphere"};
        secondItem = var10.mode(var11, var27, 2, var10004, CollectionsKt.listOf(var15));
        state = ItemSwapModuleState.IDLE;
        targetHandlerSlot = -1;
        ServerFeaturePolicy.moduleOnFuntime$default(
                ServerFeaturePolicy.INSTANCE, INSTANCE, null, 2, null);
    }
}
