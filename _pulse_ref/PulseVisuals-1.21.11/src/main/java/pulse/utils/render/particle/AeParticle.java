package pulse.utils.render.particle;

import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.joml.Vector3f;

@Environment(EnvType.CLIENT)
public abstract class AeParticle {
   public final Vector3f a;
   public final Vector3f b;
   public final Vector3f c = new Vector3f();
   public final int d;
   public final int e;
   public final int f;
   protected int g = 0;
   public boolean h = false;

   protected AeParticle(Vector3f var1, int var2, int var3, int var4) {
      this.a = new Vector3f(var1);
      this.b = new Vector3f(var1);
      this.d = var2;
      this.e = var3;
      this.f = var4;
   }

   public abstract AeParticle.Layer a();

   public abstract Identifier b();

   public final void c() {
      this.b.set(this.a);
      this.g++;
      this.d();
      if (this.g >= this.d) {
         this.h = true;
      }
   }

   protected abstract void d();

   public abstract void a(VertexConsumer var1, Matrix4f var2, Camera var3, float var4, double var5, double var7, double var9);

   public void b(VertexConsumer var1, Matrix4f var2, Camera var3, float var4, double var5, double var7, double var9) {
   }

   protected Vector3f a(float var1, Vector3f var2) {
      return var2.set(this.b).lerp(this.a, var1);
   }

   protected float a(float var1) {
      float var2 = this.g - 1 + var1;
      float var3 = this.e <= 0 ? 1.0F : b(var2 / this.e);
      float var4 = this.d - var2;
      float var5 = this.f <= 0 ? 1.0F : b(var4 / this.f);
      return var3 * var5;
   }

   private static float b(float var0) {
      return var0 < 0.0F ? 0.0F : (var0 > 1.0F ? 1.0F : var0);
   }

   protected static float a(float var0, float var1) {
      return var0 + ThreadLocalRandom.current().nextFloat() * (var1 - var0);
   }

   protected static int a(int var0, int var1) {
      return ThreadLocalRandom.current().nextInt(var0, var1 + 1);
   }

   @Environment(EnvType.CLIENT)
   public static enum Layer {
      a,
      b;

      private static AeParticle.Layer[] a() {
         return new AeParticle.Layer[]{a, b};
      }
   }
}
