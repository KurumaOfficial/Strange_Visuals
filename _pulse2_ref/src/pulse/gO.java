package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import java.util.EnumMap;
import java.util.function.Consumer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.item.ItemStackRenderState.FoilType;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.resources.model.geometry.ItemQuads;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Vector3fc;

public final class gO implements SpecialModelRenderer<gO.a> {
   static final gO a;
   private static final EnumMap<InteractionHand, gP> b;
   private static final float c = 1.4F;

   private gO() {
   }

   public native void a(gO.a var1, PoseStack var2, SubmitNodeCollector var3, int var4, int var5, boolean var6, int var7);

   public native void getExtents(Consumer<Vector3fc> var1);

   public native gO.a a(ItemStack var1);

   private static native gP a(InteractionHand var0);

   static {
      NativeMethodLookup.lookup(gO.class, 874);
      compiled$clinit$5e8b4efe();
   }

   public record a() {
      private final InteractionHand a;
      private final ItemDisplayContext b;
      private final FoilType c;
      private final int[] d;
      private final ItemQuads e;
      private final boolean f;

      public a(InteractionHand var1, ItemDisplayContext var2, FoilType var3, int[] var4, ItemQuads var5, boolean var6) {
         this.compiled$init$68f38c3b$953(var1, var2, var3, var4, var5, var6);
      }

      @Override
      public final native String toString();

      @Override
      public final native int hashCode();

      @Override
      public final native boolean equals(Object var1);

      public native InteractionHand a();

      public native ItemDisplayContext b();

      public native FoilType c();

      public native int[] d();

      public native ItemQuads e();

      public native boolean f();

      static {
         NativeMethodLookup.lookup(gO.a.class, 873);
      }
   }
}
