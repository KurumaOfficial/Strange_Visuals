package pulse;

import aethereal.NativeMethodLookup;
import lombok.Generated;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;

public final class sd implements jY {
   public static final Matrix4f a;
   public static final Matrix4f b;
   public static final Matrix4f c;

   public static native void a();

   private static native Vec3 a(double var0, double var2, double var4);

   public static native Vec3 a(Vec3 var0);

   public static native boolean b(Vec3 var0);

   public static native boolean c(Vec3 var0);

   @Generated
   private sd() {
      this.compiled$init$5e8b5087$1915();
   }

   static {
      NativeMethodLookup.lookup(sd.class, 1786);
      compiled$clinit$5e8b5087();
   }
}
