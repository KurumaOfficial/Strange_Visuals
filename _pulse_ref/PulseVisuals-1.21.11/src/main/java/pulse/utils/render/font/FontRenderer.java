package pulse.utils.render.font;

import it.unimi.dsi.fastutil.objects.Object2FloatMap;
import it.unimi.dsi.fastutil.objects.Object2FloatOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.awt.Color;
import java.awt.Font;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.awt.geom.AffineTransform;
import java.util.Arrays;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import pulse.Pulse;
import pulse.utils.render.core.Renderer2D;

@Environment(EnvType.CLIENT)
public class FontRenderer {
   private static final FontRenderContext a = new FontRenderContext(new AffineTransform(), true, true);
   private final ObjectList<GlyphMap> b = new ObjectArrayList<>();
   private Glyph[] c = new Glyph[64];
   private float[] d = new float[64];
   private float[] e = new float[64];
   private int[] f = new int[64];
   private int g;
   private static final int h = 4096;
   private final Object2FloatMap<String> i = new Object2FloatOpenHashMap<>();
   private final Object2ObjectMap<String, float[]> j = new Object2ObjectOpenHashMap<>();
   private final Object2FloatMap<String> k = new Object2FloatOpenHashMap<>();
   private Font l;
   private float m;

   public FontRenderer(Font var1, float var2) {
      this.i.defaultReturnValue(-1.0F);
      this.k.defaultReturnValue(-1.0F);
      this.a(var1, var2);
   }

   public void a(Font var1) {
      this.l = var1;
      this.d();
   }

   public void a(float var1) {
      this.m = var1;
      this.d();
   }

   private void d() {
      this.i.clear();
      this.j.clear();
      this.k.clear();
   }

   public float a() {
      return this.m;
   }

   public Font b() {
      return this.l;
   }

   private void a(Font var1, float var2) {
      this.m = var2;
      this.l = var1.deriveFont(var2 * 2.0F);
   }

   @Contract(
      value = "-> new",
      pure = true
   )
   @NotNull
   public static Identifier c() {
      return Identifier.of("pulse", "temp/" + e());
   }

   private static String e() {
      Random var0 = new Random();
      return IntStream.range(0, 32).mapToObj(var1 -> String.valueOf((char)(97 + var0.nextInt(26)))).collect(Collectors.joining());
   }

   private GlyphMap a(char var1, char var2) {
      GlyphMap var3 = new GlyphMap(var1, var2, this.l, c(), 5);
      this.b.add(var3);
      return var3;
   }

   private Glyph b(char var1) {
      for (GlyphMap var3 : this.b) {
         if (var3.b(var1)) {
            return var3.a(var1);
         }
      }

      char var4 = (char)a((int)var1);
      return this.a(var4, (char)(var4 + 256)).a(var1);
   }

   private static int a(int var0) {
      return 256 * (int)Math.floor(var0 / 256.0);
   }

   public void a(String var1, double var2, double var4, MatrixStack var6) {
      this.a(var1, var2, var4, Color.WHITE, var6);
   }

   public void a(String var1, double var2, double var4, Color var6, MatrixStack var7) {
      this.a(var7, var1, var2, var4, var6.getRGB());
   }

   public void a(String var1, double var2, double var4, Color var6, Color var7, MatrixStack var8) {
      float var9 = this.b(var1);
      this.a(var8, var1, var2, var4, var6.getRGB(), var7.getRGB(), var9);
   }

   public void b(String var1, double var2, double var4, Color var6, MatrixStack var7) {
      double var8 = this.a(var1);
      double var10 = var2 - var8 / 2.0;
      this.a(var1, var10, var4, var6, var7);
   }

   public void c(String var1, double var2, double var4, Color var6, MatrixStack var7) {
      double var8 = this.b(var1);
      double var10 = var4 - var8 / 2.0;
      this.a(var1, var2, var10, var6, var7);
   }

