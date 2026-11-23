package pulse.utils.render.core;

import java.util.Arrays;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class TransformStack {
   private float[] a = new float[144];
   private int b;
   private final float[] c = new float[9];

   public TransformStack() {
      this.b = 0;
      a(this.a, 0);
   }

   public void a() {
      this.b = 0;
      a(this.a, 0);
   }

   public void b() {
      int var1 = this.e();
      a(this.a, var1);
   }

   public void a(float var1) {
      float var2 = (float)Math.toRadians(var1);
      float var3 = (float)Math.cos(var2);
      float var4 = (float)Math.sin(var2);
      int var5 = this.b * 9;
      int var6 = this.e();
      a(this.a, var5, var3, -var4, 0.0F, var4, var3, 0.0F, 0.0F, 0.0F, 1.0F, this.a, var6);
   }

   public void a(float var1, float var2) {
      int var3 = this.b * 9;
      int var4 = this.e();
      float[] var5 = this.a;
      float var6 = var5[var3];
      float var7 = var5[var3 + 1];
      float var8 = var5[var3 + 3];
      float var9 = var5[var3 + 4];
      var5[var4] = var6;
      var5[var4 + 1] = var7;
      var5[var4 + 2] = var6 * var1 + var7 * var2 + var5[var3 + 2];
      var5[var4 + 3] = var8;
      var5[var4 + 4] = var9;
      var5[var4 + 5] = var8 * var1 + var9 * var2 + var5[var3 + 5];
      var5[var4 + 6] = 0.0F;
      var5[var4 + 7] = 0.0F;
      var5[var4 + 8] = 1.0F;
   }

   public void b(float var1, float var2) {
      this.a(-var1, -var2);
   }

   public void a(float var1, float var2, float var3, float var4) {
      float var5 = var3 - var3 * var1;
      float var6 = var4 - var4 * var2;
      int var7 = this.b * 9;
      int var8 = this.e();
      float[] var9 = this.a;
      float var10 = var9[var7];
      float var11 = var9[var7 + 1];
      float var12 = var9[var7 + 3];
      float var13 = var9[var7 + 4];
      var9[var8] = var10 * var1;
      var9[var8 + 1] = var11 * var2;
      var9[var8 + 2] = var10 * var5 + var11 * var6 + var9[var7 + 2];
      var9[var8 + 3] = var12 * var1;
      var9[var8 + 4] = var13 * var2;
      var9[var8 + 5] = var12 * var5 + var13 * var6 + var9[var7 + 5];
      var9[var8 + 6] = 0.0F;
      var9[var8 + 7] = 0.0F;
      var9[var8 + 8] = 1.0F;
   }

   public void a(float var1, float var2, float var3) {
      this.a(var1, var1, var2, var3);
   }

   public void a(float var1, float var2, float var3, float var4, float var5, float var6) {
      int var7 = this.b * 9;
      int var8 = this.e();
      a(this.a, var7, var1, var2, var3, var4, var5, var6, 0.0F, 0.0F, 1.0F, this.a, var8);
   }

   public void a(float[] var1) {
      if (var1 == null) {
         throw new IllegalArgumentException("matrix must not be null");
      } else if (var1.length != 9) {
         throw new IllegalArgumentException("matrix must have length 9");
      } else {
         for (float var5 : var1) {
            if (!Float.isFinite(var5)) {
               throw new IllegalArgumentException("matrix entries must be finite");
            }
         }

         System.arraycopy(var1, 0, this.a, this.b * 9, 9);
      }
   }

   public void c() {
      if (this.b > 0) {
         this.b--;
      }
   }

   public void a(int var1) {
      for (int var2 = 0; var2 < var1; var2++) {
         if (this.b > 0) {
            this.b--;
         }
      }
   }

   public float[] d() {
      System.arraycopy(this.a, this.b * 9, this.c, 0, 9);
      return this.c;
   }

   private int e() {
      int var1 = (this.b + 1) * 9;
      if (var1 + 9 > this.a.length) {
         this.a = Arrays.copyOf(this.a, this.a.length * 2);
      }

      this.b++;
      return var1;
   }

   private static void a(float[] var0, int var1) {
      var0[var1] = 1.0F;
      var0[var1 + 1] = 0.0F;
      var0[var1 + 2] = 0.0F;
      var0[var1 + 3] = 0.0F;
      var0[var1 + 4] = 1.0F;
      var0[var1 + 5] = 0.0F;
      var0[var1 + 6] = 0.0F;
      var0[var1 + 7] = 0.0F;
      var0[var1 + 8] = 1.0F;
   }

   private static void a(
      float[] var0,
      int var1,
      float var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float[] var11,
      int var12
   ) {
      float var13 = var0[var1];
      float var14 = var0[var1 + 1];
      float var15 = var0[var1 + 2];
      float var16 = var0[var1 + 3];
      float var17 = var0[var1 + 4];
      float var18 = var0[var1 + 5];
      float var19 = var0[var1 + 6];
      float var20 = var0[var1 + 7];
      float var21 = var0[var1 + 8];
      var11[var12] = var13 * var2 + var14 * var5 + var15 * var8;
      var11[var12 + 1] = var13 * var3 + var14 * var6 + var15 * var9;
      var11[var12 + 2] = var13 * var4 + var14 * var7 + var15 * var10;
      var11[var12 + 3] = var16 * var2 + var17 * var5 + var18 * var8;
      var11[var12 + 4] = var16 * var3 + var17 * var6 + var18 * var9;
      var11[var12 + 5] = var16 * var4 + var17 * var7 + var18 * var10;
      var11[var12 + 6] = var19 * var2 + var20 * var5 + var21 * var8;
      var11[var12 + 7] = var19 * var3 + var20 * var6 + var21 * var9;
      var11[var12 + 8] = var19 * var4 + var20 * var7 + var21 * var10;
   }
}
