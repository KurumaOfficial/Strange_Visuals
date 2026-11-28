package pulse;

import aethereal.NativeMethodLookup;
import net.minecraft.client.DeltaTracker;
import org.joml.Vector4f;
import org.joml.Vector4fc;

public final class oD {
   private static boolean a;
   private static DeltaTracker b;
   private static boolean c;
   private static boolean d;
   private static final Vector4f e;
   private static boolean f;

   private oD() {
   }

   public static native void a(DeltaTracker var0, boolean var1, boolean var2);

   public static native boolean a();

   static native boolean b();

   static native void c();

   public static native Vector4fc a(Vector4fc var0);

   static {
      NativeMethodLookup.lookup(oD.class, 1497);
      compiled$clinit$5e8b4feb();
   }
}
