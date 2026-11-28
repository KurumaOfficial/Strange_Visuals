package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import org.jspecify.annotations.Nullable;

public final class nZ {
   public static final int a = 100;
   public static final int b = 200;
   public static final int c = 100;
   public static final int d = -100;
   public static final int e = 100;
   private static final int f = 300;
   private static final PoseStack g;
   private static boolean h;
   @Nullable
   private static oN i;
   private static boolean j;
   private static long k;
   private static int l;

   private nZ() {
   }

   public static synchronized native void a();

   private static native void f();

   private static native void a(oy var0);

   private static native void g();

   private static native void b(oy var0);

   public static native void b();

   @Nullable
   public static native GpuTextureView c();

   @Nullable
   public static native RenderTarget d();

   public static native void e();

   private static native void c(oy var0);

   private static native void h();

   static {
      NativeMethodLookup.lookup(nZ.class, 1465);
      compiled$clinit$5e8b4fe2();
   }
}
