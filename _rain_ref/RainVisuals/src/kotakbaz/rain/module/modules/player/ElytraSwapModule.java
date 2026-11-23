package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.client.RainClient;
import kotakbaz.rain.command.CommandManager;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.KeyEvent;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.server.ServerFeaturePolicy;
import kotakbaz.rain.setting.impl.BindSetting;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

import org.jetbrains.annotations.NotNull;

public final class ElytraSwapModule extends ClientModule {
    private static int targetHandlerSlot;
    private static boolean equipingElytra;
    private static long nextActionAt;
    private static final int CHEST_HANDLER_SLOT = 6;
    private static boolean inventoryOpenedByModule;
    @NotNull public static final ElytraSwapModule INSTANCE;
    private static final long STEP_DELAY_MS = 50L;
    @NotNull private static ElytraSwapModuleState state;
    private static boolean wasPressed;
    @NotNull private static final BindSetting swapBind;

    private final Integer findChestplateSlot() {
        ClientPlayerEntity clientPlayerEntity = MinecraftAccess.getMc().player;
        if (clientPlayerEntity == null) {
            return null;
        }
        ClientPlayerEntity clientPlayerEntity2 = clientPlayerEntity;
        for (int i = 0; i < 36; ++i) {
            ItemStack itemStack;
            EquippableComponent equippableComponent;
            Intrinsics.checkNotNullExpressionValue(
                    itemStack = clientPlayerEntity2.getInventory().getStack(i), "getItem(...)");
            if (itemStack.isOf(Items.ELYTRA)) continue;
            EquippableComponent equippableComponent2 =
                    equippableComponent = itemStack.get(DataComponentTypes.EQUIPPABLE);
            if ((equippableComponent2 != null ? equippableComponent2.slot() : null)
                    != EquipmentSlot.CHEST) continue;
            return i;
        }
        return null;
    }

    private final void resetProgress(boolean bl, boolean bl2) {
        if (bl
                && inventoryOpenedByModule
                && MinecraftAccess.getMc().currentScreen instanceof InventoryScreen) {
            MinecraftAccess.getMc().setScreen(null);
        }
        state = ElytraSwapModuleState.IDLE;
        nextActionAt = 0L;
        targetHandlerSlot = -1;
        equipingElytra = false;
        inventoryOpenedByModule = false;
        if (bl2) {
            wasPressed = false;
        }
    }

    private final Integer findElytraSlot() {
        ClientPlayerEntity clientPlayerEntity = MinecraftAccess.getMc().player;
        if (clientPlayerEntity == null) {
            return null;
        }
        ClientPlayerEntity clientPlayerEntity2 = clientPlayerEntity;
        for (int i = 0; i < 36; ++i) {
            if (!clientPlayerEntity2.getInventory().getStack(i).isOf(Items.ELYTRA)) continue;
            return i;
        }
        return null;
    }

