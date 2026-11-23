package kotakbaz.rain.ui.menu.layout;

import kotakbaz.rain.module.ModuleCategory;

import kotlin.jvm.internal.DefaultConstructorMarker;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CategoryPageCompanion {
    public /* synthetic */ CategoryPageCompanion(
            DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private CategoryPageCompanion() {
        super();
    }

    @NotNull
    public final CategoryPage of(@Nullable ModuleCategory moduleCategory) {
        CategoryPage categoryPage;
        Object v0;
        block3:
        {
            if (moduleCategory == null) {
                return CategoryPage.MAIN;
            }
            Iterable iterable = CategoryPage.getEntries();
            boolean bl = false;
            for (Object t : iterable) {
                CategoryPage categoryPage2 = (CategoryPage) ((Object) t);
                boolean bl2 = false;
                if (!categoryPage2.contains(moduleCategory)) continue;
                v0 = t;
                break block3;
            }
            v0 = null;
        }
        if ((categoryPage = (CategoryPage) v0) == null) {
            categoryPage = CategoryPage.MAIN;
        }
        return categoryPage;
    }
}
