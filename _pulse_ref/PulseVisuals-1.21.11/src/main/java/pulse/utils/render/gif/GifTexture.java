package pulse.utils.render.gif;

import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.metadata.IIOMetadataNode;
import javax.imageio.stream.ImageInputStream;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;
import pulse.Pulse;

@Environment(EnvType.CLIENT)
public final class GifTexture {
   private static final Map<String, GifTexture> a = new HashMap<>();
   private static final int b = 640;
   private static final int c = 2;
   private static final int d = 1;
   private static final int e = 80;
   private final String f;
   private volatile boolean g;
   private volatile boolean h;
   private volatile GifTexture.Decoded i;
   private Identifier[] j;
   private int[] k;
   private int l;
   private boolean m;

   private GifTexture(String var1) {
      this.f = var1;
   }

   public static GifTexture a(String var0) {
      return a.computeIfAbsent(var0, GifTexture::new);
   }

   public void a() {
      if (!this.g) {
         this.g = true;
         Thread var1 = new Thread(() -> {
            try {
               GifTexture.Decoded var1x = this.d();
               this.i = var1x;
               MinecraftClient.getInstance().execute(this::c);
            } catch (Throwable var2) {
               this.h = true;
               Pulse.m().error("Не удалось декодировать GIF: " + this.f, var2);
            }
         }, "pulse-gif-decode");
         var1.setDaemon(true);
         var1.start();
      }
   }

   public Identifier b() {
      if (!this.m) {
         if (this.h) {
            return null;
         }

         if (!this.g) {
            this.a();
         }

         this.c();
         if (!this.m) {
            return null;
         }
      }

      if (this.j != null && this.j.length != 0 && this.l > 0) {
         int var1 = (int)(System.currentTimeMillis() % this.l);
         int var2 = 0;

         for (int var3 = 0; var3 < this.j.length; var3++) {
            var2 += this.k[var3];
            if (var1 < var2) {
               return this.j[var3];
            }
         }

         return this.j[this.j.length - 1];
      } else {
         return null;
      }
   }

   private void c() {
      if (!this.m && this.i != null) {
         GifTexture.Decoded var1 = this.i;
         this.i = null;
         Identifier[] var2 = new Identifier[var1.a.length];
         String var3 = "gif_" + c(this.f);

         for (int var4 = 0; var4 < var1.a.length; var4++) {
            Identifier var5 = Identifier.of("pulse", var3 + "_" + var4);
            NativeImageBackedTexture var6 = new NativeImageBackedTexture(var5::toString, var1.a[var4]);
            MinecraftClient.getInstance().getTextureManager().registerTexture(var5, var6);
            var2[var4] = var5;
         }

         this.j = var2;
         this.k = var1.b;
         this.l = Math.max(1, var1.c);
         this.m = true;
      }
   }

   private GifTexture.Decoded d() throws Exception {
      GifTexture.Decoded var29;
      try (InputStream var1 = GifTexture.class.getResourceAsStream(this.f)) {
         if (var1 == null) {
            throw new IllegalStateException("GIF не найден: " + this.f);
         }

         ImageInputStream var2 = ImageIO.createImageInputStream(var1);
         Iterator var3 = ImageIO.getImageReadersBySuffix("gif");
         if (!var3.hasNext()) {
            throw new IllegalStateException("Нет GIF ImageReader");
         }

         ImageReader var4 = (ImageReader)var3.next();
         var4.setInput(var2, false);
         int var5 = var4.getNumImages(true);
         int[] var6 = a(var4);
         BufferedImage var7 = var4.read(0);
         int var8 = var6[0] > 0 ? var6[0] : var7.getWidth();
         int var9 = var6[1] > 0 ? var6[1] : var7.getHeight();
         float var10 = var8 > 640 ? 640.0F / var8 : 1.0F;
         int var11 = Math.max(1, Math.round(var8 * var10));
         int var12 = Math.max(1, Math.round(var9 * var10));
         NativeImage[] var13 = new NativeImage[var5];
         int[] var14 = new int[var5];
         BufferedImage var15 = new BufferedImage(var8, var9, 2);
         Graphics2D var16 = var15.createGraphics();
         BufferedImage var17 = null;
         String var18 = "none";
         int var19 = 0;
         int var20 = 0;
         int var21 = 0;
         int var22 = 0;
         int var23 = 0;

         for (int var24 = 0; var24 < var5; var24++) {
            BufferedImage var25 = var24 == 0 ? var7 : var4.read(var24);
            GifTexture.GifFrameMeta var26 = a(var4, var24);
            if ("restoreToPrevious".equals(var18) && var17 != null) {
               var16.drawImage(var17, 0, 0, null);
            } else if ("restoreToBackgroundColor".equals(var18)) {
               a(var15, var19, var20, var21, var22);
            }

            var17 = "restoreToPrevious".equals(var26.d) ? a(var15) : null;
            var16.drawImage(var25, var26.a, var26.b, null);
            var13[var24] = a(var15, var11, var12);
            var14[var24] = Math.max(20, var26.c);
            var23 += var14[var24];
            var18 = var26.d;
            var19 = var26.a;
            var20 = var26.b;
            var21 = var25.getWidth();
            var22 = var25.getHeight();
         }

         var16.dispose();
         var4.dispose();
         var29 = new GifTexture.Decoded(var13, var14, var23);
      }

      return var29;
   }

