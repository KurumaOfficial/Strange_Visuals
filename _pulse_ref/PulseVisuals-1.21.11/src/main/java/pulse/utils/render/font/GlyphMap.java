package pulse.utils.render.font;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.WritableRaster;
import java.util.ArrayList;
import java.util.Arrays;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.texture.NativeImage.Format;
import net.minecraft.util.Identifier;

@Environment(EnvType.CLIENT)
public class GlyphMap {
   public final Identifier a;
   private final Glyph[] d;
   private final char e;
   private final char f;
   private final Font g;
   private final int h;
   public int b;
   public int c;
   private boolean i = false;

   public GlyphMap(char var1, char var2, Font var3, Identifier var4, int var5) {
      this.e = var1;
      this.f = var2;
      this.d = new Glyph[Math.max(0, var2 - var1)];
      this.g = var3;
      this.a = var4;
      this.h = var5;
   }

   public static void a(Identifier var0, BufferedImage var1) {
      int var2 = var1.getWidth();
      int var3 = var1.getHeight();
      NativeImage var4 = new NativeImage(Format.RGBA, var2, var3, false);
      WritableRaster var5 = var1.getRaster();
      ColorModel var6 = var1.getColorModel();
      Object var7 = a(var5);

      for (int var8 = 0; var8 < var3; var8++) {
         for (int var9 = 0; var9 < var2; var9++) {
            var5.getDataElements(var9, var8, var7);
            int var10 = var6.getAlpha(var7);
            int var11 = var6.getRed(var7);
            int var12 = var6.getGreen(var7);
            int var13 = var6.getBlue(var7);
            int var14 = var10 << 24 | var11 << 16 | var12 << 8 | var13;
            var4.setColorArgb(var9, var8, var14);
         }
      }

      NativeImageBackedTexture var15 = new NativeImageBackedTexture(() -> var0.toString(), var4);
      Runnable var16 = () -> MinecraftClient.getInstance().getTextureManager().registerTexture(var0, var15);
      if (RenderSystem.isOnRenderThread()) {
         var16.run();
      } else {
         RenderSystem.queueFencedTask(var16);
      }
   }

   private static Object a(WritableRaster var0) {
      int var1 = var0.getDataBuffer().getDataType();
      int var2 = var0.getNumDataElements();
      switch (var1) {
         case 0:
            return new byte[var2];
         case 1:
            return new short[var2];
         case 2:
         default:
            throw new IllegalArgumentException("Unsupported data buffer type: " + var1);
         case 3:
            return new int[var2];
      }
   }

   public Glyph a(char var1) {
      if (!this.i) {
         this.a();
      }

      int var2 = var1 - this.e;
      return var2 >= 0 && var2 < this.d.length ? this.d[var2] : null;
   }

   public boolean b(char var1) {
      return var1 >= this.e && var1 < this.f;
   }

   private Font c(char var1) {
      return this.g.canDisplay(var1) ? this.g : new Font("SansSerif", 0, this.g.getSize());
   }

   public void a() {
      if (!this.i) {
         int var1 = this.f - this.e - 1;
         int var2 = (int)(Math.ceil(Math.sqrt(var1)) * 1.5);
         Arrays.fill(this.d, null);
         int var3 = 0;
         int var4 = 0;
         int var5 = 0;
         int var6 = 0;
         int var7 = 0;
         int var8 = 0;
         int var9 = 0;
         ArrayList<Glyph> var10 = new ArrayList<>();
         AffineTransform var11 = new AffineTransform();

         for (FontRenderContext var12 = new FontRenderContext(var11, true, false); var3 <= var1; var4++) {
            char var13 = (char)(this.e + var3);
            Font var14 = this.c(var13);
            Rectangle2D var15 = var14.getStringBounds(String.valueOf(var13), var12);
            int var16 = (int)Math.ceil(var15.getWidth());
            int var17 = (int)Math.ceil(var15.getHeight());
            var3++;
            var5 = Math.max(var5, var7 + var16);
            var6 = Math.max(var6, var8 + var17);
            if (var4 >= var2) {
               var7 = 0;
               var8 += var9 + this.h;
               var4 = 0;
               var9 = 0;
            }

            var9 = Math.max(var9, var17);
            var10.add(new Glyph(var7, var8, var16, var17, var13, this));
            var7 += var16 + this.h;
         }

         BufferedImage var18 = new BufferedImage(Math.max(var5 + this.h, 1), Math.max(var6 + this.h, 1), 2);
         this.b = var18.getWidth();
         this.c = var18.getHeight();
         Graphics2D var19 = var18.createGraphics();
         var19.setColor(new Color(255, 255, 255, 0));
         var19.fillRect(0, 0, this.b, this.c);
         var19.setColor(Color.WHITE);
         var19.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
         var19.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
         var19.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

         for (Glyph var21 : var10) {
            var19.setFont(this.c(var21.e()));
            FontMetrics var22 = var19.getFontMetrics();
            var19.drawString(String.valueOf(var21.e()), var21.a(), var21.b() + var22.getAscent());
            this.d[var21.e() - this.e] = var21;
         }

         a(this.a, var18);
         this.i = true;
      }
   }
}