    @Override
    public void onDisable() {
        this.resetProgress(true, true);
    }

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent var1) {
        if (state == ElytraSwapModuleState.IDLE) return;
        var client = MinecraftAccess.getMc();
        if (client.player == null
                || client.interactionManager == null
                || !client.player.isAlive()
                || !(client.currentScreen instanceof InventoryScreen)) {
            this.resetProgress(false, true);
            return;
        }
        long now = System.currentTimeMillis();
        if (now < nextActionAt) return;
        var handler = client.player.playerScreenHandler;
        if (client.player.currentScreenHandler != handler
                || targetHandlerSlot < 0
                || targetHandlerSlot >= handler.slots.size()) {
            this.resetProgress(false, true);
            return;
        }
        switch (state) {
            case OPENING_INVENTORY -> state = ElytraSwapModuleState.PICKING_CHEST_SLOT;
            case PICKING_CHEST_SLOT -> {
                client.interactionManager.clickSlot(
                        handler.syncId,
                        CHEST_HANDLER_SLOT,
                        0,
                        net.minecraft.screen.slot.SlotActionType.PICKUP,
                        client.player);
                state = ElytraSwapModuleState.PICKING_TARGET_SLOT;
            }
            case PICKING_TARGET_SLOT -> {
                client.interactionManager.clickSlot(
                        handler.syncId,
                        targetHandlerSlot,
                        0,
                        net.minecraft.screen.slot.SlotActionType.PICKUP,
                        client.player);
                state = ElytraSwapModuleState.PLACING_CHEST_SLOT;
            }
            case PLACING_CHEST_SLOT -> {
                client.interactionManager.clickSlot(
                        handler.syncId,
                        CHEST_HANDLER_SLOT,
                        0,
                        net.minecraft.screen.slot.SlotActionType.PICKUP,
                        client.player);
                state = ElytraSwapModuleState.CLOSING_INVENTORY;
            }
            case CLOSING_INVENTORY -> this.resetProgress(handler.getCursorStack().isEmpty(), false);
            default -> this.resetProgress(false, true);
        }
        nextActionAt = now + STEP_DELAY_MS;
    }

    private final Integer toHandlerSlot(int n) {
        int n2 = n;
        return (0 <= n2 ? n2 < 9 : false)
                ? Integer.valueOf(36 + n)
                : ((9 <= n2 ? n2 < 36 : false) ? Integer.valueOf(n) : null);
    }

    private ElytraSwapModule() {
        super(
                "ElytraSwap",
                ModuleCategories.getPLAYER(),
                "Свап элитры по кнопке",
                "ElytraSwapModule");
    }

    @Subscribe
    public final void onKey(@NotNull KeyEvent var1) {
        Integer key = var1.get(KeyEvent.Companion.getBUTTON());
        if (key == null) return;
        boolean mouse = Boolean.TRUE.equals(var1.get(KeyEvent.Companion.getMOUSE()));
        if ((mouse ? key + 400 : key) != swapBind.getValue()) return;
        if (Boolean.TRUE.equals(var1.get(KeyEvent.Companion.getRELEASE()))) {
            wasPressed = false;
            return;
        }
        if (wasPressed) return;
        wasPressed = true;
        var client = MinecraftAccess.getMc();
        if (state != ElytraSwapModuleState.IDLE
                || client.player == null
                || client.interactionManager == null
                || RainClient.INSTANCE.getCustomScreen() != null
                || (client.currentScreen != null
                        && !(client.currentScreen instanceof InventoryScreen))) return;
        if (!client.player.currentScreenHandler.getCursorStack().isEmpty()) return;
        equipingElytra = !client.player.getEquippedStack(EquipmentSlot.CHEST).isOf(Items.ELYTRA);
        Integer slot = equipingElytra ? this.findElytraSlot() : this.findChestplateSlot();
        Integer handlerSlot = slot == null ? null : this.toHandlerSlot(slot);
        if (handlerSlot == null) {
            CommandManager.INSTANCE.sendClientMessage(
                    equipingElytra ? "Элитра не найдена" : "Нагрудник не найден");
            return;
        }
        targetHandlerSlot = handlerSlot;
        inventoryOpenedByModule = client.currentScreen == null;
        if (inventoryOpenedByModule) client.setScreen(new InventoryScreen(client.player));
        state = ElytraSwapModuleState.OPENING_INVENTORY;
        nextActionAt = System.currentTimeMillis() + STEP_DELAY_MS;
    }

    @Override
    public void onEnable() {
        this.resetProgress(false, true);
    }

    static {
        INSTANCE = new ElytraSwapModule();
        swapBind = INSTANCE.bind("Кнопка", 71, "swapBind");
        state = ElytraSwapModuleState.IDLE;
        targetHandlerSlot = -1;
        ServerFeaturePolicy.moduleOnFuntime$default(
                ServerFeaturePolicy.INSTANCE, INSTANCE, null, 2, null);
    }

    public static /* synthetic */ String lamda$onUpdate$1_4041b733() {
        return "event";
    }

    public static /* synthetic */ String lamda$onUpdate$2_43f06942() {
        return "Элитра надета";
    }

    public static /* synthetic */ String lamda$onUpdate$3_6aa060f6() {
        return "Нагрудник одет";
    }

    public static /* synthetic */ String lamda$onKey$1_5df785d1() {
        return "event";
    }

    public static /* synthetic */ String lamda$onKey$2_6ce45045() {
        return "getItemBySlot(...)";
    }

    public static /* synthetic */ String lamda$onKey$3_78c9502c() {
        return "Нагрудник не найден в инвентаре";
    }

    public static /* synthetic */ String lamda$onKey$4_2ba89cb2() {
        return "Элитра не найдена в инвентаре";
    }

    public static /* synthetic */ String lamda$onKey$5_4a105d1b() {
        return "Не удалось определить слот предмета";
    }
}
