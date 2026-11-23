package kotakbaz.rain.ui.menu.layout;

import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class PanelPageStateRenderState {
    @Nullable private final CategoryPage previousPage;
    private final float activePageOffset;
    private final boolean switching;
    private final float progress;
    private final float pageOffset;
    @NotNull private final CategoryPage currentPage;

    public final float previousAlpha(float var1) {
        return var1 * (1.0F - this.progress);
    }

    public final float component6() {
        return this.activePageOffset;
    }

    @NotNull
    public final CategoryPage component1() {
        return this.currentPage;
    }

    public final float currentAlpha(float var1) {
        return var1 * (this.switching ? this.progress : 1.0F);
    }

    public final float getPageOffset() {
        return this.pageOffset;
    }

    @NotNull
    public final CategoryPage getCurrentPage() {
        return this.currentPage;
    }

    public final float component4() {
        return this.progress;
    }

    @Nullable
    public final CategoryPage getPreviousPage() {
        return this.previousPage;
    }

    public final float getProgress() {
        return this.progress;
    }

    @NotNull
    public final PanelPageStateRenderState copy(
            @NotNull CategoryPage var1,
            @Nullable CategoryPage var2,
            boolean var3,
            float var4,
            float var5,
            float var6) {
        Intrinsics.checkNotNullParameter(var1, "currentPage");
        return new PanelPageStateRenderState(var1, var2, var3, var4, var5, var6);
    }

    public final boolean getSwitching() {
        return this.switching;
    }

    public int hashCode() {
        int var1 = this.currentPage.hashCode();
        var1 = var1 * 31 + (this.previousPage == null ? 0 : this.previousPage.hashCode());
        var1 = var1 * 31 + Boolean.hashCode(this.switching);
        var1 = var1 * 31 + Float.hashCode(this.progress);
        var1 = var1 * 31 + Float.hashCode(this.pageOffset);
        return var1 * 31 + Float.hashCode(this.activePageOffset);
    }

    public PanelPageStateRenderState(
            @NotNull CategoryPage var1,
            @Nullable CategoryPage var2,
            boolean var3,
            float var4,
            float var5,
            float var6) {
        this(
                prepareConstructor1(var1, var2, var3, var4, var5, var6),
                var1,
                var2,
                var3,
                var4,
                var5,
                var6);
    }

    public final boolean component3() {
        return this.switching;
    }

    public final float getActivePageOffset() {
        return this.activePageOffset;
    }

    public final float component5() {
        return this.pageOffset;
    }

    public boolean equals(@Nullable Object var1) {
        if (this == var1) {
            return true;
        } else if (!(var1 instanceof PanelPageStateRenderState var2)) {
            return false;
        } else if (this.currentPage != var2.currentPage) {
            return false;
        } else if (this.previousPage != var2.previousPage) {
            return false;
        } else if (this.switching != var2.switching) {
            return false;
        } else if (Float.compare(this.progress, var2.progress) != 0) {
            return false;
        } else {
            return Float.compare(this.pageOffset, var2.pageOffset) != 0
                    ? false
                    : Float.compare(this.activePageOffset, var2.activePageOffset) == 0;
        }
    }

    @Nullable
    public final CategoryPage component2() {
        return this.previousPage;
    }

    @NotNull
    public String toString() {
        return ""
                + this.currentPage
                + this.previousPage
                + this.switching
                + this.progress
                + this.pageOffset
                + this.activePageOffset;
    }

    private static final class ConstructorPrelude1 {}

    private static ConstructorPrelude1 prepareConstructor1(
            @NotNull CategoryPage var1,
            @Nullable CategoryPage var2,
            boolean var3,
            float var4,
            float var5,
            float var6) {

        Intrinsics.checkNotNullParameter(var1, "currentPage");

        return null;
    }

    private PanelPageStateRenderState(
            ConstructorPrelude1 constructorPrelude,
            @NotNull CategoryPage var1,
            @Nullable CategoryPage var2,
            boolean var3,
            float var4,
            float var5,
            float var6) {
        super();
        this.currentPage = var1;
        this.previousPage = var2;
        this.switching = var3;
        this.progress = var4;
        this.pageOffset = var5;
        this.activePageOffset = var6;
    }

    // Restored omitted declarations from the independently decompiled class.
    public static /* synthetic */ PanelPageStateRenderState copy$default(
            PanelPageStateRenderState panelPageStateRenderState,
            CategoryPage categoryPage,
            CategoryPage categoryPage2,
            boolean bl,
            float f,
            float f2,
            float f3,
            int n,
            Object object) {
        if ((n & 1) != 0) {
            categoryPage = panelPageStateRenderState.currentPage;
        }
        if ((n & 2) != 0) {
            categoryPage2 = panelPageStateRenderState.previousPage;
        }
        if ((n & 4) != 0) {
            bl = panelPageStateRenderState.switching;
        }
        if ((n & 8) != 0) {
            f = panelPageStateRenderState.progress;
        }
        if ((n & 0x10) != 0) {
            f2 = panelPageStateRenderState.pageOffset;
        }
        if ((n & 0x20) != 0) {
            f3 = panelPageStateRenderState.activePageOffset;
        }
        return panelPageStateRenderState.copy(categoryPage, categoryPage2, bl, f, f2, f3);
    }
}
