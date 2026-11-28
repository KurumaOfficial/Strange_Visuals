package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import org.jspecify.annotations.Nullable;

public final class oE {
   private static final int a = 300;
   private static boolean b;
   private static boolean c;
   private static boolean d;
   private static boolean e;
   @Nullable
   private static oN f;
   private static int g;

   private oE() {
   }

   public static native void a();

   @Nullable
   public static native GpuTextureView b();

   static native void c();

   static native void d();

   static native void e();

   static {
      NativeMethodLookup.lookup(oE.class, 1498);
   }
}
