package pulse.ui.menu;

import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import pulse.Pulse;

@Environment(EnvType.CLIENT)
public final class MenuTextures {
   private static final Map<Theme, Identifier> a = new HashMap<>();
   private static final Set<Theme> b = new HashSet<>();

   private MenuTextures() {
   }

   public static Identifier a(Theme var0) {
      Identifier var1 = a.get(var0);
      if (var1 != null) {
         return var1;
      } else if (b.contains(var0)) {
         return null;
      } else {
         try {
            Identifier var6;
            try (InputStream var2 = MenuTextures.class.getResourceAsStream(var0.c())) {
               if (var2 == null) {
                  b.add(var0);
                  Pulse.m().error("Не найдено превью темы: " + var0.c());
                  return null;
               }

               NativeImage var3 = NativeImage.read(var2);
               Identifier var4 = Identifier.of("pulse", "theme_prev_" + var0.a());
               NativeImageBackedTexture var5 = new NativeImageBackedTexture(var4::toString, var3);
               MinecraftClient.getInstance().getTextureManager().registerTexture(var4, var5);
               a.put(var0, var4);
               var6 = var4;
            }

            return var6;
         } catch (Exception var9) {
            b.add(var0);
            Pulse.m().error("Не удалось загрузить превью темы: " + var0.c(), (Throwable)var9);
            return null;
         }
      }
   }
}
