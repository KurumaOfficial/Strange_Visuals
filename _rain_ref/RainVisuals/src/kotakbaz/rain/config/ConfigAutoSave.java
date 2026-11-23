package kotakbaz.rain.config;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;

import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Iterator;

public final class ConfigAutoSave {
    private static long saveAfterNanos;
    private static final long SAVE_DEBOUNCE_NANOS = 750000000L;
    private static boolean initialized;
    private static boolean stateRestored;
    private static boolean shutdownSnapshotSaved;
    @NotNull public static final ConfigAutoSave INSTANCE;
    private static boolean savePending;

    public final synchronized void initialize() {
        if (!initialized) {
            initialized = true;
            ConfigManager.INSTANCE.captureCleanRuntimeSnapshot();
            ClientLifecycleEvents.CLIENT_STARTED.register(ConfigAutoSave::initialize$lambda$0);
            ClientLifecycleEvents.CLIENT_STOPPING.register(ConfigAutoSave::initialize$lambda$1);
            ClientTickEvents.END_CLIENT_TICK.register(ConfigAutoSave::initialize$lambda$2);
        }
    }

    private final boolean persistSnapshot() {
        boolean var1 = ConfigManager.INSTANCE.save("AutoLoad");
        boolean var2 = DraggableConfigStore.INSTANCE.save();
        return var1 && var2;
    }

    private final synchronized void restoreCurrentState() {
        if (!stateRestored) {
            Iterable var2 = (Iterable) ConfigManager.INSTANCE.getConfigNames();
            boolean var3 = false;
            boolean var10000;
            if (var2 instanceof Collection && ((Collection) var2).isEmpty()) {
                var10000 = false;
            } else {
                Iterator var4 = var2.iterator();

                while (true) {
                    if (!var4.hasNext()) {
                        var10000 = false;
                        break;
                    }

                    Object var5 = var4.next();
                    String var6 = (String) var5;
                    boolean var7 = false;
                    if (StringsKt.equals(var6, "AutoLoad", true)) {
                        var10000 = true;
                        break;
                    }
                }
            }

            boolean var1 = var10000;
            boolean var8 = !var1 || ConfigManager.INSTANCE.load("AutoLoad");
            DraggableConfigStore.INSTANCE.load();
            stateRestored = var8;
            savePending = false;
        }
    }

    private final synchronized void flushPendingSave() {
        if (savePending && System.nanoTime() >= saveAfterNanos) {
            if (this.persistSnapshot()) {
                savePending = false;
            } else {
                saveAfterNanos = System.nanoTime() + 750000000L;
            }
        }
    }

    public final synchronized void requestSave() {
        if (initialized && stateRestored && !shutdownSnapshotSaved) {
            savePending = true;
            saveAfterNanos = System.nanoTime() + 750000000L;
        }
    }

    public final synchronized boolean saveCurrentState() {
        if (!initialized || !stateRestored) {
            return false;
        }

        if (shutdownSnapshotSaved) {
            return true;
        }

        boolean var1 = this.persistSnapshot();
        if (var1) {
            savePending = false;
            shutdownSnapshotSaved = true;
        }

        return var1;
    }

    private static final void initialize$lambda$2(MinecraftClient var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        INSTANCE.flushPendingSave();
    }

    private ConfigAutoSave() {}

    private static final void initialize$lambda$1(MinecraftClient var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        INSTANCE.saveCurrentState();
    }

    private static final void initialize$lambda$0(MinecraftClient var0) {
        Intrinsics.checkNotNullParameter(var0, "it");
        INSTANCE.restoreCurrentState();
    }

    static {
        INSTANCE = new ConfigAutoSave();
    }
}
