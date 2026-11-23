package pulse.utils.render;

import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import pulse.core.api.IMinecraft;

@Environment(EnvType.CLIENT)
public final class ScreenUtils implements IMinecraft {
   public static final Matrix4f a = new Matrix4f();
   public static final Matrix4f b = new Matrix4f();
   public static final Matrix4f c = new Matrix4f();
   private static final int[] f = new int[4];
   private static final Matrix4f g = new Matrix4f();
   private static final Vector3f h = new Vector3f();
   private static final Vector4f i = new Vector4f();

   private static Vec3d a(double var0, double var2, double var4) {
      MinecraftClient var6 = MinecraftClient.getInstance();
      Camera var7 = var6.getEntityRenderDispatcher().camera;
      int var8 = var6.getWindow().getFramebufferWidth();
      int var9 = var6.getWindow().getFramebufferHeight();
      f[0] = 0;
      f[1] = 0;
      f[2] = var8;
      f[3] = var9;
      double var10 = var0 - var7.getCameraPos().x;
      double var12 = var2 - var7.getCameraPos().y;
      double var14 = var4 - var7.getCameraPos().z;
      i.set((float)var10, (float)var12, (float)var14, 1.0F).mul(c);
      g.set(a).mul(b).project(i.x(), i.y(), i.z(), f, h);
      float var16 = ScaleUtils.d();
      return new Vec3d(h.x / var16, (var9 - h.y) / var16, h.z);
   }

   public static Vec3d a(Vec3d var0) {
      if (d.gameRenderer == null || d.getWindow() == null || d.player == null) {
         return null;
      } else {
         return !c(var0) ? null : a(var0.x, var0.y, var0.z);
      }
   }

   public static boolean b(Vec3d var0) {
      if (var0 == null) {
         return false;
      } else {
         float var1 = d.getWindow().getFramebufferWidth() / ScaleUtils.d();
         float var2 = d.getWindow().getFramebufferHeight() / ScaleUtils.d();
         return var0.x >= -100.0 && var0.x <= var1 + 100.0F && var0.y >= -100.0 && var0.y <= var2 + 100.0F;
      }
   }

   public static boolean c(Vec3d var0) {
      if (d.player == null) {
         return false;
      } else {
         Vec3d var1 = d.player.getRotationVector();
         double var2 = var0.x - d.player.getX();
         double var4 = var0.y - d.player.getY();
         double var6 = var0.z - d.player.getZ();
         return var1.x * var2 + var1.y * var4 + var1.z * var6 > 0.0;
      }
   }

   @Generated
   private ScreenUtils() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
