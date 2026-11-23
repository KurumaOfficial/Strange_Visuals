package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.ClickSlotEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.server.ServerContext;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.util.entity.EntityUtils;

import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;

import java.util.Collection;
import java.util.Set;

public final class ItemScrollerModule extends ClientModule {
    @NotNull private static final Set<String> blockedServers;
    @NotNull private static final SliderSetting delay;
    private static boolean stop;
    @NotNull public static final ItemScrollerModule INSTANCE;

    public final long delayMs() {
        return RangesKt.coerceAtLeast((long) ((Number) delay.getValue()).floatValue(), 0L);
    }

    @NotNull
    public final SliderSetting getDelay() {
        return delay;
    }

    private final boolean isKeyDown(int n) {
        return GLFW.glfwGetKey(MinecraftAccess.getMc().getWindow().getHandle(), n) == 1;
    }

    static {
        INSTANCE = new ItemScrollerModule();
        String[] stringArray = new String[2];
        stringArray[0] = "astrummc.net";
        stringArray[1] = "astrummc.su";
        blockedServers = SetsKt.setOf(stringArray);
        delay = INSTANCE.slider("Задержка", 40.0f, 0.0f, 200.0f, 5.0f, "delay");
        INSTANCE.addAvailabilityCondition(ItemScrollerModule::_init_$lambda$0);
        INSTANCE.addVisibleInGuiCondition(ItemScrollerModule::_init_$lambda$1);
    }

    private static final boolean _init_$lambda$1() {
        return !INSTANCE.isBlockedOnCurrentServer();
    }

    private final boolean isShiftDown() {
        return this.isKeyDown(340) || this.isKeyDown(344);
    }

    private ItemScrollerModule() {
        super(
                "ItemScroller",
                ModuleCategories.getPLAYER(),
                "Быстрое перемещение предметов",
                "ItemScrollerModule");
    }

    private static final boolean _init_$lambda$0() {
        return !INSTANCE.isBlockedOnCurrentServer();
    }

    public final boolean isBlockedOnCurrentServer() {
        boolean bl;
        block3:
        {
            Iterable iterable = blockedServers;
            ServerContext serverContext = ServerContext.INSTANCE;
            boolean bl2 = false;
            if (iterable instanceof Collection && ((Collection) iterable).isEmpty()) {
                bl = false;
            } else {
                for (Object t : iterable) {
                    String string = (String) t;
                    boolean bl3 = false;
                    if (!serverContext.isCurrentServerMatching(string)) continue;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
        }
        return bl;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Subscribe
    public final void onClickSlot(@NotNull ClickSlotEvent clickSlotEvent) {
        Intrinsics.checkNotNullParameter(clickSlotEvent, "event");
        ClientPlayerEntity clientPlayerEntity = MinecraftAccess.getMc().player;
        if (clientPlayerEntity == null) {
            return;
        }
        ClientPlayerEntity clientPlayerEntity2 = clientPlayerEntity;
        ClientPlayerInteractionManager clientPlayerInteractionManager =
                MinecraftAccess.getMc().interactionManager;
        if (clientPlayerInteractionManager == null) {
            return;
        }
        ClientPlayerInteractionManager clientPlayerInteractionManager2 =
                clientPlayerInteractionManager;
        ScreenHandler screenHandler = clientPlayerEntity2.currentScreenHandler;
        Intrinsics.checkNotNullExpressionValue(screenHandler, "containerMenu");
        ScreenHandler screenHandler2 = screenHandler;
        if (stop
                || this.isBlockedOnCurrentServer()
                || clickSlotEvent.getSlotActionType() != SlotActionType.THROW) {
            return;
        }
        if (!this.isShiftDown() || !this.isCtrlDown()) {
            return;
        }
        int n = ((Collection) screenHandler2.slots).size();
        int n2 = clickSlotEvent.getSlot();
        if (!(0 <= n2 ? n2 < n : false)) {
            return;
        }
        Slot slot = screenHandler2.slots.get(clickSlotEvent.getSlot());
        Intrinsics.checkNotNullExpressionValue(slot, "get(...)");
        ItemStack itemStack = EntityUtils.getStack(slot);
        if (itemStack.isEmpty()) {
            return;
        }
        stop = true;
        try {
            Item item = itemStack.getItem();
            Intrinsics.checkNotNullExpressionValue(item, "getItem(...)");
            Item item2 = item;
            int n3 = ((Collection) screenHandler2.slots).size();
            for (int i = 0; i < n3; ++i) {
                Slot slot2 = screenHandler2.slots.get(i);
                Intrinsics.checkNotNullExpressionValue(slot2, "get(...)");
                if (!Intrinsics.areEqual(EntityUtils.getStack(slot2).getItem(), item2)) continue;
                clientPlayerInteractionManager2.clickSlot(
                        screenHandler2.syncId, i, 1, SlotActionType.THROW, clientPlayerEntity2);
            }
        } finally {
            stop = false;
        }
    }

    private final boolean isCtrlDown() {
        return this.isKeyDown(341) || this.isKeyDown(345);
    }
}
