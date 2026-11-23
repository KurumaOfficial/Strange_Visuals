package pulse.utils.render.backends.gl;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.lwjgl.BufferUtils;

@Environment(EnvType.CLIENT)
public final class ResourceUtils {
   private ResourceUtils() {
   }

   public static String a(String var0) {
      ClassLoader var1 = ResourceUtils.class.getClassLoader();

      try {
         String var2;
         try (InputStream var3 = var1.getResourceAsStream(var0)) {
            if (var3 == null) {
               throw new IllegalStateException("Resource not found: " + var0);
            }

            try (BufferedReader var4 = new BufferedReader(new InputStreamReader(var3, StandardCharsets.UTF_8))) {
               StringBuilder var5 = new StringBuilder();

               String var6;
               while ((var6 = var4.readLine()) != null) {
                  var5.append(var6).append('\n');
               }

               var2 = var5.toString();
            }
         }

         return var2;
      } catch (IOException var11) {
         throw new RuntimeException("Failed to read resource: " + var0, var11);
      }
   }

   public static ByteBuffer b(String var0) {
      ClassLoader var1 = ResourceUtils.class.getClassLoader();

      try {
         ByteBuffer var2;
         try (InputStream var3 = var1.getResourceAsStream(var0)) {
            if (var3 == null) {
               throw new IllegalStateException("Resource not found: " + var0);
            }

            byte[] var4 = var3.readAllBytes();
            ByteBuffer var5 = BufferUtils.createByteBuffer(var4.length);
            var5.put(var4).flip();
            var2 = var5;
         }

         return var2;
      } catch (IOException var8) {
         throw new RuntimeException("Failed to read resource: " + var0, var8);
      }
   }
}
