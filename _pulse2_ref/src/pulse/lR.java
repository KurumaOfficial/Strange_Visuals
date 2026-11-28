package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import java.util.Set;
import net.minecraft.world.item.ItemStack;

public final class lR {
   private static final Map<String, String> a;
   private static final Map<ItemStack, lR.a> b;
   private static final Set<String> c;

   private lR() {
   }

   public static native String a(ItemStack var0);

   public static native String b(ItemStack var0);

   public static native String c(ItemStack var0);

   public static native String d(ItemStack var0);

   public static native lP e(ItemStack var0);

   public static native void f(ItemStack var0);

   public static native boolean a(ItemStack var0, ItemStack var1);

   static {
      NativeMethodLookup.lookup(lR.class, 1324);
      compiled$clinit$5e8b4f9c();
   }

   private record a() {
      private final Object a;
      private final Object b;
      private final String c;

      private a(Object var1, Object var2, String var3) {
         this.compiled$init$68f5dd59$1410(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Object a();

      public native Object b();

      public native String c();

      static {
         NativeMethodLookup.lookup(lR.a.class, 1323);
      }
   }
}
