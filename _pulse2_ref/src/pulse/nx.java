package pulse;

import aethereal.NativeMethodLookup;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import net.minecraft.client.Minecraft;

public final class nx {
   private static final double b = 1.5;
   private static final double c = 2.0;
   private static final int d;
   private static final boolean e;
   private static int f;
   private static int g;
   private static long h;
   private static final RenderPipeline i;
   private static final oN j;
   private static RenderTarget k;
   private static RenderTarget l;
   private static boolean m;
   private static boolean n;
   private static long o;
   private static boolean p;
   public static boolean a;
   private static double q;
   private static long r;
   private static boolean s;
   private static long t;
   private static long u;
   private static float v;
   private static boolean w;

   private nx() {
   }

   public static native void a();

   public static native void a(boolean var0);

   public static native boolean b();

   public static native boolean c();

   public static native float d();

   public static native RenderTarget a(RenderTarget var0);

   public static native void a(Runnable var0);

   public static native void e();

   private static native boolean a(long var0, long var2);

   private static native long a(Minecraft var0, long var1);

   static {
      NativeMethodLookup.lookup(nx.class, 1427);
      compiled$clinit$5e8b5000();
   }
}
