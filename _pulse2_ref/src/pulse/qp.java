package pulse;

import aethereal.NativeMethodLookup;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public final class qp extends qg {
   public static final float q = 0.2F;
   public static final float r = 1.3F;
   public static final float s = 1.12F;
   public static final float t = 1.5F;
   private static final float u = 0.25F;
   private static final float v = 0.32F;
   private static final float w = 2.0F;
   private static final float[][] x;
   private static final float y = 26.0F;
   private static final float z = 4.0F;
   private final qh A;
   private final float B;
   private final float C;
   private final qp.a D;
   private final ql.a E;
   private final Vector3f F;
   private final Vector3f G;
   private final float H;
   private final float I;
   private final boolean J;
   private final qr[] K;
   private final Matrix4f[] L;

   public qp(qf var1, float var2, float var3, float var4, ql.a var5, float var6, float var7, float var8, long var9, qp.a var11) {
      super(var1);
      this.compiled$init$5e8b5055$1745(var1, var2, var3, var4, var5, var6, var7, var8, var9, var11);
   }

   @Override
   public native float a();

   public native float d();

   public static native float a(float var0);

   public static native float b(float var0);

   public static native float e();

   public static native float c(float var0);

   public static native float d(float var0);

   public static native float e(float var0);

   public static native float f(float var0);

   public native boolean g(float var1);

   @Override
   protected native void a(float var1, float[] var2);

   private native void a(float[] var1, float var2, float var3);

   private static native float h(float var0);

   private static native float a(float var0, float var1, float var2);

   static {
      NativeMethodLookup.lookup(qp.class, 1640);
      compiled$clinit$5e8b5055();
   }

   public interface a {
      void a(Vector3f var1);

      void a(float var1, Vector3f var2);
   }
}
