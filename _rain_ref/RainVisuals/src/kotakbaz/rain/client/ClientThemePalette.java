package kotakbaz.rain.client;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.awt.Color;

public final class ClientThemePalette {
    @NotNull private final Color icon;
    @NotNull private final Color panel;
    @NotNull private final Color header;
    @NotNull private final Color accent;
    @NotNull private final Color shadow;
    @NotNull private final Color title;
    @NotNull private final Color value;

    @NotNull
    public final Color getAccent() {
        return this.accent;
    }

    @NotNull
    public final Color component3() {
        return this.header;
    }

    @NotNull
    public final Color getTitle() {
        return this.title;
    }

    @NotNull
    public String toString() {
        return ""
                + this.accent
                + this.panel
                + this.header
                + this.title
                + this.value
                + this.icon
                + this.shadow;
    }

    @NotNull
    public final ClientThemePalette copy(
            @NotNull Color var1,
            @NotNull Color var2,
            @NotNull Color var3,
            @NotNull Color var4,
            @NotNull Color var5,
            @NotNull Color var6,
            @NotNull Color var7) {
        Intrinsics.checkNotNullParameter(var1, "accent");
        Intrinsics.checkNotNullParameter(var2, "panel");
        Intrinsics.checkNotNullParameter(var3, "header");
        Intrinsics.checkNotNullParameter(var4, "title");
        Intrinsics.checkNotNullParameter(var5, "value");
        Intrinsics.checkNotNullParameter(var6, "icon");
        Intrinsics.checkNotNullParameter(var7, "shadow");
        return new ClientThemePalette(var1, var2, var3, var4, var5, var6, var7);
    }

    @NotNull
    public final Color component6() {
        return this.icon;
    }

    @NotNull
    public final Color component7() {
        return this.shadow;
    }

    @NotNull
    public final Color component5() {
        return this.value;
    }

    @NotNull
    public final Color getHeader() {
        return this.header;
    }

    @NotNull
    public final Color component1() {
        return this.accent;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof ClientThemePalette var2)) {
            return false;
        } else if (!Intrinsics.areEqual(this.accent, var2.accent)) {
            return false;
        } else if (!Intrinsics.areEqual(this.panel, var2.panel)) {
            return false;
        } else if (!Intrinsics.areEqual(this.header, var2.header)) {
            return false;
        } else if (!Intrinsics.areEqual(this.title, var2.title)) {
            return false;
        } else if (!Intrinsics.areEqual(this.value, var2.value)) {
            return false;
        } else {
            return !Intrinsics.areEqual(this.icon, var2.icon)
                    ? false
                    : Intrinsics.areEqual(this.shadow, var2.shadow);
        }
    }

    @NotNull
    public final Color component4() {
        return this.title;
    }

    @NotNull
    public final Color getValue() {
        return this.value;
    }

    @NotNull
    public final Color getIcon() {
        return this.icon;
    }

    @NotNull
    public final Color component2() {
        return this.panel;
    }

    @NotNull
    public final Color getShadow() {
        return this.shadow;
    }

    public int hashCode() {
        int var1 = this.accent.hashCode();
        var1 = var1 * 31 + this.panel.hashCode();
        var1 = var1 * 31 + this.header.hashCode();
        var1 = var1 * 31 + this.title.hashCode();
        var1 = var1 * 31 + this.value.hashCode();
        var1 = var1 * 31 + this.icon.hashCode();
        return var1 * 31 + this.shadow.hashCode();
    }

    @NotNull
    public final Color getPanel() {
        return this.panel;
    }

    public ClientThemePalette(
            @NotNull Color var1,
            @NotNull Color var2,
            @NotNull Color var3,
            @NotNull Color var4,
            @NotNull Color var5,
            @NotNull Color var6,
            @NotNull Color var7) {
        this(
                prepareConstructor1(var1, var2, var3, var4, var5, var6, var7),
                var1,
                var2,
                var3,
                var4,
                var5,
                var6,
                var7);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull Color var1,
            @NotNull Color var2,
            @NotNull Color var3,
            @NotNull Color var4,
            @NotNull Color var5,
            @NotNull Color var6,
            @NotNull Color var7) {

        Intrinsics.checkNotNullParameter(var1, "accent");
        Intrinsics.checkNotNullParameter(var2, "panel");
        Intrinsics.checkNotNullParameter(var3, "header");
        Intrinsics.checkNotNullParameter(var4, "title");
        Intrinsics.checkNotNullParameter(var5, "value");
        Intrinsics.checkNotNullParameter(var6, "icon");
        Intrinsics.checkNotNullParameter(var7, "shadow");

        return null;
    }

    private ClientThemePalette(
            ConstructorPrelude1 constructorPrelude,
            @NotNull Color var1,
            @NotNull Color var2,
            @NotNull Color var3,
            @NotNull Color var4,
            @NotNull Color var5,
            @NotNull Color var6,
            @NotNull Color var7) {
        super();
        this.accent = var1;
        this.panel = var2;
        this.header = var3;
        this.title = var4;
        this.value = var5;
        this.icon = var6;
        this.shadow = var7;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ ClientThemePalette copy$default(
            ClientThemePalette clientThemePalette,
            Color color,
            Color color2,
            Color color3,
            Color color4,
            Color color5,
            Color color6,
            Color color7,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            color = clientThemePalette.accent;
        }
        if ((n & 2) != 0) {
            color2 = clientThemePalette.panel;
        }
        if ((n & 4) != 0) {
            color3 = clientThemePalette.header;
        }
        if ((n & 8) != 0) {
            color4 = clientThemePalette.title;
        }
        if ((n & 0x10) != 0) {
            color5 = clientThemePalette.value;
        }
        if ((n & 0x20) != 0) {
            color6 = clientThemePalette.icon;
        }
        if ((n & 0x40) != 0) {
            color7 = clientThemePalette.shadow;
        }
        return clientThemePalette.copy(color, color2, color3, color4, color5, color6, color7);
    }
}
