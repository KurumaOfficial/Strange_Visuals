package kotakbaz.rain.inventory;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

import net.minecraft.item.ItemStack;

public final class InventorySorterRegistryNameAdapter extends FunctionReferenceImpl
        implements Function1 {

    public final String invoke(ItemStack itemStack) {
        Intrinsics.checkNotNullParameter(itemStack, "p0");
        return InventorySorter.access$registryName((InventorySorter) this.receiver, itemStack);
    }

    public InventorySorterRegistryNameAdapter(Object object) {
        super(
                1,
                object,
                InventorySorter.class,
                "registryName",
                "registryName(Lnet/minecraft/world/item/ItemStack;)Ljava/lang/String;",
                0);
    }

    // Existing JVM bridge; exact instructions checked before export.
    public java.lang.Object invoke(java.lang.Object p0) {
        return this.invoke(((net.minecraft.item.ItemStack) p0));
    }
}
