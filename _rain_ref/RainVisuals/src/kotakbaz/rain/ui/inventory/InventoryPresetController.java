package kotakbaz.rain.ui.inventory;

import kotakbaz.rain.config.LocalConfigStorage;
import kotakbaz.rain.inventory.InventoryLayoutManager;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

import net.minecraft.registry.RegistryWrapper.WrapperLookup;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public final class InventoryPresetController {
    @Nullable private static String selectedName;
    @NotNull public static final InventoryPresetController INSTANCE;
    @NotNull private static final List<InventoryPresetCard> cards;

    public final void clearSelection() {
        selectedName = null;
    }

    private InventoryPresetController() {}

    public final boolean add(
            @NotNull String var1, @NotNull InventorySnapshot var2, @NotNull WrapperLookup var3) {
        Intrinsics.checkNotNullParameter(var1, "name");
        Intrinsics.checkNotNullParameter(var2, "snapshot");
        Intrinsics.checkNotNullParameter(var3, "registries");
        Iterable var4 = (Iterable) cards;
        boolean var5 = false;
        boolean var10000;
        if (var4 instanceof Collection && ((Collection) var4).isEmpty()) {
            var10000 = false;
        } else {
            Iterator var6 = var4.iterator();

            while (true) {
                if (!var6.hasNext()) {
                    var10000 = false;
                    break;
                }

                Object var7 = var6.next();
                InventoryPresetCard var8 = (InventoryPresetCard) var7;
                boolean var9 = false;
                if (StringsKt.equals(var8.getName(), var1, true)) {
                    var10000 = true;
                    break;
                }
            }
        }

        if (var10000) {
            return false;
        }

        InventoryPreset var11 = LocalConfigStorage.INSTANCE.save(var1, var2, var3);
        if (var11 == null) {
            return false;
        }

        InventoryPreset var10 = var11;
        ((Collection) cards).add(new InventoryPresetCard(var10));
        return true;
    }

    public final void toggle(@NotNull InventoryPresetCard var1) {
        Intrinsics.checkNotNullParameter(var1, "card");
        if (Intrinsics.areEqual(selectedName, var1.getName())) {
            InventoryLayoutManager.INSTANCE.unload();
        } else {
            selectedName = var1.getName();
            InventoryLayoutManager.INSTANCE.load(var1.getSnapshot());
        }
    }

    public final boolean delete(int var1) {
        InventoryPresetCard var2 = (InventoryPresetCard) cards.get(var1);
        if (!LocalConfigStorage.INSTANCE.delete(var2.getId())) {
            return false;
        }

        if (Intrinsics.areEqual(selectedName, var2.getName())) {
            InventoryLayoutManager.INSTANCE.unload();
        }

        cards.remove(var1);
        return true;
    }

    @NotNull
    public final List<InventoryPresetCard> getCards() {
        return cards;
    }

    public final void reload(@NotNull WrapperLookup var1) {
        Intrinsics.checkNotNullParameter(var1, "registries");
        cards.clear();
        Collection var2 = (Collection) cards;
        Iterable var3 = (Iterable) LocalConfigStorage.INSTANCE.loadAll(var1);
        boolean var4 = false;
        Iterable var5 = var3;
        Collection var6 =
                (Collection) (new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10)));
        boolean var7 = false;

        for (Object var9 : var5) {
            InventoryPreset var10 = (InventoryPreset) var9;
            Collection var12 = var6;
            boolean var11 = false;
            var12.add(new InventoryPresetCard(var10));
        }

        var3 = (Iterable & List) var6;
        CollectionsKt.addAll(var2, var3);
        var3 = (Iterable) cards;
        var4 = false;
        Iterator var17 = var3.iterator();

        Object var10000;
        while (true) {
            if (var17.hasNext()) {
                Object var18 = var17.next();
                InventoryPresetCard var19 = (InventoryPresetCard) var18;
                boolean var20 = false;
                if (!Intrinsics.areEqual(var19.getName(), selectedName)) {
                    continue;
                }

                var10000 = var18;
                break;
            }

            var10000 = null;
            break;
        }

        InventoryPresetCard var13 = (InventoryPresetCard) var10000;
        if (var13 == null) {
            InventoryLayoutManager.INSTANCE.unload();
        } else {
            InventoryLayoutManager.INSTANCE.load(var13.getSnapshot());
        }
    }

    @Nullable
    public final String getSelectedName() {
        return selectedName;
    }

    static {
        INSTANCE = new InventoryPresetController();
        cards = (List<InventoryPresetCard>) (new ArrayList());
    }
}
