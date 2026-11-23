package pulse.utils.render.impl;

import java.awt.Color;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import pulse.utils.render.AlphaFramebuffer;
import pulse.utils.render.Render;
import pulse.utils.render.ScissorStack;
import pulse.utils.render.core.Renderer2D;
import pulse.utils.render.ScaleUtils;

@Environment(EnvType.CLIENT)
public class MinecraftRender implements Render {
   private final Renderer2D a;
   private final ScissorStack b = new ScissorStack(this);

   public MinecraftRender(Renderer2D var1) {
      this.a = var1;
   }

   private static int a(Color var0) {
      return var0.getRGB();
   }

   private boolean b(MatrixStack var1) {
      if (var1 == null) {
         return false;
      } else {
         Matrix4f var2 = var1.peek().getPositionMatrix();
         float var3 = var2.m00();
         float var4 = var2.m10();
         float var5 = var2.m30();
         float var6 = var2.m01();
         float var7 = var2.m11();
         float var8 = var2.m31();
         if (var3 == 1.0F && var4 == 0.0F && var5 == 0.0F && var6 == 0.0F && var7 == 1.0F && var8 == 0.0F) {
            return false;
         } else {
            this.a.a(var3, var4, var5, var6, var7, var8);
            return true;
         }
      }
   }

   private void a(boolean var1) {
      if (var1) {
         this.a.g();
      }
   }

