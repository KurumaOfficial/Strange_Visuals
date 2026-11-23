package kotakbaz.rain.client;

import kotakbaz.rain.account.AccountManager;
import kotakbaz.rain.account.LocalProfile;
import kotakbaz.rain.account.ProfileBridge;
import kotakbaz.rain.audio.ClientSounds;
import kotakbaz.rain.command.CommandManager;
import kotakbaz.rain.compat.InlineResult;
import kotakbaz.rain.config.ConfigAutoSave;
import kotakbaz.rain.event.ListenerRegistry;
import kotakbaz.rain.friend.FriendManager;
import kotakbaz.rain.integration.DiscordPresence;
import kotakbaz.rain.integration.MediaPlayerTracker;
import kotakbaz.rain.module.ModuleManager;
import kotakbaz.rain.render.font.FontRegistry;
import kotakbaz.rain.render.font.MsdfFont;
import kotakbaz.rain.render.texture.TextureLoader;
import kotakbaz.rain.server.AnarchyNavigator;
import kotakbaz.rain.social.emote.EmoteCatalog;
import kotakbaz.rain.social.emote.EmoteSyncService;
import kotakbaz.rain.social.notification.RemoteNotificationService;
import kotakbaz.rain.social.presence.PresenceService;
import kotakbaz.rain.social.presence.RainUserPresence;
import kotakbaz.rain.ui.api.CustomScreen;
import kotakbaz.rain.util.MinecraftAccess;
import kotakbaz.rain.waypoint.WaypointManager;

import kotlin.ResultKt;
import kotlin.Unit;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.option.KeyBinding;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RainClient implements ClientModInitializer {
    @Nullable private static CustomScreen customScreen;
    @NotNull public static final RainClient INSTANCE;
    private static boolean wasCursorLock;

    private static final class JavaInitialization {
        private static boolean started;
    }

    public final void initializeClientLogic() {
        if (JavaInitialization.started) return;
        JavaInitialization.started = true;
        ProfileBridge.initializeUserProfile();
        ClientSounds.INSTANCE.register();
        ModuleManager.INSTANCE.load();
        WaypointManager.INSTANCE.load();
        FriendManager.INSTANCE.load();
        AccountManager.INSTANCE.load();
        CommandManager.INSTANCE.load();
        ListenerRegistry.INSTANCE.load();
        AnarchyNavigator.INSTANCE.initialize();
        ConfigAutoSave.INSTANCE.initialize();
        RainUserPresence.INSTANCE.initialize();
        net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.CLIENT_STARTED
                .register(
                        client -> {
                            this.registerTextures();
                            TextureLoader.INSTANCE.load();
                            for (MsdfFont font : FontRegistry.INSTANCE.getAll()) font.load();
                        });
        net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.CLIENT_STOPPING
                .register(client -> initializeClientLogic$lambda$1());
    }

    static {
        INSTANCE = new RainClient();
    }

    private static final void initializeClientLogic$lambda$1() {
        RemoteNotificationService.INSTANCE.shutdown();
        PresenceService.INSTANCE.shutdown();
        RainUserPresence.INSTANCE.shutdown();
        EmoteSyncService.shutdown();
        EmoteCatalog.shutdown();
        RainClient clientCore = INSTANCE;
        try {
            Object object = clientCore;
            boolean bl = false;
            DiscordPresence.shutdown();
            object = InlineResult.constructor_impl(Unit.INSTANCE);
        } catch (Throwable throwable) {
            Object object = InlineResult.constructor_impl(ResultKt.createFailure(throwable));
        }
        MediaPlayerTracker.shutdown();
        ConfigAutoSave.INSTANCE.saveCurrentState();
    }

    private static final void _set_customScreen_$lambda$0(CustomScreen customScreenValue2) {
        INSTANCE.setCustomScreen(customScreenValue2);
    }

    @Nullable
    public final CustomScreen getCustomScreen() {
        return customScreen;
    }

    public final void closeCustomScreenImmediately() {
        if (!MinecraftAccess.getMc().isOnThread()) {
            MinecraftAccess.getMc().execute(this::closeCustomScreenImmediately);
            return;
        }
        CustomScreen customScreenValue2 = customScreen;
        if (customScreenValue2 == null) {
            return;
        }
        CustomScreen customScreen2 = customScreenValue2;
        customScreen2.close();
        this.setCustomScreen(null);
    }

    @Override
    public void onInitializeClient() {
        LocalProfile.initialize();
        this.initializeClientLogic();
    }

    public final void registerTextures() {}

    private RainClient() {
        super();
    }

    public final void setCustomScreen(@Nullable CustomScreen customScreenValue2) {
        boolean bl;
        if (!MinecraftAccess.getMc().isOnThread()) {
            MinecraftAccess.getMc()
                    .execute(() -> RainClient._set_customScreen_$lambda$0(customScreenValue2));
            return;
        }
        if (customScreen == customScreenValue2) {
            return;
        }
        boolean bl2 = customScreen == null && customScreenValue2 != null;
        boolean bl3 = bl = customScreen != null && customScreenValue2 == null;
        if (bl2) {
            KeyBinding.unpressAll();
        }
        if (customScreenValue2 != null) {
            wasCursorLock = MinecraftAccess.getMc().mouse.isCursorLocked();
            MinecraftAccess.getMc().mouse.unlockCursor();
        } else if (wasCursorLock
                && MinecraftAccess.getMc().currentScreen == null
                && MinecraftAccess.getMc().world != null
                && MinecraftAccess.getMc().getNetworkHandler() != null) {
            MinecraftAccess.getMc().mouse.lockCursor();
        } else {
            MinecraftAccess.getMc().mouse.unlockCursor();
        }
        customScreen = customScreenValue2;
        if (bl2) {
            customScreenValue2.init();
        }
        if (bl) {
            KeyBinding.updatePressedStates();
        }
    }

    public static /* synthetic */ Runnable lamda$initializeClientLogic$1_4c3d056() {
        return RainClient::initializeClientLogic$lambda$1;
    }
}
