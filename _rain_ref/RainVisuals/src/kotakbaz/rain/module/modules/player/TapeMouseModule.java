package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.client.RainClient;
import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.setting.ModeSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemStack;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class TapeMouseModule extends ClientModule {
    @NotNull public static final TapeMouseModule INSTANCE;
    private static long lastActionAt;
    private static final int BUTTON_RIGHT = 1;
    @NotNull private static final ModeSetting button;
    private static final int BUTTON_LEFT = 0;
    @NotNull private static final SliderSetting delay;

    private final boolean shouldClickNow() {
        if (!this.isEnabled()) {
            return false;
        }
        if (AutoEatModule.INSTANCE.isActiveEating()) {
            return false;
        }
        if (this.isUsingFood()) {
            return false;
        }
        if (RainClient.INSTANCE.getCustomScreen() != null) {
            return false;
        }
        if (MinecraftAccess.getMc().player == null
                || MinecraftAccess.getMc().world == null
                || MinecraftAccess.getMc().interactionManager == null) {
            return false;
        }
        if (MinecraftAccess.getMc().currentScreen != null) {
            return false;
        }
        return MinecraftAccess.getMc().mouse.isCursorLocked();
    }

    private final boolean isUsingFood() {
        ClientPlayerEntity clientPlayerEntity = MinecraftAccess.getMc().player;
        if (clientPlayerEntity == null) {
            return false;
        }
        ClientPlayerEntity clientPlayerEntity2 = clientPlayerEntity;
        if (!clientPlayerEntity2.isUsingItem()) {
            return false;
        }
        ItemStack itemStack = clientPlayerEntity2.getActiveItem();
        Intrinsics.checkNotNullExpressionValue(itemStack, "getUseItem(...)");
        ItemStack itemStack2 = itemStack;
        return !itemStack2.isEmpty() && itemStack2.get(DataComponentTypes.FOOD) != null;
    }

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent var1) {
        if (!this.shouldClickNow()) return;
        long now = System.currentTimeMillis();
        if (now - lastActionAt < delay.getValue().longValue()) return;
        lastActionAt = now;
        var invoker = (kotakbaz.rain.mixin.MinecraftClientInvoker) (Object) MinecraftAccess.getMc();
        if (button.getSelectedIndex() == BUTTON_RIGHT) invoker.rain$doItemUse();
        else invoker.rain$doAttack();
    }

    private TapeMouseModule() {
        super(
                "TapeMouse",
                ModuleCategories.getPLAYER(),
                "Авто-клики выбранной кнопки",
                "TapeMouseModule");
    }

    @Override
    public void onEnable() {
        lastActionAt = 0L;
    }

    public static /* synthetic */ String lamda$onUpdate$1_24a6655d() {
        return "event";
    }

    public static /* synthetic */ String lamda$onUpdate$2_229d5d14() {
        return "null cannot be cast to non-null type kotakbaz.rain.mixin.MinecraftClientInvoker";
    }

    static {
        String[] stringArray = new String[2];
        stringArray[0] = "Левая";
        stringArray[1] = "Правая";
        List<String> list = CollectionsKt.listOf(stringArray);
        stringArray = new String[2];
        stringArray[0] = "left";
        stringArray[1] = "right";
        INSTANCE = new TapeMouseModule();
        button =
                ClientModule.mode$default(
                        INSTANCE,
                        "Кнопка",
                        list,
                        0,
                        "button",
                        CollectionsKt.listOf(stringArray),
                        4,
                        null);
        delay = INSTANCE.slider("Задержка", 500.0f, 200.0f, 2000.0f, 10.0f, "delay");
    }
}
