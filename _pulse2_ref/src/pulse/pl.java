package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;

public final class pl {
   private static volatile int b;
   private static volatile float c;
   private static volatile float d;
   public static final RenderPipeline a;
   private static final oS e;
   private static final oN f;

   private pl() {
   }

   public static native void a(int var0);

   public static native void a(float var0);

   public static native void b(float var0);

   public static native void a();

   public static native void b();

   private static native boolean c();

   static {
      NativeMethodLookup.lookup(pl.class, 1539);
      compiled$clinit$5e8b5032();
   }
}
