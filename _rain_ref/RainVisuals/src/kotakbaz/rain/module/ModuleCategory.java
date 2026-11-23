package kotakbaz.rain.module;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public final class ModuleCategory {
    @NotNull private final String desc;
    @NotNull private final String searchPlaceholder;
    private final boolean usesIcon2;
    @NotNull private final String icon;
    @NotNull private final String searchFieldIcon;
    private final boolean visible;
    @NotNull private final List<ModuleCategory> subcategories;
    @NotNull private final String name;

    @NotNull
    public final ModuleCategory copy(
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3,
            @NotNull String var4,
            @NotNull String var5,
            boolean var6,
            @NotNull List<ModuleCategory> var7,
            boolean var8) {
        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "icon");
        Intrinsics.checkNotNullParameter(var3, "desc");
        Intrinsics.checkNotNullParameter(var4, "searchPlaceholder");
        Intrinsics.checkNotNullParameter(var5, "searchFieldIcon");
        Intrinsics.checkNotNullParameter(var7, "subcategories");
        return new ModuleCategory(var1, var2, var3, var4, var5, var6, var7, var8);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getSearchFieldIcon() {
        return this.searchFieldIcon;
    }

    public int hashCode() {
        int var1 = this.name.hashCode();
        var1 = var1 * 31 + this.icon.hashCode();
        var1 = var1 * 31 + this.desc.hashCode();
        var1 = var1 * 31 + this.searchPlaceholder.hashCode();
        var1 = var1 * 31 + this.searchFieldIcon.hashCode();
        var1 = var1 * 31 + Boolean.hashCode(this.usesIcon2);
        var1 = var1 * 31 + this.subcategories.hashCode();
        return var1 * 31 + Boolean.hashCode(this.visible);
    }

    public ModuleCategory(
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3,
            @NotNull String var4,
            @NotNull String var5,
            boolean var6,
            @NotNull List<ModuleCategory> var7,
            boolean var8) {
        this(
                prepareConstructor1(var1, var2, var3, var4, var5, var6, var7, var8),
                var1,
                var2,
                var3,
                var4,
                var5,
                var6,
                var7,
                var8);
    }

    @NotNull
    public String toString() {
        return this.name
                + this.icon
                + this.desc
                + this.searchPlaceholder
                + this.searchFieldIcon
                + this.usesIcon2
                + this.subcategories
                + this.visible;
    }

    @NotNull
    public final ModuleCategory defaultSelection() {
        ModuleCategory var10000 = (ModuleCategory) CollectionsKt.firstOrNull(this.subcategories);
        if (var10000 == null) {
            var10000 = this;
        }

        return var10000;
    }

    @NotNull
    public final String component4() {
        return this.searchPlaceholder;
    }

    @NotNull
    public final String component5() {
        return this.searchFieldIcon;
    }

    public final boolean getUsesIcon2() {
        return this.usesIcon2;
    }

    public final boolean component8() {
        return this.visible;
    }

    @NotNull
    public final List<ModuleCategory> component7() {
        return this.subcategories;
    }

    public final boolean component6() {
        return this.usesIcon2;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final String component2() {
        return this.icon;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ModuleCategory var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
        } else if (!Intrinsics.areEqual(this.icon, var2.icon)) {
            return false;
        } else if (!Intrinsics.areEqual(this.desc, var2.desc)) {
            return false;
        } else if (!Intrinsics.areEqual(this.searchPlaceholder, var2.searchPlaceholder)) {
            return false;
        } else if (!Intrinsics.areEqual(this.searchFieldIcon, var2.searchFieldIcon)) {
            return false;
        } else if (this.usesIcon2 != var2.usesIcon2) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.subcategories, var2.subcategories)
                    ? false
                    : this.visible == var2.visible;
        }
    }

    @NotNull
    public final List<ModuleCategory> getSubcategories() {
        return this.subcategories;
    }

    @NotNull
    public final String getSearchPlaceholder() {
        return this.searchPlaceholder;
    }

    @NotNull
    public final String component3() {
        return this.desc;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    @NotNull
    public final String getDesc() {
        return this.desc;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3,
            @NotNull String var4,
            @NotNull String var5,
            boolean var6,
            @NotNull List<ModuleCategory> var7,
            boolean var8) {

        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "icon");
        Intrinsics.checkNotNullParameter(var3, "desc");
        Intrinsics.checkNotNullParameter(var4, "searchPlaceholder");
        Intrinsics.checkNotNullParameter(var5, "searchFieldIcon");
        Intrinsics.checkNotNullParameter(var7, "subcategories");

        return null;
    }

    private ModuleCategory(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull String var2,
            @NotNull String var3,
            @NotNull String var4,
            @NotNull String var5,
            boolean var6,
            @NotNull List<ModuleCategory> var7,
            boolean var8) {
        super();
        this.name = var1;
        this.icon = var2;
        this.desc = var3;
        this.searchPlaceholder = var4;
        this.searchFieldIcon = var5;
        this.usesIcon2 = var6;
        this.subcategories = var7;
        this.visible = var8;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ModuleCategory copy$default(
            ModuleCategory moduleCategory,
            String string,
            String string2,
            String string3,
            String string4,
            String string5,
            boolean bl,
            List list,
            boolean bl2,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            string = moduleCategory.name;
        }
        if ((n & 2) != 0) {
            string2 = moduleCategory.icon;
        }
        if ((n & 4) != 0) {
            string3 = moduleCategory.desc;
        }
        if ((n & 8) != 0) {
            string4 = moduleCategory.searchPlaceholder;
        }
        if ((n & 0x10) != 0) {
            string5 = moduleCategory.searchFieldIcon;
        }
        if ((n & 0x20) != 0) {
            bl = moduleCategory.usesIcon2;
        }
        if ((n & 0x40) != 0) {
            list = moduleCategory.subcategories;
        }
        if ((n & 0x80) != 0) {
            bl2 = moduleCategory.visible;
        }
        return moduleCategory.copy(string, string2, string3, string4, string5, bl, list, bl2);
    }

    public /* synthetic */ ModuleCategory(
            String string,
            String string2,
            String string3,
            String string4,
            String string5,
            boolean bl,
            List list,
            boolean bl2,
            int n,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                string,
                string2,
                string3,
                (((n & 8) != 0) ? (string4 = "Поиск..") : string4),
                (((n & 0x10) != 0) ? (string5 = "g") : string5),
                (((n & 0x20) != 0) ? (bl = false) : bl),
                (((n & 0x40) != 0) ? (list = CollectionsKt.emptyList()) : list),
                (((n & 0x80) != 0) ? (bl2 = true) : bl2));
    }
}
