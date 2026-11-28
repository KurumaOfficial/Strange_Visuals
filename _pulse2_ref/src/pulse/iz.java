package pulse;

import aethereal.NativeMethodLookup;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;

@io(
   a = true
)
public class iz extends in implements jY {
   private static iz.a a;
   private static long b;
   private static WeakReference<Object> c;
   private final Map<Integer, ItemStack> d;
   private String g;
   private static final int h = 120;
   private boolean i;
   private int j;
   private int k;
   private final ArrayDeque<int[]> l;

   public iz() {
      this.compiled$init$5e8b4f67$1153();
   }

   public static native void a(iz.a var0);

   private static native boolean l();

   public static native void a(Object var0);

   public static native boolean b(Object var0);

   public static native iz.a d();

   public native void a(String var1, Map<Integer, ItemStack> var2);

   @Override
   public native void e();

   public native boolean f();

   public native Map<Integer, ItemStack> g();

   public native String h();

   public native boolean i();

   public native void j();

   public native void k();

   @EventHandler
   public native void a(cr var1);

   private native boolean a(int var1, Inventory var2);

   private native int a(ItemStack var1, Inventory var2);

   private static native boolean a(ItemStack var0, ItemStack var1);

   private native boolean b(ItemStack var1, Inventory var2);

   private native Integer a(int var1);

   static {
      NativeMethodLookup.lookup(iz.class, 1066);
      compiled$clinit$5e8b4f67();
   }

   public static enum a {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(iz.a.class, 1065);
         compiled$clinit$68f51664();
      }
   }
}
