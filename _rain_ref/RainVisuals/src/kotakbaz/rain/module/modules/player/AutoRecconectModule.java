package kotakbaz.rain.module.modules.player;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.module.ClientModule;
import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.jvm.internal.Intrinsics;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AutoRecconectModule extends ClientModule {
    private static boolean reconnectStarted;
    @Nullable private static ServerInfo lastServer;
    @Nullable private static DisconnectedScreen trackedScreen;
    private static long disconnectedAt;
    private static final long RECONNECT_DELAY_MS = 3000L;
    @NotNull public static final AutoRecconectModule INSTANCE;

    private static final void _init_$lambda$0(MinecraftClient var0) {
        Intrinsics.checkNotNullParameter(var0, "client");
        Screen var2 = var0.currentScreen;
        DisconnectedScreen var10000 =
                var2 instanceof DisconnectedScreen ? (DisconnectedScreen) var2 : null;
        if ((var2 instanceof DisconnectedScreen ? (DisconnectedScreen) var2 : null) != null) {
            DisconnectedScreen var1 = var10000;
            INSTANCE.tickDisconnectedScreen(var1);
        }
    }

    public void onEnable() {
        this.captureCurrentServer();
        this.resetDisconnectState();
    }

    private final void captureCurrentServer() {
        ServerInfo var10000 = MinecraftAccess.getMc().getCurrentServerEntry();
        if (var10000 != null) {
            ServerInfo var1 = var10000;
            ServerInfo var2 = new ServerInfo(var1.name, var1.address, var1.getServerType());
            var2.copyWithSettingsFrom(var1);
            lastServer = var2;
        }
    }

    public final void tickDisconnectedScreen(@NotNull DisconnectedScreen var1) {
        Intrinsics.checkNotNullParameter(var1, "screen");
        if (this.isEnabled()) {
            if (lastServer != null) {
                ServerInfo var2 = lastServer;
                if (MinecraftAccess.getMc().currentScreen == var1) {
                    if (trackedScreen != var1) {
                        trackedScreen = var1;
                        disconnectedAt = System.currentTimeMillis();
                        reconnectStarted = false;
                    }

                    if (!reconnectStarted && System.currentTimeMillis() - disconnectedAt >= 3000L) {
                        reconnectStarted = true;
                        ConnectScreen.connect(
                                (Screen) var1,
                                MinecraftAccess.getMc(),
                                ServerAddress.parse(var2.address),
                                var2,
                                false,
                                null);
                    }
                }
            }
        }
    }

    private final void resetDisconnectState() {
        trackedScreen = null;
        disconnectedAt = 0L;
        reconnectStarted = false;
    }

    private AutoRecconectModule() {
        super(
                "AutoRecconect",
                ModuleCategories.getPLAYER(),
                "Автоматически переподключает при кике",
                "AutoRecconectModule");
    }

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        this.captureCurrentServer();
    }

    public void onDisable() {
        lastServer = null;
        this.resetDisconnectState();
    }

    static {
        ClientTickEvents.END_CLIENT_TICK.register(AutoRecconectModule::_init_$lambda$0);
        INSTANCE = new AutoRecconectModule();
    }
}
