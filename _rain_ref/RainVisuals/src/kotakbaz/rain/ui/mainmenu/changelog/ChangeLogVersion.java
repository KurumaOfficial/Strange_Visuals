package kotakbaz.rain.ui.mainmenu.changelog;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public final class ChangeLogVersion {
    @NotNull private final String version;
    @NotNull private final List<ChangeLogItem> items;

    public ChangeLogVersion(@NotNull String var1, @NotNull ChangeLogItem... var2) {
        this(prepareConstructor1(var1, var2), var1, var2);
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    public final List<ChangeLogItem> getItems() {
        return this.items;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull String var1, @NotNull ChangeLogItem... var2) {

        Intrinsics.checkNotNullParameter(var1, "version");
        Intrinsics.checkNotNullParameter(var2, "entries");

        return null;
    }

    private ChangeLogVersion(
            ConstructorPrelude1 constructorPrelude,
            @NotNull String var1,
            @NotNull ChangeLogItem... var2) {
        super();
        this.version = var1;
        this.items = ArraysKt.asList(var2);
    }
}
