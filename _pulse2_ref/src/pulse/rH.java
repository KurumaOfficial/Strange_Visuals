package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemCooldowns;
import net.minecraft.world.item.ItemStack;

public class rH {
   private static final Map<Identifier, Integer> b;
   private static final Map<Item, ItemStack> c;
   public static final rH.a a;

   public static native void a(Identifier var0, int var1);

   public static native rH.a a(ItemCooldowns var0, ItemStack var1);

   public static native rH.a a(ItemCooldowns var0, Item var1);

   static {
      NativeMethodLookup.lookup(rH.class, 1756);
      compiled$clinit$5e8b504c();
   }

   public static class a {
      public final int a;
      public final int b;
      public final int c;

      public a(int var1, int var2, int var3) {
         this.compiled$init$68f87209$1884(var1, var2, var3);
      }

      public native boolean a();

      public native float b();

      public native float c();

      static {
         NativeMethodLookup.lookup(rH.a.class, 1755);
      }
   }
}
