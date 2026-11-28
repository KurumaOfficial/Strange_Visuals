package pulse;

import aethereal.NativeMethodLookup;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

final class fI {
   private fI() {
   }

   static native Matrix4f a(Vector3f var0, Vector3f var1, Vector3f var2, Vector3f var3, Vector3f var4, Vector3f var5);

   static native Matrix4f a(Vector3f var0, Vector3f var1, Vector3f var2);

   static native Matrix4f a(Matrix4f var0, Matrix4f var1);

   static native Matrix4f a(Matrix4f var0, Matrix4f var1, float var2);

   private static native Quaternionf a(Matrix4f var0, Vector3f var1);

   static {
      NativeMethodLookup.lookup(fI.class, 725);
   }
}
