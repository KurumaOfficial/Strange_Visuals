package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.item.TrackingItemStackRenderState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.joml.Quaternionf;

public final class lV {
   private static final Quaternionf a;
   private static final float b = 0.625F;
   private static final float c = 0.5F;
   private static final float d = 0.8660254F;
   private static final float e = 0.56F;
   private static final float f = 2.8F;
   private static final Map<EntityType<?>, LivingEntity> g;
   private static final Set<EntityType<?>> h;
   private static Level i;
   private static final Map<TrackingItemStackRenderState, lV.a> j;
   private static boolean k;

   private lV() {
   }

   public static native void a(TrackingItemStackRenderState var0, ItemStack var1, lV.b var2);

   public static native void a(
      ItemStackRenderState var0, PoseStack var1, SubmitNodeStorage var2, FeatureRenderDispatcher var3, GpuTextureView var4, GpuTextureView var5
   );

   public static native void a(ItemStackRenderState var0);

   private static native void a(PoseStack var0, LivingEntity var1);

   private static native void b(PoseStack var0, LivingEntity var1);

   private static native void c(PoseStack var0, LivingEntity var1);

   private static native float a(float var0);

   private static native LivingEntity a(EntityType<?> var0);

   static {
      NativeMethodLookup.lookup(lV.class, 1330);
      compiled$clinit$5e8b4fa0();
   }

   private record a() {
      private final EntityType<?> a;
      private final lV.b b;

      private a(EntityType<?> var1, lV.b var2) {
         this.compiled$init$68f5ec5d$1417(var1, var2);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native EntityType<?> a();

      public native lV.b b();

      static {
         NativeMethodLookup.lookup(lV.a.class, 1328);
      }
   }

   public static enum b {
      a,
      b,
      c;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         NativeMethodLookup.lookup(lV.b.class, 1329);
         compiled$clinit$68f5ec5e();
      }
   }
}
