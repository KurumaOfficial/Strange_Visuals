package pulse.utils.render.particle;

import java.util.ArrayDeque;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

@Environment(EnvType.CLIENT)
public final class AeStar extends AeParticle {
   public static final Identifier i = Identifier.of("pulse", "textures/particle/particle_flare_001.png");
   private final int j;
   private final float k;
   private final boolean l;
   private static final int m = 4;
   private final boolean n = a(0, 1) == 0;
   private final Vector3f o = new Vector3f();
   private final ArrayDeque<Vector3f> p = new ArrayDeque<>(5);
   private final int q;
   private final Vector3f[] r;
   private static final Quaternionf s = new Quaternionf();
   private static final Vector3f t = new Vector3f();
   private static final Vector3f u = new Vector3f();
   private static boolean v;

   private static void a(Camera var0) {
      Quaternionf var1 = var0.getRotation();
      if (!v || !s.equals(var1)) {
         s.set(var1);
         var1.transform(1.0F, 0.0F, 0.0F, t);
         var1.transform(0.0F, 1.0F, 0.0F, u);
         v = true;
      }
   }

   public AeStar(Vector3f var1, Vector3f var2, int var3, float var4, boolean var5, int var6, int var7, int var8) {
      super(var1, var6, var7, var8);
      this.j = var3;
      this.k = var4;
      this.l = var5;
      this.c.set(var2);
      this.q = AeColors.a(var3, -0.1F);
      this.r = new Vector3f[5];

      for (int var9 = 0; var9 < this.r.length; var9++) {
         this.r[var9] = new Vector3f();
      }
   }

   public AeStar(Vector3f var1, Vector3f var2, int var3, float var4, boolean var5) {
      this(var1, var2, var3, var4, var5, a(50, 70), 6, 20);
   }

   @Override
   public AeParticle.Layer a() {
      return AeParticle.Layer.a;
   }

   @Override
   public Identifier b() {
      return i;
   }

   @Override
   protected void d() {
      if (this.p.size() >= 4) {
         this.p.removeFirst();
      }

      this.p.addLast(new Vector3f(this.a));
      this.a.add(this.c);
      this.c.add(a(-0.007F, 0.007F), a(-0.002F, 0.002F), a(-0.007F, 0.007F));
      if (this.g > this.d - 12) {
         float var1 = this.c.length();
         if (var1 > 1.0E-6F) {
            float var2 = a(-0.01F, 0.01F);
            this.c.add(this.c.x / var1 * var2, this.c.y / var1 * var2, this.c.z / var1 * var2);
         }
      }

      if (this.l) {
         for (int var4 = 0; var4 < 3; var4++) {
            Vector3f var5 = new Vector3f(this.a).add(a(-0.03F, 0.03F), a(-0.03F, 0.03F), a(-0.03F, 0.03F));
            Vector3f var3 = new Vector3f(-this.c.x * 0.1F + a(-0.03F, 0.03F), -this.c.y * 0.1F + a(-0.03F, 0.03F), -this.c.z * 0.1F + a(-0.03F, 0.03F));
            AeParticleSystem.a(new AeStar(var5, var3, this.j, this.k * 0.45F * this.a(1.0F), false, a(12, 20), 2, 8));
         }
      }
   }

   @Override
   public void a(VertexConsumer var1, Matrix4f var2, Camera var3, float var4, double var5, double var7, double var9) {
      float var11 = this.a(var4);
      if (!(var11 <= 0.0F)) {
         Vector3f var12 = this.a(var4, this.o);
         float var13 = AeColors.a(this.j);
         a(var3);
         Vector3f var14 = t;
         Vector3f var15 = u;
         float var16 = (float)(var12.x - var5);
         float var17 = (float)(var12.y - var7);
         float var18 = (float)(var12.z - var9);

         for (int var19 = 0; var19 < 2; var19++) {
            float var20 = this.k * 0.5F * var11;
            int var21;
            if (var19 == 1) {
               double var22 = this.l ? 1.0 : Math.sin(this.g * 0.20000003591424148);
               double var24 = Math.max(var22, 0.10000000023288766);
               var21 = AeColors.a(this.q, (int)(var13 * var24));
               var20 += (float)var24 * 0.015F;
            } else {
               var20 *= 6.0F;
               var21 = AeColors.a(this.j, (int)(var13 * var11 * 0.020000010282032337));
            }

            a(var1, var2, var16, var17, var18, var14, var15, var20, var21);
         }
      }
   }

   @Override
   public void b(VertexConsumer var1, Matrix4f var2, Camera var3, float var4, double var5, double var7, double var9) {
      if (!this.n && !this.l && !this.p.isEmpty()) {
         float var11 = this.a(var4);
         if (!(var11 <= 0.0F)) {
            Vector3f var12 = this.a(var4, this.o);
            int var13 = (int)(var11 * AeColors.a(this.j));
            int var14 = this.p.size() + 1;
            Vector3f[] var15 = this.r;
            int var16 = 0;

            for (Vector3f var18 : this.p) {
               var15[var16++].set((float)(var18.x - var5), (float)(var18.y - var7), (float)(var18.z - var9));
            }

            var15[var16].set((float)(var12.x - var5), (float)(var12.y - var7), (float)(var12.z - var9));
            int var23 = Math.max(1, var14 - 1);

            for (int var24 = 0; var24 < var14 - 1; var24++) {
               float var19 = (float)var24 / var23;
               float var20 = (float)(var24 + 1) / var23;
               Vector3f var21 = var15[var24];
               Vector3f var22 = var15[var24 + 1];
               a(var1, var2, var21.x, var21.y, var21.z, AeColors.a(this.j, (int)(var13 * var19 * var19)));
               a(var1, var2, var22.x, var22.y, var22.z, AeColors.a(this.j, (int)(var13 * var20 * var20)));
            }
         }
      }
   }

   private static void a(VertexConsumer var0, Matrix4f var1, float var2, float var3, float var4, Vector3f var5, Vector3f var6, float var7, int var8) {
      int var9 = AeColors.a(var8);
      int var10 = AeColors.b(var8);
      int var11 = AeColors.c(var8);
      int var12 = AeColors.d(var8);
      float var13 = var5.x * var7;
      float var14 = var5.y * var7;
      float var15 = var5.z * var7;
      float var16 = var6.x * var7;
      float var17 = var6.y * var7;
      float var18 = var6.z * var7;
      var0.vertex(var1, var2 - var13 - var16, var3 - var14 - var17, var4 - var15 - var18).texture(0.0F, 0.0F).color(var10, var11, var12, var9);
      var0.vertex(var1, var2 + var13 - var16, var3 + var14 - var17, var4 + var15 - var18).texture(1.0F, 0.0F).color(var10, var11, var12, var9);
      var0.vertex(var1, var2 + var13 + var16, var3 + var14 + var17, var4 + var15 + var18).texture(1.0F, 1.0F).color(var10, var11, var12, var9);
      var0.vertex(var1, var2 - var13 + var16, var3 - var14 + var17, var4 - var15 + var18).texture(0.0F, 1.0F).color(var10, var11, var12, var9);
   }

   private static void a(VertexConsumer var0, Matrix4f var1, float var2, float var3, float var4, int var5) {
      var0.vertex(var1, var2, var3, var4).color(AeColors.b(var5), AeColors.c(var5), AeColors.d(var5), AeColors.a(var5));
   }
}
