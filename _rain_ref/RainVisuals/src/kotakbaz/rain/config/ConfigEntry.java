package kotakbaz.rain.config;

import kotakbaz.rain.social.cloud.CloudConfigOrigin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ConfigEntry {
    @Nullable private final CloudConfigOrigin cloudOrigin;
    @NotNull private final String name;
    @NotNull private final String author;

    @Nullable
    public final CloudConfigOrigin getCloudOrigin() {
        return this.cloudOrigin;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String getName() {
        return this.name;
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
    public final String getDisplayName() {
        CloudConfigOrigin var1 = this.cloudOrigin;
        if (var1 != null) {
            String var2 = var1.getCloudName();
            if (var2 != null) {
                String var4 = var2;
                String var5 = var4;
                boolean var6 = false;
                String var3 = !StringsKt.isBlank((CharSequence) var5) ? var4 : null;
                if (var3 != null) {
                    return var3;
                }
            }
        }

        return this.name;
    }

    public int hashCode() {
        int var1 = this.name.hashCode();
        var1 = var1 * 31 + this.author.hashCode();
        return var1 * 31 + (this.cloudOrigin == null ? 0 : this.cloudOrigin.hashCode());
    }

    public ConfigEntry(
            @NotNull String var1, @NotNull String var2, @Nullable CloudConfigOrigin var3) {
        this(prepareConstructor1(var1, var2, var3), var1, var2, var3);
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ConfigEntry var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.author, var2.author)
                    ? false
                    : Intrinsics.areEqual(this.cloudOrigin, var2.cloudOrigin);
        }
    }

    @NotNull
    public String toString() {
        return this.name + this.author + this.cloudOrigin;
    }

    @NotNull
    public final ConfigEntry copy(
            @NotNull String var1, @NotNull String var2, @Nullable CloudConfigOrigin var3) {
        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "author");
        return new ConfigEntry(var1, var2, var3);
    }

    @NotNull
    public final String component2() {
        return this.author;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, @NotNull String var2, @Nullable CloudConfigOrigin var3) {

        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "author");

        return null;
    }

    private ConfigEntry(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull String var2,
            @Nullable CloudConfigOrigin var3) {
        super();
        this.name = var1;
        this.author = var2;
        this.cloudOrigin = var3;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ConfigEntry copy$default(
            ConfigEntry configEntry,
            String string,
            String string2,
            CloudConfigOrigin cloudConfigOrigin,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = configEntry.name;
        }
        if ((n & 2) != 0) {
            string2 = configEntry.author;
        }
        if ((n & 4) != 0) {
            cloudConfigOrigin = configEntry.cloudOrigin;
        }
        return configEntry.copy(string, string2, cloudConfigOrigin);
    }

    public /* synthetic */ ConfigEntry(
            String string,
            String string2,
            CloudConfigOrigin cloudConfigOrigin,
            int n,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(string, string2, (((n & 4) != 0) ? (cloudConfigOrigin = null) : cloudConfigOrigin));
    }
}
