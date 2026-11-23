package kotakbaz.rain.event;

import kotakbaz.rain.event.impl.PlayerUpdateEvent;
import kotakbaz.rain.module.ModuleManager;
import kotakbaz.rain.server.holyworld.HolyWorldFeatureControl;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

public final class ModuleUpdateListener extends ClientListener {
    @NotNull public static final ModuleUpdateListener INSTANCE;

    @Subscribe
    public final void onUpdate(@NotNull PlayerUpdateEvent var1) {
        Intrinsics.checkNotNullParameter(var1, "event");
        HolyWorldFeatureControl.INSTANCE.tick();
        ModuleManager.INSTANCE.syncAvailabilityStates();
    }

    public void init() {
        EventBus.INSTANCE.register(this);
        ModuleManager.INSTANCE.syncAvailabilityStates();
    }

    private ModuleUpdateListener() {}

    static {
        INSTANCE = new ModuleUpdateListener();
    }
}
