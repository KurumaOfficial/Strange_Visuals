package kotakbaz.rain.config;

import kotakbaz.rain.module.ClientModule;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class ConfigManagerModuleUpdate {
    @NotNull private final List<ConfigManagerSettingUpdate> settings;
    @NotNull private final ClientModule module;
    @Nullable private final Boolean enabled;
    @Nullable private final Integer key;

    @NotNull
    public final ConfigManagerModuleUpdate copy(
            @NotNull ClientModule var1,
            @Nullable Integer var2,
            @Nullable Boolean var3,
            @NotNull List<ConfigManagerSettingUpdate> var4) {
        Intrinsics.checkNotNullParameter(var1, "module");
        Intrinsics.checkNotNullParameter(var4, "settings");
        return new ConfigManagerModuleUpdate(var1, var2, var3, var4);
    }

    @NotNull
    public final ClientModule component1() {
        return this.module;
    }

    public ConfigManagerModuleUpdate(
            @NotNull ClientModule var1,
            @Nullable Integer var2,
            @Nullable Boolean var3,
            @NotNull List<ConfigManagerSettingUpdate> var4) {
        this(prepareConstructor1(var1, var2, var3, var4), var1, var2, var3, var4);
    }

    @NotNull
    public String toString() {
        return "ModuleUpdate(module="
                + this.module
                + ", key="
                + this.key
                + ", enabled="
                + this.enabled
                + ", settings="
                + this.settings
                + ")";
    }

    @Nullable
    public final Boolean component3() {
        return this.enabled;
    }

    public int hashCode() {
        int var1 = this.module.hashCode();
        var1 = var1 * 31 + (this.key == null ? 0 : this.key.hashCode());
        var1 = var1 * 31 + (this.enabled == null ? 0 : this.enabled.hashCode());
        return var1 * 31 + this.settings.hashCode();
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ConfigManagerModuleUpdate var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.module, var2.module)) {
            return false;
        } else if (!Intrinsics.areEqual(this.key, var2.key)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.enabled, var2.enabled)
                    ? false
                    : Intrinsics.areEqual(this.settings, var2.settings);
        }
    }

    @NotNull
    public final List<ConfigManagerSettingUpdate> component4() {
        return this.settings;
    }

    @NotNull
    public final ClientModule getModule() {
        return this.module;
    }

    @Nullable
    public final Integer getKey() {
        return this.key;
    }

    @Nullable
    public final Integer component2() {
        return this.key;
    }

    @NotNull
    public final List<ConfigManagerSettingUpdate> getSettings() {
        return this.settings;
    }

    @Nullable
    public final Boolean getEnabled() {
        return this.enabled;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull ClientModule var1,
            @Nullable Integer var2,
            @Nullable Boolean var3,
            @NotNull List<ConfigManagerSettingUpdate> var4) {

        Intrinsics.checkNotNullParameter(var1, "module");
        Intrinsics.checkNotNullParameter(var4, "settings");

        return null;
    }

    private ConfigManagerModuleUpdate(
            ConstructorPrelude1 constructorPrelude,
            @NotNull ClientModule var1,
            @Nullable Integer var2,
            @Nullable Boolean var3,
            @NotNull List<ConfigManagerSettingUpdate> var4) {
        super();
        this.module = var1;
        this.key = var2;
        this.enabled = var3;
        this.settings = var4;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ConfigManagerModuleUpdate copy$default(
            ConfigManagerModuleUpdate configManagerModuleUpdate,
            ClientModule clientModule,
            Integer n,
            Boolean bl,
            List list,
            int n2,
            Object object) {
        if ((n2 & 1) != 0) {
            clientModule = configManagerModuleUpdate.module;
        }
        if ((n2 & 2) != 0) {
            n = configManagerModuleUpdate.key;
        }
        if ((n2 & 4) != 0) {
            bl = configManagerModuleUpdate.enabled;
        }
        if ((n2 & 8) != 0) {
            list = configManagerModuleUpdate.settings;
        }
        return configManagerModuleUpdate.copy(clientModule, n, bl, list);
    }
}
