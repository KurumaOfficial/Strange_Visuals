package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;

public final class lW {
   private static final Map<ItemStack, lW.b> a;
   private static final Map<String, String> b;
   private static final Set<EntityType<?>> c;
   private static List<lW.a> d;

   private lW() {
   }

   public static native EntityType<?> a(ItemStack var0);

   static {
      NativeMethodLookup.lookup(lW.class, 1333);
      compiled$clinit$5e8b4fa1();
   }

   private record a() {
      private final String[] a;
      private final EntityType<?> b;
      private final int c;

      private a(String[] var1, EntityType<?> var2, int var3) {
         this.compiled$init$68f5f01e$1420(var1, var2, var3);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native String[] a();

      public native EntityType<?> b();

      public native int c();

      static {
         NativeMethodLookup.lookup(lW.a.class, 1331);
      }
   }

   private record b() {
      private final Object a;
      private final Object b;
      private final Object c;
      private final Object d;
      private final EntityType<?> e;

      private b(Object var1, Object var2, Object var3, Object var4, EntityType<?> var5) {
         this.compiled$init$68f5f01f$1421(var1, var2, var3, var4, var5);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native Object a();

      public native Object b();

      public native Object c();

      public native Object d();

      public native EntityType<?> e();

      static {
         NativeMethodLookup.lookup(lW.b.class, 1332);
      }
   }
}
