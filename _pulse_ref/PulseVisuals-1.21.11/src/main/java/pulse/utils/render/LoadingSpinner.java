package pulse.utils.render;

import java.awt.Color;
import java.io.InputStream;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;
import pulse.Pulse;

@Environment(EnvType.CLIENT)
public final class LoadingSpinner {
   private static final String a = "/assets/pulse/textures/loading_64.png";
   private static Identifier b;
   private static boolean c;

   private LoadingSpinner() {
   }

   public static void a(float var0, float var1, float var2, int var3, MatrixStack var4) {
      Identifier var5 = a();
      if (var5 != null) {
         float var6 = var2 / 2.0F;
         float var7 = (float)(System.currentTimeMillis() % 1000L) / 1000.0F * 360.0F;
         var4.push();
         var4.translate(var0, var1, 0.0F);
         var4.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(var7));
         Color var8 = new Color(255, 255, 255, var3);
         Pulse.l().p().a(var5, -var6, -var6, var2, var2, var8, var4);
         var4.pop();
      }
   }

   private static Identifier a() {
      if (b != null) {
         return b;
      } else if (c) {
         return null;
      } else {
         try {
            Identifier var12;
            try (InputStream var0 = LoadingSpinner.class.getResourceAsStream("/assets/pulse/textures/loading_64.png")) {
               if (var0 == null) {
                  c = true;
                  Pulse.m().error("Не удалось найти текстуру загрузки: /assets/pulse/textures/loading_64.png");
                  return null;
               }

               NativeImage var1 = NativeImage.read(var0);
               NativeImageBackedTexture var2 = new NativeImageBackedTexture(() -> "pulse-loading-spinner", var1);
               Identifier var3 = Identifier.of("pulse", "loading_spinner");
               MinecraftClient.getInstance().getTextureManager().registerTexture(var3, var2);
               if (var2.getGlTexture() instanceof GlTexture var4) {
                  int var13 = var4.getGlId();
                  int var6 = GL11.glGetInteger(32873);
                  GL11.glBindTexture(3553, var13);
                  int var7 = 31 - Integer.numberOfLeadingZeros(Math.max(1, var1.getWidth()));
                  GL11.glTexParameteri(3553, 33084, 0);
                  GL11.glTexParameteri(3553, 33085, var7);
                  GL30.glGenerateMipmap(3553);
                  GL11.glTexParameteri(3553, 10241, 9987);
                  GL11.glTexParameteri(3553, 10240, 9729);
                  GL11.glBindTexture(3553, var6);
               }

               b = var3;
               var12 = var3;
            }

            return var12;
         } catch (Exception var10) {
            c = true;
            Pulse.m().error("Не удалось загрузить текстуру загрузки", (Throwable)var10);
            return null;
         }
      }
   }
}
