package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import java.util.Map;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.FaceInfo.VertexInfo;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class gZ {
   private static final Identifier a;
   private static final float b = 0.0625F;
   private static final int c = 15;

   private gZ() {
   }

   public static native boolean a(ItemStack var0, LocalPlayer var1, HumanoidArm var2, PoseStack var3, SubmitNodeCollector var4, int var5, float var6);

   public static native boolean a(
      ItemStack var0, LocalPlayer var1, HumanoidArm var2, PoseStack var3, SubmitNodeCollector var4, int var5, float var6, boolean var7
   );

   public static native void a(gx var0, HumanoidArm var1, Map<String, ModelPart> var2, float var3);

   private static native Map<String, Matrix4f> a(gx.e var0, Map<String, Matrix4f> var1, Matrix4f var2);

   private static native void a(gx var0, gx.e var1, PoseStack var2, SubmitNodeCollector var3, int var4);

   private static native int a(int var0, int var1);

   private static native Matrix4f a(String var0, gx.e var1, Map<String, Matrix4f> var2);

   private static native void a(gx var0, HumanoidArm var1, PoseStack var2);

   private static native Identifier a(ItemStack var0);

   private static native Identifier a(gx var0, String var1);

   private static native void a(
      Pose var0, VertexConsumer var1, Direction var2, Vector3f var3, Vector3f var4, gx.d var5, TextureAtlasSprite var6, int var7, int var8, int var9
   );

   private static native Vector3f a(VertexInfo var0, Vector3f var1, Vector3f var2);

   private static native void a(
      Pose var0, VertexConsumer var1, float var2, float var3, float var4, float var5, float var6, int var7, float var8, float var9, float var10
   );

   static {
      NativeMethodLookup.lookup(gZ.class, 894);
      compiled$clinit$5e8b4f09();
   }
}
