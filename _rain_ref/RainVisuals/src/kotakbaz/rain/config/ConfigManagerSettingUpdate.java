package kotakbaz.rain.config;

import kotakbaz.rain.setting.Setting;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ConfigManagerSettingUpdate {
    @NotNull private final Setting<?> setting;
    @NotNull private final Object value;

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ConfigManagerSettingUpdate var2)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.setting, var2.setting)
                    ? false
                    : Intrinsics.areEqual(this.value, var2.value);
        }
    }

    public ConfigManagerSettingUpdate(@NotNull Setting<?> var1, @NotNull Object var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    @NotNull
    public final Setting<?> getSetting() {
        return this.setting;
    }

    @NotNull
    public final Object component2() {
        return this.value;
    }

    @NotNull
    public final Object getValue() {
        return this.value;
    }

    @NotNull
    public final Setting<?> component1() {
        return this.setting;
    }

    @NotNull
    public String toString() {
        return "SettingUpdate(setting=" + this.setting + ", value=" + this.value + ")";
    }

    public int hashCode() {
        int var1 = this.setting.hashCode();
        return var1 * 31 + this.value.hashCode();
    }

    @NotNull
    public final ConfigManagerSettingUpdate copy(@NotNull Setting<?> var1, @NotNull Object var2) {
        Intrinsics.checkNotNullParameter(var1, "setting");
        Intrinsics.checkNotNullParameter(var2, "value");
        return new ConfigManagerSettingUpdate(var1, var2);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull Setting<?> var1, @NotNull Object var2) {

        Intrinsics.checkNotNullParameter(var1, "setting");
        Intrinsics.checkNotNullParameter(var2, "value");

        return null;
    }

    private ConfigManagerSettingUpdate(
            ConstructorPrelude1 constructorPrelude,
            @NotNull Setting<?> var1,
            @NotNull Object var2) {
        super();
        this.setting = var1;
        this.value = var2;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ConfigManagerSettingUpdate copy$default(
            ConfigManagerSettingUpdate configManagerSettingUpdate,
            Setting settingValue2,
            Object object,
            int n,
            Object object2) {
        if ((n & 1) != 0) {
            settingValue2 = configManagerSettingUpdate.setting;
        }
        if ((n & 2) != 0) {
            object = configManagerSettingUpdate.value;
        }
        return configManagerSettingUpdate.copy(settingValue2, object);
    }
}
