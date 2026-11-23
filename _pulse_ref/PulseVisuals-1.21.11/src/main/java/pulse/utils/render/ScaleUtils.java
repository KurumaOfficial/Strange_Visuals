package pulse.utils.render;

import pulse.utils.math.Vec2i;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.ProjectionType;
import com.mojang.blaze3d.systems.RenderSystem;
import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RawProjectionMatrix;
import net.minecraft.client.util.Window;
import org.joml.Matrix4f;
import pulse.core.api.IMinecraft;

@Environment(EnvType.CLIENT)
public final class ScaleUtils implements IMinecraft {
   private static float a = 1.0F;
   private static RawProjectionMatrix b;
   private static boolean c = false;
   private static GpuBufferSlice f;
   private static int g = -1;
   private static int h = -1;
   private static double i = Double.NaN;

   private ScaleUtils() {
   }

   public static void a(double var0) {
      Window var2 = d.getWindow();
      a = (float)var0;
      if (b == null) {
         b = new RawProjectionMatrix("pulse-hud-scale");
      }

      int var3 = var2.getFramebufferWidth();
      int var4 = var2.getFramebufferHeight();
      if (f == null || var3 != g || var4 != h || var0 != i) {
         double var5 = var3 / var0;
         double var7 = var4 / var0;
         Matrix4f var9 = new Matrix4f().setOrtho(0.0F, (float)var5, (float)var7, 0.0F, 1000.0F, 21000.0F);
         f = b.set(var9);
         g = var3;
         h = var4;
         i = var0;
      }

      RenderSystem.backupProjectionMatrix();
      RenderSystem.setProjectionMatrix(f, ProjectionType.ORTHOGRAPHIC);
      c = true;
      RenderSystem.getModelViewStack().pushMatrix();
      RenderSystem.getModelViewStack().identity();
      RenderSystem.getModelViewStack().translate(0.0F, 0.0F, -11000.0F);
   }

   public static void a() {
      RenderSystem.getModelViewStack().popMatrix();
      if (c) {
         RenderSystem.restoreProjectionMatrix();
         c = false;
      }

      Window var0 = d.getWindow();
      a = var0.getScaleFactor();
   }

   public static Vec2i a(int var0, int var1) {
      double var2 = d.getWindow().getScaleFactor();
      return new Vec2i((int)(var0 * var2 / 2.0), (int)(var1 * var2 / 2.0));
   }

   public static Vec2i a(double var0, double var2) {
      double var4 = d.getWindow().getScaleFactor();
      return new Vec2i((int)(var0 * var4 / 2.0), (int)(var2 * var4 / 2.0));
   }

   public static void b() {
      RenderSystem.getModelViewStack().pushMatrix();
   }

   public static void c() {
      RenderSystem.getModelViewStack().popMatrix();
   }

   public static void a(float var0, float var1, float var2) {
      RenderSystem.getModelViewStack().scale(var0, var1, var2);
   }

   public static void b(float var0, float var1, float var2) {
      RenderSystem.getModelViewStack().translate(var0, var1, var2);
   }

   @Generated
   public static float d() {
      return a;
   }
}
