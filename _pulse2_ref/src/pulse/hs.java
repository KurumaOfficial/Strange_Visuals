package pulse;

import aethereal.NativeMethodLookup;
import java.util.Set;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class hs {
   private static final TagKey<Item> a;
   private static final TagKey<Item> b;
   private static final TagKey<Item> c;
   private static final TagKey<Item> d;
   private static final TagKey<Item> e;
   private static final TagKey<Item> f;
   private static final Set<Item> g;
   private static final hx.a[] h;

   private hs() {
   }

   private static native boolean a(Item var0);

   private static native boolean b(Item var0);

   private static native boolean c(Item var0);

   private static native boolean d(Item var0);

   private static native boolean e(Item var0);

   private static native boolean a(BlockItem var0);

   private static native boolean b(BlockItem var0);

   private static native boolean c(BlockItem var0);

   private static native boolean d(BlockItem var0);

   private static native boolean e(BlockItem var0);

   private static native boolean f(Item var0);

   private static native boolean f(BlockItem var0);

   private static native boolean a(ItemStack var0);

   private static native boolean b(ItemStack var0);

   public static native hy.a a(ItemStack var0, hy.a var1);

   public static native hy.a a(Item var0, hy.a var1);

   public static native hx.a a(ItemStack var0, hx.a var1);

   static {
      NativeMethodLookup.lookup(hs.class, 935);
      compiled$clinit$5e8b4f41();
   }

   private static native hx.a[] armKindsByItemKind();
}
