package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.model.geom.ModelPart;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public final class gU {
   public static float a;
   public static float b;
   private static final float c = 1.0E-4F;
   private static final Quaternionf d;
   private static final Vector3f e;
   private static boolean f;

   private gU() {
   }

   public static native void a();

   public static native void a(ModelPart var0);

   private static native void a(Matrix4f var0);

   public static native boolean b();

   public static native Quaternionf c();

   public static native Vector3f d();

   static {
      NativeMethodLookup.lookup(gU.class, 883);
      compiled$clinit$5e8b4f04();
   }
}
