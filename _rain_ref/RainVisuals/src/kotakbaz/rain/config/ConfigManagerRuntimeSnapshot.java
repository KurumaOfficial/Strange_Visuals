package kotakbaz.rain.config;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class ConfigManagerRuntimeSnapshot {
    @NotNull private final List<ConfigManagerModuleUpdate> modules;
    @NotNull private final List<ConfigManagerSettingUpdate> clickGuiSettings;

    @NotNull
    public final List<ConfigManagerModuleUpdate> component2() {
        return this.modules;
    }

    @NotNull
    public final List<ConfigManagerModuleUpdate> getModules() {
        return this.modules;
    }

    @NotNull
    public final ConfigManagerRuntimeSnapshot copy(
            @NotNull List<ConfigManagerSettingUpdate> var1,
            @NotNull List<ConfigManagerModuleUpdate> var2) {
        Intrinsics.checkNotNullParameter(var1, "clickGuiSettings");
        Intrinsics.checkNotNullParameter(var2, "modules");
        return new ConfigManagerRuntimeSnapshot(var1, var2);
    }

    @NotNull
    public final List<ConfigManagerSettingUpdate> getClickGuiSettings() {
        return this.clickGuiSettings;
    }

    @NotNull
    public final List<ConfigManagerSettingUpdate> component1() {
        return this.clickGuiSettings;
    }

    public int hashCode() {
        int var1 = this.clickGuiSettings.hashCode();
        return var1 * 31 + this.modules.hashCode();
    }

    public ConfigManagerRuntimeSnapshot(
            @NotNull List<ConfigManagerSettingUpdate> var1,
            @NotNull List<ConfigManagerModuleUpdate> var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ConfigManagerRuntimeSnapshot var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.clickGuiSettings, var2.clickGuiSettings)
                    ? false
                    : Intrinsics.areEqual(this.modules, var2.modules);
        }
    }

    @NotNull
    public String toString() {
        return "RuntimeSnapshot(clickGuiSettings="
                + this.clickGuiSettings
                + ", modules="
                + this.modules
                + ")";
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull List<ConfigManagerSettingUpdate> var1,
            @NotNull List<ConfigManagerModuleUpdate> var2) {

        Intrinsics.checkNotNullParameter(var1, "clickGuiSettings");
        Intrinsics.checkNotNullParameter(var2, "modules");

        return null;
    }

    private ConfigManagerRuntimeSnapshot(
            ConstructorPrelude1 constructorPrelude,
            @NotNull List<ConfigManagerSettingUpdate> var1,
            @NotNull List<ConfigManagerModuleUpdate> var2) {
        super();
        this.clickGuiSettings = var1;
        this.modules = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ConfigManagerRuntimeSnapshot copy$default(
            ConfigManagerRuntimeSnapshot configManagerRuntimeSnapshot,
            List list,
            List list2,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            list = configManagerRuntimeSnapshot.clickGuiSettings;
        }
        if ((n & 2) != 0) {
            list2 = configManagerRuntimeSnapshot.modules;
        }
        return configManagerRuntimeSnapshot.copy(list, list2);
    }
}
