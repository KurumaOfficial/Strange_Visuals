package pulse.utils.render;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.SimpleFramebuffer;

@Environment(EnvType.CLIENT)
public final class PostProcessFramebuffers {
   private static Framebuffer a;

   private PostProcessFramebuffers() {
   }

   public static Framebuffer a() {
      return a;
   }

   public static void b() {
      a = a(a, true);
   }

   private static Framebuffer a(Framebuffer var0, boolean var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      Framebuffer var3 = var2.getFramebuffer();
      if (var3 == null) {
         return var0;
      } else {
         int var4 = Math.max(var3.textureWidth, 1);
         int var5 = Math.max(var3.textureHeight, 1);
         Framebuffer var6 = var0 != null ? var0 : new SimpleFramebuffer(null, var4, var5, var1);
         if (((Framebuffer)var6).textureWidth != var4 || ((Framebuffer)var6).textureHeight != var5) {
            var6.resize(var4, var5);
         }

         return (Framebuffer)var6;
      }
   }
}