   private static float b(float var0) {
      float var1 = ScaleUtils.d();
      return var1 > 0.0F ? var0 / var1 : var0;
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, Color var5, MatrixStack var6) {
      boolean var7 = this.b(var6);

      try {
         this.a.a(var1, var2, var3, var4, a(var5));
      } finally {
         this.a(var7);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, Color var6, MatrixStack var7) {
      boolean var8 = this.b(var7);

      try {
         this.a.a(var1, var2, var3, var4, b(var5), a(var6));
      } finally {
         this.a(var8);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, Color var6, Color var7, Color var8, Color var9, MatrixStack var10) {
      boolean var11 = this.b(var10);

      try {
         this.a.a(var1, var2, var3, var4, var5, a(var6), a(var7), a(var9), a(var8));
      } finally {
         this.a(var11);
      }
   }

   @Override
   public void a(
      float var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      Color var9,
      Color var10,
      Color var11,
      Color var12,
      MatrixStack var13
   ) {
      boolean var14 = this.b(var13);

      try {
         this.a.a(var1, var2, var3, var4, var5, var6, var8, var7, a(var9), a(var10), a(var12), a(var11));
      } finally {
         this.a(var14);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, Color var4, MatrixStack var5) {
      float var6 = var1 + var3;
      float var7 = var2 + var3;
      float var8 = var3 * 2.0F;
      boolean var9 = this.b(var5);

      try {
         this.a.a(var6 - 0.5F, var7 - 0.5F, 1.0F, 1.0F, 0.5F, var8, 0.0F, a(var4));
      } finally {
         this.a(var9);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, Color var7, MatrixStack var8) {
      boolean var9 = this.b(var8);

      try {
         this.a.a(var1, var2, var3, var4, var6, var5, var5 * 0.25F, a(var7));
      } finally {
         this.a(var9);
      }
   }

   @Override
   public void b(float var1, float var2, float var3, float var4, float var5, Color var6, MatrixStack var7) {
      boolean var8 = this.b(var7);

      try {
         this.a.a(var1, var2, var3, var4, a(var6), var5);
      } finally {
         this.a(var8);
      }
   }

   @Override
   public void b(float var1, float var2, float var3, float var4, float var5, float var6, Color var7, MatrixStack var8) {
      boolean var9 = this.b(var8);

      try {
         this.a.a(var1, var2, var3, var4, b(var5), a(var7), var6);
      } finally {
         this.a(var9);
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, MatrixStack var5) {
      boolean var6 = this.b(var5);

      try {
         this.a.a(var1, var2, var3, var4, -1);
      } finally {
         this.a(var6);
      }
   }

   @Override
   public void a(int var1, float var2, float var3, float var4, float var5, Color var6, MatrixStack var7) {
      boolean var8 = this.b(var7);

      try {
         this.a.a(var1, var2, var3, var4, var5, a(var6));
      } finally {
         this.a(var8);
      }
   }

   @Override
   public void a(Identifier var1, float var2, float var3, float var4, float var5, Color var6, MatrixStack var7) {
      int var8 = a(var1);
      if (var8 > 0) {
         boolean var9 = this.b(var7);

         try {
            this.a.a(var8, var2, var3, var4, var5, a(var6));
         } finally {
            this.a(var9);
         }
      }
   }

   @Override
   public void a(Identifier var1, float var2, float var3, float var4, float var5, float var6, Color var7, MatrixStack var8) {
      int var9 = a(var1);
      if (var9 > 0) {
         boolean var10 = this.b(var8);

         try {
            this.a.a(var9, var2, var3, var4, var5, 0.0F, 0.0F, 1.0F, 1.0F, b(var6));
         } finally {
            this.a(var10);
         }
      }
   }

   @Override
   public void a(
      Identifier var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      Color var11,
      MatrixStack var12
   ) {
      int var13 = a(var1);
      if (var13 > 0) {
         boolean var14 = this.b(var12);

         try {
            this.a.a(var13, var2, var3, var4, var5, var7, var8, var7 + var9, var8 + var10, b(var6));
         } finally {
            this.a(var14);
         }
      }
   }

   @Override
   public void b(
      Identifier var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      Color var11,
      MatrixStack var12
   ) {
      int var13 = a(var1);
      if (var13 > 0) {
         int var14 = GL11.glGetInteger(32873);
         GL11.glBindTexture(3553, var13);
         GL11.glTexParameteri(3553, 10241, 9728);
         GL11.glTexParameteri(3553, 10240, 9728);
         GL11.glBindTexture(3553, var14);
         boolean var15 = this.b(var12);

         try {
            this.a.a(var13, var2, var3, var4, var5, var7, var8, var7 + var9, var8 + var10, b(var6));
         } finally {
            this.a(var15);
         }
      }
   }

   private static int a(Identifier var0) {
      AbstractTexture var1 = MinecraftClient.getInstance().getTextureManager().getTexture(var0);
      if (var1 == null) {
         return 0;
      } else {
         return var1.getGlTexture() instanceof GlTexture var2 ? var2.getGlId() : 0;
      }
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, float var6, MatrixStack var7) {
      int var8 = (int)(Math.min(1.0F, Math.max(0.0F, var6)) * 255.0F) & 0xFF;
      int[] var9 = new int[]{
         var8 << 24 | 0xFF0000, var8 << 24 | 16776960, var8 << 24 | 0xFF00, var8 << 24 | 65535, var8 << 24 | 0xFF, var8 << 24 | 16711935, var8 << 24 | 0xFF0000
      };

      for (int var10 = 0; var10 < 6; var10++) {
         float var11 = var1 + var3 * var10 / 6.0F;
         float var12 = var1 + var3 * (var10 + 1) / 6.0F;
         float var13 = var12 - var11;
         float var14 = var10 == 0 ? var5 : 0.0F;
         float var15 = var10 == 5 ? var5 : 0.0F;
         this.a.a(var11, var2, var13, var4, var14, var15, var15, var14, var9[var10], var9[var10 + 1]);
      }
   }

   @Override
   public void b(float var1, float var2, float var3, float var4, float var5, float var6, MatrixStack var7) {
      int var8 = Color.HSBtoRGB(var6, 1.0F, 1.0F) | 0xFF000000;
      byte var9 = -1;
      byte var10 = 0;
      int var11 = -16777216;
      this.a.a(var1, var2, var3, var4, var5, var9, var8, var8, var9);
      this.a.a(var1, var2, var3, var4, var5, var10, var10, var11, var11);
   }

   @Override
   public void b(float var1, float var2, float var3, float var4, MatrixStack var5) {
      this.a.a((int)var1, (int)var2, (int)var3, (int)var4);
   }

   @Override
   public void a(float var1, float var2, float var3, float var4, float var5, MatrixStack var6) {
      this.a.a(var1, var2, var3, var4, var5, var5, var5, var5);
   }

   @Override
   public void a(MatrixStack var1) {
      this.a.e();
   }

   @Override
   public ScissorStack a() {
      return this.b;
   }

   @Override
   public void a(float var1) {
      this.a.d(var1);
   }

   @Override
   public void b() {
      this.a.i();
   }

   @Override
   public void c(float var1, float var2, float var3, float var4, MatrixStack var5) {
      AlphaFramebuffer.a(var1, var2, var3, var4);
   }

   @Override
   public void a(float var1, MatrixStack var2) {
      AlphaFramebuffer.a(this, var1, var2);
   }

   @Override
   public Window c() {
      return MinecraftClient.getInstance().getWindow();
   }

   @Override
   public Color a(Color var1, float var2) {
      int var3 = Math.max(0, Math.min(255, Math.round(var2 * 255.0F)));
      return new Color(var1.getRed(), var1.getGreen(), var1.getBlue(), var3);
   }

   @Override
   public Color a(Color var1, int var2) {
      return new Color(var1.getRed(), var1.getGreen(), var1.getBlue(), Math.max(0, Math.min(255, var2)));
   }
}
