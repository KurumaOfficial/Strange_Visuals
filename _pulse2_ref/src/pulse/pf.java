package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.VertexConsumer;

public class pf implements VertexConsumer {
   private final VertexConsumer a;
   private final float b;
   private final float c;
   private final float d;
   private final float e;

   public pf(VertexConsumer var1, float var2, float var3, float var4, float var5) {
      this.compiled$init$5e8b502c$1636(var1, var2, var3, var4, var5);
   }

   public native VertexConsumer addVertex(float var1, float var2, float var3);

   public native VertexConsumer setColor(int var1);

   public native VertexConsumer setColor(int var1, int var2, int var3, int var4);

   public static native int a(int var0, float var1, float var2, float var3, float var4);

   public native VertexConsumer setUv(float var1, float var2);

   public native VertexConsumer setUv1(int var1, int var2);

   public native VertexConsumer setUv2(int var1, int var2);

   public native VertexConsumer setUv3(float var1, float var2);

   public native VertexConsumer setNormal(float var1, float var2, float var3);

   public native VertexConsumer setLineWidth(float var1);

   static {
      NativeMethodLookup.lookup(pf.class, 1533);
   }
}
