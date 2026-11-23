package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.server.ServerFeaturePolicy;
import kotakbaz.rain.util.MinecraftAccess;

import org.jetbrains.annotations.NotNull;

public final class AutoRespawnModule extends ClientModule {
    @NotNull public static final AutoRespawnModule INSTANCE;

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent var1) {
        var client = MinecraftAccess.getMc();
        if (client.player != null && client.player.isDead() && client.player.deathTime >= 20) {
            client.player.requestRespawn();
            if (client.currentScreen instanceof net.minecraft.client.gui.screen.DeathScreen)
                client.setScreen(null);
        }
    }

    private AutoRespawnModule() {
        super(
                "AutoRespawn",
                ModuleCategories.getPLAYER(),
                "Автоматический респавн при смерти",
                "AutoRespawnModule");
    }

    public static /* synthetic */ String lamda$onUpdate$1_6b021959() {
        return "event";
    }

    static {
        INSTANCE = new AutoRespawnModule();
        ServerFeaturePolicy.moduleOnFuntime$default(
                ServerFeaturePolicy.INSTANCE, INSTANCE, null, 2, null);
    }
}
