package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.ModelPart.Cube;
import net.minecraft.client.model.geom.ModelPart.Vertex;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class qi {
   private static final float a = 2.1F;
   private static final float b = (float) (Math.PI / 12);
   private static boolean c;
   private static boolean d;
   private static float e;
   private static final float[] f;
   private static final float[] g;
   private static float h;
   private static float i;
   private static float j;
   private static final Vector3f k;
   private static final Vector3f l;
   private static final Vector3f m;
   private static final float[] n;
   private static final Vector3f o;
   private static final float[] p;
   private static final float[] q;

   private qi() {
   }

   public static native boolean a();

   public static native void a(qf var0);

   public static native void b();

   public static native boolean a(ModelPart var0, PoseStack var1, VertexConsumer var2, int var3, int var4, int var5);

   private static native ModelPart a(ModelPart var0, String var1);

   private static native boolean a(ModelPart var0, float[] var1);

   private static native boolean a(float var0, float var1);

   private static native void a(Cube var0, Pose var1, VertexConsumer var2, int var3, int var4, int var5, float var6, float var7, float var8);

   private static native void b(Cube var0, Pose var1, VertexConsumer var2, int var3, int var4, int var5, float var6, float var7, float var8);

   private static native void a(Vertex[] var0, Matrix4f var1, VertexConsumer var2, int var3, int var4, int var5, float var6, int var7);

   private static native void a(Vertex[] var0, Pose var1, Matrix4f var2, VertexConsumer var3, int var4, int var5, int var6, float var7, int var8);

   private static native void a(Vertex[] var0, boolean var1, float var2, float var3, float[] var4);

   private static native float a(Vertex var0, boolean var1);

   private static native void a(
      VertexConsumer var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8, int var9, float var10, float var11
   );

   private static native void a(Vertex[] var0, int var1);

   private static native void b(
      VertexConsumer var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8, int var9, float var10, float var11
   );

   private static native void a(
      VertexConsumer var0, Matrix4f var1, float var2, float var3, float var4, float var5, float var6, int var7, int var8, int var9, Vector3f var10
   );

   static {
      NativeMethodLookup.lookup(qi.class, 1628);
      compiled$clinit$5e8b504e();
   }
}