   private static NativeImage a(BufferedImage var0, int var1, int var2) {
      BufferedImage var3;
      if (var0.getWidth() == var1 && var0.getHeight() == var2) {
         var3 = var0;
      } else {
         var3 = new BufferedImage(var1, var2, 2);
         Graphics2D var4 = var3.createGraphics();
         var4.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
         var4.drawImage(var0, 0, 0, var1, var2, null);
         var4.dispose();
      }

      int[] var17 = var3.getRGB(0, 0, var1, var2, null, 0, var1);
      a(var17, var1, var2, 2, 1);
      NativeImage var5 = new NativeImage(var1, var2, false);

      for (int var6 = 0; var6 < var2; var6++) {
         for (int var7 = 0; var7 < var1; var7++) {
            int var8 = var17[var6 * var1 + var7];
            int var9 = var8 >> 16 & 0xFF;
            int var10 = var8 >> 8 & 0xFF;
            int var11 = var8 & 0xFF;
            int var12 = var9 * 77 + var10 * 150 + var11 * 29 >> 8;
            int var13 = var9 + (var12 - var9) * 80 / 100;
            int var14 = var10 + (var12 - var10) * 80 / 100;
            int var15 = var11 + (var12 - var11) * 80 / 100;
            int var16 = var8 & 0xFF000000 | var13 << 16 | var14 << 8 | var15;
            var5.setColorArgb(var7, var2 - 1 - var6, var16);
         }
      }

      return var5;
   }

   private static void a(int[] var0, int var1, int var2, int var3, int var4) {
      if (var3 > 0) {
         int[] var5 = new int[var0.length];

         for (int var6 = 0; var6 < var4; var6++) {
            a(var0, var5, var1, var2, var3, true);
            a(var5, var0, var1, var2, var3, false);
         }
      }
   }

   private static void a(int[] var0, int[] var1, int var2, int var3, int var4, boolean var5) {
      int var6 = var5 ? var3 : var2;
      int var7 = var5 ? var2 : var3;
      int var8 = var5 ? 1 : var2;

      for (int var9 = 0; var9 < var6; var9++) {
         int var10 = var5 ? var9 * var2 : var9;
         int var11 = 0;
         int var12 = 0;
         int var13 = 0;
         int var14 = 0;
         int var15 = 0;

         for (int var16 = 0; var16 <= var4 && var16 < var7; var16++) {
            int var17 = var0[var10 + var16 * var8];
            var11 += var17 >>> 24 & 0xFF;
            var12 += var17 >> 16 & 0xFF;
            var13 += var17 >> 8 & 0xFF;
            var14 += var17 & 0xFF;
            var15++;
         }

         for (int var20 = 0; var20 < var7; var20++) {
            var1[var10 + var20 * var8] = var11 / var15 << 24 | var12 / var15 << 16 | var13 / var15 << 8 | var14 / var15;
            int var21 = var20 + var4 + 1;
            if (var21 < var7) {
               int var18 = var0[var10 + var21 * var8];
               var11 += var18 >>> 24 & 0xFF;
               var12 += var18 >> 16 & 0xFF;
               var13 += var18 >> 8 & 0xFF;
               var14 += var18 & 0xFF;
               var15++;
            }

            int var22 = var20 - var4;
            if (var22 >= 0) {
               int var19 = var0[var10 + var22 * var8];
               var11 -= var19 >>> 24 & 0xFF;
               var12 -= var19 >> 16 & 0xFF;
               var13 -= var19 >> 8 & 0xFF;
               var14 -= var19 & 0xFF;
               var15--;
            }
         }
      }
   }