   public void a(MatrixStack var1, String var2, double var3, double var5, int var7) {
      Renderer2D var8 = Pulse.l().o();
      if (var8 != null) {
         var3 = Math.round(var3 * 2.0) / 2.0;
         var5 = Math.round(var5 * 2.0) / 2.0;
         boolean var9 = false;
         if (var1 != null) {
            Matrix4f var10 = var1.peek().getPositionMatrix();
            float var11 = var10.m00();
            float var12 = var10.m10();
            float var13 = var10.m30();
            float var14 = var10.m01();
            float var15 = var10.m11();
            float var16 = var10.m31();
            if (var11 != 1.0F || var12 != 0.0F || var13 != 0.0F || var14 != 0.0F || var15 != 1.0F || var16 != 0.0F) {
               var8.a(var11, var12, var13, var14, var15, var16);
               var9 = true;
            }
         }

         var8.a((float)var3, (float)var5);
         var8.b(0.5F, 0.5F);

         try {
            int var22 = var2.length();
            float[] var23 = this.c(var2);
            float var24 = 0.0F;
            int var25 = 0;
            this.g = 0;

            for (int var26 = 0; var26 < var22; var26++) {
               char var27 = var2.charAt(var26);
               if (var27 == '\n') {
                  var24 += this.a(var2, var25, var26) - 2.0F;
                  var25 = var26 + 1;
               } else {
                  Glyph var28 = this.b(var27);
                  if (var28 != null && var28.e() != ' ') {
                     this.a(var28, var23[var26 - var25], var24, var7);
                  }
               }
            }

            this.a(var8);
         } finally {
            this.g = 0;
            var8.h();
            var8.g();
            if (var9) {
               var8.g();
            }
         }
      }
   }

   private void a(Glyph var1, float var2, float var3, int var4) {
      if (this.g == this.c.length) {
         int var5 = this.g << 1;
         this.c = Arrays.copyOf(this.c, var5);
         this.d = Arrays.copyOf(this.d, var5);
         this.e = Arrays.copyOf(this.e, var5);
         this.f = Arrays.copyOf(this.f, var5);
      }

      this.c[this.g] = var1;
      this.d[this.g] = var2;
      this.e[this.g] = var3;
      this.f[this.g] = var4;
      this.g++;
   }

   public void a(MatrixStack var1, String var2, double var3, double var5, int var7, int var8, float var9) {
      int var10 = a(var7, var8);
      this.a(var1, var2, var3, var5, var10);
   }

   private static int a(int var0, int var1) {
      int var2 = var0 >> 16 & 0xFF;
      int var3 = var0 >> 8 & 0xFF;
      int var4 = var0 & 0xFF;
      int var5 = var0 >>> 24 & 0xFF;
      int var6 = var1 >> 16 & 0xFF;
      int var7 = var1 >> 8 & 0xFF;
      int var8 = var1 & 0xFF;
      int var9 = var1 >>> 24 & 0xFF;
      int var10 = var2 + var6 >>> 1;
      int var11 = var3 + var7 >>> 1;
      int var12 = var4 + var8 >>> 1;
      int var13 = var5 + var9 >>> 1;
      return var13 << 24 | var10 << 16 | var11 << 8 | var12;
   }

   public void b(MatrixStack var1, String var2, double var3, double var5, int var7) {
      this.a(var1, var2, var3 - this.a(var2) / 2.0F, var5, var7);
   }

   private static int a(Identifier var0) {
      AbstractTexture var1 = MinecraftClient.getInstance().getTextureManager().getTexture(var0);
      if (var1 == null) {
         return 0;
      } else {
         return var1.getGlTexture() instanceof GlTexture var2 ? var2.getGlId() : 0;
      }
   }

