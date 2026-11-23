package kotakbaz.rain.social.notification;

import kotakbaz.rain.event.Subscribe;
import kotakbaz.rain.event.impl.OverlayRenderEvent;
import kotakbaz.rain.module.modules.hud.NotifyModule;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

public final class NotificationListener {
    @NotNull public static final NotificationListener INSTANCE;

    private NotificationListener() {}

    @Subscribe
    public final void onOverlayRender(@NotNull OverlayRenderEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        NotifyModule.INSTANCE.renderRemoteNotifications(var1);
    }

    static {
        INSTANCE = new NotificationListener();
    }
}