   private static void a(BufferedImage var0, int var1, int var2, int var3, int var4) {
      for (int var5 = var2; var5 < var2 + var4 && var5 < var0.getHeight(); var5++) {
         for (int var6 = var1; var6 < var1 + var3 && var6 < var0.getWidth(); var6++) {
            if (var6 >= 0 && var5 >= 0) {
               var0.setRGB(var6, var5, 0);
            }
         }
      }
   }

   private static BufferedImage a(BufferedImage var0) {
      BufferedImage var1 = new BufferedImage(var0.getWidth(), var0.getHeight(), 2);
      var1.getGraphics().drawImage(var0, 0, 0, null);
      return var1;
   }

   private static int[] a(ImageReader var0) {
      try {
         IIOMetadata var1 = var0.getStreamMetadata();
         if (var1 == null) {
            return new int[]{0, 0};
         } else {
            IIOMetadataNode var2 = (IIOMetadataNode)var1.getAsTree(var1.getNativeMetadataFormatName());
            IIOMetadataNode var3 = a(var2, "LogicalScreenDescriptor");
            return var3 == null ? new int[]{0, 0} : new int[]{b(var3.getAttribute("logicalScreenWidth")), b(var3.getAttribute("logicalScreenHeight"))};
         }
      } catch (Exception var4) {
         return new int[]{0, 0};
      }
   }

   private static GifTexture.GifFrameMeta a(ImageReader var0, int var1) {
      GifTexture.GifFrameMeta var2 = new GifTexture.GifFrameMeta();

      try {
         IIOMetadata var3 = var0.getImageMetadata(var1);
         IIOMetadataNode var4 = (IIOMetadataNode)var3.getAsTree(var3.getNativeMetadataFormatName());
         IIOMetadataNode var5 = a(var4, "ImageDescriptor");
         if (var5 != null) {
            var2.a = b(var5.getAttribute("imageLeftPosition"));
            var2.b = b(var5.getAttribute("imageTopPosition"));
         }

         IIOMetadataNode var6 = a(var4, "GraphicControlExtension");
         if (var6 != null) {
            var2.c = b(var6.getAttribute("delayTime")) * 10;
            String var7 = var6.getAttribute("disposalMethod");
            if (var7 != null && !var7.isEmpty()) {
               var2.d = var7;
            }
         }
      } catch (Exception var8) {
      }

      return var2;
   }

   private static IIOMetadataNode a(IIOMetadataNode var0, String var1) {
      for (int var2 = 0; var2 < var0.getLength(); var2++) {
         if (var0.item(var2) instanceof IIOMetadataNode && var0.item(var2).getNodeName().equals(var1)) {
            return (IIOMetadataNode)var0.item(var2);
         }
      }

      return null;
   }

   private static int b(String var0) {
      try {
         return var0 != null && !var0.isEmpty() ? Integer.parseInt(var0) : 0;
      } catch (NumberFormatException var2) {
         return 0;
      }
   }

   private static String c(String var0) {
      StringBuilder var1 = new StringBuilder();

      for (char var5 : var0.toCharArray()) {
         var1.append(Character.isLetterOrDigit(var5) ? Character.toLowerCase(var5) : '_');
      }

      return var1.toString();
   }

   @Environment(EnvType.CLIENT)
   private static final class Decoded {
      final NativeImage[] a;
      final int[] b;
      final int c;

      Decoded(NativeImage[] var1, int[] var2, int var3) {
         this.a = var1;
         this.b = var2;
         this.c = var3;
      }
   }

   @Environment(EnvType.CLIENT)
   private static final class GifFrameMeta {
      int a;
      int b;
      int c = 100;
      String d = "none";
   }
}
