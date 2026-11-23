package kotakbaz.rain.inventory;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.item.ItemStack;

public final class InventorySorterCategoryAdapter extends FunctionReferenceImpl
        implements Function1 {
    public InventorySorterCategoryAdapter(Object object) {
        super(
                1,
                object,
                InventorySorter.class,
                "category",
                "category(Lnet/minecraft/world/item/ItemStack;)I",
                0);
    }

    public final Integer invoke(ItemStack itemStack) {
        Intrinsics.checkNotNullParameter(itemStack, "p0");
        return InventorySorter.access$category((InventorySorter) this.receiver, itemStack);
    }

    // Existing JVM bridge; exact instructions checked before export.
    public java.lang.Object invoke(java.lang.Object p0) {
        return this.invoke(((net.minecraft.item.ItemStack) p0));
    }
}
