package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;

public final class bI extends RenderLayer<AvatarRenderState, PlayerModel> {
   private static final float a = 1.0F;
   private static final float b = 1.5F;

   public bI(RenderLayerParent<AvatarRenderState, PlayerModel> var1) {
      super(var1);
   }

   public native void a(PoseStack var1, SubmitNodeCollector var2, int var3, AvatarRenderState var4, float var5, float var6);

   private static native void a(VertexConsumer var0, Pose var1, bE var2, float[][] var3, int var4);

   private static native AbstractClientPlayer a(int var0);

   static {
      NativeMethodLookup.lookup(bI.class, 291);
   }
}
