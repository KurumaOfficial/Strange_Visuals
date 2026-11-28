package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.QuadInstance;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public final class nS {
   private static boolean a;

   private nS() {
   }

   public static native void a();

   public static native void a(LivingEntity var0, ItemStack var1, ItemDisplayContext var2, PoseStack var3, SubmitNodeCollector var4, int var5);

   public static native void a(
      VertexConsumer var0, Pose var1, BakedQuad var2, QuadInstance var3, float var4, float var5, float var6, float var7, int var8, int var9
   );

   static {
      NativeMethodLookup.lookup(nS.class, 1455);
   }
}
