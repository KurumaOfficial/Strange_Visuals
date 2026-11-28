package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class rL {
   private static final int a = 400;
   private static final int b = 64;
   private static final float c = 20.0F;

   private rL() {
   }

   public static native rL.b a(LocalPlayer var0, float var1);

   public static native boolean a(Level var0, ResourceKey<Enchantment> var1, ItemStack var2);

   public static native boolean a(LocalPlayer var0);

   static {
      NativeMethodLookup.lookup(rL.class, 1765);
   }

   public static enum a {
      a,
      b,
      c,
      d,
      e,
      f,
      g;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(rL.a.class, 1762);
         compiled$clinit$68f8810d();
      }
   }

   public record b() {
      private final rL.a a;
      private final Vec3 b;
      private final float c;
      private final float d;
      private final int e;

      public b(rL.a var1, Vec3 var2, float var3, float var4, int var5) {
         this.compiled$init$68f8810e$1892(var1, var2, var3, var4, var5);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native rL.a a();

      public native Vec3 b();

      public native float c();

      public native float d();

      public native int e();

      static {
         NativeMethodLookup.lookup(rL.b.class, 1763);
      }
   }

   private record c() {
      private final AABB a;
      private final int b;
      private final float c;
      private final rL.a d;
      private final boolean e;

      private c(AABB var1, int var2, float var3, rL.a var4, boolean var5) {
         this.compiled$init$68f8810f$1893(var1, var2, var3, var4, var5);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native AABB a();

      public native int b();

      public native float c();

      public native rL.a d();

      public native boolean e();

      static {
         NativeMethodLookup.lookup(rL.c.class, 1764);
      }
   }
}
