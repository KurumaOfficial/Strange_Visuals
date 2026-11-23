package kotakbaz.rain.module;

import kotakbaz.rain.client.Initializable;

import kotlin.collections.CollectionsKt;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class ModuleManager implements Initializable {
    @NotNull public static final ModuleManager INSTANCE;
    @NotNull private static final List<ClientModule> modules;

    private ModuleManager() {}

    @NotNull
    public final List<ClientModule> getModules() {
        return modules;
    }

    public void load() {
        if (!modules.isEmpty()) return;
        this.add(ModuleCatalog.all());
        for (ClientModule module : modules) if (!module.canToggle()) module.setEnabled(true);
    }

    private final void add(ClientModule... var1) {
        CollectionsKt.addAll((Collection) modules, var1);
    }

    public final void syncAvailabilityStates() {
        Iterable var1 = (Iterable) modules;
        boolean var2 = false;

        for (Object var4 : var1) {
            ClientModule var5 = (ClientModule) var4;
            boolean var6 = false;
            var5.syncEnabledState();
        }
    }

    static {
        INSTANCE = new ModuleManager();
        modules = (List<ClientModule>) (new ArrayList());
    }
}
