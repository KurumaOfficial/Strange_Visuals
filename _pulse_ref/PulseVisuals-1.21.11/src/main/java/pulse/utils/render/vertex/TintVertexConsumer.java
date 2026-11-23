package pulse.utils.render.vertex;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.VertexConsumer;

@Environment(EnvType.CLIENT)
public class TintVertexConsumer implements VertexConsumer {
   private final VertexConsumer a;
   private final float b;
   private final float c;
   private final float d;
   private final float e;

   public TintVertexConsumer(VertexConsumer var1, float var2, float var3, float var4, float var5) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
      this.e = var5;
   }

   @Override
   public VertexConsumer vertex(float x, float y, float z) {
      this.a.vertex(x, y, z);
      return this;
   }

   @Override
   public VertexConsumer color(int argb) {
      int var2 = argb >> 16 & 0xFF;
      int var3 = argb >> 8 & 0xFF;
      int var4 = argb & 0xFF;
      int var5 = argb >> 24 & 0xFF;
      return this.color(var2, var3, var4, var5);
   }

   @Override
   public VertexConsumer color(int red, int green, int blue, int alpha) {
      this.a.color((int)(red * this.b), (int)(green * this.c), (int)(blue * this.d), (int)(alpha * this.e));
      return this;
   }

   @Override
   public VertexConsumer texture(float u, float v) {
      this.a.texture(u, v);
      return this;
   }

   @Override
   public VertexConsumer overlay(int u, int v) {
      this.a.overlay(u, v);
      return this;
   }

   @Override
   public VertexConsumer light(int u, int v) {
      this.a.light(u, v);
      return this;
   }

   @Override
   public VertexConsumer normal(float x, float y, float z) {
      this.a.normal(x, y, z);
      return this;
   }

   @Override
   public VertexConsumer lineWidth(float width) {
      this.a.lineWidth(width);
      return this;
   }
}
