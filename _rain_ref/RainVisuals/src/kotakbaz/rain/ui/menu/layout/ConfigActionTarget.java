package kotakbaz.rain.ui.menu.layout;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ConfigActionTarget {
    @NotNull private final String configName;
    @NotNull private final ConfigActionRect bounds;

    @NotNull
    public final String getConfigName() {
        return this.configName;
    }

    public int hashCode() {
        int var1 = this.configName.hashCode();
        return var1 * 31 + this.bounds.hashCode();
    }

    @NotNull
    public final ConfigActionRect component2() {
        return this.bounds;
    }

    public ConfigActionTarget(@NotNull String var1, @NotNull ConfigActionRect var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    @NotNull
    public final ConfigActionTarget copy(@NotNull String var1, @NotNull ConfigActionRect var2) {
        Intrinsics.checkNotNullParameter(var1, "configName");
        Intrinsics.checkNotNullParameter(var2, "bounds");
        return new ConfigActionTarget(var1, var2);
    }

    @NotNull
    public String toString() {
        return this.configName + this.bounds;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ConfigActionTarget var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.configName, var2.configName)
                    ? false
                    : Intrinsics.areEqual(this.bounds, var2.bounds);
        }
    }

    @NotNull
    public final ConfigActionRect getBounds() {
        return this.bounds;
    }

    @NotNull
    public final String component1() {
        return this.configName;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, @NotNull ConfigActionRect var2) {

        Intrinsics.checkNotNullParameter(var1, "configName");
        Intrinsics.checkNotNullParameter(var2, "bounds");

        return null;
    }

    private ConfigActionTarget(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull ConfigActionRect var2) {
        super();
        this.configName = var1;
        this.bounds = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ConfigActionTarget copy$default(
            ConfigActionTarget configActionTarget,
            String string,
            ConfigActionRect configActionRect,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = configActionTarget.configName;
        }
        if ((n & 2) != 0) {
            configActionRect = configActionTarget.bounds;
        }
        return configActionTarget.copy(string, configActionRect);
    }
}
