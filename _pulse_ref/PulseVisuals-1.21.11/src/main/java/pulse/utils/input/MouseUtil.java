package pulse.utils.input;

import pulse.utils.render.LayerManager;

import lombok.Generated;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;
import pulse.mixin.accessor.MouseAccessor;

@Environment(EnvType.CLIENT)
public class MouseUtil {
   private static final double[] a = new double[1];
   private static final double[] b = new double[1];
   private static long c = 0L;
   private static long d = 0L;
   private static boolean e = false;
   private static boolean f = false;
   private static boolean g = false;
   private static float h;
   private static float i;
   private static float j;
   private static float k;
   private static double l;
   private static double m;
   private static boolean n;

   public static void a(float var0, float var1, float var2, float var3) {
      g = true;
      h = var0;
      i = var1;
      j = var2;
      k = var3;
   }

   public static void a() {
      g = false;
   }

   public static void b() {
      f = true;
   }

   public static void c() {
      f = false;
   }

   public static boolean d() {
      return f;
   }

   public static boolean a(double var0, double var2) {
      return !g ? true : var0 >= h && var2 >= i && var0 <= h + j && var2 <= i + k;
   }

   public static boolean a(double var0, double var2, double var4, double var6, double var8, double var10) {
      boolean var12 = var8 >= var0 && var10 >= var2 && var8 <= var0 + var4 && var10 <= var2 + var6;
      if (!var12) {
         return false;
      } else {
         return !g ? true : var8 >= h && var10 >= i && var8 <= h + j && var10 <= i + k;
      }
   }

   public static boolean a(float var0, float var1, float var2, float var3, double var4, double var6) {
      return a((double)var0, (double)var1, (double)var2, (double)var3, var4, var6);
   }

   public static boolean a(LayerManager.Layer var0, double var1, double var3) {
      if (g) {
         boolean var5 = var1 >= h && var3 >= i && var1 <= h + j && var3 <= i + k;
         if (!var5) {
            return false;
         }
      }

      return LayerManager.a().a(var0, var1, var3);
   }

   public static boolean a(LayerManager.Layer var0, float var1, float var2, float var3, float var4, double var5, double var7) {
      return !a(var1, var2, var3, var4, var5, var7) ? false : a(var0, var5, var7);
   }

   public static boolean b(LayerManager.Layer var0, double var1, double var3) {
      return LayerManager.a().d(var0, var1, var3);
   }

   public static double e() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0.getWindow() == null) {
         return 0.0;
      } else {
         long var1 = var0.getWindow().getHandle();
         GLFW.glfwGetCursorPos(var1, a, b);
         return a[0] * var0.getWindow().getScaledWidth() / var0.getWindow().getWidth();
      }
   }

   public static double f() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0.getWindow() == null) {
         return 0.0;
      } else {
         long var1 = var0.getWindow().getHandle();
         GLFW.glfwGetCursorPos(var1, a, b);
         return b[0] * var0.getWindow().getScaledHeight() / var0.getWindow().getHeight();
      }
   }

   public static void g() {
      if (!f) {
         e = true;
      }
   }

   public static void h() {
      e = false;
   }

   public static void i() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0.getWindow() != null) {
         long var1 = var0.getWindow().getHandle();
         if (e) {
            if (c == 0L) {
               c = GLFW.glfwCreateStandardCursor(221188);
            }

            GLFW.glfwSetCursor(var1, c);
         } else {
            if (d == 0L) {
               d = GLFW.glfwCreateStandardCursor(221185);
            }

            GLFW.glfwSetCursor(var1, d);
         }
      }
   }

   public static void j() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0.getWindow() != null) {
         GLFW.glfwGetCursorPos(var0.getWindow().getHandle(), a, b);
         l = a[0];
         m = b[0];
         n = true;
      }
   }

   public static void k() {
      if (n) {
         n = false;
         MinecraftClient var0 = MinecraftClient.getInstance();
         if (var0.getWindow() != null && var0.currentScreen != null) {
            GLFW.glfwSetCursorPos(var0.getWindow().getHandle(), l, m);
            MouseAccessor var1 = (MouseAccessor)var0.mouse;
            var1.pulse$setX(l);
            var1.pulse$setY(m);
         }
      }
   }

   public static void l() {
      e = false;
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0.getWindow() != null) {
         if (d == 0L) {
            d = GLFW.glfwCreateStandardCursor(221185);
         }

         GLFW.glfwSetCursor(var0.getWindow().getHandle(), d);
      }
   }

   @Generated
   public static boolean m() {
      return g;
   }
}
