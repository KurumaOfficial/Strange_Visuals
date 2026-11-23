package kotakbaz.rain.ui.menu.component;

import kotakbaz.rain.ui.animation.AnimationUtil;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class EventCategoryComponentEventEntry {
    private final boolean highlighted;
    @NotNull private final AnimationUtil selectionAnimation;
    @NotNull private final String name;
    @NotNull private final String status;
    @NotNull private final String title;
    private final int anarchy;

    public final boolean component5() {
        return this.highlighted;
    }

    @NotNull
    public final String component3() {
        return this.name;
    }

    @NotNull
    public final AnimationUtil getSelectionAnimation() {
        return this.selectionAnimation;
    }

    public final boolean getHighlighted() {
        return this.highlighted;
    }

    @NotNull
    public final AnimationUtil component6() {
        return this.selectionAnimation;
    }

    public final int component1() {
        return this.anarchy;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String component4() {
        return this.status;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int var1 = Integer.hashCode(this.anarchy);
        var1 = var1 * 31 + this.title.hashCode();
        var1 = var1 * 31 + this.name.hashCode();
        var1 = var1 * 31 + this.status.hashCode();
        var1 = var1 * 31 + Boolean.hashCode(this.highlighted);
        return var1 * 31 + this.selectionAnimation.hashCode();
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof EventCategoryComponentEventEntry var2)) {
            return false;
        } else if (this.anarchy != var2.anarchy) {
            return false;
        } else if (!Intrinsics.areEqual(this.title, var2.title)) {
            return false;
        } else if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
        } else if (!Intrinsics.areEqual(this.status, var2.status)) {
            return false;
        } else {
            return this.highlighted != var2.highlighted
                    ? false
                    : Intrinsics.areEqual(this.selectionAnimation, var2.selectionAnimation);
        }
    }

    @NotNull
    public String toString() {
        return this.anarchy
                + this.title
                + this.name
                + this.status
                + this.highlighted
                + this.selectionAnimation;
    }

    public final int getAnarchy() {
        return this.anarchy;
    }

    @NotNull
    public final EventCategoryComponentEventEntry copy(
            int var1,
            @NotNull String var2,
            @NotNull String var3,
            @NotNull String var4,
            boolean var5,
            @NotNull AnimationUtil var6) {
        Intrinsics.checkNotNullParameter(var2, "title");
        Intrinsics.checkNotNullParameter(var3, "name");
        Intrinsics.checkNotNullParameter(var4, "status");
        Intrinsics.checkNotNullParameter(var6, "selectionAnimation");
        return new EventCategoryComponentEventEntry(var1, var2, var3, var4, var5, var6);
    }

    @NotNull
    public final String component2() {
        return this.title;
    }

    public EventCategoryComponentEventEntry(
            int var1,
            @NotNull String var2,
            @NotNull String var3,
            @NotNull String var4,
            boolean var5,
            @NotNull AnimationUtil var6) {
        this(
                prepareConstructor1(var1, var2, var3, var4, var5, var6),
                var1,
                var2,
                var3,
                var4,
                var5,
                var6);
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            int var1,
            @NotNull String var2,
            @NotNull String var3,
            @NotNull String var4,
            boolean var5,
            @NotNull AnimationUtil var6) {

        Intrinsics.checkNotNullParameter(var2, "title");
        Intrinsics.checkNotNullParameter(var3, "name");
        Intrinsics.checkNotNullParameter(var4, "status");
        Intrinsics.checkNotNullParameter(var6, "selectionAnimation");

        return null;
    }

    private EventCategoryComponentEventEntry(
            ConstructorPrelude1 constructorPrelude,
            int var1,
            @NotNull String var2,
            @NotNull String var3,
            @NotNull String var4,
            boolean var5,
            @NotNull AnimationUtil var6) {
        super();
        this.anarchy = var1;
        this.title = var2;
        this.name = var3;
        this.status = var4;
        this.highlighted = var5;
        this.selectionAnimation = var6;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ EventCategoryComponentEventEntry copy$default(
            EventCategoryComponentEventEntry eventCategoryComponentEventEntry,
            int n,
            String string,
            String string2,
            String string3,
            boolean bl,
            AnimationUtil animationUtil,
            int n2,
            Object object) {
        if ((n2 & 1) != 0) {
            n = eventCategoryComponentEventEntry.anarchy;
        }
        if ((n2 & 2) != 0) {
            string = eventCategoryComponentEventEntry.title;
        }
        if ((n2 & 4) != 0) {
            string2 = eventCategoryComponentEventEntry.name;
        }
        if ((n2 & 8) != 0) {
            string3 = eventCategoryComponentEventEntry.status;
        }
        if ((n2 & 0x10) != 0) {
            bl = eventCategoryComponentEventEntry.highlighted;
        }
        if ((n2 & 0x20) != 0) {
            animationUtil = eventCategoryComponentEventEntry.selectionAnimation;
        }
        return eventCategoryComponentEventEntry.copy(
                n, string, string2, string3, bl, animationUtil);
    }

    public /* synthetic */ EventCategoryComponentEventEntry(
            int n,
            String string,
            String string2,
            String string3,
            boolean bl,
            AnimationUtil animationUtil,
            int n2,
            DefaultConstructorMarker defaultConstructorMarker) {
        this(
                n,
                string,
                string2,
                string3,
                (((n2 & 0x10) != 0) ? (bl = false) : bl),
                (((n2 & 0x20) != 0)
                        ? (animationUtil = new AnimationUtil(0.0f, 1, null))
                        : animationUtil));
    }
}