   private void a(Renderer2D var1) {
      for (int var2 = 0; var2 < this.g; var2++) {
         Glyph var3 = this.c[var2];
         if (var3 != null) {
            GlyphMap var4 = var3.f();
            int var5 = a(var4.a);

            for (int var6 = var2; var6 < this.g; var6++) {
               Glyph var7 = this.c[var6];
               if (var7 != null && var7.f() == var4) {
                  this.c[var6] = null;
                  if (var5 > 0) {
                     float var8 = this.d[var6];
                     float var9 = this.e[var6];
                     float var10 = var7.c();
                     float var11 = var7.d();
                     float var12 = (float)var7.a() / var4.b;
                     float var13 = (float)var7.b() / var4.c;
                     float var14 = (float)(var7.a() + var7.c()) / var4.b;
                     float var15 = (float)(var7.b() + var7.d()) / var4.c;
                     var1.b(var5, var8, var9, var10, var11, var12, var13, var14, var15, this.f[var6]);
                  }
               }
            }
         }
      }
   }

   private float[] c(String var1) {
      if (var1.isEmpty()) {
         return new float[0];
      } else {
         float[] var2 = this.j.get(var1);
         if (var2 != null) {
            return var2;
         } else {
            String var3 = var1.split("\n")[0];
            float[] var4 = new float[var3.length()];
            GlyphVector var5 = this.l.createGlyphVector(a, var3);
            var4[0] = 0.0F;
            float var6 = 0.0F;

            for (int var7 = 1; var7 < var3.length(); var7++) {
               float var8 = (float)var5.getGlyphPosition(var7 - 1).getX();
               float var9 = (float)var5.getGlyphPosition(var7).getX();
               float var10 = var9 - var8;
               var6 += Math.round(var10);
               var4[var7] = var6;
            }

            if (this.j.size() >= 4096) {
               this.j.clear();
            }

            this.j.put(var1, var4);
            return var4;
         }
      }
   }

   public float a(String var1) {
      if (var1.isEmpty()) {
         return 0.0F;
      } else {
         float var2 = this.i.getFloat(var1);
         if (var2 >= 0.0F) {
            return var2;
         } else {
            float var3 = 0.0F;

            for (String var7 : var1.split("\n")) {
               if (!var7.isEmpty()) {
                  GlyphVector var8 = this.l.createGlyphVector(a, var7);
                  float var9 = 0.0F;

                  for (int var10 = 1; var10 <= var7.length(); var10++) {
                     float var11 = (float)var8.getGlyphPosition(var10 - 1).getX();
                     float var12 = (float)var8.getGlyphPosition(var10).getX();
                     var9 += Math.round(var12 - var11);
                  }

                  var3 = Math.max(var3, var9);
               }
            }

            float var13 = (float)(Math.round(var3 / 2.0F * 2.0) / 2.0);
            if (this.i.size() >= 4096) {
               this.i.clear();
            }

            this.i.put(var1, var13);
            return var13;
         }
      }
   }

   public float b(String var1) {
      float var2 = this.k.getFloat(var1);
      if (var2 >= 0.0F) {
         return var2;
      } else {
         String var3 = var1.isEmpty() ? " " : var1;
         float var4 = 0.0F;
         float var5 = 0.0F;

         for (int var6 = 0; var6 < var3.length(); var6++) {
            char var7 = var3.charAt(var6);
            if (var7 == '\n') {
               var4 = var4 == 0.0F ? this.b(' ').d() : var4;
               var5 += var4;
               var4 = 0.0F;
            } else {
               Glyph var8 = this.b(var7);
               var4 = Math.max(var8 == null ? 0.0F : var8.d(), var4);
            }
         }

         float var10 = var4 + var5;
         if (this.k.size() >= 4096) {
            this.k.clear();
         }

         this.k.put(var1, var10);
         return var10;
      }
   }

   private float a(String var1, int var2, int var3) {
      float var4 = 0.0F;

      for (int var5 = var2; var5 < var3; var5++) {
         Glyph var6 = this.b(var1.charAt(var5));
         var4 = Math.max(var6 == null ? 0.0F : var6.d(), var4);
      }

      if (var4 == 0.0F) {
         var4 = this.b(' ').d();
      }

      return var4;
   }

