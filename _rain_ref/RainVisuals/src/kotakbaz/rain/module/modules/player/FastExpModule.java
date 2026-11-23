package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.server.ServerFeaturePolicy;
import kotakbaz.rain.setting.impl.BooleanSetting;
import kotakbaz.rain.setting.impl.SliderSetting;
import kotakbaz.rain.util.MinecraftAccess;

import org.jetbrains.annotations.NotNull;

public final class FastExpModule extends ClientModule {
    @NotNull private static final BooleanSetting onlyWithoutPvp;
    @NotNull public static final FastExpModule INSTANCE;
    @NotNull private static final SliderSetting speed;

    static {
        INSTANCE = new FastExpModule();
        speed = INSTANCE.slider("Скорость", 4.0f, 1.0f, 4.0f, 1.0f, "speed");
        onlyWithoutPvp = INSTANCE.booleanSetting("Только без пвп", false, "onlyWithoutPvp");
        ServerFeaturePolicy.moduleOnFuntime$default(
                ServerFeaturePolicy.INSTANCE, INSTANCE, null, 2, null);
    }

    private FastExpModule() {
        super(
                "FastExp",
                ModuleCategories.getPLAYER(),
                "Быстрый бросок пузырьков опыта>",
                "FastExpModule");
    }

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent var1) {
        var client = MinecraftAccess.getMc();
        if (client.player == null
                || client.interactionManager == null
                || client.currentScreen != null) return;
        if (Boolean.TRUE.equals(onlyWithoutPvp.getValue())
                && PvpExitGuard.INSTANCE.isCombatTagged()) return;
        if (!client.options.useKey.isPressed()) return;
        net.minecraft.util.Hand hand =
                client.player.getMainHandStack().isOf(net.minecraft.item.Items.EXPERIENCE_BOTTLE)
                        ? net.minecraft.util.Hand.MAIN_HAND
                        : net.minecraft.util.Hand.OFF_HAND;
        if (!client.player.getStackInHand(hand).isOf(net.minecraft.item.Items.EXPERIENCE_BOTTLE))
            return;
        int count = Math.max(1, Math.min(4, Math.round(speed.getValue().floatValue())));
        for (int i = 0; i < count; i++) client.interactionManager.interactItem(client.player, hand);
    }

    public static /* synthetic */ String lamda$onUpdate$1_731d35b0() {
        return "event";
    }
}
