package pulse.utils.render.vertex;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;

@Environment(EnvType.CLIENT)
public class TintVertexConsumerProvider implements VertexConsumerProvider {
   private final VertexConsumerProvider a;
   private final float b;
   private final float c;
   private final float d;
   private final float e;

   public TintVertexConsumerProvider(VertexConsumerProvider var1, float var2, float var3, float var4, float var5) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
      this.e = var5;
   }

   @Override
   public VertexConsumer getBuffer(RenderLayer layer) {
      return new TintVertexConsumer(this.a.getBuffer(layer), this.b, this.c, this.d, this.e);
   }
}
