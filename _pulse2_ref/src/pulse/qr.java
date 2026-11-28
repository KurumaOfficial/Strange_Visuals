package pulse;

import aethereal.NativeMethodLookup;
import java.util.List;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

final class qr {
   private static final float a = 0.0020833334F;
   private static final int b = 4;
   private static final float c = 0.34F;
   private static final float d = 0.62F;
   private static final float e = 45.0F;
   private final float[] f;
   private final int g;
   private final float h;
   private final Vector3f i;
   private final List<float[]> j;
   private final Vector3f k;
   private final Quaternionf l;
   private final Quaternionf m;

   qr(Matrix4f var1, float[] var2, Vector3f var3, Vector3f var4, float var5, ql.a var6, float var7) {
      this.compiled$init$5e8b5057$1747(var1, var2, var3, var4, var5, var6, var7);
   }

   native Matrix4f a(float var1, Matrix4f var2);

   native int a();

   native float a(int var1);

   native float b(int var1);

   static {
      NativeMethodLookup.lookup(qr.class, 1642);
   }
}
