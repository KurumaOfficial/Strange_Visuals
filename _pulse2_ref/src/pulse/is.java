package pulse;

import aethereal.NativeMethodLookup;
import java.util.Comparator;
import java.util.List;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

@io(
   a = true
)
public class is extends in implements jY {
   private static final int a = 250;
   private static final Comparator<ItemStack> b;
   private boolean c;
   private int d;
   private int g;
   private int h;
   private int i;
   private ItemStack j;
   private final List<ItemStack> k;
   private volatile BlockPos l;
   private volatile int m;

   public is() {
      this.compiled$init$5e8b4f60$1137();
   }

   public native boolean d();

   public native boolean a(int var1);

   @EventHandler
   public native void a(cf var1);

   private native boolean a(BlockPos var1);

   public native boolean e();

   private native int g();

   public native void f();

   @EventHandler
   public native void a(cr var1);

   private native int a(List<Slot> var1, ItemStack var2);

   private native boolean a(List<Slot> var1, int var2);

   private static native boolean a(ItemStack var0, ItemStack var1);

   private native List<Slot> b(AbstractContainerMenu var1);

   static {
      NativeMethodLookup.lookup(is.class, 1051);
      compiled$clinit$5e8b4f60();
   }
}
