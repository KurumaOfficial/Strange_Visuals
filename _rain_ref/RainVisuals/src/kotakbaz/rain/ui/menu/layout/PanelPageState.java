package kotakbaz.rain.ui.menu.layout;

import kotakbaz.rain.module.ModuleCategory;
import kotakbaz.rain.ui.animation.AnimationUtil;
import kotakbaz.rain.ui.animation.Easings;
import kotakbaz.rain.ui.animation.easing.StandardDecelerateEasingAdapter;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class PanelPageState {
    @NotNull private CategoryPage currentPage;
    @Nullable private CategoryPage previousPage;
    @NotNull private final AnimationUtil animation = new AnimationUtil(1.0f);
    private int switchDirection;

    @NotNull
    private final Map<CategoryPage, ModuleCategory> rememberedSelections = new LinkedHashMap();

    public final void selectPage(
            @NotNull CategoryPage categoryPage, int n, @Nullable ModuleCategory moduleCategory) {
        Intrinsics.checkNotNullParameter((Object) categoryPage, "page");
        if (categoryPage == this.currentPage) {
            return;
        }
        this.remember(moduleCategory);
        this.previousPage = this.currentPage;
        this.switchDirection =
                n != 0
                        ? RangesKt.coerceIn(n, -1, 1)
                        : Intrinsics.compare(categoryPage.ordinal(), this.currentPage.ordinal());
        AnimationUtil.animate$default(this.animation, 0.0f, 0.0f, null, 4, null);
        this.currentPage = categoryPage;
    }

    @NotNull
    public final ModuleCategory selectCategory(@NotNull ModuleCategory moduleCategory) {
        Intrinsics.checkNotNullParameter(moduleCategory, "category");
        ModuleCategory moduleCategory2 = moduleCategory.defaultSelection();
        this.remember(moduleCategory2);
        this.selectedPage(moduleCategory2);
        return moduleCategory2;
    }

    public final int selectedPage(@Nullable ModuleCategory moduleCategory) {
        if (moduleCategory != null) {
            this.currentPage = CategoryPage.Companion.of(moduleCategory);
        }
        return this.currentPage.ordinal();
    }

    public static /* synthetic */ List visibleCategories$default(
            PanelPageState panelPageState, CategoryPage categoryPage, int n, Object object) {
        if ((n & 1) != 0) {
            categoryPage = panelPageState.currentPage;
        }
        return panelPageState.visibleCategories(categoryPage);
    }

    @NotNull
    public final PanelPageStateRenderState update(float f) {
        boolean bl;
        Easings easings = Easings.INSTANCE;
        float f2 =
                this.animation.animate(1.0f, 130.0f, new StandardDecelerateEasingAdapter(easings));
        boolean bl2 = bl = this.previousPage != null && f2 < 0.999f;
        if (!bl) {
            this.previousPage = null;
            this.switchDirection = 0;
        }
        float f3 = -(10.0f + f * 0.5f) * (float) this.switchDirection;
        float f4 = bl ? -f3 * (1.0f - f2) : 0.0f;
        return new PanelPageStateRenderState(this.currentPage, this.previousPage, bl, f2, f3, f4);
    }

    public final void remember(@Nullable ModuleCategory moduleCategory) {
        if (moduleCategory == null) {
            return;
        }
        this.rememberedSelections.put(CategoryPage.Companion.of(moduleCategory), moduleCategory);
    }

    @NotNull
    public final ModuleCategory rememberedSelection(@NotNull CategoryPage categoryPage) {
        Intrinsics.checkNotNullParameter((Object) categoryPage, "page");
        ModuleCategory moduleCategory = this.rememberedSelections.get((Object) categoryPage);
        if (moduleCategory == null) {
            moduleCategory = CollectionsKt.first(categoryPage.getCategories()).defaultSelection();
        }
        return moduleCategory;
    }

    @Nullable
    public final CategoryPage getPreviousPage() {
        return this.previousPage;
    }

    public final int pageCount() {
        return CategoryPage.getEntries().size();
    }

    @NotNull
    public final List<ModuleCategory> visibleCategories(@NotNull CategoryPage categoryPage) {
        Intrinsics.checkNotNullParameter((Object) categoryPage, "page");
        return categoryPage.visibleCategories(this.rememberedSelections.get((Object) categoryPage));
    }

    @NotNull
    public final CategoryPage getCurrentPage() {
        return this.currentPage;
    }

    public final void reset() {
        AnimationUtil.animate$default(this.animation, 1.0f, 0.0f, null, 4, null);
        this.previousPage = null;
        this.switchDirection = 0;
    }

    public PanelPageState() {
        super();
        this.currentPage = CategoryPage.MAIN;
    }
}
