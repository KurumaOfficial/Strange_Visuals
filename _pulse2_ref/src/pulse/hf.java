package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.renderer.block.model.BlockDisplayContext;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.state.MapRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.cuboid.ItemTransform;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import org.joml.Vector3f;

public final class hf {
   private static final CameraRenderState a;
   private static final RenderType b;
   private static final RenderType c;
   private static final MapRenderState d;
   private static final BlockDisplayContext e;
   private static final BlockModelRenderState f;
   private static BlockModelResolver g;

   private hf() {
   }

   public static native void a(Pose var0, Pose var1);

   public static native void a(SubmitNodeCollector var0, PoseStack var1, RenderType var2, hf.a var3);

   private static native boolean a(RenderType var0);

   public static native void a(PoseStack var0, SubmitNodeCollector var1, int var2, ItemStack var3);

   public static native ItemDisplayContext a(ItemDisplayContext var0, LivingEntity var1, ItemStack var2);

   private static native boolean b(ItemDisplayContext var0, LivingEntity var1, ItemStack var2);

   private static native ItemTransform b(ItemStackRenderState var0);

   private static native Vector3f a(ItemTransform var0);

   public static native boolean a();

   public static native ItemTransform a(ItemStackRenderState var0);

   public static native EntityRenderState a(Entity var0, float var1);

   public static native void a(Entity var0, EntityRenderState var1, PoseStack var2, SubmitNodeCollector var3, int var4);

   public static native CameraRenderState b();

   public static native void a(SubmitNodeCollector var0, ModelPart var1, PoseStack var2, RenderType var3, int var4, int var5, TextureAtlasSprite var6);

   public static native void a(
      SubmitNodeCollector var0,
      ModelPart var1,
      PoseStack var2,
      RenderType var3,
      int var4,
      int var5,
      TextureAtlasSprite var6,
      boolean var7,
      boolean var8,
      int var9,
      Object var10,
      int var11
   );

   public static native void a(SubmitNodeCollector var0, PoseStack var1, BlockState var2, int var3, int var4, int var5);

   public static native void a(SubmitNodeCollector var0, ModelPart var1, PoseStack var2, RenderType var3, int var4, int var5, TextureAtlasSprite var6, int var7);

   static {
      NativeMethodLookup.lookup(hf.class, 912);
      compiled$clinit$5e8b4f34();
   }

   @FunctionalInterface
   public interface a {
      void render(Pose var1, VertexConsumer var2);
   }
}
