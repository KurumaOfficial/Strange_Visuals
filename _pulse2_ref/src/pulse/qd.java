package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.pipeline.RenderTarget;
import net.minecraft.client.DeltaTracker;
import net.minecraft.core.BlockPos;

public final class qd {
   public static final int a = -300;
   public static final int b = -200;
   public static final int c = -100;
   public static final int d = 1000;
   private static final ct e;
   private static boolean f;

   private qd() {
   }

   public static native void a();

   public static native void a(DeltaTracker var0);

   private static native boolean a(BlockPos var0);

   private static native void a(oy var0);

   private static native void b(oy var0);

   private static native void c(oy var0);

   private static native void d(oy var0);

   private static native RenderTarget b();

   static {
      NativeMethodLookup.lookup(qd.class, 1623);
      compiled$clinit$5e8b5049();
   }
}