   public float a(char var1) {
      GlyphVector var2 = this.l.createGlyphVector(a, String.valueOf(var1));
      float var3 = Math.round((float)var2.getGlyphPosition(1).getX());
      return (float)(Math.round(var3 / 2.0F * 2.0) / 2.0);
   }

   public float a(String var1, int var2) {
      if (!var1.isEmpty() && var2 > 0) {
         if (var2 > var1.length()) {
            var2 = var1.length();
         }

         GlyphVector var3 = this.l.createGlyphVector(a, var1);
         float var4 = 0.0F;

         for (int var5 = 1; var5 <= var2; var5++) {
            float var6 = (float)var3.getGlyphPosition(var5 - 1).getX();
            float var7 = (float)var3.getGlyphPosition(var5).getX();
            var4 += Math.round(var7 - var6);
         }

         return (float)(Math.round(var4 / 2.0F * 2.0) / 2.0);
      } else {
         return 0.0F;
      }
   }

   public int a(String var1, float var2) {
      if (!var1.isEmpty() && !(var2 <= 0.0F)) {
         GlyphVector var3 = this.l.createGlyphVector(a, var1);
         float var4 = var2 * 2.0F;
         float[] var5 = new float[var1.length() + 1];
         var5[0] = 0.0F;

         for (int var6 = 1; var6 <= var1.length(); var6++) {
            float var7 = (float)var3.getGlyphPosition(var6 - 1).getX();
            float var8 = (float)var3.getGlyphPosition(var6).getX();
            var5[var6] = var5[var6 - 1] + Math.round(var8 - var7);
         }

         for (int var9 = 0; var9 < var1.length(); var9++) {
            float var10 = (var5[var9] + var5[var9 + 1]) / 2.0F;
            if (var4 < var10) {
               return var9;
            }
         }

         return var1.length();
      } else {
         return 0;
      }
   }

   public String a(String var1, int var2, boolean var3) {
      return var3 ? this.c(var1, var2) : this.b(var1, var2);
   }

   public String b(String var1, int var2) {
      return var1.substring(0, this.d(var1, var2));
   }

   private int d(String var1, int var2) {
      if (var1.isEmpty()) {
         return 0;
      } else {
         GlyphVector var3 = this.l.createGlyphVector(a, var1);
         float var4 = var2 * 2.0F;
         float var5 = 0.0F;

         for (int var6 = 1; var6 <= var1.length(); var6++) {
            float var7 = (float)var3.getGlyphPosition(var6 - 1).getX();
            float var8 = (float)var3.getGlyphPosition(var6).getX();
            var5 += Math.round(var8 - var7);
            if (var5 > var4) {
               return var6 - 1;
            }
         }

         return var1.length();
      }
   }

   public String c(String var1, int var2) {
      if (var1.isEmpty()) {
         return var1;
      } else {
         GlyphVector var3 = this.l.createGlyphVector(a, var1);
         float var4 = var2 * 2.0F;
         float[] var5 = new float[var1.length() + 1];
         var5[0] = 0.0F;

         for (int var6 = 1; var6 <= var1.length(); var6++) {
            float var7 = (float)var3.getGlyphPosition(var6 - 1).getX();
            float var8 = (float)var3.getGlyphPosition(var6).getX();
            var5[var6] = var5[var6 - 1] + Math.round(var8 - var7);
         }

         float var9 = var5[var1.length()];
         if (var9 <= var4) {
            return var1;
         } else {
            for (int var10 = 1; var10 < var1.length(); var10++) {
               float var11 = var9 - var5[var10];
               if (var11 <= var4) {
                  return var1.substring(var10);
               }
            }

            return "";
         }
      }
   }

   @FunctionalInterface
   @Environment(EnvType.CLIENT)
   public interface CharacterVisitor {
      boolean a(int var1, char var2);
   }
}
