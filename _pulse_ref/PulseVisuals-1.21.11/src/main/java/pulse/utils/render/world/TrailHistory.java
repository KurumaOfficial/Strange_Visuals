package pulse.utils.render.world;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public final class TrailHistory {
   private static final int d = 512;
   private static final int e = 511;
   private final double[] f = new double[512];
   private final double[] g = new double[512];
   private final double[] h = new double[512];
   private final double[] i = new double[512];
   private int j;
   public double a;
   public double b;
   public double c;

   public void a() {
      this.j = 0;
   }

   public double b() {
      return this.g[this.j - 1 & 511];
   }

   public double c() {
      return this.h[this.j - 1 & 511];
   }

   public double d() {
      return this.i[this.j - 1 & 511];
   }

   public void a(double var1, double var3, double var5, double var7) {
      if (this.j > 0) {
         int var9 = this.j - 1 & 511;
         double var10 = var3 - this.g[var9];
         double var12 = var5 - this.h[var9];
         double var14 = var7 - this.i[var9];
         if (var10 * var10 + var12 * var12 + var14 * var14 > 64.0) {
            this.j = 0;
         }
      }

      int var16 = this.j != 0 && !(var1 - this.f[this.j - 1 & 511] > 0.004000000043694937) ? this.j - 1 & 511 : this.j++ & 511;
      this.f[var16] = var1;
      this.g[var16] = var3;
      this.h[var16] = var5;
      this.i[var16] = var7;
   }

   public void a(double var1) {
      int var3 = this.j - 1;
      int var4 = Math.max(0, this.j - 512);

      while (var3 > var4 && this.f[var3 & 511] > var1) {
         var3--;
      }

      int var5 = var3 & 511;
      if (!(this.f[var5] > var1) && var3 < this.j - 1) {
         int var6 = var3 + 1 & 511;
         double var7 = this.f[var6] - this.f[var5];
         double var9 = var7 > 1.000000002277963E-6 ? (var1 - this.f[var5]) / var7 : 1.0;
         this.a = this.g[var5] + (this.g[var6] - this.g[var5]) * var9;
         this.b = this.h[var5] + (this.h[var6] - this.h[var5]) * var9;
         this.c = this.i[var5] + (this.i[var6] - this.i[var5]) * var9;
      } else {
         this.a = this.g[var5];
         this.b = this.h[var5];
         this.c = this.i[var5];
      }
   }

   public void b(double var1) {
      double var3 = 0.0;
      double var5 = 0.0;
      double var7 = 0.0;

      for (int var9 = -2; var9 <= 2; var9++) {
         this.a(var1 + var9 * 0.025000000284233083);
         int var10 = 3 - Math.abs(var9);
         var3 += this.a * var10;
         var5 += this.b * var10;
         var7 += this.c * var10;
      }

      this.a = var3 / 9.0;
      this.b = var5 / 9.0;
      this.c = var7 / 9.0;
   }
}
