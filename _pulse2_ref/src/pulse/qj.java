package pulse;

import aethereal.NativeMethodLookup;
import org.joml.Matrix4f;

public final class qj extends qg {
   public static final float q = 0.12F;
   static final float r = 0.85F;
   static final float s = 0.97F;
   static final float t = 1.3F;
   static final float u = 1.75F;
   private static final float v = 3.5F;
   private static final float w = 4.0F;
   private static final float x = (float) (Math.PI / 2);
   private static final float[] y;
   private static final float z = 26.0F;
   private final qh A;
   private final float B;
   private final qr C;
   private final Matrix4f D;

   public qj(qf var1, float var2, ql.a var3, float var4, long var5) {
      super(var1);
      this.compiled$init$5e8b504f$1734(var1, var2, var3, var4, var5);
   }

   @Override
   public native float a();

   public native boolean a(float var1);

   @Override
   protected native void a(float var1, float[] var2);

   static {
      NativeMethodLookup.lookup(qj.class, 1629);
      compiled$clinit$5e8b504f();
   }
}
