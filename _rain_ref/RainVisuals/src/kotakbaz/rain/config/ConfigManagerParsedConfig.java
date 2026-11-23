package kotakbaz.rain.config;

import kotakbaz.rain.social.cloud.CloudConfigOrigin;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class ConfigManagerParsedConfig {
    @NotNull private final String author;
    @NotNull private final List<ConfigManagerModuleUpdate> modules;
    @NotNull private final List<ConfigManagerSettingUpdate> clickGuiSettings;
    @Nullable private final CloudConfigOrigin cloudOrigin;
    private final int formatVersion;

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ConfigManagerParsedConfig var2)) {
            return false;
        } else if (this.formatVersion != var2.formatVersion) {
            return false;
        } else if (!Intrinsics.areEqual(this.author, var2.author)) {
            return false;
        } else if (!Intrinsics.areEqual(this.cloudOrigin, var2.cloudOrigin)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.clickGuiSettings, var2.clickGuiSettings)
                    ? false
                    : Intrinsics.areEqual(this.modules, var2.modules);
        }
    }

    @NotNull
    public final String component2() {
        return this.author;
    }

    public int hashCode() {
        int var1 = Integer.hashCode(this.formatVersion);
        var1 = var1 * 31 + this.author.hashCode();
        var1 = var1 * 31 + (this.cloudOrigin == null ? 0 : this.cloudOrigin.hashCode());
        var1 = var1 * 31 + this.clickGuiSettings.hashCode();
        return var1 * 31 + this.modules.hashCode();
    }

    public final int getFormatVersion() {
        return this.formatVersion;
    }

    @NotNull
    public final List<ConfigManagerModuleUpdate> component5() {
        return this.modules;
    }

    @Nullable
    public final CloudConfigOrigin component3() {
        return this.cloudOrigin;
    }

    @NotNull
    public final String getAuthor() {
        return this.author;
    }

    @NotNull
    public final List<ConfigManagerSettingUpdate> component4() {
        return this.clickGuiSettings;
    }

    @NotNull
    public final List<ConfigManagerSettingUpdate> getClickGuiSettings() {
        return this.clickGuiSettings;
    }

    @NotNull
    public final ConfigManagerParsedConfig copy(
            int var1,
            @NotNull String var2,
            @Nullable CloudConfigOrigin var3,
            @NotNull List<ConfigManagerSettingUpdate> var4,
            @NotNull List<ConfigManagerModuleUpdate> var5) {
        Intrinsics.checkNotNullParameter(var2, "author");
        Intrinsics.checkNotNullParameter(var4, "clickGuiSettings");
        Intrinsics.checkNotNullParameter(var5, "modules");
        return new ConfigManagerParsedConfig(var1, var2, var3, var4, var5);
    }

    @NotNull
    public String toString() {
        return "ParsedConfig(formatVersion="
                + this.formatVersion
                + ", author="
                + this.author
                + ", cloudOrigin="
                + this.cloudOrigin
                + ", clickGuiSettings="
                + this.clickGuiSettings
                + ", modules="
                + this.modules
                + ")";
    }

    public ConfigManagerParsedConfig(
            int var1,
            @NotNull String var2,
            @Nullable CloudConfigOrigin var3,
            @NotNull List<ConfigManagerSettingUpdate> var4,
            @NotNull List<ConfigManagerModuleUpdate> var5) {
        this(prepareConstructor1(var1, var2, var3, var4, var5), var1, var2, var3, var4, var5);
    }

    @NotNull
    public final List<ConfigManagerModuleUpdate> getModules() {
        return this.modules;
    }

    public final int component1() {
        return this.formatVersion;
    }

    @Nullable
    public final CloudConfigOrigin getCloudOrigin() {
        return this.cloudOrigin;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            int var1,
            @NotNull String var2,
            @Nullable CloudConfigOrigin var3,
            @NotNull List<ConfigManagerSettingUpdate> var4,
            @NotNull List<ConfigManagerModuleUpdate> var5) {

        Intrinsics.checkNotNullParameter(var2, "author");
        Intrinsics.checkNotNullParameter(var4, "clickGuiSettings");
        Intrinsics.checkNotNullParameter(var5, "modules");

        return null;
    }

    private ConfigManagerParsedConfig(
            ConstructorPrelude1 constructorPrelude,
            int var1,
            @NotNull String var2,
            @Nullable CloudConfigOrigin var3,
            @NotNull List<ConfigManagerSettingUpdate> var4,
            @NotNull List<ConfigManagerModuleUpdate> var5) {
        super();
        this.formatVersion = var1;
        this.author = var2;
        this.cloudOrigin = var3;
        this.clickGuiSettings = var4;
        this.modules = var5;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ConfigManagerParsedConfig copy$default(
            ConfigManagerParsedConfig configManagerParsedConfig,
            int n,
            String string,
            CloudConfigOrigin cloudConfigOrigin,
            List list,
            List list2,
            int n2,
            Object object) {
        if ((n2 & 1) != 0) {
            n = configManagerParsedConfig.formatVersion;
        }
        if ((n2 & 2) != 0) {
            string = configManagerParsedConfig.author;
        }
        if ((n2 & 4) != 0) {
            cloudConfigOrigin = configManagerParsedConfig.cloudOrigin;
        }
        if ((n2 & 8) != 0) {
            list = configManagerParsedConfig.clickGuiSettings;
        }
        if ((n2 & 0x10) != 0) {
            list2 = configManagerParsedConfig.modules;
        }
        return configManagerParsedConfig.copy(n, string, cloudConfigOrigin, list, list2);
    }
}
