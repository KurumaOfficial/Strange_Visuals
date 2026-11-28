package pulse;

import aethereal.NativeMethodLookup;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState.FoilType;
import net.minecraft.client.resources.model.cuboid.ItemTransform;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.client.resources.model.geometry.ItemQuads;
import net.minecraft.client.resources.model.sprite.Material.Baked;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector3fc;

public final class gY {
   private static final Map<Identifier, Boolean> a;
   private static ResourceManager b;

   private gY() {
   }

   public static native void a(ResourceManager var0);

   public static native void a(ItemStack var0, ItemStackRenderState var1, InteractionHand var2);

   private static native boolean a(ItemStack var0, BakedQuad var1);

   private static native boolean a(ItemStack var0);

   private static native boolean b(ItemStack var0);

   private static native boolean a(ItemStack var0, Identifier var1);

   private static native boolean c(ItemStack var0);

   static {
      NativeMethodLookup.lookup(gY.class, 893);
      compiled$clinit$5e8b4f08();
   }

   private record a() {
      private final ItemQuads a;
      private final FoilType b;
      private final ItemTransform c;
      private final int[] d;
      private final Baked e;
      private final Supplier<Vector3fc[]> f;
      private final boolean g;
      private final boolean h;

      private a(ItemQuads var1, FoilType var2, ItemTransform var3, int[] var4, Baked var5, Supplier<Vector3fc[]> var6, boolean var7, boolean var8) {
         this.compiled$init$68f3b1c5$972(var1, var2, var3, var4, var5, var6, var7, var8);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native ItemQuads a();

      public native FoilType b();

      public native ItemTransform c();

      public native int[] d();

      public native Baked e();

      public native Supplier<Vector3fc[]> f();

      public native boolean g();

      public native boolean h();

      static {
         NativeMethodLookup.lookup(gY.a.class, 892);
      }
   }
}
