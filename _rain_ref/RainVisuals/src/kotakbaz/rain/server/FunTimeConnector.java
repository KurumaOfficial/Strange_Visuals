package kotakbaz.rain.server;

import kotakbaz.rain.client.RainClient;
import kotakbaz.rain.compat.KotlinDefaults;
import kotakbaz.rain.ui.mainmenu.RainMainMenuScreen;
import kotakbaz.rain.util.MinecraftAccess;

import kotlin.jvm.internal.Intrinsics;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.network.ServerInfo.ServerType;
import net.minecraft.text.Text;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Locale;

public final class FunTimeConnector {
    @Nullable private static Integer pendingAnarchy;
    private static final long REQUEST_TIMEOUT_MS = 90000L;
    @NotNull private static final String SERVER_ADDRESS = "funtime.su";
    private static final long READY_FALLBACK_MS = 20000L;
    private static boolean connectionStarted;
    private static long connectedAtMs;
    private static final int COMMAND_DELAY_TICKS = 10;
    private static boolean welcomeReceived;
    private static long requestedAtMs;
    @Nullable private static Object trackedLevel;
    @NotNull public static final FunTimeConnector INSTANCE;
    private static boolean connectionStartPending;
    private static final long CANCEL_SCREEN_GRACE_MS = 1000L;
    private static int readyTicks;

    public final void connect(int var1) {
        pendingAnarchy = var1;
        requestedAtMs = System.currentTimeMillis();
        connectedAtMs = 0L;
        readyTicks = 0;
        connectionStartPending = true;
        connectionStarted = false;
        welcomeReceived = false;
        trackedLevel = null;
        RainClient.INSTANCE.closeCustomScreenImmediately();
        if (MinecraftAccess.getMc().world != null) {
            MinecraftAccess.getMc().disconnect((Text) Text.translatable("disconnect.quitting"));
        }
    }

    private final void clearPending() {
        pendingAnarchy = null;
        requestedAtMs = 0L;
        connectedAtMs = 0L;
        readyTicks = 0;
        connectionStartPending = false;
        connectionStarted = false;
        welcomeReceived = false;
        trackedLevel = null;
    }

    private FunTimeConnector() {}

    private static final void _init_$lambda$0(Text var0, boolean var1) {
        Intrinsics.checkNotNullParameter(var0, "message");
        if (pendingAnarchy != null && ServerContext.INSTANCE.isFunTime()) {
            String var10000 = var0.getString();
            Intrinsics.checkNotNullExpressionValue(var10000, "getString(...)");
            String var3 = var10000;
            Locale var4 = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(Locale.ROOT, "ROOT");
            var10000 = var3.toLowerCase(var4);
            Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
            String var2 = var10000;
            if (KotlinDefaults.contains$default(
                            (CharSequence) var2, (CharSequence) "добро пожаловать", false, 2, null)
                    && KotlinDefaults.contains$default(
                            (CharSequence) var2, (CharSequence) "funtime", false, 2, null)) {
                welcomeReceived = true;
                readyTicks = 0;
            }
        }
    }

    private final void tick(MinecraftClient var1) {
        if (pendingAnarchy != null) {
            int var2 = pendingAnarchy;
            long var3 = System.currentTimeMillis() - requestedAtMs;
            if (var3 >= 90000L) {
                this.clearPending();
            } else if (connectionStartPending) {
                if (var1.world == null && var1.getNetworkHandler() == null) {
                    connectionStartPending = false;
                    connectionStarted = true;
                    RainMainMenuScreen var8 = new RainMainMenuScreen();
                    ServerInfo var6 = new ServerInfo("ФанТайм", "funtime.su", ServerType.OTHER);
                    ConnectScreen.connect(
                            (Screen) var8,
                            var1,
                            ServerAddress.parse("funtime.su"),
                            var6,
                            false,
                            null);
                }
            } else if (var1.world != null
                    || !connectionStarted
                    || var3 < 1000L
                    || !(var1.currentScreen instanceof RainMainMenuScreen)
                            && !(var1.currentScreen instanceof DisconnectedScreen)) {
                if (ServerContext.INSTANCE.isFunTime()
                        && var1.world != null
                        && var1.player != null
                        && var1.getNetworkHandler() != null) {
                    if (trackedLevel != var1.world) {
                        trackedLevel = var1.world;
                        connectedAtMs = System.currentTimeMillis();
                        readyTicks = 0;
                    }

                    long var5 = System.currentTimeMillis() - connectedAtMs;
                    if (welcomeReceived || var5 >= 20000L) {
                        int var7 = readyTicks++;
                        if (readyTicks >= 10) {
                            ClientPlayNetworkHandler var10000 = var1.getNetworkHandler();
                            if (var10000 != null) {
                                var10000.sendChatCommand(var2 + "");
                            }

                            this.clearPending();
                        }
                    }
                } else {
                    readyTicks = 0;
                }
            } else {
                this.clearPending();
            }
        }
    }

    static {
        INSTANCE = new FunTimeConnector();
        ClientTickEvents.END_CLIENT_TICK.register(INSTANCE::tick);
        ClientReceiveMessageEvents.GAME.register(FunTimeConnector::_init_$lambda$0);
    }
}
