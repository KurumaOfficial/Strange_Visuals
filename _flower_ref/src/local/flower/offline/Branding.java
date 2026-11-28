package local.flower.offline;

import java.awt.Desktop;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Desktop.Action;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.imageio.ImageIO;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWImage;
import org.lwjgl.glfw.GLFWImage.Buffer;
import org.lwjgl.system.MemoryUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class Branding {
   public static final String LINK = "https://t.me/EasyEndProject";
   public static final String TITLE = "Cracked by https://t.me/EasyEndProject";
   private static final Logger LOG = LoggerFactory.getLogger("EasyEnd");
   private static final AtomicBoolean STARTED = new AtomicBoolean();

   public static void apply() {
      if (STARTED.compareAndSet(false, true)) {
         long var0 = GLFW.glfwGetCurrentContext();
         if (var0 == 0L) {
            throw new IllegalStateException("The game window is not ready for branding");
         } else {
            GLFW.glfwSetWindowTitle(var0, "Cracked by https://t.me/EasyEndProject");

            try {
               setIcon(var0);
            } catch (IOException var3) {
               throw new IllegalStateException("Cannot load the EasyEnd icon", var3);
            }

            LOG.info("Window title applied: {}", "Cracked by https://t.me/EasyEndProject");
            Thread var2 = new Thread(() -> {
               try {
                  if (!Desktop.isDesktopSupported() || !Desktop.getDesktop().isSupported(Action.BROWSE)) {
                     throw new IOException("No desktop browser handler is available");
                  }

                  Desktop.getDesktop().browse(URI.create("https://t.me/EasyEndProject"));
                  LOG.info("Startup link handed to the default browser: {}", "https://t.me/EasyEndProject");
               } catch (Exception var1) {
                  LOG.warn("Cannot open the startup link: {}", "https://t.me/EasyEndProject", var1);
               }
            }, "easyend-startup-link");
            var2.setDaemon(true);
            var2.start();
         }
      }
   }

   private static void setIcon(long var0) throws IOException {
      BufferedImage var2;
      try (InputStream var3 = Branding.class.getResourceAsStream("/easyend.png")) {
         if (var3 == null) {
            throw new IOException("easyend.png is missing from the mod");
         }

         var2 = ImageIO.read(var3);
         if (var2 == null) {
            throw new IOException("easyend.png is not a supported image");
         }
      }

      int[] var35 = new int[]{16, 32, 48, 64, 128, 256};
      ArrayList var4 = new ArrayList();

      try {
         Buffer var5 = GLFWImage.malloc(var35.length);

         try {
            for (int var6 = 0; var6 < var35.length; var6++) {
               int var7 = var35[var6];
               BufferedImage var8 = new BufferedImage(var7, var7, 2);
               Graphics2D var9 = var8.createGraphics();

               try {
                  var9.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
                  var9.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                  var9.drawImage(var2, 0, 0, var7, var7, null);
               } finally {
                  var9.dispose();
               }

               ByteBuffer var10 = MemoryUtil.memAlloc(var7 * var7 * 4);
               var4.add(var10);

               for (int var11 = 0; var11 < var7; var11++) {
                  for (int var12 = 0; var12 < var7; var12++) {
                     int var13 = var8.getRGB(var12, var11);
                     var10.put((byte)(var13 >> 16)).put((byte)(var13 >> 8)).put((byte)var13).put((byte)(var13 >> 24));
                  }
               }

               var10.flip();
               ((Buffer)var5.position(var6)).width(var7).height(var7).pixels(var10);
            }

            var5.position(0);
            GLFW.glfwSetWindowIcon(var0, var5);
            LOG.info("EasyEnd icon applied from the supplied PNG at 16, 32, 48, 64, 128 and 256 pixels.");
         } catch (Throwable var32) {
            if (var5 != null) {
               try {
                  var5.close();
               } catch (Throwable var29) {
                  var32.addSuppressed(var29);
               }
            }

            throw var32;
         }

         if (var5 != null) {
            var5.close();
         }
      } finally {
         for (ByteBuffer var16 : var4) {
            MemoryUtil.memFree(var16);
         }
      }
   }
}
