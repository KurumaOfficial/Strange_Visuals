package kotakbaz.rain.ui.menu.layout;

import kotakbaz.rain.module.ModuleCategories;
import kotakbaz.rain.module.ModuleCategory;

import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public enum CategoryPage {
    MAIN(
            CollectionsKt.listOf(
                    new ModuleCategory[] {
                        ModuleCategories.getRENDER(),
                        ModuleCategories.getPLAYER(),
                        ModuleCategories.getHUD(),
                        ModuleCategories.getCONFIGS()
                    })),
    CUSTOM(
            CollectionsKt.listOf(
                    new ModuleCategory[] {
                        ModuleCategories.getPOINTS(),
                        ModuleCategories.getFRIENDS(),
                        ModuleCategories.getEVENTS()
                    })),
    EXTRA(
            CollectionsKt.listOf(
                    new ModuleCategory[] {
                        ModuleCategories.getMODELS(), ModuleCategories.getCOSMETICS()
                    }));
    private static final EnumEntries $ENTRIES;
    @NotNull private final List<ModuleCategory> categories;
    @NotNull public static final CategoryPageCompanion Companion;

    private CategoryPage(List<ModuleCategory> list) {
        Iterable iterable = list;
        CategoryPage categoryPage = this;
        boolean bl = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList();
        boolean bl2 = false;
        for (Object t : iterable2) {
            ModuleCategory moduleCategory = (ModuleCategory) t;
            boolean bl3 = false;
            if (!moduleCategory.getVisible()) continue;
            collection.add(t);
        }
        this.categories = (List) collection;
    }

    @NotNull
    public final List<ModuleCategory> getCategories() {
        return this.categories;
    }

    @NotNull
    public static EnumEntries<CategoryPage> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final List<ModuleCategory> visibleCategories(@Nullable ModuleCategory moduleCategory) {
        Iterable iterable = this.categories;
        boolean bl = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList();
        boolean bl2 = false;
        for (Object t : iterable2) {
            Object object = (ModuleCategory) t;
            boolean bl3 = false;
            object =
                    Intrinsics.areEqual(object, moduleCategory)
                                    || CollectionsKt.contains(
                                            (Iterable) ((ModuleCategory) object).getSubcategories(),
                                            moduleCategory)
                            ? CollectionsKt.plus(
                                    (Collection) CollectionsKt.listOf(object),
                                    (Iterable) ((ModuleCategory) object).getSubcategories())
                            : CollectionsKt.listOf(object);
            CollectionsKt.addAll(collection, (Iterable) object);
        }
        return (List) collection;
    }

    public final boolean contains(@NotNull ModuleCategory moduleCategory) {
        Intrinsics.checkNotNullParameter(moduleCategory, "category");
        return this.categories.contains(moduleCategory) || this.parentOf(moduleCategory) != null;
    }

    @Nullable
    public final ModuleCategory parentOf(@NotNull ModuleCategory moduleCategory) {
        Object v0;
        block1:
        {
            Intrinsics.checkNotNullParameter(moduleCategory, "category");
            Iterable iterable = this.categories;
            boolean bl = false;
            for (Object t : iterable) {
                ModuleCategory moduleCategory2 = (ModuleCategory) t;
                boolean bl2 = false;
                if (!moduleCategory2.getSubcategories().contains(moduleCategory)) continue;
                v0 = t;
                break block1;
            }
            v0 = null;
        }
        return (ModuleCategory) v0;
    }

    static {
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[]) values());
        Companion = new CategoryPageCompanion(null);
    }
}
